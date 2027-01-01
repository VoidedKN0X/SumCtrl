# Changelog

What changed in each SumCtrl release. Every release on the [Releases page](https://github.com/VoidedKN0X/SumCtrl/releases) also lists the exact changes in that build.

To publish a new version: bump `versionCode` and `versionName` in `app/build.gradle.kts`, add a section here, and push to `main`. Pushes without a version bump only build; they don't make a release.

## v0.12.5 (2027-01-01)

Checked before this release was published, with builds shrunk like the released one, without internet, and without a crash. **On a Samsung Galaxy S9:** updated from 0.12.4 with the app lock on, where a wrong PIN was refused and the right one opened the app; a new PIN, with Back tapped twice while it was being saved; the lock off and on again, with restarts; the calculator, with a note in its history; instalments over 1.5 months, which gave no result, and over 12; the last weeks of a month in the calendar, with the phone on its side; ten settings changed, which were kept after a restart; and its tallest panel, the choice of a currency, in six text sizes on its side and in three upright: opened, an entry tapped, scrolled to its last line and closed with Back. **Not tried:** new exchange rates, and a real fingerprint; nothing in them changed.

### Fixed
- **A panel that fills almost the whole screen reacts to taps.** In two of the Ctrl apps, such a panel took no tap and didn't close with Back, with the phone on its side or with large text. SumCtrl has the same kind of panel; a narrow strip above it stays free now.
- **The number of months and the number of people stay as you type them.** The point was left out before, so that 1.5 became 15. Only whole numbers give a result.
- With the phone on its side, a date in the last weeks of a month can be picked: the calendar scrolls. Those weeks lay under the buttons.

## v0.12.4 (2026-12-31)

Checked before this release was published, with test builds shrunk like the released one, without a crash of SumCtrl.

**On a Samsung Galaxy S9:** the update from 0.12.3 with the app lock on, where the PIN was kept, also after a restart; a wrong PIN, the PIN page on its side, also in German and Dutch with larger text, and Cancel and Back while the lock is saved. Long results: shown whole, gone on from, copied and pasted, in the history, in the converter, the currency tool and the statistics. Every key of the programmer's calculator, upright and on its side. A name and a note typed into a question on its side, saved, and still there after a new start, like the choices in the settings. The settings file and the history as CSV.

**On an Android emulator:** the pages, tools and sheets in German and French with the largest text, upright and on its side, and the fields low on a page with the keyboard open.

**Not tried:** a real fingerprint, and a phone that is really full.

### Fixed
- **Long whole numbers are shown in full.** 123456789 × 987654 gives 121932591483006; every version since 0.1.0 showed 121932591483000. In the calculator this was so for results of 13 to 15 digits, in the converter and the currency tool from 11 digits. Going on from such a result, or copying it, used the zeros too. If you worked with numbers that long, please check those sums again. The history and its CSV file had kept the exact result of each sum, and the history shows it now. Numbers of 16 digits and more are still rounded and shown as 1.5E20.
- **Holding a result copies it again.** Since 0.3.0, holding the digits themselves did nothing; only the line above them and the space beside them still copied.
- In the tools, a field low on the page no longer ends up behind the keyboard.
- With the phone on its side and the keyboard open, a question with a field to type in shows the field, and its buttons can be scrolled to.
- With large text, the result in the calculator stays readable while the scientific keys are open. It was cut off at the bottom. A long result also stays on one line, in smaller digits, instead of putting its last digit on a line of its own.
- **The programmer's calculator works with the phone on its side.** Since 0.3.0 the digits and "=" were below the edge of the screen there and couldn't be reached. The keys now stand next to the values. With large text, long binary values are shown whole instead of ending in "…"; what doesn't fit above the keys scrolls.
- With large text and the phone on its side, the INV keys show "sin⁻¹", "cos⁻¹" and "tan⁻¹" whole instead of "si…".
- With large text, the results in the tools stand under their names, and the names are no longer broken up into single letters.
- Loan table: "Principal" is no longer cut off above its column, and large amounts keep their distance. Where the five columns don't fit next to each other, each month names its amounts itself.
- With large text, a setting's choice stands under its name, and more of names and explanations is shown before it's cut off. A question's buttons that don't fit beside each other go below each other.

## v0.12.3 (2026-12-29)

Checked before this release was published, with test builds shrunk like the released one, without a crash of SumCtrl.

On a Samsung Galaxy S9: the update from 0.12.2 with the app lock on, where the PIN and the calculator were kept, also after a restart; a wrong PIN, the PIN page on its side, Cancel and Back while the lock is saved, and the lock off and on again. The settings file and the history as CSV, also while Android ended SumCtrl behind its file page: written whole, the history also over an older, longer file. When a made-up storage app refused, SumCtrl said so, no file was left, and an earlier file stayed as it was.

On an Android emulator, partly with a test build that has a stand-in for the finger: turning on the fingerprint, only after the PIN; a setting that couldn't be saved; the pages in English, German, French and Dutch, light and dark, also with the largest text; settings that can't be read, with "Try again" and "Start over"; long questions in German with the largest text and the phone on its side, readable to the last word; and a note typed into a question, still there after turning the phone.

**Not tried:** a real fingerprint, and a phone that is really full.

### Fixed
- **Turning on fingerprint unlock asks for your app PIN first.** Before, somebody who got hold of the unlocked phone and could add a fingerprint to it could keep a way into SumCtrl.
- A setting that can't be saved, for example on a full phone, says so. The switch only jumped back.
- **The PIN page fits a phone on its side**, with the digits next to the dots. The keys no longer lose their background after a wrong PIN, and a long message that goes away doesn't move them. While a PIN is being saved the page says so, and Cancel and Back wait for it.
- A long name of a setting isn't cut off after two lines any more with large text.
- An export that fails halfway no longer leaves half a file behind.
- A question whose words don't fit on the screen, with large text or the phone on its side, scrolls. The end of it was cut off. With the phone on its side its title scrolls along with the words.

## v0.12.2 (2026-12-26)

Checked before this release was published, on a Samsung Galaxy S9, with test copies shrunk like the released ones, without internet and without a crash. By tapping: typing the PIN after updating from 0.12.1, turning the app lock off and on again, and saving the history as a CSV file three times: whole, also when Android had ended SumCtrl behind the file page; with a key that doesn't answer, where SumCtrl said so and the file stayed empty; and with an earlier history kept aside, where the message said that it is missing. After "Forgot PIN?" the history, the named values and their key were gone, and a new sum stayed after a restart. The key that doesn't answer and the lost key were made with test commands. Not seen: a full phone, a phone that really lost its key, a real fingerprint, and the reset with a real screen lock.

### Fixed
- **Saving your history as a CSV file no longer passes off a part as the whole.** While the history can't be opened, SumCtrl now says so and writes nothing; the empty file that Android already made stays where you put it. When an earlier history was kept aside because it can't be opened, the message says that it isn't in the file.
- When Android ended SumCtrl while you were choosing the place for that file, the file could end up without your sums. SumCtrl now reads the history first.
- "Forgot PIN?" also deletes the key your history and named values were encrypted with. It stayed on the phone, although it opened nothing any more.

## v0.12.1 (2026-12-25)

Checked before this release was published, on a Samsung Galaxy S9 with test builds shrunk like the released ones, made-up sums, and stand-ins for a busy and a lost key and for the fingerprint, without internet and without a crash: updating from 0.12.0 with the app lock on, where history and named values stayed; turning the lock off and on again; a busy key, after which history and values were back; a lost key, where the calculator went on, new sums were saved and the old ones came back when the key worked again; the way back in with a fingerprint when the PIN's key was lost; damaged settings, which 0.12.0 silently replaced by the standard ones and this version says and keeps, with "Try again" and "Start over"; a damaged lock file, where the PIN still worked; and "Forgot PIN?" to the end. **Only in automatic tests:** sums made while the key is busy, a full storage, a lock that can't be turned off or reset because nothing can be saved, and both lock files damaged. **Not tried:** a phone that really lost its keys and a real fingerprint.

### Fixed
- **Your PIN works again after a phone update that broke its key.** Some phones lose the key behind the PIN when the system is updated, and then refuse the right PIN. SumCtrl now says so, and lets you in with your fingerprint or by resetting the lock with your phone's screen lock. What the app keeps stays.
- **History, memory and named values after a phone update.** Some phones lose the key that encrypts them when the system is updated. The key is now kept in a way that doesn't depend on the phone's separate security chip; a key that still works moves over by itself.
- **What can't be opened is kept and comes back** by itself if the key ever works again. The calculator goes on meanwhile. What was encrypted only with a key that is really lost can't be recovered, also not by an app update.
- **When the phone's secure storage is only busy for a moment,** new sums and values wait in memory and join the saved ones. Before, the saved ones were moved aside and a new history began.
- **Your history and values are never saved unencrypted any more.** Earlier versions did that when there was no key. The app now says that they aren't saved yet, and keeps trying.
- **A damaged settings file no longer silently turns your settings back to the standard ones.** SumCtrl now says that it can't read them, with "Try again" and "Start over", and changes nothing meanwhile. Until then what hides something is on and sums aren't kept in History.
- **A save that can't be put in its place no longer removes the copy that was there.**
- "Forgot PIN?" only turns the app lock off once everything it deletes is gone from the phone. When something can't be deleted, the lock stays on and SumCtrl says so.
- Turning the app lock off only counts once that is saved. When it can't be, the lock stays on, your PIN keeps working and SumCtrl says so.

## v0.12.0 (2026-12-22)

Checked on a phone before release: a hardware keyboard, torque, frequency and statistics results, landscape, the four languages, light, large text, and updating from 0.11 with everything kept.

### Added
- **Torque and frequency in the converter.** Torque: newton metre, kilogram-force metre, pound-foot and pound-inch. Frequency: hertz, kilohertz, megahertz, gigahertz, revolutions per minute and radians per second (6,000 rpm is exactly 100 Hz). The same two categories, with the same figures, as SumCtrl for Linux.
- **Statistics** (Tools): type or paste a list of numbers and see how many there are, their sum, average, median, lowest, highest and standard deviation. Parts that aren't numbers are skipped and counted. Nothing you type there is saved.
- **A hardware keyboard types on the calculator.** With a Bluetooth or USB keyboard (or in desktop mode): digits, `+ - * / ^ % ! ( )`, the point or comma, Enter or `=` for the result, Backspace, and Delete for AC. Keys held with Ctrl or Alt are left to Android.
- **Tap the tab you're on to go back to the top** of Convert or Tools (the side rail in landscape does the same). The calculator is one fixed page, so nothing happens there.

### Fixed
- **Landscape on a phone:** the calculator didn't show the sum or the result at all, only keys. They are now on one line at the top, with memory, history and your profile beside them.
- **The chosen category in the converter** could be scrolled out of sight after turning the phone or changing the text size or language.
- **Turning the phone** on the Convert or Tools tab, or inside a tool, no longer starts the page again: the category, the units and what you typed stay.
- **The selected tab's name** in the bottom bar could stay hidden after it hadn't fit once; it now shows whenever there is room.
- **Side rail (landscape, tablets):** tab names keep a margin and end in an ellipsis instead of touching the edge.
- Text fields ask the keyboard not to learn from what you type.

### Behind the scenes
- Releases are now signed with APK Signature Scheme v3 as well as v2 (same key: installs as an update). Every release build is checked for unexpected permissions, libraries with known vulnerabilities and logging, and the unit tests run before a release is built.

## v0.11.2 (2026-12-15)

Checked on a phone with a debug build before this release was published: Back, the bottom bar, landscape, large text and Dutch. The settings switch change is checked in code only.

### Fixed
- **Back tapped twice quickly** on a screen could also close the screen under it and leave an empty screen. Back is now ignored while a screen is still closing, and never closes the first screen.
- **Large text and larger display size:** every tab of the bottom bar stays whole and tappable. The selected tab's name shows only when it fits; the tab keeps its name for TalkBack either way.
- **Landscape:** screens keep clear of the navigation buttons and the camera cutout at the side of the screen; the background still runs edge to edge.
- **Empty and error messages** stay clear of the bottom bar and scroll when large text doesn't fit them on screen, so their button is always reachable.
- **Settings switches** show their whole explanation instead of cutting it after three lines.

## v0.11.1 (2026-12-15)

The new position of the tab bar was checked on a phone with a debug build before this release was published; the rest is built and checked by CI.

### Changed
- **The floating tab bar sits lower.** It is now 12 dp above the navigation bar instead of 28 dp, so it sits closer to the bottom edge and covers less of the screen. Everything that floats above it (buttons and pop-up messages) and the room left at the end of lists move down with it, so the gaps stay the same.

### Documentation
- README: the Ctrl series table now lists DiagCtrl, the new offline phone test and report app. Docs only; the app itself is unchanged.
- README: the Ctrl series table now lists AuthCtrl, the new offline two-factor authenticator (TOTP, HOTP, Steam, Yandex and mOTP codes in an encrypted vault, with Aegis-compatible backups). Docs only; the app itself is unchanged.

## v0.11.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **A hidden easter egg.** Results like 80085 or 5318008 flip the display upside down, and dividing by zero now opens a small black hole instead of a plain error.

### Changed
- **System fonts only.** The app no longer bundles its own fonts: numbers, IDs and other fixed-width text now use your phone's built-in monospace font, and everything else uses the system font as before. The app is a little smaller too.

## v0.10.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed
- **New look: Ctrl Tonal.** The background glows are gone. Every screen is built from deep, dark tones in one colour family (soft light ones in light mode), with cards as solid rounded blocks one tone above the background instead of glass.
- **Colours follow your wallpaper.** With "Colour from wallpaper" on (the default), the background, cards, text tones and accent all come from your wallpaper. Turn it off in Settings and the same tones are worked out from the app's own colour instead.
- **Buttons and the selected tab** use the accent: main buttons are filled with it, and the selected tab sits on a soft pill of a deeper accent tone instead of a white (or black) pill.
- **Stronger blur** on the floating tab bar: what scrolls under it is blurred more, and the bar is more see-through. "Reduce transparency" in Settings still makes it solid.
- **Switches** are one solid accent colour when on (no more two-colour gradient).

## v0.9.0 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **New look: Ctrl Island.** Cards and settings lists now sit in frosted-glass islands with rounded corners and a thin edge, over a true-black (or light) background with soft glows in two colours. Text inside cards keeps clear of the edges.
- **New app icon.** A drawn calculator on a tile that follows your phone's theme: light in light mode, dark graphite in dark mode. With themed icons turned on, it takes your system colours like the other icons.
- **Reduce transparency** (Settings): turns the glass into solid panels and switches off the blur, if you find it easier to read or want to save a little battery.

### Changed
- **Colours from your wallpaper are now on by default.** The accent and the second glow colour come from your wallpaper (Material You). To keep the app's own violet, turn off "Colour from wallpaper" in Settings; if you had turned it off before, it stays off.
- **Switches** run from the accent into the second colour when on, the knob is white and springs across, and the phone gives a light tick when you flip one.
- **Tab bar**: the floating tab bar is frosted glass that blurs whatever scrolls under it, and the selected tab is a soft tint of the accent instead of a solid white (or black) pill.

## v0.8.2 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Text and icons are readable again.** The previous version made screen backgrounds see-through to show the glow, and on those screens text and icons without their own colour, such as screen titles, list names and top-bar icons, fell back to black on the dark background. They use the theme's text colour again.
- **No more bright blocks in lists.** Every row drew its glow past its own edges, so the rows stacked their glow on top of each other and the top of a list showed a bright, hard-edged block of colour. Each row now draws only its own part of the glow, so the glow looks the same as on the rest of the screen.
- **Labels above the big number are no longer cut off.** The first and last letters of the small labels at the top of the main card (for example the label on the left and the sort order on the right) were clipped by the card's rounded corners, left over from when the card had a box.

## v0.8.1 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **The status bar is no longer black.** The app asked Android to paint the status bar (and the navigation bar) a solid colour, which your phone draws over the app. Both are now see-through, so the accent glow carries on behind the clock and icons, and the gesture bar sits over the app instead of a black strip.
- **The glow on every screen.** Screens, top bars, tab rows and the lock screen used to paint a plain background over the accent glow, so it only showed on some screens, or only behind the status bar. They now draw the same glow, lined up with the rest of the app, so it looks the same everywhere and nothing shows through when a list scrolls under a top bar.
- **A softer status bar over pictures.** The layer behind the clock is now slightly see-through (92%), so over a backdrop or artwork it reads as a soft shade rather than a solid band, while text that scrolls under it stays hidden.

## v0.8.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **The status bar follows the theme.** The strip behind the clock and icons now shows the app's soft accent glow over its background instead of plain black (or white), and lists scroll softly under it instead of stopping at a hard edge.

## v0.7.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **Your phone's own font.** All text now uses your phone's system font (Roboto, or the font your phone maker uses) instead of the bundled Instrument Sans, so the app matches the rest of your phone. Numbers and code keep JetBrains Mono. The app is a little smaller because it no longer carries its own font.
- **A floating tab bar.** The tab bar at the bottom is now a rounded pill only as wide as its tabs, centred, slightly see-through with a soft shadow and no outline. The selected tab is a round white pill (black in light mode) with its name; the others show just their icon.
- **A smaller tab title.** Each tab's title is now 24-point semibold instead of the big bold heading, and sits right under "SumCtrl", so lists start higher on the screen.
- **Icons in small tiles.** Icons in lists and settings sit in small rounded grey tiles, and grey icons are drawn in the text colour so they're easier to see.

## v0.6.1 (2026-12-02)

Built and checked by CI only: not yet run on a phone when it was published.

### Fixed

- **"Colour from wallpaper" now reaches every control.** With the switch on, standard controls such as loading spinners, text cursors and selections, sliders and date or time pickers also take your wallpaper's colour instead of staying in SumCtrl's own colour.

## v0.6.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **Colour from wallpaper.** A new switch in Settings, "Colour from wallpaper", lets SumCtrl use your wallpaper's colour (Material You) as its accent instead of its own, for the glow, switches, highlights and anything else in the accent colour. It's off by default; black, white and the rest of the look stay the same.

### Changed

- **No more boxes.** Lists, settings groups, cards and stat tiles no longer sit in grey boxes: everything is straight on the background, separated by spacing and thin lines, like AdCtrl.
- **The big card at the top is no longer a coloured box.** Its big number and text now sit straight on the background in white (black in light mode), with the accent kept for highlights.
- **A simpler header.** The top of each tab shows "SumCtrl" small and grey instead of the capitalised wordmark.
- **Main buttons are white pills** (black in light mode), like in the other Ctrl apps.

## v0.5.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **A new look: Pulse.** SumCtrl gets the calmer, more modern design that AdCtrl got first, replacing the violet "Signal" look. Dark mode is now pure black with deeper, borderless cards; light mode is a soft cool white. Dark or light still follows your phone.
- **A colour of its own.** SumCtrl's accent is now violet instead of violet, so each Ctrl app is easy to tell apart while they all share the same look.
- **A soft glow.** A faint violet glow sits behind the top of the screen.
- **The selected tab is a white pill** (black in light mode) in the tab bar, instead of a violet one.
- **Main buttons are white pills** (black in light mode) instead of violet rounded rectangles.
- **Rounder controls.** Switches, chips, small buttons and the profile picture are now fully round.
- **A new font.** Text uses Instrument Sans instead of Space Grotesk, and small labels use it too instead of a monospaced font, so the app reads more calmly.
- **Cards no longer have outlines**; they stand out from the background by their colour alone.

## v0.4.1 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Odd numbers in the VAT and Instalments tools no longer close the app.** "Remove VAT" with a rate of −100 %, or Instalments with a negative yearly rate (−1200 %, −2400 %) or a huge number of months, used to make the app close. A negative VAT rate now just shows no result, and Instalments shows its "can't work this out" note, which now also says to use 1 to 600 months and a rate that isn't negative (the same limit as the Loan table). A yearly rate so tiny that it rounds away to nothing is now treated as 0 % in Instalments and the Loan table instead of failing. As a safety net, any other calculation error in VAT, Instalments or Loan table shows nothing instead of closing the app.
- **The history CSV export is no longer cut short when you close the History sheet.** If you closed the sheet right after picking where to save the file, the file could end up incomplete with no message. The file is now written in the background until it's done, and the "saved" / "couldn't save" message still shows after the sheet is closed.
- **Settings export and import finish even if you leave Settings straight away.** The same fix for the settings file: saving it, and applying an imported one after you confirmed, now finish in the background.

### Security

- **"Forgot PIN?" now asks for your phone's own screen lock first.** Before, anyone holding your unlocked phone could tap "Forgot PIN?" on SumCtrl's lock screen and reset it. Now, if your phone has a screen lock (PIN, pattern, password, or a strong fingerprint), SumCtrl asks for it before it deletes anything; cancelling leaves everything as it was. The dialog says so. If your phone has no screen lock, it works as before (you only confirm the dialog).
- **History notes that start with a tab or a line break are now made safe in the CSV export too.** Text starting with `=`, `+`, `-` or `@` already got a `'` in front so a spreadsheet doesn't run it as a formula; a note starting with a tab or a carriage return now gets one as well, because some spreadsheets skip those and still run what follows.

## v0.4.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **SumCtrl in French and German, following the phone's language.** Every screen, message and setting now also comes in French (polite "vous" form) and German (informal "du"), next to English and Dutch. Android's per-app language setting (Settings > Apps > SumCtrl > Language) now offers all four. Translated by Claude and checked by script for missing strings and placeholders; not yet read through by a native speaker or run on a phone.

## v0.3.1 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **The app lock can no longer be skipped through the "Calculate" pop-up.** If the pop-up was open when the "Lock again" time ran out and you then switched straight to SumCtrl, without the app going to the background in between, SumCtrl could open without asking for the PIN. Opening SumCtrl's own screen now always checks the time away first. Built and checked by CI only; not run on a phone.

## v0.3.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **"Calculate" in other apps' text-selection menu.** Select a sum anywhere, such as `12,50 + 3,20` in a message or `3 x 4.5` on a web page, and choose **Calculate** (on some phones it's under the ⋮ more menu of the selection). A small SumCtrl pop-up shows the sum and its answer; **Replace** puts the answer in place of the selection (only in apps where the text can be edited), **Copy** copies it. It reads `+ − × ÷` (also `*`, `x`, `/` and `:`), `%`, `^`, brackets, `√` and `π`; a comma or a point works as the decimal separator, a separator used more than once (`1.000.000`) is read as thousands grouping, and spaces and `€ $ £ ¥` are skipped. The answer goes back with the decimal separator the selection used. The pop-up only sees the selected text: it shows nothing of your history, memory or named values and saves nothing, so it doesn't ask for the app lock. Opening it doesn't count as returning to SumCtrl for **Lock again**, so the time away keeps running.
- **Memory keys and named values.** The scientific keys have a fourth row: **MC**, **MR**, **M+**, **M−** and **x=**. M+ and M− add the current result (or what the sum works out to so far) to the memory or take it off; MR puts `M` into the sum; an "M" next to DEG/RAD shows that something is in the memory. **x=** opens **Named values**: save the current result under a name of your own (`rate`, `rent`…: a letter, then letters, digits or `_`) and tap a name to use it in a sum. A named value is used with every digit it was saved with, not the 12 shown. The memory and the named values are kept between starts in a new file, `values.json`, encrypted on the phone with the same key and the same safeguards as the history (a file that can't be opened is moved aside, never deleted, and comes back if it opens later). "Forgot PIN?" deletes them along with the history.
- **Cursor editing.** Tap anywhere in the sum to put a cursor there; digits, operators, functions, backspace and ± then work at the cursor instead of at the end, so you can fix a number in the middle of a long sum. Tap the end of the sum to type at the end again. Tapping a result turns it back into an editable line. AC still clears everything.
- **Programmer mode** (Tools → Programmer): whole numbers in 64 bits, typed in hexadecimal, decimal, octal or binary, with the value shown in all four at once (tap a base to type in it; numbers already typed are converted). Keys for A–F, AND, OR, XOR, NOT, `<<`, `>>`, mod, brackets and ±. Arithmetic wraps around at 64 bits and negative numbers show as two's complement in hex, octal and binary, as on a programmer's calculator; division rounds towards zero; a shift must be 0–63 bits.
- **Tip and split** (Tools): a tip in percent on top of a bill, split between people. Each share is rounded up to the cent so together you always cover the bill, and it shows what that adds up to when it's a cent or two more.
- **Date difference** (Tools): pick two dates to see the days between them, the same in weeks and days, in years, months and days, and the number of workdays (Monday to Friday; public holidays aren't taken off). Counts from the first date up to, but not including, the second.
- **Loan table** (Tools): the fixed monthly payment for a loan at a yearly interest rate, the total and the interest, and a month-by-month table with the interest, the principal and what's left. It works in cents like a bank statement: the payment and every month's interest are rounded to the cent and the last payment is adjusted so the balance ends at exactly zero. The first 24 months show; **Show all** lists every month (up to 600).
- **Currency** (Tools): convert an amount with an exchange rate you type yourself (SumCtrl is offline and never looks rates up). Pick the two currencies, type how many of the second one 1 of the first is worth, and see the amount converted and the rate both ways. **Swap currencies** turns the rate round. The currencies and the rate are kept for next time.
- **Notes on history entries and CSV export.** In History, the note button on a sum lets you add a short note (what it was for); it shows under the result. The new export button saves the whole history as a CSV file (time, sum, result, note; oldest first; numbers with a decimal point and no grouping) in a place you pick, for a spreadsheet. That file is an ordinary file wherever you save it, not encrypted. Text in a cell that a spreadsheet would run as a formula gets a `'` in front.

- **Settings export and import.** **Settings → Export and import** saves your settings as a JSON file in a place you pick (angles, scientific keys, key vibration, save history, decimal separator, grouping, currency, the VAT rate to start with, the currency tool's currencies and rate, and Hide in screenshots / Hide in recent apps) and reads such a file back. Importing says what it replaces and asks first. The file never holds your history, memory, named values, the app lock, its PIN or **Lock again**, and importing can only turn Hide in screenshots and Hide in recent apps on, never off. Values that don't make sense are skipped and stay as they are.

- **SumCtrl in Dutch.** When your phone is set to Dutch, SumCtrl shows everything in Dutch (informal "je"), including the "Calculate" entry in other apps' text-selection menu; in any other language it stays English. There is no language setting in the app: it follows the phone. The app name, unit symbols and key labels (DEG, SCI, AC…) stay as they are.

### Changed

- The Numbers footer in Settings no longer says money is never converted: it is, in the new Currency tool, with a rate you type.

### Project

- **Unit tests.** SumCtrl now has tests (JUnit 4.13.2, test-only, not in the app) for the new logic: cursor editing, memory and named values in sums, the programmer engine, the tip, date, loan and currency maths, reading a selected sum and the CSV export. They were run on a computer with the Kotlin compiler; CI builds the app but doesn't run them yet.

## v0.2.1 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published. It is the first release built with the new build tools (Android Gradle Plugin 9, stricter code shrinking), so update over your installed version and check that your data and settings are still there.

### Changed

- **Newer build tools and libraries; nothing changes in how SumCtrl looks or works.** SumCtrl is now built with the current stable toolchain: Android Gradle Plugin 8.11.1 → 9.5.1, Gradle 8.14.3 → 9.9.2, Kotlin 2.2.0 → 2.4.21 (with its Compose and serialization compiler plugins) and Compose BOM 2025.07.00 → 2026.09.00 (Compose 1.12.1, Material 3 1.4.0). The libraries move to the versions the newest Ctrl apps use: AndroidX Activity 1.10.1 → 1.13.0, Core 1.16.0 → 1.18.0, Lifecycle 2.9.1 → 2.10.0, Navigation 2.9.1 → 2.9.8, DataStore 1.1.7 → 1.3.0, kotlinx.serialization 1.9.0 → 1.13.0 and kotlinx.coroutines 1.10.2 → 1.11.0. No library was added, and the app is still Google-free and offline (CI checks both).
- **Compiled against the Android 17 SDK.** Compose 1.12 needs `compileSdk` 37, so that goes from 36 to 37. The Android versions SumCtrl runs on and targets are unchanged (`minSdk` 35, `targetSdk` 36), so Android treats the app exactly as before.
- **The app is shrunk by a newer R8.** Android Gradle Plugin 9 compiles Kotlin itself (the separate Kotlin Android plugin is gone from the build files) and brings the R8 version that understands Kotlin 2.4; the release APK is about 4% smaller (3.42 MB → 3.29 MB). SumCtrl's own keep rules are unchanged.
- The checksums Gradle verifies every download against (`gradle/verification-metadata.xml`) were regenerated on CI for the new versions. Built and checked by CI only; not yet run on a phone.

## Project updates (2026-11-20)

Nothing in the app changed.

### Security

- **The signing key is no longer available to the build.** Until now the release key and its passwords were present in the same GitHub Actions job that runs Gradle, so any build plugin or library could in principle have read them. The build job now has no secrets at all and produces an unsigned APK. A separate job, which checks out no code and runs no Gradle, signs it with `apksigner`, and then refuses to hand it on unless it is signed by exactly the certificate published in SECURITY.md and README.md and its contents are identical to what the build job made. Releases are signed with the same key and the same signature scheme (v2) as before, so updates install as usual. No release has been published by the new workflow yet; the next version will be the first.
- **The build checks that the published fingerprint and the enforced one are the same.** If `build.yml`, SECURITY.md and README.md ever disagree about the signing certificate, the build fails.

### Project

- **Builds no longer use a saved Gradle cache.** Ctrl apps had builds fail with "Dependency verification failed ... from repository Gradle Central Plugin Repository", and keep failing until the caches were deleted by hand. The cause, reproduced on DateCtrl: with a restored cache Gradle still fetches the plugin files from Maven Central on every build; when Maven Central can't be reached for a moment, Gradle takes the Kotlin plugin "marker" file from the Gradle plugin portal instead, the portal serves a different file under the same name, verification rightly refuses it, and the failed run then saved that state as the cache for every later run. Now every build and the weekly code scan start from a clean Gradle home, and the plugin portal is no longer a plugin source at all (`settings.gradle.kts`): everything the build needs is on Maven Central and Google's Maven. Dependency verification itself is unchanged and as strict as before.

## v0.2.0 (2026-11-20)

**This release encrypts some of what the app stores on the phone. An older version cannot read it afterwards, so export or back up anything you need before you update (details below).** Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Security

- **Your history is now encrypted on the phone.** The file that holds your finished sums (`history.json` in SumCtrl's private storage) is sealed with AES-256-GCM under a random 256-bit data key. That key is stored next to it in `data.key`, itself encrypted by a key in the phone's secure hardware (Android Keystore, StrongBox when the phone has it) that can't be exported. This protects the history file when it is copied off the phone (a backup image, a forensic copy, a rooted file manager); it does not protect against something already running inside SumCtrl while the app is open. The key needs no fingerprint or PIN and is independent of the app lock.
- **The move is automatic and can't lose your history.** The first time this version starts, the existing history is read as before. Its encrypted copy is then written to a temporary file, synced to disk, read back, decrypted and compared byte for byte; only when it matches does it take the old file's place, in one step. If anything goes wrong the old file simply stays in use and SumCtrl tries again at the next start. Both kinds of file are read from now on.
- **If the encrypted history can't be opened** (the key is missing from the phone's secure storage, or the file is damaged), it is not deleted or overwritten: it is moved aside as `history.json.unreadable`, a new history starts, and the empty History sheet says so. If the key works again at a later start, the sums from the file kept aside are put back by themselves. **Clear history** (and "Forgot PIN?") deletes a history that was kept aside too. If the phone's secure hardware can't provide a key at all, SumCtrl keeps saving an ordinary, unencrypted history file exactly as before.
- **Not encrypted:** the settings (decimal separator, DEG/RAD, VAT rate and so on) hold nothing about what you calculated and stay an ordinary settings file. The app lock's own storage is unchanged.
- **No going back to an older version with your history.** SumCtrl 0.1.5 and older can't read the encrypted file: they show an empty history and replace the file the next time you finish a sum. SumCtrl has no export for its history, so stay on this version or newer if you want to keep it.

## v0.1.5 (2026-11-20)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **Smoother keypad.** Pressing a key no longer rebuilds and redraws all the keys; only the sum and its result at the top are updated. The keys, the vibration setting and History behave exactly as before.
- **Opens with your settings already in place.** SumCtrl now waits a few milliseconds (half a second at most) for your saved settings before it draws its first screen, so the scientific keys, DEG/RAD and the decimal separator no longer appear in their default state for a moment and then change.
- **Found as the phone's calculator.** SumCtrl now tells Android it is a calculator app, so launchers and assistants that look for "the calculator" can find it. Nothing changes in the app itself.

### Privacy

- **"Hide in screenshots" is on from the very first frame.** The window now starts hidden from screenshots and screen recordings, and that is lifted only once your saved settings say the switch is off. Before, the protection was switched on a few frames after the app opened.

## v0.1.4 (2026-11-13)

A small security and privacy update. The calculator, converter and work tools work as before.

### Privacy

- **No debug logging in the app.** Release builds now strip debug, verbose and info log messages from the app and the libraries it uses, so nothing about what you calculate can end up in the phone's system log.

### Security

- **Checked build tools.** The build now checks the Gradle download against its published checksum, so a tampered build tool can't slip into a release.

## v0.1.3 (2026-11-12)

### Changed

- **Slightly smaller download.** The bundled JetBrains Mono font (numbers, readouts and labels) no longer carries the Cyrillic, Vietnamese and maths-alphabet letters SumCtrl never shows itself, which takes about 0.1 MB off the download and 0.2 MB off the installed app. Everything looks the same; if a name or a log line shown in that font uses one of those scripts, those letters are now drawn with your phone's own font.

## v0.1.2 (2026-11-05)

### Changed

- **Needs Android 15 or newer.** Android 13 no longer gets security updates and Android 14's updates end in early 2027, so SumCtrl now supports Android 15, 16 and 17 only. On older phones the version you have keeps working, but it won't get updates.

## v0.1.1 (2026-11-05)

### Security

- **No overlays over the lock screen.** While the lock screen, a PIN screen (turning the lock on or off, changing the PIN), "Forgot PIN?" or the clear-history confirmation is showing, other apps' floating windows (chat heads, screen overlays) are hidden over it, so no other app can cover it or put a fake screen on top. They come back as soon as that screen closes, and work as usual everywhere else. This uses a new install-time permission, "Hide other apps' floating windows"; there's no prompt.
- **PIN screens hidden from accessibility misuse.** On Android 14 and newer, the lock and PIN screens are marked as sensitive, so apps that misuse accessibility access can't read them. Real accessibility tools such as TalkBack keep working.
- **Stricter intents from other apps.** On Android 16 and newer, other apps can only open SumCtrl with an intent that really matches it. Opening SumCtrl from your launcher works as before.

### Project

- **Checked dependencies:** every library and build plugin download is now checked against sha256 checksums in `gradle/verification-metadata.xml`, and the build fails on any mismatch.
- **Verifiable releases:** this is the first release with a signed build provenance attestation and the APK's SHA-256 in the release notes. The README explains how to check a download with `gh attestation verify`.

## Project updates (2026-11-05, workflows)

No new app version: these changes are to the repo's build workflows only.

### Project

- **Signed build provenance:** every release from now on gets a GitHub build attestation, signed through Sigstore, which proves the APK was built by this repo's workflow from the tagged commit. You can check it with `gh attestation verify`.
- **Checksum in the release notes:** the release notes end with the APK's SHA-256, so you can check a download before installing it.
- **Least privilege:** the workflows get no permissions by default; each job gets only what it needs, and only the release job can write to the repo.
- **Workflow security check:** a new zizmor check runs on every change to the workflows, offline, with zizmor pinned by its checksum.
- **Code scanning:** CodeQL analyses the app's code every week and on every app change; results go to the repo's Security tab.
- **Dependency checksums:** a new manually started workflow writes `gradle/verification-metadata.xml`, the list of sha256 checksums every library and build plugin download is checked against.

## Project updates (2026-11-05)

No new app version: these changes are to the repo, its build checks and its documentation only.

### Project

- **README:** the permissions table also lists the app-internal permission AndroidX adds (it only lets SumCtrl talk to itself and isn't something you grant), and the Ctrl series list has all 28 apps, including CallCtrl, ClockCtrl, ContactCtrl, DateCtrl, LijnCtrl, MailCtrl, RecorderCtrl and TextCtrl.
- **Build:** every build now also checks that the Gradle wrapper in the repo hasn't been tampered with, before anything is compiled.
- **Repo:** `.gitignore` also keeps `google-services.json` out of the repo, next to the signing files it already covered.

## v0.1.0 (2026-11-03)

The first release of SumCtrl: an offline calculator, unit converter and work-tools app in the Ctrl series, made to replace your phone's calculator.

### New

- **Calculator with exact decimal maths.** Adding, subtracting, multiplying and dividing use exact decimals (34 significant digits), so 0.1 + 0.2 is 0.3 and money sums don't pick up rounding noise. Results show up to 12 significant digits, switching to scientific notation (like 1,5E20) for very big or very small numbers.
- **Live result while you type.** The answer shows under your sum as soon as it's complete. Multiplication and division go before addition and subtraction, −2² is −4 like on paper, and missing closing brackets at the end are added for you.
- **Shop-style percentages.** `200 + 21%` gives 242 and `200 − 10%` gives 180; `200 × 10%` gives 20 and `50%` on its own is 0,5.
- **Multiplication without a sign:** `2π`, `3(4+1)`, `(1+2)(3+4)` and `2sin(30)` work as you'd write them.
- **One bracket key** that opens or closes a bracket depending on what comes before it, a **±** key that flips the sign of the number you're typing, and backspace on the display (long-press it to clear everything). **AC** clears the line.
- **After =**, typing a number starts a new sum, an operator carries on from the result, and a function such as √ takes the result.
- **Scientific keys**, folded away until you tap **SCI**: sin, cos and tan and their inverses (**INV**), ln, log, eˣ, 10ˣ, √, x², x³, xʸ, factorial (!), π, e and Ans. **DEG/RAD** switches the angle unit; sin(180°) is exactly 0 and log(1000) exactly 3. In landscape the scientific keys sit next to the keypad.
- **Clear error messages** instead of a wrong answer: "Can't divide by zero", "No answer for that" (like √ of a negative number or tan 90°), "Number too big" and "Not a complete sum".
- **History.** Every sum you finish with = is saved on your phone, newest first, with the sum, its result and when you did it. Tap one to use its result again, remove one with ✕, or clear them all. History can be turned off in Settings.
- **Copy a result** by long-pressing it, with your decimal separator and without grouping, ready to paste.
- **Unit converter** with 13 categories: length, weight, volume (including US and UK gallons, cups and spoons), temperature, area, speed, data (kB/MB/GB/TB and KiB/MiB/GiB/TiB), time, pressure (bar, psi, kPa...), energy (kcal, kWh...), power (kW, PS, hp), fuel use (L/100 km, km/L, mpg US and UK) and angles. Factors are exact where a definition exists. Every unit of the category is listed under the result; tap one to convert to it, and use the swap button to turn the result into the new input.
- **VAT tool:** add VAT to a price or take it out of one, at 21 %, 12 %, 6 %, 0 % or your own rate, showing the price without VAT, the VAT and the price with VAT.
- **Discount tool:** the sale price and what you save, with an optional extra discount on top of the reduced price and the total discount it adds up to (20 % + 10 % is 28 %).
- **Margin and markup tool:** profit, margin and markup from cost and selling price, or the selling price you need for a target margin or markup.
- **Instalments tool:** the monthly payment, amount financed, total paid and interest for paying in parts, with an optional down payment and yearly interest rate (0 % splits the amount evenly).
- **Percentages tool:** X % of Y, X is what % of Y, and the percentage change from one number to another.
- **Settings** (tap your profile picture): save history on or off, clear history, vibrate on key press, degrees or radians, decimal comma or point (or follow the phone), thousands grouping, the currency shown in the work tools, and the VAT rate the VAT tool starts with.
- **App lock** with its own PIN and optional fingerprint unlock, the same lock as every Ctrl app, plus **Hide in screenshots** and **Hide in recent apps** (both off by default).
- **Ctrl / Signal look** in dark and light, following your phone's dark theme setting, with a new plus-and-equals keycap icon.

### Security

- **Offline and private.** SumCtrl has no internet permission and no other permissions apart from the optional fingerprint unlock. Your history and settings are left out of Android's cloud backup and phone-to-phone transfer. No telemetry, no Google libraries; every build checks both.
