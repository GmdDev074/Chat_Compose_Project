package com.zatswahm.composeproject

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.zatswahm.composeproject.ui.theme.Purple80
import com.zatswahm.composeproject.ui.theme.Purple40
import com.zatswahm.composeproject.ui.theme.Pink40
import com.zatswahm.composeproject.ui.theme.White

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(navController: NavController) {
    val focusManager = LocalFocusManager.current
    var email by remember { mutableStateOf(TextFieldValue("")) }
    var password by remember { mutableStateOf(TextFieldValue("")) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Login") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Purple40,
                    titleContentColor = Purple80,
                    navigationIconContentColor = Purple80,
                    actionIconContentColor = Purple80,
                    scrolledContainerColor = Purple40.copy(alpha = 0.9f)
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Purple80)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = CardDefaults.cardColors(containerColor = Pink40.copy(alpha = 0.1f))
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .background(Purple80.copy(alpha = 0.1f)),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "LOGIN",
                        fontSize = 24.sp,
                        color = Purple40,
                        modifier = Modifier.padding(bottom = 32.dp)
                    )

                    // Email field
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusManager.moveFocus(FocusDirection.Next) }
                        ),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Purple40,
                            unfocusedIndicatorColor = Purple80,
                            focusedLabelColor = Purple40,
                            unfocusedLabelColor = Purple80,
                            cursorColor = Purple40
                        )
                    )

                    // Password field
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = { focusManager.clearFocus() }
                        ),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Purple40,
                            unfocusedIndicatorColor = Purple80,
                            focusedLabelColor = Purple40,
                            unfocusedLabelColor = Purple80,
                            cursorColor = Purple40
                        )
                    )

                    // Login button
                    Button(
                        onClick = { /* Handle login */ },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Purple40)
                    ) {
                        Text("Login", color = Purple80)
                    }

                    // Forgot password
                    Text(
                        text = "Forgot Password?",
                        color = Purple40,
                        modifier = Modifier
                            .clickable { navController.navigate("forgot_password") }
                            .padding(bottom = 16.dp)
                    )

                    // Google sign-in button
                    OutlinedButton(
                        onClick = { /* Handle Google sign-in */ },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Purple40)
                    ) {
                        Text("Continue with Google")
                    }

                    OutlinedButton(
                        onClick = { navController.navigate("home") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Purple40)
                    ) {
                        Text("Home")
                    }

                    // Sign up link
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Don't have an account? ",
                            color = White
                        )
                        Text(
                            text = "Sign up",
                            color = Purple40,
                            modifier = Modifier.clickable { navController.navigate("signup") }
                        )
                    }
                }
            }
        }
    }
}
