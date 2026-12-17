package com.example.gozzalxan.ui.theme


data class PersonModel(
    val id:        Int,
    val name: String,
    val image: String
)

val PersonList = listOf(
    PersonModel(id = 0, name ="Gozzal", image = "https://picsum.photos/id/53/500/800") ,
    PersonModel(id = 1, name ="Tumaris", image = "https://picsum.photos/id/63/500/800"),
PersonModel(id = 2, name ="Aybek", image = "https://picsum.photos/id/73/500/800"),
PersonModel(id = 3, name ="Ulzi", image = "https://picsum.photos/id/83/500/800"),
PersonModel(id = 4, name ="Asad", image = "https://picsum.photos/id/93/500/800"),
PersonModel(id = 5, name ="Gulpash", image = "https://picsum.photos/id/43/500/800")
)
