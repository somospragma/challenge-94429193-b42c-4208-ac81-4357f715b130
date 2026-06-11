# Implementación de un sistema de monitoreo de transacciones financieras con programación reactiva

En un sistema de monitoreo de transacciones financieras, se reciben flujos de eventos desde diferentes origenes, como sistemas de pago, plataformas de comercio electrónico y servicios de notificación. El objetivo es procesar estos eventos de manera eficiente, manteniendo la resiliencia, escalabilidad y confiabilidad del sistema. Los eventos incluyen transacciones con atributos como monto, fecha, tipo y estado. El sistema debe ser capaz de manejar volúmenes altos de eventos, garantizando la consistencia de los datos y la capacidad de recuperación ante fallos.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | programación reactiva |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Configuración del sistema de monitoreo

**Objetivo:** Establecer un sistema capaz de recibir y procesar eventos de transacciones financieras.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Diseña un sistema que reciba eventos de transacciones desde múltiples origenes.
- Implementa la funcionalidad para registrar y almacenar estos eventos de manera idempotente.
- Asegura que el sistema pueda manejar un volumen de 10 000 eventos por segundo con una latencia máxima de 50 ms.

**Entregable:** Sistema operativo que recibe y registra eventos de transacciones con idempotencia.

<details>
<summary>Pistas de conocimiento</summary>

- Considera el uso de operadores reactivos para manejar los flujos de eventos.
- Piensa en cómo garantizar la idempotencia en el registro de eventos.

</details>

### Fase 2: Manejo de validaciones y errores

**Objetivo:** Implementar validaciones y manejo de errores para los eventos de transacciones.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Agrega validaciones para asegurar que los eventos de transacciones cumplan con ciertos criterios (por ejemplo, montos positivos, fechas válidas).
- Implementa un mecanismo para manejar errores y recuperarse de fallos en el procesamiento de eventos.
- Asegura que el sistema pueda manejar eventos con atributos faltantes o incorrectos sin interrumpir el procesamiento de otros eventos.

**Entregable:** Sistema con validaciones y manejo de errores para eventos de transacciones.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo puedes utilizar operadores reactivos para filtrar y transformar eventos.
- Piensa en estrategias para recuperarte de fallos y mantener la confiabilidad del sistema.

</details>

### Fase 3: Optimización y escalabilidad

**Objetivo:** Optimizar el sistema para manejar volúmenes altos de eventos y asegurar su escalabilidad.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Optimiza el sistema para manejar un volumen de 50 000 eventos por segundo con una latencia máxima de 20 ms.
- Implementa mecanismos para escalar el sistema de manera horizontal y vertical.
- Asegura que el sistema pueda recuperarse de caídas parciales y continuar operando de manera eficiente.

**Entregable:** Sistema optimizado y escalable para manejar volúmenes altos de eventos de transacciones.

<details>
<summary>Pistas de conocimiento</summary>

- Considera el uso de patrones de diseño reactivos para mejorar la escalabilidad y eficiencia del sistema.
- Piensa en cómo puedes distribuir la carga de trabajo para manejar volúmenes altos de eventos.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son los operadores reactivos y cómo se utilizan en la programación reactiva?
- **paraQueSirve**: ¿Para qué sirve la programación reactiva en el contexto de un sistema de monitoreo de transacciones financieras?
- **comoSeUsa**: ¿Cómo se utilizan los operadores reactivos para manejar flujos de eventos en un sistema de monitoreo?
- **erroresComunes**: ¿Cuáles son los errores comunes que pueden ocurrir al procesar eventos de transacciones y cómo se pueden manejar?
- **queDecisionesImplica**: ¿Qué decisiones implica la implementación de un sistema de monitoreo de transacciones financieras con programación reactiva?

## Criterios de Evaluacion

- Implementación de un sistema que recibe y registra eventos de transacciones con idempotencia.
- Implementación de validaciones y manejo de errores para eventos de transacciones.
- Optimización y escalabilidad del sistema para manejar volúmenes altos de eventos.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
