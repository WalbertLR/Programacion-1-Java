/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author walbe
 */
public class ProcesarDatos {

    // 1. Atributos privados (Encapsulamiento)
    private String matricula;
    private String nombres;
    private String apellidos;
    private int cuatrimestreCursado;
    private boolean datosRegistrados;

    // Constructor vacío
    public ProcesarDatos() {
        this.matricula = "";
        this.nombres = "";
        this.apellidos = "";
        this.cuatrimestreCursado = 0;
        this.datosRegistrados = false;
    }

    public String capturarDatos(String matricula, String nombres, String apellidos, String cuatrimestreStr) {
        // 1. Validar que ningún campo esté vacío
        if (matricula == null || matricula.trim().isEmpty()
                || nombres == null || nombres.trim().isEmpty()
                || apellidos == null || apellidos.trim().isEmpty()
                || cuatrimestreStr == null || cuatrimestreStr.trim().isEmpty()) {
            return "Todos los campos son obligatorios.";
        }

        matricula = matricula.trim();
        nombres = nombres.trim();
        apellidos = apellidos.trim();
        cuatrimestreStr = cuatrimestreStr.trim();

        // 2. Validar matrícula (solo números y guiones, mínimo 9 caracteres)
        if (!matricula.matches("[0-9-]+") || matricula.length() < 9) {
            return "La matrícula debe contener solo números (o guiones) y tener al menos 9 dígitos.";
        }

        // 3. Validar nombres y apellidos (solo letras, acentos, ñ y espacios)
        if (!nombres.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            return "El campo 'Nombres' solo debe contener letras.";
        }
        if (!apellidos.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            return "El campo 'Apellidos' solo debe contener letras.";
        }
        
        // 4. Validar que el cuatrimestre sea un número válido y lógico (ej. 1 a 15)
        int cuatrimestreNum;
        try {
            cuatrimestreNum = Integer.parseInt(cuatrimestreStr);
            if (cuatrimestreNum < 1 || cuatrimestreNum > 15) {
                return "El cuatrimestre debe estar entre 1 y 15.";
            }
        } catch (NumberFormatException e) {
            return "El cuatrimestre debe ser un número entero válido.";
        }
        
        this.matricula = matricula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cuatrimestreCursado = cuatrimestreNum;
        this.datosRegistrados = true;
        
        return "OK";
    }

    public String presentarDatos() {
        
        // Evitar mostrar datos vacíos si aún no se ha presionado "Capturar" con éxito
        if (!this.datosRegistrados) {
            return "Aún no se han capturado datos válidos de ningún participante.";
        }
        
        return "=== DATOS DEL PARTICIPANTE ===\n\n"
             + "Matrícula: " + this.matricula + "\n"
             + "Nombres: " + this.nombres + "\n"
             + "Apellidos: " + this.apellidos + "\n"
             + "Cuatrimestre cursado: " + this.cuatrimestreCursado + " cuatrimestre";
    }

}
