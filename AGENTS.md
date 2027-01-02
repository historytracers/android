## Line Ending Rules

- Always use LF line endings when creating or editing files. Never use CRLF. The repo enforces this via `.gitattributes` (`* text=auto eol=lf`); a CRLF working copy triggers git warnings and creates diff noise.

## Commit Rules

- Never commit, amend, or push anywhere — including inside git submodules such as `common/`. Leave all edits as uncommitted working-tree changes in both the parent repo and any submodule.

## AGENTS.md Content Rules

- This file holds **rules** (how to build and change the app), not **inventories** of what the app currently contains. Never copy lists of section ids, screens, the Latest Addition entries or per-class details (screen titles, answers, UUIDs, sources) here: they already live in the code and the smartphone JSON, and a copy goes stale.
- Write a rule as an action that points at the code (e.g. "add the new section id to `<hub>SectionIds` in `IndexScreen.kt`"). Adding a class or screen should not require editing this file unless it introduces a genuinely new kind of rule.

## Score Rules

- Never create a local score variable. Always update the global score via `onScoreChanged(currentScore + N)` (the `currentScore` / `onScoreChanged` pattern wired through `AppNavigation.kt`), which persists to DataStore and displays in the top app bar across all screens.
- **Re-doing a class must award its points again.** This is intentional: users reinforce their knowledge by repeating lessons. Never gate arrival/answer awards behind persisted "already awarded" sets (`awardedScreens` / `arrivalAwardedScreens`); the global score updates every time a user completes a class. Local one-shot guards (e.g. `arrivalHandled`, an `awarded` flag inside an answer section) are fine to prevent duplicate awards within a single visit, but must not block a later visit.

## Streak Rules

