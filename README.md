# Application bancaire distribuée – Systèmes Distribués Agentiques

## 1. Présentation du projet

Ce projet consiste à développer une application bancaire basée sur une architecture microservices. Elle permet principalement de gérer les bénéficiaires et les transferts bancaires.

L'application utilise plusieurs technologies de l'écosystème Spring pour mettre en place une architecture distribuée. Elle intègre également **CQRS et Event Sourcing** avec Axon Framework afin de séparer les opérations d'écriture et de lecture et de conserver l'historique des événements métier.

## 2. Technologies utilisées

| Technologie | Utilisation |
|---|---|
| Java 17 | Langage de programmation |
| Spring Boot | Développement des microservices |
| Spring Cloud | Gestion de l'architecture distribuée |
| Spring Data JPA | Persistance des données |
| H2 Database | Base de données des microservices |
| Axon Framework | CQRS et Event Sourcing |
| Axon Server | Gestion des événements |
| Eureka Server | Découverte des services |
| Spring Cloud Gateway | Point d'entrée de l'application |
| Spring AI | Intégration de l'intelligence artificielle |
| MCP | Exposition des outils du chatbot |
| Maven | Gestion des dépendances et compilation |
| Postman | Tests des API REST |
| Docker | Exécution d'Axon Server |

## 3. Architecture du projet

Le projet est organisé sous forme d'un projet Maven multi-modules contenant six microservices.

```text
examen-sd-enset/
│
├── beneficiary-service/
│   ├── src/main/java/
│   └── src/main/resources/
│
├── transfer-service/
│   ├── src/main/java/
│   └── src/main/resources/
│
├── chat-bot-service/
│   ├── src/main/java/
│   └── src/main/resources/
│
├── discovery-service/
│   ├── src/main/java/
│   └── src/main/resources/
│
├── gateway-service/
│   ├── src/main/java/
│   └── src/main/resources/
│
├── config-service/
│   ├── src/main/java/
│   └── src/main/resources/
│
├── diagrams/
├── docs/
├── screenshots/
├── docker-compose.yml
├── pom.xml
└── README.md
```

### Rôle des microservices

| Microservice | Rôle | Port |
|---|---|---:|
| Beneficiary Service | Gestion des bénéficiaires | 8081 |
| Transfer Service | Gestion des transferts | 8082 |
| Chat Bot Service | Assistant conversationnel bancaire | 8083 |
| Discovery Service | Registre Eureka | 8761 |
| Gateway Service | Point d'entrée des API | 8084 |
| Config Service | Configuration centralisée | Selon configuration |

## 4. Fonctionnalités développées

### 4.1 Beneficiary Service

Ce microservice assure la gestion des bénéficiaires bancaires.

Fonctionnalités :
- Création d'un bénéficiaire.
- Gestion du nom, prénom, RIB et type de personne.
- Prise en charge des personnes physiques (`PHYSICAL`) et morales (`LEGAL`).
- Validation du RIB composé de 24 chiffres.
- Consultation de la liste des bénéficiaires.
- Consultation d'un bénéficiaire par son identifiant.

Les opérations de création utilisent les commandes et événements d'Axon. Une projection JPA permet de consulter les données depuis le modèle de lecture.

### 4.2 Transfer Service

Ce microservice assure la gestion des transferts bancaires.

Fonctionnalités :
- Création d'un transfert.
- Association du transfert à un bénéficiaire.
- Gestion du compte débité, du montant, de la description et de la date.
- Prise en charge des transferts normaux (`NORMAL`) et instantanés (`INSTANT`).
- Gestion des états suivants :
  - `PENDING`
  - `EXECUTED`
  - `REJECTED`
  - `CANCELED`
- Validation d'un montant supérieur à 100 DH.
- Vérification d'un solde disponible simulé.
- Consultation des transferts et de leurs informations.
- Gestion des changements d'état à travers des commandes et événements.

**Remarque :** le solde disponible utilisé dans cette version est simulé au niveau du microservice.

### 4.3 Chat Bot Service

Ce microservice constitue la partie conversationnelle de l'application.

Il repose sur :
- Spring AI.
- Un modèle OpenAI.
- Des outils exposés avec MCP.
- Des clients REST permettant de récupérer les informations des bénéficiaires et des transferts.

Un endpoint REST `/api/chat` est prévu pour recevoir les messages de l'utilisateur.

### 4.4 Discovery Service

Le service de découverte utilise Netflix Eureka.

Il permet :
- L'enregistrement des microservices.
- La consultation des services disponibles.
- Le suivi de l'état des instances enregistrées.

Interface Eureka :

http://localhost:8761

