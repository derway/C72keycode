# C72keycode

C72 手持裝置的按鍵碼測試工具(Android / Jetpack Compose)。

按下裝置上的硬體鍵(掃描鍵、側鍵、功能鍵等),畫面即時顯示該鍵的 **KeyCode**、按鍵名稱、DOWN/UP 動作與 Scan Code,並列出本機硬體資訊。

## 下載

直接下載安裝(免自行編譯):

➡️ **[下載最新版 APK (app-release.apk)](https://github.com/derway/C72keycode/releases/latest/download/app-release.apk)**

所有版本:[Releases 頁面](https://github.com/derway/C72keycode/releases)

> 安裝時若提示來源不明,請於系統設定允許「安裝未知來源應用程式」。

## 功能

- 即時顯示按鍵 **KeyCode** 與按鍵名稱(如 `KEYCODE_ENTER`)
- 顯示按鍵動作(DOWN / UP)、Scan Code、重複次數
- 顯示裝置硬體資訊(製造商、型號、Android 版本、SDK 等)

## 自行編譯

```bash
# Debug 版(體積較大,免簽章設定)
./gradlew assembleDebug

# Release 版(R8 瘦身,約 0.8 MB)
./gradlew assembleRelease
```

產出位置:`app/build/outputs/apk/`

## 備註

- Release 版目前以 **debug 金鑰**簽章,方便內部測試;正式對外發佈應改用專用 keystore。
- 最低支援 Android 7.0(API 24)。