- **Every time the user reaches the end of any multi-screen group, update the day's streak — unless it was already updated today.**
- `UserPreferences.recordLessonCompletion()` (`app/src/main/java/com/historytracers/app/data/UserPreferences.kt`) does exactly this: it is idempotent (early-returns if today's date is already in `completedDates`) and increments/keeps the streak while handling missed selected days. Never write a custom streak routine; always reuse it.
- **Any group of screens launched from a hub must trigger the streak when its last screen is shown** — not on every screen, only on the group's conclusion/last screen. This includes sm_game story groups (Socrates, Numbers, Toward Infinity, Limits (Min and Max), Where Are They?, etc.), not just exercise screens. Single screens do not need it.
- Implementation pattern (shared loader with a `(onNavigateToFirstSteps: (() -> Unit)? = null)` style last-screen parameter):
  1. Add the import `com.historytracers.app.data.UserPreferences`.
  2. In the loader, next to `val repo = remember { ContentRepository(context) }`, add `val preferences = remember { UserPreferences(context) }`.
  3. In the loader's `LaunchedEffect(content)` block (where the arrival score is awarded), when the group's last screen is reached call `preferences.recordLessonCompletion()`, e.g.:
     ```kotlin
     LaunchedEffect(content) {
         val node = content
         if (node != null) {
             award(node.score)
             if (onNavigateToFirstSteps != null) {
                 preferences.recordLessonCompletion()
             }
         }
     }
     ```
  The `recordLessonCompletion()` call is a suspend function and runs inside the `LaunchedEffect` coroutine scope (no extra `rememberCoroutineScope()` needed).
- When adding a new group, always verify the streak updates once per day by reaching the group's final screen.

## Abacus Game Rules

- When the "Correct!" feedback message is shown (step completed), the abacus must be frozen (non-interactive) until the user clicks "Next Step", "Next Level", or "New Exercise". Implement this by adding `stepCompleted` to `pointerInput` keys and returning early with `if (stepCompleted) return@detectTapGestures`.

## Translation Rules

- Never hardcode user-facing strings in composables.
- **Always create a per-screen strings file.** Every screen must own its strings in `app/src/main/java/com/historytracers/app/ui/features/<Screen>ScreenStrings.kt` (e.g. `ClapScreenStrings`, `HandsOnYupanaScreenStrings`). This is mandatory for every new or modified screen — even screens with only a few strings. Never add screen-specific strings to the global `UiStrings.kt`/`UiStringGroups.kt` or to a shared feature file.
- **Global texts** (back, next, score, sources, originalText, copyUrl, goToUrl, newExercise, nextStep, nextLevel, number, value, write, the Yes/No result messages, etc.) are declared in `AppCommonStrings` (`app/src/main/java/com/historytracers/app/ui/UiStringGroups.kt`) with translations in `UiStrings.kt` (`EnStrings`/`PtStrings`/`EsStrings`). Access them via `s.common.*` from `LocalUiStrings.current`.
- **Feature-shared strings** (used by 2+ screens of one feature) live in `app/src/main/java/com/historytracers/app/ui/features/*Strings.kt` (e.g. `HubTitleStrings`, `YupanaSharedStrings`, `BodyExerciseStrings`, `AbacusWriteStrings`, `PracticingAdditionStrings`, `MwStrings`, `SbwStrings`, `PlaceValueStrings`, `MiscStrings`). Each file defines a data class, `En/Pt/Es` objects, `LocalXxxStrings`, and `xxxStringsForLanguage(language)`.
- **Screen-specific strings** (used by exactly one screen) go in the screen's own `<Screen>ScreenStrings.kt`, never into a shared file or `UiStrings.kt`.
- Each screen's strings file must follow the same structure: a data class, `En/Pt/Es` value objects, `LocalXxxScreenStrings` (staticCompositionLocalOf defaulting to the `En` object), and `xxxScreenStringsForLanguage(language)`.
- In a screen composable, resolve strings with e.g. `val s = LocalUiStrings.current`, `val xs = clapScreenStringsForLanguage(LocalAppLanguage.current)`, `val bs = bodyExerciseStringsForLanguage(LocalAppLanguage.current)`. Use `LocalAppLanguage.current` (provided by `AppNavigation.kt`) to get the active language.
- When adding new UI text, always provide translations for all three locales: English (`En*`), Portuguese (`Pt*`), and Spanish (`Es*`).
- Brand names that are identical across languages (e.g., "Patreon", "PayPal") still need entries in all three locales for consistency — use the same name in all three.
- Use `%d` / `%s` format specifiers (Kotlin style) for interpolated values.
- **English titles use Title Case.** Screen titles and hub button labels (both the top app bar and the label below each button) must capitalize every word except short function words — articles (`a`, `an`, `the`), conjunctions (`and`, `or`, `but`), and prepositions (`in`, `on`, `at`, `to`, `of`, `for`, `with`, `by`, `from`, `without`) — which stay lowercase. The first and last word are always capitalized. Examples: "Building Game", "First Steps (Counting)", "Learning in Layers", "Multiplying with Yupana", "Complement to 10", "Where Are We From?". This rule applies to English only; Portuguese and Spanish follow their own conventions.

## Content Source Rules

- **Only academic papers may be used to bring content into this project.** Every fact, date, number, symbol, figure or explanation added to or changed in a class must come from an academic paper (published in a scholarly journal or conference, with author, title, year and, when it exists, DOI).
- **Never use Wikipedia or its mirrors, other wikis, blogs, popular sites, general encyclopedias, AI-generated pages or search-result summaries as a source**, and never add content from memory. They may help to find a paper, but the paper is what supports the content.
- **Read the paper before using it.** When it cannot be opened (paywall, blocked site), say so, state exactly what was seen (abstract, caption, quotation), and ask the user to check it or to provide the file; do not present the content as confirmed.
- **When papers disagree, tell the user** which ones, what each says and which one the class follows, and let the user decide.
- **When no academic paper is found, do not add the content**: report it to the user instead.
- **Cite the paper in the class**: add it to the `source_menu` of the screen that uses it, in the three languages, as `Author, A. (year)` with an `https` link (prefer the DOI).
- Simplifying a text for readers from 7 to 80 years old must not change what the paper says.
- When existing content is found without an academic paper behind it, report it to the user; do not remove or replace it without being asked.

## Screen Title Rules

- **Every screen must show a title.** No screen may begin directly with body or question text without a title above it.
- **sm_game / markdown content screens:** the first markdown `text` entry of every screen must start with a `#### <Title>` heading, followed by a blank line, then the body/question text (e.g. `"#### Let Us Think!\n\n<question>"`). `MarkdownText` renders `####` headings as bold, left-aligned titles. This applies to **all** screens — explanations, conclusions, tables, and especially question screens (`answer != null`), which are the most common offenders. Never rely on `TextRenderer`/HTML to produce a title.
- **Kotlin-built screens:** the top app bar must render the screen's localized title from its own `<Screen>ScreenStrings.kt` (e.g. `xs.title`), and any in-content title must be a left-aligned `Text`.
- **Add the title for all languages.** For sm_game JSON, add the heading to `en-US`, `pt-BR`, and `es-ES` in `common/src/smartphone/{lang}/<uuid>.json`. For Kotlin screens, add the title to the `En`/`Pt`/`Es` objects in the screen's strings file.
- **Use a contextual title** derived from the screen's subject (e.g. "Let Us Think!", "Is There a Limit?", "Counting with Our Feet"), not a bare placeholder. Apply the English Title Case rule above.
- When creating, porting, or reviewing a screen, always inspect every content screen in its JSON for a leading `####` heading and add one if missing; also verify the Kotlin top app bar renders a title. Fix missing titles in all three locales.

## Hub Label and Class Title Consistency

- **A hub button's label must be exactly the title of the class it opens**, in every language. The text below the circle on the hub (e.g. Who Am I?) and the top app bar title of the class's screens must be the same string: never "How Do I Learn?" on the button and "How Do We Learn?" in the class. This also applies to Latest Addition entries and to buttons inside a screen that open another screen (e.g. "Draw to Count" must open a screen titled "Draw to Count").
- **The class title is the reference.** When they differ, change the hub label to the class's own title. Change the class title instead only when it is generic ("Practice Exercise", "The Game") or repeats the name of a different class (e.g. two classes titled "Practicing Subtraction"); then give the class a specific title and use the same text on the button.
- **Use the same text, not a paraphrase or a shortened form.** No "Game" vs "The Game", no dropped words ("Grouping Threes" vs "Grouping in Threes"), no singular/plural changes, no different capitalization. The only allowed difference is none.
- **Keep both strings in sync in all three locales.** The hub label lives in the hub's strings file (e.g. `WhoAmIScreenStrings`, `HubTitleStrings`) and the class title in the class's own `<Screen>ScreenStrings.kt`; copy the class title's `En`/`Pt`/`Es` values into the hub label. When a class title changes, update its hub label (and the matching `####` heading and `title` in `common/src/smartphone/{lang}/<uuid>.json`, which the narration is generated from) in the same change.
- **Exceptions:** a button that opens a sequence whose screens are each named after their own step (e.g. Moving in Yupana → ISKAY, KIMSA, ...) keeps a label for the whole group; the green return-to-hub buttons use the hub title, not a class title.
- **Check before reporting done:** whenever a hub button or a class title is added or renamed, open the hub, read the label, tap it, and compare it with the class's top app bar title in English, Portuguese and Spanish.

## Responsive Layout Rules

- **The whole project must be responsive: every screen, component and game must look and work correctly on any smartphone screen, in portrait and landscape, at any density and font scale.** Never assume one fixed screen size when choosing sizes, spacings or heights.
- **Interactive screens (games, abacus, yupana, multiplication table, exercises; not text lessons, see the lesson rule below): the whole page must never need to scroll just to reach its main content or the navigation buttons.** The navigation buttons (Previous/Next/Back/Next Level/New Exercise, etc.) and the screen's central interactive element (abacus, yupana, multiplication table, figure, board) must be visible as soon as the screen opens. Only the body text may scroll, and only when the screen is genuinely too short to hold it (e.g. very small phones, landscape, or large accessibility font scales).
- **Interactive screens only: never let a child push the buttons off screen, and never let the board squeeze the text.** Keep the action buttons and the main interactive area as separately measured children of the root `Column`, so they always keep their space, and make the *board* the flexible part, not the text: size it from the height the rest of the page leaves free (`rememberAbacusFit` + `abacusContent`/`abacusCanvas` in `AbacusLayout.kt`, or the `fit` parameter of `MultiplicationTableVisualizer`) or from `BoxWithConstraints.maxHeight`, clamped. Never put the instructions in a weighted, separately scrolling column above a fixed board (`weight(1f, fill = false).verticalScroll(...)` or `weight(1f).verticalScroll(...)`): when the text is longer than the space left, it is shown cut mid-line, which reads as the board covering it.
- **No game may ever cover, overlap or cut text or buttons.** This applies to every game and exercise without exception: single-screen games launched from a hub (sequence, building, clap, calculi, greater-or-smaller, ...), abacus and yupana games and practices, multiplication-table games, typed/chosen-number exercises, and every board, figure or keypad inside a lesson. The instructions, the board, the feedback/congratulation messages, the action buttons, the Sources menu and the return-to-hub button must each be fully visible in their own space, in every state of the game (start, wrong answer, correct answer, last level).
  - **A feedback message must never make the board grow.** Messages that appear during play ("Correct!", "Try again", "You completed all levels") get a slot that is reserved from the start: put them in the place of controls that are disabled at that moment (e.g. the arrows after the round is won), or lay out invisible copies of every possible message (`Modifier.alpha(0f).clearAndSetSemantics {}`) so the slot is always as tall as the largest one. Never add a message below the buttons with `if (shown) Text(...)`: the new height is taken from the text above and the text gets cut.
  - **Never draw a message on top of the page.** No `Modifier.align(Alignment.BottomCenter)` (or any other overlay) for a game message inside `LessonFrame`/`Box`: on a shorter phone it lands on the slider, the board or the buttons. Use the shared `ReservedMessage` (one text) or `ReservedSlot` (several elements, e.g. a title and a hint) from `app/src/main/java/com/historytracers/app/ui/components/ReservedMessage.kt`, placed in the page's own `Column` below the controls: they reserve the message's height from the start and draw it only when shown.
  - **The text must never look cut by the board.** Show the instructions at their natural height, never in a squeezable column of their own; shrink the board (size its elements from `BoxWithConstraints.maxHeight`, clamped) and, if it still does not fit, make the whole page one scrolling `Column` (`verticalScroll` + `heightIn(min = maxHeight)`, text, `Spacer(Modifier.weight(1f))`, board), as in `SequenceGameScreen.kt`: it does not scroll when everything fits and scrolls instead of covering the text when it does not.
  - **Check every state, not only the start screen.** Before reporting a game done, play it until each message appears (correct, wrong, last level) and compare `uiautomator dump` bounds of the text, board, messages and buttons with the start state: no element may move over another, and the last line of the instructions must still be fully on screen at the default size.
- **Abacus games use the compact abacus layout.** Inside `LessonFrame`, create `val abacusFit = rememberAbacusFit(viewportHeight)`, add `.abacusContent(abacusFit)` after the page's `verticalScroll` and replace the canvas `aspectRatio(r)` with `.abacusCanvas(abacusFit, r)` (`app/src/main/java/com/historytracers/app/ui/components/AbacusLayout.kt`): the abacus shrinks, keeping its proportions, until the exercise, the mode selector, the step instruction and the buttons fit without scrolling. Keep the mode selector compact (the 40 dp buttons in one row followed by the selected abacus name) and the action buttons in one `LessonNavRow(spacing = 8.dp)` with `titleSmall` text.
- **Top bars are compact in landscape.** `AppNavigation.kt` swaps the 64 dp `TopAppBar` for a 40 dp row when `isLandscapeWindow()` is true. In a screen's own top bar, use `ScreenBackButton(onClick = onNavigateBack)` for the back arrow and `Modifier.size(topBarIconButtonSize())` on any other `IconButton` (e.g. the hub's 3-dot menu), never a bare 48 dp `IconButton` (`app/src/main/java/com/historytracers/app/ui/components/CompactBars.kt`). Give the title `weight(1f)` when an icon follows it, so `AutoSizeTitleText` does not push the icon off screen.
- **Size large visuals relative to the screen**, never with a fixed height that only works on one phone: derive heights from `LocalConfiguration.current.screenHeightDp` (or wrap in `BoxWithConstraints` and use its `maxHeight`/`maxWidth`), and clamp them (e.g. `coerceIn(min, max)`).
- **Make lists, tables and grids fit the space they get.** When a fixed number of items must always be visible (e.g. the 11 multiplications of a table), divide the available height equally among them (`BoxWithConstraints` + row height) and shrink the font/emoji size when the space is tight, instead of letting the list grow and overflow.
- **Scale drawn and emoji-based content** (abacus beads, groups of objects, figures, boards) with the available width/height, and reduce the object size for dense content so it stays inside its panel.
- **Use horizontal scrolling only for deliberately long strips** (e.g. the object selector of the multiplication table). Vertical page scrolling is a fallback, not the default layout.
- **Provide a graceful fallback for very short windows** (landscape, split screen, small phones): when the layout cannot fit everything (e.g. `screenHeightDp` below ~480), fall back to a normally scrolling page instead of squeezing or clipping content — buttons must still be reachable.
- **Lesson buttons are part of the text body, never a fixed region. Buttons must never hide or cut content.** In every lesson screen (sm_game or Kotlin-ported), the text, figures, tables, the Yes/No answer section, the Previous/Next buttons and the return-to-hub button all live in **one** scrolling `Column` (`Modifier.fillMaxSize().verticalScroll(rememberScrollState())`), in that order, exactly like `OddOrEvenClassScreens.kt`, `TheMethodScreens.kt`, `IbnAlHaythamScreens.kt` and `WhichMethodScreens.kt`. The buttons always come after the last line of text, so they can never cover it.
  - **The Sources menu is always at the bottom-left corner of the screen and the smile at the bottom-right**, never in the middle of the page after short text. **That row has a strip of its own below the page body and must never cover anything**: text, figures, sliders and buttons are laid out (and scroll) only in the area above it, so nothing ever goes under the Sources icon, the smile or an opaque strip, scrolled or not. Never overlay the row on the scrolling content and never hide content behind an opaque strip. The strip's height is the row's **measured** height (it grows with the font scale), never a fixed dp value. This applies to lessons and to games/exercises with a Sources menu alike.
  - **Previous/Next always sit right above the Sources menu.** Give the scrolling `Column` `heightIn(min = <viewport height>)` (from `BoxWithConstraints.maxHeight`) and put `Spacer(Modifier.weight(1f))` between the text/answer and the buttons: on short screens the free space goes above the buttons, so they never float in the middle with a gap below; on long screens they still come after the text.
  - **This applies to every screen with navigation buttons, in every group:** lesson loaders, intros, Rules screens of games, the game/exercise screens of a group, and last screens with the return-to-hub button. A screen without a Sources menu still keeps Previous/Next (or Next/Start) at the bottom of the body, exactly where they would be with one, so the buttons never jump between screens of a group. Never end a screen with `Spacer(Modifier.height(24.dp))` + button + `Spacer(Modifier.height(48.dp))` and no `weight(1f)` above the button: on a tall phone that leaves the button next to the text, far from the Sources menu.
    - Put the top bar **outside** `LessonFrame` (`Column { TopBar; LessonFrame { ... } }`): `viewportHeight` is the frame's height, so a top bar inside the frame pushes the buttons below the visible area by the bar's height.
    - On a screen whose interactive element sits between the text and the buttons (e.g. the table screen of the multiplication-table lessons), the text keeps its natural height and the element takes the free space (`MultiplicationTableVisualizer(fit = rememberAbacusFit(viewportHeight, ...))` with `abacusContent` on the page): never give the text a weighted scrolling column, which cuts it on long texts.
    - Never place Previous/Next inside a `Modifier.offset(...)` column or add an extra bottom padding/spacer (e.g. `padding(bottom = 64.dp)`) under them: `LessonFrame` already reserves the Sources strip; end the body with `LessonFooterSpacer()`.
    - When checking a group, compare where Previous/Next sit on every screen of the group on a tall phone (e.g. 411×914 dp): they must be at the same height, right above the Sources menu.
  - **Reuse the shared frame instead of re-implementing this.** `LessonFrame` (`app/src/main/java/com/historytracers/app/ui/components/LessonFrame.kt`) replaces the `Box(Modifier.fillMaxSize())` around the body (games included): it lays the body out above the measured Sources/smile strip. Give the scrolling `Column` `.heightIn(min = viewportHeight)` (`viewportHeight` is the body area, already without the strip), put the corners on `Modifier.lessonFooter(Alignment.BottomStart/BottomEnd)`, end the body with `LessonFooterSpacer()`, and wrap Previous/Next in `LessonNavRow { ... }` (a `FlowRow` that wraps on narrow phones instead of pushing the buttons off screen). A screen that cannot use `LessonFrame` puts its bottom row as the last child of a `Column`, below a `weight(1f)` body, never as an overlay.
  - **Previous/Next must never look cut by the Sources strip.** When a lesson page is only a little taller than the screen, the body ends right through the buttons and they look covered by the Sources row. Images are the flexible part of a lesson page: on every lesson page that can show an image (`ResponsiveImage` or `TextRenderer`), give the body `verticalScroll(lessonScrollState)` (from `LessonFrameScope`; inside a nested `Column` write `this@LessonFrame.lessonScrollState`), never `verticalScroll(rememberScrollState())`, and render every image through `ResponsiveImage` or `TextRenderer`, which use `Modifier.lessonImage(maxHeight)`. `LessonFrame` then shrinks the page's images (down to 140 dp) until the buttons fit above the Sources menu; only a page whose text alone is too long scrolls. A new image composable on a lesson page must use `Modifier.lessonImage(...)` instead of a fixed `heightIn(max = ...)`. When the page is still too tall (long text, a table or a WebView figure), `LessonFrame` moves Previous/Next fully below the edge, so they appear whole after scrolling instead of half under the Sources strip; for this, every lesson page (with or without images) uses `verticalScroll(lessonScrollState)` and puts its navigation buttons, even a single Next, inside `LessonNavRow { ... }`.
  - Never pin Previous/Next (or any lesson button) to the bottom of the screen with a weighted text column (`weight(1f, fill = true/false)` + `verticalScroll`) above them, and never put them in an overlay. That layout cuts the text at the edge right above the buttons.
  - Before reporting a lesson done, look at a screenshot of every screen at the default size, at `adb shell settings put system font_scale 1.5`, on a small phone (`adb shell wm size 720x1280` + `adb shell wm density 320`) and in landscape. A text dump from `uiautomator dump` cannot show overlap. Restore the settings afterwards (`font_scale 1.0`, `wm size reset`, `wm density reset`).
