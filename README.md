# TP 5 – Activité 5-2 : Service de banque avec RMI et JNDI

**Matière :** Développement d'applications réparties – LSI 3 – FSS (2026-2027)
**Auteur :** Ghlissi Samar

## Architecture
- `RMIBanque_Server`
  - `metier.Compte` : classe `Serializable` (code, solde, date de création)
  - `rmiService.IBanque` : `String creerCompte(Compte c)`, `String getInfoCompte(int code)`
  - `rmiService.BanqueImpl` : implémentation, comptes stockés dans une `HashMap` (méthodes `synchronized`)
  - `rmiServer.BanqueServer` : enregistrement classique (`LocateRegistry` + `Naming.rebind`)
  - `rmiServer.BanqueServerJNDI` : enregistrement via JNDI (`InitialContext.rebind`)
  - `src/jndi.properties`
- `RMIBanque_Client`
  - `banqueClient.jar` (contient `IBanque` et `Compte` uniquement) au Classpath
  - `rmiClient.BanqueClient` : `Naming.lookup`
  - `rmiClient.BanqueClientJNDI` : `InitialContext.lookup`
  - `src/jndi.properties`

`jndi.properties` :
```
java.naming.factory.initial=com.sun.jndi.rmi.registry.RegistryContextFactory
java.naming.provider.url=rmi://localhost:1099
```

## Exécution
**Version RMI classique (étapes 2 à 4)** : lancer `BanqueServer`, puis `BanqueClient`.
**Version JNDI (étape 5)** : arrêter le serveur précédent (même port 1099), lancer `BanqueServerJNDI`, puis `BanqueClientJNDI`.

Sortie du client (identique dans les deux versions) :
```
Compte 1 cree avec succes (solde initial : 1000.0).
Compte 2 cree avec succes (solde initial : 2500.5).
Erreur : le compte 1 existe deja.
Compte [code=1, solde=1000.0, dateCreation=...]
Compte [code=2, solde=2500.5, dateCreation=...]
Erreur : aucun compte avec le code 99.
```

## Captures d'écran


 – Exécution RMI classique (serveur + client)**
![Serveur ](images/capture1_serveur_.png)
![Client ](images/capture2_client_.png)


## Synthèse
- `Compte` est `Serializable` car il est passé **par valeur** entre le client et le serveur (copie sérialisée), alors que `BanqueImpl` est passé **par référence** (stub).
- **JNDI** est une API générique d'annuaire. Avec `RegistryContextFactory`, elle s'appuie sur le RMIRegistry : `InitialContext.rebind/lookup` remplace `Naming.rebind/lookup`, et le code ne dépend plus de l'URL en dur, qui est déplacée dans `jndi.properties`.
- Le registre doit toujours être actif (`createRegistry`) : JNDI ne le crée pas.
- Le serveur gère tous les comptes de façon centralisée ; les méthodes sont `synchronized` pour éviter les accès concurrents incohérents.
