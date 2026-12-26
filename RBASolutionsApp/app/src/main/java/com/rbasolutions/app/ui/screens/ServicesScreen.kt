package com.rbasolutions.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class Service(
    val icon: ImageVector,
    val title: String,
    val description: String,
    val features: List<String>
)

@Composable
fun ServicesScreen() {
    val services = listOf(
        Service(
            icon = Icons.Default.SmartToy,
            title = "Automation Built Into Your App",
            description = "Smart features that handle the repetitive work for you, 24/7.",
            features = listOf("Notifications & reminders", "Workflow automation", "Invoice & report generation", "Data entry & sync")
        ),
        Service(
            icon = Icons.Default.Code,
            title = "Custom App Development",
            description = "Tailored mobile and web applications built for your unique business needs.",
            features = listOf("Android & iOS apps", "Web apps & customer portals", "Customer & membership apps", "Booking & scheduling")
        ),
        Service(
            icon = Icons.Default.CloudQueue,
            title = "Cloud Backend & APIs",
            description = "The engine behind your app: accounts, data, and connections that just work.",
            features = listOf("User accounts & logins", "Databases & file storage", "API development", "Cloud hosting & deployment")
        ),
        Service(
            icon = Icons.Default.Analytics,
            title = "Dashboards & Analytics",
            description = "See how your business is doing, right inside your app.",
            features = listOf("Admin dashboards", "Reports & exports", "KPI tracking", "Customer insights")
        ),
        Service(
            icon = Icons.Default.SupportAgent,
            title = "App Launch, Support & Updates",
            description = "We get your app published and keep it running smoothly.",
            features = listOf("Play Store / App Store launch help", "Bug fixes & updates", "New features over time", "Ongoing support")
        ),
        Service(
            icon = Icons.Default.IntegrationInstructions,
            title = "System Integration",
            description = "Connect your app to the tools you already use so data flows seamlessly.",
            features = listOf("CRM, ERP & business tools", "Payment & email integrations", "EDI / file transfers", "Real-time sync")
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            text = "App Development Services",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Everything your app needs, from first idea to launch day and beyond.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(20.dp))

        services.forEach { service ->
            ServiceCard(service)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun ServiceCard(service: Service) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = service.icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = service.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = service.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(12.dp))
            service.features.forEach { feature ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 2.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = feature,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
