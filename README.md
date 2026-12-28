# Lecteur Musique

Lecteur Spotify beau et épuré, style Apple Music : pochette géante, fond flouté aux couleurs de la pochette, verre dépoli, mini-lecteur, écran de lecture plein écran. Téléphone d'abord, installable en PWA.

**Adresse prévue :** https://louskyfly.github.io/lecteur-musique/

## Connecter ton Spotify (une seule fois, gratuit)

Spotify impose de déclarer chaque application qui lit ton compte. C'est gratuit et ça prend deux minutes :

1. Va sur **https://developer.spotify.com/dashboard** et connecte-toi avec ton compte Spotify.
2. Clique **Create app**.
3. Nom : `Lecteur Musique`. Description : ce que tu veux.
4. **Redirect URI** : colle exactement
   `https://louskyfly.github.io/lecteur-musique/`
   puis clique **Add**.
5. Coche **Web API** et **Web Playback SDK** dans les APIs utilisées, accepte les conditions, puis **Save**.
6. Ouvre ton app créée, copie le **Client ID** (c'est un identifiant public, pas un mot de passe ; ne partage jamais le Client Secret, cette page n'en a pas besoin).
7. Ouvre le lecteur, onglet **Réglages**, colle le Client ID, puis touche **Se connecter à Spotify** et autorise.

Le jeton de connexion reste dans le navigateur de ton appareil (localStorage). Bouton « Se déconnecter » dans Réglages pour l'effacer.

> Si tu ouvres la page à une autre adresse (test local, autre dépôt), déclare aussi cette adresse exacte comme Redirect URI dans ton app Spotify, sinon Spotify refusera la connexion.

## Ce que ça fait, en vrai, via l'API Spotify

- Toutes tes playlists (pagination complète), titres likés, albums enregistrés, artistes suivis.
- Recherche titres / albums / artistes / playlists.
- Page playlist, album, artiste (meilleurs titres) avec lecture complète ou aléatoire.
- Lecture / pause, suivant / précédent, barre de progression déplaçable, shuffle, repeat (off / tout / un titre), volume.
- File d'attente : voir la file, ajouter un titre (menu ••• d'un titre).
- Appareils Spotify Connect : voir tes appareils et transférer la lecture.
- Like / unlike du titre en cours et depuis le menu d'un titre.
- Ajouter un titre à une de tes playlists, créer une nouvelle playlist.
- Écran lecture plein écran style Apple Music, mini-lecteur sinon.

## Limites honnêtes

- **Spotify Premium requis pour lire directement dans cette page** (règle Spotify pour le Web Playback SDK). Sans Premium : tu parcours tout, et tu contrôles la lecture sur tes appareils Spotify Connect (téléphone, PC…) depuis cette page.
- L'API publique Spotify ne donne **pas** : les paroles, la radio et le DJ IA, les téléchargements hors ligne, les podcasts complets, ni l'historique complet. Rien de tout ça n'est simulé ici.
- Sans connexion, un **mode démo** montre l'interface avec des titres fictifs clairement étiquetés « démo ». Ce ne sont jamais présentés comme tes musiques.
- La connexion passe par OAuth PKCE dans le navigateur : aucun serveur, aucun secret, tes données vont directement de Spotify à ton appareil.

## Technique

- `index.html` autonome (CSS + JS inline), Spotify Web API + Web Playback SDK (`sdk.scdn.co`).
- `manifest.webmanifest` + `sw.js` : PWA installable, page en réseau d'abord pour ne jamais rester sur une ancienne version, aucun cache des appels Spotify.
- Chemins relatifs : fonctionne sous `/lecteur-musique/` sur GitHub Pages.

## Mise à jour 28 déc. 2026

- Migration API Spotify février 2026 : playlists via `/playlists/{id}/items`, likes via `/me/library`, création via `/me/playlists`, recherche limitée à 10 résultats. Les anciens endpoints renvoyaient 403, ce qui empêchait d'ouvrir les playlists.
- Spotify ne donne plus le contenu des playlists des autres aux applis, ni les meilleurs titres d'un artiste : le lecteur le dit clairement et propose de lancer la playlist sur un appareil.
- Icônes SVG dessinées, chargement paresseux et par pages, cache d'accueil pour un affichage immédiat.

## Nouveautés 28 déc. 2026
- Toucher un titre lance la lecture immédiatement (activation audio SDK au toucher, bascule automatique sur l'appareil Spotify Connect actif sans Premium).
- Accueil découverte : salutation, accès rapide, écoutés récemment, playlists, titres likés récents, artistes suivis, albums, en rangées défilantes. Bibliothèque : collections complètes avec tri.
- Écran verrouillé Apple via Media Session : seulement si l'audio joue dans la page (Premium). Via Connect, c'est l'appareil qui joue qui affiche.
- Nouveaux scopes : user-read-recently-played, user-top-read. Reconnexion unique demandée dans l'app si besoin.