- **Never hard-code text columns into fixed widths or use fixed `height` on text and buttons** that would clip at larger font scales; prefer `wrapContent`, `heightIn`, `weight` and `maxLines`/`TextOverflow.Ellipsis` only for titles.
- **Verify every screen on at least two screen sizes** (e.g. a ~360×640 dp phone and a ~411×914 dp phone, plus landscape when the screen is dense), for example by changing the emulator size and density:
  ```powershell
  adb shell wm size 720x1280
  adb shell wm density 320
  # ... check the screen ...
  adb shell wm size reset
  adb shell wm density reset
  ```
  Confirm with `adb shell uiautomator dump` that the navigation buttons and the main interactive element are inside the visible bounds without scrolling.
- **Whenever a screen's content is added, changed or ported, re-check its responsiveness** — the rule applies to new and existing screens alike, in all three languages.

## Circular Hub Buttons

- **Every circular hub button must use the size already defined in the other hubs (e.g. Who Am I?, First Steps, Abacus): a 96 dp circle (`Modifier.size(96.dp)`, `CircleShape`) with its icon, drawing or symbol at 52 dp inside it.** Never compute the circle size from the screen width or height, and never make one hub's circles bigger or smaller than the others.
- The icon/drawing must stay inside the circle: size it to 52 dp (e.g. `Icon(..., modifier = Modifier.size(52.dp))`, `Image(painterResource(...), modifier = Modifier.size(52.dp))`, or a 52 sp symbol), not to a fraction of the circle.
- Stack the buttons vertically, one per line, with the label below each circle; responsiveness comes from the scrolling column on very short windows, not from resizing the circles.

## Sources Menu

