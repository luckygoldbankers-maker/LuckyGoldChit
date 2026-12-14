LUCKY GOLD CHIT – Android APK Demo

உங்கள் PC-யில் 2GB RAM இருப்பதால் Android Studio-வில் build செய்ய வேண்டாம்.
இந்த project-ஐ GitHub-ல் வைத்து GitHub Actions cloud-ல் APK build செய்யும் வகையில் அமைக்கப்பட்டுள்ளது.

APK உருவாக்க:
1. GitHub.com-ல் இலவச account உருவாக்கவும் / login செய்யவும்.
2. New repository உருவாக்கவும் (உதா: LuckyGoldChit).
3. இந்த ZIP-ஐ Extract செய்து உள்ளே உள்ள எல்லா கோப்புகளையும் repository-க்கு upload செய்யவும்.
   .github என்ற மறைக்கப்பட்ட folder-ஐயும் upload செய்ய வேண்டும்.
4. GitHub repository-ல் Actions tab திறக்கவும்.
5. "Build Lucky Gold Chit APK" workflow தேர்வு செய்து "Run workflow" அழுத்தவும்.
6. Build முடிந்ததும் workflow run-ஐ திறந்து Artifacts பகுதியில் LuckyGoldChit-debug-apk download செய்யவும்.
7. ZIP-ஐ extract செய்து app-debug.apk-ஐ Android phone-க்கு அனுப்பி install செய்யவும்.

Demo Login:
Admin ID: admin
Admin Password: 1234
Customer: ஏதேனும் 10 இலக்க மொபைல் எண்
Customer PIN: 1234

மிக முக்கியம்:
இது UI மற்றும் flow சோதனைக்கான ஆரம்ப Demo மட்டுமே. Data அதே Android சாதனத்தில் உள்ளூராக சேமிக்கப்படுகிறது. வேறு customer-களின் போன்களுக்கிடையே sync ஆகாது. UPI பணம் உண்மையில் வசூலிக்கப்படாது; UTR விவரம் மட்டும் Demo-வில் பதிவு செய்யப்படும். உண்மையான வாடிக்கையாளர்களிடம் பயன்படுத்துவதற்கு முன் secure online database, real authentication, server-side admin verification, privacy/security மற்றும் பொருந்தும் சட்ட/நிதி விதிமுறைகள் சேர்க்கப்பட வேண்டும்.
