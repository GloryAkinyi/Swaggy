package com.glory.swaggy.ui.screens.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.glory.swaggy.R
import com.glory.swaggy.ui.theme.newYellow

@Composable
fun DashboardScreen2(navController: NavController){
    Column(
        modifier = Modifier.fillMaxSize()
    ){



        //Card
        Card(
            modifier = Modifier.fillMaxWidth().height(450.dp),
            shape = RoundedCornerShape(bottomStart = 60.dp),
            colors = CardDefaults.cardColors(newYellow)
        ){

            Column(modifier = Modifier.padding(30.dp)){
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "",
                        tint = Color.White
                    )
                }//end

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "CryptoCurrency",
                    fontSize = 25.sp,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Landing Page",
                    fontSize = 25.sp,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(modifier = Modifier.height(20.dp))

                //Row

                Row(
                    horizontalArrangement = Arrangement.Center
                ){
                    Image(
                        painter = painterResource(R.drawable.shopping),
                        contentDescription = "",
                        modifier = Modifier.height(30.dp).width(30.dp)
                    )

                    Spacer(modifier = Modifier.width(20.dp))

                    Text(
                        text = "Samantha",
                        fontSize = 15.sp,
                        color = Color.White
                    )
                }
                //End of row

                Spacer(modifier = Modifier.height(10.dp))

                //Row
                Row {

                    Text(
                        text = "An e-commerce platform is a software system that allows businesses to create and manage online stores. These platforms handle various aspects of online retail, including product listings, payment processing, order management, and customer service. Popular e-commerce platforms ",
                        fontSize = 15.sp,
                        color = Color.White,
                        modifier = Modifier.width(200.dp)
                    )

                    Spacer(modifier = Modifier.width(40.dp))


                    Image(
                        painter = painterResource(R.drawable.shopping),
                        contentDescription = "",
                        modifier = Modifier.height(250.dp).width(60.dp).offset(y= 60.dp),
                        contentScale = ContentScale.FillHeight
                    )
                }
                //End of Row

            }
            //End of column

        }

        //End of card

        Spacer(modifier = Modifier.height(20.dp))

        //Row
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ){

            Spacer(modifier = Modifier.width(40.dp))


            //Column
            Column (
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Image(
                    painter = painterResource(R.drawable.img_7),
                    contentDescription = "",
                    modifier = Modifier.height(30.dp).width(30.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Samantha",
                    fontSize = 15.sp
                )
                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Samantha",
                    fontSize = 12.sp
                )
            }
            //End
            Spacer(modifier = Modifier.width(50.dp))


            //Column
            Column (
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Image(
                    painter = painterResource(R.drawable.img_7),
                    contentDescription = "",
                    modifier = Modifier.height(30.dp).width(30.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Samantha",
                    fontSize = 15.sp
                )
                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Samantha",
                    fontSize = 12.sp
                )
            }
            //End

            Spacer(modifier = Modifier.width(50.dp))

            //Column
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Image(
                    painter = painterResource(R.drawable.img_7),
                    contentDescription = "",
                    modifier = Modifier.height(30.dp).width(30.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Samantha",
                    fontSize = 15.sp
                )
                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Samantha",
                    fontSize = 15.sp
                )
            }
            //End

        }

        //End of row




        Spacer(modifier = Modifier.height(40.dp))

        //Row
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ){

            Spacer(modifier = Modifier.width(40.dp))


            //Column
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Image(
                    painter = painterResource(R.drawable.img_7),
                    contentDescription = "",
                    modifier = Modifier.height(30.dp).width(30.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Samantha",
                    fontSize = 15.sp
                )
                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Samantha",
                    fontSize = 12.sp
                )
            }
            //End
            Spacer(modifier = Modifier.width(50.dp))


            //Column
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(R.drawable.img_7),
                    contentDescription = "",
                    modifier = Modifier.height(30.dp).width(30.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Samantha",
                    fontSize = 15.sp
                )
                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Samantha",
                    fontSize = 12.sp
                )
            }
            //End

            Spacer(modifier = Modifier.width(50.dp))

            //Column
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Image(
                    painter = painterResource(R.drawable.img_7),
                    contentDescription = "",
                    modifier = Modifier.height(30.dp).width(30.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Samantha",
                    fontSize = 15.sp
                )
                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Samantha",
                    fontSize = 15.sp
                )
            }
            //End

        }

        //End of row






    }

}

@Preview(showBackground = true)
@Composable
fun DashboardScreen2Preview(){

    DashboardScreen2(rememberNavController())
}
