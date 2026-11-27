# Réponses — Séance 1

## Q1. Balise du manifeste indiquant l'écran de lancement
C'est la balise `<activity>` qui contient l'intent-filter avec l'action `android.intent.action.MAIN` et la catégorie `android.intent.category.LAUNCHER`[cite: 3].

## Q2. Valeurs et significations de minSdk, targetSdk et compileSdk
- **minSdk** : version minimale d'Android acceptée pour installer l'application (`24` pour ce projet)[cite: 2, 3].
- **targetSdk** : version d'Android pour laquelle l'application est ciblée et testée[cite: 3].
- **compileSdk** : version du SDK Android utilisée par Android Studio pour compiler le projet[cite: 3].

## Q3. Dossier `res/mipmap-*` et utilité des plusieurs versions
Il sert à ranger les icônes de lancement de l'application. Plusieurs versions existent selon la densité d'écran de l'appareil afin que l'icône reste nette partout[cite: 4].