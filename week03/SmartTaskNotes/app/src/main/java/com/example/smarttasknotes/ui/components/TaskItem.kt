package com.example.smarttasknotes.ui.components

import android.R.attr.text
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.smarttasknotes.data.mock.MockDataFactory
import com.example.smarttasknotes.data.model.TaskNoteType
import com.example.smarttasknotes.ui.example.TextDecorationStyle

@Composable
fun TaskItem(
    item: TaskNoteType.Task,
    modifier: Modifier = Modifier) {

    Card (modifier = Modifier.fillMaxWidth()){
        Column(modifier = Modifier.padding(all = 8.dp)) {
            Text(text = "✅ ${item.title}",
                style = MaterialTheme.typography.bodyLarge,
                textDecoration = if (item.done) TextDecoration.LineThrough else TextDecoration.None)
            Text(text = "📅 ${item.dueDate}",
                style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Preview
@Composable
private fun TaskItemPreview() {
    val item = MockDataFactory.getDataList().filterIsInstance<TaskNoteType.Task>();
    TaskItem(item = item[0])
    TaskItem(item = item[1])
}