# Proyecto Java Maven - [Nombre del Proyecto]

Este proyecto es una plantilla base para comenzar a trabajar con aplicaciones Java utilizando Maven. Asegúrate de seguir las instrucciones para configurar tu entorno correctamente y entender cómo contribuir al proyecto.

## Tabla de Contenidos

- [Introducción](#introducción)
- [Requisitos](#requisitos)
- [Configuración del Entorno](#configuración-del-entorno)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Compilación y Ejecución](#compilación-y-ejecución)
- [Contribución](#contribución)
- [Licencia](#licencia)

---

## Introducción

Este es un proyecto base para aprender sobre el uso de **Java** y **Maven**. El objetivo familiarizarse con las buenas prácticas de desarrollo y gestionar dependencias utilizando Maven.

## Requisitos

Antes de comenzar, asegúrate de tener instalado lo siguiente en tu sistema:

- **Java 8+** (JDK) - Puedes descargarlo desde [Oracle](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html) o [OpenJDK](https://openjdk.java.net/)
- **Maven** - Puedes instalar Maven siguiendo las instrucciones en su sitio oficial: [https://maven.apache.org/install.html](https://maven.apache.org/install.html)
- **IDE recomendada:** Visual Studio Code o cualquier editor de tu preferencia con soporte para Java.

## Configuración del Entorno

### 1. Instalar Java
Asegúrate de que tienes **Java 8** o una versión superior instalada. Puedes verificarlo con el siguiente comando:

```bash
java -version
```

### 2. Instalar Maven
Una vez que tengas Java instalado, puedes proceder con la instalación de Maven. Para verificar que Maven esté instalado correctamente, ejecuta el siguiente comando:

mvn -version

### 3. Configurar el IDE
Para trabajar con este proyecto, puedes usar cualquier IDE que soporte Java, como Visual Studio Code, IntelliJ IDEA, Eclipse, etc. Si estás usando Visual Studio Code, asegúrate de instalar las siguientes extensiones:

Java Extension Pack (de Microsoft)
Maven for Java

## Estructura del proyecto

```plaintext
[NombreDelProyecto]/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── ejemplo/
│                   └── App.java
├── pom.xml
├── target/
└── README.md
```

## Compilación y ejecución

Para compilar y ejecutar el proyecto, sigue estos pasos:

Abre una terminal en la raíz del proyecto.

Ejecuta el siguiente comando para compilar el proyecto:
```bash
mvn clean install
```
Para ejecutar la aplicación, usa el siguiente comando:
```bash
mvn exec:java
```

## Contribución

Si deseas contribuir a este proyecto, por favor sigue estos pasos:
- Haz un fork del repositorio.
- Crea una nueva rama (git checkout -b feature-nueva-funcionalidad).
- Realiza tus cambios y haz commit (git commit -am 'Agregué nueva funcionalidad').
- Empuja los cambios a tu fork (git push origin feature-nueva-funcionalidad).
- Crea un pull request.

## Licencia

Este proyecto está bajo la Licencia MIT - consulta el archivo LICENSE para más detalles.

## Documentación de la Tarea 2: Tipo de Cambio EUR/USD en Tiempo Real
Para obtener un valoe realista se usa la API REST (`https://open.er-api.com/v6/latest/EUR`) utilizando la clase estándar `HttpURLConnection` de Java.
- Cada vez que se consulta la información de un pedido, la aplicación realiza una petición HTTP GET al servicio externo, procesa el texto de la respuesta en formato JSON para extraer la tasa de cambio actual del dólar en tiempo real.


## Documentacion de la Tarea 3: Manual de Uso de la Aplicación (Nuevos Casos de Uso)
1. **Listado inicial y búsqueda de pedidos:** Al iniciar la aplicación, en el panel lateral se muestra la lista de todos los IDs de pedidos disponibles en el sistema. Puedes seleccionar cualquiera de ellos (o escribir su ID en el buscador) y pulsar **Search** para visualizar el detalle de sus artículos y el importe total en EUR y USD.
2. **Crear un nuevo pedido:** Pulsa el botón **Nuevo Pedido** para abrir el formulario de alta. Introduce un **ID único** (el sistema impide duplicar un ID ya existente) y añade uno o varios artículos indicando nombre, precio, cantidad y descuento. Al confirmar, el pedido se guarda en memoria y se sobrescribe automáticamente el fichero `orders.json`.
3. **Borrar un pedido:** Selecciona o busca el ID del pedido que deseas eliminar y pulsa **Borrar Pedido**. Tras confirmar, el pedido se elimina tanto de la memoria como del fichero `orders.json`.
4. **Editar un pedido (Cantidad y Descuento):** Con un pedido cargado en la vista de detalle, pulsa **Editar Pedido**. Se abrirá una ventana que permite modificar exclusivamente la **cantidad** y el **descuento** de cada artículo del pedido, recalculando su total y guardando los cambios en `orders.json`.