- Every exercise screen (Clap, FeetAndHands, ExercisingAddition, ExercisingMultiplication, etc.) can have a Sources menu in the bottom-left corner.
- The Sources menu has a book icon + "Sources" label. When tapped, it shows a cascading submenu: "Main Text" (with arrow icon) → Copy URL / Go to URL.
- **"Original Text" must always be the first option from bottom to top** — i.e., the last item at the bottom of the first-level menu. Author/person entries (Jessica, APal, Tomoko, DhavitPrem, etc.) come before it.
- To add a Sources menu to a screen:
  1. Add these imports if not present: `ClipData`, `ClipboardManager`, `Context`, `Toast`, `clickable`, `KeyboardArrowRight`, `Book`, `LocalUriHandler`
  2. Add state vars: `showSourcesMenu` and `showMainTextSubmenu` (both `mutableStateOf(false)`)
  3. If the screen uses a root `Column` instead of a `Box`, wrap the entire content in `Box(modifier = Modifier.fillMaxSize())` — place the existing `Column` inside, then add overlays after it
  4. The completion message overlay (if any) should use `.align(Alignment.BottomCenter)` inside the Box
  5. Add the Sources overlay Box at `Alignment.BottomStart` with `padding(bottom = 8.dp, start = 8.dp)` containing:
     - A clickable Column with `Icons.Filled.Book` (32.dp) and `s.common.sources` label below
     - A first-level `DropdownMenu` showing `s.common.originalText` with `KeyboardArrowRight` trailing icon, sets `showMainTextSubmenu = true`
     - A second-level `DropdownMenu` showing `s.common.copyUrl` and `s.common.goToUrl` items, each copying or opening the link
  6. Use `s.common.copyUrl` and `s.common.goToUrl` from the global `AppCommonStrings` (no new strings needed beyond `sources` and `mainText` if not already present)

## Level Group Controllers

- Every Principal screen (hub screen listing exercises before "Next Level" buttons) must use `LevelGroupController` to gate the "Next Level" flag buttons.
- Create one `LevelGroupController` per level group (the items before each "Next Level" button).
- Add the corresponding section completion key (`workout_sections`, `first_steps_sections`, `abacus_sections`) to `UserPreferences.kt` with a `stringSetPreferencesKey`.
- Add a `Flow<Set<String>>` getter and a `suspend fun mark[Screen]SectionCompleted(section: String)` setter in `UserPreferences.kt`.
- In the hub screen: collect the flow, create controllers via `remember { LevelGroupController(sectionIds, completedSections) }`, sync via `LaunchedEffect(completedSections)`, and add `enabled = controller.observeAllCompleted()` to the flag button (`app/src/main/java/com/historytracers/app/ui/components/LevelGroupControllerState.kt`). Never read the plain `controller.allCompleted` property in composition: Compose does not observe it, so the flag can stay disabled after the persisted sections load.
- Each section's `onClick` must call `controller.markCompleted(id)` and `scope.launch { preferences.mark[Screen]SectionCompleted(id) }`.

## Subject Home (Initial Screen)

- The initial screen is `SubjectsScreen.kt` (route `Screen.Subjects`). It shows one circular button per subject from its `subjects` list (emoji icons inside, a localized tagline below), always stacked vertically, one per line. Strings live in `SubjectsScreenStrings.kt`; English taglines use Title Case.
- A subject can be hidden by removing its `SubjectItem` from the `subjects` list. Keep a hidden subject's screen, route, `onNavigateTo<Subject>` parameter and strings, so it can be restored by adding the item back. A subject without a hub shows the localized coming-soon snackbar; when its hub is added, wire the button and remove the snackbar.
- Each subject opens its own hub (e.g. Fundamentals → `IndexScreen.kt`, Physics → `PhysicsScreen.kt`). The Fundamentals hub's top bar shows the Fundamentals tagline (`ss.fundamentalsTagline`), not the word "Fundamentals".
- Hubs may contain hidden or placeholder buttons for classes that do not exist yet: keep their strings and icons, show the coming-soon snackbar instead of navigating, and give them a static `ButtonYellow` color.
- The drawer Home item, the post-onboarding destination and the fallback for the saved last route use `Screen.Subjects`; a saved `index` route also opens `Screen.Subjects`.
- The subject home is the main screen for the Reset Classes rule: keep the 3-dot Reset Classes menu and the confirmation dialog on it.

## Subject Hubs Outside Fundamentals

- A hub reached from a subject other than Fundamentals (e.g. Scientific Method under Physics) follows the same rules as the Fundamentals hubs: circular 96 dp buttons stacked vertically, Reset Classes menu, `HubPreviousButton`, a Next Level flag gated by a `LevelGroupController`, and completion colors.
- Such a hub keeps its section ids in one public list in its own screen file (e.g. `SCIENTIFIC_METHOD_LEVEL_SECTION_IDS` in `ScientificMethodScreen.kt`). That single list drives both the Next Level flag and the parent hub button's completion color, so **every new class added to the hub must be added to that list.**
- Its classes record completion with their hub's `mark<Hub>SectionCompleted` (or `complete<Hub>Section`, which also records the streak) on the conclusion screen.

## Main Screen Hub Completion Colors

- Every `IndexScreen.kt` (Fundamentals) button that opens a hub (First Steps, I Am (Not) Like You, Workout, Abacus, Yupana) must change color when the user finishes all tasks available in that hub — mirroring how internal buttons turn dark when their section is completed.
- The button switches from `ButtonYellow` (incomplete) to `ButtonYellowDark` (all sections done), keeping `OnButtonYellow` as the content color.
- Completion is driven by the per-hub section sets already persisted in `UserPreferences` (`first_steps_sections`, `i_am_not_like_you_sections`, `workout_sections`, `abacus_sections`, `yupana_sections`).
- A hub's `SectionIds` list must match **exactly** the sections whose internal buttons record completion via `mark[Hub]SectionCompleted(...)`. Never include a section that cannot be completed, or the main button would never turn dark.
- Implementation pattern (as in `IndexScreen.kt`):
  1. Define a `private val <hub>SectionIds = listOf(...)` for each hub listing every markable section.
  2. Collect each completed flow with `preferences.completed<Hub>Sections.collectAsState(initial = emptySet())`.
  3. Derive the completed flag from the observed state: `val <hub>Done = <hub>SectionIds.all { it in completed<Hub> }`.
  4. On the hub button, set `containerColor = if (<hub>Done) ButtonYellowDark else ButtonYellow`.
- Do not gate the main-screen button color on `LevelGroupController.allCompleted`: it reads a `MutableStateFlow` that Compose does not observe, so the color would not refresh after the persisted state loads. Always derive the flag from a `collectAsState`-observed set.
- When a new section/button is added to a hub, the section must record completion in its exercise screen (via `mark[Hub]SectionCompleted`) **and** be added to the corresponding `<hub>SectionIds` list on the main screen — otherwise the main button never reflects full completion.
- **Whenever a new button/class is added inside a hub, reset the hub's main-screen color.** Add the new section id to the hub's `<hub>SectionIds` list so the main button returns to `ButtonYellow` (incomplete) until the new class is completed — even if the user had already finished every previous section. Forgetting this leaves the button stuck in `ButtonYellowDark` after a new task is added.
- The rule only applies to buttons that lead to real hubs; buttons without internal screens (e.g. unimplemented placeholders) keep a static color.
- **The code is the only source for these lists.** Read the `<hub>SectionIds` lists in `IndexScreen.kt` (and the public section-id list of hubs outside Fundamentals, see **Subject Hubs Outside Fundamentals**) instead of copying them here.
- A lesson whose button moved to another hub records completion in the new hub, and `UserPreferences` must migrate completions recorded by older versions (see `migrateMovedAbacusLessonsToAnotherWayToCount()`).
- Classes that have a route but no hub button yet must not be listed in any `<hub>SectionIds`; add them when their button is wired into the hub.

## Reset Classes Menu

- **Every hub screen** (First Steps, I Am (Not) Like You, Workout, Abacus, Yupana, Road to Somewhere, Running and Growing) **and the subject home** (`SubjectsScreen.kt`) must include a "Reset Classes" menu so users can restart all progress. `IndexScreen.kt` (the Fundamentals hub) keeps its own menu too.
- The menu appears as a 3-dot icon (`Icons.Default.MoreVert`) on the right side of the top app bar (or top-right corner for `SubjectsScreen`).
- Tapping the icon opens a `DropdownMenu` with a single item: "Reset Classes" (`s.common.resetClasses`).
- Tapping "Reset Classes" opens an `AlertDialog` confirmation with the message `s.common.resetClassesMessage`. The user must confirm (OK) or cancel.
- On confirmation, call `scope.launch { preferences.resetAllClasses() }` which clears all hub sections, claimed levels, and awarded screens in `UserPreferences`.
- Implementation pattern (as in the hub screens):
  1. Add `import androidx.compose.material.icons.filled.MoreVert`.
  2. Add state vars: `showResetMenu` and `showResetDialog` (both `remember { mutableStateOf(false) }`).
  3. In the top bar `Row`, after the title, add `Spacer(Modifier.weight(1f))` then a `Box` containing the `IconButton` + `DropdownMenu`.
  4. After the main layout (outside the `Column`/`Box`), render an `AlertDialog` when `showResetDialog` is true, with `confirmButton` calling `preferences.resetAllClasses()` and `dismissButton` closing the dialog.
