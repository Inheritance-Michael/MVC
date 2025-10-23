package com.example.mvc.`SQL-App`


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


data class Customer(val name: String, val age: String, val status: String)



@Composable
fun CustomerScreen() {
    var name by remember { mutableStateOf(TextFieldValue("")) }
    var age by remember { mutableStateOf(TextFieldValue("")) }
    var status by remember { mutableStateOf("Active") }
    var customerList by remember { mutableStateOf(listOf<Customer>()) }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Name Input
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Age Input
        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Age") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Radio buttons for status
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = status == "Active",
                onClick = { status = "Active" }
            )
            Text("Active", modifier = Modifier.padding(end = 16.dp))
            RadioButton(
                selected = status == "Inactive",
                onClick = { status = "Inactive" }
            )
            Text("Inactive")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Buttons
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = {
                if (name.text.isNotEmpty() && age.text.isNotEmpty()) {
                    val newCustomer = Customer(name.text, age.text, status)
                    customerList = customerList + newCustomer
                    name = TextFieldValue("")
                    age = TextFieldValue("")
                }
            }) {
                Text("Add")
            }

            Button(onClick = {
                if (customerList.isNotEmpty()) {
                    customerList = customerList.dropLast(1)
                }
            }) {
                Text("Delete")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Customer List", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(customerList) { customer ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Name: ${customer.name}")
                        Text("Age: ${customer.age}")
                        Text("Status: ${customer.status}")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NewUI(){
    CustomerScreen()
}