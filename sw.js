const CACHE = "lecteur-musique-v80";
const ASSETS = ["./", "index.html", "manifest.webmanifest", "icon.svg",
  "apple-touch-icon.png", "icon-192.png", "icon-512.png", "favicon-32.png"];

self.addEventListener("install", (e) => {
  e.waitUntil(caches.open(CACHE).then((c) => c.addAll(ASSETS)).then(() => self.skipWaiting()));
});

self.addEventListener("activate", (e) => {
  e.waitUntil(
    caches.keys()
      .then((keys) => Promise.all(keys.filter((k) => k !== CACHE).map((k) => caches.delete(k))))
      .then(() => self.clients.claim())
  );
});

self.addEventListener("fetch", (e) => {
  const url = new URL(e.request.url);
  // Jamais de cache pour Spotify (API, comptes, SDK) ni pour les pochettes signées.
  if (url.origin !== self.location.origin) return;
  // Strictement limité au dossier du lecteur : ne jamais toucher aux autres
  // sites louskyfly.github.io (activités de classe, etc.).
  if (!url.pathname.startsWith("/lecteur-musique/")) return;
  // Réseau d'abord pour la page : aucune ancienne version collée.
  e.respondWith(
    fetch(e.request)
      .then((r) => {
        const copy = r.clone();
        caches.open(CACHE).then((c) => c.put(e.request, copy));
        return r;
      })
      .catch(() => caches.match(e.request))
  );
});

self.addEventListener("message",(e)=>{if(e.data&&e.data.type==="SKIP_WAITING")self.skipWaiting()});