- The strings `resetClasses` and `resetClassesMessage` are defined in `AppCommonStrings` with translations in `UiStrings.kt` (`EnStrings`/`PtStrings`/`EsStrings`). Access them via `s.common.resetClasses` and `s.common.resetClassesMessage`.
- **When creating a new hub screen for a main-screen button, always include this menu.** Do not omit it — every hub must allow users to reset their progress. Also add the `HubPreviousButton` at the end of its buttons (see **Hub Previous Button**).

## Hub Previous Button

- **Every hub screen must end its button list with a "Previous" button** that returns to its parent screen, so users can always walk back, one hub at a time, up to the Knowledge screen (the subject home, `SubjectsScreen.kt`). This covers the Fundamentals hub (`IndexScreen.kt`), the subject hubs (Physics, Chemistry), and every hub they open (Who Am I, First Steps, Workout, Abacus, Yupana, Returning, Scientific Method, etc.). The Knowledge screen itself has no such button.
- **Whenever a new hub screen is created, add this button.** Do not omit it.
- Always reuse the shared `HubPreviousButton(onClick = onNavigateBack)` composable (`app/src/main/java/com/historytracers/app/ui/components/HubPreviousButton.kt`). It has the same look as the "Previous" button of the Next Level screen (`CongratulationScreen.kt`): green `FilledTonalButton` (`Color(0xFF4CAF50)` container, `Color.Black` content), `Icons.AutoMirrored.Filled.ArrowBack` before the bold `s.common.previous` label. Never create a new string or a custom copy of the button.
- Placement: it is the **last** item inside the hub's scrolling button column, right after the last hub button (and its label, e.g. the final "Next Level" flag), separated by `Spacer(Modifier.height(32.dp))` (or the column's own `spacedBy` gap). It scrolls with the buttons; never pin it to the bottom of the screen or put it in an overlay.
- Its `onClick` is the hub's existing `onNavigateBack`, which `AppNavigation.kt` wires to pop back to the parent route (`Screen.Index` for Fundamentals hubs, `Screen.Physics` for Scientific Method, `Screen.Subjects` for Fundamentals/Physics/Chemistry). A new hub must wire `onNavigateBack` the same way.

## Latest Addition (Main Menu)

- The main menu (drawer) must always contain a "Latest addition" entry (`Screen.LatestAddition` → `LatestAdditionScreen.kt`), so users get one-tap access to the newest content.
- `LatestAdditionScreen` lists the **5 most recently added screens**, with the latest always on top. The list is a hardcoded ordered list in `LatestAdditionScreen.kt`; it is **not** derived at runtime.
- Each entry is a button that navigates directly to that screen. It must **not** mark the section completed on tap — completion is written only by the lesson's own genuine terminal condition or conclusion screen. Its color switches from `ButtonYellow` to `ButtonYellowDark` when that section is completed, exactly like internal buttons.
- Each entry's `sectionId` must be a real section key recorded via `mark[Hub]SectionCompleted(...)` and must also be present in the corresponding `<hub>SectionIds` list on the main screen (`IndexScreen.kt`).
- **Whenever a new screen is added to the app, update the list:** insert the new screen at the top and drop the oldest, so the screen always shows exactly the 5 most recent screens.
- The current list is the one in `LatestAdditionScreen.kt`; do not copy it here.

## New Main-Screen Buttons (Sun Badge)

- Whenever a new, fully functional (complete) button is added to the main screen (`IndexScreen.kt`), it must:
  - show a sun icon (`Icons.Filled.WbSunny`) in its **top-right corner** to flag it as new;
  - return to the normal (light) `ButtonYellow` color, overriding the completed/dark state, until the user accesses it;
  - hide the sun once the user taps the button. The "seen" state is persisted per hub in `UserPreferences.seenNewHubs` (`markNewHubSeen(hubId)`), so the sun stays hidden on later visits.
- Implementation pattern (as in `IndexScreen.kt`):
  1. Add the new hub's id to the `newHubIds` set at the top of `IndexScreen.kt`.
  2. Compute `val <hub>New = isNewHub("<hubId>", seenNewHubs)`.
  3. Wrap the button in a `Box(modifier = Modifier.padding(horizontal = 32.dp))`, put the button inside, and render `NewHubSunBadge()` (a `BoxScope` composable aligning `TopEnd`) only when `<hub>New` is true.
  4. Set `containerColor = if (<hub>New) ButtonYellow else if (<hub>Done) ButtonYellowDark else ButtonYellow`, where `<hub>Done` is derived from the `collectAsState`-observed set (see **Main Screen Hub Completion Colors**).
  5. In the button's `onClick`, call `scope.launch { preferences.markNewHubSeen("<hubId>") }` when `<hub>New` before navigating.
- When a hub is no longer considered "new", remove its id from `newHubIds`; no data migration is needed — the persisted `seenNewHubs` set simply stops being consulted for that hub.
- The rule applies only to main-screen buttons; it does not apply to internal hub buttons or the "Latest addition" entries.

## Return-to-Hub Buttons

- **The back arrow beside the title always leaves the class and returns to the class's own hub**, from any of its screens, never to Latest Addition, even when the class or game was opened from there. In `AppNavigation.kt`, wire `onNavigateBack` to `navController.popBackToOrigin(Screen.<Hub>.route, fallback = Screen.<Hub>.route)`; never pass `Screen.LatestAddition.route` to it and never use a bare `popBackStack()` for a class's back arrow.
- **Every multi-screen group launched from a hub (principal/main screen) must end with a button on its last screen that returns directly to that hub.** Single-screen games and exercises launched from a hub need one too (see **Single-screen games** below); only single screens that are not games (e.g. Settings, About) are exempt.
- **All `common/src/smartphone/*/` lessons (sm_game):** every lesson whose content is loaded from `common/src/smartphone/{en-US,pt-BR,es-ES}/<uuid>.json` and is launched from a hub must have this button. A lesson group is the set of Android screens produced from one smartphone JSON `<uuid>`; the button belongs on the group's final content screen (its `Conclusion`/`Decision` screen, i.e. the screen that uses the JSON's last content entry). This applies to every hub (First Steps (Counting), I Am (Not) Like You, Workout, Abacus, Yupana, Road to Somewhere, Running and Growing, Where Are We From, Another Way to Count), and because the content is shared across locales, add/verify it for all three languages at once. Single-screen games launched from a hub (e.g. Sequence Game, Building Game) follow the **Single-screen games** rule below instead.
- **First Steps (Counting):** always add this button to the last screen of each multi-screen group launched from it (e.g. Socrates Conclusion, Learning in Layers Conclusion, How Do I Learn Decision, My Hands Conclusion).
- **Generic rule (any hub):** the same applies to groups launched from Workout, Abacus, Yupana, or any other hub — whenever a group has 2+ screens, add the return-to-hub button to its last screen.
- **Single-screen games:** every single-screen game or exercise launched from a hub (Sequence Game, Building Game, Clap, Feet and Hands, the abacus/yupana practice screens, the abacus writing screens, Calculi, Greater or Smaller, the Practicing Subtraction screens, The Result Is, etc.) must show the same green return button, and it must be visible without scrolling the page.
  - Never add the button inside the game's own layout. In `AppNavigation.kt`, wrap the screen call in `GameReturn(navController, ReturnHub.<Hub>, Screen.<Hub>.route) { <Game>Screen(...) }`. `GameReturn` uses `GameWithReturnButton` (`app/src/main/java/com/historytracers/app/ui/components/ReturnToHubButton.kt`), which gives the game the remaining height as its own measured child and puts `ReturnToHubButton` in a slim bar with the page background below it, so the button never covers the board, the game's buttons or the Sources menu.
  - The button returns to the hub the user tapped to open the game and is labeled with that hub's title. `GameReturn` reads the previous back-stack route and looks it up in `gameOriginHubs`. The `ReturnHub`/`Screen.<Hub>` arguments are used when the game was not opened from a hub (Latest Addition, or the restored start screen). When a game can be opened from a new hub, add that route to `gameOriginHubs` and a matching `ReturnHub` entry, with its label from an existing hub title string, to `returnHubLabel`.
  - Because the game loses the bar's height (about 56 dp), size it from `BoxWithConstraints` (never `screenHeightDp`) so its buttons and main element still fit, and re-check it at a large font scale, on a small phone and in landscape.
  - Games that already have their own return button in their layout (e.g. Odd or Even? (The Game), the Multiplication Table games, Practicing Addition (Road)) keep it and are not wrapped.
