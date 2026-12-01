Mesa de Servicios

1. Descripción

Sistema desarrollado en Java para gestionar solicitudes de soporte, registrar usuarios, asignar técnicos, escalar casos y consultar el historial de cambios.

2. Requisitos

- Java JDK 21.
- Apache Maven.
- NetBeans IDE.
- JUnit 5 para las pruebas unitarias.

3. Estructura del proyecto

El proyecto está organizado en los siguientes paquetes:

- dominio: contiene las clases de usuarios, solicitudes, prioridades, estados e historial.
- aplicacion: contiene la clase `MesaServicio`, encargada de administrar las operaciones del sistema.
- estrategias: contiene las interfaces y las estrategias de asignación y escalamiento.
- excepciones: contiene las excepciones personalizadas del proyecto.

Las pruebas unitarias se encuentran en la carpeta de pruebas del proyecto y están organizadas en las clases `MesaServicioTest`, `TecnicoTest`, `EstrategiasTest` y `SolicitudTest`.

4. Construcción del proyecto

Desde la terminal, ubicándose en la carpeta principal del proyecto, ejecutar:

mvn clean package

Este comando compila el proyecto y genera el archivo correspondiente en la carpeta `target`.

5. Ejecución de las pruebas

Para ejecutar todas las pruebas unitarias, utilizar:

mvn clean test

El proyecto cuenta con 16 pruebas unitarias implementadas con JUnit 5.

6. Ejecución del programa

Desde NetBeans:

1. Abrir el proyecto Maven.
2. Ubicar la clase `Main.java`.
3. Ejecutar el archivo para iniciar el programa.
4. Revisar los resultados en la consola.

7. Datos de demostración

El programa principal utiliza datos de ejemplo para mostrar el funcionamiento del sistema:

- Registro de tres usuarios.
- Creación de una solicitud de tipo incidente.
- Asignación de un técnico.
- Escalamiento de la solicitud.
- Registro de la solución y cierre del caso.

Al finalizar, la solicitud queda en estado `CERRADA`, el técnico vuelve a estar disponible y se registran cinco cambios en el historial.

8. Distribución de aportes

El proyecto fue desarrollado de manera individual. La planificación, diseño, implementación, pruebas y documentación fueron realizados por la autora del trabajo.
