package me.nicolas.instagram

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import me.nicolas.instagram.Model.Post
import me.nicolas.instagram.Model.Story
import me.nicolas.instagram.ui.theme.InstagramTheme
import coil.compose.AsyncImage
import me.nicolas.instagram.ui.components.PostCard
import me.nicolas.instagram.ui.screens.FeedScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            //val post = Post(12, "Nicolas", "hola", "mundo", 4, "mi mundo", true)
            //println(post)
           // val post2 = post.copy(isLiked = false)
            //println(post2)
            //val list = listOf(post, post2)
            //BasicFeedList(posts = list)

            FeedScreen()
        }
    }
}

@Composable
fun BasicFeedList(posts: List<Post>){
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text(
                text = "- Inicio del Feed -",
                modifier = Modifier.padding(16.dp) // Opcional: para que no esté pegado a los bordes
            )
        }
        items(
            items = posts,
            key = {post -> post.id}
        ){
            post ->
            PostCard(post = post)
        }
    }
}

@Composable
fun FeedWithIndex(posts: List<Post>) {
    LazyColumn {
        itemsIndexed(posts){
            index, post -> Text("Post #$index: ${post.username}")
        }
    }
}



@Composable
fun StoriesRow(stories: List<Story>){
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ){
        items(items = stories,
            key = {story -> story.id}
            ){
            story ->
            StoryItem(story=story)
        }

    }
}

@Composable
fun StoryItem(story:Story){
    val borderBrush = if (!story.hasSeen){
        Brush.linearGradient(
            colors = listOf(
                Color(0xFFf09433),
                Color(0xFFdc2743),
                Color(0xFFbc1888)
            )
        )
    }else {
        SolidColor(Color.LightGray)
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(70.dp)
    ){
        Box(
            modifier = Modifier
                .size(64.dp)
                .border(
                    width = 2.dp,
                    brush = borderBrush,
                    shape = CircleShape
                )
                .padding(3.dp),
            contentAlignment = Alignment.Center
        ){
            AsyncImage(
                model = story.profileImageUrl,
                contentDescription = story.userName,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(Modifier.height(4.dp))
        Text(
            text = story.userName,
            fontSize = 11.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
