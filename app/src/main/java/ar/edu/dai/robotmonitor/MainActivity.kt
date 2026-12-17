
package ar.edu.dai.robotmonitor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ar.edu.dai.robotmonitor.data.remote.ApiClient
import ar.edu.dai.robotmonitor.data.repository.RobotRepository as DataRobotRepository
import ar.edu.dai.robotmonitor.domain.repository.RobotRepository
import ar.edu.dai.robotmonitor.local.RobotDatabase
import ar.edu.dai.robotmonitor.mock.MockSettings
import ar.edu.dai.robotmonitor.presentation.RobotViewModel
import ar.edu.dai.robotmonitor.presentation.RobotViewModelFactory
import androidx.lifecycle.compose.collectAsStateWithLifecycle
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val settings = MockSettings(applicationContext)
        val client = ApiClient(settings)

        val database = RobotDatabase.get(applicationContext)

        val repository: RobotRepository = DataRobotRepository(
            client,
            database
        )

        val factory = RobotViewModelFactory(repository)

        val robotViewModel = ViewModelProvider(
            this,
            factory
        )[RobotViewModel::class.java]

        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF174C72)
                )
            ) {
                RobotScreen(robotViewModel)
            }
        }
    }
}

@Composable
fun RobotScreen(viewModel: RobotViewModel) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var search by remember {
        mutableStateOf("")
    }

    LaunchedEffect(Unit) {
        viewModel.actualizarFlota()
    }

    val filteredRobots = uiState.robots.filter { robot ->

        val matchesSearch =
            robot.name.contains(search, ignoreCase = true) ||
                    robot.id.contains(search, ignoreCase = true)

        val isCritical =
            robot.status == "ERROR" || robot.battery < 20

        matchesSearch && (
                !uiState.showCriticalOnly || isCritical
                )
    }

    Scaffold { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            item {
                Text(
                    "Robot Operations Monitor",
                    style = MaterialTheme.typography.headlineSmall
                )

                Text(
                    "DAI · Proyecto base",
                    style = MaterialTheme.typography.labelMedium
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            "Operador",
                            style = MaterialTheme.typography.titleSmall
                        )

                        OutlinedButton(
                            onClick = {
                                viewModel.consultarOperador()
                            },
                            enabled = !uiState.operatorLoading
                        ) {
                            Text("Consultar operador")
                        }

                        if (uiState.operatorLoading) {
                            LinearProgressIndicator(
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        Text(
                            uiState.operatorMessage,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = search,
                    onValueChange = {
                        search = it
                    },
                    label = {
                        Text("Buscar por nombre o ID")
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                Button(
                    onClick = {
                        viewModel.actualizarFlota()
                    },
                    enabled = !uiState.loading,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (uiState.loading) {
                            "Actualizando..."
                        } else {
                            "Actualizar flota"
                        }
                    )
                }

                if (uiState.loading) {
                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Text(
                    uiState.message,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                "Solo robots críticos",
                                style = MaterialTheme.typography.titleSmall
                            )

                            Text(
                                "Estado ERROR o batería inferior al 20%",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }

                        Switch(
                            checked = uiState.showCriticalOnly,
                            onCheckedChange = {
                                viewModel.cambiarFiltroCriticos(it)
                            }
                        )
                    }
                }
            }

            item {
                Text(
                    "Robots: ${filteredRobots.size}",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    uiState.operationMessage,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            items(
                filteredRobots,
                key = { it.id }
            ) { robot ->

                RobotCard(
                    robot = robot,
                    isLoading = robot.id in uiState.operationsInProgress,
                    onOperation = {
                        viewModel.solicitarOperacion(robot.id)
                    }
                )
            }
        }
    }
}

@Composable
private fun RobotCard(
    robot: ar.edu.dai.robotmonitor.domain.model.Robot,
    isLoading: Boolean,
    onOperation: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {

            Text(
                "${robot.id} · ${robot.name}",
                style = MaterialTheme.typography.titleMedium
            )

            Text("Sector: ${robot.sector}")

            Text(
                "Batería: ${robot.battery}% · Estado: ${robot.status}"
            )

            LinearProgressIndicator(
                progress = {
                    (robot.battery / 100f).coerceIn(0f, 1f)
                },
                modifier = Modifier.fillMaxWidth()
            )

            val seconds = (
                    (System.currentTimeMillis() - robot.updatedAt) / 1000L
                    ).coerceAtLeast(0)

            Text(
                "Antigüedad al renderizar: ${seconds}s",
                style = MaterialTheme.typography.bodySmall
            )

            Button(
                onClick = onOperation,
                enabled = !isLoading,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    if (isLoading) {
                        "Enviando..."
                    } else {
                        "Solicitar operación"
                    }
                )
            }
        }
    }
}
