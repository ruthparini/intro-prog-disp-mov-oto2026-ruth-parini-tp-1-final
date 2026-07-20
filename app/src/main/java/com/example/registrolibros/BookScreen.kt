package com.example.registrolibros

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color

@Composable
fun BookScreen() {

    var titulo by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var anio by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var isbn by remember { mutableStateOf("") }

    val listaLibros = remember { mutableStateListOf<Book>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "📚 Registro de Libros",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = androidx.compose.ui.graphics.Color.Black,
                unfocusedTextColor = androidx.compose.ui.graphics.Color.Black,
                focusedLabelColor = androidx.compose.ui.graphics.Color(0xFF1565C0),
                unfocusedLabelColor = androidx.compose.ui.graphics.Color.DarkGray,
                cursorColor = androidx.compose.ui.graphics.Color.Blue
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = autor,
            onValueChange = { autor = it },
            label = { Text("Autor") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = androidx.compose.ui.graphics.Color.Black,
                unfocusedTextColor = androidx.compose.ui.graphics.Color.Black,
                focusedLabelColor = androidx.compose.ui.graphics.Color(0xFF1565C0),
                unfocusedLabelColor = androidx.compose.ui.graphics.Color.DarkGray,
                cursorColor = androidx.compose.ui.graphics.Color.Blue
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = anio,
            onValueChange = { anio = it },
            label = { Text("Año") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = androidx.compose.ui.graphics.Color.Black,
                unfocusedTextColor = androidx.compose.ui.graphics.Color.Black,
                focusedLabelColor = androidx.compose.ui.graphics.Color(0xFF1565C0),
                unfocusedLabelColor = androidx.compose.ui.graphics.Color.DarkGray,
                cursorColor = androidx.compose.ui.graphics.Color.Blue
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = genero,
            onValueChange = { genero = it },
            label = { Text("Género") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = androidx.compose.ui.graphics.Color.Black,
                unfocusedTextColor = androidx.compose.ui.graphics.Color.Black,
                focusedLabelColor = androidx.compose.ui.graphics.Color(0xFF1565C0),
                unfocusedLabelColor = androidx.compose.ui.graphics.Color.DarkGray,
                cursorColor = androidx.compose.ui.graphics.Color.Blue
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = isbn,
            onValueChange = { isbn = it },
            label = { Text("ISBN") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = androidx.compose.ui.graphics.Color.Black,
                unfocusedTextColor = androidx.compose.ui.graphics.Color.Black,
                focusedLabelColor = androidx.compose.ui.graphics.Color(0xFF1565C0),
                unfocusedLabelColor = androidx.compose.ui.graphics.Color.DarkGray,
                cursorColor = androidx.compose.ui.graphics.Color.Blue
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                if (
                    titulo.isNotBlank() &&
                    autor.isNotBlank() &&
                    anio.isNotBlank() &&
                    genero.isNotBlank() &&
                    isbn.isNotBlank()
                ) {

                    listaLibros.add(
                        Book(
                            titulo,
                            autor,
                            anio,
                            genero,
                            isbn
                        )
                    )

                    titulo = ""
                    autor = ""
                    anio = ""
                    genero = ""
                    isbn = ""
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("➕ Agregar Libro")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            itemsIndexed(listaLibros) { index, libro ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Text(
                            text = "📖 ${libro.titulo}",
                            style = MaterialTheme.typography.headlineSmall
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        LazyRow {

                            item {

                                Text("Autor: ${libro.autor}")

                                Spacer(modifier = Modifier.width(15.dp))

                                Text("Año: ${libro.anio}")

                                Spacer(modifier = Modifier.width(15.dp))

                                Text("Género: ${libro.genero}")

                                Spacer(modifier = Modifier.width(15.dp))

                                Text("ISBN: ${libro.isbn}")
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Button(
                            onClick = {
                                listaLibros.removeAt(index)
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.error
                            )
                        ) {
                            Text("🗑 Eliminar")
                        }
                    }
                }
            }
        }
    }
}