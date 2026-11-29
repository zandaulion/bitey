# Bitey — Private Food Log: Privacy Policy

**Last updated:** 29 November 2026
**Developer:** Zandaulion
**Privacy contact:** **zandaulion@gmail.com**

This Privacy Notice applies to the Android app **Bitey — Private Food Log**
(“Bitey”, “the app”). Bitey is designed as an on-device food diary: it does
not require an account and does not operate a server that stores your diary.

## The short version

Your diary stays on your device. Bitey does not sell your data, show ads, or
use third-party analytics or advertising SDKs. Two features send something off
your device, and only when you use them:

- **Barcode lookups** send a barcode you scanned directly to Open Food Facts.
- **Bitey AI**, an optional feature — a few free readings a day, and a paid
  subscription for more — sends a meal description you type or a food photograph you choose —
  and any correction you type, and your diet if you turn that on — to Bitey’s
  analysis server, where Google’s Gemini reads it. Bitey asks for your consent
  before the first photograph is sent, and separately before the first meal description is sent.

Using Bitey AI also involves Google services — an anonymous sign-in for the
free readings, Google Play's billing for the subscription, and Google's
app-verification check — which are described below. Nothing else
leaves your device: not your diary, weight, other photos, or your profile —
apart from your diet, and only if you choose to send it as described below,
and today's totals and meal names sent to your own watch if you install
Bitey on one.

## Information Bitey stores on your device

Bitey stores the following information in Android app-private storage on the
device where you use it:

- Food diary entries, including food names, portions, meal times, nutrition
  values, and whether an item was entered manually, from a barcode, or as a
  quick bite. For an item Bitey AI estimated, the weight it first suggested is
  kept alongside any weight you set.
- Weigh-ins and the trend calculations made from them.
- Profile details you choose to enter, such as height, weight, birth year,
  activity level, dietary preference, and nutrition goal. These are
  health-related details.
- Food photographs that you choose to save with diary entries.
- Cached food and nutrition information for barcodes you have looked up, and
  nutrition values you typed for a barcode that Open Food Facts could not
  supply.
- Your app language; whether future Open Food Facts lookups may proceed
  without being asked again; whether you have agreed to send photographs and
  meal descriptions to Bitey AI; and whether your diet is used when reading
  photographs.
- Bitey AI readings still on their way: when you leave Bitey while a photo or
  description is being read, or have no connection, the photo or description
  is kept in app-private storage until it has been read, then saved to your
  diary like any other entry and removed from the queue. A reading nobody
  acts on is deleted after seven days.
- How many free Bitey AI readings the server last said you have left today.

This information is used only to provide Bitey’s diary, nutrition, trend,
search, language, and backup features on your device. We do not receive a
copy of it.

## Camera and photographs

Bitey requests camera access only when you choose a feature that needs it,
such as scanning a barcode or taking a food photograph. Barcode reading happens
on-device. Food photographs are stored on your device when you save the
associated diary entry. A photograph leaves your device only if you send it to
Bitey AI, as described next.

## Bitey AI meal analysis

Bitey AI is optional. Without a subscription you get a few free readings a
day — currently two, plus one correction; with the paid subscription, bought
and managed through Google Play, you get more. When you use it, Bitey
estimates what is on your plate from a photograph.
Before the first photograph is sent, Bitey shows what will be sent and asks for
your consent. You can withdraw consent at any time in Bitey’s Settings; the
next photograph will ask again.

**What is sent.** Each time you ask Bitey AI to read a photograph, your device
sends, over HTTPS, to Bitey’s analysis server, a Google Cloud function operated
by the developer in Belgium (Google Cloud region europe-west1):

- The photograph you took or chose.
- Any correction you typed about it, such as “it is vegetarian”.
- Your app language, so the answer comes back in it.
- Your diet — vegetarian, vegan or pescatarian — but only if you turn on “Use
  my diet when reading photos” in Bitey’s Settings. It is off unless you turn
  it on, and you can turn it off at any time. It helps the model read a dish
  that could be made either way, such as a wrap whose filling could be meat or
  falafel. Other diet settings, and the rest of your profile, are never sent.
- If you subscribe, a Google Play purchase token: an opaque code that
  identifies your subscription purchase. It is not your Google account and
  does not name you.
- For the free readings, a Firebase ID token from Bitey's anonymous sign-in
  (described below): a short-lived code that identifies this installation of
  Bitey, not you. It is not linked to your name, email or Google account.
- A random code for each reading, so that a reading resent after a lost
  connection is not counted twice.
- Standard connection information that any internet service receives, such as
  your IP address and request time.

Your diary, weight, other photographs, backups and the rest of your profile
are not sent. A diet can suggest religious or philosophical beliefs, which is
why it is sent only when you choose to send it.

