# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/application/LoanService.java` — La pieza p1 (Validación de atributos y persistencia en NoSQL, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/controller/LoanController.java` — La pieza p2 (Exposición de endpoint REST para creación de préstamos, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/application/LoanQueryService.java` — La pieza p3 (Consulta de préstamos aplicando principios BASE, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/controller/LoanUpdateController.java` — La pieza p4 (Exposición de endpoint REST para actualización de préstamos, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/application/LoanDeletionService.java` — La pieza p5 (Eliminación de préstamos considerando disponibilidad y tolerancia a particiones, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/adapter/LoanRepositoryImpl.java` — La pieza p6 (Implementación del adaptador de salida para persistencia en NoSQL, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2

### Brecha de conocimiento
Realiza operaciones básicas en bases de datos NoSQL, como crear, obtener, actualizar y eliminar (CRUD). Aplica las características principales de las bases de datos NoSQL, e identifica el Teorema CAP (Consistencia, Disponibilidad y Tolerancia al Particionado) y el modelo BASE (Básicamente Disponible, Estado Suave, Eventualmente Consistente).

### Reto
- Tema: Domina las Operaciones CRUD y los Principios de CAP y BASE
- Seniority: advanced-l2
- Tipo: practical
- Título: Implementación de Operaciones CRUD en una Base de Datos NoSQL
- Tiempo estimado: 10 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Configuración Inicial y Creación de Préstamos — objetivo: Configurar el entorno de desarrollo y permitir la creación de nuevos préstamos en la base de datos. — entregable (NO resolver): Un servicio REST que permite crear nuevos préstamos con validación de atributos.
- Fase 2: Consulta y Actualización de Préstamos — objetivo: Implementar funcionalidades para consultar y actualizar préstamos existentes en la base de datos. — entregable (NO resolver): Endpoints REST para consultar y actualizar préstamos, aplicando los principios del modelo BASE.
- Fase 3: Eliminación de Préstamos y Consideraciones de Disponibilidad — objetivo: Implementar la funcionalidad para eliminar préstamos y considerar las implicaciones de disponibilidad y tolerancia a particiones según el Teorema CAP. — entregable (NO resolver): Endpoint REST para eliminar préstamos, con un análisis de las implicaciones de disponibilidad y tolerancia a particiones según el Teorema CAP.
- Fase 4: Revisión y Optimización — objetivo: Revisar y optimizar la implementación de las operaciones CRUD, considerando los principios de CAP y BASE. — entregable (NO resolver): Documentación que detalla las áreas de mejora identificadas, las optimizaciones realizadas y las decisiones tomadas considerando los principios de CAP y BASE.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-actuator</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-mongodb</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/domain/model/Loan.java ===
package domain.model;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public record Loan(
    @NotNull(message = "Loan ID cannot be null")
    String id,

    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be positive")
    BigDecimal amount,

    @NotNull(message = "Interest rate cannot be null")
    @PositiveOrZero(message = "Interest rate must be zero or positive")
    BigDecimal interestRate,

    @NotNull(message = "Due date cannot be null")
    @FutureOrPresent(message = "Due date must be in the present or future")
    LocalDate dueDate,

    @NotNull(message = "Status cannot be null")
    LoanStatus status
) {
    public enum LoanStatus {
        PENDING,
        APPROVED,
        REJECTED,
        PAID,
        DEFAULTED
    }

    public Loan {
        Objects.requireNonNull(id, "Loan ID cannot be null");
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(interestRate, "Interest rate cannot be null");
        Objects.requireNonNull(dueDate, "Due date cannot be null");
        Objects.requireNonNull(status, "Status cannot be null");
    }

    public Loan withId(String newId) {
        return new Loan(newId, this.amount, this.interestRate, this.dueDate, this.status);
    }

    public Loan withAmount(BigDecimal newAmount) {
        return new Loan(this.id, newAmount, this.interestRate, this.dueDate, this.status);
    }

    public Loan withInterestRate(BigDecimal newInterestRate) {
        return new Loan(this.id, this.amount, newInterestRate, this.dueDate, this.status);
    }

    public Loan withDueDate(LocalDate newDueDate) {
        return new Loan(this.id, this.amount, this.interestRate, newDueDate, this.status);
    }

    public Loan withStatus(LoanStatus newStatus) {
        return new Loan(this.id, this.amount, this.interestRate, this.dueDate, newStatus);
    }
}

// === ARCHIVO: src/main/java/domain/model/CreateLoanRequest.java ===
package domain.model;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateLoanRequest(
    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be positive")
    BigDecimal amount,

    @NotNull(message = "Interest rate cannot be null")
    @PositiveOrZero(message = "Interest rate must be zero or positive")
    BigDecimal interestRate,

    @NotNull(message = "Due date cannot be null")
    @FutureOrPresent(message = "Due date must be in the present or future")
    LocalDate dueDate
) {
    public Loan toLoan(String id) {
        return new Loan(
            id,
            this.amount,
            this.interestRate,
            this.dueDate,
            Loan.LoanStatus.PENDING
        );
    }
}

// === ARCHIVO: src/main/java/domain/model/UpdateLoanRequest.java ===
package domain.model;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

public record UpdateLoanRequest(
    Optional<@Positive(message = "Amount must be positive") BigDecimal> amount,
    Optional<@PositiveOrZero(message = "Interest rate must be zero or positive") BigDecimal> interestRate,
    Optional<@FutureOrPresent(message = "Due date must be in the present or future") LocalDate> dueDate,
    Optional<Loan.LoanStatus> status
) {
    public Loan applyTo(Loan existingLoan) {
        return new Loan(
            existingLoan.id(),
            amount.orElse(existingLoan.amount()),
            interestRate.orElse(existingLoan.interestRate()),
            dueDate.orElse(existingLoan.dueDate()),
            status.orElse(existingLoan.status())
        );
    }
}

