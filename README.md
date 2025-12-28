# TP 20 : Architecture Micro-services avec RestTemplate

Ce projet implémente une architecture microservices complète avec Spring Boot, Eureka, Spring Cloud Gateway et RestTemplate.

## Architecture

Le projet est composé de 4 services :

1. **Eureka Server** (Port 8761) - Service de découverte
2. **Client Service** (Port 8081) - Gestion des clients avec MySQL
3. **Gateway Service** (Port 8888) - Passerelle API pour le routage
4. **Car Service** (Port 8082) - Gestion des voitures avec communication vers Client Service

## Prérequis

- Java 17 ou supérieur
- Maven 3.6+
- MySQL Server (port 3306)
- IDE (IntelliJ IDEA, Eclipse, VS Code)

## Configuration MySQL

Assurez-vous que MySQL est démarré et accessible avec :
- Username: `root`
- Password: (vide par défaut, modifiable dans `application.yml`)

Les bases de données seront créées automatiquement :
- `clientservicedb` pour le service Client
- `carservicedb` pour le service Car

## Ordre de démarrage

### 1. Démarrer Eureka Server

```bash
cd eureka-server
mvn spring-boot:run
```

Ou depuis votre IDE, exécutez `EurekaServerApplication`.

Vérifiez que le serveur est démarré en accédant à : http://localhost:8761

![Eureka Dashboard](images/cap1.png)

*Le tableau de bord Eureka affiche tous les services enregistrés (GATEWAY, SERVICE-CLIENT, SERVICE-CAR) avec leur statut "UP".*

### 2. Démarrer Client Service

```bash
cd client-service
mvn spring-boot:run
```

Le service s'enregistrera automatiquement auprès d'Eureka.

### 3. Démarrer Gateway Service

```bash
cd gateway-service
mvn spring-boot:run
```

### 4. Démarrer Car Service

```bash
cd car-service
mvn spring-boot:run
```

## Endpoints disponibles

### Via Gateway (recommandé)

- **Client Service** :
  - GET `http://localhost:8888/SERVICE-CLIENT/api/client` - Liste tous les clients
  - GET `http://localhost:8888/SERVICE-CLIENT/api/client/{id}` - Récupère un client par ID
  - POST `http://localhost:8888/SERVICE-CLIENT/api/client` - Crée un nouveau client

- **Car Service** :
  - GET `http://localhost:8888/SERVICE-CAR/api/car` - Liste toutes les voitures avec détails clients
  - GET `http://localhost:8888/SERVICE-CAR/api/car/{id}` - Récupère une voiture par ID avec détails client

### Accès direct

- **Client Service** : `http://localhost:8081/api/client`
- **Car Service** : `http://localhost:8082/api/car`

### Pages d'accueil des services

Chaque service expose une page d'accueil à sa racine (`/`) qui affiche des informations sur le service et ses endpoints :

- **Gateway Service** : `http://localhost:8888/`
  ![Gateway Home](images/cap2.png)
  
- **Client Service** : `http://localhost:8081/`
  ![Client Service Home](images/cap3.png)
  
- **Car Service** : `http://localhost:8082/`
  ![Car Service Home](images/cap4.png)

## Exemples de requêtes

### Créer un client

```bash
curl -X POST http://localhost:8888/SERVICE-CLIENT/api/client \
  -H "Content-Type: application/json" \
  -d '{"nom": "Jean Dupont", "age": 30}'
```

### Récupérer tous les clients

```bash
curl http://localhost:8888/SERVICE-CLIENT/api/client
```

### Récupérer toutes les voitures

```bash
curl http://localhost:8888/SERVICE-CAR/api/car
```

## Démonstration visuelle

### Réponse de la Gateway (http://localhost:8888/)

La Gateway expose une page d'accueil avec les informations sur les services disponibles :

