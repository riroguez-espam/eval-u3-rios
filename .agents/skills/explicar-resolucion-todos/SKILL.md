---
name: explicar-resolucion-todos
description: Lee src/OrganizadorCatalogo.java y src/AppEvaluacionEdaU3.java, verifica su compilación y salida en consola, y genera en la raíz del proyecto el reporte visual autocontenido explicacion_resolucion_todos.html con trazas paso a paso, complejidades y salida verificada.
---

# Explicar Resolución de TODOs (EDA Unidad 3)

Usa esta skill cuando necesites documentar de forma visual, precisa e interactiva la resolución de `TODO 1` y `TODO 2` en el proyecto de la Evaluación Sumativa de la Unidad 3 (`CDS-0202`).

## Entradas obligatorias

Antes de redactar cualquier explicación o generar el HTML, lee siempre estos archivos directamente desde el proyecto:

1. `src/OrganizadorCatalogo.java` — implementación real de `ordenarPorCodigo` (`TODO 1`) y `buscarPorCodigoBinaria` (`TODO 2`).
2. `src/AppEvaluacionEdaU3.java` — arreglo de entrada `LoteProducto[]`, código existente y código ausente usados en las pruebas.
3. `src/LoteProducto.java` (referencia auxiliar) — confirmar la implementación de `compareTo(LoteProducto)` y `toString()`.

## Procedimiento

### 1. Verificar compilación y salida real en consola

Ejecuta desde la raíz del proyecto:

```bash
javac -encoding UTF-8 -d bin src/*.java && java -cp bin AppEvaluacionEdaU3
```

Conserva la salida **exacta y literal** obtenida en consola. No la inventes ni la resumas; si ocurre algún error de compilación o ejecución, detente e infórmalo antes de generar el HTML.

### 2. Analizar `TODO 1` (`ordenarPorCodigo`)

A partir de `src/OrganizadorCatalogo.java` y los datos de `src/AppEvaluacionEdaU3.java`:

- Identifica el algoritmo de ordenamiento implementado (por ejemplo: Insertion Sort, Selection Sort o Merge Sort).
- Explica las validaciones de entrada (arreglo `null`, longitud `< 2`) y cómo se usa `compareTo(...)` de `LoteProducto`.
- Construye la **traza completa paso a paso** desde el arreglo inicial hasta el arreglo ordenado ascendentemente por `codigo`, detallando por cada iteración:
  - Índice/iteración actual.
  - Elemento evaluado (`codigo`, `nombre`, `stock`).
  - Comparaciones y desplazamientos o intercambios realizados.
  - Estado resultante del arreglo de códigos.

### 3. Analizar `TODO 2` (`buscarPorCodigoBinaria`)

A partir de `src/OrganizadorCatalogo.java` y el arreglo ya ordenado de `AppEvaluacionEdaU3.java`:

- Explica el requisito previo (arreglo ordenado ascendentemente), las validaciones de entrada (`null` o vacío) y la fórmula segura contra desbordamiento:
  `medio = inicio + (fin - inicio) / 2`.
- Construye la **traza completa iteración por iteración** (`iteración`, `inicio`, `fin`, `medio`, `codigo[medio]`, comparación y decisión) tanto para:
  - `codigoExistente` definido en `AppEvaluacionEdaU3.java`.
  - `codigoAusente` definido en `AppEvaluacionEdaU3.java`.
- Verifica que el índice final de cada traza coincida exactamente con la salida real en consola.

### 4. Analizar complejidad temporal y espacial

Presenta una tabla comparativa clara y justificada para ambos algoritmos con:

- **Mejor caso** temporal.
- **Caso promedio** temporal.
- **Peor caso** temporal.
- **Espacio auxiliar** (memoria adicional).
- Justificación breve de por qué el algoritmo cumple cada cota (por ejemplo: iteraciones, particiones a la mitad o variables constantes).

### 5. Generar `explicacion_resolucion_todos.html` en la raíz

Crea o sobrescribe `explicacion_resolucion_todos.html` en la raíz del proyecto como un documento HTML5 **autocontenido** (CSS y JavaScript en línea, sin dependencias externas obligatorias para funcionar sin conexión).

El HTML debe incluir obligatoriamente estas secciones:

1. **Encabezado del proyecto:** asignatura (`CDS-0202`), institución (`ESPAM MFL`), resumen del problema y acceso rápido a las secciones.
2. **`TODO 1` — Ordenamiento:** explicación del algoritmo, fragmento fiel de código, tabla completa de la traza y explorador visual interactivo paso a paso.
3. **`TODO 2` — Búsqueda binaria:** explicación de `inicio`, `fin`, `medio`, fragmento fiel de código, tablas completas de traza (código existente y código ausente) y visualizador interactivo paso a paso.
4. **Complejidad temporal y espacial:** tabla comparativa detallada para ambos algoritmos y análisis visual comparativo.
5. **Salida verificada en consola:** comando exacto de compilación/ejecución y bloque con la salida literal capturada en el paso 1.

#### Lineamientos visuales obligatorios

- **Estilo abstracto, vivo y dinámico:** usar composición geométrica tipo cartel moderno (Bauhaus / editorial cinético) sobre fondo claro cálido con contraste alto, bloques planos de colores vibrantes (por ejemplo: bermellón, cobalto, amarillo caléndula, esmeralda, rosa coral), bordes de tinta definidos, sombras desplazadas sólidas y formas SVG geométricas.
- **Evitar clichés:** no usar fondos oscuros ni degradados morados/azul neón típicos de plantillas genéricas.
- **Accesibilidad y movimiento:** garantizar contraste legible en texto y badges, soporte responsivo en tablas y paneles, y respetar `prefers-reduced-motion: reduce` en las animaciones.
- **Interactividad real sin ocultar información:** las tablas completas de trazas deben ser visibles directamente en la página; los controles interactivos (botones Anterior/Siguiente/Reproducir y pestañas de escenario) complementan el recorrido visual.

## Lista de verificación final

Antes de concluir, comprueba que:

- [ ] Existe `explicacion_resolucion_todos.html` en la raíz del proyecto.
- [ ] Todos los códigos, nombres, stocks, índices y resultados coinciden con `src/AppEvaluacionEdaU3.java` y la consola real.
- [ ] Los fragmentos de código reflejan fielmente `src/OrganizadorCatalogo.java`.
- [ ] Las trazas muestran cada paso de `TODO 1` y cada `inicio`, `fin` y `medio` de `TODO 2` (caso existente y ausente).
- [ ] Se respetó el estilo abstracto, claro, vivo y dinámico, con contraste legible y diseño responsivo.