// === ARCHIVO: src/main/java/domain/port/LoanRepository.java ===
package domain.port;

import domain.model.Loan;
import java.util.Optional;

public interface LoanRepository {
    Loan save(Loan loan);
    Optional<Loan> findById(String id);
    void deleteById(String id);
}

// === ARCHIVO: src/main/java/infrastructure/adapter/SpringDataLoanRepository.java ===
package infrastructure.adapter;

import domain.model.Loan;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataLoanRepository extends MongoRepository<Loan, String> {
}

// === ARCHIVO: src/main/java/application/LoanService.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application;

import domain.model.CreateLoanRequest;
import domain.model.Loan;
import domain.model.UpdateLoanRequest;
import domain.port.LoanRepository;
import jakarta.validation.Valid;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class LoanService {

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public Loan createLoan(@Valid CreateLoanRequest request) {
      throw new UnsupportedOperationException("TODO(reto): createLoan");
    }

    public Loan updateLoan(String id, @Valid UpdateLoanRequest request) {
      throw new UnsupportedOperationException("TODO(reto): updateLoan");
    }

    public void deleteLoan(String id) {
      throw new UnsupportedOperationException("TODO(reto): deleteLoan");
    }

    public static class LoanNotFoundException extends RuntimeException {
        public LoanNotFoundException(String message) {
            super(message);
        }
    }
}

// === ARCHIVO: src/main/java/infrastructure/controller/LoanController.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.controller;

import application.LoanService;
import domain.model.CreateLoanRequest;
import domain.model.Loan;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    public ResponseEntity<Loan> createLoan(@Valid @RequestBody CreateLoanRequest request) {
      throw new UnsupportedOperationException("TODO(reto): createLoan");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
      throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
    }
}

// === ARCHIVO: src/main/java/application/LoanQueryService.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application;

import domain.model.Loan;
import domain.port.LoanRepository;
import java.util.List;

public class LoanQueryService {

    private final LoanRepository loanRepository;

    public LoanQueryService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public Loan getLoan(String id) {
      throw new UnsupportedOperationException("TODO(reto): getLoan");
    }

    public List<Loan> getAllLoans() {
      throw new UnsupportedOperationException("TODO(reto): getAllLoans");
    }

    public static class LoanNotFoundException extends RuntimeException {
        public LoanNotFoundException(String message) {
            super(message);
        }
    }
}

// === ARCHIVO: src/main/java/infrastructure/controller/LoanUpdateController.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.controller;

import application.LoanService;
import domain.model.Loan;
import domain.model.UpdateLoanRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loans")
public class LoanUpdateController {

    private final LoanService loanService;

    public LoanUpdateController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Loan> updateLoan(
            @PathVariable String id,
            @Valid @RequestBody UpdateLoanRequest request) {
              throw new UnsupportedOperationException("TODO(reto): PutMapping");
            }

    @ExceptionHandler(LoanService.LoanNotFoundException.class)
    public ResponseEntity<String> handleNotFound(LoanService.LoanNotFoundException e) {
      throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
      throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
    }
}

// === ARCHIVO: src/main/java/application/LoanDeletionService.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application;

import domain.port.LoanRepository;

public class LoanDeletionService {

    private final LoanRepository loanRepository;

    public LoanDeletionService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public void deleteLoan(String id) {
      throw new UnsupportedOperationException("TODO(reto): deleteLoan");
    }

    public static class LoanNotFoundException extends RuntimeException {
        public LoanNotFoundException(String message) {
            super(message);
        }
    }

    public static class AvailabilityException extends RuntimeException {
        public AvailabilityException(String message) {
            super(message);
        }
    }

    public static class PartitionToleranceException extends RuntimeException {
        public PartitionToleranceException(String message) {
            super(message);
        }
    }
}

// === ARCHIVO: src/main/java/infrastructure/adapter/LoanRepositoryImpl.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.adapter;

import domain.model.Loan;
import domain.port.LoanRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class LoanRepositoryImpl implements LoanRepository {

    private final SpringDataLoanRepository springDataLoanRepository;

    public LoanRepositoryImpl(SpringDataLoanRepository springDataLoanRepository) {
        this.springDataLoanRepository = springDataLoanRepository;
    }

    @Override
    public Loan save(Loan loan) {
      throw new UnsupportedOperationException("TODO(reto): save");
    }

    @Override
    public Optional<Loan> findById(String id) {
      throw new UnsupportedOperationException("TODO(reto): findById");
    }

    @Override
    public void deleteById(String id) {
      throw new UnsupportedOperationException("TODO(reto): deleteById");
    }

    public List<Loan> findAll() {
      throw new UnsupportedOperationException("TODO(reto): findAll");
    }
}

// === ARCHIVO: src/main/java/resources/application.yml ===
spring:
  application:
    name: reto
  data:
    mongodb:
      host: localhost
      port: 27017
      database: loans_db
      auto-index-creation: true

server:
  port: 8080

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: always

logging:
  level:
    root: INFO
    application: DEBUG
    org.springframework.data.mongodb: DEBUG
    org.springframework.web: DEBUG
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} - %msg%n"
    file: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"

// === ARCHIVO: src/main/java/Application.java ===
package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.example", "application", "domain", "infrastructure"})
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
```
