@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.calculator

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.sp

@Composable
fun TextEditorScreen() {
    var textFieldValue by remember { mutableStateOf(TextFieldValue("")) }
    val clipboardManager = LocalClipboardManager.current

    // --- LOGIKA PENERAPAN STYLE YANG BARU DAN STABIL ---
    val applyStyleToSelection: (SpanStyle) -> Unit = { style ->
        val selection = textFieldValue.selection
        if (!selection.collapsed) {
            val currentText = textFieldValue.text
            val currentStyles = textFieldValue.annotatedString.spanStyles

            // Buat daftar style yang baru dengan menambahkan style yang sekarang
            val newStyles = currentStyles.toMutableList()
            newStyles.add(AnnotatedString.Range(style, selection.start, selection.end))

            // Buat AnnotatedString baru dari teks dan daftar style yang sudah diperbarui
            val newAnnotatedString = AnnotatedString(text = currentText, spanStyles = newStyles)

            // Perbarui state
            textFieldValue = textFieldValue.copy(
                annotatedString = newAnnotatedString,
                selection = selection
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notepad") },
                actions = {
                    IconButton(onClick = { textFieldValue = TextFieldValue("") }) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "New")
                    }
                    IconButton(onClick = {
                        val selection = textFieldValue.selection
                        if (!selection.collapsed) {
                            val selectedText = textFieldValue.annotatedString.subSequence(selection.start, selection.end)
                            clipboardManager.setText(AnnotatedString(selectedText.toString()))
                            val before = textFieldValue.annotatedString.subSequence(0, selection.start)
                            val after = textFieldValue.annotatedString.subSequence(selection.end, textFieldValue.annotatedString.length)
                            textFieldValue = TextFieldValue(
                                annotatedString = before + after,
                                selection = TextRange(selection.start)
                            )
                        }
                    }) {
                        Icon(imageVector = Icons.Default.ContentCut, contentDescription = "Cut")
                    }
                    IconButton(onClick = {
                        val selection = textFieldValue.selection
                        if (!selection.collapsed) {
                            val selectedText = textFieldValue.annotatedString.subSequence(selection.start, selection.end)
                            clipboardManager.setText(AnnotatedString(selectedText.toString()))
                        }
                    }) {
                        Icon(imageVector = Icons.Default.FileCopy, contentDescription = "Copy")
                    }
                    IconButton(onClick = {
                        clipboardManager.getText()?.let { clipboardText ->
                            val selection = textFieldValue.selection
                            val before = textFieldValue.annotatedString.subSequence(0, selection.start)
                            val after = textFieldValue.annotatedString.subSequence(selection.end, textFieldValue.annotatedString.length)
                            val newAnnotatedString = before + AnnotatedString(clipboardText.text) + after
                            val newCursorPos = selection.start + clipboardText.text.length
                            textFieldValue = TextFieldValue(
                                annotatedString = newAnnotatedString,
                                selection = TextRange(newCursorPos)
                            )
                        }
                    }) {
                        Icon(imageVector = Icons.Default.ContentPaste, contentDescription = "Paste")
                    }
                    IconButton(onClick = { applyStyleToSelection(SpanStyle(fontWeight = FontWeight.Bold)) }) {
                        Icon(imageVector = Icons.Filled.FormatBold, contentDescription = "Bold")
                    }
                    IconButton(onClick = { applyStyleToSelection(SpanStyle(fontStyle = FontStyle.Italic)) }) {
                        Icon(imageVector = Icons.Filled.FormatItalic, contentDescription = "Italic")
                    }
                    IconButton(onClick = { applyStyleToSelection(SpanStyle(fontSize = 24.sp)) }) {
                        Icon(imageVector = Icons.Filled.FormatSize, contentDescription = "Increase Font")
                    }
                    IconButton(onClick = { applyStyleToSelection(SpanStyle(fontSize = 12.sp)) }) {
                        Icon(imageVector = Icons.Filled.TextFields, contentDescription = "Decrease Font")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = textFieldValue,
                onValueChange = { textFieldValue = it },
                modifier = Modifier.fillMaxSize(),
                label = { Text("Mulai mengetik...") }
            )
        }
    }
}