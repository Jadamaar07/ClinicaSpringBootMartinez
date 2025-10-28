# Sistema de Gestión de Clínica Martinez 🏥

## Descripción

Sistema de gestión clínica desarrollado con **Spring Boot** y **JPA/Hibernate** que permite administrar información de médicos, pacientes, historias clínicas y tarjetas profesionales.

## Tecnologías Utilizadas

- **Java** (JDK 17+)
- **Spring Boot**
- **Spring Data JPA**
- **Jakarta Persistence API**
- **Base de datos relacional** (MySQL/PostgreSQL/H2)

## Modelo de Datos

El sistema cuenta con 4 entidades principales con sus respectivas relaciones:

### 1. Médico (`Medico.java`)
Gestiona la información de los profesionales de la salud.

**Atributos:**
- `id`: Identificador único (generado automáticamente)
- `documentoIdentidad`: Documento de identidad del médico
- `nombre`: Nombre del médico
- `apellido`: Apellido del médico
- `fechaNacimiento`: Fecha de nacimiento
- `sexo`: Género
- `tieneEspecialidad`: Indica si tiene especialidad médica
- `tipoEspecialidad`: Tipo de especialidad
- `añosExp`: Años de experiencia
- `fechaRegistro`: Fecha de registro en el sistema
- `foto`: URL o referencia a la foto del médico

**Relación:**
- **1:1** con `TarjetaProfesional` (un médico tiene una tarjeta profesional)

### 2. Tarjeta Profesional (`TarjetaProfesional.java`)
Almacena la información de credenciales profesionales del médico.

**Atributos:**
- `id`: Identificador único
- `nombre`: Nombre en la tarjeta
- `apellido`: Apellido en la tarjeta
- `foto`: Foto de la tarjeta
- `documentoIdentidad`: Documento de identidad
- `tipoDocumento`: Tipo de documento
- `firma`: Firma digital
- `titulo`: Título profesional
- `numeroRegistro`: Número de registro profesional
- `fechExpedicion`: Fecha de expedición

**Relación:**
- **1:1** con `Medico` (clave foránea: `fk_medico`)

### 3. Paciente (`Paciente.java`)
Gestiona la información personal de los pacientes.

**Atributos:**
- `id`: Identificador único
- `documentoIdentidad`: Documento de identidad
- `nombre`: Nombre del paciente
- `apellido`: Apellido del paciente
- `fechaNacimiento`: Fecha de nacimiento
- `sexo`: Género
- `estadoCivil`: Estado civil
- `pais`: País de residencia
- `ciudad`: Ciudad de residencia
- `direccion`: Dirección completa
- `celular`: Número de teléfono celular
- `email`: Correo electrónico
- `contactoEmergencia`: Contacto de emergencia

**Relación:**
- **1:1** con `HistoriaClinica` (un paciente tiene una historia clínica)

### 4. Historia Clínica (`HistoriaClinica.java`)
Registra el historial médico y consultas del paciente.

**Atributos:**
- `id`: Identificador único
- `fechaConsulta`: Fecha de la consulta
- `motivoConsulta`: Motivo de la consulta
- `antecedentes`: Antecedentes médicos
- `diagnostico`: Diagnóstico médico
- `tratamiento`: Tratamiento prescrito
- `indicaciones`: Indicaciones médicas
- `signosVitales`: Signos vitales registrados
- `observaciones`: Observaciones adicionales
- `fechaRegistro`: Fecha de registro
- `tipoSangre`: Tipo de sangre del paciente

**Relación:**
- **1:1** con `Paciente` (clave foránea: `fk_paciente`)

## Diagrama de Relaciones

```
Medico (1) ←→ (1) TarjetaProfesional
Paciente (1) ←→ (1) HistoriaClinica
```

## Estructura del Proyecto

```
com.example.ClinicaSpringBootMartinez
└── models/
    ├── Medico.java
    ├── TarjetaProfesional.java
    ├── Paciente.java
    └── HistoriaClinica.java
└──ClinicaSpringBootMartinezApplication(Main)    
```

## Configuración

### Requisitos Previos
- JDK 17 o superior
- Maven o Gradle
- Base de datos (MySQL, PostgreSQL o H2)

### Configuración de Base de Datos

En tu archivo `application.properties` o `application.yml`, configura la conexión:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/clinica_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Instalación

1. Clona el repositorio:
```bash
git clone [url-del-repositorio]
```

2. Navega al directorio del proyecto:
```bash
cd ClinicaSpringBootMartinez
```

3. Compila el proyecto:
```bash
mvn clean install
```

4. Ejecuta la aplicación:
```bash
mvn spring-boot:run
```


## Características del Modelo

✅ Uso de JPA/Hibernate para persistencia
✅ Relaciones 1:1 bidireccionales
✅ Generación automática de IDs
✅ Uso de tipos de datos apropiados (LocalDate para fechas)
✅ Columnas con restricciones de longitud y nullability
✅ Constructores vacíos y con parámetros
✅ Getters y Setters para todos los atributos



---

**Nota:** Este README documenta únicamente la capa de modelo. Se deben agregar las capas de repositorio, servicio y controlador para tener una aplicación completa.