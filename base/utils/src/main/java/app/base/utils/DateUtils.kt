package app.base.utils

import kotlinx.datetime.*
import java.time.LocalTime
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.LocalDate as JavaLocalDate
import java.time.LocalDateTime as JavaLocalDateTime

/**
 * Utilidad para operaciones con fechas y horas utilizando `kotlinx.datetime` y `java.time`.
 */
object DateUtils {

    /**
     * Obtiene el instante actual en el tiempo en UTC.
     *
     * @return `Instant` representando el momento actual.
     */
    fun now(): Instant = Clock.System.now()

    /**
     * Agrega un número específico de días a un `Instant`.
     *
     * @param days Número de días a agregar.
     * @return Un nuevo `Instant` con los días sumados.
     */
    fun Instant.plusDays(days: Int): Instant = this.plus(days, DateTimeUnit.DAY, TimeZone.UTC)

    /**
     * Parsea una cadena de fecha en formato `dd/MM/yyyy` a un objeto `JavaLocalDateTime`.
     *
     * @param dateString Fecha en formato `dd/MM/yyyy` o `dd-MM-yyyy` (se convierte a `/` automáticamente).
     * @return `JavaLocalDateTime` representando la fecha con la hora actual.
     */
    fun parse(dateString: String): JavaLocalDateTime {
        var properString = dateString

        if (dateString.contains('-')) {
            properString = dateString.replace('-', '/')
        }

        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
        return JavaLocalDate.parse(properString, formatter).atTime(LocalTime.now())
    }

    /**
     * Convierte un objeto `JavaLocalDateTime` a un `Instant` en UTC.
     *
     * @return `Instant` en la zona horaria UTC.
     */
    fun JavaLocalDateTime.toKotlinInstant(): Instant {
        return toInstant(ZoneOffset.UTC).toKotlinInstant()
    }

    /**
     * Obtiene el instante actual (`Instant`) con precisión de segundos en la zona horaria UTC.
     *
     * @return `Instant` representando la fecha y hora actual.
     */
    fun nowX(): Instant {
        val timeZone = TimeZone.UTC
        val now = Clock.System.now().toLocalDateTime(timeZone)

        return with(now) {
            LocalDateTime(
                year, month, dayOfMonth, hour, minute, second
            ).toInstant(timeZone)
        }
    }
}
