import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth

@Composable
fun AuthScreen() {
    // Instancia del servicio: Punto de entrada de Firebase Auth
    val auth = FirebaseAuth.getInstance()

    // Guardado de los datos
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("Ingresa tus credenciales") }

    // Contenedor principal con alineación centrada
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Prueba de Autenticación", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        // Campo de texto para el correo
        OutlinedTextField(
            value = email,
            onValueChange = { email = it }, // Actualiza el estado al escribir
            label = { Text("Correo") },
            modifier = Modifier.fillMaxWidth()
        )

        // Campo de texto para la contraseña con máscara visual (puntos)
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(), // Oculta el texto por seguridad
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 3. Lógica de acción del botón
        Button(
            onClick = {
                // Validación básica de campos vacíos
                if (email.isNotEmpty() && password.isNotEmpty()) {
                    // Llamada asíncrona al servidor de Firebase
                    auth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            // 4. Manejo de la respuesta del servidor
                            if (task.isSuccessful) {
                                // Login exitoso: Obtenemos el mail del usuario actual
                                message = "¡Éxito! Usuario: ${auth.currentUser?.email}"
                            } else {
                                // Fallo: Mostramos el error devuelto por Firebase (ej: clave incorrecta)
                                message = "Error: ${task.exception?.message}"
                            }
                        }
                } else {
                    message = "Por favor llena los campos"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Iniciar Sesión")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Texto informativo dinámico
        Text(text = message, color = MaterialTheme.colorScheme.primary)
    }
}