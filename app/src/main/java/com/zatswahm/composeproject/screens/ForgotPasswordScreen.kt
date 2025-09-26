package com.zatswahm.composeproject

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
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
import com.zatswahm.composeproject.ui.theme.Purple40
import com.zatswahm.composeproject.ui.theme.Purple80
import com.zatswahm.composeproject.ui.theme.Pink40
import com.zatswahm.composeproject.ui.theme.White

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForgotPasswordScreen(navController: NavController) {
    val focusManager = LocalFocusManager.current
    var email by remember { mutableStateOf(TextFieldValue("")) }
    var newPassword by remember { mutableStateOf(TextFieldValue("")) }
    var confirmNewPassword by remember { mutableStateOf(TextFieldValue("")) }
    var resetClicked by remember { mutableStateOf(false) }
    var showResetFields by remember { mutableStateOf(false) }
    var showProgress by remember { mutableStateOf(false) }

    val onProgressDismiss: () -> Unit = { showProgress = false }

    LaunchedEffect(resetClicked) {
        if (resetClicked) {
            showResetFields = true
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Forgot Password") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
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
                        text = "FORGOT PASSWORD",
                        fontSize = 24.sp,
                        color = Purple40,
                        modifier = Modifier.padding(bottom = 32.dp)
                    )

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusManager.moveFocus(FocusDirection.Down) }
                        ),
                        enabled = !resetClicked,
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Purple40,
                            unfocusedIndicatorColor = Purple80,
                            focusedLabelColor = Purple40,
                            unfocusedLabelColor = Purple80,
                            cursorColor = Purple40
                        )
                    )

                    Button(
                        onClick = {
                            resetClicked = true
                            showProgress = true
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        enabled = !resetClicked,
                        colors = ButtonDefaults.buttonColors(containerColor = Purple40)
                    ) {
                        Text("Reset", color = Purple80)
                    }

                    if (resetClicked) {
                        Text(
                            text = "Check your email for the reset link",
                            color = White,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                    }

                    if (showResetFields) {
                        OutlinedTextField(
                            value = newPassword,
                            onValueChange = { newPassword = it },
                            label = { Text("New Password") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp),
                            visualTransformation = PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Password,
                                imeAction = ImeAction.Next
                            ),
                            keyboardActions = KeyboardActions(
                                onNext = { focusManager.moveFocus(FocusDirection.Down) }
                            ),
                            colors = TextFieldDefaults.colors(
                                focusedIndicatorColor = Purple40,
                                unfocusedIndicatorColor = Purple80,
                                focusedLabelColor = Purple40,
                                unfocusedLabelColor = Purple80,
                                cursorColor = Purple40
                            )
                        )

                        OutlinedTextField(
                            value = confirmNewPassword,
                            onValueChange = { confirmNewPassword = it },
                            label = { Text("Confirm New Password") },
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

                        Button(
                            onClick = {
                                // Handle submit logic
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Purple40)
                        ) {
                            Text("Submit", color = Purple80)
                        }
                    }
                }
            }
        }
    }

    // progress dialog
    ProgressHelper.ShowProgress(
        show = showProgress,
        durationMillis = 5000,
        onDismiss = onProgressDismiss
    )
}
