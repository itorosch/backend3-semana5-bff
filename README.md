# Backend 3 – Semana 5
## Implementación del patrón Backend For Frontend (BFF)

Entrega correspondiente a la Semana 5 del ramo Backend 3.

En esta actividad se implementa el patrón arquitectónico Backend For Frontend (BFF), creando distintos backends especializados según el tipo de cliente (Web, Mobile y Terminal), todos trabajando sobre la misma fuente de datos.

---

## Estructura del repositorio

El repositorio contiene cuatro proyectos Spring Boot dentro de un mismo repositorio Git:

Material/
├── ms-ejemplo
├── bff-web
├── bff-mobile
└── bff-terminal

---

## Descripción de los proyectos

### ms-ejemplo
Microservicio base que expone una API REST con información de despachos.

- Puerto: 8080
- Protocolo: HTTP

Ejemplo de llamada:
curl "http://localhost:8080/api/v1/despachos?fecha=2026-02-09"

---

### bff-web
Backend For Frontend orientado a clientes Web.

- Entrega información completa de movimientos
- Incluye identificador del movimiento
- Lee datos desde archivos CSV
- Puerto: 8443
- Protocolo: HTTPS
- Seguridad: Basic Auth

Ejemplo de llamada:
curl -k -u user:password "https://localhost:8443/web/movimientos?fecha=2024-02-14"

---

### bff-mobile
Backend For Frontend orientado a clientes Mobile.

- Respuesta optimizada para dispositivos móviles
- Incluye fecha, monto y tipo
- No expone identificador
- Puerto: 8444
- Protocolo: HTTPS
- Seguridad: Basic Auth

Ejemplo de llamada:
curl -k -u user:password "https://localhost:8444/mobile/movimientos?fecha=2024-02-14"

---

### bff-terminal
Backend For Frontend orientado a clientes de tipo terminal o consola.

- Respuesta mínima
- Solo entrega tipo y monto
- Puerto: 8445
- Protocolo: HTTPS
- Seguridad: Basic Auth

Ejemplo de llamada:
curl -k -u user:password "https://localhost:8445/terminal/movimientos?fecha=2024-02-14"

---

## Seguridad

Los proyectos bff-web, bff-mobile y bff-terminal utilizan:

- HTTPS con certificado autofirmado (keystore.p12)
- Autenticación básica (Basic Authentication)

Credenciales:
Usuario: user  
Password: password  

Para pruebas con curl se utiliza el parámetro -k para ignorar el certificado autofirmado.

---

## Requisitos

- Java 21
- Maven (incluido mediante Maven Wrapper)
- curl

---

## Ejecución de los proyectos

Cada proyecto debe ejecutarse en una terminal distinta.

ms-ejemplo:
cd ms-ejemplo
./mvnw spring-boot:run

bff-web:
cd bff-web
./mvnw spring-boot:run

bff-mobile:
cd bff-mobile
./mvnw spring-boot:run

bff-terminal:
cd bff-terminal
./mvnw spring-boot:run

---

## Observaciones finales

- Todos los BFF consumen la misma fuente de datos
- Cada BFF adapta la respuesta según el tipo de cliente
- Se aplica correctamente el patrón Backend For Frontend
- La solución cumple con los requisitos de la entrega