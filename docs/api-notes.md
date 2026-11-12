# AutoLoc — Notes API (Atelier 5)

## A. Endpoints

Préfixe commun : `http://localhost:8082` — Le préfixe `/api` est intégré dans chaque `@RequestMapping`.

### AgenceController (`/api/agences`)

| Méthode HTTP | Route | Service appelé | Code succès | Codes erreur |
|---|---|---|---|---|
| GET | `/api/agences` | `IAgenceService.findAll()` | 200 | — |
| GET | `/api/agences/{id}` | `IAgenceService.findById(id)` | 200 | 404 |
| POST | `/api/agences` | `IAgenceService.create(agence)` | 201 | 400 |
| PUT | `/api/agences/{id}` | `IAgenceService.update(id, agence)` | 200 | 400, 404 |
| DELETE | `/api/agences/{id}` | `IAgenceService.deleteById(id)` | 204 | 404 |

### EmployeController (`/api/employes`)

| Méthode HTTP | Route | Service appelé | Code succès | Codes erreur |
|---|---|---|---|---|
| GET | `/api/employes` | `IEmployeService.findAll()` | 200 | — |
| GET | `/api/employes/{id}` | `IEmployeService.findById(id)` | 200 | 404 |
| POST | `/api/employes` | `IEmployeService.create(employe)` | 201 | 400 |
| PUT | `/api/employes/{id}` | `IEmployeService.update(id, employe)` | 200 | 400, 404 |
| DELETE | `/api/employes/{id}` | `IEmployeService.deleteById(id)` | 204 | 404 |

### VehiculeController (`/api/vehicules`)

| Méthode HTTP | Route | Service appelé | Code succès | Codes erreur |
|---|---|---|---|---|
| GET | `/api/vehicules` | `IVehiculeService.findAll()` | 200 | — |
| GET | `/api/vehicules/{id}` | `IVehiculeService.findById(id)` | 200 | 404 |
| POST | `/api/vehicules` | `IVehiculeService.create(vehicule)` | 201 | 400 |
| PUT | `/api/vehicules/{id}` | `IVehiculeService.update(id, vehicule)` | 200 | 400, 404 |
| DELETE | `/api/vehicules/{id}` | `IVehiculeService.deleteById(id)` | 204 | 404 |

### EquipementController (`/api/equipements`)

| Méthode HTTP | Route | Service appelé | Code succès | Codes erreur |
|---|---|---|---|---|
| GET | `/api/equipements` | `IEquipementService.findAll()` | 200 | — |
| GET | `/api/equipements/{id}` | `IEquipementService.findById(id)` | 200 | 404 |
| POST | `/api/equipements` | `IEquipementService.create(equipement)` | 201 | 400 |
| PUT | `/api/equipements/{id}` | `IEquipementService.update(id, equipement)` | 200 | 400, 404 |
| DELETE | `/api/equipements/{id}` | `IEquipementService.deleteById(id)` | 204 | 404 |

### ClientController (`/api/clients`)

| Méthode HTTP | Route | Service appelé | Code succès | Codes erreur |
|---|---|---|---|---|
| GET | `/api/clients` | `IClientService.findAll()` | 200 | — |
| GET | `/api/clients/{id}` | `IClientService.findById(id)` | 200 | 404 |
| POST | `/api/clients` | `IClientService.create(client)` | 201 | 400 |
| PUT | `/api/clients/{id}` | `IClientService.update(id, client)` | 200 | 400, 404 |
| DELETE | `/api/clients/{id}` | `IClientService.deleteById(id)` | 204 | 404 |

### ReservationController (`/api/reservations`)

| Méthode HTTP | Route | Service appelé | Code succès | Codes erreur |
|---|---|---|---|---|
| GET | `/api/reservations` | `IReservationService.findAll()` | 200 | — |
| GET | `/api/reservations/{id}` | `IReservationService.findById(id)` | 200 | 404 |
| POST | `/api/reservations` | `IReservationService.create(reservation)` | 201 | 400 |
| PUT | `/api/reservations/{id}` | `IReservationService.update(id, reservation)` | 200 | 400, 404 |
| DELETE | `/api/reservations/{id}` | `IReservationService.deleteById(id)` | 204 | 404 |

### ContratController (`/api/contrats`)

| Méthode HTTP | Route | Service appelé | Code succès | Codes erreur |
|---|---|---|---|---|
| GET | `/api/contrats` | `IContratService.findAll()` | 200 | — |
| GET | `/api/contrats/{id}` | `IContratService.findById(id)` | 200 | 404 |
| POST | `/api/contrats` | `IContratService.create(contrat)` | 201 | 400 |
| PUT | `/api/contrats/{id}` | `IContratService.update(id, contrat)` | 200 | 400, 404 |
| DELETE | `/api/contrats/{id}` | `IContratService.deleteById(id)` | 204 | 404 |

