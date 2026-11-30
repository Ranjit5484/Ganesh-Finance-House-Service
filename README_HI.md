# Ganesh Finance House Service — Android Studio Starter

यह एक शुरुआती Android Studio प्रोजेक्ट है। इसमें Login, Dashboard, Customer Registration,
Loan Application, KYC/CIBIL review, EMI/Repayment और Reports के demo screens हैं।

## खोलने का तरीका
1. Android Studio में इस ZIP को Extract करें।
2. Android Studio में **Open** चुनकर `GaneshFinanceHouseService` फ़ोल्डर खोलें।
3. Gradle sync पूरा होने दें और Android SDK 35 उपलब्ध रखें।
4. Emulator या Android फोन पर Run करें।

## जरूरी सीमाएँ
- यह **starter/demo prototype** है, production-ready finance app नहीं।
- Login अभी असली authentication नहीं करता।
- ग्राहक/लोन/EMI डेटा अभी database में save नहीं होता।
- PAN/Aadhaar verification, CIBIL, bank disbursement, UPI AutoPay और SMS/WhatsApp reminders जुड़े नहीं हैं।
- इन सुविधाओं के लिए अधिकृत API/provider, customer consent, secure backend, encryption,
  access control, audit logs और कानूनी/नियामकीय समीक्षा जरूरी होगी।
- Aadhaar/PAN जैसे संवेदनशील नंबर demo में वास्तविक रूप से न डालें।

## Build
Android Studio से Gradle sync और Run करें। इस starter ZIP में APK शामिल नहीं है।

## APK बनाने का आसान विकल्प (GitHub Actions)
इस ZIP को GitHub पर नए repository में upload करें। फिर repository के **Actions** tab में
**Build demo APK** workflow चलाएँ। सफल build के बाद workflow run के **Artifacts** भाग से
`GaneshFinanceHouseService-demo-apk` डाउनलोड करें। यह debug/demo APK होगा, Play Store
release नहीं। Build के लिए internet और GitHub account आवश्यक हैं।
