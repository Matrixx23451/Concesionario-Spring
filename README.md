# API de Concesionarios

Autor/a: Mario Castro Cuesta · 2º DAW · DWES · Proyecto 1

## Tema
API REST para gestionar una red de concesionarios de automóviles y su catálogo de vehículos en stock. El recurso principal es `Dealership` (concesionario) y el recurso secundario es `Car` (coche), donde cada coche pertenece a un concesionario concreto mediante su `dealershipId`.

## Cómo arrancarla
./mvnw spring-boot:run   (en PowerShell: .\mvnw.cmd spring-boot:run)
La API queda en http://localhost:8080. Los datos de ejemplo se cargan al arrancar.

## Endpoints
| Método | Ruta | Qué hace | Respuestas |
|---|---|---|---|
| GET | /api/v1/dealerships | Lista todos los concesionarios | 200 |
| GET | /api/v1/dealerships/{id} | Obtiene un concesionario por id | 200 · 404 |
| POST | /api/v1/dealerships | Crea un concesionario | 201 + Location · 409 |
| PUT | /api/v1/dealerships/{id} | Reemplaza todos los datos de un concesionario | 200 · 404 · 409 |
| DELETE | /api/v1/dealerships/{id} | Borra un concesionario | 204 · 404 · 409 |
| GET | /api/v1/dealerships/{id}/cars | Lista los coches de un concesionario | 200 · 404 |
| GET | /api/v1/cars?fuelType=ELECTRIC | Lista los coches (filtro opcional por combustible) | 200 |
| GET | /api/v1/cars/{id} | Obtiene un coche por id | 200 · 404 |
| POST | /api/v1/cars | Crea un coche en un concesionario | 201 + Location · 404 · 400 |
| DELETE | /api/v1/cars/{id} | Borra un coche | 204 · 404 |

## Reglas de negocio
- 404 cuando se consulta, modifica o borra un concesionario o coche que no existe, o cuando se intenta crear un coche con un `dealershipId` inexistente.
- 409 cuando se crea o actualiza un concesionario con un nombre que ya pertenece a otro concesionario, o cuando se intenta borrar un concesionario que todavía tiene coches asociados.
- 400 cuando se crea un coche con el modelo vacío, con un precio menor o igual a 0, o con un año de fabricación fuera del rango 1950–2027.

## Ampliaciones hechas
- Ninguna

## Decisiones
- Los identificadores (`Long`) se generan de forma segura frente a concurrencia mediante `AtomicLong` y `nextId()` dentro de cada repositorio en memoria (`ConcurrentHashMap`), evitando colisiones ante peticiones simultáneas.
- El listado de respuestas de `CarResponse` incluye `dealershipName` además de `dealershipId` para que el cliente obtenga el nombre del concesionario sin hacer una segunda petición.
- En el arranque (`SampleData`) se cargan 5 concesionarios (dejando el concesionario 5 sin coches asociados) y 8 coches repartidos entre los demás, permitiendo probar directamente el borrado `204` y el conflicto `409`.
