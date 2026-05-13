package com.example.roomcachelab5.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.roomcachelab5.ui.components.SearchBar

@Composable
fun ProductListScreen(
    viewModel: ProductViewModel = viewModel()
) {

    val query by viewModel.query.collectAsState()

    val products by viewModel.products.collectAsState()

    Column {

        SearchBar(
            query = query,
            onQueryChange = viewModel::onQueryChange
        )

        LazyColumn {

            items(products) { product ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Text(
                            text = product.name,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = "${product.category} - ${product.price}₴"
                        )
                    }
                }
            }
        }
    }
}