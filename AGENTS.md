# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Implementación de Operaciones CRUD en una Base de Datos NoSQL**.

| | |
|---|---|
| Tema | Domina las Operaciones CRUD y los Principios de CAP y BASE |
| Nivel | advanced-l2 |
| Chapter | Backend |
| Especialidad | Java |
| Stack | Java / Spring Boot 3.5 |
| Patron arquitectonico | hexagonal/clean |
| Tiempo estimado | 10 horas |

## Receta del stack

Esqueleto obligatorio:

- `pom.xml en la raiz`
- `clase con @SpringBootApplication`
- `application.yml en src/main/resources`
- `capa de dominio con entidades y puertos`
- `capa de aplicacion con casos de uso`
- `capa de infraestructura con adaptadores y @RestController`

Trampas conocidas:

- TODA `<version>` del pom va con tres segmentos: la del parent (ej. `3.5.6`) y la de cada dependencia que la lleve (ej. Resilience4j `2.2.0`). `3.4` y `2.0` no existen como artefacto y el build muere resolviendo dependencias.
- Las dependencias que el parent POM gestiona van SIN `<version>`: `spring-boot-starter-web`, `-data-jpa`, `-validation`, `-test`, etc.
- Resilience4j publica un artefacto por linea de Spring Boot. Con Spring Boot 3 va `resilience4j-spring-boot3` con version de tres segmentos (ej. `2.2.0`, no `2.0`). `resilience4j-spring-boot2` es de Spring Boot 2 y rompe el arranque.
- Si usas anotaciones de validacion (`@NotNull`, `@Size`, `@Positive`) declara `spring-boot-starter-validation`: el starter web no las trae.
- El `spring-boot-maven-plugin` tiene que estar en `<build><plugins>` o no se empaqueta ejecutable.
- Spring Boot 3 usa `jakarta.*`, nunca `javax.*`.
- Cada archivo empieza con su `package` y con un `import` por cada clase del proyecto que viva en otro paquete. Usar `PaymentService` desde `infrastructure` sin `import com.x.application.PaymentService` no compila.

Dependencias:

- org.springframework.boot:spring-boot-starter-web
- org.springframework.boot:spring-boot-starter-test
- org.projectlombok:lombok
- org.springframework.boot:spring-boot-starter-actuator
- org.springframework.boot:spring-boot-starter-data-mongodb
- org.springframework.boot:spring-boot-starter-validation

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` y mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 1 — Configuración Inicial y Creación de Préstamos**: Un servicio REST que permite crear nuevos préstamos con validación de atributos.
- **Fase 2 — Consulta y Actualización de Préstamos**: Endpoints REST para consultar y actualizar préstamos, aplicando los principios del modelo BASE.
- **Fase 3 — Eliminación de Préstamos y Consideraciones de Disponibilidad**: Endpoint REST para eliminar préstamos, con un análisis de las implicaciones de disponibilidad y tolerancia a particiones según el Teorema CAP.
- **Fase 4 — Revisión y Optimización**: Documentación que detalla las áreas de mejora identificadas, las optimizaciones realizadas y las decisiones tomadas considerando los principios de CAP y BASE.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Superficie de practica (NO completes)

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs. No toques la logica que el reto pide completar.

- [ ] `src/main/java/application/LoanService.java` — La pieza p1 (Validación de atributos y persistencia en NoSQL, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/infrastructure/controller/LoanController.java` — La pieza p2 (Exposición de endpoint REST para creación de préstamos, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/application/LoanQueryService.java` — La pieza p3 (Consulta de préstamos aplicando principios BASE, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/infrastructure/controller/LoanUpdateController.java` — La pieza p4 (Exposición de endpoint REST para actualización de préstamos, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/application/LoanDeletionService.java` — La pieza p5 (Eliminación de préstamos considerando disponibilidad y tolerancia a particiones, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/infrastructure/adapter/LoanRepositoryImpl.java` — La pieza p6 (Implementación del adaptador de salida para persistencia en NoSQL, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Configuración Inicial y Creación de Préstamos | Validación de atributos y persistencia en NoSQL | `src/main/java/application/LoanService.java:LoanService` | El servicio REST permite crear préstamos con validación de atributos.; Los préstamos creados persisten en la base de datos NoSQL. | — | — |
| f1 — Configuración Inicial y Creación de Préstamos | Exposición de endpoint REST para creación de préstamos | `src/main/java/infrastructure/controller/LoanController.java:LoanController` | El servicio REST permite crear préstamos con validación de atributos.; Los préstamos creados persisten en la base de datos NoSQL. | — | — |
| f2 — Consulta y Actualización de Préstamos | Consulta de préstamos aplicando principios BASE | `src/main/java/application/LoanQueryService.java:LoanQueryService` | El servicio REST permite consultar préstamos existentes.; El servicio REST permite actualizar préstamos aplicando principios BASE.; Los cambios en préstamos persisten en la base de datos NoSQL. | — | — |
| f2 — Consulta y Actualización de Préstamos | Exposición de endpoint REST para actualización de préstamos | `src/main/java/infrastructure/controller/LoanUpdateController.java:LoanUpdateController` | El servicio REST permite consultar préstamos existentes.; El servicio REST permite actualizar préstamos aplicando principios BASE.; Los cambios en préstamos persisten en la base de datos NoSQL. | — | — |
| f3 — Eliminación de Préstamos y Consideraciones de Disponibilidad | Eliminación de préstamos considerando disponibilidad y tolerancia a particiones | `src/main/java/application/LoanDeletionService.java:LoanDeletionService` | El servicio REST permite eliminar préstamos.; La eliminación de préstamos considera disponibilidad y tolerancia a particiones.; La base de datos refleja la eliminación de préstamos.; Se manejan errores de eliminación cuando el préstamo no existe. | — | — |
| f3 — Eliminación de Préstamos y Consideraciones de Disponibilidad | Implementación del adaptador de salida para persistencia en NoSQL | `src/main/java/infrastructure/adapter/LoanRepositoryImpl.java:LoanRepositoryImpl` | El servicio REST permite eliminar préstamos.; La eliminación de préstamos considera disponibilidad y tolerancia a particiones.; La base de datos refleja la eliminación de préstamos.; Se manejan errores de eliminación cuando el préstamo no existe. | — | — |
| f4 — Revisión y Optimización | — | — | La documentación incluye análisis de optimizaciones realizadas.; La documentación detalla decisiones de diseño basadas en CAP y BASE. | — | — |

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Ya conoce la teoría debe realizar mas practicas | `src/main/java/application/LoanService.java:LoanService` | Verificada |

## Lo que falta y tenes que completar

No se detectaron huecos: estan los archivos declarados, el boilerplate del stack y ninguna referencia quedo colgando. Igual corre el comando de verificacion — que los archivos existan no garantiza que compilen.

### Presentes (14)

- `pom.xml`
- `src/main/java/domain/model/Loan.java`
- `src/main/java/domain/model/CreateLoanRequest.java`
- `src/main/java/domain/model/UpdateLoanRequest.java`
- `src/main/java/domain/port/LoanRepository.java`
- `src/main/java/infrastructure/adapter/SpringDataLoanRepository.java`
- `src/main/java/application/LoanService.java`
- `src/main/java/infrastructure/controller/LoanController.java`
- `src/main/java/application/LoanQueryService.java`
- `src/main/java/infrastructure/controller/LoanUpdateController.java`
- `src/main/java/application/LoanDeletionService.java`
- `src/main/java/infrastructure/adapter/LoanRepositoryImpl.java`
- `src/main/java/resources/application.yml`
- `src/main/java/Application.java`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/pragma/loan` (ausente)
- `src/main/java/com/pragma/loan/application` (ausente)
- `src/main/java/com/pragma/loan/domain` (ausente)
- `src/main/java/com/pragma/loan/domain/model` (ausente)
- `src/main/java/com/pragma/loan/domain/port` (ausente)
- `src/main/java/com/pragma/loan/infrastructure` (ausente)
- `src/main/java/com/pragma/loan/infrastructure/adapter` (ausente)
- `src/main/java/com/pragma/loan/infrastructure/config` (ausente)
- `src/main/java/com/pragma/loan/infrastructure/controller` (ausente)
- `src/main/resources` (ausente)
- `src/test/java/com/pragma/loan` (ausente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

El comando tiene que pasar SIN implementar los archivos de la superficie de practica: solo andamiaje.

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- El patron es **hexagonal/clean**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2
- Brecha que el reto ataca: Realiza operaciones básicas en bases de datos NoSQL, como crear, obtener, actualizar y eliminar (CRUD). Aplica las características principales de las bases de datos NoSQL, e identifica el Teorema CAP (Consistencia, Disponibilidad y Tolerancia al Particionado) y el modelo BASE (Básicamente Disponible, Estado Suave, Eventualmente Consistente).

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
