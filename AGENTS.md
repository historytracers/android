## Line Ending Rules

- Always use LF line endings when creating or editing files. Never use CRLF. The repo enforces this via `.gitattributes` (`* text=auto eol=lf`); a CRLF working copy triggers git warnings and creates diff noise.

## Commit Rules

- Never commit, amend, or push anywhere — including inside git submodules such as `common/`. Leave all edits as uncommitted working-tree changes in both the parent repo and any submodule.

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
- **Global texts** (back, next, score, sources, originalText, copyUrl, goToUrl, newExercise, nextStep, nextLevel, number, value, write, etc.) are declared in `AppCommonStrings` (`app/src/main/java/com/historytracers/app/ui/UiStringGroups.kt`) with translations in `UiStrings.kt` (`EnStrings`/`PtStrings`/`EsStrings`). Access them via `s.common.*` from `LocalUiStrings.current`.
- **Feature-shared strings** (used by 2+ screens of one feature) live in `app/src/main/java/com/historytracers/app/ui/features/*Strings.kt` (e.g. `HubTitleStrings`, `YupanaSharedStrings`, `BodyExerciseStrings`, `AbacusWriteStrings`, `PracticingAdditionStrings`, `MwStrings`, `SbwStrings`, `PlaceValueStrings`, `MiscStrings`). Each file defines a data class, `En/Pt/Es` objects, `LocalXxxStrings`, and `xxxStringsForLanguage(language)`.
- **Screen-specific strings** (used by exactly one screen) go in the screen's own `<Screen>ScreenStrings.kt`, never into a shared file or `UiStrings.kt`.
- Each screen's strings file must follow the same structure: a data class, `En/Pt/Es` value objects, `LocalXxxScreenStrings` (staticCompositionLocalOf defaulting to the `En` object), and `xxxScreenStringsForLanguage(language)`.
- In a screen composable, resolve strings with e.g. `val s = LocalUiStrings.current`, `val xs = clapScreenStringsForLanguage(LocalAppLanguage.current)`, `val bs = bodyExerciseStringsForLanguage(LocalAppLanguage.current)`. Use `LocalAppLanguage.current` (provided by `AppNavigation.kt`) to get the active language.
- When adding new UI text, always provide translations for all three locales: English (`En*`), Portuguese (`Pt*`), and Spanish (`Es*`).
- Brand names that are identical across languages (e.g., "Patreon", "PayPal") still need entries in all three locales for consistency — use the same name in all three.
- Use `%d` / `%s` format specifiers (Kotlin style) for interpolated values.
- **English titles use Title Case.** Screen titles and hub button labels (both the top app bar and the label below each button) must capitalize every word except short function words — articles (`a`, `an`, `the`), conjunctions (`and`, `or`, `but`), and prepositions (`in`, `on`, `at`, `to`, `of`, `for`, `with`, `by`, `from`, `without`) — which stay lowercase. The first and last word are always capitalized. Examples: "Building Game", "First Steps (Counting)", "Learning in Layers", "Multiplying with Yupana", "Complement to 10", "Where Are We From?". This rule applies to English only; Portuguese and Spanish follow their own conventions.

## Screen Title Rules

- **Every screen must show a title.** No screen may begin directly with body or question text without a title above it.
- **sm_game / markdown content screens:** the first markdown `text` entry of every screen must start with a `#### <Title>` heading, followed by a blank line, then the body/question text (e.g. `"#### Let Us Think!\n\n<question>"`). `MarkdownText` renders `####` headings as bold, left-aligned titles. This applies to **all** screens — explanations, conclusions, tables, and especially question screens (`answer != null`), which are the most common offenders. Never rely on `TextRenderer`/HTML to produce a title.
- **Kotlin-built screens:** the top app bar must render the screen's localized title from its own `<Screen>ScreenStrings.kt` (e.g. `xs.title`), and any in-content title must be a left-aligned `Text`.
- **Add the title for all languages.** For sm_game JSON, add the heading to `en-US`, `pt-BR`, and `es-ES` in `common/src/smartphone/{lang}/<uuid>.json`. For Kotlin screens, add the title to the `En`/`Pt`/`Es` objects in the screen's strings file.
- **Use a contextual title** derived from the screen's subject (e.g. "Let Us Think!", "Is There a Limit?", "Counting with Our Feet"), not a bare placeholder. Apply the English Title Case rule above.
- When creating, porting, or reviewing a screen, always inspect every content screen in its JSON for a leading `####` heading and add one if missing; also verify the Kotlin top app bar renders a title. Fix missing titles in all three locales.

