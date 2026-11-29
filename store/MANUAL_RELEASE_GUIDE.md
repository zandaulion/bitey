# Bitey — manual launch guide

This is the human-owned part of launching **Bitey — Private Food Log**. It is
ordered so that the work already in the closed test is not disturbed, and so
that no secret, personal email, signing key, or Firebase credential needs to
go into GitHub.

## Current status

The release-by-release status from 1.1.0 on, and the hash of every bundle, is
kept in [`README.md`](README.md) under *Upload artifacts*. The entries below are
the early closed-testing history and the one-off setup, kept for reference.

- **1.0.2** (`versionCode` 3) is released to closed testing. It carries the Play
  Billing foundation and unblocked the Subscriptions page, but its photo button
  does nothing at all: entitlement results were delivered on Google Play's own
  thread, which a WebView discards, and the WebView had no file chooser, so the
  camera and gallery could not open either. Do not hand 1.0.2 to a tester as a
  working billing build.
- **1.0.3** (`versionCode` 4) was uploaded to closed testing on 20 September
  2026. It made the plans reachable and a purchase completes, but a photograph
  still could not be taken: a WebView opens a file chooser only for a click
  carrying a user gesture, and neither the native action bar nor a click issued
  after the Play check has one. Do not treat 1.0.3 as a working photo build.
- **1.0.4** (`versionCode` 5) is on closed testing: native code opens the
  camera and the gallery, but analysis still answers "not connected yet".
- **1.0.5** (`versionCode` 6) was approved for closed testing on 26 September
  2026, the first build in which Bitey AI reads a photograph. Confirmed on a
  Galaxy Z Fold4 against the deployed function, from a debug build: consent
  card, camera, analysis, an estimate in the review sheet, Save, and the entry
  in the diary. Still to do: the same run on the Play-installed, Play-signed
  build. Its release notes are in `RELEASE_NOTES_1.0.5.md`, with the paste-ready
  tagged form in `release-notes-1.0.5.xml`.
- The analysis function `analyse` is deployed in `plate-cc703` (europe-west1),
  running as `bitey-play@plate-cc703.iam.gserviceaccount.com`. That account is
  Active in Play Console with View app information and View financial data for
  Bitey only. The project's default compute account never activated through a
  Play invite, which is why the function has an account of its own.
