# 📜️ Proyecto Final de Tecnicatura

## 📌 Descripción General

Este proyecto corresponde a la unidad curricular Proyecto Final de Tecnicatura 2025 de la UTEC. Su objetivo es diseñar una interfaz web que combine diseño centrado en las
personas y una implementación frontend profesional, para la Asociacion de Sordos del Uruguay. Se deben articular todos los aprendizajes obtenidos durante los cuatro primeros semestres de la
carrera.
Se parte del backend desarrollado en el proyecto anterior, asi como el uso de la misma base de datos.

## 👥 Equipo de Desarrollo

* Genaro Delgado
* Milagros Villanueva
* Matías Fernández
* Victoria Rey
* Sebastián Barboza

## 🛠️ Tecnologías Utilizadas en Backend

* Java 21
* Spring Boot 3
* Spring Security (JWT)
* PostgreSQL
* JPA / Hibernate
* Swagger / OpenAPI
* JUnit y Mockito (Testing)
* Docker (para despliegue local)
* GitLab y GitFlow (control de versiones)

## 🏠 Arquitectura del Sistema a nivel backend

La arquitectura está organizada en capas separadas para garantizar el mantenimiento y la escalabilidad del sistema:
**Controller**: Expone los endpoints REST.  
**Service**: Contiene la lógica de negocio.  
**Repository**: Acceso a datos mediante Spring Data JPA.  
**Model**: Define las entidades del sistema.  
**DTOs**: Facilitan la transferencia de datos entre capas.  
**Mapper**: Mapea entidades a DTOs y viceversa.  
**Security**: Autenticación y autorización con JWT.  
**Config**: Configuracion de Swagger y auditoria.  
**Auditoría**: Registro de operaciones sensibles.  
**Health**: Metricas del sistema.  
**Reportes**: Generación de archivos XLSX para actividades, pagos, auditorías y espacios.  
**Enums, Exceptions, Filters**: Reutilizables para validaciones, enums de dominios y filtros dinámicos.  
**Tests**: Pruebas unitarias para cada clase service.  
**Resources**: archivos de configuracion de propiedades.

## 📜 Conexión a la Base de Datos PostgreSQL

### 🔗 Instalación de PostgreSQL
Para instalar PostgreSQL, se recomienda acceder al sitio oficial donde se encuentran los instaladores y guías para cada sistema operativo:  
👉 https://www.postgresql.org/download/

### ✅ Configuración de la base en el Proyecto backend
Agregar la dependencia en pom.xml:  
`  
<dependency>  
<groupId>org.postgresql</groupId>  
<artifactId>postgresql</artifactId>  
<version>42.7.1</version>  
</dependency>  
`
### Configurar la conexión en application.properties:
#### Base de datos
`spring.datasource.url=jdbc:postgresql://localhost:5432/ProyectoS3  
spring.datasource.username=postgres  
spring.datasource.password=123456`
#### JPA
`spring.jpa.hibernate.ddl-auto=validate  
spring.jpa.show-sql=true  
spring.jpa.properties.hibernate.format_sql=true`
**Aclaracion:** la propiedad de hibernate .ddl-auto toma el valor `validate`, para como su nombre lo indica, validar con la estructura de tablas creadas en la base.

## 🔗 Relación entre Entidades (Modelo de Datos)
La base de datos del sistema está compuesta por 22 tablas, diseñadas conforme a los principios de normalización y modeladas a partir del diagrama MER dado por los docentes.

### Estructura y Relaciones Principales:

**Ubicación Geográfica**
paises (1) → departamentos (N)
departamentos (1) → ciudades (N)

Estas tablas forman una jerarquía de ubicación con relaciones 1:N encadenadas.

**Usuarios y Perfiles**
Cada usuario está vinculado a una ciudad (N:1) y a un perfil (N:1).
Puede tener múltiples telefonos, pagos, reservas e inscripciones (1:N).
Tiene una relación 1:1 opcional con socios y aux_administrativos.

**Socios**
Cada socio está asociado a un usuario (1:1).
Puede estar vinculado opcionalmente a una subcomisión (N:1).

**Perfiles y Funcionalidades**
Existe una relación N:M entre perfiles y funcionalidades, modelada a través de la tabla intermedia acceso_funcionalidades.

**Espacios**
Un espacio puede ser utilizado por muchas actividades y reservas (1:N).

**Actividades**
Cada actividad está asociada a:
Un espacio (N:1)
Un tipo_actividad (N:1)
Un aux_administrativo (N:1)
Además, los usuarios se inscriben mediante la tabla inscripcion_actividades (relación N:M entre usuarios y actividades).

