package bibliotecas;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Fechas {

    // Calcular la edad en años
    public static int calcularEdad(LocalDate nacimiento) {
        return Period.between(nacimiento, LocalDate.now()).getYears();
    }

    // Días transcurridos desde una fecha hasta hoy
    public static long diasVividos(LocalDate nacimiento) {
        return ChronoUnit.DAYS.between(nacimiento, LocalDate.now());
    }

    // Día de la semana en español
    public static String diaSemana(LocalDate fecha) {
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves",
                         "Viernes", "Sábado", "Domingo"};
        DayOfWeek dia = fecha.getDayOfWeek();
        return dias[dia.getValue() - 1];
    }

    // Formatear la fecha como dd/MM/yyyy
    public static String formatear(LocalDate fecha) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(formato);
    }

    // Sumar días a una fecha
    public static LocalDate sumarDias(LocalDate fecha, int dias) {
        return fecha.plusDays(dias);
    }

    // ---------------- MÉTODOS NUEVOS ----------------

    // Suma una cantidad de meses a una fecha (si es negativa, resta meses).
    // Usa plusMonths de LocalDate. Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDate.html
    public static LocalDate sumarMeses(LocalDate f, int meses) {
        return f.plusMonths(meses);
    }

    // Devuelve el nombre del mes de una fecha en español (por ejemplo "Marzo").
    // Usa getMonthValue de LocalDate para saber el número del mes. Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDate.html
    public static String nombreMes(LocalDate fecha) {
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                          "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        return meses[fecha.getMonthValue() - 1];
    }
}
