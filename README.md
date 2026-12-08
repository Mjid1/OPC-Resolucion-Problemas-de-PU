# Resolución de los problemas de pruebas unitarias

Ingeniería de Software – Tema IV (2ª parte). Solución de los 8 problemas de
[ProblemasPruebasUnitarias.pdf](ProblemasPruebasUnitarias.pdf).

Cada problema está en su propio paquete: el código en `src/main/java/problemaN`
y las pruebas (JUnit 5) en `src/test/java/problemaN`.

## Ejecutar las pruebas

```bash
mvn test
```

Requiere Java 17 o superior.

## Resumen

| Problema | Clases | Pruebas | Dobles |
|---|---|---|---|
| 1. Dictionary | `DictionaryImpl` | `DictionaryImplTest` | – |
| 2. Merger | `Merger` | `MergerTest` | – |
| 3. Receipt básica | `Receipt` | `ReceiptTest` | – |
| 4. Task Scheduling | `Simple`, `Composed`, `Sequential`, `Parallel` | `SimpleTest`, `ComposedTest`, `SequentialTest`, `ParallelTest`, `TaskSchedulingIntegrationTest` | `TaskStub` |
| 5. Receipt searchable | `Receipt`, `ProductsDB` | `ReceiptTest` | `ProductsDBStub` |
| 6. Forest-Fire Model | `Cell`, `Randomizer`, `JavaRandomizer` | `CellTest`, `JavaRandomizerTest` | `RandomizerStub`, `FixedRandom` |
| 7. Apocalipsis (SIR) | `Cell`, `Randomizer`, `JavaRandomizer` | `CellTest`, `JavaRandomizerTest` | `RandomizerStub`, `FixedRandom` |
| 8. Receipt printable | `Receipt`, `ProductsDB`, `ProductDTO`, `ReceiptPrinter`, `TextReceiptPrinter` | `ReceiptTest`, `TextReceiptPrinterTest` | `ProductsDBStub`, `ReceiptPrinterSpy` |

## Decisiones de diseño

**Comunes**

- Los argumentos inválidos (`null`, cadenas vacías, cantidades negativas...)
  lanzan `IllegalArgumentException`.
- Los importes son `BigDecimal`. Los impuestos se redondean a céntimos
  (`HALF_UP`) y las pruebas comparan importes con `compareTo`, para no depender
  de la escala.
- En los recibos, la comprobación de recibo cerrado va antes que la de los
  argumentos y la del producto.

**Problema 1 – ¿Qué otra excepción convendría definir?**
`AlreadyDefinedException`, que `defineWord` lanza cuando la palabra ya tiene esa
misma definición (si no, se guardaría repetida). Además, `defineWord` y
`getDefinitions` rechazan palabras o definiciones nulas o vacías con
`IllegalArgumentException`. `getDefinitions` devuelve una copia de la lista, así
que modificarla no altera el diccionario.

**Problema 4.** `ComposedTest` prueba la parte común con una subclase anónima
mínima de `Composed`. Las pruebas de las tareas compuestas usan `TaskStub` para
no depender de `Simple`. `TaskSchedulingIntegrationTest` combina las clases
reales.

**Problema 5.** `ProductsDB` es una interfaz que `Receipt` recibe en el
constructor (inyección de dependencias). En las pruebas se sustituye por
`ProductsDBStub`, que guarda los precios en memoria y anota qué productos se
consultan.

**Problemas 6 y 7.** Siguiendo la pista del enunciado, `Cell` no usa
`java.util.Random` directamente sino la interfaz `Randomizer`. La implementación
real, `JavaRandomizer`, envuelve a `java.util.Random`. Las pruebas de `Cell`
usan `RandomizerStub`, y las de `JavaRandomizer` sustituyen `Random` por
`FixedRandom`. `Cell` mantiene el constructor sin parámetros y añade otro que
recibe el `Randomizer`. Las constantes (`PBURN`, `PGROWTH`, `PINFECT`,
`RECOVERP`) son `static final` visibles en el paquete para que las pruebas
puedan comprobar qué probabilidad se usa.
En el modelo SIR, un individuo infectado en un paso pasa a `RECOVERED`
`RECOVERP` pasos después.

**Problema 8.** `ReceiptPrinter` es una interfaz; `TextReceiptPrinter` es la
implementación real y `ReceiptPrinterSpy` es el doble que registra cada llamada.
`addLine` guarda el precio del producto, y `printReceipt` consulta las
descripciones en la base de datos antes de imprimir nada, así que si falta un
producto lanza `DoesNotExistException` sin imprimir un recibo a medias. En cada
línea se imprime el precio unitario.
