package com.zhchmmx.welearn.ui.screeen

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.FloatingActionButtonMenu
import androidx.compose.material3.FloatingActionButtonMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleFloatingActionButton
import androidx.compose.material3.ToggleFloatingActionButtonDefaults.animateIcon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.zhchmmx.welearn.resources.Res
import com.zhchmmx.welearn.resources.uploadDocument
import org.jetbrains.compose.resources.stringResource

@Composable
fun DocumentsScreen(
    modifier: Modifier = Modifier,
) {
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

    ) { innerPadding ->
        DocumentsScreenContent(modifier = Modifier.padding(innerPadding))
    }
}

@Composable
fun DocumentsScreenContent(
    modifier: Modifier = Modifier,
) {

}
