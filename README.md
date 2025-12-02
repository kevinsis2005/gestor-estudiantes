# Sistema de Gestión de Estudiantes – Consola en Java

Este proyecto es un sistema desarrollado en **Java 21**, diseñado para registrar, listar y filtrar estudiantes según su tipo de curso (**Presencial** o **En Línea**).  
El sistema utiliza **MySQL** como base de datos y se conecta mediante el driver **MySQL Connector/J 9.4.0** ubicado en la carpeta `lib/`.

Se aplican conceptos de programación orientada a objetos como herencia, polimorfismo, sobrecarga de métodos y comunicación con base de datos mediante JDBC.

---

## Características Principales

### Registro de Estudiantes
Permite registrar estudiantes en dos modalidades:

- **Estudiante Presencial**
    - Aula
    - Costo adicional presencial

- **Estudiante En Línea**
    - Plataforma
    - Costo de descuento online

Ambos tipos heredan de la clase base `Estudiante`.

### Listado Completo
Muestra todos los estudiantes almacenados en la base de datos, mostrando sus atributos generales y específicos.

### Búsqueda por Tipo de Curso
Permite filtrar estudiantes por:
- Presenciales
- En línea

### Conexión a MySQL
El sistema lee los datos de conexión desde: resources/db.properties

y utiliza el driver JDBC: lib/mysql-connector-j-9.4.0.jar 

---

## Requisitos

- Java 21
- MySQL 8.0+
- MySQL Connector/J 9.4.0
- IDE (NetBeans, IntelliJ, Eclipse u otro)

---

## Instalación y Ejecución

### 1. Descargar el repositorio
Clona o descarga este repositorio en tu computadora y abre la carpeta del proyecto.

### 2. Importar la base de datos
El archivo SQL se encuentra en:  
`anexos/sql/estudiantes_db_estudiantes.sql`

Pasos mediante MySQL Workbench:
1. Abrir MySQL Workbench.
2. Conectarse al servidor.
3. Ir a *Server → Data Import*.
4. Selecciona la opción para importar un archivo SQL.
5. Cargar: anexos/sql/estudiantes_db_estudiantes.sql
6. Ejecutar la importación.

### 3. Configurar el archivo `db.properties`
En `resources/db.properties` deben configurarse los parámetros:
db.url=jdbc:mysql://localhost:3306/estudiantes_db?useSSL=false&serverTimezone=UTC
db.user=TU_USUARIO
db.password=TU_CONTRASEÑA

### 4. Configurar el driver MySQL Connector/J
El archivo necesario para la conexión con MySQL ya está incluido en este proyecto:
lib/mysql-connector-j-9.4.0.jar

Este archivo debe ser agregado como librería dentro del IDE para que el sistema pueda conectarse correctamente a la base de datos.

### 5. Ejecutar el sistema
Ejecuta la clase **Main.java** desde tu IDE.

---
### Menú Principal
![Menú](anexos/imagenes/menu.png)  
Pantalla inicial donde se muestran las opciones disponibles.

### Registro de Estudiante
![Registro](anexos/imagenes/registro.png)  
Proceso donde se ingresa la información necesaria para registrar a un estudiante presidencial o en línea.

### Listado Completo
![Listado](anexos/imagenes/listar.png)  
Muestra todos los estudiantes guardados en la base de datos.

### Búsqueda por Tipo
![Listado por tipo](anexos/imagenes/listar_tipo.png)  
Permite consultar solo estudiantes presenciales o solo estudiantes en línea.

### Salida
![Salir](anexos/imagenes/salir.png)  
Pantalla mostrada al finalizar el sistema.

---
## Diagramas del Proyecto

Los diagramas se encuentran en:  
`anexos/diagramas/Diagramas.pdf`

Incluye:
- Diagrama de clases
- Diagrama de caso de uso  

---
## Funcionamiento General

1. El usuario inicia en un menú principal con las opciones disponibles.
2. Para registrar estudiantes, se solicitan los datos generales y los específicos según el tipo.
3. La información ingresada se envía a la base de datos mediante la clase `EstudianteDB`.
4. Al listar o buscar, el sistema consulta MySQL y muestra los estudiantes correspondientes en consola.
5. El sistema continúa ejecutándose hasta que se elige la opción de salir.
