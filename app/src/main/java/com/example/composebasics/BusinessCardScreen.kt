package com.example.composebasics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composebasics.ui.theme.ComposeBasicsTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BusinessCardScreen(onBack: () -> Unit = {}) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tarjeta de Presentación") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->
        BusinessCardContent(modifier = Modifier.padding(innerPadding))
    }
}

@Composable
fun BusinessCardContent(modifier: Modifier = Modifier) {
    val androidGreen = Color(0xFF3DDC84)
    val darkBackground = Color(0xFF073042)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(darkBackground),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top section – logo, name, title
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Android logo placeholder (green square with "Android" icon)
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(androidGreen),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Android,
                    contentDescription = "Android Logo",
                    tint = darkBackground,
                    modifier = Modifier.size(72.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(R.string.full_name),
                fontSize = 36.sp,
                color = Color.White,
                fontWeight = FontWeight.Light
            )

            Text(
                text = stringResource(R.string.job_title),
                fontSize = 11.sp,
                color = androidGreen,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Bottom section – contact info
        Column(
            modifier = Modifier
                .padding(bottom = 48.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 48.dp, vertical = 8.dp),
                color = Color.DarkGray
            )
            ContactRow(icon = Icons.Default.Phone, text = stringResource(R.string.phone_number))
            ContactRow(icon = Icons.Default.Share, text = stringResource(R.string.social_handle))
            ContactRow(icon = Icons.Default.Email, text = stringResource(R.string.email))
        }
    }
}

@Composable
fun ContactRow(icon: ImageVector, text: String) {
    val androidGreen = Color(0xFF3DDC84)
    Row(
        modifier = Modifier.padding(horizontal = 48.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = androidGreen,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = text,
            color = Color.White,
            fontSize = 14.sp
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BusinessCardPreview() {
    ComposeBasicsTheme {
        BusinessCardScreen()
    }
}
