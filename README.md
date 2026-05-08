#  Système de Gestion des Réservations — Hôtel Élégance

> Application web complète de gestion des réservations hôtelières développée avec **Spring Boot 3**, **Spring MVC**, **Thymeleaf**, **Spring Security** et **Spring Data JPA / Hibernate** .

---

##  Table des matières

- [Aperçu](#-aperçu)
- [Fonctionnalités](#-fonctionnalités)
- [Technologies utilisées](#-technologies-utilisées)
- [Structure du projet](#-structure-du-projet)
- [Installation et démarrage](#-installation-et-démarrage)
- [Comptes de démonstration](#-comptes-de-démonstration)
- [Auteur](#-auteur)

---

##  Aperçu

Ce projet est une application web MVC permettant à un hôtel de gérer ses chambres et ses réservations. Elle propose deux espaces distincts selon le rôle de l'utilisateur connecté :

| Rôle | Accès | Redirection après connexion |
|------|-------|-----------------------------|
| 🔴 **Administrateur** | Gestion complète (chambres, réservations, clients) | `/admin/dashboard` |
| 🔵 **Client** | Consulter, réserver, suivre et annuler ses réservations | `/client/accueil` |

---

##  Fonctionnalités

###  Espace Client
- Inscription et connexion sécurisée
- Consultation des chambres disponibles
- Réservation d'une chambre avec calcul automatique du montant
- Historique des réservations avec statuts
- Annulation d'une réservation
- Consultation du profil personnel

###  Espace Administrateur
- Tableau de bord avec statistiques en temps réel
- Gestion des chambres : ajout, modification, suppression
- Gestion des réservations : confirmation, annulation, clôture
- Liste et suppression des clients enregistrés

---

##  Technologies utilisées

| Technologie | Version | Rôle |
|-------------|---------|------|
| Spring Boot | 3.2.x | Framework principal |
| Spring MVC | — | Architecture MVC, routage HTTP |
| Thymeleaf | — | Moteur de templates HTML |
| Spring Security | — | Authentification et autorisation |
| Spring Data JPA | — | Couche d'accès aux données |
| Hibernate | — | ORM, génération du schéma SQL |
| MySQL | 8.x | Base de données relationnelle |
| Bootstrap | 5.3 | Interface responsive |
| Bootstrap Icons | 1.11 | Icônes UI |
| Maven | — | Build et dépendances |
| Java | 17 | Langage |

---

##  Structure du projet

```
src/
└── main/
    ├── java/com/hotel/reservation/
    │   ├── config/
    │   │   ├── DataInitializer.java      # Données de démarrage (@PostConstruct)
    │   │   └── SecurityConfig.java       # Règles Spring Security + BCrypt
    │   ├── controller/
    │   │   ├── AuthController.java       # Login, Register
    │   │   ├── AdminController.java      # Dashboard, CRUD chambres/réservations
    │   │   └── ClientController.java     # Accueil, réservation, annulation
    │   ├── model/
    │   │   ├── Chambre.java              # Entité JPA (SIMPLE, DOUBLE, SUITE, DELUXE)
    │   │   ├── Utilisateur.java          # Entité JPA (CLIENT, ADMIN)
    │   │   └── Reservation.java          # Entité JPA (EN_ATTENTE, CONFIRMEE, ...)
    │   ├── repository/
    │   │   ├── ChambreRepository.java
    │   │   ├── UtilisateurRepository.java
    │   │   └── ReservationRepository.java
    │   ├── service/
    │   │   ├── ChambreService.java
    │   │   ├── UtilisateurService.java
    │   │   ├── ReservationService.java
    │   │   └── CustomUserDetailsService.java  # UserDetailsService Spring Security
    │   └── HotelReservationApplication.java
    └── resources/
        ├── templates/
        │   ├── login.html
        │   ├── register.html
        │   ├── admin/
        │   │   ├── dashboard.html
        │   │   ├── chambres.html
        │   │   ├── chambre-form.html
        │   │   ├── reservations.html
        │   │   └── clients.html
        │   └── client/
        │       ├── accueil.html
        │       ├── chambres.html
        │       ├── reservation-form.html
        │       └── mes-reservations.html
        └── application.properties
```

---

##  Installation et démarrage

### Prérequis

- Java 17+
- Maven 3.8+
- MySQL 8.x

### Étapes

**1. Cloner le dépôt**
```bash
git clone https://github.com/Hanane-ELFADIL/Gestion-Reservation-Hotel.git
cd hotel-reservation
```

**2. Créer la base de données MySQL**
```sql
CREATE DATABASE hotel_reservation;
```

**3. Configurer `application.properties`**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hotel_reservation?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=votre_mot_de_passe

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**4. Lancer l'application**
```bash
mvn spring-boot:run
```

**5. Ouvrir dans le navigateur**
```
http://localhost:8080
```

> ✅ Hibernate crée automatiquement les tables au premier démarrage.  
> ✅ Les données de démonstration (chambres + comptes) sont insérées automatiquement via `@PostConstruct`.

---

##  Comptes de démonstration

| Rôle | Identifiant | Mot de passe |
|------|-------------|--------------|
| 🔴 Administrateur | `admin` | `admin123` |
| 🔵 Client | `client1` | `client123` |

> Les mots de passe sont stockés chiffrés avec **BCrypt**. Vous pouvez créer de nouveaux comptes client directement depuis la page `/register`.

---