```json
{
  "service": "API Gateway",
  "port": 8888,
  "status": "Running",
  "endpoints": {
    "eureka-dashboard": "http://localhost:8761",
    "client-service": "http://localhost:8888/SERVICE-CLIENT/api/client",
    "car-service": "http://localhost:8888/SERVICE-CAR/api/car"
  },
  "usage": "Accédez aux services via: http://localhost:8888/{SERVICE-NAME}/api/{resource}"
}
```

### Réponse du Client Service (http://localhost:8081/)

Le Client Service expose ses endpoints disponibles :

```json
{
  "service": "Client Service",
  "port": 8081,
  "status": "Running",
  "endpoints": {
    "GET /api/client": "Récupère tous les clients",
    "GET /api/client/{id}": "Récupère un client par ID",
    "POST /api/client": "Crée un nouveau client"
  }
}
```

### Réponse du Car Service (http://localhost:8082/)

Le Car Service expose ses endpoints disponibles :

```json
{
  "service": "Car Service",
  "port": 8082,
  "status": "Running",
  "endpoints": {
    "GET /api/car": "Récupère toutes les voitures avec détails clients",
    "GET /api/car/{id}": "Récupère une voiture par ID avec détails client"
  }
}
```

## Vérification du fonctionnement

### 1. Vérifier Eureka Dashboard

Après avoir démarré tous les services, accédez à http://localhost:8761. Vous devriez voir les trois services enregistrés :

- **GATEWAY** (port 8888) - Statut : UP
- **SERVICE-CLIENT** (port 8081) - Statut : UP  
- **SERVICE-CAR** (port 8082) - Statut : UP

![Eureka Dashboard avec services enregistrés](images/cap1.png)

### 2. Tester les pages d'accueil

Chaque service expose une page d'accueil informative :

- **Gateway** : http://localhost:8888/ - Affiche les endpoints disponibles via la Gateway
- **Client Service** : http://localhost:8081/ - Liste les endpoints du service Client
- **Car Service** : http://localhost:8082/ - Liste les endpoints du service Car

## Structure du projet

```
TP20-Architecture-Micro-services-RestTemplate/
├── eureka-server/          # Service de découverte Eureka
├── client-service/         # Microservice de gestion des clients
├── gateway-service/        # Passerelle API Spring Cloud Gateway
├── car-service/            # Microservice de gestion des voitures
├── images/                 # Captures d'écran de démonstration
│   ├── cap1.png           # Dashboard Eureka
│   ├── cap2.png           # Page d'accueil Gateway
│   ├── cap3.png           # Page d'accueil Client Service
│   └── cap4.png           # Page d'accueil Car Service
└── README.md
```

## Technologies utilisées

- **Spring Boot 3.1.5** - Framework principal
- **Spring Cloud 2022.0.4** - Services cloud
- **Netflix Eureka** - Service discovery
- **Spring Cloud Gateway** - API Gateway
- **Spring Data JPA** - Accès aux données
- **MySQL** - Base de données
- **Lombok** - Réduction du code boilerplate
- **RestTemplate** - Communication inter-services

## Notes importantes

1. **Ordre de démarrage** : Toujours démarrer Eureka Server en premier, puis les autres services.
2. **Base de données** : Les schémas sont créés automatiquement au démarrage grâce à `ddl-auto: update`.
3. **Service Discovery** : Les services s'enregistrent automatiquement auprès d'Eureka. Vérifiez le dashboard Eureka pour confirmer l'enregistrement.
4. **Routage dynamique** : La Gateway découvre automatiquement les services via Eureka. Utilisez le format : `http://localhost:8888/{SERVICE-NAME}/api/{resource}`
5. **Pages d'accueil** : Chaque service expose une page d'accueil à sa racine (`/`) avec des informations sur les endpoints disponibles.

## Dépannage

- Si un service ne s'enregistre pas dans Eureka, vérifiez que le serveur Eureka est démarré.
- Si la Gateway ne route pas les requêtes, vérifiez que `spring.cloud.gateway.discovery.locator.enabled: true`.
- Pour les erreurs de connexion MySQL, vérifiez que MySQL est démarré et que les credentials sont corrects.