## Responsive Layout Rules

- **The whole project must be responsive: every screen, component and game must look and work correctly on any smartphone screen, in portrait and landscape, at any density and font scale.** Never assume one fixed screen size when choosing sizes, spacings or heights.
- **Interactive screens (games, abacus, yupana, multiplication table, exercises; not text lessons, see the lesson rule below): the whole page must never need to scroll just to reach its main content or the navigation buttons.** The navigation buttons (Previous/Next/Back/Next Level/New Exercise, etc.) and the screen's central interactive element (abacus, yupana, multiplication table, figure, board) must be visible as soon as the screen opens. Only the body text may scroll, and only when the screen is genuinely too short to hold it (e.g. very small phones, landscape, or large accessibility font scales).
- **Interactive screens only: never let a child push the buttons off screen.** Give the text block a flexible/weighted container (e.g. `Modifier.weight(1f, fill = false).verticalScroll(rememberScrollState())`) and keep the action buttons and the main interactive area as separately measured children of the root `Column`, so they always keep their space.
- **Abacus games use the compact abacus layout.** Inside `LessonFrame`, create `val abacusFit = rememberAbacusFit(viewportHeight)`, add `.abacusContent(abacusFit)` after the page's `verticalScroll` and replace the canvas `aspectRatio(r)` with `.abacusCanvas(abacusFit, r)` (`app/src/main/java/com/historytracers/app/ui/components/AbacusLayout.kt`): the abacus shrinks, keeping its proportions, until the exercise, the mode selector, the step instruction and the buttons fit without scrolling. Keep the mode selector compact (the 40 dp buttons in one row followed by the selected abacus name) and the action buttons in one `LessonNavRow(spacing = 8.dp)` with `titleSmall` text.
- **Size large visuals relative to the screen**, never with a fixed height that only works on one phone: derive heights from `LocalConfiguration.current.screenHeightDp` (or wrap in `BoxWithConstraints` and use its `maxHeight`/`maxWidth`), and clamp them (e.g. `coerceIn(min, max)`).
- **Make lists, tables and grids fit the space they get.** When a fixed number of items must always be visible (e.g. the 11 multiplications of a table), divide the available height equally among them (`BoxWithConstraints` + row height) and shrink the font/emoji size when the space is tight, instead of letting the list grow and overflow.
- **Scale drawn and emoji-based content** (abacus beads, groups of objects, figures, boards) with the available width/height, and reduce the object size for dense content so it stays inside its panel.
- **Use horizontal scrolling only for deliberately long strips** (e.g. the object selector of the multiplication table). Vertical page scrolling is a fallback, not the default layout.
- **Provide a graceful fallback for very short windows** (landscape, split screen, small phones): when the layout cannot fit everything (e.g. `screenHeightDp` below ~480), fall back to a normally scrolling page instead of squeezing or clipping content — buttons must still be reachable.
- **Lesson buttons are part of the text body, never a fixed region. Buttons must never hide or cut content.** In every lesson screen (sm_game or Kotlin-ported), the text, figures, tables, the Yes/No answer section, the Previous/Next buttons and the return-to-hub button all live in **one** scrolling `Column` (`Modifier.fillMaxSize().verticalScroll(rememberScrollState())`), in that order, exactly like `OddOrEvenClassScreens.kt`, `TheMethodScreens.kt`, `IbnAlHaythamScreens.kt` and `WhichMethodScreens.kt`. The buttons always come after the last line of text, so they can never cover it.
  - **The Sources menu is always at the bottom-left corner of the screen and the smile at the bottom-right**, aligned `BottomStart`/`BottomEnd` in the `Box` around the scrolling `Column`, never in the middle of the page after short text. Give that row the page background (`Modifier.background(MaterialTheme.colorScheme.background)`), so text, figures or sliders scrolling under it never mix with the Sources icon or the smile. End the scrolling `Column` with a spacer as tall as that row, using its **measured** height (`onSizeChanged` on the row, converted with `LocalDensity`), never a fixed dp value: the Sources label and the smile grow with the font scale, so a fixed spacer lets the row cover the last button.
  - **Previous/Next always sit right above the Sources menu.** Give the scrolling `Column` `heightIn(min = <viewport height>)` (from `BoxWithConstraints.maxHeight`) and put `Spacer(Modifier.weight(1f))` between the text/answer and the buttons: on short screens the free space goes above the buttons, so they never float in the middle with a gap below; on long screens they still come after the text.
  - **Reuse the shared frame instead of re-implementing this.** `LessonFrame` (`app/src/main/java/com/historytracers/app/ui/components/LessonFrame.kt`) replaces the `Box(Modifier.fillMaxSize())` around the body: give the scrolling `Column` `.heightIn(min = viewportHeight)`, put the corners on `Modifier.lessonFooter(Alignment.BottomStart/BottomEnd)` (measured, over an opaque strip), end the body with `LessonFooterSpacer()`, and wrap Previous/Next in `LessonNavRow { ... }` (a `FlowRow` that wraps on narrow phones instead of pushing the buttons off screen).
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

