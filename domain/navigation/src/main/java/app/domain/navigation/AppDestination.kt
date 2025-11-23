package app.domain.navigation


/**
 * Modelo de navegación independiente de Android,
 * utilizado como contrato común en toda la aplicación.
 *
 * Este sealed class permite representar todos los destinos de la app
 * de forma tipada y sin dependencias de framework.
 *
 * La capa de presentación (Compose Navigation) será la encargada
 * de traducir estos destinos a rutas reales de Android.
 */
sealed class AppDestination {

    /**
     * Pantalla principal o dashboard.
     */
    data object Home : AppDestination()

    /**
     * Detalle de una cuenta.
     * La UI decidirá cómo convertir esta información en una ruta real.
     */
    data class AccountDetail(val accountId: String) : AppDestination()

    /**
     * Listado genérico de elementos de facturación.
     */
    data object InvoiceList : AppDestination()

    /**
     * Pantalla genérica para errores.
     * Puede ser útil para navegaciones controladas desde el dominio.
     */
    data class Error(val message: String) : AppDestination()
}
