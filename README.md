# Resumen
Este proyecto consiste en una aplicación de consola en Java estructurada para ilustrar la ordenación selectiva y múltiple de una lista de objetos personalizados (Estudiante). El objetivo principal de este ejercicio es aprender a reordenar una colección bajo diferentes criterios (cadenas de texto y enteros) de forma limpia y declarativa, utilizando referencias a métodos (Method References) y las utilidades avanzadas de la interfaz Comparator.

## Características
Ordenación Alfabética de Objetos: Implementa el método utilitario Comparator.comparing() para extraer la propiedad de texto (String) de los objetos y ordenar la lista de forma lexicográfica.

Ordenación Numérica Optimizada: Emplea Comparator.comparingInt() para evitar el coste computacional de empaquetado/desempaquetado (boxing/unboxing), ordenando los registros de menor a mayor según su valor primitivo int.

Sintaxis Funcional Avanzada: Utiliza referencias a métodos (Estudiante::getNombre) como extractores de claves de comparación y aprovecha el método integrado forEach combinado con System.out::println para un volcado de datos limpio en consola.

Mutación In-Place de Colecciones: Reordena la estructura interna del propio ArrayList mediante el método nativo .sort(), modificando las posiciones de memoria directamente sin necesidad de generar colecciones secundarias.