- The initial screen is `SubjectsScreen.kt` (route `Screen.Subjects`). It currently shows the **Fundamentals** and **Physics** circular subject buttons, always stacked vertically (one per line, never side by side), (emoji icons inside and a localized tagline below). The Chemistry and Life buttons are intentionally hidden for now; `ChemistryScreen.kt`, its route, the `onNavigateToChemistry` parameter and the strings are kept so the buttons can be restored by adding their `SubjectItem`s back to the `subjects` list.
  - Fundamentals — ⭐ 🧬 ➕ — "Everything Has a Unique Language" (shown)
  - Physics — ⚛️ ⭐ — "The Laws of the Universe" (shown)
  - Chemistry — 🧪 — "Matter and Us" (hidden)
  - Life — 🧬 — "What Is Life?" (hidden)
- `Fundamentals` opens `IndexScreen.kt` (route `Screen.Index`), the Fundamentals hub with the class buttons. Its top bar title is the Fundamentals tagline (`ss.fundamentalsTagline`, for example "Everything Has a Unique Language"), not the word "Fundamentals". It keeps the back arrow to the subject home and the Reset Classes menu in its top bar.
- Physics opens `PhysicsScreen.kt` (route `Screen.Physics`), a hub that currently shows only the **Scientific Method** button (flask and magnifying glass icon `ic_scientific_method`), followed by the hub Previous button. The **From Beginning to Now** button (universe icon `ic_universe_expansion`) is intentionally hidden for now; its strings (`ps.fromBeginningToNow`) and icon are kept so it can be restored by adding its `PhysicsHubButton` back after Scientific Method. Scientific Method opens `ScientificMethodScreen.kt` (route `Screen.ScientificMethod`, strings in `ScientificMethodScreenStrings.kt`), a hub with circular buttons always stacked vertically (one per line, never side by side): one showing a "?" with the label **Which Method?** below it ("Qual método?" / "¿Qué método?"), one showing an eye drawing (`ic_eye`) with the label **The View of Ibn al-Haytham** ("A visão de Ibn al-Haytham" / "La visión de Ibn al-Haytham"), one showing a paper with numbered steps next to a microscope (`ic_the_method`) with the label **The Method** ("O método" / "El método"), one showing a circle and a square (`ic_practicing_method`) with the label **Practicing Method** ("Praticando o método" / "Practicando el método"), and one showing a clock (`ic_nothing_is_forever`) with the label **Nothing Is Forever** ("Nada é para sempre" / "Nada es para siempre"). Nothing Is Forever opens its class (`NothingIsForeverScreens.kt`, strings in `NothingIsForeverScreenStrings.kt`, 8 sm_game screens for ages 7 to 80 teaching that knowledge can change over time: Nothing Is Forever (Socrates from I Know that I Know Nothing and the growing circle of knowledge, Figure 1), Remember the Circle and the Square (the Practicing Method conclusion), A New Way of Looking (modeling clay, continuous transformation, Figure 3), Transform It Yourself! (interactive `SquareToCircleTransformer`: a slider from Square to Circle that rounds the shape's corners from 0% to 50%, like the slider of the website class `ffffd208-eb09-4da3-b516-f8bc695758dd`; shape sized from width and `screenHeightDp`), Homeomorphism (homeomorphic figures, Greek *homoios*/*morphe*, circle vs. 8, Figure 4), Let Us Think! (Yes/No, answer `no`, score 2), Both Are Right!, Conclusion (knowledge can change; knowing it does not weaken conclusions, it keeps the door open to learn more); loaded from `common/src/smartphone/{lang}/966ba5ce-9f7d-4a74-87fc-167a0014acc5.json`, based on the website class `2a2cbd69-7f09-4a58-aff1-6fbff8c5bda5`; sources: Plato (pp. 15, `3b95809f-e017-4f2c-9c30-bc3db69ce7c5`), Weisstein, Eric W., *Homeomorphism*, MathWorld (`5495e930-b686-42f2-b56c-30531524a3cd`) on the homeomorphism screens, and Original Text last); its conclusion marks `nothing_is_forever`, records the streak and shows the return button, and its circle turns `ButtonYellowDark` once completed. After Nothing Is Forever comes a **Next Level** flag (`ic_flag`, same 96 dp circle, `FlagBlueLight`/`FlagBlueDark`, label `s.common.nextLevel`), gated by a `LevelGroupController` over `SCIENTIFIC_METHOD_LEVEL_SECTION_IDS` (`which_method`, `view_of_ibn_al_haytham`, `the_method`, `practicing_method`, `nothing_is_forever`) with `observeAllCompleted()`; tapping it claims level `scientific_method` (10-point bonus, `claimLevel(..., recordCompletion = true)`) and opens the shared `CongratulationScreen`. When a new class is added to this hub, add its section id to `SCIENTIFIC_METHOD_LEVEL_SECTION_IDS` too. Practicing Method opens its class (`PracticingMethodScreens.kt`, strings in `PracticingMethodScreenStrings.kt`, 8 sm_game screens where the user applies the Baconian steps from The Method to a circle and a square, one step per screen, in simple language for ages 7 to 80: Let Us Practice! (the idea to test: a circle and a square have exactly the same shape), Step 1: Describe the Facts (description and Figure 2 only, no question), Step 1: Check Your Notes (Yes/No, answer `no`), Step 2: Organize in a Table (Table 1 only, no question), Step 2: Read the Table (Yes/No, answer `yes`), Step 3: Keep or Reject (Yes/No, answer `no`), Different, but Related (circle in a square, square in a circle, 4/8/16-sided figures approaching the circle), Conclusion (the method accepts correction; the next class teaches how the method allows correction); question screens score 2; loaded from `common/src/smartphone/{lang}/4b91b5f1-5154-476a-bb78-c8d3d841f4df.json`; sources: Britannica Editors (2020) and Original Text last); its conclusion marks `practicing_method`, records the streak and shows the return button, and its circle turns `ButtonYellowDark` once completed. The Method opens its class (`TheMethodScreens.kt`, strings in `TheMethodScreenStrings.kt`, 10 sm_game screens that teach the Baconian method step by step for ages 7 to 80: A Method to Discover (Bacon's birth/death dates and the *Novum Organum* year from `<htdate0>`/`<htdate1>`/`<htdate2>`, converted to the selected calendar), The Three Steps (three-panel steps SVG), Step 1: Describe the Facts (noisy box SVG), Step 1: Guess, Then Listen (the prediction list), Step 2: Organize in a Table (Table 1, presence/absence/degrees), Step 3: Keep or Reject, Ibn al-Haytham's Room, Step by Step (the light-off room experiment from The View of Ibn al-Haytham, Bacon's steps 1 and 2 with Table 2), The Room: Keep or Reject (step 3), Let Us Think! (Yes/No relating Ibn al-Haytham's method to Bacon's, answer `yes`, score 2), Conclusion; loaded from `common/src/smartphone/{lang}/6946c2ed-2fe1-4f50-808b-adecb4f9fad4.json`, based on the website class `a86f373e-c908-4796-8a96-427ba5d4c889` and Britannica Editors (2020, April 17), *Baconian method* (source `a8eff431-07fc-4e9f-8654-5d144783218c`); sources: Britannica Editors (2020), Lorch, R. (2026) on the Ibn al-Haytham screens, and Original Text last; keep the tables inside a `<div>`); its conclusion marks `the_method` via `markScientificMethodSectionCompleted`, records the streak and shows the return button to the Scientific Method hub, and the circle turns `ButtonYellowDark` once `the_method` is completed. The View of Ibn al-Haytham opens its class (`IbnAlHaythamScreens.kt`, 7 sm_game screens: Who Was Ibn al-Haytham? (life dates from `<htdate0>`/`<htdate1>`, converted to the selected calendar), How Do We See? (eye vs. reflected light SVG), He Wrote Every Step (Optics page image), The Dark Room (dark room SVG), Let Us Think! (Yes/No, answer `yes`, score 2), We Can Measure It!, Conclusion; loaded from `common/src/smartphone/{lang}/4c8e11a1-cb2a-45f9-807e-ca5eeae44361.json`, based on the website class `a86f373e-c908-4796-8a96-427ba5d4c889`; sources: Lorch, R. (2026) (Britannica), The Optics Of Ibn Al Haytham (Archive primary source `de651eda-c584-444f-9ec0-67f1a43aa4a6`) and Original Text last; the Optics page image is bundled as `app/src/main/assets/Archive/The_Optics_of_Ibn_al-Haytham_22.jpg` and mapped in `LocalAssetImages.kt`); its conclusion marks `view_of_ibn_al_haytham`, records the streak and shows the return button, and its circle turns `ButtonYellowDark` once completed. Which Method? opens the Which Method? class (`WhichMethodScreens.kt`, 6 sm_game screens: Introduction, Is It True Because It Is Written? (moon SVG), Let Us Think! (Yes/No, answer `no`), A Method Is Like a Recipe (cake SVG), Anyone Can Check It, Conclusion; loaded from `common/src/smartphone/{lang}/0f579ca4-58e8-4a03-acd3-13175e4ba6ca.json`, based on the website class `a86f373e-c908-4796-8a96-427ba5d4c889`); its conclusion marks `which_method` via `markScientificMethodSectionCompleted`, records the streak and shows the return button to the Scientific Method hub, and the circle turns `ButtonYellowDark` once `which_method` is completed. From Beginning to Now, when restored, does not navigate yet and shows the coming-soon snackbar. Both hubs keep the back arrow and Reset Classes menu. The Physics hub's **Scientific Method** button follows the Main Screen Hub Completion Colors rule: it switches from `ButtonYellow` to `ButtonYellowDark` once every id in `SCIENTIFIC_METHOD_LEVEL_SECTION_IDS` (public in `ScientificMethodScreen.kt`, the same list the Next Level flag waits for) is in the `collectAsState`-observed `completedScientificMethodSections`; a new Scientific Method class must be added to that list so the button returns to `ButtonYellow` until it is finished. Placeholder buttons (From Beginning to Now) keep a static `ButtonYellow` color.
- When shown, Chemistry opens `ChemistryScreen.kt` (route `Screen.Chemistry`), a hub that currently contains only the **The Matter Decoupling** placeholder button (atom icon `ic_atom`). It does not navigate yet: tapping it shows the localized coming-soon snackbar until its screen is created. Keep the back arrow and Reset Classes menu; the button keeps a static `ButtonYellow` color.
- Life has no hub yet; when shown, its button shows the localized "coming soon" snackbar. When a subject hub is added, wire its button in `SubjectsScreen` and remove the snackbar for that subject.
- The drawer Home item, the post-onboarding destination and the fallback for the saved last route use `Screen.Subjects`; a saved `index` route also opens `Screen.Subjects`.
- Strings live in `SubjectsScreenStrings.kt` (En/Pt/Es). English taglines use Title Case; Portuguese and Spanish follow their own sentence-case conventions.
- The subject home is the main screen for the Reset Classes rule: keep the 3-dot Reset Classes menu and the confirmation dialog on it.

