//
//package com.example.gozzalxan
//
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.compose.foundation.background
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material3.*
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Brush
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.style.TextAlign
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.navigation.NavController
//import androidx.navigation.compose.NavHost
//import androidx.navigation.compose.composable
//import androidx.navigation.compose.rememberNavController
//import androidx.navigation.toRoute
//import kotlinx.serialization.Serializable
//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        setContent {
//            MaterialTheme {
//                AppNavigation()
//            }
//        }
//    }
//}
//
//@Serializable
//object First
//
//@Serializable
//data class Second(
//    val fullname: String
//)
//
//data class Student(
//    val name: String,
//    val fullname: String,
//    val info: String
//)
//
//val studentList = listOf(
//    Student(
//        name = "Gozzal",
//        fullname = "KULEKEEVA GOZZAL",
//        info = "Go'zal va samimiy inson ❤️"
//    ),
//    Student(
//        name = "Tumaris",
//        fullname = "KURALBAEVA TUMARIS",
//        info = "Doimo kulib yuradigan inson 🌸"
//    ),
//    Student(
//        name = "Gulbanu",
//        fullname = "KEUNUMJAEVA GULBANU",
//        info = "Mehribon va ajoyib inson 💗"
//    )
//)
//
//@Composable
//fun AppNavigation() {
//
//    val navController = rememberNavController()
//
//    NavHost(
//        navController = navController,
//        startDestination = First
//    ) {
//
//        composable<First> {
//            FirstPage(navController)
//        }
//
//        composable<Second> { backStackEntry ->
//
//            val fullname =
//                backStackEntry.toRoute<Second>().fullname
//
//            val student = studentList.find {
//                it.fullname == fullname
//            }
//
//            SecondPage(
//                navController = navController,
//                student = student
//            )
//        }
//    }
//}
//
//@Composable
//fun FirstPage(navController: NavController) {
//
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(
//                Brush.verticalGradient(
//                    colors = listOf(
//                        Color(0xFFFFD6E7),
//                        Color(0xFFE8D9FF),
//                        Color(0xFFFFEEF5)
//                    )
//                )
//            ),
//        contentAlignment = Alignment.Center
//    ) {
//
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(24.dp),
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//
//            Spacer(modifier = Modifier.height(45.dp))
//
//            Text(
//                text = "OUR BEAUTIFUL WORLD 💗",
//                fontSize = 25.sp,
//                fontWeight = FontWeight.ExtraBold,
//                color = Color(0xFF8E3268),
//                textAlign = TextAlign.Center
//            )
//
//            Spacer(modifier = Modifier.height(12.dp))
//
//            Text(
//                text = "Bir insonni tanlang ✨",
//                fontSize = 17.sp,
//                color = Color(0xFF854D70)
//            )
//
//            Spacer(modifier = Modifier.height(35.dp))
//
//            LazyColumn(
//                verticalArrangement = Arrangement.spacedBy(18.dp)
//            ) {
//
//                items(studentList.size) { index ->
//
//                    val student = studentList[index]
//
//                    Card(
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .clickable {
//                                navController.navigate(
//                                    Second(student.fullname)
//                                )
//                            },
//                        shape = RoundedCornerShape(25.dp),
//                        colors = CardDefaults.cardColors(
//                            containerColor = Color.White
//                        ),
//                        elevation = CardDefaults.cardElevation(
//                            defaultElevation = 8.dp
//                        )
//                    ) {
//
//                        Row(
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .padding(22.dp),
//                            verticalAlignment = Alignment.CenterVertically
//                        ) {
//
//                            Text(
//                                text = listOf("🌸", "🦋", "💗")[index],
//                                fontSize = 35.sp
//                            )
//
//                            Spacer(modifier = Modifier.width(18.dp))
//
//                            Column(
//                                modifier = Modifier.weight(1f)
//                            ) {
//
//                                Text(
//                                    text = student.name,
//                                    fontSize = 22.sp,
//                                    fontWeight = FontWeight.Bold,
//                                    color = Color(0xFF9B4776)
//                                )
//
//                                Text(
//                                    text = "Batafsil ko'rish",
//                                    fontSize = 13.sp,
//                                    color = Color.Gray
//                                )
//                            }
//
//                            Text(
//                                text = "➜",
//                                fontSize = 25.sp,
//                                color = Color(0xFFCE75A5)
//                            )
//                        }
//                    }
//                }
//            }
//
//            Spacer(modifier = Modifier.weight(1f))
//
//            Text(
//                text = "Made with love 💕",
//                color = Color(0xFF9B4776),
//                fontSize = 15.sp
//            )
//
//            Spacer(modifier = Modifier.height(15.dp))
//        }
//    }
//}
//
//@Composable
//fun SecondPage(
//    navController: NavController,
//    student: Student?
//) {
//
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(
//                Brush.verticalGradient(
//                    colors = listOf(
//                        Color(0xFFFFD6E7),
//                        Color(0xFFE7D9FF),
//                        Color(0xFFFFF0F5)
//                    )
//                )
//            ),
//        contentAlignment = Alignment.Center
//    ) {
//
//        Column(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(25.dp),
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//
//            Text(
//                text = "💗",
//                fontSize = 75.sp
//            )
//
//            Spacer(modifier = Modifier.height(25.dp))
//
//            Card(
//                modifier = Modifier.fillMaxWidth(),
//                shape = RoundedCornerShape(30.dp),
//                colors = CardDefaults.cardColors(
//                    containerColor = Color.White
//                ),
//                elevation = CardDefaults.cardElevation(
//                    defaultElevation = 10.dp
//                )
//            ) {
//
//                Column(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(28.dp),
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//
//                    Text(
//                        text = "WELCOME ✨",
//                        fontSize = 18.sp,
//                        color = Color(0xFFD477A8),
//                        fontWeight = FontWeight.Bold
//                    )
//
//                    Spacer(modifier = Modifier.height(25.dp))
//
//                    Text(
//                        text = student?.fullname ?: "Unknown",
//                        fontSize = 25.sp,
//                        fontWeight = FontWeight.ExtraBold,
//                        color = Color(0xFF9B4776),
//                        textAlign = TextAlign.Center
//                    )
//
//                    Spacer(modifier = Modifier.height(20.dp))
//
//                    HorizontalDivider(
//                        color = Color(0xFFFFD6E7),
//                        thickness = 2.dp
//                    )
//
//                    Spacer(modifier = Modifier.height(20.dp))
//
//                    Text(
//                        text = student?.info ?: "",
//                        fontSize = 18.sp,
//                        color = Color(0xFF80546C),
//                        textAlign = TextAlign.Center
//                    )
//
//                    Spacer(modifier = Modifier.height(20.dp))
//
//                    Text(
//                        text = "You are special! 💕",
//                        fontSize = 17.sp,
//                        color = Color(0xFFD477A8)
//                    )
//                }
//            }
//
//            Spacer(modifier = Modifier.height(35.dp))
//
//            Button(
//                onClick = {
//                    navController.popBackStack()
//                },
//                colors = ButtonDefaults.buttonColors(
//                    containerColor = Color(0xFFB85C91)
//                ),
//                shape = RoundedCornerShape(20.dp),
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(55.dp)
//            ) {
//                Text(
//                    text = "← ORQAGA QAYTISH",
//                    fontSize = 16.sp,
//                    fontWeight = FontWeight.Bold
//                )
//            }
//        }
//    }
//}









package com.example.gozzalxan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import coil3.compose.AsyncImage
import com.example.gozzalxan.ui.theme.PersonList
import com.example.gozzalxan.ui.theme.PersonModel

import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavigation()
        }
    }
}