**What happens to it.** The server asks Google Play whether the purchase token
belongs to an active Bitey AI subscription — or, for the free readings,
checks the anonymous sign-in and how many free readings are left today — then
passes the photograph, your
correction and, if you turned it on, your diet to Google’s Gemini, which returns an estimate of the foods and
nutrition. Google processes the photograph on the developer’s behalf under the
Gemini API’s terms for paid services, which do not permit Google to use it to
improve Google’s products. Google may keep it for a limited period to detect
abuse, as those terms describe. Gemini is a separate Google service from the
server: while the server runs in Belgium, Gemini may process the photograph in
Google data centres outside the European Union. The estimate comes back to
your device. If you are still looking at it, you review and save it like any
other diary entry; if you have left Bitey, Bitey saves it to your diary,
marked as not yet checked, and — if you allow notifications — tells you so.
The notification is shown by your device; nothing about it is sent anywhere.

**What is kept.** Bitey’s server does not store the photograph, your
correction, your diet, or the estimate. To enforce the daily limits, it keeps
a counter for each subscription, or each anonymous installation, and day: a
one-way hash of the purchase token or of the anonymous sign-in's user ID, the
date, the number of readings (and, for free readings, corrections) used, and
the random codes of that day's readings. Neither the token nor the user ID is
stored. It also keeps one count per day of all free readings across the app,
which identifies nobody. The counters are held in Belgium too, and each is
deleted automatically seven days after its day ends. The server’s
own logs record technical details — the hash, token counts, whether a request
succeeded, and, when Bitey AI turns a reading down, the reason (for example
"no food found") and whether it was a photo, a description or a leftovers
check — but not the photograph, a description, your correction, or the
estimate.
Separately, Google Cloud keeps standard request logs for the server, which
record each request’s IP address, time, and outcome, for 30 days. Bitey does
not use them to work out where you are.

**Meal descriptions.** Bitey AI can also estimate a meal from a description
you type, when you tap Estimate meal, instead of from a photograph. Bitey asks
for separate consent before the first description is sent. A text request
sends the description, your app language and the same purchase token or
anonymous sign-in token to the same analysis server, which checks them the
same way; it counts towards
the same daily limit as photographs. No photograph, diet or profile goes with
it. Gemini processes the description under the same terms as a photograph, and
Bitey’s server does not store it, in its database or in its logs. You can
withdraw consent for photographs and for descriptions in Settings. Searching
the food table and typing exact nutrition values do not use Bitey AI.

## Google services used with Bitey AI

Three Google libraries built into Bitey contact Google, and only in
connection with Bitey AI. None receives your meal descriptions, photographs,
diary, weight, or profile.

**Anonymous sign-in (Firebase Authentication).** The first time you use a
Bitey AI feature, Bitey signs in to Firebase, Google's app platform,
anonymously: there is no account screen, and no name, email address or Google
account is involved. Firebase creates a random user ID for this installation
and keeps it with its creation and last sign-in times; Bitey's server uses it
only to count your free readings. Once you have used a free reading, Bitey also
asks the server how many are left each time you open it, so the counter on its
buttons is right; that request carries no photograph or description and counts
nothing. Bitey has Firebase's automatic clean-up turned on, which can delete
an anonymous account once it is more than 30 days old; Bitey then signs in
afresh the next time it needs to. Uninstalling Bitey or clearing its storage
stops Bitey using the old account, and it signs in afresh the next time. To
have your data deleted sooner, contact us at the address above.

**Google Play Billing.** Bitey AI is bought and managed through Google Play.
Bitey connects to Google Play's billing service only after you first use a
Bitey AI feature — a photo or text-estimation action, the plans, Restore or Manage — and from then
on it checks your subscription when Bitey opens. When it connects, Google's
billing library sends Google technical information such as your device model
and Android version, country, mobile network and language. Google uses it to
operate Play billing; Bitey does not receive it. If you only keep a diary,
Bitey never connects to Google Play's billing service.

**App verification (Firebase App Check with Google Play Integrity).** Before a photograph or meal description is sent to Bitey AI, Bitey asks Google Play to confirm that the
request comes from the genuine Bitey app, installed from Google Play, on a
genuine device. To answer, Google Play checks the app's package, version,
signing certificate and licence, and an attestation from your device; Firebase,
Google's app platform, then issues a short-lived token that Bitey's server
checks before it accepts the photograph or description. Firebase also receives technical
details such as the library and Android versions. This keeps the service
from being used by copies of the app or by scripts. Bitey does not create an
identifier for you or your device for this, and Bitey's server does not store
the token.