## Odd or Even? Class

- The **Odd or Even?** button in the Where Are We From hub opens the class in `OddOrEvenClassScreens.kt`; the **Odd or Even? (Game)** button keeps the separate `OddOrEvenScreen.kt` game.
- The class has seven screens: Introduction, Perfect Division, The Remaining, The Division by 2, Thinking (Yes/No question, answer `yes`, score 2), Odd or Even, and Conclusion.
- Content is loaded from `common/src/smartphone/{en-US,pt-BR,es-ES}/77ce72c3-65b0-4fc8-acff-7ee1167e7de5.json`. Keep the three language files in sync and keep Tables 1 and 2 inside a `<div>` so the WebView body flex does not place the table and its caption side by side.
- Each screen uses `ScreenAudioButton(lessonId = "77ce72c3-65b0-4fc8-acff-7ee1167e7de5", contentId = contentId)`; the audio is generated by the content software, never by hand.
- The conclusion marks `odd_or_even` in `UserPreferences`, records the streak, and shows the return-to-hub button. Keep `odd_or_even` in `whereAreWeFromSectionIds` on `IndexScreen.kt` and in the hub's completion color check.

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
- Current section lists to keep in sync (they must match the `<hub>SectionIds` lists in `IndexScreen.kt`):
  - **Who Am I** (4): `i_dont_know`, `learning_in_shells`, `how_do_i_learn`, `sun_tzu_and_learning`
  - **First Steps** (17): `my_hands`, `first_hands`, `counting_with_bones`, `first_voice`, `my_body`, `drawing`, `numbers`, `the_zero`, `sequence_game`, `family_part1`, `sequence_game_families`, `building`, `natural_families_part2`, `sequence_game_orders`, `going_to_infinity`, `limits_min_max`, `where_are_they`
  - **I Am (Not) Like You** (5): `to_be_or_not_to_be`, `totally_equal`, `equality_in_history_metate`, `equality_in_history`, `equal_same_group_or_different`
  - **Workout** (5): `exercising_hands`, `exercising_feet_and_hands`, `exercising_addition`, `exercising_multiplication`, `exercising_multiplication_l2`
  - **Abacus** (11): `adding_with_abacus`, `complement_to_ten`, `adding_large_numbers`, `practicing_addition`, `multiplication_table`, `carrying`, `multiplying_with_abacus`, `multiplying_with_abacus_l2`, `multiplying_without_limits`, `subtracting_with_abacus`, `returning_with_abacus`
  - **Yupana** (6): `moving_in_yupana`, `practicing_addition`, `multiplying_with_yupana`, `practicing_multiplication_yupana`, `reverse_movements`, `practicing_subtraction_yupana`
  - **Road to Somewhere** (11): `walk_among_numbers`, `carrying_in_addition`, `order_of_addition`, `playing_with_axioms`, `running_among_numbers`, `advancing_and_complementing`, `carry_or_not_carry`, `sun_tzu_addition`, `practicing_addition`, `practicing_addition_typed`, `practicing_addition_chosen`
  - **Where Are We From** (10): `shared_origin`, `matter_energy`, `everything_together`, `sharing_with_whom`, `the_same_result`, `half_piece`, `odd_or_even`, `odd_or_even_game`, `expanding`, `grouping_threes`
  - **Another Way to Count** (22): `quipus`, `practicing_with_quipus`, `hands_on_yupana`, `large_numbers`, `quipu_on_the_yupana`, `mesoamerican_symbols`, `overcoming_limits`, `building_like_a_mesoamerican`, `mesoamerican_orders`, `text_or_number`, `missing_numbers`, `i_prefer_this`, `etruscan_roman_tens`, `building_like_etruscan_romans`, `hundreds_and_thousands`, `i_represent_you`, `calculi`, `soroban_writing`, `suanpan_writing`, `schyoty_writing`, `large_numbers_writing`, `abacus_history` (the abacus writing and history lessons have their buttons in this hub, so they record completion here via `markAnotherWayToCountSectionCompleted`; `migrateMovedAbacusLessonsToAnotherWayToCount()` copies completions recorded by older versions)
  - **Running and Growing** (3): `adding_the_same_number`, `the_result_is`, `inversion` (the Drawing the Table of Zero/One lessons, `connecting_the_multiplication` and `drawing_multiplication`, have routes but no hub button yet; add them here when they are wired into the hub)
  - **Around the World** (1): `around_the_world` (a single sequential sm_game group launched from the main screen; the `around_the_world` section is marked on its conclusion screen)
  - **Around the World (Addition)** (1): `around_the_world_addition`
  - **Returning** (6): `walking_backwards`, `complement_and_subtraction`, `sun_tzu_subtraction`, `practicing_subtraction`, `practicing_subtraction_typed`, `practicing_subtraction_chosen`
  - **Measuring** (4): `bigger_or_smaller`, `greater_or_smaller_game`, `measuring_one_direction`, `measuring_two_directions`
  - **Long Division** (7): `multiplication_and_division_relationship`, `division_recipe`, `extended_division_recipe`, `division_and_remainder`, `writing_the_quotient`, `writing_quotient_and_remainder`, `choosing_dividend_and_divisor`
  - **Scientific Method** (5, Physics subject, not on `IndexScreen.kt`; stored in `scientific_method_sections`): `which_method`, `view_of_ibn_al_haytham`, `the_method`, `practicing_method`, `nothing_is_forever`
  - **Multiplication Table** (22): `what_is_it`, `the_same_result`, `equal_sides`, `double_values`, `triple_values`, `multiplying_with_groups`, `first_square_number`, `matching_tables_2_4`, `my_body_multiplication_table`, `multiplying_with_flowers`, `matching_tables`, `weeks_of_life`, `matching_tables_6_7`, `multiplying_with_groups_level2`, `my_first_cube`, `matching_tables_2_4_8`, `the_last`, `matching_tables_3_9`, `complete_the_multiplication_table`, `practicing_multiplication_by_one_digit_numbers`, `practicing_multiplication_with_typed_values`, `practicing_multiplication_with_chosen_numbers`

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
- Current list (latest first): `nothing_is_forever` (Nothing Is Forever, Scientific Method hub), `practicing_method` (Practicing Method, Scientific Method hub), `the_method` (The Method, Scientific Method hub), `view_of_ibn_al_haytham` (The View of Ibn al-Haytham, Scientific Method hub), `which_method` (Which Method?, Scientific Method hub).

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

