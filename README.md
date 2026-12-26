# ci-calculatrice

Projet Maven de l'activite 2 (D-CLIC DevOps) : pipeline d'Integration Continue avec Jenkins.

## Commandes locales

```
mvn -version
mvn clean package
java -jar target/ci-calculatrice-1.0.0-SNAPSHOT.jar
```

- `mvn clean package` enchaine compile, test puis package.
- Rapports de tests : `target/surefire-reports/`
- Artefact : `target/ci-calculatrice-1.0.0-SNAPSHOT.jar`

## Dans Jenkins (job Maven)

- Root POM : `pom.xml`
- Goals and options : `clean package`
- Artefacts a archiver : `target/*.jar`
- Declenchement automatique : scrutation du depot toutes les 2 minutes (`H/2 * * * *`)
