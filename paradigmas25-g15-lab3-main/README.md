# Paradigmas25-g15-lab3

Este proyecto corresponde al Laboratorio 3 de la materia Paradigmas de Programación.

## Decisiones de diseño y justificación

### **Configuración del entorno**

- Descargar [Spark 3.5.1](https://www.apache.org/dyn/closer.lua/spark/spark-3.5.1/spark-3.5.1-bin-hadoop3.tgz) y descomprimirlo en algún directorio.
- Modificar el `Makefile`, cambiando `SPARK_FOLDER` por el path del directorio donde descomprimiste Spark.

### **Instrucciones para correr el programa**

- `make run`: corre el programa por defecto (sin `-ne`).
- `make run ARGS="-ne"`: corre el programa computando entidades.

---

## 1. **Describa el flujo de la aplicación**

¿Qué pasos sigue la aplicación desde la lectura del archivo `feeds.json` hasta la obtención de las entidades nombradas? ¿Cómo se reparten las tareas entre los distintos componentes del programa?

1. Parsear `subscriptions.json`. Esto devuelve conceptualmente una `List<String>` con URLs, usando `SubscriptionParser`.
2. Obtener el contenido de cada URL en la `List<String>` mediante un request HTTP, usando `HttpRequester`.
3. Parsear el contenido de cada feed, obteniendo `List<Article>`, con el parser correspondiente (`RssParser` o `RedditParser`).
4. Extraer las entidades nombradas de cada artículo, obteniendo `<List<List<NamedEntity>>`, mediante `computeNamedEntities` de `Article`.
5. Agregar las entidades nombradas y contar cuántas veces ocurren, devolviendo un `Map<String, Integer>` (impreso por pantalla).

---

## 2. **¿Por qué se decide usar Apache Spark para este proyecto?**
¿Qué necesidad concreta del problema resuelve?

Se utiliza Spark porque, ejecutando el programa en un único hilo, surgen dos cuellos de botella:  
- La descarga de los feeds.  
- El procesamiento de los textos.  

Spark distribuye los datos entre varios nodos que procesan en paralelo, reduciendo significativamente los tiempos de cómputo.

---

## 3. **Liste las principales ventajas y desventajas que encontró al utilizar Spark**

**Ventajas**
- Velocidad de procesamiento de datos.  
- Gran capacidad de escalabilidad.

**Desventajas**
- Necesidad de adaptar el proyecto a Spark.  
- Curva de aprendizaje de la herramienta.

---

## 4. **¿Cómo se aplica el concepto de inversión de control en este laboratorio?**  
Explique cómo y dónde se delega el control del flujo de ejecución. ¿Qué componentes deja de controlar el desarrollador directamente?

La inversión de control (IoC) se aplica mediante Apache Spark:

- **Ejecución distribuida**: Spark decide en qué nodo/hilo corre cada parte del código.  
- **Gestión de recursos**: Spark planifica tareas, asigna memoria, maneja particiones y recupera fallos.

El desarrollador se concentra en la lógica, mientras Spark controla el flujo de ejecución.

---

## 5. **¿Considera que Spark requiere que el código original tenga una integración tight vs loose coupling?**

- **Tight coupling**: componentes muy dependientes entre sí.  
- **Loose coupling**: componentes conectados de forma flexible.

Spark promueve **loose coupling** porque favorece la reutilización y la separación de responsabilidades.

---

## 6. **¿El uso de Spark afectó la estructura de su código original?**  
¿Tuvieron que modificar significativamente clases, métodos o lógica de ejecución del laboratorio 2?

No fue necesario realizar grandes modificaciones en las clases, métodos o lógica de ejecución respecto al laboratorio 2.

El mayor cambio correspondio a imprimir una tabla final en vez de una por cada feed.