- **Every multi-screen group launched from a hub (principal/main screen) must end with a button on its last screen that returns directly to that hub.** Single-screen games and exercises launched from a hub need one too (see **Single-screen games** below); only single screens that are not games (e.g. Settings, About) are exempt.
- **All `common/src/smartphone/*/` lessons (sm_game):** every lesson whose content is loaded from `common/src/smartphone/{en-US,pt-BR,es-ES}/<uuid>.json` and is launched from a hub must have this button. A lesson group is the set of Android screens produced from one smartphone JSON `<uuid>`; the button belongs on the group's final content screen (its `Conclusion`/`Decision` screen, i.e. the screen that uses the JSON's last content entry). This applies to every hub (First Steps (Counting), I Am (Not) Like You, Workout, Abacus, Yupana, Road to Somewhere, Running and Growing, Where Are We From, Another Way to Count), and because the content is shared across locales, add/verify it for all three languages at once. Single-screen games launched from a hub (e.g. Sequence Game, Building Game) follow the **Single-screen games** rule below instead.
- **First Steps (Counting):** always add this button to the last screen of each multi-screen group launched from it (e.g. Socrates Conclusion, Learning in Layers Conclusion, How Do I Learn Decision, My Hands Conclusion).
- **Generic rule (any hub):** the same applies to groups launched from Workout, Abacus, Yupana, or any other hub — whenever a group has 2+ screens, add the return-to-hub button to its last screen.
- **Single-screen games:** every single-screen game or exercise launched from a hub (Sequence Game, Building Game, Clap, Feet and Hands, the abacus/yupana practice screens, the abacus writing screens, Calculi, Greater or Smaller, the Practicing Subtraction screens, The Result Is, etc.) must show the same green return button, and it must be visible without scrolling the page.
  - Never add the button inside the game's own layout. In `AppNavigation.kt`, wrap the screen call in `GameReturn(navController, ReturnHub.<Hub>, Screen.<Hub>.route) { <Game>Screen(...) }`. `GameReturn` uses `GameWithReturnButton` (`app/src/main/java/com/historytracers/app/ui/components/ReturnToHubButton.kt`), which gives the game the remaining height as its own measured child and puts `ReturnToHubButton` in a slim bar with the page background below it, so the button never covers the board, the game's buttons or the Sources menu.
  - The button returns to the screen the user tapped to open the game (its hub or Latest Addition) and is labeled with that screen's title. `GameReturn` reads the previous back-stack route and looks it up in `gameOriginHubs`. The `ReturnHub`/`Screen.<Hub>` arguments are only the fallback when the game is the restored start screen. When a game can be opened from a new screen, add that route to `gameOriginHubs` and a matching `ReturnHub` entry, with its label from an existing hub title string, to `returnHubLabel`.
  - Because the game loses the bar's height (about 56 dp), size it from `BoxWithConstraints` (never `screenHeightDp`) so its buttons and main element still fit, and re-check it at a large font scale, on a small phone and in landscape.
  - Games that already have their own return button in their layout (e.g. Odd or Even? (Game), the Multiplication Table games, Practicing Addition (Road)) keep it and are not wrapped.
