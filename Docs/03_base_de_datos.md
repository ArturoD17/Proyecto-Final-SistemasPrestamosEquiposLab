# Base de Datos

La base de datos del sistema fue diseñada para gestionar la información relacionada con usuarios, equipos, préstamos, incidencias y penalizaciones.

El diseño incluye las tablas necesarias para mantener el control del inventario y el historial de uso de los equipos dentro del laboratorio.

El modelo de base de datos fue desarrollado inicialmente mediante drawDB y posteriormente preparado para su implementación en SQL Server.

Para consultar el documento completo del diseño de la base de datos, acceda al siguiente enlace:


Documentación relacionada con el diseño y estructura de la base de datos del sistema.

🔗- [Diagrama de Base de Datos]: 

https://www.drawdb.app/editor?shareId=3f8cf12c2808b85c1f9e8e6d94c4a948

🔗- [Documentación del Modelo Relacional]:

https://docs.google.com/document/d/14fkbVBmvaRXhKFuH10gMk8iaCb_gDXLrojR0EiIcGos/edit?usp=sharing


#  Firestore (Firebase)

En Cloud Firestore, un documento es la unidad básica donde se almacenan los datos dentro de una colección. Cada documento contiene campos en formato clave-valor y representa un registro específico dentro de la base de datos.

En este caso, el enlace apunta a un documento dentro de la colección equipos, identificado por el ID:

4ea19c89-b1bf-4c49-88bc-012390162720

Este ID es generado automáticamente por Firebase o por la aplicación para identificar de forma única cada equipo registrado.

 Firestore es una base de datos NoSQL donde los datos se organizan en colecciones → documentos, y no en tablas como en bases de datos tradicionales.

🔗- [Link - DB de SPEL en firebase]:

https://console.firebase.google.com/u/1/project/prestamos-equipos-d9fe7/firestore/databases/-default-/data/~2Fequipos~2F4ea19c89-b1bf-4c49-88bc-012390162720