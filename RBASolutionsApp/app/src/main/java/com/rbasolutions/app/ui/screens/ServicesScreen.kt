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
            title = "Robotic Process Automation (RPA)",
            description = "Automate high-volume, repetitive tasks across systems with bots that work 24/7.",
            features = listOf("UiPath / Power Automate / custom bots", "Invoice processing", "Data entry & migration", "Report generation")
        ),
        Service(
            icon = Icons.Default.Code,
            title = "Custom Software Development",
            description = "Tailored web, mobile, and desktop applications built for your unique business needs.",
            features = listOf("Android & iOS apps", "Web portals & dashboards", "API development", "Legacy system modernization")
        ),
        Service(
            icon = Icons.Default.CloudQueue,
            title = "Cloud Solutions & DevOps",
            description = "Migrate, optimize, and manage your infrastructure on AWS, Azure, or Google Cloud.",
            features = listOf("Cloud migration", "CI/CD pipelines", "Infrastructure as Code", "Cost optimization")
        ),
        Service(
            icon = Icons.Default.Analytics,
            title = "Business Intelligence & Analytics",
            description = "Dashboards, reports, and predictive insights that drive better decisions.",
            features = listOf("Power BI / Tableau", "Data warehousing", "KPI tracking", "Predictive models")
        ),
        Service(
            icon = Icons.Default.SupportAgent,
            title = "IT Consulting & Support",
            description = "Strategic technology advice and ongoing managed services.",
            features = listOf("Digital transformation roadmaps", "System audits", "Help desk support", "Security assessments")
        ),
        Service(
            icon = Icons.Default.IntegrationInstructions,
            title = "System Integration",
            description = "Connect your ERP, CRM, and other tools so data flows seamlessly.",
            features = listOf("API integrations", "Middleware", "EDI / file transfers", "Real-time sync")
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
            text = "Our Services",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "End-to-end technology solutions designed to accelerate your business.",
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
