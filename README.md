# Análisis de Proyecto: Gestión de Estudiantes

## 1. Análisis del Programa (Parte 1)
* **Tareas Repetitivas:** Se identificaron bloques de entrada de datos y validaciones que se repetían. Se convirtieron en métodos como `leerEntero` y `leerDouble`.
* **Variables Locales vs Globales:** Las listas de estudiantes y calificaciones son **globales** (`static`) para que la información persista durante toda la sesión. Variables como `suma` o `opcion` son **locales** para evitar conflictos de datos y optimizar memoria.

## 2. Modularización (Parte 2)
Cada método tiene una **responsabilidad única**:
* `mostrarMenu`: Interfaz de usuario.
* `calcularPromedio`: Lógica matemática separada de la impresión.
* `agregarEstudiante`: Gestión de entradas.

## 3. Validaciones y Excepciones (Parte 3)
* Se implementó `try-catch` para evitar que el programa se cierre si el usuario ingresa letras en lugar de números.
* Se validó el rango lógico (0-10) de las calificaciones.
* Se añadieron controles para evitar errores en listas vacías.

## 4. Reflexión (Parte 4)
* **Ventajas de métodos:** Facilitan la lectura y permiten reutilizar código sin duplicarlo.
* **Variables globales:** Se deben limitar para evitar errores difíciles de rastrear (acoplamiento fuerte).
* **Legibilidad:** El código modularizado permite entender la lógica del negocio sin perderse en detalles de implementación.