# TP2 : JSP — Jeu du Nombre mystérieux (Architecture MVC Jakarta EE)

Implémentation complète du jeu du **Nombre mystérieux** en respectant strictement l’architecture **MVC** en environnement **Jakarta EE** (Servlet / JavaBean / JSP passives).

## Architecture retenue

![Schéma d'architecture MVC](docs/architecture-mvc-nombre-mysterieux.png)

Le document détaillé est également disponible au format PDF : [docs/architecture-mvc-nombre-mysterieux.pdf](docs/architecture-mvc-nombre-mysterieux.pdf).

### Séparation des responsabilités

- **Modèle (`com.tp2.model.JeuBean`)** — JavaBean sérialisable conservé en portée **`HttpSession`** (clé `"jeuBean"`).
  - Attributs : `nombreMysterieux` (1 à 100), `nombreSaisi`, `nbTentatives`, `message`, `trouve`, `maxTentatives` (fixé à **3**).
  - **Pas d’attribut `perdu` redondant** : cet état dérivé est calculé dynamiquement par la méthode `isPerdu()` (`!trouve && nbTentatives >= maxTentatives`), directement accessible en JSP EL via `${jeuBean.perdu}`.
- **Contrôleur (`com.tp2.controller.JeuServlet`)** — Point d’entrée unique mappé sur `/jeu` via `WEB-INF/web.xml`.
  - `GET /jeu` : crée/réinitialise le `JeuBean` dans la session puis transfère vers `jeu.jsp`.
  - `POST /jeu` : valide le nombre saisi (entier entre 1 et 100 sans consommer de tentative en cas d’erreur), invoque `jeuBean.verifier(proposition)` et transfère via `RequestDispatcher.forward(...)` vers `felicitations.jsp`, `perdu.jsp` ou `jeu.jsp`.
- **Vues (pages JSP passives, sans scriptlets Java)** — Pure présentation HTML + EL + JSTL 3.0.
  - `index.jsp` : redirige vers `/jeu` pour garantir le passage par le contrôleur.
  - `jeu.jsp` : formulaire de saisie (`POST`), indice (« plus petit » / « plus grand »), compteur `nbTentatives / maxTentatives`.
  - `felicitations.jsp` : victoire, nombre mystérieux trouvé, nombre de tentatives et lien « Rejouer ».
  - `perdu.jsp` : affichée après 3 tentatives sans succès, dévoile le nombre recherché et propose de rejouer.

## Structure du projet

```text
tp2-nombre-mysterieux/
├── .gitignore
├── README.md
├── pom.xml
├── docs/
│   ├── architecture-mvc-nombre-mysterieux.png
│   └── architecture-mvc-nombre-mysterieux.pdf
└── src/
    ├── main/
    │   ├── java/com/tp2/
    │   │   ├── model/JeuBean.java
    │   │   └── controller/JeuServlet.java
    │   └── webapp/
    │       ├── WEB-INF/web.xml
    │       ├── css/style.css
    │       ├── index.jsp
    │       ├── jeu.jsp
    │       ├── felicitations.jsp
    │       └── perdu.jsp
    └── test/
        └── java/com/tp2/model/JeuBeanTest.java
```

## Compilation et tests (Maven + JDK 21)

```bash
mvn clean test package
```

Le fichier déployable généré se trouve dans `target/tp2-nombre-mysterieux.war`.

## Déploiement

Compatible avec tout conteneur Web / serveur Jakarta EE 10+ (ex. **Apache Tomcat 10.1+**, **Eclipse GlassFish 7+**, **Payara Server 6+**, **WildFly**) :

1. **IntelliJ IDEA** : ouvrir ce dossier comme projet Maven, configurer un serveur Tomcat 10.1+ (ou GlassFish / Payara) et déployer l’artefact `tp2-nombre-mysterieux:war`.
2. **Déploiement manuel** : copier `target/tp2-nombre-mysterieux.war` dans le répertoire de déploiement (`webapps/` pour Tomcat, `autodeploy/` pour GlassFish/Payara).
3. Accéder ensuite à `http://localhost:8080/tp2-nombre-mysterieux/`.
