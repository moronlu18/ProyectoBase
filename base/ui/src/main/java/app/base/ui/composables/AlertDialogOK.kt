package app.base.ui.composables

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview


@Preview(showBackground = true)
@Composable
fun AlertDialogOKPreview() {
    AlertDialogOK(message = "", onDismiss = {})
}

/**
 * Diálogo de aviso
 * @param onDismiss evento al cerrar dialogo
 */
@Composable
fun AlertDialogOK(
    title: String = "",
    message: String,
    onDismiss: () -> Unit
) {

}

















