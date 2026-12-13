# گپانه اندروید 0.2.0

## محتویات
- پروژه Native Android با Java (بدون Android Studio یا کتابخانه خارجی)
- اتصال چند سایت وردپرسی از طریق HTTPS و Application Password
- ذخیره رمزها با AES-GCM و Android Keystore
- فهرست گفتگوها و تشخیص پاسخ ساختاری نامعتبر API
- مشاهده پیام‌ها، ارسال پاسخ، باز/بسته‌کردن و بایگانی گفتگو
- رابط راست‌چین با رنگ‌بندی آبی/فیروزه‌ای

## بارگذاری در GitHub
محتویات پوشه پروژه را در ریشه مخزن `gapane-android` جایگزین کنید. فایل‌ها و پوشه‌های مخفی موجود در مخزن، مخصوصاً `.github/workflows/build-apk.yml` را حذف نکنید. سپس از تب Actions، گردش کار Build Android APK را اجرا کنید.

## سازگاری
این اپ برای API افزونه Gapane با مسیرهای `/wp-json/gapane/v1/` طراحی شده است. عملیات بایگانی به وجود endpoint `POST /conversations/{id}/archive` وابسته است.

## نکته امنیتی
از Application Password وردپرس استفاده کنید، نه رمز اصلی حساب. آدرس سایت باید HTTPS باشد.
