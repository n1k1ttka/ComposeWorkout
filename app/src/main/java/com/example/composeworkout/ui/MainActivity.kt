package com.example.composeworkout.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composeworkout.R
import com.example.composeworkout.data.Contact

class MainActivity: ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ContactDetails(
                Contact(
                    name = "Михаил",
                    surname = "Петрович",
                    familyName = "Зубенко",
                    imageRes = R.drawable.michael,
                    isFavorite = true,
                    phone = "+7(XXX)XXX-XX-XX",
                    address = "Шумиловский городок",
                    email = "mafioznik@gmail.com"
                )
            )
        }
    }


    @Composable
    fun ContactDetails(contact: Contact){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Avatar(contact)

            if (contact.surname.isNullOrEmpty())
                Text(
                    text = contact.name,
                    fontSize = 20.sp
                )
            else
                Text(
                    text = "${contact.name} ${contact.surname}",
                    fontSize = 20.sp
                )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 56.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = contact.familyName,
                    fontSize = 20.sp,
                    modifier = Modifier
                        .padding(horizontal = 8.dp)
                )

                if (contact.isFavorite) Image(
                    painter = painterResource(android.R.drawable.star_big_on),
                    contentDescription = null
                )
            }
            InfoRow(stringResource(R.string.phone), contact.phone)
            InfoRow(stringResource(R.string.address), contact.address)
            if (contact.email?.isNotEmpty() == true)
                InfoRow(stringResource(R.string.email), contact.email)
        }
    }

    @Composable
    private fun Avatar(contact: Contact){
        if (contact.imageRes == null){
            Box(
                modifier = Modifier.padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.circle),
                    modifier = Modifier
                        .fillMaxWidth(),
                    tint = Color.LightGray,
                    contentDescription = null
                )

                Text(
                    text = contact.name.take(1) + contact.familyName.take(1),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }
        } else {
            Image(
                painter = painterResource(contact.imageRes),
                modifier = Modifier
                    .sizeIn(maxHeight = 100.dp)
                    .padding(vertical = 8.dp),
                contentScale = ContentScale.Inside,
                contentDescription = null
            )
        }
    }

    @Composable
    private fun InfoRow(label: String, info: String){
        Row(
            modifier = Modifier
                .padding(bottom = 24.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = label,
                modifier = Modifier
                    .padding(end = 16.dp)
                    .weight(1f)
                    .wrapContentWidth(Alignment.End),
                fontStyle = FontStyle.Italic
            )
            Text(
                text = info,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .weight(1f)
            )
        }
    }

    @Preview(showBackground = true, showSystemUi = true)
    @Composable
    private fun ContactDetailsPreview(){
        ContactDetails(
            Contact(
                name = "Евгений",
                surname = "Андреевич",
                familyName = "Лукашин",
                imageRes = null,
                isFavorite = true,
                phone = "0123456789",
                address = "г. Москва, ул. Прогонная, д. 34 кв. 177",
                email = "ELukashin@practicum.ru",
            )
        )
    }

    @Preview(showBackground = true, showSystemUi = true)
    @Composable
    private fun ContactDetailsPreview2(){
        ContactDetails(
            Contact(
                name = "Василий",
                surname = null,
                familyName = "Кузякин",
                imageRes = R.drawable.vasiliy,
                isFavorite = false,
                phone = "...",
                address = "Ивановская область, дер. Крутово, д. 4"
            )
        )
    }
}