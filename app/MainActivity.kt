
package com.zyphor.booster

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF080A0D)
private val Panel = Color(0xFF151A20)
private val Cyan = Color(0xFF00E5FF)
private val White = Color(0xFFF5F7FA)
private val Gray = Color(0xFF9AA5B1)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var profile by remember { mutableStateOf("Padrão") }
            var message by remember {
                mutableStateOf("Escolha um perfil para começar.")
            }

            MaterialTheme(
                colorScheme = darkColorScheme(
                    background = Black,
                    surface = Panel,
                    primary = Cyan
                )
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Black
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            "Z Y P H O R",
                            color = Cyan,
                            fontSize = 15.sp
                        )

                        Text(
                            "BOOSTER",
                            color = White,
                            fontSize = 30.sp
                        )

                        Text(
                            "Painel de desempenho",
                            color = Gray,
                            fontSize = 14.sp
                        )

                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = Panel
                            ),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text("PERFIL ATUAL", color = Gray)
                                Text(
                                    profile,
                                    color = Cyan,
                                    fontSize = 24.sp
                                )
                                Text(
                                    "Selecione o perfil adequado para seu dispositivo.",
                                    color = White
                                )
                            }
                        }

                        Text("Perfis de desempenho", color = White)

                        val profiles = listOf(
                            "Massinha",
                            "Suave",
                            "Padrão",
                            "Ultra",
                            "Personalizado"
                        )

                        profiles.chunked(2).forEach { line ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                line.forEach { item ->
                                    Button(
                                        onClick = {
                                            profile = item
                                            message = "Perfil $item selecionado."
                                        },
                                        modifier = Modifier.weight(1f),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor =
                                                if (profile == item) Cyan
                                                else Panel,
                                            contentColor =
                                                if (profile == item) Black
                                                else White
                                        )
                                    ) {
                                        Text(item)
                                    }
                                }
                                if (line.size == 1) {
                                    Spacer(Modifier.weight(1f))
                                }
                            }
                        }

                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = Panel
                            ),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text("OTIMIZAÇÃO", color = Cyan)
                                Text(
                                    "Veja recomendações para liberar recursos e melhorar a estabilidade.",
                                    color = White
                                )

                                Button(
                                    onClick = {
                                        message =
                                            "Feche aplicativos que não estiver usando e confira as configurações gráficas do jogo."
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Ver recomendações")
                                }
                            }
                        }

                        Button(
                            onClick = {
                                if (Settings.canDrawOverlays(this@MainActivity)) {
                                    startService(
                                        Intent(
                                            this@MainActivity,
                                            FloatingService::class.java
                                        )
                                    )
                                    message = "Painel flutuante ativado."
                                } else {
                                    val intent = Intent(
                                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                        Uri.parse("package:$packageName")
                                    )
                                    startActivity(intent)
                                    message = "Autorize a sobreposição e volte ao app."
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Cyan,
                                contentColor = Black
                            )
                        ) {
                            Text("Ativar botão flutuante Z")
                        }

                        Text(
                            message,
                            color = Gray,
                            fontSize = 13.sp
                        )

                        Spacer(Modifier.weight(1f))

                        Text(
                            "ZYPhor Booster • Ferramentas e recomendações",
                            color = Gray,
                            fontSize = 11.sp,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )
                    }
                }
            }
        }
    }
}
