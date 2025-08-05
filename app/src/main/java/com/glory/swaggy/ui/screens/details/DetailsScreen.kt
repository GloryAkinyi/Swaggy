package com.glory.swaggy.ui.screens.details

import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.glory.swaggy.ui.theme.newYellow
import com.glory.swaggy.ui.theme.newYellow1
import com.glory.swaggy.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(navController: NavController) {

    //Scaffold

    var selectedIndex by remember { mutableStateOf(0) }

    Scaffold(


        //TopBar
        topBar = {
            TopAppBar(
                title = { Text("Other Products") },
                navigationIcon = {
                    IconButton(onClick = { /* Handle back/nav */ }) {
                        Icon(Icons.Default.Menu, contentDescription = "Back")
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
            ) {

                Spacer(modifier = Modifier.height(10.dp))


                // Search Bar
                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    placeholder = { Text("Search products, categories...") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Categories",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 20.dp)
                )

                Spacer(modifier = Modifier.height(5.dp))

                Row(
                    modifier = Modifier.padding(start = 20.dp)
                ){
                    Button(
                        onClick ={},
                        colors = ButtonDefaults.buttonColors(Color.Black)
                    ) {
                        Text(text = "Shoes")
                    }
                    Spacer(modifier = Modifier.width(5.dp))
                    Button(
                        onClick ={},
                        colors = ButtonDefaults.buttonColors(Color.Black)

                    ) {
                        Text(text = "Watches")
                    }
                    Spacer(modifier = Modifier.width(5.dp))
                    Button(
                        onClick ={},
                        colors = ButtonDefaults.buttonColors(Color.Black)
                    ) {
                        Text(text = "Shirts")
                    }
                    Spacer(modifier = Modifier.width(5.dp))
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Trending",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 20.dp)
                )

                Spacer(modifier = Modifier.height(5.dp))

                //Row
               Row(
                   modifier = Modifier
                       .padding(start = 20.dp, end = 20.dp)
                       .horizontalScroll(rememberScrollState())
               ){

                   //card
                   Card(
                       modifier = Modifier
                           .width(200.dp)
                           .height(250.dp),
                       elevation = CardDefaults.cardElevation(5.dp)
                   ){
                       Image(
                           painter = painterResource(R.drawable.img_2),
                           contentDescription = "",
                           modifier = Modifier.height(150.dp).fillMaxWidth(),
                           contentScale = ContentScale.FillWidth
                       )
                       Spacer(modifier = Modifier.height(10.dp))

                       Text(
                           text = "Stylish Sneakers",
                           fontSize = 20.sp,
                           fontWeight = FontWeight.Bold,
                           modifier = Modifier.padding(start = 10.dp)
                       )
                       Spacer(modifier = Modifier.height(10.dp))

                       Text(
                           text = "KES.3400",
                           fontSize = 15.sp,
                           modifier = Modifier.padding(start = 10.dp)
                       )


                   }
                   //end of card
                   Spacer(modifier = Modifier.width(10.dp))




                   //card
                   Card(
                       modifier = Modifier
                           .width(200.dp)
                           .height(250.dp),
                       elevation = CardDefaults.cardElevation(5.dp)
                   ){
                       Image(
                           painter = painterResource(R.drawable.img_2),
                           contentDescription = "",
                           modifier = Modifier.height(150.dp).fillMaxWidth(),
                           contentScale = ContentScale.FillWidth
                       )
                       Spacer(modifier = Modifier.height(10.dp))

                       Text(
                           text = "Stylish Sneakers",
                           fontSize = 20.sp,
                           fontWeight = FontWeight.Bold,
                           modifier = Modifier.padding(start = 10.dp)
                       )
                       Spacer(modifier = Modifier.height(10.dp))

                       Text(
                           text = "KES.3400",
                           fontSize = 15.sp,
                           modifier = Modifier.padding(start = 10.dp)
                       )


                   }
                   //end of card
                   Spacer(modifier = Modifier.width(10.dp))




                   //card
                   Card(
                       modifier = Modifier
                           .width(200.dp)
                           .height(250.dp),
                       elevation = CardDefaults.cardElevation(5.dp)
                   ){
                       Image(
                           painter = painterResource(R.drawable.img_2),
                           contentDescription = "",
                           modifier = Modifier.height(150.dp).fillMaxWidth(),
                           contentScale = ContentScale.FillWidth
                       )
                       Spacer(modifier = Modifier.height(10.dp))

                       Text(
                           text = "Stylish Sneakers",
                           fontSize = 20.sp,
                           fontWeight = FontWeight.Bold,
                           modifier = Modifier.padding(start = 10.dp)
                       )
                       Spacer(modifier = Modifier.height(10.dp))

                       Text(
                           text = "KES.3400",
                           fontSize = 15.sp,
                           modifier = Modifier.padding(start = 10.dp)
                       )


                   }
                   //end of card
                   Spacer(modifier = Modifier.width(10.dp))


               }
                //End of Row






            }
        }
    )

    //End of scaffold




}

@Preview(showBackground = true)
@Composable
fun DetailsScreenPreview() {

    DetailsScreen(rememberNavController())
}

