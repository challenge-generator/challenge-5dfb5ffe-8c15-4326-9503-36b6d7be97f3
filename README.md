# Implementación de Operaciones CRUD en una Base de Datos NoSQL

En el contexto de una plataforma de gestión de préstamos bancarios, debes implementar las operaciones CRUD (Crear, Leer, Actualizar, Eliminar) en una base de datos NoSQL. Además, deberás aplicar y explicar los principios del Teorema CAP y el modelo BASE en el diseño y funcionamiento de tu solución. La plataforma gestiona préstamos con atributos como ID, monto, tasa de interés, fecha de vencimiento y estado. Los préstamos pueden ser creados, consultados, actualizados y eliminados por los gestores de préstamos. El sistema debe garantizar la consistencia de los datos bajo el modelo BASE y manejar la disponibilidad y tolerancia a particiones según el Teorema CAP.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Domina las Operaciones CRUD y los Principios de CAP y BASE |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 10 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Configuración Inicial y Creación de Préstamos

**Objetivo:** Configurar el entorno de desarrollo y permitir la creación de nuevos préstamos en la base de datos.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Configura tu entorno de desarrollo para trabajar con Spring Data JPA y una base de datos NoSQL.
- Implementa la funcionalidad para crear un nuevo préstamo, asegurando que todos los atributos requeridos sean validados antes de la persistencia.

**Entregable:** Un servicio REST que permite crear nuevos préstamos con validación de atributos.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda validar los atributos del préstamo antes de persistirlo en la base de datos.
- Considera cómo aplicarías el principio de consistencia del Teorema CAP en esta fase.

</details>

### Fase 2: Consulta y Actualización de Préstamos

**Objetivo:** Implementar funcionalidades para consultar y actualizar préstamos existentes en la base de datos.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Desarrolla endpoints para consultar préstamos por ID y para actualizar la información de un préstamo existente.
- Aplica los principios del modelo BASE para garantizar la disponibilidad y eventual consistencia de los datos.

**Entregable:** Endpoints REST para consultar y actualizar préstamos, aplicando los principios del modelo BASE.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que bajo el modelo BASE, la disponibilidad y la eventual consistencia son clave.
- Piensa en cómo manejarías conflictos de actualización bajo el modelo BASE.

</details>

### Fase 3: Eliminación de Préstamos y Consideraciones de Disponibilidad

**Objetivo:** Implementar la funcionalidad para eliminar préstamos y considerar las implicaciones de disponibilidad y tolerancia a particiones según el Teorema CAP.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Implementa un endpoint para eliminar préstamos por ID.
- Analiza y discute las implicaciones de disponibilidad y tolerancia a particiones en tu diseño, basándote en el Teorema CAP.

**Entregable:** Endpoint REST para eliminar préstamos, con un análisis de las implicaciones de disponibilidad y tolerancia a particiones según el Teorema CAP.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo tu diseño afecta la disponibilidad y tolerancia a particiones del sistema.
- Reflexiona sobre los trade-offs entre consistencia, disponibilidad y tolerancia a particiones en tu implementación.

</details>

### Fase 4: Revisión y Optimización

**Objetivo:** Revisar y optimizar la implementación de las operaciones CRUD, considerando los principios de CAP y BASE.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Revisar las piezas p1, p3 y p5 para identificar oportunidades de optimización en las operaciones CRUD.
- Documentar las decisiones de diseño relacionadas con los principios CAP y BASE aplicados en las piezas p2, p4 y p6.
- Validar que los casos de aceptación de las fases f1, f2 y f3 cubren los principios CAP y BASE.

**Entregable:** Documentación que detalla las áreas de mejora identificadas, las optimizaciones realizadas y las decisiones tomadas considerando los principios de CAP y BASE.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo podrías mejorar la eficiencia y la robustez de tu implementación.
- Documenta claramente tus decisiones y los trade-offs considerados.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son las operaciones CRUD y cómo se aplican en una base de datos NoSQL?
- **paraQueSirve**: ¿Para qué sirven los principios del Teorema CAP y el modelo BASE en el diseño de sistemas distribuidos?
- **comoSeUsa**: ¿Cómo se aplican los principios del Teorema CAP y el modelo BASE en la implementación de las operaciones CRUD?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar operaciones CRUD en una base de datos NoSQL y cómo se pueden evitar?
- **queDecisionesImplica**: ¿Qué decisiones implica la aplicación de los principios de CAP y BASE en el diseño y funcionamiento de un sistema?

## Criterios de Evaluacion

- Implementación correcta de las operaciones CRUD en una base de datos NoSQL.
- Aplicación adecuada de los principios del Teorema CAP y el modelo BASE en el diseño y funcionamiento del sistema.
- Identificación y manejo de errores comunes en la implementación de las operaciones CRUD.
- Documentación clara y detallada de las decisiones tomadas y los trade-offs considerados al optimizar la solución.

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

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Ya conoce la teoría debe realizar mas practicas | `src/main/java/application/LoanService.java:LoanService` | Verificada |

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
