package com.glory.swaggy.ui.screens.form

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.glory.swaggy.R
import com.glory.swaggy.ui.theme.newYellow

@Composable
fun FormScreen(navController: NavController){

    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }


    //Show/Hide Password Icons
    var passwordvisible by remember { mutableStateOf(false) }
    var confirmpasswordvisible by remember { mutableStateOf(false) }



    Column(
        modifier = Modifier.fillMaxSize().background(newYellow),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){



        //Lottie Animation
        val composition by rememberLottieComposition(spec = LottieCompositionSpec.RawRes(R.raw.register))
        val progress by animateLottieCompositionAsState(composition)
        LottieAnimation(composition, progress,
            modifier = Modifier.size(300.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))


        //Card
        Card(
            modifier = Modifier.fillMaxWidth().height(800.dp),
            shape = RoundedCornerShape(topStart = 60.dp, topEnd = 60.dp)
        ){



            Spacer(modifier = Modifier.height(10.dp))


            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ){


                Text(
                    text = "Swaggy",
                    fontSize = 40.sp,
                    fontFamily = FontFamily.Cursive,
                    fontWeight = FontWeight.ExtraBold,
                    color = newYellow
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Join us and start your journey today ",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Gray,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))


                //Username
                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it },
                    label = { Text("Username") },
                    leadingIcon = { Icon(Icons.Filled.Person, contentDescription = "Username Icon") },
                    modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = newYellow,
                        unfocusedLeadingIconColor = newYellow
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                //Email
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    leadingIcon = { Icon(Icons.Filled.Email, contentDescription = "Email Icon") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = newYellow,
                        unfocusedLeadingIconColor = newYellow
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                //Password
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password") },
                    leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = "") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = newYellow,
                        unfocusedLeadingIconColor = newYellow,
                        unfocusedTrailingIconColor = newYellow
                    ),
                    trailingIcon = {

                        //Start
                        val image = if (passwordvisible) painterResource(R.drawable.passwordshow)  else painterResource(R.drawable.passwordhide)
                        IconButton(onClick = { passwordvisible = !passwordvisible }) {
                            Icon(image, contentDescription = if (passwordvisible) "Hide Password" else "Show Password")
                        }
                        //End
                    }
                )

                Spacer(modifier = Modifier.height(8.dp))

                //Confirm Password
                OutlinedTextField(
                    value =confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = { Text("Confirm Password") },
                    leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = "Email Icon") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = newYellow,
                        unfocusedLeadingIconColor = newYellow,
                        unfocusedTrailingIconColor = newYellow
                    ),
                    trailingIcon = {
                        val image = if (confirmpasswordvisible) painterResource(R.drawable.passwordshow)  else painterResource(R.drawable.passwordhide)
                        IconButton(onClick = { confirmpasswordvisible = !confirmpasswordvisible }) {
                            Icon(image, contentDescription = if (confirmpasswordvisible) "Hide Password" else "Show Password")
                        }
                    }
                )

                //End

                Spacer(modifier = Modifier.height(10.dp))


                val context = LocalContext.current
                Button(
                    onClick = {

                        // Handle registration logic



                    },
                    modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(newYellow)
                ) {
                    Text("Sign Up")
                }

                Spacer(modifier = Modifier.height(10.dp))

                TextButton(onClick = {}) {
                    Text("Already have an Account? Login")
                }







            }
        }
        //End of card





    }


}


@Preview(showBackground = true)
@Composable
fun FormScreenPreview(){

    FormScreen(rememberNavController())
}


