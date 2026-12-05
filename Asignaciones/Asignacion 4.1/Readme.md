# 📋 Formulario Gráfico de Participantes (GUI en Java)

**Asignatura:** Fundamentos de Programación con Java  
**Actividad:** Tarea 4.1 - Formulario Gráfico con Clase de Procesamiento  

## 📖 Descripción del Proyecto

Aplicación de escritorio desarrollada en **Java Swing** utilizando **Apache NetBeans** que permite capturar, validar y presentar los datos académicos de un participante (Matrícula, Nombres, Apellidos y Cuatrimestre cursado).

El proyecto aplica los principios de **Programación Orientada a Objetos (POO)**, específicamente el **encapsulamiento** y la **separación de responsabilidades**, delegando toda la lógica de validación y almacenamiento a una clase independiente de la interfaz gráfica.

---

## 🏗️ Arquitectura del Proyecto

El código está dividido en dos clases principales con responsabilidades bien definidas:

1. **`InterfazParticipante.java` (Vista / GUI):**
   * Construida con `JFrame`, `JPanel`, `JLabel`, `JTextField` y `JButton`.
   * Se encarga únicamente de recibir las entradas del usuario, invocar los métodos de procesamiento y mostrar las respuestas o alertas mediante ventanas emergentes (`JOptionPane`).

2. **`ProcesarDatos.java` (Lógica / Modelo):**
   * Contiene los atributos privados (`private`) del participante para garantizar el encapsulamiento.
   * **`capturarDatos(...)`:** Valida las reglas de negocio (campos obligatorios, formato numérico de matrícula, solo letras en nombres/apellidos y rango numérico de cuatrimestre entre 1 y 15) antes de almacenar la información.
   * **`presentarDatos()`:** Verifica que existan registros válidos y retorna una cadena (`String`) formateada para su visualización.

---

## ✨ Funcionalidades y Validaciones

* **Control de campos vacíos:** Impide el registro si algún campo está en blanco o contiene solo espacios.
* **Validación de Matrícula:** Acepta únicamente dígitos numéricos y guiones (mínimo 4 caracteres).
* **Validación de Nombres y Apellidos:** Restringe la entrada a caracteres alfabéticos (incluyendo tildes y `ñ`) y espacios.
* **Validación de Cuatrimestre:** Verifica que el valor ingresado sea un número entero comprendido entre `1` y `15`.
* **Prevención de lectura vacía:** Si se presiona el botón **Presentar Datos** antes de haber capturado un registro válido, el sistema notifica al usuario en lugar de mostrar datos vacíos.

---

## 🛠️ Requisitos y Ejecución

* **Java Development Kit (JDK):** Versión 11 o superior.
* **IDE recomendado:** Apache NetBeans (compatible con el diseñador visual `.form`).

### Pasos para ejecutar:
1. Clona o descarga este repositorio en tu equipo.
2. Abre el proyecto en **NetBeans** (`File > Open Project`).
3. Haz clic derecho sobre `InterfazParticipante.java` y selecciona **Run File** (o presiona `Shift + F6`).
4. Completa los campos del formulario, presiona **Capturar Datos** para validar y guardar, y luego **Presentar Datos** para visualizar la ficha del participante.

---

## 👨‍💻 Autor

* **walbe** - *Desarrollo e implementación*
