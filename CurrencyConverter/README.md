# Conversor de Monedas (Java sin Maven)

Aplicación Java que convierte montos entre monedas usando **ExchangeRate-API**.  
Se ejecuta desde consola (y opcionalmente puede tener un mini menú gráfico si lo agregas).

---

## Requisitos

- **JDK 17** recomendado (mínimo Java 16 si usas `record`)
- Conexión a Internet
- Librería **Gson** (JAR agregado al classpath) para parsear JSON

---

## Estructura del proyecto

Paquete: `com.alura.conversor`

Clases típicas:
- `Principal`: punto de entrada (main), interacción por consola
- `ConsultaApi`: hace la llamada HTTP a la API
- `FraseConversor`: parsea el texto del usuario (regex)
- `DatosMoneda`: mapea nombres de monedas a códigos ISO (USD, PEN, MXN, etc.)
- `Moneda`: modelo para el catálogo
- `Conversor`: record/modelo para mapear la respuesta de la API

---

## Configurar Gson (sin Maven)

Debes descargar el JAR de Gson y agregarlo al proyecto:

### En Eclipse (Java Project)
1. Descarga `gson-2.x.x.jar`
2. Click derecho al proyecto → **Properties**
3. **Java Build Path** → pestaña **Libraries**
4. **Add External JARs...** → selecciona el jar de Gson
5. Apply and Close

> Recomendación: crea una carpeta `lib/` en el proyecto y coloca ahí el jar, así no se pierde la referencia.

---

## Configurar API Key

En `ConsultaApi`, la URL debe incluir tu API key:
