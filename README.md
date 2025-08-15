# Conversor de Monedas en Java 💱

Este proyecto es un conversor de monedas por consola desarrollado en Java que utiliza la **ExchangeRate API** para obtener tasas de cambio en tiempo real.  
El usuario puede elegir una divisa de origen, una divisa de destino y la cantidad a convertir.

---

## 🚀 Características
- Conversión de monedas en tiempo real.
- Lista de divisas disponibles con el país correspondiente.
- Validación de entradas.
- Manejo de errores y excepciones personalizadas.

---

## ▶️ Ejecución
1. Clonar el repositorio o descargar los archivos.
2. Agregar la librería `gson-X.X.X.jar` al classpath del proyecto.
3. Colocar tu API Key en config.properties
4. Ejecutar `Principal.java` desde tu IDE o terminal.

---

## 📌 Ejemplo de uso

```
****************************
Bienvenido al conversor de monedas
Elija entre nuestras divisas:
- USD (Dólar estadounidense)
- EUR (Euro)
- PEN (Sol peruano)
- ARS (Peso argentino)
****************************
Escriba divisa de origen (EJ: USD): USD
Escriba divisa destino (EJ: EUR): EUR
Escriba cantidad que desea convertir: 100
100.00 USD = 91.23 EUR
```
---

## ❗ Posibles errores
- **Divisa no disponible** → El código ingresado no está en la lista de divisas permitidas.
- **Cantidad no válida** → La cantidad ingresada no es numérica o es menor o igual a cero.
- **Error general** → Fallo al obtener datos desde la API.