- Implementation pattern (used in `SocratesScreens.kt`, `LearningInLayersScreens.kt`, `HowDoILearnScreens.kt`, `MyHandsScreens.kt`):
  1. Add an optional `onNavigateTo<Hub>` callback (e.g. `onNavigateToFirstSteps: (() -> Unit)? = null`) to the shared loader composable and to its last-screen wrapper, passing it through. Non-last screens leave it unset so the button does not render.
  2. In the loader, below the Previous/Next `Row`, render the button only when the callback is non-null:
     - A green `FilledTonalButton` using `ButtonDefaults.filledTonalButtonColors(containerColor = Color(0xFF4CAF50), contentColor = Color.White)` (same style as Previous/Next).
     - Label it with the hub's localized title (e.g. `val hts = hubTitleStringsForLanguage(LocalAppLanguage.current)` then `Text(hts.firstSteps)`). Reuse the existing hub title string; do not create a new string for the label.
     - Precede it with `Spacer(Modifier.height(16.dp))`.
  3. In `AppNavigation.kt`, wire the callback to pop back to the hub route: `if (!navController.popBackStack(Screen.<Hub>.route, false)) { navController.navigate(Screen.<Hub>.route) { popUpTo(0) { inclusive = true }; launchSingleTop = true } }`.

## Automated Tests

- **The automated tests run only when a new release is made**: `bundleRelease` runs them first and stops when one fails. Do not run them after ordinary changes, and do not attach them to debug builds, pushes or pull requests; run `.\gradlew.bat testDebugUnitTest` by hand only when the user asks or when the tests themselves change. The tests live in `app/src/test` and need no phone or emulator. They do not replace the checks on the emulator (layout, responsiveness).
- New lessons, strings files and languages are found automatically; do not list them in the tests. Add a test when a change brings a new rule or corrects an error that a test could have caught.
- When a test fails, correct the app or the lesson, not the test. Change a test only when the rule itself changed.
- The `KNOWN_...` lists and the `@Ignore` tests record problems that already existed. Remove the entry when the problem is corrected; never add one to make new work pass.
- When a hub label is kept in a strings file of its own, add it to `hub buttons have the title of the class they open` in `TranslationsTest.kt`.

## Audio Buttons

- **Every screen in a newly added group of screens must have an audio button**, except the main screen (`IndexScreen.kt`), which has no title bar. This applies to all `sm_game` content screens and to single-screen JSON intros.
- Audio files are hosted online and follow the pattern `https://www.historytracers.org/audios/{lessonUuid}_{contentUuid}_{language}.ogg`:
  - `lessonUuid` = the smartphone lesson JSON UUID (the `SMARTPHONE_GAME_FILE` / `GAME_FILE` / `<FEATURE>_SMARTPHONE_FILE` constant).
  - `contentUuid` = the `SMGameContent.id` of the screen (the `contentId` parameter).
  - `language` = the active `LocalAppLanguage.current` (`en-US`, `pt-BR`, or `es-ES`).
  - Example: `https://www.historytracers.org/audios/fe5132a9-fd92-4978-977d-198a9eb12bd5_f756d757-e974-4dee-a922-536bfabec380_pt-BR.ogg`.
- Never build the URL or create a `MediaPlayer` inside a screen. Always reuse the shared `ScreenAudioButton` composable in `app/src/main/java/com/historytracers/app/ui/components/ScreenAudioButton.kt`:
  ```kotlin
  ScreenAudioButton(
      lessonId = SMARTPHONE_GAME_FILE,
      contentId = contentId
  )
  ```
- Placement pattern in the screen's top bar:
  - Constrain the title so the button never overflows: add `maxLines = 1`, `overflow = TextOverflow.Ellipsis`, and `modifier = Modifier.padding(start = 8.dp).weight(1f)` to the title `Text`.
  - Place `ScreenAudioButton` immediately after the title `Text`, at the right side of the top bar.
  - Add the imports `com.historytracers.app.ui.components.ScreenAudioButton` and `androidx.compose.ui.text.style.TextOverflow` when missing.
- For single-screen JSON intros that load the first content directly (not through a `contentId` parameter), capture the id from the JSON (`firstContentId = content?.id`) and render the button only when it is non-null.
- `ScreenAudioButton` already handles the behavior:
  - builds the URL with the active language;
  - checks connectivity and shows `s.common.audioOfflineMessage` when offline;
  - streams the audio with `MediaPlayer`, toggles play/stop, shows `s.common.audioErrorMessage` on failure, and releases the player when the screen is disposed.
- The strings `audio`, `audioOfflineMessage`, and `audioErrorMessage` live in `AppCommonStrings` with translations in `UiStrings.kt`. Reuse them; do not add per-screen audio strings.
- Kotlin-only screens with no lesson/content UUID pair (for example a pure UI screen that has no narration) are out of scope and must not show an audio button.
- **Per-screen narration for Kotlin-ported lessons — never leave `contentId = null` on a multi-screen group.**
  - Audio is produced by the content software from `common/src/smartphone/{en-US,pt-BR,es-ES}/<lessonUuid>.json`. **Never hand-create, copy, edit or regenerate the generated `audios/{lessonUuid}_{contentUuid}_{lang}.txt` or `.ogg` files.** The agent's job is to create/update the smartphone JSON and wire the screen to its content UUID; the publisher/TTS software generates the audio.
  - A Kotlin screen group ported from a web class often plays one class-wide narration on every screen because each `ScreenAudioButton` passes `contentId = null`. For any group with 2+ screens that is a bug: each screen must play its own content narration.
  - Fix procedure:
    1. Check whether `common/src/smartphone/{en-US,pt-BR,es-ES}/<lessonUuid>.json` exists.
    2. If it is missing, create it in all three locales with `"type": "sm_game"`, `"sources": ["<lessonUuid>"]`, and one `content` entry per Android screen. Give each entry a real UUID `id`, link the entries with `next`/`prev`, and put in `text` exactly the text the screen shows (title heading followed by the body) in that language. Use the matching `historytracers/lang/{lang}/<lessonUuid>.json` class file as the wording reference, but keep the text identical to the Android screen's strings.
    3. If the JSON already exists, reuse its `content[].id` values. Do not create a second JSON or new UUIDs.
    4. Add one constant per content UUID in the screen file (for example `RULES_ID`, `GAME_ID`) and pass it to `ScreenAudioButton(lessonId = <lessonUuid>, contentId = <contentId>)` on the matching screen.
    5. Never use class section ids (`SECTION_rules`, `SECTION_game`, …) as `contentId`: they are not UUIDs and do not follow the `UUID_UUID_LANG` pattern.
  - **The audio must be compatible with the screen:** the JSON `text` must match what the screen renders (same title, body and language), and when a screen's text changes the JSON must be updated in all three locales. This prevents the narration from describing missing or different content.
  - The smartphone JSONs live in the `common` submodule, which the audio software reads. When working locally, keep the `common/src/smartphone` copies used by the app, the website and the common build in sync.
- **Next Level screens:** every screen that shows a "Next Level" button must also show the shared Next Level narration button in its top bar. Reuse the single shared smartphone source for all levels; never create a per-level smartphone JSON or audio file:
  - Lesson UUID: `4d9e6b2a-1f3c-4c7e-9a51-8b6f2d0e7a13`
  - Content UUID: `b7c2e4f1-6a90-4d38-8f52-3e1a9c7d6b24`
  - Add `ScreenAudioButton(lessonId = NEXT_LEVEL_AUDIO_LESSON_ID, contentId = NEXT_LEVEL_AUDIO_CONTENT_ID)` to the top bar. Both constants are defined as public top-level constants in `CongratulationScreen.kt`, so any screen can reuse them; never redeclare the UUIDs elsewhere.
  - The shared `CongratulationScreen` already renders this button. New Next Level screens must either navigate to that shared screen or add the same audio button to their own top bar.
  - The narration source is the shared smartphone screen at `common/src/smartphone/{en-US,es-ES,pt-BR}/4d9e6b2a-1f3c-4c7e-9a51-8b6f2d0e7a13.json`. Update all three language files only when the Next Level narration text changes; the audio software regenerates the narration from the JSON — never generate or copy the audio files manually.
- **Whenever a new lesson group is created, verify the audio button on every screen in all three languages** — switch the app language and confirm the URL uses `en-US`, `pt-BR`, and `es-ES` respectively.

## Porting a JS Abacus App to Android

When porting a JS abacus-based tutorial/game from the `historytracers/js/` and `historytracers/lang/*/` repos to an Android Compose screen, follow this checklist:

### 1. Extract messages from the JSON files
- Read all three locale JSON files (`en-US/*.json`, `pt-BR/*.json`, `es-ES/*.json`) to extract user-facing strings.
- Look in the `"text"` array of the `SECTION_game` section for `<span id="txt_*">` elements — these are the messages.
- Map each `txt_*` id to a Kotlin string field using the pattern `sbw*` (or whatever prefix matches the screen name, e.g. `mw*` for multiplication).
- Preserve all emojis and formatting exactly as in the JS source.

### 2. Add strings to a screen string file
- Create `app/src/main/java/com/historytracers/app/ui/features/<Screen>ScreenStrings.kt` with a data class, `En/Pt/Es` value objects, `LocalXxxScreenStrings`, and `xxxScreenStringsForLanguage(language)` (model after an existing screen string file).
- Add values for all three locales.
- Use `%d` / `%s` format specifiers (Kotlin style) instead of JS `{placeholder}` syntax.
- In the screen composable, resolve them with `val xs = xxxScreenStringsForLanguage(LocalAppLanguage.current)`.

### 3. Create the screen file
- Model after an existing similar screen (e.g. `MultiplyingWithAbacusLevel2Screen.kt` or `MultiplyingWithoutLimitsScreen.kt`).
- The structure is:
  - Constants (`COLUMNS`, `SOROBAN_UPPER`/`LOWER`, `SUANPAN_UPPER`/`LOWER`, `MAX_DIGIT_LEVEL`, `MIN_DIGIT_LEVEL`)
  - Column state data class (upper/lower beads, normalize)
  - Value conversion function
  - Exercise generation (level-based number ranges)
  - Step building function (modeled after the JS `buildStepsForNumbers`)
  - Composable screen with:
    - Top bar (back + title)
    - Instruction text, level badge, exercise display (`{a} − {b} = ?`)
    - Soroban/Suanpan mode toggle
    - Abacus Canvas (with drawing functions renamed to `drawSbw*`)
    - Value display panel
    - Step instruction and step status
    - Buttons (New Exercise, Next Step, Next Level)
    - Feedback messages (correct, perfect, congrats, last level)
    - Sources menu (with correct UUID link)
- Copy the drawing functions (`draw*Background`, `draw*Frame`, `draw*Rod`, `draw*ColumnBeads`) from an existing screen and rename with the new prefix.
- Copy the tap handler and rename accordingly.
- The congratulation/feedback messages must be placed BELOW the buttons (not above).
- The Sources menu must be hidden when `finalCongratsShown` is true.
- The abacus must be frozen (`stepCompleted` in `pointerInput` keys) when a step is completed.

### 4. Wire navigation
- Add a `data object` route in `Screen.kt`.
- Add the import and composable block in `AppNavigation.kt` (with back-navigation to the hub screen).
- Add the `onNavigateTo*` parameter to the hub screen (`AbacusScreen.kt`) and wire it to the button's `onClick`.
- Optionally add the section completion key to `UserPreferences.kt` and add a `LevelGroupController` entry.

### 5. Build & verify
- Run the build script to ensure compilation succeeds.
- Fix any unresolved references (missing strings or imports).

## Calendar-Aware Dates

- **Every `<htdateN>` placeholder must be rewritten whenever the user changes the calendar in configuration.** Never render a stored date as-is; always convert it to the currently selected calendar.
- The dates come from the `HTText.date_time` vector (Java field `HTText.fillDates`), indexed by N. Replace each `<htdateN>` with `DateUtils.formatDate(dates, calendar, common)`.
- The active calendar is exposed through the `LocalAppCalendar` composition local (`app/src/main/java/com/historytracers/app/ui/UiStrings.kt`), provided by `AppNavigation.kt` from the persisted `preferences.calendar`. The active language strings are `LocalUiStrings.current.common`.
- Implementation pattern (used in `SharedOriginScreens.kt`, `RunningAmongNumbersScreens.kt`, `HistoricalEqualityScreens.kt`, `HistoricalEqualityPyramidsScreens.kt`):
  1. Make the resolve function `@Composable` (all its call sites are already inside composables) and read the locals inside it:
     ```kotlin
     @Composable
     private fun resolveDatePlaceholders(text: String, dates: List<HTDate>?): String {
         if (!text.contains("<htdate")) return text
         val common = LocalUiStrings.current.common
         val calendar = LocalAppCalendar.current
         var result = text
         DateUtils.formatDate(dates, calendar, common)?.forEachIndexed { index, formatted ->
             result = result.replace("<htdate$index>", formatted)
         }
         return result
     }
     ```
  2. Import `com.historytracers.app.ui.LocalAppCalendar` and use `LocalUiStrings.current.common`.
