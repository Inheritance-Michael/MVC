package com.example.mvc.`SQL-App`


import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp




@Composable
fun DatabaseUI( modifier: Modifier = Modifier){
    var name by remember { mutableStateOf(TextFieldValue("")) }
    var age by remember { mutableStateOf(TextFieldValue("")) }
    var status by remember { mutableStateOf("Inactive") }
    var customerList by remember { mutableStateOf(listOf<Customer>()) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(15.dp)
    ) {
        Column(
            modifier = modifier
                .padding(15.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            TextField(
                value = name,
                onValueChange = {name = it},
                label = {
                    Text(
                        "Your Name"
                    )
                },
                modifier = modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .border(2.dp, Color.Black, shape = RoundedCornerShape(12.dp))
            )
            Spacer(modifier = modifier.height(10.dp))

            TextField(
                value = age,
                onValueChange = {age = it},
                label = {
                        Text(
                            "Your Age"
                        )
                },
                modifier = modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .border(2.dp, Color.Black, shape = RoundedCornerShape(12.dp))
            )

            Spacer(modifier = modifier.height(10.dp))

            Row (
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Switch(
                    checked = true,
                    onCheckedChange = { status == "Active" }
                )
                Spacer(modifier = modifier.width(10.dp))

                Text(
                    "Active Customer",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Medium
                )

            }

            Row(
                modifier = modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick={
                            if (name.text.isNotEmpty() && age.text.isNotEmpty()){
                                val newCustomer = Customer(name.text, age.text, status)
                                customerList = customerList + newCustomer
                                name = TextFieldValue("")
                                age = TextFieldValue("")
                            }
                    },
                    modifier = modifier
                        .width(150.dp)
                ){
                    Text("Add",fontSize = 22.sp,
                        fontWeight = FontWeight.Medium)
                }

                Spacer(modifier = modifier.width(10.dp))

                Button(
                    onClick={
                        if(customerList.isNotEmpty()){
                          customerList =  customerList.dropLast(1)
                        }
                    },
                    modifier = modifier
                        .width(150.dp)
                ){
                    Text("Delete", fontSize = 22.sp,
                        fontWeight = FontWeight.Medium)
                }
            }

            Spacer(modifier = modifier.height(25.dp))
            Column (
                modifier = modifier
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Text(
                    "CUSTOMER LIST",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = modifier.height(25.dp))

                LazyColumn (
                    modifier = modifier
                        .fillMaxWidth(),
                ){
                    items(customerList){
                        customer->
                        Card (
                            modifier = modifier
                                .fillMaxWidth(),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ){
                            Column (
                                modifier = modifier
                                    .padding(5.dp)
                            ){
                                Text("Name: $name")
                                Text("Age: $age")
                                Text("Status: $status")
                            }
                        }

                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ShowUI(){
    DatabaseUI()
}