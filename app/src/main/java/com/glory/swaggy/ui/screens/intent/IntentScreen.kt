package com.glory.swaggy.ui.screens.intent

import android.content.Intent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import com.glory.swaggy.ui.theme.newYellow
import com.glory.swaggy.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IntentScreen(){

    val mContext = LocalContext.current

    //Scaffold

    var selectedIndex by remember { mutableStateOf(0) }

    Scaffold(


        //TopBar
        topBar = {
            TopAppBar(
                title = { Text("Intents") },
                navigationIcon = {
                    IconButton(onClick = { /* Handle back/nav */ }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = newYellow,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },

        //BottomBar
        bottomBar = {
            NavigationBar(
                containerColor = newYellow
            ){
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") },
                    selected = selectedIndex == 0,
                    onClick = { selectedIndex = 0
                        //navController.navigate(ROUT_HOME)
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Favorites") },
                    label = { Text("Favorites") },
                    selected = selectedIndex == 1,
                    onClick = { selectedIndex = 1
                        // navController.navigate(ROUT_HOME)
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    label = { Text("Profile") },
                    selected = selectedIndex == 2,
                    onClick = { selectedIndex = 2
                        //  navController.navigate(ROUT_HOME)
                    }
                )



            }
        },

        //FloatingActionButton
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Add action */ },
                containerColor = newYellow
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
                    .paint(painter= painterResource(R.drawable.background), contentScale = ContentScale.FillBounds)
            ) {


                //Main Contents of the page


                Spacer(modifier = Modifier.height(8.dp))


                Text(
                    text = "Common Android Intents",
                    fontSize = 22.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Interact with system apps like messaging, calling, email, and more.",
                    fontSize = 15.sp,
                    modifier = Modifier.align(alignment = Alignment.CenterHorizontally)
                )
                Spacer(modifier = Modifier.height(20.dp))


                //STK
                OutlinedButton(
                    onClick = {
                        val simToolKitLaunchIntent =
                            mContext.packageManager.getLaunchIntentForPackage("com.android.stk")
                        simToolKitLaunchIntent?.let { mContext.startActivity(it) }

                    },
                    modifier = Modifier.align(alignment = Alignment.CenterHorizontally).width(200.dp),
                    shape = RoundedCornerShape(5.dp)
                ) {

                       Text(text = "Pay")

                }

                Spacer(modifier = Modifier.height(10.dp))


                //SMS
                OutlinedButton(
                    onClick = {
                        val smsIntent= Intent(Intent.ACTION_SENDTO)
                        smsIntent.data="smsto:0720245837".toUri()
                        smsIntent.putExtra("sms_body","Hello Glory,how was your day?")
                        mContext.startActivity(smsIntent)
                    },
                    modifier = Modifier.align(alignment = Alignment.CenterHorizontally).width(200.dp),
                    shape = RoundedCornerShape(5.dp)
                ) {
                    Text(text = "Message Us")
                }

                Spacer(modifier = Modifier.height(10.dp))


                //Call
                OutlinedButton(
                    onClick = {},
                    modifier = Modifier.align(alignment = Alignment.CenterHorizontally).width(200.dp),
                    shape = RoundedCornerShape(5.dp)
                ) {
                   Row(){
                       Icon(imageVector = Icons.Default.Call, contentDescription = "")
                       Text(text = "Contact Now")
                   }
                }

                Spacer(modifier = Modifier.height(10.dp))


                //EMAIL
                OutlinedButton(
                    onClick = {},
                    modifier = Modifier.align(alignment = Alignment.CenterHorizontally).width(200.dp),
                    shape = RoundedCornerShape(5.dp)
                ) {
                    Text(text = "Send Email")
                }

                Spacer(modifier = Modifier.height(10.dp))


                //SHARE
                OutlinedButton(
                    onClick = {},
                    modifier = Modifier.align(alignment = Alignment.CenterHorizontally).width(200.dp),
                    shape = RoundedCornerShape(5.dp)
                ) {
                    Text(text = "Share")
                }

                Spacer(modifier = Modifier.height(10.dp))


                //CAMERA
                OutlinedButton(
                    onClick = {},
                    modifier = Modifier.align(alignment = Alignment.CenterHorizontally).width(200.dp),
                    shape = RoundedCornerShape(5.dp)
                ) {
                    Text(text = "Camera")
                }

                Spacer(modifier = Modifier.height(10.dp))


                Text(
                    text = "Tip: Intents help your app perform actions outside its boundary.",
                    fontSize = 15.sp
                )











            }
        }
    )

    //End of scaffold





}


@Preview(showBackground = true)
@Composable
fun IntentScreenPreview(){

    IntentScreen()
}
