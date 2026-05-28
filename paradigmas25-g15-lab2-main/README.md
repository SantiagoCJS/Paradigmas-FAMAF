# Paradigmas25-g15-lab2

Este proyecto corresponde al Laboratorio 2 de la materia Paradigmas de Programación.

## Decisiones de diseño y justificación:

### **Módulo feed**

### **Módulo httpRequest**
Los métodos ```getFeedRss``` y ```getFeedReedit``` se encargan de realizar solicitudes HTTP a los enlaces de los feeds RSS y Reddit, respectivamente, y guardar el contenido recibido como String. Luego, los métodos ```getFeedRssAsFile``` y ```getFeedRedditAsFile``` toman ese contenido y lo escriben en archivos temporales, con extensiones .xml y .json, según corresponda. Esta estructura fue elegida para facilitar la integración con los parsers específicos que se encargan de procesar dichos archivos.

### **Módulo namedEntity**

La clase ```NamedEntityStats``` tiene una única función ```printNamedEntityStats```que imprime estadísticas detalladas y resumidas de una lista de entidades nombradas. Específicamente, imprime una tabla detallada con el nombre de la entidad, su categoría, su subcategoría, el tema, el subtema y su frecuencia total. A su vez, imprime otras dos tablas con un resumen de frecuencias, una por clase (categoría y tema) y otra por subclase (subcategoría y subtema).

Para que cada tipo de entidad creada de la subclase de ```NamedEntity```, estuviera ordenada estan puestas en el subpaquete namedEntity.entities donde cada nodo de la jerarquia tiene su propio archivo.
Podemos notar que la gran mayoría de las entidades tienen categoria "OtherEntity" y "OtherTopic", lo cual se debe a que el mapa donde se clasifican las entidades es de magnitud pequeña. Como trabajo futuro, se podrian ampliar estos mapeos para tener una estadística más precisa.



### **Módulo parser** 
Implementamos la clase ```GeneralParser<I>``` como una clase genérica y abstracta, donde las clases que la heredan especifican el tipo I. Las clases ```RedditParser``` y ```RssParser``` fueron implementadas con el tipo de dato ```Feed```, mientras que la clase ```SubsciptionParser``` fue implemnetada para el tipo de dato ```Subscription```.


### **FeedReaderMain**
Primero anlizamos los casos particulares cuando el usuario ejecuta el programa con argumentos (-ne) o sin argumentos. Al ejecutarse sin argumentos, el programa carga una configuración de suscripciones desde un archivo JSON, y para cada una de ellas descarga el contenido del feed correspondiente (ya sea en formato RSS o Reddit), lo parsea y luego muestra la información formateada de manera legible.
Si el programa se ejecuta con el argumento -ne, además de realizar los pasos anteriores, también analiza las entidades nombradas presentes en los artículos utilizando una heurística seleccionada por el usuario. Al principio se diseño ```FeedReaderMain``` utilizando unicamente una heuristica, y luego se implemento que el usuario pueda elegir, modificando las funciones correspondintes, para esto haciendo uso de las propiedades de la herencia.