Google handles this information under the [Google Privacy
Policy](https://policies.google.com/privacy).

## Optional Open Food Facts barcode lookups

Bitey includes a packaged food database and first checks food data already
stored on your device. If a scanned barcode is not cached, Bitey asks before
contacting Open Food Facts. You may allow that one lookup, decline it and enter
the food manually, or choose “always allow” for future cache misses. You can
turn that setting off in Bitey’s Settings at any time.

When you allow a lookup, Bitey sends the barcode directly from your device to
Open Food Facts. Open Food Facts receives:

- The barcode you scanned.
- Standard connection information that any internet service receives, such as
  your IP address, request time, and a non-personal Bitey app identifier.

Bitey does not send your diary, profile, weight, food photographs, account
information, or a persistent device identifier with this request. If Open Food
Facts returns a product, Bitey saves its nutrition data only on your device for
later offline use. Open Food Facts is an independent service; its handling of
the request is governed by its own privacy information.

## Bitey on your watch

If you install Bitey on a Wear OS watch paired with your phone, the phone
sends the watch today's calorie, protein, carbohydrate, fat and fibre totals,
your estimated daily burn, and the names and calories of the quick bites and
recent meals the watch offers, so that it can show them. No portions,
photographs, weigh-ins or profile details are sent. When you log or undo a
meal on the watch, the watch asks your phone, which saves the change in your
diary there. The watch keeps only the last figures it received, to show on
its tiles and complications, and removes them when Bitey is uninstalled from
it.

This goes between your own devices through Google Play services' connection
for paired watches. When the phone and watch are not connected to each other
directly, Google may relay it through its servers. Bitey does not receive a
copy.

## Search, analytics, advertising, and tracking

Manual food search uses a food table packaged with the app. It does not send
your search terms to the developer or a search provider.

Bitey does not include advertising, advertising identifiers, behavioral
analytics, or third-party analytics SDKs. Barcodes are read on the device by
an open-source library that has no network access. It does not sell, rent, or share
your personal or health-related information for advertising or marketing.

## Backups and exports

When you choose to export a backup, Bitey creates a ZIP file containing the
diary data and, if selected, your photos. The app writes the file only to the
location you choose through Android’s file picker. Bitey does not upload or
sync the backup. If you choose a cloud folder, email it, or otherwise share it,
the provider or recipient you choose handles that copy under its own terms.

Backups can contain sensitive health-related and photo data. Keep them private.

## Retention and deletion

Your data remains on your device until you delete it, replace it by restoring a
backup, clear Bitey’s storage in Android Settings, or uninstall Bitey. Deleting
or uninstalling the app removes the app’s local copy; because Bitey does not
operate a diary server, there is no remote diary copy for us to delete.

Exported backups are separate files. Deleting the app does not delete backups
you saved elsewhere; delete those files yourself if you no longer want them.
Cached barcode foods are removed with Bitey’s app storage.

For Bitey AI, the daily reading counters described above are deleted
automatically seven days after their day ends, the server’s request logs
after 30 days. The anonymous sign-in is kept by Firebase until its automatic
clean-up deletes it, which can happen once it is more than 30 days old. Your subscription itself is held
by Google Play; cancel it in Google Play’s subscription settings.

## Security

Bitey keeps diary data in Android app-private storage and limits its packaged
WebView to the app’s own local interface. Optional Open Food Facts requests and
Bitey AI requests use HTTPS. The Google Play purchase token and the anonymous
sign-in token are handled only by Bitey’s native code and are never exposed to
the app’s web interface. No method of storage or transmission is completely secure, so protect
your device and any backups with the security controls available to you.

## Children and health information

Bitey is not a medical device and does not provide medical advice. Do not use
it to diagnose, treat, cure, or prevent a medical condition. The app is not
directed to children.

## Changes to this notice

If Bitey’s data practices change, for example if a future version adds
account-based syncing, this notice will be updated before or when that change
is released. Material new handling of sensitive data will also be explained in
the app where required.

## Contact

For privacy questions, requests, or concerns, contact the developer at the
privacy contact shown at the top of this notice.

---

## Publication checklist — not part of the public notice

1. Replace the bold privacy-contact placeholder with a working monitored email
   address and make the same contact available in the Google Play listing.
2. Publish this notice at a public, non-geofenced, non-editable HTTPS URL
   (not a PDF), then add that URL to Play Console and an in-app Privacy Notice
   link.
3. Complete Play Console’s Data safety form from the released binary, not from
   this document alone. Audit the optional Open Food Facts barcode transfer,
   the camera permission, and — from 1.0.5 — the Bitey AI photo and purchase
   token transfer in particular.
4. The Firestore TTL policy on collection group `ai_usage`, field `expireAt`,
   is what keeps the seven-day retention stated above. It is declared in
   `firestore.indexes.json` and was deployed on 3 October 2026 (until then the
   counters were not being deleted). Check it with
   `firebase firestore:indexes --project plate-cc703`.
5. Update this notice, the Data safety form, and the in-app disclosure before
   enabling cloud sync, analytics, or any other new third-party data flow.
6. From the free tier (November 2026): the TTL policies on `ai_usage_free` and
   `ai_usage_free_pool`, field `expireAt`, keep the same seven-day retention.
   Firebase Authentication's auto clean-up of anonymous accounts after 30 days
   must stay on. The Data safety form gains "Device or other IDs" (the
   anonymous user ID): collected, not shared, for app functionality and fraud
   prevention.