- **App Check** is set up and **enforced** since 26 September 2026. The
  Android app is registered in Firebase as
  `1:561151262486:android:c304b4181314397f2eda37` with five SHA-256
  fingerprints (Play app signing for SDK 36 and older, for SDK 37 and newer,
  and its post-quantum half; upload; debug -- see README); it is registered
  with Play Integrity, and Play Console's Play Integrity API is linked to
  `plate-cc703` (daily limit 10,000). Debug builds use the debug provider;
  each test device's debug token must be added under App Check -> Apps ->
  Bitey -> Manage debug tokens (the Galaxy Fold's is). The function checks
  every token and logs `app check: absent | valid | invalid`, and refuses
  anything but `valid` with a 401. Enforcement is the default in code; only
  `APPCHECK_ENFORCE=false` in the function's environment turns it off, for an
  App Check outage that is refusing genuine phones. Anyone on 1.0.5 or older,
  which sends no token, gets no Bitey AI until Play updates them. First
  confirmed: a debug build on the Fold, logged `valid`, on 26 September 2026;
  then the Play-installed 1.0.6 on a Xiaomi (Android 16) the same evening,
  once the SDK 36 signing fingerprint had been added.
- **1.0.6** (`versionCode` 7) was approved on Play on 26 September 2026: App
  Check in the app, zxing-cpp in place of ML Kit, Play Billing contacted only
  once someone uses Bitey AI, the privacy policy link in Settings, and the
  consent card naming Belgium. The Data safety form still needs Firebase App
  Check's own entries: Google publishes a Play data disclosure for each
  Firebase SDK.
- **1.0.9** (`versionCode` 10) is the current source: the first month free
  (the `free-month` offers below are active on both base plans) and what
  Bitey AI saw shown straight under the photo on the review sheet.
- **1.0.8** (`versionCode` 9), in review from 3 October, answering PrimeTestLab
  report 7991 (no critical issues found in 1.0.7): a Gallery button beside
  Photo, the logging actions as a side rail in landscape, a confirmation on
  the profile's Save button, and English and translated singulars for
  weigh-ins. A light/dark setting (their S-03) waits for a dark theme.
- **1.0.7** (`versionCode` 8), in closed testing: "Not what you ate?" and
  "Photograph what's left" on saved meals, wired for the first time on
  Android (the leftovers mode of `analyse` is already deployed), and the
  page's confirmations shown as native dialogs.
- Every deploy leaves a container image in Artifact Registry
  (`gcf-artifacts`, europe-west1). A clean-up policy, set on 26 September 2026,
  deletes images older than one day; the running function does not need its
  image once deployed. Without it, storage grows with every deploy.
- Test subscriptions run on accelerated periods (five-minute renewals) and
  lapse within the hour, after which the plan picker and padlocks come back.
  That is Play's test behaviour, not a regression.
- `bitey_ai` is **created and active** in Play Console with both auto-renewing
  base plans, `monthly` (€5.99) and `yearly` (€49.99), in 174 countries.
- **First month free** (from 1.0.9): the app offers a free trial wherever Play
  returns one, and only in this shape. Created and active on both base plans
  on 3 October 2026 as `free-month`. In Play Console, Subscriptions →
  `bitey_ai` → a base plan → Add offer:
  - Eligibility: *New customer acquisition*, "Never had this subscription".
  - Phases: one **Free trial** phase of **1 month**, and nothing else. The
    base plan's own price follows by itself.
  - Offer ID: any (`free-month` reads well); the app recognises a trial by
    its shape, two phases, free then the recurring price, not by its ID.
    Any other offer (an introductory discount, a win-back price) is ignored
    until the app models it.

  Add one to each base plan that should have it. Play lists an offer only to
  accounts eligible for it, so anyone who has subscribed before sees the
  plain price, and Play's own purchase sheet states the trial terms before
  confirming. The server needs nothing: a trial is an active subscription.
  An account that has subscribed before (any license tester used so far) is
  not eligible, so testing it needs a Google account that never subscribed.
- Before 1.0.5 goes beyond closed testing: the Data safety form (section 4,
  "From 1.0.5"), the published privacy notice, the Firestore TTL policy on
  `ai_usage.expireAt`, and App Check.

## Keep these private

Keep all of the following on your machine or in the relevant cloud console;
never paste them into a source file, issue, screenshot, or Git commit:

- The upload keystore and its passwords.
- `android/keystore.properties` and `android/local.properties`.
- Signed `.aab` and `.apk` artifacts.
- Firebase service-account files, Firebase environment files, and any Gemini
  or Google Cloud credential.
- Tester email addresses, payment details, government/business documents, and
  a personal support email if you prefer not to publish it.

The repository already ignores those locations, including copied APKs and the
future Firebase files. Use a brand-owned contact alias, such as
`privacy@your-domain.example`, rather than a personal inbox wherever Play
requires a public contact.

## 1. Let the current closed test finish review

1. In Play Console, wait for **1.0.0** to be approved for closed testing.
2. Install it from the tester opt-in link on a real phone and verify the
   non-paid core: manual meals, barcode scan, direct lookup consent, weight
   entries/trends, backup export, backup import, every language, tablet layout,
   and system Back.
3. Do not use the current test to judge payments. Version 1.0.0 predates the
   billing code.

Record issues without attaching an exported Bitey backup or a screenshot that
contains a real diary, weight, profile, barcode, or photo.

## 2. Publish a privacy-policy URL before production

1. Choose a public privacy contact alias that you are willing to monitor.
2. Replace the marked contact placeholder in `PRIVACY_NOTICE.md` locally, then
   publish the policy as a normal public HTTPS page. It must not be a PDF or a
   login-only page.
3. Put that HTTPS URL in Play Console's Privacy Policy field and add the same
   link in the app before production.
4. Keep the policy accurate: it currently says diary data stays on device and
   that Open Food Facts is an optional direct barcode lookup. Update it before
   adding cloud AI, analytics, sync, or a new SDK that transmits user data.

The policy text is deliberately public; the contact address does not need to
be a personal address.

## 3. Finish the store listing

Use `LISTINGS.md` as the source of truth.

- **Title:** `Bitey: Calorie Counter & Diary` (was `Bitey — Private Food Log`
  until 28 October 2026; see `LISTINGS.md` for every language)
- **Tagline:** `Nutrition, privately.`
- **Category:** Health & Fitness
- **Tags:** Dieting and Weight loss
- **Health feature:** Nutrition and weight management only
- **App icon:** `assets/app-icon-512.png` (512 × 512 PNG)
- **Entry screenshots for 1.0.13:** `screenshots/02-manual-entry.png`,
  `screenshots/05-text-review.png`, and `screenshots/06-exact-numbers.png`
  show description, editable estimate, and free exact-number entry.
- **Tablet entry screenshots:** `tablet-7-01-manual-entry.png` and
  `tablet-10-01-manual-entry.png` show the updated composer.
- **Capture provenance and final listing selection:** see
  [`screenshots/README.md`](screenshots/README.md). The refreshed entry images
  are browser captures of the real UI with synthetic fixtures. Verify and
  recapture the final listing set on Android before uploading. The remaining
  phone and tablet images show older layouts.

Use `assets/feature-graphic-play.png` for upload: it is a flattened **1024 ×
500 24-bit PNG** with no alpha channel. Keep `feature-graphic-v2.png` as the
editable visual source.

The current screenshots contain English UI text. Use them for the English
listing. Before attaching screenshots to a translated listing, capture that
locale in the app; Play recommends that screenshots containing text match the
listing language.

## 4. Complete Play Console's app-content forms for the current release

Answer from the released 1.0.0 behaviour, not from a future Gemini plan.

### Health declaration

Select **Nutrition and weight management**. Do not select activity tracking,
medical advice, clinical decision support, disease management, period, sleep,
or stress management. Bitey is a diary and trend tool, not a medical device.

### Data Safety

Do **not** select **Health info** or **Fitness info** merely because users log
meals or weigh-ins. Those diary and profile values are processed only on the
device, so they do not meet Play's off-device collection definition. From 1.1.9
a summary of the day can also go to the person's own watch; see *From 1.1.9:
the Wear OS companion* below.

There is one separate decision: an allowed cache-miss barcode lookup sends the
scanned barcode directly to Open Food Facts over HTTPS. Play defines collection
as transmitting data off-device, and an explicit user action can exempt the
transfer from being declared as *sharing* but not automatically from
*collection*. Make the declaration conservatively after reviewing Open Food
Facts' retention practices:

1. If its handling is not provably ephemeral, answer **Yes** to collection.
2. Use **Other user-generated content** for the optional barcode value, purpose
   **App functionality**, and mark it **optional**.
3. Answer **not shared** only because Bitey shows a specific consent prompt and
   the person initiates the direct lookup. Confirm that this remains true in
   the released app.
4. State that it is encrypted in transit (the request is HTTPS). Do not claim a
   deletion mechanism for data held by Open Food Facts; its policy governs that
   service.

If you receive different written guidance from Open Food Facts or Play, follow
the more conservative interpretation and update both Data Safety and the
privacy notice. Google Play Billing's own card/payment handling does not need
to be declared when Bitey never accesses that information.

#### From 1.0.5: Bitey AI

1.0.5 is the first build that sends a photograph off the device, to the
analysis function in `plate-cc703` and on to Google's Gemini. The answers
below are drawn from the code as it ships (`BiteyAnalysis.kt`,
`functions/index.js`, `functions/quota.js`); re-check them against any later
change to what that request carries. "Judgment call" marks an answer Play's
definitions leave open, with the reasoning, so it can be revisited rather than
defended from memory.

**Overview questions**

| Question | Answer |
| --- | --- |
| Does your app collect or share any of the required user data types? | **Yes** |
| Is all of the user data collected by your app encrypted in transit? | **Yes.** Bitey AI and Open Food Facts are both HTTPS. |
| Which account creation methods does your app support? | **None.** Bitey has no accounts. |
| Do you provide a way for users to request that their data be deleted? | **Yes**, through the privacy contact. The only developer-held data is a hashed daily counter, which is deleted automatically after seven days regardless. |

**Data types**

| Data type | Collected | Shared | Ephemeral | Required | Purposes |
| --- | --- | --- | --- | --- | --- |
| Photos and videos → **Photos** | Yes | No | No | Optional | App functionality |
| App activity → **Other user-generated content** | Yes | No | No | Optional | App functionality |
| Financial info → **Purchase history** | Yes | No | No | Optional | App functionality; Fraud prevention, security, and compliance |

- **Photos.** The photograph is sent to the developer's function. Google
  processes it on the developer's behalf, and Play does not count a transfer to
  a service provider acting for you as *sharing*.
  *Judgment call, ephemeral:* the function keeps nothing, but Google may keep a
  photograph for a limited period to detect abuse, as the paid Gemini API terms
  describe. Answering **No** is the answer that stays true under that retention.
- **Other user-generated content** now covers two things: the Open Food Facts
  barcode, as before, and the correction a person types to Bitey AI ("it is
  vegetarian"). Same answers for both.
- **Purchase history.** The Play purchase token goes to the function, which
  verifies it with Google Play and keeps a one-way hash of it, with the day and
  a count, for seven days. *Judgment call, type:* the token identifies a
  purchase rather than a device, so Purchase history fits better than *Device
  or other IDs*. The second purpose is the daily limit, which exists to stop
  abuse. *Shared:* the token goes back to Google Play, which issued it, only to
  be verified.

**Not declared, and why**

- **Health info / Fitness info.** What leaves the device is a photograph of
  food and an optional correction, both declared above. The diary, weight,
  profile and nutrition totals stay on the device, as before, and the estimate
  that comes back is not kept by the server. *Judgment call:* if Play review
  reads a meal photograph as health data, add **Health info** with the same
  answers as Photos; no code change is needed.
- **Approximate location.** Cloud Run's standard request logs record the
  caller's IP address for 30 days. Bitey never derives a location from it, and
  the privacy notice discloses the logging. *Judgment call:* declare
  Approximate location only if Play guidance or review treats infrastructure
  request logs as location collection.
- **App language.** It is sent so the answer comes back in the right language.
  It is an app setting, not one of Play's user data types.

#### From 1.0.6: App Check and Play Billing

1.0.6 replaced ML Kit with zxing-cpp, which has no network access: remove
anything declared for ML Kit. It added Firebase App Check, and from 1.0.6 Play
Billing connects only once someone uses Bitey AI. Two more rows:

| Data type | Collected | Shared | Ephemeral | Required | Purposes |
| --- | --- | --- | --- | --- | --- |
| Device or other IDs | Yes | No | Yes | Optional | Fraud prevention, security, and compliance |
| App info and performance → **Diagnostics** | Yes | No | No | Optional | App functionality |

- **Device or other IDs: App Check.** Firebase's Play data disclosure lists
  this type for App Check and for the Play Integrity token, plus a "Firebase
  user agent" (library and OS versions). Play Integrity's own terms list what
  it reads: package name, version, signing certificate, licence status and a
  device attestation; encrypted, not passed to third parties, deleted after a
  fixed retention. *Ephemeral:* the token only authorises one request and is
  not stored. *Optional:* it runs only for Bitey AI. Bitey creates no
  identifier of its own: on the Fold, after many exchanges, there is no
  Firebase installation ID file (`files/PersistedInstallation*`), only the
  heartbeat store that carries the user agent (checked 3 October 2026).
- **Diagnostics: Play Billing.** When it connects, Google's billing library
  sends Google device model and build, country, mobile network and locale.
  *Judgment call:* Play's payment-service exemption may cover this, since it
  goes to Google Play in connection with billing, but the privacy notice now
  describes it, and the form should not say less than the notice. Declared,
  not shared (Google Play is the payment provider), optional (only after a
  Bitey AI feature is used).

#### From the release after 1.0.10: diet with Bitey AI photos

"Use my diet when reading photos" (Settings → Bitey AI, off by default) sends
the profile's diet -- vegetarian, vegan or pescatarian, nothing else -- with
each photo, so an ambiguous dish is read the way the person eats. One more row:

| Data type | Collected | Shared | Ephemeral | Required | Purposes |
| --- | --- | --- | --- | --- | --- |
| Personal info → **Other info** | Yes | No | No | Optional | App functionality |

- *Judgment call, type:* a diet is not health information in Play's sense
  (medical history, symptoms) and not, by itself, a religious belief, though it
  can hint at one -- the reason it is opt-in. *Other info* is Play's bucket for
  personal details that fit no other type. If review reads it as **Health
  info**, move the row there with the same answers; no code change.
- *Ephemeral:* the function keeps nothing, but the diet sits in the prompt
  Gemini receives, which Google may keep for a limited period to detect abuse,
  as with the photograph. So **No**, like Photos.
- Upload the updated `store/plate-privacy.html` (5 October 2026) before the
  release goes out: it is the page that now describes the switch.

#### From the free tier: anonymous sign-in, background readings

The free tier signs each install in to Firebase Authentication anonymously
(`FreeTier.kt`) and sends the ID token with each reading and with the
allowance check the app makes when it opens. The function keeps a one-way hash
of the user ID with the day's counts for seven days (`functions/quota.js`);
Firebase keeps the anonymous account until its automatic clean-up deletes it,
which the docs say "might" happen "any time after 30 days post-creation" -- by
age, not inactivity, and with no upper bound. (The docs also say clean-up needs
Identity Platform; the console enabled it on plain Firebase Authentication,
and whether it takes effect there is unconfirmed: the test sign-ins of
22 November should be gone after about 22 December.) One row changes:

| Data type | Collected | Shared | Ephemeral | Required | Purposes |
| --- | --- | --- | --- | --- | --- |
| Device or other IDs | Yes | No | **No** (was Yes) | Optional | **App functionality**; Fraud prevention, security, and compliance |

- *Ephemeral:* App Check's token is still single-use, but the anonymous user ID
  is stored (hashed on the server, plain in Firebase), so the row as a whole is
  no longer ephemeral.
- *Purposes:* counting the free readings is app functionality; the daily limit
  and the shared pool exist to stop abuse.
- *Optional:* it is created only when a Bitey AI feature is first used.
- **Account creation methods: still None.** The anonymous account has no
  sign-in screen, name or email, and the person never creates or uses it as an
  account, so Play's account-deletion requirement does not apply to it.
  *Judgment call:* if review disagrees, the answer is "account deletion" via
  the privacy contact plus Firebase's 30-day clean-up; no code change.
- **Deletion requests: Yes** (chosen 29 November 2026). "No, but deleted
  within 90 days" no longer holds: Firebase's clean-up has no upper bound. The
  route today is the privacy contact. Pinned: "Withdraw AI consent" deleting
  the anonymous account through the function (needs the Firebase
  Authentication Admin role for `bitey-play`), which would make it an in-app
  route too.
- **Not declared:** the per-reading request ID (a random code per reading that
  identifies neither a person nor a device), the queue of readings kept on the
  phone, and notifications (shown by the device; nothing sent).
- Check Google's Play data disclosure for **Firebase Authentication** before
  submitting: if it lists a type not covered here for anonymous sign-in, add
  it.

#### From 1.1.9: the Wear OS companion

The phone sends a paired watch running Bitey today's calorie and macro totals,
the burn estimate, and the names and calories of the quick bites and meals the
watch offers (see "Bitey on your watch" in the privacy notice). It goes through
Google Play services' Wearable Data Layer, between the person's own devices,
and Google may relay it through its servers when the two are not connected
directly. Bitey's developer never receives it.

Whether Play counts that as *collection* is a judgement to make against Play's
current Data safety guidance, not something this guide can settle. If it does,
the conservative row is **Health and fitness → Health info** (the day's
intake), purpose **App functionality**, **not shared**, optional (only with a
watch), encrypted in transit. Record whichever answer is chosen here, and keep
it and the privacy notice in step.

### Wear OS release

The watch app is its own bundle in the same listing: `wear/`, package
`com.zandaulion.bitey`, with its own `versionCode` (from 1000001), signed with
the same upload key as the phone app. The Data Layer only connects the two
when both match.

1. Play Console → **Test and release → Advanced settings → Form factors**: add
   **Wear OS** and opt in to its review. Until that opt-in is approved, every
   release on the Wear OS tracks shows "Unavailable on Google Play" and the
   track stays inactive; nothing about the bundle is wrong. Do not upload
   again to get past it: each upload uses up its `versionCode` even if the
   release is never published (1000001 and 1000002 went that way).
2. Upload the watch AAB (`BiteyWearPlay_…`) to the **Wear OS** track; the phone
   AAB goes to the usual track. Each upload needs a `versionCode` no bundle in
   the listing has used.
3. Add the Wear OS screenshots from `screenshots/wear-*.png` (square, at least
   384 × 384, no frame, mask or transparency).
4. Ship the phone release that carries the watch's half (1.1.9 or later) no
   later than the watch app: without it the watch finds no phone and shows
   "Open Bitey on your phone".

### Other app-content tasks

- Complete the content-rating questionnaire accurately; do not claim medical
  diagnosis or treatment.
- Provide the camera permission declaration: camera access is user-initiated
  for barcode scanning and food photos; barcode recognition happens on-device.
- Complete the target audience, ads, and any developer-account verification
  tasks shown in Play Console truthfully. Bitey contains no ads.

## 5. Configure the subscription in Play Console

**Done on 20 September 2026**, once the 1.0.2 upload unlocked the page. Play
Console only enables the Subscriptions page after it has seen a build that
declares `com.android.vending.BILLING`; until then it reports that the app has
no subscriptions and offers only "Upload a new APK". The upload does not have
to be reviewed or released — it only has to exist on a track.

What was configured, recorded here because product and activated base plan IDs
can never be renamed or reused:

1. Ensure the developer payments profile is complete.
2. Go to **Monetize with Play → Products → Subscriptions** and create a
   subscription.
3. Enter:

   | Field | Value |
   | --- | --- |
   | Product ID | `bitey_ai` |
   | Name | `Bitey AI` |
   | Description | Private AI food-photo analysis, with 20 calls per day |

4. Add an **auto-renewing** base plan:

   | Base-plan ID | Period | Base price |
   | --- | --- | --- |
   | `monthly` | Monthly | €5.99 |
   | `yearly` | Yearly | €49.99 |

5. Choose the countries/regions in which you are ready to sell. Start with the
places where your tax and support arrangements are complete; expand later.
6. Do not add a free trial, introductory price, or promotional offer at launch.
   The shipped chooser intentionally displays only the two standard base plans.
7. Save and activate both base plans so Play can return them to authorised test
   accounts. Keep the **app release** confined to closed testing until the
   Firebase entitlement service is live.

The app reads localised price text from Google Play at runtime. Do not hardcode
converted local prices in the store listing or in app text.

## 6. Make and test the billing release

The source is already version **1.0.3** with `versionCode` **4**. Signing may
come from any of three places, in this order:

1. **Android Studio's wizard, which is the normal route.** Build → Generate
   Signed App Bundle → Android App Bundle, then choose the keystore and enter
   its passwords there. The wizard passes them to Gradle as the
   `android.injected.signing.*` properties, which the build reads first. Android
   Studio remembers the last keystore and alias, so this is one dialog.
2. The ignored local file `android/keystore.properties`, copied from
   `android/keystore.properties.example`. It must sit beside
   `android/settings.gradle.kts` — that folder is the Gradle build root, and a
   copy in the repository root is not read. On Windows, confirm the name is not
   `keystore.properties.txt`. `storeFile` resolves against `android/`; an
   absolute path with forward slashes is surer. Never paste those values into
   chat or GitHub.
3. The `BITEY_*` environment variables, for a machine where neither of the
   above fits.

If the build stops at `preReleaseBuild`, the failure names the exact inputs
that are missing and the absolute path it read, or the keystore path it could
not find. It never prints their values.

The signed bundle is written to
`android/app/build/outputs/bundle/release/app-release.aab`; copy it out to the
local APK folder under its release name. The build refuses to finish if signing
is absent, so an unsigned bundle cannot be confused with an upload-ready one.

A command-line `gradle :app:bundleRelease` from `android/` works too, but note
there is no `gradlew` script in the repository: the wrapper properties pin
Gradle 9.6.0 for AGP 9.4.1, and Android Studio supplies the distribution.
4. Upload that AAB to the closed test track, create a release, and wait for it
   to become available.
5. In Play Console, add only test-account email addresses under **License
   testing**. Keep that list in Play Console, not in this repository.
6. On a real device, install from the Play opt-in link while signed in with a
   licence-test account. Do not use a random sideloaded production APK as the
   only billing test.

Test this list before any production rollout:

- Monthly purchase completes and unlocks the photo entry point.
- Yearly purchase completes and shows the correct selected plan in the Play
  purchase sheet.
- User cancels the Play purchase sheet.
- Pending/declined purchase keeps the feature locked.
- Restore works after reinstall and after returning to the app.
- Manage subscription opens Google Play's subscription page.
- A non-licence tester is not accidentally charged during test validation.
- The regular, non-AI diary remains usable with no subscription.

Google Play's licence-test methods use test payment instruments, and test
subscription periods are accelerated. Still run at least one test with a
non-licence tester before production so the app does not depend on test-only
behaviour.

## 7. Firebase/Gemini work — do this *before selling Bitey AI*

This is a later implementation milestone, not a Play Console toggle.

1. Create or choose a Firebase project under the intended business ownership
   and enable billing/budgets there.
2. Use Firebase AI Logic's guided setup and enable Firebase App Check. Do not
   embed a standalone Gemini API key in Bitey or in GitHub. Firebase's current
   AI Logic setup uses a managed service identity for authorisation.
3. Implement a Firebase endpoint that receives a Play purchase token only over
   HTTPS, verifies it with the Google Play Developer API, and grants access
   only for a valid, unexpired subscription.
4. Enforce a **hard 20-call-per-day limit** on that server, keyed to a privacy-
   preserving entitlement identity. Never enforce the paid quota only in the
   Android client.
5. Send only the photo and minimal prompt data required for the requested food
   analysis. Do not upload the local diary, backup ZIP, or unrelated profile
   data.
6. Add retries, abuse controls, monitoring, an alerting budget, and a way to
   revoke access for refunded or expired subscriptions.
7. Update the privacy notice, in-app disclosure/consent, and Data Safety form
   before shipping the Firebase-enabled build. That version will transmit food
   photos and may handle health-related data off-device, so the current
   declaration will no longer be sufficient.

## 8. Production checklist

Only after steps 1–7 are true:

- [ ] Closed-test feedback is resolved.
- [ ] The privacy-policy URL and monitored non-personal alias are live.
- [ ] Store text, graphics, and screenshots pass Console validation.
- [ ] All App content, Data Safety, and permission answers match the exact
      release binary.
- [ ] `bitey_ai`, `monthly`, and `yearly` have been tested with Play.
- [ ] Firebase verifies purchases and enforces the hard daily cap.
- [ ] The Firebase/Gemini data-flow disclosures are live before the AI build.
- [ ] The production AAB has a higher version code than every test AAB.
- [ ] A final real-device smoke test passes without the emulator.

Then promote the tested release gradually, monitor crashes, reviews, failed
payments, and AI spending, and keep the next rollout easy to halt.

## Official references

- [Create and manage Play subscriptions](https://support.google.com/googleplay/android-developer/answer/140504)
- [Test a Google Play Billing integration](https://developer.android.com/google/play/billing/test)
- [Google Play Data Safety guidance](https://support.google.com/googleplay/android-developer/answer/10787469)
- [Play store-listing asset requirements](https://support.google.com/googleplay/android-developer/answer/9866151)
- [Firebase AI Logic](https://firebase.google.com/docs/ai-logic)
- [Secure Play Billing verification](https://developer.android.com/google/play/billing/security)