Les services Beneficiary, Transfer et Chat Bot ont été enregistrés avec succès et apparaissent avec l'état `UP`.

### 4.5 Gateway Service

La Gateway repose sur Spring Cloud Gateway et permet de centraliser l'accès aux API des microservices.

Elle est configurée pour utiliser Eureka et le mécanisme de découverte des services.

Port prévu : `8084`.

### 4.6 Config Service

Ce service est destiné à centraliser les configurations des différents microservices afin de faciliter leur gestion dans l'architecture distribuée.

## 5. CQRS et Event Sourcing avec Axon

Le projet utilise CQRS pour séparer les opérations d'écriture (*Command Side*) des opérations de lecture (*Query Side*).

**Command Side :**
- Réception des commandes.
- Traitement des règles métier dans les agrégats.
- Production des événements métier.

**Event Store :**

Axon Server conserve les événements générés par les opérations métier.

**Query Side :**
- Réception des événements.
- Mise à jour des projections.
- Persistance des données dans les bases H2.
- Consultation des données à travers les API REST.

Cette organisation permet de conserver l'historique des changements et de disposer d'un modèle de lecture adapté aux consultations.

## 6. Configuration et lancement

### Prérequis

Avant de lancer le projet, les outils suivants doivent être installés :

- JDK 17.
- Maven.
- Docker Desktop.
- IntelliJ IDEA ou un autre IDE Java.
- Postman.

### 6.1 Cloner le projet

```bash
git clone https://github.com/houda-eljirari/houda-el-jirari-examen-sd-enset.git
cd houda-el-jirari-examen-sd-enset
```

### 6.2 Compiler le projet

À la racine du projet :

```bash
mvn clean install -DskipTests
```

### 6.3 Démarrer Axon Server

Le fichier `docker-compose.yml` permet de lancer Axon Server avec ses volumes persistants.

```bash
docker compose up -d axon-server
```

Interface d'administration :

http://localhost:8024

### 6.4 Ordre de démarrage des services

Les services peuvent être démarrés depuis IntelliJ IDEA ou avec Maven.

Exemple :

```bash
mvn -pl discovery-service spring-boot:run
```

Puis :

```bash
mvn -pl beneficiary-service spring-boot:run
```

```bash
mvn -pl transfer-service spring-boot:run
```

```bash
mvn -pl chat-bot-service spring-boot:run
```

```bash
mvn -pl gateway-service spring-boot:run
```

Le Config Server peut également être démarré selon sa configuration.

Pour le chatbot, la clé API OpenAI doit être définie dans une variable d'environnement `OPENAI_API_KEY`. Elle ne doit pas être écrite directement dans le code ou ajoutée au dépôt Git.

## 7. Tests des API REST

Les tests fonctionnels des microservices ont été effectués avec Postman.

### Beneficiary Service

| Méthode | Endpoint | Description |
|---|---|---|
| POST | `/api/beneficiaries` | Créer un bénéficiaire |
| GET | `/api/beneficiaries` | Consulter tous les bénéficiaires |
| GET | `/api/beneficiaries/{id}` | Consulter un bénéficiaire |

### Transfer Service

| Méthode | Endpoint | Description |
|---|---|---|
| POST | `/api/transfers` | Créer un transfert |
| GET | `/api/transfers` | Consulter tous les transferts |
| GET | `/api/transfers/{id}` | Consulter un transfert |
| PUT | `/api/transfers/{id}/execute` | Exécuter un transfert |
| PUT | `/api/transfers/{id}/reject` | Rejeter un transfert |
| PUT | `/api/transfers/{id}/cancel` | Annuler un transfert |

### Chat Bot Service

| Méthode | Endpoint | Description |
|---|---|---|
| POST | `/api/chat` | Envoyer un message au chatbot |

## 8. Diagrammes et captures d'écran

Le dossier `diagrams/` contient les diagrammes de conception du projet :

- Diagramme d'architecture.
- Diagramme de classes.
- Diagramme CQRS et Event Sourcing.

Le dossier `screenshots/` regroupe les captures d'écran illustrant les étapes de réalisation et les tests effectués.

Le dossier `docs/` contient les documents complémentaires du projet.

## 9. Conclusion

Ce projet a permis de mettre en pratique plusieurs concepts liés aux systèmes distribués, notamment l'architecture microservices, CQRS, Event Sourcing et la découverte de services avec Eureka.

La réalisation des services Beneficiary et Transfer a également permis de travailler sur la gestion des commandes, des événements, des projections et des API REST.

Ce travail constitue une base pour une application bancaire distribuée qui pourra être améliorée par l'intégration complète de la communication MCP, la sécurisation des services et le renforcement de la configuration centralisée.
