
# Framework d'Automatisation QA & Performance (Java / Selenium / Cucumber / Gatling)

[![Tests Automatises QA (Selenium & Cucumber)](https://github.com/nouddine/projet-automatisation/actions/workflows/ci-tests.yml/badge.svg)](https://github.com/nouddine/projet-automatisation/actions/workflows/ci-tests.yml)

Projet de démonstration d'un écosystème complet d'assurance qualité logicielle (QA) et d'intégration continue (CI/CD), conçu selon les standards industriels **BDD (Behavior-Driven Development)**.


## Stack Technique
* **Langage :** Java 21+
* **Gestionnaire de build & dépendances :** Maven
* **Automatisation Web :** Selenium WebDriver 4
* **BDD (Tests fonctionnels) :** Cucumber 8 (syntaxe Gherkin)
* **Moteur d'exécution :** JUnit
* **Tests de performance (Charge) :** Gatling (Java DSL)
* **Intégration Continue (CI/CD) :** GitHub Actions & Jenkins (`Jenkinsfile`)

## Architecture du Projet
```text
projet-automatisation/
├── .github/workflows/ci-tests.yml           # Pipeline CI/CD GitHub Actions
├── pom.xml                                  # Configuration Maven et dépendances
├── src/test/java/
│   ├── runners/RunCucumberTest.java         # Point d'entrée JUnit / Cucumber
│   └── steps/RechercheSteps.java            # Traduction technique des étapes Gherkin (Selenium)
└── src/test/resources/
    └── features/recherche.feature           # Scénarios métier en langage naturel
```

## Exécution des tests en local

### 1. Prérequis
* JDK 21 ou supérieur installé
* Google Chrome installé
* Maven (ou Eclipse IDE)

### 2. Lancer les tests fonctionnels (Selenium + Cucumber)
```bash
mvn test
```
## Exécution dans le cloud (GitHub Actions)

Les tests fonctionnels s'exécutent automatiquement sur les serveurs Linux de GitHub à chaque mise à jour de la branche `main`. 
Les résultats et rapports détaillés sont accessibles dans l'onglet **Actions** du dépôt.
---
*Auteur : **Noureddine Fenniche** — Framework d'Automatisation QA & Performance (Java / Selenium / Cucumber / Gatling)*

