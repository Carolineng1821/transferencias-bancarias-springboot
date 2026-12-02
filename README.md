# 🏦 Sistema de Transferencias Bancarias

![Java](https://img.shields.io/badge/Java-8-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.18-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Maven](https://img.shields.io/badge/Maven-3.9.16-red)
![Docker](https://img.shields.io/badge/Docker-Enabled-blue)
![Tests](https://img.shields.io/badge/Tests-55%20Passed-brightgreen)
![Version](https://img.shields.io/badge/Version-v0.5.0-blue)
![Status](https://img.shields.io/badge/Status-En%20desarrollo-yellow)

## 📖 Descripción

Sistema de transferencias bancarias desarrollado con Java y Spring Boot, diseñado para administrar cuentas, realizar transferencias monetarias y procesar operaciones masivas mediante archivos CSV.

El proyecto implementa una arquitectura por capas, aplicando buenas prácticas de desarrollo de software, programación orientada a objetos, seguridad, persistencia de datos, manejo de transacciones y pruebas automatizadas.

Su objetivo es representar escenarios comunes de aplicaciones financieras, garantizando la consistencia de los datos y evitando la duplicidad de operaciones.

Proyecto de portafolio profesional con fines educativos. No realiza operaciones bancarias reales.

---

## 🎯 Objetivos

- Desarrollar una API REST utilizando Spring Boot.
- Implementar operaciones bancarias transaccionales.
- Garantizar la integridad y consistencia de los saldos.
- Prevenir transferencias duplicadas mediante idempotencia.
- Gestionar operaciones concurrentes.
- Implementar autenticación y autorización.
- Procesar transferencias masivas mediante Spring Batch.
- Gestionar excepciones y respuestas HTTP.
- Implementar pruebas unitarias y de integración.
- Incorporar herramientas de calidad de código e integración continua.
- Desarrollar una interfaz web para el consumo de servicios REST.

---

## 🛠️ Tecnologías utilizadas

| Tecnología | Versión | Propósito |
|---|---|---|
| Java | 8 | Lenguaje de programación |
| Spring Boot | 2.7.18 | Framework de desarrollo |
| Spring MVC | 5.3.x | Servicios REST |
| Spring Data JPA | 2.7.x | Acceso a datos |
| Hibernate ORM | 5.6.x | Persistencia de entidades |
| Spring Security | 5.7.x | Autenticación y autorización |
| Spring Batch | 4.3.x | Procesamiento masivo |
| Bean Validation | 2.0 | Validación de datos |
| MySQL | 8.0 | Base de datos relacional |
| Maven | 3.9.16 | Dependencias y construcción |
| Docker | 27.4.0 | Contenedores |
| JUnit | 5 | Pruebas automatizadas |
| Mockito | 4.x | Simulación de dependencias |
| MockMvc | Spring Test | Pruebas HTTP |
| Spring Batch Test | 4.3.x | Pruebas de procesamiento Batch |
| Git | 2.47.1 | Control de versiones |
| GitHub | — | Repositorio remoto |
| Postman | — | Pruebas manuales de API |
| IntelliJ IDEA | 2026.2 | Entorno de desarrollo |

### Tecnologías planificadas

| Tecnología | Propósito |
|---|---|
| Open Cells | Desarrollo frontend |
| Lit | Componentes web reutilizables |
| Web Components | Componentes personalizados |
| JavaScript | Lógica frontend |
| HTML y CSS | Maquetación y diseño |
| Node.js y npm | Entorno y dependencias frontend |
| JaCoCo | Cobertura de pruebas |
| SonarQube | Análisis de calidad de código |
| Jenkins | Integración continua y automatización |

---

## 🏗️ Arquitectura

El sistema utiliza una arquitectura por capas para separar responsabilidades y facilitar el mantenimiento, escalabilidad y ejecución de pruebas.

**Flujo de una petición:**

    Cliente HTTP / Postman
              |
              v
       Spring Security
              |
              v
          Controller
              |
              v
           Service
              |
              v
          Repository
              |
              v
        JPA / Hibernate
              |
              v
            MySQL

### Responsabilidades

| Capa | Responsabilidad |
|---|---|
| Controller | Recibir peticiones HTTP y devolver respuestas. |
| Service | Implementar reglas de negocio. |
| Repository | Gestionar el acceso a datos. |
| Entity | Representar las tablas de la base de datos. |
| DTO | Transportar información entre componentes. |
| Exception | Gestionar errores de la aplicación. |
| Config | Configurar los componentes del sistema. |
| Integration | Gestionar la integración bancaria simulada. |
| Batch | Procesar operaciones masivas. |
| Test | Verificar el comportamiento del sistema. |

---

## 📁 Estructura del proyecto

    transferencias-bancarias-springboot/
    |
    +-- src/
    |   +-- main/
    |   |   +-- java/com/bancaria/
    |   |   |   +-- batch/
    |   |   |   |   +-- config/
    |   |   |   |   +-- controller/
    |   |   |   |   +-- dto/
    |   |   |   |   +-- listener/
    |   |   |   |   +-- processor/
    |   |   |   |   +-- reader/
    |   |   |   |   +-- writer/
    |   |   |   +-- config/
    |   |   |   +-- controller/
    |   |   |   +-- dto/
    |   |   |   +-- entity/
    |   |   |   +-- exception/
    |   |   |   +-- integration/
    |   |   |   +-- repository/
    |   |   |   +-- service/
    |   |   |
    |   |   +-- resources/
    |   |       +-- batch/
    |   |       |   +-- transferencias.csv
    |   |       +-- application.properties
    |   |       +-- application-dev.properties
    |   |
    |   +-- test/
    |       +-- java/com/bancaria/
    |       |   +-- batch/
    |       |   +-- config/
    |       |   +-- integration/
    |       |   +-- service/
    |       +-- resources/
    |           +-- application-test.properties
    |
    +-- pom.xml
    +-- README.md
    +-- .gitignore

---

## ⚙️ Funcionalidades

### Gestión de cuentas bancarias

- Registro de cuentas.
- Consulta de cuentas.
- Consulta individual por identificador.
- Administración de saldos.
- Identificación mediante número de cuenta único.
- Validación de datos de entrada.

### Transferencias bancarias

- Transferencias entre cuentas existentes.
- Validación de cuenta origen y destino.
- Validación de saldo disponible.
- Validación de importes positivos.
- Manejo de cantidades monetarias mediante BigDecimal.
- Actualización transaccional de saldos.
- Registro del historial de transferencias.
- Prevención de operaciones duplicadas.
- Control de concurrencia.
- Recuperación ante conflictos de persistencia.

### Seguridad

- Autenticación HTTP Basic.
- Autorización mediante roles.
- Hash de contraseñas con BCrypt.
- Credenciales configuradas mediante variables de entorno.
- Protección de endpoints.
- Configuración independiente para desarrollo y pruebas.

### Procesamiento masivo

- Lectura de archivos CSV.
- Transformación de registros.
- Validación de datos.
- Procesamiento por chunks.
- Omisión de errores de negocio configurados.
- Recuperación de ejecuciones fallidas.
- Control de lotes procesados.
- Persistencia de metadatos.
- Prevención de transferencias duplicadas.

---

## 🗄️ Modelo de base de datos

### Tabla: cuentas

| Campo | Tipo | Descripción |
|---|---|---|
| id | BIGINT | Identificador primario |
| numero_cuenta | VARCHAR | Número de cuenta único |
| titular | VARCHAR | Titular de la cuenta |
| saldo | DECIMAL | Saldo disponible |

### Tabla: transferencias

| Campo | Tipo | Descripción |
|---|---|---|
| id | BIGINT | Identificador primario |
| cuenta_origen_id | BIGINT | Cuenta emisora |
| cuenta_destino_id | BIGINT | Cuenta receptora |
| importe | DECIMAL | Importe transferido |
| fecha | DATETIME | Fecha de operación |
| estado | VARCHAR | Estado de la transferencia |
| clave_idempotencia | VARCHAR | Identificador único de operación |
| descripcion | VARCHAR | Concepto de transferencia |

### Relaciones

    CUENTAS
    +------------------+
    | PK id            |
    | numero_cuenta    |
    | titular          |
    | saldo            |
    +------------------+
             |
             | 1:N
             |
    TRANSFERENCIAS
    +----------------------+
    | PK id                |
    | FK cuenta_origen_id  |
    | FK cuenta_destino_id |
    | importe              |
    | fecha                |
    | estado               |
    | clave_idempotencia   |
    | descripcion          |
    +----------------------+

Una cuenta puede participar en múltiples transferencias como origen o destino.

### Metadatos de Spring Batch

Spring Batch utiliza tablas adicionales para almacenar información de sus ejecuciones:

- BATCH_JOB_INSTANCE
- BATCH_JOB_EXECUTION
- BATCH_JOB_EXECUTION_PARAMS
- BATCH_JOB_EXECUTION_CONTEXT
- BATCH_JOB_EXECUTION_SEQ
- BATCH_JOB_SEQ
- BATCH_STEP_EXECUTION
- BATCH_STEP_EXECUTION_CONTEXT
- BATCH_STEP_EXECUTION_SEQ

Estas tablas permiten consultar estados, parámetros, estadísticas y puntos de recuperación de los procesos.

---

## 📋 Requisitos previos

Antes de ejecutar el proyecto, instalar:

- Java JDK 8.
- Apache Maven.
- Git.
- Docker Desktop.
- IntelliJ IDEA u otro IDE compatible.
- Postman.

Opcionalmente, instalar MySQL Workbench para administrar la base de datos.

Verificar las herramientas desde una terminal:

    java -version
    mvn -version
    git --version
    docker --version

Maven debe estar configurado para utilizar Java 8.

---

## 🚀 Instalación y configuración

### 1. Clonar el repositorio

    git clone https://github.com/Carolineng1821/transferencias-bancarias-springboot.git

    cd transferencias-bancarias-springboot

### 2. Configurar variables de entorno

Ejemplo para PowerShell:

    $env:DB_PASSWORD = Read-Host "Contraseña MySQL"
    $env:BANK_USER_PASSWORD = Read-Host "Contraseña usuario"
    $env:BANK_ADMIN_PASSWORD = Read-Host "Contraseña administrador"

Utilizar contraseñas propias y no almacenar credenciales reales en el repositorio.

Las variables deberán estar disponibles en la terminal desde la cual se ejecute Maven.

### 3. Crear el contenedor MySQL

Si todavía no existe un contenedor para el proyecto:

    $env:MYSQL_ROOT_PASSWORD = Read-Host "Contraseña root MySQL"

    docker run -d `
        --name transferencias-mysql `
        -p 127.0.0.1:3307:3306 `
        -e "MYSQL_ROOT_PASSWORD=$env:MYSQL_ROOT_PASSWORD" `
        -e "MYSQL_DATABASE=transferencias_bancarias" `
        -e "MYSQL_USER=transferencias_app" `
        -e "MYSQL_PASSWORD=$env:DB_PASSWORD" `
        -v transferencias-mysql-data:/var/lib/mysql `
        mysql:8.0

Verificar que el contenedor esté ejecutándose:

    docker ps

Consultar los registros de MySQL:

    docker logs --tail 30 transferencias-mysql

Si el contenedor ya existe, iniciar con:

    docker start transferencias-mysql

### 4. Crear la base de datos de pruebas

Ingresar a MySQL:

    docker exec -it transferencias-mysql mysql -u root -p

Ejecutar:

    CREATE DATABASE IF NOT EXISTS transferencias_bancarias_test;

    GRANT ALL PRIVILEGES
    ON transferencias_bancarias_test.*
    TO 'transferencias_app'@'%';

    FLUSH PRIVILEGES;

    EXIT;

La base de datos de desarrollo y la de pruebas deben mantenerse separadas.

| Ambiente | Base de datos |
|---|---|
| Desarrollo | transferencias_bancarias |
| Pruebas | transferencias_bancarias_test |

### 5. Compilar el proyecto

    mvn clean compile

### 6. Ejecutar la aplicación

    mvn spring-boot:run "-Dspring-boot.run.profiles=dev"

URL base:

    http://localhost:8081

---

## 🔧 Configuración de ambientes

El proyecto utiliza perfiles de Spring Boot para separar la configuración de desarrollo y pruebas.

### application.properties

Configuración general de la aplicación:

    spring.application.name=transferencias-bancarias
    spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
    spring.jpa.open-in-view=false
    spring.jpa.properties.hibernate.format_sql=true
    server.port=8081
    spring.batch.job.enabled=false
    spring.batch.jdbc.initialize-schema=never

### application-dev.properties

Configuración de desarrollo:

    spring.datasource.url=jdbc:mysql://localhost:3307/transferencias_bancarias
    spring.datasource.username=transferencias_app
    spring.datasource.password=${DB_PASSWORD}

    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true

    spring.batch.jdbc.initialize-schema=always

    server.address=127.0.0.1

    bank.security.user-password=${BANK_USER_PASSWORD}
    bank.security.admin-password=${BANK_ADMIN_PASSWORD}

    bank.integration.scenario=NORMAL

### Perfil test

Características del ambiente de pruebas:

- Base de datos independiente.
- Creación y eliminación automática de tablas de entidades.
- Credenciales de prueba.
- Inicialización de tablas de Spring Batch.
- Ejecución automática de Jobs deshabilitada.
- Puerto HTTP dinámico.

La estrategia create-drop se utiliza exclusivamente en el ambiente de pruebas.

---

## 🌐 API REST

URL base: http://localhost:8081

### Cuentas

| Método | Endpoint | Descripción | Rol |
|---|---|---|---|
| GET | /cuentas | Consultar cuentas | USER / ADMIN |
| GET | /cuentas/{id} | Consultar cuenta | USER / ADMIN |
| POST | /cuentas | Registrar cuenta | ADMIN |

### Transferencias

| Método | Endpoint | Descripción | Rol |
|---|---|---|---|
| GET | /transferencias | Consultar transferencias | USER / ADMIN |
| GET | /transferencias/{id} | Consultar transferencia | USER / ADMIN |
| POST | /transferencias | Realizar transferencia | USER / ADMIN |

### Spring Batch

| Método | Endpoint | Descripción | Rol |
|---|---|---|---|
| POST | /batch/transferencias/ejecutar?lote=LOTE-001 | Ejecutar lote | ADMIN |

---

## 📨 Ejemplos de peticiones

Las peticiones pueden realizarse mediante Postman utilizando Basic Auth.

### Crear una cuenta

POST /cuentas

Content-Type: application/json

    {
        "numeroCuenta": "1000000001",
        "titular": "Cuenta origen",
        "saldo": 5000.00
    }

Respuesta esperada: HTTP 201 Created.

### Crear una segunda cuenta

POST /cuentas

    {
        "numeroCuenta": "1000000002",
        "titular": "Cuenta destino",
        "saldo": 1000.00
    }

Respuesta esperada: HTTP 201 Created.

### Realizar una transferencia

POST /transferencias

    {
        "cuentaOrigenId": 1,
        "cuentaDestinoId": 2,
        "importe": 100.00,
        "claveIdempotencia": "TRF-001",
        "descripcion": "Pago de servicios"
    }

Los identificadores deben corresponder a cuentas existentes.

Respuesta ilustrativa:

    {
        "id": 1,
        "cuentaOrigenId": 1,
        "cuentaDestinoId": 2,
        "importe": 100.00,
        "fecha": "2026-12-02T10:00:00",
        "estado": "PROCESADA",
        "claveIdempotencia": "TRF-001",
        "descripcion": "Pago de servicios"
    }

Respuesta esperada: HTTP 201 Created.

---

## 💰 Reglas de negocio

El sistema aplica las siguientes reglas:

1. Las cuentas origen y destino deben existir.
2. La cuenta origen debe ser diferente de la cuenta destino.
3. El importe debe ser mayor a cero.
4. El importe debe admitir como máximo dos decimales.
5. La cuenta origen debe tener saldo suficiente.
6. La clave de idempotencia es obligatoria.
7. Una clave de idempotencia no puede utilizarse para operaciones diferentes.
8. La operación debe cumplir las validaciones del conector bancario.
9. El débito, el crédito y el registro de la transferencia deben mantener consistencia transaccional.
10. Una transferencia fallida no debe producir modificaciones parciales de saldos.

---

## 🔄 Transacciones y consistencia de datos

Las operaciones bancarias utilizan la anotación @Transactional para mantener la atomicidad de los cambios.

Ejemplo de una transferencia de $200:

| Cuenta | Saldo inicial | Movimiento | Saldo final |
|---|---:|---:|---:|
| Origen | $1,000 | -$200 | $800 |
| Destino | $500 | +$200 | $700 |
| Total | $1,500 | $0 | $1,500 |

Si ocurre un error durante la persistencia de la transferencia, los cambios de la transacción deben revertirse mediante rollback.

### Control de concurrencia

Se utiliza bloqueo pesimista de escritura para proteger los saldos durante operaciones concurrentes.

    LockModeType.PESSIMISTIC_WRITE

Las cuentas se bloquean siguiendo un orden consistente de identificadores para reducir el riesgo de interbloqueos.

---

## 🛡️ Idempotencia

La idempotencia permite repetir una solicitud sin aplicar nuevamente sus efectos financieros.

Cada transferencia contiene una clave única denominada claveIdempotencia.

### Comportamiento

| Escenario | Resultado |
|---|---|
| Primera solicitud | Crea la transferencia — HTTP 201 |
| Misma clave y mismos datos | Recupera la transferencia — HTTP 200 |
| Misma clave con datos diferentes | Rechaza la solicitud — HTTP 409 |

### Mecanismos implementados

- Consulta de operaciones existentes.
- Restricción UNIQUE en la base de datos.
- Comparación de los datos de la solicitud.
- Recuperación ante conflictos de persistencia.
- Coordinación de operaciones concurrentes.
- Prevención de débitos duplicados.

El servicio coordinador permite recuperar una transferencia existente después de que una transacción haya fallado por una colisión de persistencia.

---

## 🔐 Spring Security

El sistema implementa autenticación mediante HTTP Basic y autorización mediante roles.

### Roles

| Operación | USER | ADMIN |
|---|---|---|
| Consultar cuentas | Sí | Sí |
| Crear cuentas | No | Sí |
| Consultar transferencias | Sí | Sí |
| Realizar transferencias | Sí | Sí |
| Ejecutar procesos Batch | No | Sí |

### Usuarios de desarrollo

| Usuario | Rol |
|---|---|
| usuario | USER |
| admin | ADMIN |

Las contraseñas se configuran mediante variables de entorno y se almacenan como hashes BCrypt en el mecanismo de autenticación en memoria.

### Consideraciones de seguridad

La configuración actual está destinada a desarrollo local.

HTTP Basic debe utilizarse sobre HTTPS en ambientes productivos. La gestión persistente de usuarios, autorización por titularidad de cuenta y otras medidas de seguridad de producción quedan fuera del alcance actual.

---

## 🔌 Integración bancaria simulada

El sistema incorpora una capa de integración que permite validar operaciones antes de actualizar los saldos.

La comunicación se abstrae mediante una interfaz, facilitando el desacoplamiento entre la lógica de negocio y la implementación del conector.

### Flujo

    TransferenciaService
             |
             v
      ConectorBancario
         (Interfaz)
             |
             v
    ConectorBancarioSimulado
             |
             v
       Respuesta bancaria

### Escenarios soportados

| Escenario | Comportamiento |
|---|---|
| NORMAL | Evalúa la operación |
| TIMEOUT | Simula tiempo de espera agotado |
| RESPUESTA_INVALIDA | Simula una respuesta incorrecta |
| ERROR_INTEGRACION | Simula un error de comunicación |

El conector simulado también permite rechazar operaciones que superen un límite de $50,000.

Los escenarios, códigos y límites son ficticios y se utilizan exclusivamente para pruebas y aprendizaje.

---

## 📦 Spring Batch

Spring Batch permite procesar múltiples transferencias de manera automatizada mediante archivos CSV.

### Arquitectura Batch

    Archivo CSV
         |
         v
      ItemReader
         |
         v
     ItemProcessor
         |
         v
      ItemWriter
         |
         v
    Servicio coordinador
         |
         v
    Servicio transaccional
         |
         v
        MySQL

### Componentes implementados

| Clase | Responsabilidad |
|---|---|
| BatchConfig | Habilitar la infraestructura Batch |
| TransferenciaBatchConfig | Configurar Job y Step |
| TransferenciaCsv | Representar registros CSV |
| TransferenciaReader | Leer registros |
| TransferenciaProcessor | Transformar y validar |
| TransferenciaWriter | Ejecutar transferencias |
| TransferenciaSkipListener | Registrar errores omitidos |
| TransferenciaBatchController | Exponer la ejecución mediante REST |

### Configuración del proceso

| Parámetro | Valor |
|---|---|
| Job | transferenciaJob |
| Step | transferenciaStep |
| Chunk | 1 registro |
| Límite de omisiones | 10 |
| Formato de entrada | CSV |
| Codificación | UTF-8 |
| Ejecución automática | Deshabilitada |

### Archivo de entrada

Ubicación:

    src/main/resources/batch/transferencias.csv

Contenido:

    cuentaOrigenId,cuentaDestinoId,importe,claveIdempotencia,descripcion
    1,2,100.00,BATCH-001,Pago de servicios
    1,2,50.00,BATCH-002,Pago de internet
    2,1,25.00,BATCH-003,Transferencia personal

El archivo contiene un encabezado y tres registros de ejemplo.

Las cuentas referenciadas deben existir antes de ejecutar el lote.

### Ejecutar un lote

POST /batch/transferencias/ejecutar?lote=LOTE-001

Autenticación: administrador.

Body: ninguno.

Respuesta ilustrativa:

    {
        "ejecucionId": 1,
        "lote": "LOTE-001",
        "job": "transferenciaJob",
        "estado": "COMPLETED",
        "leidos": 3,
        "escritos": 3,
        "omitidos": 0
    }

### Estados de ejecución

| Estado | Descripción |
|---|---|
| STARTING | Preparación del proceso |
| STARTED | Ejecución iniciada |
| COMPLETED | Ejecución completada |
| FAILED | Ejecución fallida |
| STOPPED | Ejecución detenida |

Un Job completado puede contener registros omitidos. Por ello, es necesario revisar también las estadísticas de ejecución.

### Manejo de errores

El proceso está configurado para omitir determinadas excepciones relacionadas con:

- Registros CSV inválidos.
- Errores de validación.
- Cuentas inexistentes.
- Saldo insuficiente.
- Solicitudes inválidas.
- Operaciones bancarias rechazadas.

Los errores técnicos no configurados como omitibles provocan el fallo del Job.

### Recuperación de procesos

Cuando una ejecución falla, Spring Batch conserva información de su estado mediante ExecutionContext y JobRepository.

Esto permite reiniciar una instancia fallida utilizando los mismos parámetros, siempre que su estado permita la recuperación.

El mecanismo de idempotencia protege contra la duplicidad de movimientos durante los reinicios.

### Control transaccional

El procesamiento Batch utiliza chunks de un registro.

El Writer delega las operaciones al servicio coordinador, suspendiendo la transacción externa del chunk para permitir que el servicio bancario gestione sus propios límites transaccionales.

De esta manera, las operaciones bancarias confirmadas pueden conservarse aunque una ejecución posterior del lote falle.

### Idempotencia de lotes

| Escenario | Resultado |
|---|---|
| Ejecutar LOTE-001 por primera vez | Procesa transferencias |
| Repetir LOTE-001 completado | HTTP 409 |
| Ejecutar LOTE-002 con el mismo CSV | Recupera operaciones existentes |
| Reiniciar un lote fallido | Continúa el procesamiento según su estado |

El contador de registros escritos puede incluir transferencias recuperadas mediante idempotencia. No representa necesariamente nuevas operaciones financieras.

---

## ⚠️ Manejo de excepciones

La aplicación centraliza el manejo de errores mediante @RestControllerAdvice.

| Código HTTP | Descripción |
|---|---|
| 200 OK | Operación exitosa |
| 201 Created | Recurso creado |
| 400 Bad Request | Solicitud inválida |
| 401 Unauthorized | Autenticación requerida o incorrecta |
| 403 Forbidden | Permisos insuficientes |
| 404 Not Found | Recurso inexistente |
| 409 Conflict | Conflicto de operación o saldo insuficiente |
| 422 Unprocessable Entity | Operación bancaria rechazada |
| 500 Internal Server Error | Error interno o ejecución Batch fallida |
| 502 Bad Gateway | Error de integración bancaria |
| 504 Gateway Timeout | Tiempo de espera agotado |

Ejemplo de respuesta:

    {
        "status": 409,
        "error": "Conflict",
        "message": "La cuenta de origen no tiene saldo suficiente"
    }

La estructura puede variar según el tipo de error y el componente que lo gestione.

---

## 🧪 Pruebas automatizadas

El proyecto implementa pruebas unitarias, de integración, seguridad, concurrencia y procesamiento Batch.

### Herramientas

- JUnit 5.
- Mockito.
- Spring Boot Test.
- Spring Security Test.
- MockMvc.
- Spring Batch Test.
- MySQL.

### Cobertura funcional

| Componente | Pruebas aprobadas |
|---|---:|
| Transferencias, transacciones e idempotencia | 7 |
| Spring Security | 8 |
| Conector bancario simulado | 10 |
| Integración bancaria | 6 |
| Batch Reader | 1 |
| Batch Processor | 7 |
| Batch Writer | 5 |
| Batch Security | 4 |
| Batch Integration | 7 |
| **Total** | **55** |

### Escenarios verificados

- Creación y procesamiento de transferencias.
- Validación de datos.
- Rollback ante errores de persistencia.
- Restricciones de unicidad.
- Operaciones concurrentes.
- Recuperación de transferencias existentes.
- Autenticación y autorización.
- Rechazos bancarios.
- Fallos de comunicación simulados.
- Lectura y transformación de archivos CSV.
- Ejecución de Jobs.
- Prevención de duplicidad de lotes.
- Omisión de transferencias con saldo insuficiente.
- Omisión de operaciones con cuentas inexistentes.
- Recuperación de ejecuciones Batch fallidas.

### Ejecutar todas las pruebas

    mvn clean test

### Ejecutar pruebas de Spring Batch

    mvn test "-Dtest=TransferenciaReaderTest,TransferenciaProcessorTest,TransferenciaWriterTest,TransferenciaBatchSecurityTest,TransferenciaBatchIntegrationTest"

### Ejecutar pruebas de integración Batch

    mvn test "-Dtest=TransferenciaBatchIntegrationTest"

### Resultado de la última regresión

    Tests run: 55
    Failures: 0
    Errors: 0
    Skipped: 0

    BUILD SUCCESS

    Total time: 51.943 s

Fecha de ejecución: 02 de diciembre de 2026.

### Evolución de pruebas

| Versión | Pruebas aprobadas |
|---|---:|
| v0.3.0 | 7 |
| v0.4.0 | 31 |
| v0.5.0 | 55 |

Las pruebas aprobadas representan escenarios funcionales verificados y no un porcentaje de cobertura de código.

---

## 🔍 Consultas de verificación

Consultar las cuentas:

    SELECT id, numero_cuenta, titular, saldo
    FROM cuentas;

Consultar las transferencias:

    SELECT id, importe, estado, clave_idempotencia
    FROM transferencias;

Consultar ejecuciones Batch:

    SELECT JOB_EXECUTION_ID, STATUS, EXIT_CODE
    FROM BATCH_JOB_EXECUTION;

Consultar estadísticas de procesamiento:

    SELECT
        STEP_EXECUTION_ID,
        STATUS,
        READ_COUNT,
        WRITE_COUNT,
        READ_SKIP_COUNT,
        PROCESS_SKIP_COUNT,
        WRITE_SKIP_COUNT
    FROM BATCH_STEP_EXECUTION;

---

## 📚 Buenas prácticas aplicadas

- Programación orientada a objetos.
- Separación de responsabilidades.
- Arquitectura por capas.
- Inyección de dependencias mediante constructor.
- Uso de interfaces.
- Desacoplamiento de componentes.
- Data Transfer Objects.
- Validación declarativa.
- Manejo centralizado de excepciones.
- Persistencia mediante JPA.
- Transacciones ACID.
- Control de concurrencia.
- Idempotencia.
- Restricciones de integridad.
- Gestión de configuraciones por ambiente.
- Uso de variables de entorno.
- Pruebas unitarias y de integración.
- Control de versiones.
- Versionado incremental.

---

## 📈 Estado del proyecto

### Backend

- [x] Configuración del ambiente de desarrollo.
- [x] Arquitectura del proyecto.
- [x] Configuración MySQL y Docker.
- [x] API REST de cuentas.
- [x] API REST de transferencias.
- [x] Validación de datos.
- [x] Manejo de excepciones.
- [x] Transacciones y rollback.
- [x] Control de concurrencia.
- [x] Idempotencia.
- [x] Spring Security.
- [x] Integración bancaria simulada.
- [x] Spring Batch.
- [x] Pruebas manuales.
- [x] Regresión de 55 pruebas automatizadas.
- [ ] Ampliación de escenarios de pruebas.
- [ ] Medición de cobertura con JaCoCo.

### Frontend

- [ ] Configuración de Open Cells.
- [ ] Arquitectura frontend.
- [ ] Componentes reutilizables.
- [ ] Pantalla de autenticación.
- [ ] Dashboard bancario.
- [ ] Consulta y administración de cuentas.
- [ ] Formulario de transferencias.
- [ ] Confirmación de operaciones.
- [ ] Comprobante de transferencia.
- [ ] Historial de movimientos.
- [ ] Consumo de servicios REST.
- [ ] Manejo de errores.
- [ ] Diseño responsivo.
- [ ] Pruebas frontend.

### Calidad e integración continua

- [ ] Configuración de SonarQube.
- [ ] Análisis de calidad de código.
- [ ] Configuración de Quality Gate.
- [ ] Configuración de Jenkins.
- [ ] Implementación de Jenkinsfile.
- [ ] Automatización de compilación y pruebas.
- [ ] Generación de artefactos.
- [ ] Integración continua Backend y Frontend.
- [ ] Documentación final.

---

## 🏷️ Historial de versiones

| Versión | Descripción | Estado |
|---|---|---|
| v0.1.0 | Configuración inicial y arquitectura | Completado |
| v0.2.0 | API REST de cuentas | Completado |
| v0.3.0 | Transferencias, transacciones e idempotencia | Completado |
| v0.4.0 | Seguridad e integración bancaria simulada | Completado |
| v0.5.0 | Spring Batch y regresión de 55 pruebas | Validado localmente |
| v0.6.0 | Ampliación de pruebas y cobertura | Planificado |
| v0.7.0 | Calidad de código | Planificado |
| v0.8.0 | Integración continua | Planificado |
| v1.0.0 | Sistema Full Stack integrado | Planificado |

---

## 🚧 Próximas mejoras

- Ampliar las pruebas de omisión por errores de lectura y validación Batch.
- Parametrizar el archivo de entrada de los procesos masivos.
- Mejorar el registro y seguimiento de operaciones rechazadas.
- Incorporar medición de cobertura de código.
- Desarrollar la interfaz frontend con Open Cells.
- Integrar componentes web reutilizables.
- Incorporar SonarQube para análisis estático.
- Automatizar la integración continua mediante Jenkins.
- Mejorar la documentación técnica y funcional.

---

## 👩‍💻 Autora

**Carolina Neri**

Desarrolladora de software con enfoque en desarrollo Backend y Full Stack, servicios REST, bases de datos relacionales, integración de sistemas y calidad de software.

- GitHub: https://github.com/Carolineng1821
- LinkedIn: https://www.linkedin.com/in/carolina-neri-497849116

---

## 📌 Información del proyecto

Proyecto desarrollado como parte de un portafolio profesional para demostrar conocimientos prácticos de desarrollo de software y construcción de aplicaciones financieras.

El sistema utiliza datos de ejemplo y servicios simulados. No está diseñado para procesar operaciones financieras reales en producción.

**Versión actual: v0.5.0**

**Pruebas automatizadas aprobadas: 55**

**Estado: En desarrollo.**