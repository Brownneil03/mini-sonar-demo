# Mini projet SonarQube – Demo Java (Windows)

Ce dossier contient un tout petit projet Maven (Java 17) pour réaliser le mini-projet demandé :
- Analyser la qualité de code avec SonarQube
- Corriger les problèmes
- Re-analyser et comparer

## 0) Prérequis (Windows)
1. Java JDK 17 installé et `JAVA_HOME` configuré
2. Maven installé et `MAVEN_HOME` + `%MAVEN_HOME%\bin` dans `PATH`
3. SonarQube Community (8.9 LTS ou 9.x) téléchargé et démarré

### Installer Java 17
- Téléchargez Temurin 17: https://adoptium.net/
- Après installation, vérifiez :
```powershell
java -version
```

### Installer Maven
- Téléchargez Apache Maven: https://maven.apache.org/download.cgi
- Dézippez, puis créez la variable d’environnement `MAVEN_HOME` vers le dossier maven, ajoutez `%MAVEN_HOME%\bin` au `PATH`.
- Vérifiez :
```powershell
mvn -v
```

### Installer et lancer SonarQube
- Téléchargez SonarQube Community (Windows): https://www.sonarsource.com/products/sonarqube/downloads/
- Dézippez par exemple dans `C:\sonarqube`.
- Lancez : `C:\sonarqube\bin\windows-x86-64\StartSonar.bat` (la première fois, attendez ~1-2 min)
- Ouvrez http://localhost:9000 (login par défaut: admin / admin, changez le mot de passe la 1ère fois)

### (Option) Config Maven `settings.xml`
Si votre Maven n’a pas encore le pluginGroup sonar, ajoutez dans `%MAVEN_HOME%/conf/settings.xml` :
```xml
<settings>
  <pluginGroups>
    <pluginGroup>org.sonarsource.scanner.maven</pluginGroup>
  </pluginGroups>
</settings>
```

## 1) Construire localement ce projet
Dans ce dossier :
```powershell
mvn clean verify
```
- Les tests JUnit tournent, JaCoCo génère un rapport `target/site/jacoco/index.html`.

## 2) Créer un projet dans SonarQube et générer un token
1. Sur http://localhost:9000 : Projects > Create Project > "Manually"
2. Donnez un `Project key` par ex. `MiniSonarDemo`
3. Cliquez `Set up`, puis choisissez l’option `Maven`
4. Générez un token (copiez-le, vous en aurez besoin)

## 3) Lancer l’analyse initiale (avec problems)
Exécutez la commande ci-dessous en remplaçant `YOUR_TOKEN` et éventuellement la clé projet :
```powershell
mvn clean verify sonar:sonar -Dsonar.projectKey=MiniSonarDemo -Dsonar.host.url=http://localhost:9000 -Dsonar.login=YOUR_TOKEN
```
Allez sur le tableau de bord du projet pour voir : Bugs, Vulnerabilities, Code Smells, Coverage, Duplications.

## 4) Corriger les principaux problèmes
Après la 1ère analyse, corrigez par exemple :
- Remplacer `System.out.println` par un logger `java.util.logging.Logger`
- Rendre privés les champs/méthodes inappropriés
- Éviter les noms étranges comme `getmCompte` (utiliser `getAccounts`)
- Utiliser l’opérateur diamant `<>` moderne lorsque possible

Des patches de correction vous sont suggérés dans le rapport principal fourni par l’assistant.

## 5) Re-lancer l’analyse
Refaites :
```powershell
mvn clean verify sonar:sonar -Dsonar.projectKey=MiniSonarDemo -Dsonar.host.url=http://localhost:9000 -Dsonar.login=YOUR_TOKEN
```
Comparez les métriques avant/après et faites des captures d’écran pour votre rapport.

## 6) Rapport à remettre (idées)
- Brève description du projet
- Captures AVANT / APRÈS (Dashboard + Issues)
- Liste des corrections faites et pourquoi
- Si possible, un Quality Gate personnalisé et résultat associé
