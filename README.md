# DS-JEE
# 🎓 Projet Spring Boot – EcoleProject  

## 📘 Description  
**EcoleProject** est une application développée avec **Spring Boot** permettant de gérer les étudiants, enseignants et cours d’une école.  
Ce projet a été réalisé dans le cadre du **DS JEE** à l’**ESPRIT School of Business**, dans le but de mettre en pratique les notions de développement Java EE, Spring Boot et gestion de base de données.  

## ⚙️ Fonctionnalités principales  
- 🧑‍🎓 **Gestion des étudiants** : ajout, modification, suppression et affichage des étudiants  
- 👨‍🏫 **Gestion des enseignants** : création, mise à jour et consultation des enseignants  
- 📚 **Gestion des cours** : association des cours aux enseignants et aux étudiants  
- 🔗 **API REST** : endpoints pour interagir avec la base de données (CRUD complet)  

## 🧰 Technologies utilisées  
- **Java 17**  
- **Spring Boot 3**  
- **Spring Data JPA**  
- **MySQL**  
- **Maven**  
- **Postman**  

## 🚀 Lancement du projet  

### 1️⃣ Cloner le projet  
```bash
git clone https://github.com/benjaberilef/DS-JEE.git
cd DS-JEE
2️⃣ Configurer la base de données

Ouvre le fichier application.properties et mets à jour les informations selon ta configuration MySQL :

spring.datasource.url=jdbc:mysql://localhost:3306/ecole_db
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
3️⃣ Lancer le projet

Exécute la commande suivante dans le terminal :

mvn spring-boot:run
4️⃣ Tester l’API

Utilise Postman ou ton navigateur pour accéder aux endpoints :

Méthode	Endpoint	Description
GET	/api/etudiants	Liste des étudiants
POST	/api/etudiants	Ajouter un étudiant
PUT	/api/etudiants/{id}	Modifier un étudiant
DELETE	/api/etudiants/{id}	Supprimer un étudiant
📂 Structure du projet
ecoleproject/
│
├── src/main/java/com/illef/ecoleproject/
│   ├── controller/        → contient les contrôleurs REST  
│   ├── entity/            → contient les entités JPA (Etudiant, Enseignant, Cours, etc.)  
│   ├── repository/        → contient les interfaces JPA Repository  
│   └── EcoleProjectApplication.java  → classe principale Spring Boot  
│
├── src/main/resources/
│   └── application.properties
│
└── pom.xml

🧑‍💻 Auteur
## 🧑‍💻 Auteurs  

👩‍💻 **Ilef Ben Jaber**  
👩‍💻 **Samar Jalelli**  
👨‍💻 **Mehrez Rebah**  

Étudiants en 3ᵉ année à **ESPRIT School of Business**  
Projet réalisé dans le cadre du **DS JEE**.
