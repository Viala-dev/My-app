package com.lasurprisemyapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            formulaireScreen()
        }
    }
}

@Composable
fun formulaireScreen() {

    // Deklarasyon koulè
    val bleu = Color(0xFF1769D2)

    // Pèmèt nou afiche mesaj
    val context = LocalContext.current

    // Deklarasyon varyab yo
    var nom by remember { mutableStateOf("") }
    var prenom by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var telephone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmation by remember { mutableStateOf("") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFFAFAFF)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Tit fòmilè a
            Text(
                text = "Créer un compte",
                color = bleu,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp)) // spacer ajouter un espace

            Text(
                text = "Veuillez remplir les champs",
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(25.dp))

            // Chan Nom
            OutlinedTextField( // creer un shamp de saisir
                value = nom,  // nom afficher la valeur stocker dans nom
                onValueChange = { nom = it }, // recoit
                label = { Text("Nom") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Chan Prénom
            OutlinedTextField(  // pr creer shamp
                value = prenom,
                onValueChange = { prenom = it },
                label = { Text("Prénom") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Chan Email
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Adresse e-mail") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Chan Téléphone
            OutlinedTextField(
                value = telephone,
                onValueChange = { telephone = it },
                label = { Text("Téléphone") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Phone
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Chan Mot de passe
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Mot de passe") },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Konfimasyon modpas
            OutlinedTextField(
                value = confirmation,
                onValueChange = { confirmation = it },
                label = { Text("Confirmer le mot de passe") },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(25.dp))

            // Bouton enskripsyon
            Button(
                onClick = {

                    if (
                        nom.isBlank() ||
                        prenom.isBlank() ||
                        email.isBlank() ||
                        telephone.isBlank() ||
                        password.isBlank() ||
                        confirmation.isBlank()
                    ) {

                        Toast.makeText(
                            context,
                            "Veuillez remplir tous les champs",
                            Toast.LENGTH_SHORT
                        ).show()

                    } else if (
                        !android.util.Patterns.EMAIL_ADDRESS
                            .matcher(email.trim()).matches()
                    ) {

                        Toast.makeText(
                            context,
                            "Adresse e-mail invalide",
                            Toast.LENGTH_SHORT
                        ).show()

                    } else if (password.length < 8) {

                        Toast.makeText(
                            context,
                            "Minimum 8 caractères pour le mot de passe",
                            Toast.LENGTH_SHORT
                        ).show()

                    } else if (password != confirmation) {

                        Toast.makeText(
                            context,
                            "Les mots de passe sont différents",
                            Toast.LENGTH_SHORT
                        ).show()

                    } else {

                        Toast.makeText(
                            context,
                            "Formulaire validé avec succès !",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),

                shape = RoundedCornerShape(10.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = bleu
                )
            ) {

                Text(
                    text = "S'inscrire",
                    fontSize = 18.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(25.dp))

            // Pied de page
            Text(
                text = "© La Surprise C&S Multi-Services",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}

// Pèmèt nou wè fòmilè a san emulateur
@Preview(showBackground = true)
@Composable
fun formulairePreview() {
    formulaireScreen()
}