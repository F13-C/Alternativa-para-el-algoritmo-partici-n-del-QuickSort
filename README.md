# QuickSort Comparison – Pivote Clásico vs Pivote Medio

## Información

- Nombre: Karen Fernanda Calderón García  
- Carnet: 202406077  
- Curso: Estructura de Datos I  

---

## Descripción

En este proyecto se implementaron dos versiones del algoritmo QuickSort:

1. QuickSort clásico (pivote en el último elemento)
2. QuickSort con pivote en la posición media

El objetivo es comparar el rendimiento de ambas versiones mediante pruebas de tiempo y análisis gráfico.

---

## Implementación

Se desarrollaron ambas versiones en Java:

- `quickSortClassic()` → pivote al final  
- `quickSortMiddle()` → pivote en el centro  

Ambos algoritmos utilizan recursividad y partición del arreglo.

---

## Pruebas realizadas

Se generaron arreglos de distintos tamaños:

- 1000
- 5000
- 10000
- 20000

Se midió el tiempo de ejecución de cada algoritmo utilizando `System.nanoTime()`.

---

## Resultados

Se generó una gráfica comparando ambos algoritmos.

- El QuickSort con pivote medio muestra un mejor rendimiento en la mayoría de los casos.
- El QuickSort clásico puede degradarse cuando los datos están ordenados.

---

## Análisis

El uso del pivote en el centro produce particiones más equilibradas, reduciendo la profundidad de la recursión.

Ambos algoritmos tienen complejidad promedio:

O(n log n)

Sin embargo, el QuickSort clásico puede alcanzar:

O(n²) en el peor caso.

---

## Conclusión

La variante de QuickSort con pivote en la posición media presenta un comportamiento más eficiente y estable en comparación con el método clásico.

Esto se debe a que evita particiones desbalanceadas, lo que mejora el rendimiento general del algoritmo.

---

## Archivos

- QuickSortComparison.java  
- grafica_quicksort.pdf  
- README.md  
