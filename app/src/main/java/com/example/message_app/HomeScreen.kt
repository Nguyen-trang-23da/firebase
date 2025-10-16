package com.example.message_app
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.message_app.ui.theme.Message_AppTheme
import com.google.firebase.Firebase
import com.google.firebase.database.database

@Composable
fun HomeScreen() {
    val database = Firebase.database
    val myRef = database.getReference()


    var text by remember { mutableStateOf("")}
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("Type Something") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = { myRef.setValue(text) }) {
                Text("Submit")
            }
        }
    }
}

//@Composable
//fun ShowComponent(modifier: Modifier = Modifier) {
//    var text by remember { mutableStateOf("")}
//    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
//        Column(
//            modifier = Modifier.padding(16.dp),
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            TextField(
//                value = text,
//                onValueChange = { text = it },
//                label = { Text("Type Something") },
//                modifier = Modifier.fillMaxWidth()
//            )
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            Button(onClick = {  }) {
//                Text("Submit")
//            }
//        }
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun ComponentPreview() {
//    Message_AppTheme {
//        ShowComponent()
//    }
//}
