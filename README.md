# Sistema de Control de Comedor Universitario

Proyecto final desarrollado en **Java** utilizando **NeoDatis ODB** como base de datos orientada a objetos (BDOO) y **JUnit 5** para pruebas unitarias, bajo el patrón de arquitectura **DAO**.

## Tecnologías utilizadas
- **Lenguaje:** Java (SE-25)
- **IDE:** Eclipse IDE
- **Base de datos OODBMS:** NeoDatis ODB (`v1.9.30.689`)
- **Pruebas unitarias:** JUnit 5
- **Control de versiones:** Git / GitHub

## Arquitectura del proyecto
```text
ComedorUniversitario/
├── lib/
│   └── neodatis-odb-1.9.30.689.jar
└── src/
    ├── modelo/
    │   ├── Estudiante.java
    │   ├── Menu.java
    │   └── Ticket.java
    ├── dao/
    │   └── ComedorDAO.java
    ├── main/
    │   └── Main.java
    └── test/
        └── ComedorTest.java
 ```

 ## Funcionalidades principales
- **Gestión de Estudiantes:** Registro (validando códigos duplicados) y consulta.
- **Gestión de Menús:** Registro, listado y control automático de stock disponible.
- **Emisión de Tickets:** Generación automática validando existencia del estudiante y disponibilidad de menú.
- **Persistencia:** Almacenamiento de objetos directamente en `comedor.neodatis`.

## Pruebas Unitarias (JUnit 5)
El proyecto incluye la suite de pruebas `ComedorTest.java` con **3/3 pruebas aprobadas (`0 Errors`, `0 Failures`)**:
- Validación de no duplicidad de estudiantes.
- Reducción correcta de stock de un menú.
- Manejo de error al emitir ticket para un estudiante inexistente.

## Cómo ejecutar el proyecto
1. Clonar o descargar este repositorio.
2. Importar el proyecto en **Eclipse IDE** (`File → Import → Existing Projects into Workspace`).
3. Verificar que `lib/neodatis-odb-1.9.30.689.jar` y **JUnit 5** estén en el *Build Path*.
4. Ejecutar `src/main/Main.java` como **Java Application**.
5. Para correr las pruebas, ejecutar `src/test/ComedorTest.java` con **Run As → JUnit Test**.
