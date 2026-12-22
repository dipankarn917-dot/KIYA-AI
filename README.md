# KIYA AI — Android starter

KIYA is planned as an Assamese/Hindi/English AI companion for Android.

## Current status
This is the first Android app scaffold. It includes a Compose chat screen and a GitHub Actions workflow that builds a debug APK. The current replies are **local demo responses**; no live AI, voice, video, WhatsApp, or persistent memory is connected yet.

## Build an APK
1. Upload these files to `https://github.com/dipankarn917-dot/KIYA-AI`.
2. Open the repository's **Actions** tab.
3. Select **Build KIYA AI APK** and run the workflow (or push to `main`).
4. Download the `KIYA-AI-debug-apk` artifact from the completed workflow.

## Planned implementation order
1. Secure backend and live AI chat (API keys stay on the server, never in the APK).
2. User-controlled long-term memory and companion persona settings.
3. Speech-to-text and text-to-speech.
4. Avatar and real-time video experience.
5. Android assistant actions with explicit permissions and confirmation.
6. WhatsApp integration only through supported official APIs; no scraping or unauthorized account automation.

## Important
- Never commit API keys, passwords, signing keys, or personal tokens.
- Voice/video and messaging features require provider accounts, permissions, and sometimes paid services.
- KIYA is an AI companion, not a real human. Make that clear in the app.
