const CACHE = "lecteur-musique-v86";
const ASSETS = ["./", "index.html", "manifest.webmanifest", "icon.svg",
  "apple-touch-icon.png", "icon-192.png", "icon-512.png", "favicon-32.png"];
self.addEventListener("install", (e) => {
  e.waitUntil(caches.open(CACHE).then((c) => c.addAll(ASSETS)).then(() => self.skipWaiting()));
});
self.addEventListener("activate", (e) => {
  e.waitUntil(caches.keys().then((keys) => Promise.all(keys.filter((k) => k !== CACHE).map((k) => caches.delete(k)))).then(() => self.clients.claim()));
});
self.addEventListener("fetch", (e) => {
  const url = new URL(e.request.url);
  if (url.origin !== self.location.origin) return;
  if (!url.pathname.startsWith("/lecteur-musique/")) return;
  if (e.request.method !== "GET") return;
  // Cache d'abord, réseau en arrière-plan : ouverture instantanée,
  // nouvelle version au prochain lancement.
  e.respondWith(
    caches.match(e.request, {ignoreSearch:true}).then((cached) => {
      const network = fetch(e.request).then((r) => {
        if (r && r.ok) { const copy = r.clone(); caches.open(CACHE).then((c) => c.put(e.request, copy)); }
        return r;
      }).catch(() => cached);
      return cached || network;
    })
  );
});
self.addEventListener("message",(e)=>{if(e.data&&e.data.type==="SKIP_WAITING")self.skipWaiting()});
