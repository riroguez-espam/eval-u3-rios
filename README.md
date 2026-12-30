# Evaluación Sumativa Unidad 3 — Estructuras de Datos y Algoritmos (`CDS-0202`)

**Institución:** ESPAM MFL • Carrera de Ingeniería en Desarrollo de Software (Modalidad En Línea)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos  
**Sesión:** 24 — Miércoles 30 de diciembre de 2026 (`17:00 – 19:00` • 2 horas)  
**Herramientas de IA Evaluadas (Pregunta 7):** `MODELOS DE GENERACIÓN DE TEXTO`

## Objetivo de la Práctica

Organizar un conjunto de datos de lotes de almacén (`LoteProducto`) y aplicar un método de búsqueda eficiente sobre el conjunto ordenado, creando una **skill de agente propia** que genere una explicación en formato HTML de la resolución de ambos `TODO`.

## Estructura del Proyecto Base

- `src/LoteProducto.java`: modelo de datos con `codigo`, `nombre` y `stock`, ordenado por `codigo` mediante `Comparable<LoteProducto>`.
- `src/OrganizadorCatalogo.java`: clase con los dos bloques `TODO` a implementar.
- `src/AppEvaluacionEdaU3.java`: programa principal de prueba con 7 registros.

## Actividades a Realizar (Pregunta 7 — 3.00 pts)

1. **`TODO 1` (`src/OrganizadorCatalogo.java` — `ordenarPorCodigo`):** Organice ascendentemente el arreglo `catalogo` por `codigo` aplicando un algoritmo de ordenamiento de la Unidad 3 (por ejemplo, Insertion Sort, Selection Sort o Merge Sort) utilizando `compareTo(...)`.
2. **`TODO 2` (`src/OrganizadorCatalogo.java` — `buscarPorCodigoBinaria`):** Implemente la búsqueda binaria sobre el arreglo ordenado (`inicio`, `fin`, `medio = inicio + (fin - inicio) / 2`) devolviendo el índice encontrado o `-1` si no existe.
3. **`1 SKILL` (creada por el estudiante):** Cree desde cero su propia skill de agente (por ejemplo, en `.agents/skills/explicar-resolucion-todos/SKILL.md`) que instruya al agente a leer `src/OrganizadorCatalogo.java` y `src/AppEvaluacionEdaU3.java` y generar en la raíz del proyecto el archivo **`explicacion_resolucion_todos.html`** con:
   - Algoritmo aplicado en `TODO 1` y traza del ordenamiento del conjunto de datos.
   - Lógica y traza paso a paso (`inicio`, `fin`, `medio`) de la búsqueda binaria en `TODO 2`.
   - Complejidad temporal y espacial de ambos algoritmos y salida verificada en consola.

## Compilación y Ejecución

```bash
javac -encoding UTF-8 -d bin src/*.java
java -cp bin AppEvaluacionEdaU3
```

## Entrega en GitHub (Flujo Completo Obligatorio)

En su **repositorio público en GitHub**, aplique el flujo completo: **`Incidencia (Issue) → rama → commit → Pull Request (PR) → main`**. Incluya su código Java resuelto, la skill que usted creó y el archivo `explicacion_resolucion_todos.html` generado. Pegue la URL pública de su repositorio en la **Pregunta 7** del cuestionario en Moodle.

## Pregunta 8 — Informe PDF con Uso de IA (1.00 pt)

Adjunte su informe en formato PDF (usando `Plantilla_Informe_Practica_Con_IA_ESPAM.docx`, incluyendo los 6 puntos `4.1`–`4.6` de declaración ética ESPAM MFL, evidencias del flujo completo en GitHub `Incidencia → rama → commit → PR → main`, capturas de compilación/ejecución, vista de `explicacion_resolucion_todos.html` y enlace al repositorio público en GitHub) dentro de la **Pregunta 8** del mismo cuestionario.