@Serializable
object First

@Serializable
data class Second(val name: String)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = First
    ) {
        composable<First> {
            FirstPage(navController = navController)
        }
        composable<Second> { backEntry ->
            val name = backEntry.toRoute<Second>().name
            SecondPage(navController = navController, name = name)
        }
    }
}

@Composable
fun FirstPage(navController: NavController) {
    Scaffold() { innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            items(items = PersonList) {
                PersonCard(it, navController)
            }
        }
    }
}

@Composable
fun PersonCard(person: PersonModel, navController: NavController) {
    Row(modifier = Modifier.clickable() {
        navController.navigate(Second(name = person.name))
    }) {
        AsyncImage(
            person.image,
            contentDescription = null
        )
        Text(person.name)
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecondPage(navController: NavController, name: String) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        },
        topBar = {
            TopAppBar(
                title = { Text(name) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                },
                actions = {
                    Icon(Icons.Default.Search, contentDescription = null)
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {}
    }
}
















//
//@Serializable
//object First
//
//@Serializable
//data class Second(val name: String)
//
//@Composable
//fun AppNavigation(){
//    val navController = rememberNavController()
//    NavHost(
//        navController = navController,
//        startDestination = First
//    ) {
//        composable<First> {
//            FirstPage(navController = navController)
//        }
//        composable<Second> {backEntry->
//            val name = backEntry.toRoute<Second>().name
//            SecondPage(navController = navController, name = name)
//        }
//    }
//}
//
//@Composable
//fun FirstPage(navController: NavController) {
//    LazyColumn() {
//        items(items = namesList){
//            Text(it, modifier= Modifier.clickable(){
//                navController.navigate(Second(name = it))
//            } )
//        }
//    }
//}
//
//
//
//
//val namesList = listOf("Gulbanu", "Durdana",)
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun SecondPage(navController: NavController, name: String) {
//    Scaffold(
//        floatingActionButton = {
//            FloatingActionButton(onClick = {}) {
//                Icon(Icons.Default.Add, contentDescription = null)
//            }
//        },
//        topBar = {
//            TopAppBar(
//                title = { Text(name) },
//                navigationIcon = {
//                    IconButton(onClick = { navController.popBackStack() }) {
//                        Icon(Icons.Default.ArrowBack, contentDescription = null)
//                    }
//                },
//                actions = {
//                    Icon(Icons.Default.Search, contentDescription = null)
//                }
//            )
//        }
//    ) { innerPadding ->
//        Column(
//            modifier = Modifier.padding(innerPadding)
//        ) {}
//    }
//}

