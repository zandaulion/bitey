# Terms of Service — Bitey — Private Food Log

**Effective date:** {{EFFECTIVE_DATE}}

These terms apply to the Android app Bitey — Private Food Log (package
com.zandaulion.bitey, “the app”), including its Wear OS companion, and to
Bitey AI, including its free daily readings and the optional subscription. By
installing or using the app, you agree to these terms. If you do not agree,
please do not use the app.

## 1. Who we are

The app is published under the name Zandaulion by {{TRADER_NAME}},
{{TRADER_ADDRESS}} (“we”, “us”). We provide the app as a trader, in the course
of our business.

Contact: zandaulion@gmail.com

## 2. The app and its open-source licence

You may use the app for your own personal, non-commercial food logging.

The app’s source code is published on GitHub under the GNU General Public
License, version 3. That licence governs your use of the code, and nothing in
these terms limits the rights it gives you. The name Bitey, the mascot and the
Google Play listing are ours. Please do not publish a modified version in a way
that suggests it is our official app.

Bitey AI runs on our server, so it is a service rather than part of the code
you receive. You may not get around its subscription check or daily limits —
including by reinstalling the app or clearing its data to get more free
readings — use it from anything other than the app, or use it to send content
that is unlawful or not a meal.

## 3. Free features

The food diary, food search, barcode lookups, exact-number entry, weigh-ins,
trends, backups and the Wear OS companion are free, with no ads. So are a few
Bitey AI readings a day (see section 4).

## 4. Bitey AI

- **What it is:** Bitey AI estimates the foods, portions and nutrition of a
  meal from a photograph or a description you type. You can review and adjust
  every estimate. A reading that finishes after you have left the app is saved
  to your diary marked as not yet checked, for you to confirm or correct.
- **Free readings:** without a subscription you get a few free readings a day —
  currently two, plus one correction. The app shows how many you have left and
  when they come back. We may change these numbers. Free readings may also be
  unavailable for the rest of a day once the free readings used by everyone
  that day reach our daily limit.
- **Plans and price:** for more readings, Bitey AI is a monthly or yearly
  subscription bought through Google Play. The price, including any taxes
  Google Play applies, and any free trial you are offered, with when charging
  starts, are shown in Google Play before you subscribe.
- **Renewal:** the subscription renews automatically at the end of each period
  until you cancel it.
- **Cancelling:** you can cancel at any time in Google Play’s subscription
  settings. Bitey AI stays available until the end of the period you have paid
  for. Uninstalling the app does not cancel a subscription.
- **Payment:** Google Play processes the payment, and its own terms also apply.
  We never receive your payment details. The subscription is linked to the
  Google account used to buy it.
- **Daily limit:** each subscription has a daily limit of readings, which keeps
  the service sustainable for everyone.

## 5. Estimates are not medical advice

Bitey AI’s estimates, the nutrition values in the food table and the
calculations of what you burn are estimates. They can be wrong, so check them,
especially for foods that matter to your health, and readings saved while you
were away from the app.

Bitey is not a medical device and does not provide medical advice. Do not use
it to diagnose, treat, cure or prevent any condition. If you have a medical
condition, an eating disorder or special dietary needs, follow the advice of a
qualified professional.

## 6. Your right of withdrawal and refunds (EEA and UK consumers)

If you are a consumer in the European Economic Area or the United Kingdom, you
may have a right to withdraw from a new subscription within 14 days, under the
law of your country. To use it, contact us or request a refund through Google
Play. Google Play’s refund policies also apply.

## 7. Your statutory rights

If you are a consumer, you have legal rights if the app or Bitey AI is faulty
or not as described. These include repair, price reduction or refund, depending
on the law of your country. Nothing in these terms limits those rights. If
something does not work as it should, contact us and we will try to fix it.

## 8. Updates and availability

We may update the app to fix problems, improve it or keep it working with
Android, Wear OS and Google Play. Bitey AI depends on our server and on
Google’s Gemini, and may occasionally be unavailable. If we stop offering Bitey
AI, we will stop charging for it and tell you in the app. Rights you have under
consumer law for a period you have already paid for are not affected.

## 9. Your diary

Your diary, weigh-ins, photos and profile are stored only on your device, and
are deleted if you uninstall the app or clear its data. You can export a backup
at any time, and keeping it safe is up to you. We do not keep a copy of your
diary and cannot recover it for you.

## 10. Privacy

How the app and Bitey AI handle information, including what is sent to Bitey
AI, is explained in the [Privacy Policy](https://zandaulion.com/bitey-privacy.html).

## 11. Our responsibility to you

We are responsible for loss or damage you suffer that is a foreseeable result
of our breaking these terms or failing to use reasonable care and skill. We are
not responsible for loss that was not foreseeable.

We do not exclude or limit our liability where it would be unlawful to do so.
This includes liability for death or personal injury caused by our negligence,
for fraud, and under mandatory consumer law.

The app is for personal use. We are not responsible for business losses.

## 12. Changes to these terms

We may update these terms, for example when the app or the law changes. We
will show the new effective date at the top of this page. If a change affects
your subscription, we will tell you in the app before it takes effect, and you
can cancel before then.

## 13. Law and disputes

These terms are governed by the law of Romania. If you are a consumer, you also
keep the protection of the mandatory laws of the country where you live, and
you can bring a claim in the courts there.

If you have a complaint, please contact us first at zandaulion@gmail.com, and
we will try to resolve it quickly. You can also contact your national consumer
protection authority.

---

## Publication checklist — not part of the public terms

1. **This file is the source.** The published page is
   https://zandaulion.com/bitey-terms.html, in the `zandaulion.com` repository.
   Change the wording here first, then carry it to the page.
2. **Placeholders.** This repository is public, so it holds no personal
   details. When publishing, replace `{{TRADER_NAME}}` and `{{TRADER_ADDRESS}}`
   with the trader's legal name and geographic address, which EU consumer law
   requires on the published page, and `{{EFFECTIVE_DATE}}` with the date the
   change goes live. Never commit the filled-in values here.
3. **The free tier.** The numbers in section 4 ("currently two, plus one
   correction") follow Firestore `config/free_tier`. Change both together, and
   the privacy notice's "currently two" as well.
4. **Changes affecting subscribers** (section 12) need an in-app notice before
   they take effect. Adding or changing the free readings does not; changing
   the subscription's price, limit or what it includes does.