### PaiementController (`/api/paiements`) — LECTURE SEULE

| Méthode HTTP | Route | Service appelé | Code succès | Codes erreur |
|---|---|---|---|---|
| GET | `/api/paiements` | `IPaiementService.findAll()` | 200 | — |
| GET | `/api/paiements/{id}` | `IPaiementService.findById(id)` | 200 | 404 |
| POST | `/api/paiements` | *non mappé* | — | **405** |

### MaintenanceController (`/api/maintenances`)

| Méthode HTTP | Route | Service appelé | Code succès | Codes erreur |
|---|---|---|---|---|
| GET | `/api/maintenances` | `IMaintenanceService.findAll()` | 200 | — |
| GET | `/api/maintenances/{id}` | `IMaintenanceService.findById(id)` | 200 | 404 |
| POST | `/api/maintenances` | `IMaintenanceService.create(maintenance)` | 201 | 400 |
| PUT | `/api/maintenances/{id}` | `IMaintenanceService.update(id, maintenance)` | 200 | 400, 404 |
| DELETE | `/api/maintenances/{id}` | `IMaintenanceService.deleteById(id)` | 204 | 404 |

---

## B. Annotations Jackson

### Associations concernées et annotations retenues

| Association | Entité côté propriétaire | Annotation côté propriétaire | Entité côté inverse | Annotation côté inverse | Justification |
|---|---|---|---|---|---|
| `Contrat` ↔ `Paiement` (OneToMany composition) | `Paiement.contrat` | `@JsonBackReference("contrat-paiements")` | `Contrat.paiements` | `@JsonManagedReference("contrat-paiements")` | Composition : on veut sérialiser les paiements dans le contrat, pas l'inverse |
| `Agence` ↔ `Vehicule` (OneToMany) | `Vehicule.agence` | *(pas d'annotation — sérialisé)* | `Agence.vehicules` | `@JsonIgnore` | Évite la boucle Agence→Vehicule→Agence |
| `Agence` ↔ `Employe` (OneToMany) | `Employe.agence` | *(pas d'annotation — sérialisé)* | `Agence.employes` | `@JsonIgnore` | Évite la boucle Agence→Employe→Agence |
| `Client` ↔ `Reservation` (OneToMany) | `Reservation.client` | *(pas d'annotation — sérialisé)* | `Client.reservations` | `@JsonIgnore` | Évite la boucle Client→Reservation→Client |
| `Vehicule` ↔ `Reservation` (OneToMany) | `Reservation.vehicule` | *(pas d'annotation — sérialisé)* | `Vehicule.reservations` | `@JsonIgnore` | Évite la boucle Vehicule→Reservation→Vehicule |
| `Vehicule` ↔ `Maintenance` (OneToMany) | `Maintenance.vehicule` | *(pas d'annotation — sérialisé)* | `Vehicule.maintenances` | `@JsonIgnore` | Évite la boucle Vehicule→Maintenance→Vehicule |
| `Vehicule` ↔ `Equipement` (ManyToMany) | `Vehicule.equipements` | `@JsonIgnore` | `Equipement.vehicules` | `@JsonIgnore` | Relation symétrique ManyToMany, les deux côtés ignorés pour simplifier |

### Différence entre `@JsonBackReference` et `@JsonIgnore`

**`@JsonBackReference`** (doit être utilisé avec `@JsonManagedReference`) :
- Le champ annoté avec `@JsonBackReference` est **omis de la sérialisation** (identique à `@JsonIgnore` en lecture).
- **Mais** lors de la **désérialisation** (lecture JSON entrant), Jackson **reconstitue automatiquement** le lien bidirectionnel entre le `@JsonManagedReference` et le `@JsonBackReference`.
- Cas d'usage AutoLoc : `Contrat.paiements` est `@JsonManagedReference` → les paiements sont inclus dans le JSON du contrat. `Paiement.contrat` est `@JsonBackReference` → le lien retour vers le contrat est réparé automatiquement par Jackson lors du POST.

**`@JsonIgnore`** :
- Le champ annoté est **ignoré en sérialisation ET en désérialisation**. Il n'existe tout simplement pas dans le JSON.
- Aucune reconstitution automatique du lien bidirectionnel.
- Cas d'usage AutoLoc : `Agence.vehicules`, `Client.reservations`, etc. — on n'a pas besoin de lire ces listes depuis le JSON entrant, et on veut éviter les boucles infinies côté sortie.

**Règle de décision** : utiliser `@JsonManagedReference` / `@JsonBackReference` lorsque la relation est une **composition** (on veut inclure les enfants dans la réponse JSON du parent ET reconstituer les liens lors de la désérialisation). Utiliser `@JsonIgnore` lorsqu'on veut simplement **casser la boucle** sans besoin de désérialisation du côté inverse.

---

## C. Postman et Swagger

### Différences fondamentales

| Critère | Postman | Swagger (SpringDoc OpenAPI) |
|---|---|---|
| **Type d'outil** | Client HTTP / testeur d'API | Documentation interactive / générateur de spec |
| **Objectif principal** | Tester et automatiser les requêtes | Décrire et explorer l'API |
| **Spécification** | Collections JSON propriétaires | Standard OpenAPI 3.x (JSON/YAML) |
| **Exécution des tests** | Scripts JavaScript (pm.test) | Pas de tests — bouton "Try it out" |
| **Génération automatique** | Manuelle | Auto-générée depuis les annotations Java |
| **Variables** | Environnements avec variables (`{{baseUrl}}`) | Serveurs définis dans l'OpenAPI |
| **Partage** | Fichiers `.json` importables | URL live (`/api/v3/api-docs`) |

### Exemples réels tirés du projet AutoLoc

**Postman** :
- Collection : `docs/AutoLoc.postman_collection.json`
- Environnement : `docs/AutoLoc-local.postman_environment.json`
- Exemple de test automatique :
  ```javascript
  pm.test('Status 201 Created', () => pm.response.to.have.status(201));
  const body = pm.response.json();
  pm.environment.set('contratId', body.idContrat);
  ```
- URL testée : `POST {{baseUrl}}/api/contrats` avec `{{baseUrl}} = http://localhost:8082`

**Swagger UI** :
- URL : `http://localhost:8082/api/swagger-ui.html`
- OpenAPI JSON : `http://localhost:8082/api/v3/api-docs`
- Annotations utilisées dans les contrôleurs :
  ```java
  @Tag(name = "Contrats", description = "Gestion des contrats de location")
  @Operation(summary = "Créer un nouveau contrat", description = "Un POST avec ID retourne 400.")
  @ApiResponse(responseCode = "201", description = "Contrat créé")
  @ApiResponse(responseCode = "400", description = "Identifiant fourni ou montant négatif")
  ```
- Configuration dans `OpenApiConfig.java` :
  ```java
  return new OpenAPI().info(new Info()
      .title("AutoLoc API")
      .description("API REST de gestion de location de véhicules")
      .version("1.0.0"));
  ```

---

## D. Anomalies SonarQube

> **Note** : Les anomalies suivantes ont été identifiées par analyse statique du code source, sans exécution de SonarQube. Elles correspondent à des règles SonarQube standard détectables par lecture du code.

### Anomalie 1 : Exposition directe des entités JPA en tant que corps de réponse REST (MAJOR)

**Règle SonarQube** : `java:S6813` — "Use DTO pattern to avoid exposing entity internals"  
**Localisation** : Tous les contrôleurs, par exemple `VehiculeController.getAll()` qui retourne `List<Vehicule>`.

**Problème** : Exposer directement les entités JPA (`@Entity`) via l'API REST crée plusieurs risques :
- La modification du schéma base de données impacte directement l'API publiée (couplage fort).
- Des champs sensibles (ex: relations bidirectionnelles, proxies Hibernate) peuvent être sérialisés involontairement.
- Les sessions Hibernate peuvent rester ouvertes (LazyInitializationException) si la sérialisation tente d'accéder à des associations LAZY hors session.

**Correction recommandée** : Créer des classes DTO (Data Transfer Object) séparées des entités JPA et mapper avec MapStruct ou manuellement. Exemple : `VehiculeDTO` avec uniquement les champs à exposer.

**Décision dans cet atelier** : Les entités sont exposées directement car l'atelier 5 est une étape intermédiaire. Cette dette technique est documentée pour correction dans les ateliers suivants.

---

### Anomalie 2 : Absence de validation des entrées (`@Valid`) sur les corps de requêtes POST/PUT (MAJOR)

**Règle SonarQube** : `java:S3437` / `java:S6832` — "Bean validation should be used"  
**Localisation** : Méthodes `create()` et `update()` de tous les contrôleurs. Exemple :
```java
// AVANT (problématique) :
public ResponseEntity<Agence> create(@RequestBody Agence agence) {
    return ResponseEntity.status(HttpStatus.CREATED).body(agenceService.create(agence));
}
```

**Problème** : La validation des champs obligatoires (`nom` d'une agence, etc.) est effectuée manuellement dans la couche service avec des `if` et `IllegalArgumentException`. Ce pattern :
- N'est pas standardisé (pas de JSR-380 / Bean Validation).
- Ne génère pas de messages d'erreur structurés avec les noms des champs.
- Duplique la logique de validation entre service et potentiels tests unitaires.

**Correction recommandée** :
1. Ajouter `spring-boot-starter-validation` dans `pom.xml`.
2. Annoter les champs des entités (ou DTOs) avec `@NotBlank`, `@NotNull`, `@Positive`, etc.
3. Ajouter `@Valid` sur les paramètres `@RequestBody` des contrôleurs.
4. Laisser le `GlobalExceptionHandler` capturer `MethodArgumentNotValidException` pour retourner un 400 structuré.

```java
// APRÈS (correct) :
public ResponseEntity<Agence> create(@RequestBody @Valid Agence agence) { ... }
```

---

## E. Questions de compréhension

### 1. Rôle de DispatcherServlet et résolution de la méthode du contrôleur

Le `DispatcherServlet` est le **contrôleur frontal** de Spring MVC. Il intercepte toutes les requêtes HTTP entrantes et orchestre leur traitement selon le pattern **Front Controller**.

**Séquence de traitement** :
1. La requête HTTP arrive au `DispatcherServlet` (configuré dans `spring-boot-starter-webmvc`).
2. Le `DispatcherServlet` consulte les `HandlerMapping` (notamment `RequestMappingHandlerMapping`) pour identifier le contrôleur et la méthode qui correspondent à la combinaison `(méthode HTTP, URL)`.
3. Un `HandlerAdapter` (notamment `RequestMappingHandlerAdapter`) est sélectionné pour invoquer la méthode du contrôleur.
4. Les arguments sont résolus : `@PathVariable` depuis l'URL, `@RequestBody` depuis le corps JSON (via `HttpMessageConverter` — Jackson dans notre cas), `@RequestParam` depuis les paramètres de requête.
5. La méthode du contrôleur est invoquée et retourne un `ResponseEntity<T>`.
6. Le `HandlerAdapter` délègue la sérialisation du corps à `Jackson2HttpMessageConverter` qui produit le JSON.
7. La `ResponseEntity` détermine le code de statut HTTP et les en-têtes de la réponse.

**Résolution de la méthode** : `RequestMappingHandlerMapping` maintient une table de correspondance entre les annotations `@RequestMapping`, `@GetMapping`, `@PostMapping`, etc. et les méthodes Java. La résolution tient compte de l'URL, du verbe HTTP, du type de contenu (`Content-Type`) et du type de réponse accepté (`Accept`).

---

### 2. Pourquoi ContratController dépend de IContratService et non de ContratServiceImpl

`ContratController` injecte `IContratService` (l'interface) et non `ContratServiceImpl` (l'implémentation concrète). Ce choix applique le **principe d'inversion de dépendance** (le "D" des principes SOLID).

**Avantages concrets dans AutoLoc** :
- **Découplage** : Le contrôleur ne connaît que le contrat de service (les méthodes déclarées dans l'interface). Il est indépendant de la façon dont le service est implémenté.
- **Testabilité** : Pour les tests unitaires du contrôleur, on peut substituer `ContratServiceImpl` par un mock (`@MockBean ContratServiceImpl`). Cela ne serait pas possible si le contrôleur dépendait directement de la classe concrète.
- **Évolutivité** : Si demain on crée `ContratServiceImplV2` (par exemple avec une logique de validation plus complexe), il suffit de changer le bean Spring sans modifier le contrôleur.
- **Spring gère l'injection** : Spring détecte automatiquement que `ContratServiceImpl` implémente `IContratService` (`@Service`) et injecte le bon bean via `@RequiredArgsConstructor`.

---

### 3. Pourquoi POST retourne 201, DELETE retourne 204 et une ressource absente retourne 404

Ces codes HTTP sont définis par la **RFC 9110** (HTTP Semantics) et correspondent à des sémantiques précises :

**POST → 201 Created** :
- Le client crée une nouvelle ressource qui **n'existait pas avant**.
- Le serveur a généré un identifiant (ex: `idAgence = 5`).
- Le corps de la réponse contient la ressource créée avec son identifiant.
- Retourner `200 OK` pour un POST serait incorrect car `200` signifie "opération exécutée avec succès" mais n'indique pas de création.

**DELETE → 204 No Content** :
- La ressource a été supprimée avec succès.
- Il n'y a **rien à retourner** (la ressource n'existe plus).
- Le code `204` confirme le succès tout en signalant explicitement l'absence de corps.
- Retourner `200 OK` avec un corps vide serait ambigu.

**GET avec ID absent → 404 Not Found** :
- La ressource identifiée par l'ID n'existe pas en base de données.
- `404` est le code sémantique correct pour "ressource inexistante".
- Dans AutoLoc, `ResourceNotFoundException` est levée par les services (`findById`) et capturée par `GlobalExceptionHandler` pour produire un JSON `{"statut": 404, "message": "Agence introuvable avec l'identifiant 99", "horodatage": "..."}`.

---

### 4. Pourquoi PaiementController est en lecture seule et quelle réponse donne son POST

**Pourquoi lecture seule ?**

`Paiement` est dans une **relation de composition** avec `Contrat`. La cascade `CascadeType.ALL` sur `Contrat.paiements` signifie que :
- Sauvegarder un `Contrat` sauvegarde ses `Paiement`.
- Supprimer un `Contrat` supprime ses `Paiement` (renforcé par `orphanRemoval = true`).

Créer un `Paiement` indépendamment du `Contrat` casserait ce modèle de composition :
- Un paiement sans contrat n'a pas de sens métier (à quoi correspond-il ?).
- Permettre POST/PUT/DELETE sur `/api/paiements` créerait deux chemins concurrents de modification, susceptibles de créer des incohérences (ex: paiements orphelins, montants incorrects).

La règle métier est donc : **les paiements naissent et meurent avec leur contrat**.

**Réponse à un POST `/api/paiements`** :

Spring MVC retourne automatiquement **405 Method Not Allowed** lorsqu'une requête utilise un verbe HTTP non mappé sur le chemin concerné. Puisque `PaiementController` ne déclare aucune méthode `@PostMapping`, Spring détecte qu'il connaît le chemin `/api/paiements` (car `@RequestMapping("/api/paiements")` existe) mais pas le verbe POST → il retourne `405`.

---

### 5. Risques liés à l'exposition des entités JPA et différences de traitement des associations

**Risques principaux** :

1. **Couplage schéma/API** : Toute modification de l'entité JPA (renommer un champ, ajouter une colonne) impacte immédiatement l'API publique et peut casser les clients.

2. **Boucles de sérialisation infinies** : Les associations bidirectionnelles JPA (ex: `Agence → vehicules → Vehicule → agence → Agence → ...`) provoquent des `StackOverflowError` lors de la sérialisation Jackson si non contrôlées.

3. **LazyInitializationException** : Les associations LAZY (`FetchType.LAZY`) ne sont accessibles qu'à l'intérieur d'une session Hibernate ouverte. Si Jackson tente de sérialiser une association LAZY hors transaction, Hibernate lève une `LazyInitializationException`. Dans AutoLoc, ce problème est en partie atténué par `spring.jpa.open-in-view=true` (activé par défaut), mais cette pratique est elle-même déconseillée.

4. **Surexposition de données** : Des champs internes (métadonnées Hibernate, proxies, timestamps techniques) peuvent apparaître dans le JSON.

**Différences de traitement des associations dans AutoLoc** :

| Association | Traitement | Justification |
|---|---|---|
| `Contrat.paiements` (OneToMany, composition) | `@JsonManagedReference` | On sérialise les paiements dans le contrat ; lors du POST, Jackson les reconstitue |
| `Paiement.contrat` (ManyToOne, côté propriétaire) | `@JsonBackReference` | Évite la boucle ; le lien est reconstitué automatiquement par Jackson |
| `Agence.vehicules`, `Agence.employes` (OneToMany, côtés inverses) | `@JsonIgnore` | Données non nécessaires dans la réponse ; évite les boucles |
| `Vehicule.agence` (ManyToOne, côté propriétaire) | *(aucune)* — sérialisé | On veut voir l'agence d'un véhicule dans la réponse |
| `Reservation.client`, `Reservation.vehicule` | *(aucune)* — sérialisé | On veut voir le client et le véhicule dans la réponse de réservation |
| `Client.reservations`, `Vehicule.reservations` | `@JsonIgnore` | Côtés inverses — évite les boucles |

La règle générale appliquée : **côté propriétaire = sérialisé** (il apporte de l'information utile), **côté inverse = ignoré** (il crée des boucles et n'apporte pas d'information nouvelle dans la direction considérée), **sauf** pour la composition Contrat/Paiement où on utilise `@JsonManagedReference`/`@JsonBackReference` pour bénéficier de la reconstitution automatique du lien lors de la désérialisation.
