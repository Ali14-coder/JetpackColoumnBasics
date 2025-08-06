package vcmsa.projects.jetpackcoloumnbasics


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.Face
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import vcmsa.projects.jetpackcoloumnbasics.ui.theme.JetpackColoumnBasicsTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackColoumnBasicsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    //LazyNameList()
                    //InteractiveToDoList()
                    InteractiveTodoListv2()
                }
            }
        }
    }
}


    @Composable
    fun LazyNameList(modifier: Modifier = Modifier) {
        //We still have our list of 100 names.
        val names = List(100) { "User Number ${it + 1}" }


        //LazyColumn to load a few items ata time
        LazyColumn(modifier = modifier) {
            items(names) { name ->
                Text(
                    text = name,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }


    @Composable
    fun InteractiveToDoList(modifier: Modifier = Modifier) {
        val todoItems by remember {
            mutableStateOf(
                listOf(
                    "Learn Jetpack Compose",
                    "Learn Godot",
                    "Finish Game Project",
                    "Finish App Project"
                )
            )
        }


        var selectedItem by remember { mutableStateOf("") }


        LazyColumn(modifier = modifier) {
            items(todoItems) { item ->
                val background = if (item == selectedItem) {
                    Color.Red
                } else {
                    Color.Transparent
                }
                Text(
                    text = item,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(background)
                        .clickable { selectedItem = item }
                        .background(background)
                        .padding(16.dp)
                )
            }


        }
    }


data class TodoItem(val text: String, var isComplete:Boolean=false)

@Composable
fun InteractiveTodoListv2(modifier:Modifier = Modifier) {
    //2. Update state to use a list of our new TodoItem objects
    var todoItems by remember {
        mutableStateOf(
            listOf(
                TodoItem("Buy milk"),
                TodoItem("Read your Bible"),
                TodoItem("Walk the dog"),
                TodoItem("Learn Jetpack Compose"),
                TodoItem("Do laundr"),
                TodoItem("Call mom")
            )
        )
    }
    LazyColumn(modifier = modifier.padding(8.dp)) {
        items(todoItems) { item ->
            TodoRow(
                item = item,
                onItemClicked = { clickedItem ->
                    //3. The logic to toggle the 'isComplete' state
                    todoItems = todoItems.map {
                        if (it.text == clickedItem.text) {
                            it.copy(isComplete = !it.isComplete)
                        } else {
                            it
                        }
                    }

                }
            )
        }
    }
}

@Composable
fun TodoRow(
    item: TodoItem,
    onItemClicked: (TodoItem) -> Unit,
    modifier: Modifier = Modifier
){
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical =8.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        //The text now changes based on the completion state
        Text(
            text = item.text,
            style = LocalTextStyle.current.copy(
                textDecoration = if (item.isComplete)
                TextDecoration.LineThrough else null
            ),
            color = if (item.isComplete) Color.Gray else Color.Black,
            modifier = Modifier.weight(1f)
            //Text takes up most of the space
        )

        //The button to toggle the state
        IconButton(onClick = {onItemClicked(item)}){
            Icon(
                imageVector = if (item.isComplete) Icons.Default.CheckCircle
                else Icons.Outlined.Face,
                contentDescription = "Toggle completion",
                tint = if (item.isComplete) Color.Green else Color.Gray
            )
    }
}
}