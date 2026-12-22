// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import android.view.View
import android.view.ViewConfiguration
import android.view.ViewGroup
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import kotlin.math.roundToInt

private val SVG_FONT_SIZE_REGEX = Regex("""font-size="(\d+(?:\.\d+)?)"""")

private val SVG_BOTTOM_LABEL_REGEX = Regex("""(<text\b[^>]*\by="268"[^>]*font-size=")\d+(")""")

private const val SVG_FONT_SCALE = 1.5f

private const val SVG_BOTTOM_LABEL_FONT_SIZE = 18

private fun enlargeSvgFontSizes(html: String): String {
    val scaled = SVG_FONT_SIZE_REGEX.replace(html) { match ->
        val size = match.groupValues[1].toFloatOrNull() ?: return@replace match.value
        "font-size=\"${(size * SVG_FONT_SCALE).roundToInt()}\""
    }
    return SVG_BOTTOM_LABEL_REGEX.replace(scaled) { match ->
        match.groupValues[1] + SVG_BOTTOM_LABEL_FONT_SIZE + match.groupValues[2]
    }
}

/**
 * The body's almost white border is there on purpose, although nobody sees it: with software
 * rendering, a page that paints only a part of its area, such as a narrow table, is drawn squeezed
 * by painted size / page size. The border makes the painted part reach every edge of the page (a
 * plain white background does not count).
 */
private fun wrapHtml(body: String, scaleSvgText: Boolean, maxSvgHeight: Int): String {
    val content = if (scaleSvgText) enlargeSvgFontSizes(body) else body
    val bodyClass = if (content.trimStart().startsWith("<p")) " class=\"paragraphs\"" else ""
    return """
    <!DOCTYPE html>
    <html>
    <head>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <style>
            body {
                margin: 0;
                padding: 7px;
                border: 1px solid #fefefe;
                display: flex;
                justify-content: center;
                align-items: center;
            }
            /* A drawing and its caption in two paragraphs: the caption goes below. */
            body.paragraphs {
                flex-direction: column;
            }
            body.paragraphs > p {
                width: 100%;
                margin: 4px 0;
                text-align: center;
            }
            svg {
                max-width: 100%;
                max-height: ${maxSvgHeight}px;
                height: auto;
            }
            .desc {
                text-align: center;
                margin: 4px 0;
            }
            b {
                font-size: 14px;
            }
        </style>
    </head>
    <body$bodyClass>$content</body>
    </html>
    """.trimIndent()
}

/** Padding and border of the page body in [wrapHtml]: 8px above and 8px below the figure. */
private const val BODY_VERTICAL_PADDING = 16

/** Drawings are never scaled below this height (px), however short the window is. */
private const val MIN_SVG_HEIGHT = 120

/**
 * Draws one HTML/SVG figure or table of a lesson page at its natural height; the page scrolls when
 * it does not fit. A drawing (`<svg>`) is scaled down, keeping its proportions, to at most half of
 * the screen height, so it is seen whole in landscape instead of losing its lower part.
 */
@Composable
fun HtmlRenderer(html: String, modifier: Modifier = Modifier, scaleSvgText: Boolean = false) {
    val configuration = LocalConfiguration.current
    val context = LocalContext.current
    val density = LocalDensity.current
    // One CSS px is one dp here (viewport width=device-width).
    val maxSvgHeight = (configuration.screenHeightDp / 2 - BODY_VERTICAL_PADDING).coerceAtLeast(MIN_SVG_HEIGHT)
    // A software layer (see below) bigger than the drawing cache is not drawn at all: a table
    // taller than that, which is about a whole screen, scrolls inside the figure instead.
    val maxHeight = with(density) {
        val widthPx = configuration.screenWidthDp.dp.toPx()
        (ViewConfiguration.get(context).scaledMaximumDrawingCacheSize / (4f * widthPx)).toDp()
    }
    val page = remember(html, scaleSvgText, maxSvgHeight) {
        wrapHtml(rewriteImageSourcesToLocal(html), scaleSvgText, maxSvgHeight)
    }
    var lastLoadedPage by remember { mutableStateOf("") }

    AndroidView(
        factory = { viewContext ->
            WebView(viewContext).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
                webViewClient = WebViewClient()
                settings.javaScriptEnabled = false
                settings.domStorageEnabled = false
                settings.allowFileAccess = false
                settings.allowContentAccess = false
                settings.mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
                // The hardware-accelerated WebView layer is drawn through a GL
                // functor; when the screen holding the WebView is replaced (for
                // example leaving a figure screen) the RenderThread can crash
                // with a SIGSEGV in libhwui while drawing that stale functor.
                // This content is static HTML/SVG, so software rendering avoids
                // the crash without any visible loss.
                setLayerType(View.LAYER_TYPE_SOFTWARE, null)
            }
        },
        update = { webView ->
            if (page != lastLoadedPage) {
                lastLoadedPage = page
                webView.loadDataWithBaseURL(
                    null,
                    page,
                    "text/html",
                    "UTF-8",
                    null
                )
            }
        },
        onRelease = { webView ->
            webView.stopLoading()
            webView.destroy()
        },
        modifier = modifier
            .fillMaxWidth()
            .heightIn(max = maxHeight)
    )
}
