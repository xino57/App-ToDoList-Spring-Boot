

# TODO List – Spring Boot

Deux modèles : **User** et **Task**

## Démarrer

```bash
# Cloner et se placer dans le projet
git clone <URL_DU_REPO>
cd spring-boot-demo

# Lancer
./mvnw spring-boot:run
# ou
mvn spring-boot:run

# Ouvrir
http://localhost:8080/
```

## URLs utiles

* Accueil : `http://localhost:8080/`
* Users :

  * Liste : `/users`
  * Détail : `/users/{id}`
  * Nouveau : `/users/new`
  * Éditer : `/users/{id}/edit`
* Tasks :

  * Liste : `/tasks` (formulaire d’ajout en haut)
  * Détail : `/tasks/{id}`
  * Éditer : `/tasks/{id}/edit`
  * Bascule fait/pas fait : POST `/tasks/{id}/toggle`

## Base de données (H2 en mémoire)

* Console H2 : `http://localhost:8080/h2-console`
* JDBC URL : `jdbc:h2:mem:demo`
* User/Pass : `root` / `root`

> Les tables sont créées automatiquement et **data.sql** injecte quelques Users/Tasks au démarrage.

 ```sql
INSERT INTO users (username, full_name) VALUES
                                            ('alice', 'Alice Martin'),
                                            ('bob',   'Bob Dupont');


INSERT INTO tasks (title, description, done, due_date, user_id) VALUES
                                                                    ('Acheter du lait', 'Demi-écrémé', FALSE, CURRENT_DATE, 1),
                                                                    ('Réviser Spring',  'Annotations JPA', FALSE, DATEADD('DAY', 3, CURRENT_DATE), 1),
                                                                    ('Footing',         '30 minutes', TRUE, DATEADD('DAY', -1, CURRENT_DATE), 2);
```

## Config principale (extrait)

`src/main/resources/application.properties` :

```properties
spring.datasource.url=jdbc:h2:mem:demo;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
spring.jpa.defer-datasource-initialization=true
spring.sql.init.mode=always
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```
