package com.zhchmmx.welearn.ui.screeen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButtonMenu
import androidx.compose.material3.FloatingActionButtonMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleFloatingActionButton
import androidx.compose.material3.ToggleFloatingActionButtonDefaults.animateIcon
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.zhchmmx.welearn.resources.Res
import com.zhchmmx.welearn.resources.documents
import com.zhchmmx.welearn.resources.uploadDocument
import com.zhchmmx.welearn.ui.viewmodel.DocumentViewModel
import org.jetbrains.compose.resources.stringResource

@Composable
fun DocumentsScreen(
    modifier: Modifier = Modifier,
) {
    val viewModel = viewModel { DocumentViewModel() }
    var expanded by remember { mutableStateOf(false) }
    Scaffold(
        floatingActionButton = {
            FloatingActionButtonMenu(
                expanded = expanded,
                button = {
                    ToggleFloatingActionButton(
                        checked = expanded,
                        onCheckedChange = { expanded = it }
                    ) {
                        val icon =
                            if (checkedProgress > 0.5f) Icons.Default.Close
                            else Icons.Default.Add
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            modifier = Modifier.animateIcon({ checkedProgress }),
                        )
                    }
                }
            ) {
                FloatingActionButtonMenuItem(
                    icon = {
                        Icon(
                            Icons.Default.UploadFile,
                            contentDescription = stringResource(Res.string.uploadDocument)
                        )
                    },
                    text = { Text(stringResource(Res.string.uploadDocument)) },
                    onClick = { TODO() }
                )
            }
        },
        topBar = { TopAppBar(title = { Text(stringResource(Res.string.documents)) }) }

    ) { innerPadding ->
        DocumentsScreenContent(
            modifier = Modifier.padding(innerPadding),
            viewModel = viewModel
        )
    }
}

@Composable
fun DocumentsScreenContent(
    modifier: Modifier = Modifier,
    viewModel: DocumentViewModel
) {
    LazyVerticalGrid(
        modifier = modifier.fillMaxSize(),
        columns = GridCells.Adaptive(180.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        items(
            items = viewModel.state.documents,
            key = { it.id }
        ) { document ->
            DocumentCard(title = document.title,
                lastOpenedAt = document.lastOpenedAt)
        }

    }
}

@Composable
fun DocumentCard(
    modifier: Modifier = Modifier,
    title: String,
    lastOpenedAt: String
) {
    Card(
        modifier = modifier
            .fillMaxSize(),
    ) {
        Column(
            modifier = modifier.padding(8.dp),
        ) {
            Text(
                title,
                style = MaterialTheme.typography.titleLarge
            )
            Text(lastOpenedAt,
                style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
@Preview(
    heightDp = 100,
    widthDp = 200
)
fun DocumentCardPreview() {
    DocumentCard(
        title = "Title",
        lastOpenedAt = "2026-10-01 12:30"
    )
}