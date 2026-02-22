package com.droidmaster.moviereviewapp.Screens

import androidx.compose.runtime.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.layout.*
import com.skydoves.landscapist.*
import com.skydoves.landscapist.coil3.*
@Composable
fun Auth() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .background(
                color = Color(0xFFFFFFFF),
            )
    ){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(
                    color = Color(0xFFFFFFFF),
                )
                .verticalScroll(rememberScrollState())
        ){
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color(0xFF0F0F0F),
                    )
                    .padding(vertical = 115.dp,horizontal = 24.dp,)
            ){
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .padding(bottom = 40.dp,)
                ){
                    CoilImage(
                        imageModel = {"https://storage.googleapis.com/tagjs-prod.appspot.com/v1/DIsoRqs6MD/ayiwfbgn_expires_30_days.png"},
                        imageOptions = ImageOptions(contentScale = ContentScale.Crop),
                        modifier = Modifier
                            .padding(bottom = 12.dp,)
                            .width(56.dp)
                            .height(56.dp)
                    )
                    Column(
                        modifier = Modifier
                            .padding(bottom = 12.dp,)
                            .padding(bottom = 1.dp,end = 19.dp,)
                    ){
                        Text("Welcome Back",
                            color = Color(0xFFF2F2F2),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Column(
                        modifier = Modifier
                            .padding(bottom = 1.dp,)
                    ){
                        Text("Sign in to your account",
                            color = Color(0xFF8C8C8C),
                            fontSize = 14.sp,
                        )
                    }
                }
                Column(
                    modifier = Modifier
                        .padding(bottom = 24.dp,)
                        .fillMaxWidth()
                ){
                    Column(
                        modifier = Modifier
                            .padding(bottom = 16.dp,)
                            .fillMaxWidth()
                    ){
                        Column(
                            modifier = Modifier
                                .padding(bottom = 6.dp,)
                                .fillMaxWidth()
                                .padding(bottom = 1.dp,)
                        ){
                            Text("Email",
                                color = Color(0xFF8C8C8C),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                        Column(
                            modifier = Modifier
                                .border(
                                    width = 1.dp,
                                    color = Color(0xFF292929),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .clip(shape = RoundedCornerShape(12.dp))
                                .fillMaxWidth()
                                .background(
                                    color = Color(0xFF1A1A1A),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .padding(top = 15.dp,bottom = 16.dp,start = 17.dp,end = 17.dp,)
                        ){
                            Text("your@email.com",
                                color = Color(0xFF8C8C8C),
                                fontSize = 14.sp,
                            )
                        }
                    }
                    Column(
                        modifier = Modifier
                            .padding(bottom = 16.dp,)
                            .fillMaxWidth()
                    ){
                        Column(
                            modifier = Modifier
                                .padding(bottom = 6.dp,)
                                .fillMaxWidth()
                                .padding(bottom = 1.dp,)
                        ){
                            Text("Password",
                                color = Color(0xFF8C8C8C),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .border(
                                    width = 1.dp,
                                    color = Color(0xFF292929),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .clip(shape = RoundedCornerShape(12.dp))
                                .fillMaxWidth()
                                .background(
                                    color = Color(0xFF1A1A1A),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .padding(vertical = 14.dp,horizontal = 17.dp,)
                        ){
                            Column(
                                modifier = Modifier
                                    .padding(end = 15.dp,)
                                    .weight(1f)
                                    .padding(bottom = 1.dp,)
                            ){
                                Text("••••••••",
                                    color = Color(0xFF8C8C8C),
                                    fontSize = 14.sp,
                                )
                            }
                            CoilImage(
                                imageModel = {"https://storage.googleapis.com/tagjs-prod.appspot.com/v1/DIsoRqs6MD/0p7btnxs_expires_30_days.png"},
                                imageOptions = ImageOptions(contentScale = ContentScale.Crop),
                                modifier = Modifier
                                    .width(18.dp)
                                    .height(18.dp)
                            )
                        }
                    }
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clip(shape = RoundedCornerShape(12.dp))
                            .fillMaxWidth()
                            .background(
                                color = Color(0xFFF10E34),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clickable { println("Pressed!") }
                            .padding(vertical = 14.dp,)
                    ){
                        Text("Sign In",
                            color = Color(0xFFFFFFFF),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(bottom = 24.dp,)
                        .fillMaxWidth()
                ){
                    Column(
                        modifier = Modifier
                            .padding(end = 12.dp,)
                            .height(1.dp)
                            .weight(1f)
                            .background(
                                color = Color(0xFF292929),
                            )
                    ){
                    }
                    Column(
                        modifier = Modifier
                            .padding(end = 12.dp,)
                            .padding(bottom = 1.dp,)
                    ){
                        Text("or continue with",
                            color = Color(0xFF8C8C8C),
                            fontSize = 11.sp,
                        )
                    }
                    Column(
                        modifier = Modifier
                            .height(1.dp)
                            .weight(1f)
                            .background(
                                color = Color(0xFF292929),
                            )
                    ){
                    }
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(bottom = 32.dp,)
                        .fillMaxWidth()
                ){
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .padding(end = 12.dp,)
                            .border(
                                width = 1.dp,
                                color = Color(0xFF292929),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clip(shape = RoundedCornerShape(12.dp))
                            .weight(1f)
                            .background(
                                color = Color(0xFF1A1A1A),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clickable { println("Pressed!") }
                            .padding(vertical = 13.dp,)
                    ){
                        Text("Google",
                            color = Color(0xFFF2F2F2),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .padding(end = 12.dp,)
                            .border(
                                width = 1.dp,
                                color = Color(0xFF292929),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clip(shape = RoundedCornerShape(12.dp))
                            .weight(1f)
                            .background(
                                color = Color(0xFF1A1A1A),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clickable { println("Pressed!") }
                            .padding(vertical = 13.dp,)
                    ){
                        Text("Apple",
                            color = Color(0xFFF2F2F2),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = Color(0xFF292929),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clip(shape = RoundedCornerShape(12.dp))
                            .weight(1f)
                            .background(
                                color = Color(0xFF1A1A1A),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clickable { println("Pressed!") }
                            .padding(vertical = 13.dp,)
                    ){
                        Text("X",
                            color = Color(0xFFF2F2F2),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ){
                    Text("Don't have an account? ",
                        color = Color(0xFF8C8C8C),
                        fontSize = 14.sp,
                        modifier = Modifier
                            .padding(end = 6.dp,)
                    )
                    Column(
                        modifier = Modifier
                            .padding(bottom = 1.dp,)
                    ){
                        Text("Sign Up",
                            color = Color(0xFFF10E34),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }
        }
    }
}