- Implementation pattern (used in `SocratesScreens.kt`, `LearningInLayersScreens.kt`, `HowDoILearnScreens.kt`, `MyHandsScreens.kt`):
  1. Add an optional `onNavigateTo<Hub>` callback (e.g. `onNavigateToFirstSteps: (() -> Unit)? = null`) to the shared loader composable and to its last-screen wrapper, passing it through. Non-last screens leave it unset so the button does not render.
  2. In the loader, below the Previous/Next `Row`, render the button only when the callback is non-null:
     - A green `FilledTonalButton` using `ButtonDefaults.filledTonalButtonColors(containerColor = Color(0xFF4CAF50), contentColor = Color.White)` (same style as Previous/Next).
     - Label it with the hub's localized title (e.g. `val hts = hubTitleStringsForLanguage(LocalAppLanguage.current)` then `Text(hts.firstSteps)`). Reuse the existing hub title string; do not create a new string for the label.
     - Precede it with `Spacer(Modifier.height(16.dp))`.
  3. In `AppNavigation.kt`, wire the callback to pop back to the hub route: `if (!navController.popBackStack(Screen.<Hub>.route, false)) { navController.navigate(Screen.<Hub>.route) { popUpTo(0) { inclusive = true }; launchSingleTop = true } }`.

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
- **Keep screens scroll-free: images must be responsive.** Prefer layouts that fit on a single phone screen without scrolling, keeping the navigation buttons (Previous/Next) visible. In particular, when a screen's `<img>` is large (e.g. a full-width photo), do not rely on `TextRenderer`'s fixed 480dp max height — render the image through a dedicated responsive composable that caps its height to a fraction of the screen (e.g. `LocalConfiguration.screenHeightDp * 0.4f` with `ContentScale.Fit` and full width), keyed to that screen's `contentId`, so the buttons stay on screen without scrolling.
- **Image captions** (the text block that follows an `<img>`): a markdown line that starts with a single `*` (a closing `*` is optional) and contains no other asterisks (e.g. `*Image taken during a visit to ...` or `*Image made by the Taï Chimpanzee Project*`) is an image caption. `MarkdownText` renders it centered (`TextAlign.Center`), italic (`FontStyle.Italic`), and smaller than the normal body text (`bodySmall`), stripping the outer `*`s. Keep this convention in the JSON: captions must start with a single `*`.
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
- Lesson text comes from the JSON; only UI chrome strings (title, wrong-answer feedback, etc.) go in the strings file.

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
  - When `answer != null`: green Yes/No buttons (`ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50), contentColor = Color.White)`) — both buttons green, no selected-color switching. On submit show the result once (no retry):
    - Correct → `🎉 Correct! 🎉` (`s.common.correct` wrapped in `\uD83C\uDF89`) in green (`Color(0xFF2E7D32)`), followed by a localized message (`xs.scoreDoubledMessage`) informing the user that their score for this screen will be doubled (correct answers award the full `score` on top of the arrival award).
    - Wrong → the localized wrong-answer message (`xs.wrongAnswerMessage`) in red (`MaterialTheme.colorScheme.error`).
  - **Yes/No placement (one pattern for the whole project):** the Yes/No buttons and their result message always come immediately below the question text, never next to the Previous/Next buttons. Order: question text → Yes/No (`AnswerSection`) → Previous/Next → return-to-hub button. The answer section sits in the same scrolling body as the text and the buttons (see **Responsive Layout Rules**), centered in a `Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally)`.
  - When `smile` is non-empty: smile emoji at `Alignment.BottomEnd`. Map smile values with a `smileEmoji(smile)` helper: `"thinking"`/`"think"` → 🤔 (`\uD83E\uDD14`), `"happy"` → 😊 (`\uD83D\uDE0A`), `"nerd"` → 🤓 (`\uD83E\uDD13`), `"shocking"`/`"surprise"` → 😲 (`\uD83D\uDE32`), `"party"` → 🥳 (`\uD83E\uDD73`), `"inlove"` → 😍 (`\uD83D\uDE0D`); default to 😊 for any other value.
  - **Always use the `source_menu` array to populate a Source menu on screen** whenever `source_menu` is present (not `null`) — do not hardcode sources and do not skip the menu. Render a Sources menu at `Alignment.BottomStart` with a book icon + `s.common.sources` label; tapping it shows one first-level `DropdownMenuItem` per source (label = `source.text`) each opening a Copy URL / Go to URL submenu using the (prefixed) `source.page`.

### 6. Scoring
- Award each screen's default `score` as soon as the user reaches it (arrival award) — every screen, including question screens.
- For question screens, additionally award based on the user's answer:
  - Correct answer → the full `score` value.
  - Wrong answer → half of it (`score / 2`).
  - Example: a question with `score = 2` gives +2 on arrival, then +2 on a correct answer or +1 on a wrong answer.
- `onScoreChanged` sets an absolute value, so accumulate awards per screen: `val initialScore = remember { currentScore }`, keep a `totalAwarded` counter, and call `onScoreChanged(initialScore + totalAwarded)` for every award (arrival and answer).

### 7. Wire navigation
- Add one `data object` route per content in `Screen.kt`.
- Add imports and composable blocks in `AppNavigation.kt`; wire back → hub and `onNavigatePrev`/`onNavigateNext` between the screens. Add the routes to the `simpleRoutes` set.
- In the hub screen add an `onNavigateTo*` parameter and call it from the exercise button's `onClick`, marking the section complete there too.

### 8. Build & verify
- Run `.\gradlew.bat assembleDebug` and fix unresolved references.
- Confirm the JSON was bundled under `app/build/intermediates/assets/debug/mergeDebugAssets/{lang}/<uuid>.json`.
