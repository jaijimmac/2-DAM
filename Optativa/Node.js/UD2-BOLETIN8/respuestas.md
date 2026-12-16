# ¿Por qué ?plataforma=Xbox da 200 con [] y no 404?

Porque el recurso /api/juegos sí existe. La búsqueda funciona bien y simplemente no encuentra ningún juego. El 404 es para cuando no existe un recurso concreto.

# ¿Y si quitas returnDocument: 'after'?

El PUT devuelve el juego como estaba antes (precio 19.99), pero el cambio sí se guarda en la base de datos.

# ¿Por qué REST Client sí obtiene los juegos y el navegador no?

CORS es una protección del navegador. Cuando una página de un origen (localhost:4200) pide datos a otro (localhost:3000), el navegador bloquea la respuesta si el servidor no la permite

# ¿Por qué vuelve el error con 127.0.0.1:4200?

Un origen es protocolo + dominio + puerto. 127.0.0.1 y localhost son textos distintos.
