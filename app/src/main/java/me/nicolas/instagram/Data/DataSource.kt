package me.nicolas.instagram.Data

import me.nicolas.instagram.Model.Post
import me.nicolas.instagram.Model.Story

object DataSource{
    fun getPosts(): List<Post> = listOf(
        Post(
            id = 1,
            username = "android_developer",
            profileImageUrl = "https://picsum.photos/seed/user1/200/200",
            imageUrl = "https://picsum.photos/seed/post1/800/800",
            likes = 1_204,
            caption = "Explorando Jetpack Compose 🚀 #Android #Kotlin",
            isLiked = false
        ),
        Post(
            id = 2,
            username = "kotlin_ninja",
            profileImageUrl = "https://picsum.photos/seed/user2/200/200",
            imageUrl = "https://picsum.photos/seed/post2/800/800",
            likes = 847,
            caption = "Data classes son la mejor feature de Kotlin ❤️",
            isLiked = true
        ),

        Post(
            id = 3,
            username = "compose_ui",
            profileImageUrl = "https://picsum.photos/seed/user3/200/200",
            imageUrl = "https://picsum.photos/seed/post3/800/800",
            likes = 3_456,
            caption = "Material3 + Compose = perfecta combinación 🎨",
            isLiked = true
        ),

        Post(
            id = 4,
            username = "google_devs",
            profileImageUrl = "https://picsum.photos/seed/user4/200/200",
            imageUrl = "https://picsum.photos/seed/post4/800/800",
            likes = 12_891,
            caption = "Android 15 trae increíbles mejoras de performance! 📱",
            isLiked = true
        ),

        Post(
            id = 5,
            username = "mobile_craft",
            profileImageUrl = "https://picsum.photos/seed/user5/200/200",
            imageUrl = "https://picsum.photos/seed/post5/800/800",
            likes = 629,
            caption = "LazyColumn vs RecyclerView: ¿cuál prefieres? 🤔",
            isLiked = false
        ),

        Post(
            id = 6,
            username = "ux_android",
            profileImageUrl = "https://picsum.photos/seed/user6/200/200",
            imageUrl = "https://picsum.photos/seed/post6/800/800",
            likes = 2_103,
            caption = "Animaciones fluidas con animateAsState 💫",
            isLiked = true
        ),

        Post(
            id = 7,
            username = "dev_colombia",
            profileImageUrl = "https://picsum.photos/seed/user7/200/200",
            imageUrl = "https://picsum.photos/seed/post7/800/800",
            likes = 445,
            caption = "Coil hace super fácil cargar imágenes en Compose 🖼️",
            isLiked = false
        ),

        Post(
            id = 8,
            username = "jetpack_master",
            profileImageUrl = "https://picsum.photos/seed/user8/200/200",
            imageUrl = "https://picsum.photos/seed/post8/800/800",
            likes = 1_532,
            caption = "StateFlow + Compose simplifica muchísimo el estado 🔥",
            isLiked = true
        ),

        Post(
            id = 9,
            username = "android_studio",
            profileImageUrl = "https://picsum.photos/seed/user9/200/200",
            imageUrl = "https://picsum.photos/seed/post9/800/800",
            likes = 4_875,
            caption = "Nuevas herramientas en Android Studio 🚀",
            isLiked = true
        ),

        Post(
            id = 10,
            username = "compose_world",
            profileImageUrl = "https://picsum.photos/seed/user10/200/200",
            imageUrl = "https://picsum.photos/seed/post10/800/800",
            likes = 980,
            caption = "Jetpack Compose hace el UI más divertido 🎨",
            isLiked = false
        )
    )

    fun getStories(): List<Story> = listOf(
        Story(1,
            "Tu historia",
            "",
            hasSeen = false),
        Story(2,"android_dev",
            "https://picsum.photos/seed/s2/200/200",
            hasSeen = true
        ),

        Story(
            3,
            "kotlin_fan",
            "https://picsum.photos/seed/s3/200/200",
            hasSeen = false
        ),

        Story(
            4,
            "google_io",
            "https://picsum.photos/seed/s4/200/200",
            hasSeen = true
        ),
        Story(
            5,
            "compose_master",
            "https://picsum.photos/seed/s5/200/200",
            hasSeen = false
        ),

        Story(
            6,
            "dev_latam",
            "https://picsum.photos/seed/s6/200/200",
            hasSeen = true
        ),

        Story(
            7,
            "android_ui",
            "https://picsum.photos/seed/s7/200/200",
            hasSeen = true
        )
    )
}