**Pagos**
Un pago siempre pertenece a un usuario (N:1).
Opcionalmente puede estar vinculado a:
Una actividad (0..1)
Una reserva (0..1)
Esto permite registrar pagos por cuota, actividad o reserva.

**Reservas de Espacios**
Las reservas están vinculadas a un usuario (N:1) y un espacio (N:1).
Se calculan automáticamente fechas de vencimiento y saldos usando columnas generadas (fec_vto_sena, sdo_pendiente).

**Auditoría**
La tabla aud_usuarios registra cambios sobre entidades sensibles.
Guarda el usuario que ejecutó la acción, la operación realizada, la fecha/hora y el terminal.

A continuación se incluye el enlace al diagrama MER utilizado:
[(https://drive.google.com/file/d/1fEOPRmmXu8BrDYhFzNbKPqewkPjJnLsu/view?usp=drive_link)]

## 🧹 Optimizaciones de la Base de Datos
Durante el desarrollo se realizaron varias mejoras estructurales:
* Se agregó el campo cuota a la tabla socios.
* Se ajustaron los tipos de datos de los identificadores (id) a bigint, compatibles con Long en Java.
* Se modificaron restricciones como el unique en cat_socio para permitir que varios socios pertenezcan a la misma categoría.
* Se insertaron valores iniciales en ciudades, departamentos y paises para usar con la entidad usuario.
* Se adaptaron los campos de estado (inactivo, activo) a valores booleanos en varias tablas.
* Se permitio la insercion de datos null en algunos campos, como por ejemplo en subcomision para crear un socio.

## 🐳 Despliegue con Docker
Para facilitar la ejecución del proyecto, se utilizó Docker para contenerizar el backend y la base de datos PostgreSQL. El despliegue se gestiona a través de Docker Compose.

### 🔗 Instalación de Docker
Docker debe instalarse desde su sitio oficial, donde se detallan los pasos según el sistema operativo:👉 https://www.docker.com/products/docker-desktop/

### ⚙️ Archivos clave utilizados
**Dockerfile**: Define cómo construir la imagen de la app Java (Spring Boot).
**docker-compose.yml**: Define los servicios, redes y volúmenes utilizados.
**application-docker.properties**: Archivo de configuración de Spring para la conexión con PostgreSQL en Docker.

### 🧪 Pasos para desplegar
* Clonar el repositorio desde GitLab:
  `git clone <url-del-repo>  
  cd <carpeta-del-proyecto>`
* Construir la imagen del backend:
  `docker build -t asur-backend`
* Iniciar los contenedores con Docker Compose:
  `docker-compose up -d`
* Verificar que ambos servicios están corriendo:
  `docker ps`
* Acceder a la API en el navegador:
  http://localhost:8080/swagger-ui/index.html

## 📝 Consideraciones adicionales
* El contenedor de PostgreSQL se inicia automáticamente con la base de datos y credenciales definidas en docker-compose.yml.
* Los datos de la base se cargan desde un script SQL (ProyectoS3Plain.sql) ubicado en la carpeta initdb/, el cual es ejecutado automáticamente por el contenedor al iniciar.
* Spring Boot utiliza el archivo application-docker.properties para conectarse a PostgreSQL dentro del contenedor.

## 🧹 Limpieza del entorno Docker

Antes de desplegar, se puede limpiar el entorno para evitar conflictos con contenedores o datos anteriores:

### ⚠️ Elimina TODO lo que no esté en uso en Docker (incluye imágenes, redes y volúmenes)
docker system prune --volumes --all

### Limpia completamente los contenedores, imágenes y volúmenes del proyecto actual
docker compose down --volumes --rmi all --remove-orphans

⚠️ Advertencia: estos comandos eliminarán los volúmenes de base de datos, por lo tanto también los datos persistidos.


### 🧱 Estructura de carpetas del proyecto backend
```text  
src  
├── main  
│   ├── java  
│   │   └── manosunidasuy.proyectoasurs3  
│   │       ├── config  
│   │       │   ├── AuditoriaAspect.java  
│   │       │   └── SwaggerConfig.java  
│   │       ├── controller  
│   │       │   ├── ActividadController.java  
│   │       │   ├── AuditoriaController.java  
│   │       │   ├── AuthController.java  
│   │       │   ├── EspacioController.java  
│   │       │   ├── FuncionalidadController.java  
│   │       │   ├── PagoController.java  
│   │       │   ├── PerfilController.java  
│   │       │   ├── ReportesController.java  
│   │       │   ├── ReservaEspacioController.java  
│   │       │   ├── TelefonoController.java  
│   │       │   ├── TipoActividadController.java  
│   │       │   └── UsuarioController.java  
│   │       ├── dto  
│   │       │   ├── actividad  
│   │       │   │   ├── ActividadEstadoResponse.java  
│   │       │   │   ├── ActividadRequestDTO.java  
│   │       │   │   ├── ActividadRequestUpdate.java  
│   │       │   │   ├── ActividadResponseDTO.java  
│   │       │   │   └── ActividadResponseUpdate.java  
│   │       │   ├── auth  
│   │       │   │   ├── AuthRequest.java  
│   │       │   │   └── AuthResponse.java  
│   │       │   ├── espacio  
│   │       │   │   ├── EspacioRequestDTO.java  
│   │       │   │   ├── EspacioResponseDTO.java  
│   │       │   │   └── EspacioUpdateRequestDTO.java  
│   │       │   ├── funcionalidad  
│   │       │   │   ├── FuncionalidadRequestDTO.java  
│   │       │   │   └── FuncionalidadResponseDTO.java  
│   │       │   ├── pago  
│   │       │   │   ├── PagoRequestDTO.java  
│   │       │   │   └── PagoResponseDTO.java  
│   │       │   ├── perfil  
│   │       │   │   ├── PerfilEstadoResponse.java  
│   │       │   │   ├── PerfilRequestDTO.java  
│   │       │   │   └── PerfilResponseDTO.java  
│   │       │   ├── reservaespacio  
│   │       │   │   ├── ReservaEspacioRequestDTO.java  
│   │       │   │   ├── ReservaEspacioResponseDTO.java  
│   │       │   │   └── ReservaEstadoResponse.java  
│   │       │   ├── telefono  
│   │       │   │   ├── TelefonoRequestDTO.java  
│   │       │   │   └── TelefonoResponseDTO.java  
│   │       │   ├── tipoActividad  
│   │       │   │   ├── TipoActEstadoResponse.java  
│   │       │   │   ├── TipoActividadRequestDTO.java  
│   │       │   │   ├── TipoActividadRequestDelete.java  
│   │       │   │   ├── TipoActividadResponseDTO.java  
│   │       │   │   └── TipoActividadResponseDelete.java  
│   │       │   └── usuario  
│   │       │       ├── UsuarioEstadoResponse.java  
│   │       │       ├── UsuarioRequestDTO.java  
│   │       │       ├── UsuarioRequestUpdate.java  
│   │       │       ├── UsuarioResponseDTO.java  
│   │       │       └── UsuarioResponseUpdate.java  
│   │       ├── enums  
│   │       │   ├── TipoCobro.java  
│   │       │   ├── TipoDocumento.java  
│   │       │   ├── TipoTelefono.java  
│   │       │   └── TipoUsuario.java  
│   │       ├── exceptions  
│   │       │   ├── AutorizacionException.java  
│   │       │   ├── CampoNuloException.java  
│   │       │   ├── CorreoYaExistenteException.java  
│   │       │   ├── DigitoVerificadorException.java  
│   │       │   ├── DocumentoYaExistenteException.java  
│   │       │   ├── FormatoPasswordException.java  
│   │       │   ├── IdEspacioNoExistenteException.java  
│   │       │   ├── IdPerfilNoExistenteException.java  
│   │       │   ├── IdTipoActNoExistenteException.java  
│   │       │   └── IdUsuarioNoExistenteException.java  
│   │       ├── filters  
│   │       │   ├── ActividadRepositoryCustom.java  
│   │       │   ├── AudUsuarioRepositoryCustom.java  
│   │       │   ├── EspacioRepositoryCustom.java  
│   │       │   └── ReservaEspacioRepositoryCustom.java  
│   │       ├── health  
│   │       │   ├── AppInfoContributor.java  
│   │       │   └── UsuarioServiceHealthIndicator.java  
│   │       ├── mapper  
│   │       │   ├── ActividadMapper.java  
│   │       │   ├── EspacioMapper.java  
│   │       │   ├── FuncionalidadMapper.java  
│   │       │   ├── PagoMapper.java  
│   │       │   ├── PerfilMapper.java  
│   │       │   ├── ReservaEspacioMapper.java  
│   │       │   ├── TelefonoMapper.java  
│   │       │   ├── TipoActividadMapper.java  
│   │       │   └── UsuarioMapper.java  
│   │       ├── model  
│   │       │   ├── Actividad.java  
│   │       │   ├── AudUsuario.java  
│   │       │   ├── AuxAdmin.java  
│   │       │   ├── Espacio.java  
│   │       │   ├── Funcionalidad.java  
│   │       │   ├── Pago.java  
│   │       │   ├── Perfil.java  
│   │       │   ├── Reserva.java  
│   │       │   ├── ReservaEspacio.java  
│   │       │   ├── Socio.java  
│   │       │   ├── Subcomision.java  
│   │       │   ├── Telefono.java  
│   │       │   ├── TipoActividad.java  
│   │       │   └── Usuario.java  
│   │       ├── repository  
│   │       │   ├── ActividadRepository.java  
│   │       │   ├── AudUsuarioRepository.java  
│   │       │   ├── AuxAdministrativoRepository.java  
│   │       │   ├── EspacioRepository.java  
│   │       │   ├── FuncionalidadRepository.java  
│   │       │   ├── PagoRepository.java  
│   │       │   ├── PerfilRepository.java  
│   │       │   ├── ReservaEspacioRepository.java  
│   │       │   ├── TelefonoRepository.java  
│   │       │   ├── TipoActividadRepository.java  
│   │       │   └── UsuarioRepository.java  
│   │       ├── security  
│   │       │   ├── SecurityConfig.java  
│   │       │   └── jwt  
│   │       │       ├── CustomUserDetails.java  
│   │       │       ├── CustomUsuarioDetailsService.java  
│   │       │       ├── JwtRequestFilter.java  
│   │       │       └── JwtTokenUtil.java  
│   │       ├── service  
│   │       │   ├── ActividadService.java  
│   │       │   ├── AuditoriaService.java  
│   │       │   ├── AuxAdministrativoService.java  
│   │       │   ├── EspacioService.java  
│   │       │   ├── FuncionalidadService.java  
│   │       │   ├── PagoService.java  
│   │       │   ├── PerfilService.java  
│   │       │   ├── ReportesService.java  
│   │       │   ├── ReservaEspacioService.java  
│   │       │   ├── TelefonoService.java  
│   │       │   ├── TipoActividadService.java  
│   │       │   └── UsuarioService.java  
│   │       ├── utils  
│   │       │   ├── ErrorResponse.java  
│   │       │   └── TerminalUtils.java  
│   │       └── validaciones  
│   │           ├── CedulaValidador.java  
│   │           ├── EspacioValidar.java  
│   │           ├── ReservaEspacioValidador.java  
│   │           ├── ValidarCampos.java  
│   │           ├── ValidarFormatoPassword.java  
│   │           └── ValidarPassword.java  
│   └── resources  
│       ├── application.properties  
│       ├── application-docker.properties  
│       ├── application-local.properties  
│       └── initdb  
│           └── ProyectoS3Plain.sql
├── test  
│   └── java  
│       └── manosunidasuy.proyectoasurs3  
│           ├── ActividadServiceTest.java  
│           ├── AuditoriasTest.java  
│           ├── AuxAdministrativoServiceTest.java  
│           ├── EspacioServiceTest.java  
│           ├── FuncionalidadServiceTest.java  
│           ├── JwtTokenUtilTest.java  
│           ├── LoginTest.java  
│           ├── PagoServiceTest.java  
│           ├── PerfilServiceTest.java  
│           ├── ReportesServiceTest.java1  
│           ├── ReservaEspacioServiceTest.java  
│           ├── TelefonoServiceTest.java  
│           ├── TipoActividadServiceTest.java  
│           └── UsuarioServiceTest.java
├── docker-compose.yml  
├── Dockerfile  
├── pom.xml  
└── README.md  
```

## 📑 Entrega 1 

### 🎨 Prototipo de Baja Fidelidad
El prototipo inicial fue diseñado en Figma, e incluye pantallas de inicio, login, y pantallas para las distintas funcionalidades de los modulos Actividades, Espacios, Perfiles, Auditoria, Funcionalidades, y Usuarios.  
👉 Enlace al prototipo en Figma: [Ver prototipo](https://www.figma.com/design/WGLfg8KU6PQZZAvKne6Lwa/prototipo-manos-unidas-TI?node-id=0-1&p=f&t=DsH56ljeu0B8haXd-0)

**Usuario objetivo:**  
El sistema está dirigido a personas socias de ASUR, asi como no socios y personal administrativo. 

### 🖥️ Backend Base
Repositorio GitLab: [Proyecto Backend ASUR](https://git.utec.edu.uy/manos-unidas-uy/proyecto-asur-s3.git)

### 🚀 Instrucciones básicas para levantar el Backend

1. **Clonar el repositorio**
   ```bash
   git clone <url-del-repo>
   cd <carpeta-del-proyecto>
2. Configurar la base de datos

  Asegurarse de tener PostgreSQL en ejecución (local o en Docker).
  Editar el archivo src/main/resources/application.properties con el usuario, contraseña y nombre de la base de datos.

3. Ejecutar el proyecto
  
4. Acceder a la API
  👉 http://localhost:8080/swagger-ui/index.html