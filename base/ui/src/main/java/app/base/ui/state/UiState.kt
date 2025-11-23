package app.base.ui.state

/**
 * Representa los diferentes estados posibles de una pantalla.
 * Cada estado es exclusivo y facilita a la UI reaccionar de forma clara y segura.
 */
sealed class UiState<out T> {

    // Estado de carga
    data object Loading : UiState<Nothing>()

    // Datos obtenidos correctamente
    data class Success<T>(val data: T) : UiState<T>()

    // Estado cuando no hay datos que mostrar
    data object Empty : UiState<Nothing>()

    // Cuando ocurre un error
    data class Error(val message: String, val cause: Throwable? = null) : UiState<Nothing>()
}