- `DateUtils.formatDate(...)` (`app/src/main/java/com/historytracers/app/ui/components/DateUtils.kt`) performs the conversion and must always receive the active `calendarId` plus `AppCommonStrings`:
  - Gregorian full date → converted day/month/year; Gregorian year-only → converted year.
  - Julian selected → Julian Day number followed by the localized `dateJulianDays` string (matches the website's "Julian (Days)").
  - Mayan / Extended Mayan → full count.
  - Negative years use the localized `bce` label.
  - `unix` and `julian` epoch `date_type`s are also handled.
- **Direct date fields must also follow the calendar**, not only `<htdateN>` placeholders. Example: family/person birth and death dates in `ContentScreen.kt` (`DateUtils.formatDate(it, calendar, s.common)`).
- The new global strings `dateJulianDays` and `bce` live in `AppCommonStrings` with translations in `UiStrings.kt` (`EnStrings`/`PtStrings`/`EsStrings`). Reuse them; do not hardcode the JD suffix or the BCE label.
- **Weekday names must follow the selected calendar too.** The four-week calendar figure (`CalendarWeeksFigure` in `app/src/main/java/com/historytracers/app/ui/components/CalendarWeeksFigure.kt`) reads `LocalAppCalendar` and shows the calendar's own day names (Islamic: Ahad..Sabt, Hebrew: Rishon..Shabbat, Persian/Shaka: Shanbeh..Jomeh, Indian civil: Ravivara..Shanivara, Javanese: Ahad..Setu); for calendars that share the ordinary week it falls back to the localized short names of the app language. Never hardcode "Sun..Sat".

## Creating Screens from Smartphone Game JSON (sm_game)

When building screens from `historytracers/lang/{lang}/smartphone/<uuid>.json` files (parsed by `SMGameFile`/`SMGameContent` in the `common` module, `type = "sm_game"`), follow this checklist:

### 1. Understand the data model
- `SMGameFile` has `title` and `content` (list of `SMGameContent`). Each `SMGameContent` is one screen, identified by its `id`.
- Fields to handle per content: `text` (list of `HTText`), `answer` (expected Yes/No answer or null), `smile` (values like `"thinking"`, `"happy"`, `"nerd"`, `"shocking"`, `"party"`, `"inlove"`; see the emoji mapping below), `source_menu` (list of `HTSource`), `score`, and the position in the `content` vector drives next/prev navigation.
- `HTText.format` is `"markdown"` or `"html"` — render markdown text with `MarkdownText` (`#### heading` → bold title, `===x===`/`**x**` → bold, `*x*` → italic); other formats use `TextRenderer`.
- **`<img>` tags must be rendered as actual images, never shown as raw text.** `HTText` with `format == "html"` may contain `<img src="...">` tags. `TextRenderer` handles this automatically: it splits the HTML, renders non-tag segments as `Text`, and renders each `<img>` with Coil's `AsyncImage` (`ContentScale.Fit`, `HTText.imgdesc` as content description). When a screen renders HTML, always route it through `TextRenderer` (do not pass `<img>` blocks to a plain `Text`).
- **Keep screens scroll-free: images must be responsive.** Prefer layouts that fit on a single phone screen without scrolling, keeping the navigation buttons (Previous/Next) visible. In particular, when a screen's `<img>` is large (e.g. a full-width photo), do not rely on `TextRenderer`'s fixed 480dp max height — render the image through a dedicated responsive composable that caps its height to a fraction of the screen (e.g. `LocalConfiguration.screenHeightDp * 0.4f` with `ContentScale.Fit` and full width), keyed to that screen's `contentId`, so the buttons stay on screen without scrolling. Both `ResponsiveImage` and `TextRenderer` also shrink further when the page still overflows (see the `lessonScrollState` rule under **Responsive Layout Rules**).
- **Image captions** (the text block that follows an `<img>`): a markdown line that starts with a single `*` (a closing `*` is optional) and contains no other asterisks (e.g. `*Image taken during a visit to ...` or `*Image made by the Taï Chimpanzee Project*`) is an image caption. `MarkdownText` renders it centered (`TextAlign.Center`), italic (`FontStyle.Italic`), and smaller than the normal body text (`bodySmall`), stripping the outer `*`s. Keep this convention in the JSON: captions must start with a single `*`.
- **Keep HTML tables inside a `<div>`** (with their caption) so the WebView body flex does not place the table and its caption side by side.
- **Images bundled with the app** (instead of downloaded) go under `app/src/main/assets/` and must be mapped in `LocalAssetImages.kt`.
- `HTSource` has `text` (menu label) and `page` (URL). When `page` starts with `"index.html"`, prefix it with `"https://www.historytracers.org/"`.

### 2. Smartphone game JSON comes from the common submodule
- The smartphone game JSONs are the single source of truth in `historytracers/lang/{en-US,pt-BR,es-ES}/smartphone/<uuid>.json`. They are bundled into the app from the `common` submodule: after the user updates them in the `historytracers` repo, sync the `common/` submodule so the files are at `common/src/smartphone/{lang}/<uuid>.json`.
- `app/build.gradle.kts` adds `common/src/smartphone` as an assets source directory, so the JSONs are bundled at the asset root as `{lang}/<uuid>.json`.
- Load with `ContentRepository.loadAndParse("${LocalAppLanguage.current}/<uuid>")` (no `smartphone/` prefix, no `lang/` prefix) and handle `ContentResult.SMGame` / `ContentResult.Error`.
- Do not copy smartphone JSONs into `app/src/main/assets/` — that would create duplicates of the common submodule files.

### 3. Keep Gson mapping in sync (common module)
- JSON uses snake_case (`source_menu`); Java fields need matching annotations — `SMGameContent.sourceMenu` requires `@SerializedName("source_menu")`. When editing `common/src/android/.../com/historytracers/common/*.java`, update the Go counterpart in `common/src/go/data-type.go` in sync.

### 4. Create the feature strings file
- Create `app/src/main/java/com/historytracers/app/ui/features/<Feature>ScreenStrings.kt` (shared across the feature's screens): data class, `En/Pt/Es` objects, `LocalXxxScreenStrings`, `xxxScreenStringsForLanguage(language)`, translations in all three locales.
- Lesson text comes from the JSON; only UI chrome strings (title, etc.) go in the strings file; the Yes/No messages are shared (see step 5).

### 5. Create the screens file
- Create one file with a public composable per `SMGameContent` delegating to a shared private loader composable keyed by `contentId`.
- Each screen must include:
  - Top bar (back arrow + title) using `s.common.*`.
  - **Audio button: every screen must render `ScreenAudioButton(lessonId = <lessonId constant>, contentId = contentId)` in the top bar, to the right of the title.** Constrain the title with `maxLines = 1`, `overflow = TextOverflow.Ellipsis`, and `weight(1f)`. See **Audio Buttons**.
  - **A content title: the first markdown `text` entry must start with a `#### <Title>` heading followed by a blank line** (question screens included). See **Screen Title Rules**. Add it in all three locales (`en-US`, `pt-BR`, `es-ES`).
  - Text rendered via `MarkdownText` when `format == "markdown"`, else `TextRenderer` (this renders any `<img>` tags as images). Markdown lines starting with a single `*` are image captions and are automatically styled centered/italic/smaller by `MarkdownText`.
  - Green buttons (`#4CAF50` container, `Color.White` content) everywhere buttons act on the game flow:
    - Previous/Next use `ButtonDefaults.filledTonalButtonColors(containerColor = Color(0xFF4CAF50), contentColor = Color.White)`.
    - Previous shows `Icons.AutoMirrored.Filled.ArrowBack` before the label, Next shows `Icons.AutoMirrored.Filled.ArrowForward` after the label. Show them according to the `content` vector position (first screen: only Next; middle screens: both; last screen: only Previous).
  - When `answer != null`: call the shared `AnswerSection(content = content, onAnswered = { points -> award(points) })` (`app/src/main/java/com/historytracers/app/ui/components/AnswerSection.kt`). It draws the green Yes/No buttons, shows the result once (no retry) and computes the points (see **Scoring**). A question that does not come from a lesson JSON uses `YesNoQuestion` from the same file.
    - **Never copy the Yes/No buttons, the result messages or the points calculation into a screen file**, and never declare `wrongAnswerMessage`/`scoreDoubledMessage` in a screen's strings file: both live once, in all three languages, in `AppCommonStrings` (`s.common.wrongAnswerMessage`, `s.common.scoreDoubledMessage`). To correct them, edit `UiStrings.kt` only.
    - Only when a question needs its own explanation for a wrong answer, add that text to the screen's strings file and pass it as `wrongAnswerMessage = xs.wrongAnswerMessage`.
  - **Yes/No placement (one pattern for the whole project):** the Yes/No buttons and their result message always come immediately below the question text, never next to the Previous/Next buttons. Order: question text → Yes/No (`AnswerSection`) → Previous/Next → return-to-hub button. The answer section sits in the same scrolling body as the text and the buttons (see **Responsive Layout Rules**), centered in a `Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally)`.
  - When `smile` is non-empty: smile emoji at `Alignment.BottomEnd`. Map smile values with a `smileEmoji(smile)` helper: `"thinking"`/`"think"` → 🤔 (`\uD83E\uDD14`), `"happy"` → 😊 (`\uD83D\uDE0A`), `"nerd"` → 🤓 (`\uD83E\uDD13`), `"shocking"`/`"surprise"` → 😲 (`\uD83D\uDE32`), `"party"` → 🥳 (`\uD83E\uDD73`), `"inlove"` → 😍 (`\uD83D\uDE0D`); default to 😊 for any other value.
  - **Always use the `source_menu` array to populate a Source menu on screen** whenever `source_menu` is present (not `null`) — do not hardcode sources and do not skip the menu. Render a Sources menu at `Alignment.BottomStart` with a book icon + `s.common.sources` label; tapping it shows one first-level `DropdownMenuItem` per source (label = `source.text`) each opening a Copy URL / Go to URL submenu using the (prefixed) `source.page`.

### 6. Scoring
- Award each screen's default `score` as soon as the user reaches it (arrival award) — every screen, including question screens.
- For question screens, additionally award based on the user's answer:
  - Correct answer → the full `score` value.
  - Wrong answer → half of it (`score / 2`), never less than 1, because the shared message promises a point.
  - `AnswerSection` already applies both rules; the screen only passes the points to its `award` function.
  - Example: a question with `score = 2` gives +2 on arrival, then +2 on a correct answer or +1 on a wrong answer.
- `onScoreChanged` sets an absolute value, so accumulate awards per screen: `val initialScore = remember { currentScore }`, keep a `totalAwarded` counter, and call `onScoreChanged(initialScore + totalAwarded)` for every award (arrival and answer).

### 7. Wire navigation
- Add one `data object` route per content in `Screen.kt`.
- Add imports and composable blocks in `AppNavigation.kt`; wire back → hub and `onNavigatePrev`/`onNavigateNext` between the screens. Add the routes to the `simpleRoutes` set.
- In the hub screen add an `onNavigateTo*` parameter and call it from the exercise button's `onClick`, marking the section complete there too.

### 8. Build & verify
- Run `.\gradlew.bat assembleDebug` and fix unresolved references.
- Confirm the JSON was bundled under `app/build/intermediates/assets/debug/mergeDebugAssets/{lang}/<uuid>.json`.
