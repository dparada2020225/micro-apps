package com.denil.verborapido

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Verb(val base: String, val past: String, val participle: String, val es: String)

val VERBS = listOf(
    Verb("be", "was/were", "been", "ser / estar"),
    Verb("become", "became", "become", "convertirse"),
    Verb("begin", "began", "begun", "empezar"),
    Verb("break", "broke", "broken", "romper"),
    Verb("bring", "brought", "brought", "traer"),
    Verb("build", "built", "built", "construir"),
    Verb("buy", "bought", "bought", "comprar"),
    Verb("catch", "caught", "caught", "atrapar"),
    Verb("choose", "chose", "chosen", "elegir"),
    Verb("come", "came", "come", "venir"),
    Verb("cost", "cost", "cost", "costar"),
    Verb("cut", "cut", "cut", "cortar"),
    Verb("do", "did", "done", "hacer"),
    Verb("draw", "drew", "drawn", "dibujar"),
    Verb("drink", "drank", "drunk", "beber"),
    Verb("drive", "drove", "driven", "manejar"),
    Verb("eat", "ate", "eaten", "comer"),
    Verb("fall", "fell", "fallen", "caer"),
    Verb("feel", "felt", "felt", "sentir"),
    Verb("fight", "fought", "fought", "pelear"),
    Verb("find", "found", "found", "encontrar"),
    Verb("fly", "flew", "flown", "volar"),
    Verb("forget", "forgot", "forgotten", "olvidar"),
    Verb("get", "got", "gotten", "obtener"),
    Verb("give", "gave", "given", "dar"),
    Verb("go", "went", "gone", "ir"),
    Verb("grow", "grew", "grown", "crecer"),
    Verb("have", "had", "had", "tener"),
    Verb("hear", "heard", "heard", "oír"),
    Verb("hide", "hid", "hidden", "esconder"),
    Verb("hold", "held", "held", "sostener"),
    Verb("keep", "kept", "kept", "mantener"),
    Verb("know", "knew", "known", "saber / conocer"),
    Verb("leave", "left", "left", "irse / dejar"),
    Verb("lend", "lent", "lent", "prestar"),
    Verb("lose", "lost", "lost", "perder"),
    Verb("make", "made", "made", "hacer / fabricar"),
    Verb("meet", "met", "met", "conocer / reunirse"),
    Verb("pay", "paid", "paid", "pagar"),
    Verb("put", "put", "put", "poner"),
    Verb("read", "read", "read", "leer"),
    Verb("ride", "rode", "ridden", "montar"),
    Verb("run", "ran", "run", "correr"),
    Verb("say", "said", "said", "decir"),
    Verb("see", "saw", "seen", "ver"),
    Verb("sell", "sold", "sold", "vender"),
    Verb("send", "sent", "sent", "enviar"),
    Verb("sing", "sang", "sung", "cantar"),
    Verb("sit", "sat", "sat", "sentarse"),
    Verb("sleep", "slept", "slept", "dormir"),
    Verb("speak", "spoke", "spoken", "hablar"),
    Verb("spend", "spent", "spent", "gastar"),
    Verb("stand", "stood", "stood", "estar de pie"),
    Verb("steal", "stole", "stolen", "robar"),
    Verb("swim", "swam", "swum", "nadar"),
    Verb("take", "took", "taken", "tomar"),
    Verb("teach", "taught", "taught", "enseñar"),
    Verb("tell", "told", "told", "contar / decir"),
    Verb("think", "thought", "thought", "pensar"),
    Verb("throw", "threw", "thrown", "lanzar"),
    Verb("understand", "understood", "understood", "entender"),
    Verb("wake", "woke", "woken", "despertar"),
    Verb("wear", "wore", "worn", "usar ropa"),
    Verb("win", "won", "won", "ganar"),
    Verb("write", "wrote", "written", "escribir"),
)

data class Question(val verb: Verb, val askParticiple: Boolean, val options: List<String>) {
    val answer: String get() = if (askParticiple) verb.participle else verb.past
}

fun regularize(base: String): String = when {
    base.endsWith("e") -> base + "d"
    base.endsWith("y") && base.length > 2 && base[base.length - 2] !in "aeiou" -> base.dropLast(1) + "ied"
    else -> base + "ed"
}

fun newQuestion(previous: Verb?): Question {
    var verb = VERBS.random()
    while (verb == previous) verb = VERBS.random()
    val askParticiple = listOf(true, false).random()
    val answer = if (askParticiple) verb.participle else verb.past
    val pool = linkedSetOf(answer)
    listOf(regularize(verb.base), verb.base, if (askParticiple) verb.past else verb.participle)
        .shuffled()
        .forEach { if (pool.size < 4) pool.add(it) }
    while (pool.size < 4) {
        val other = VERBS.random()
        pool.add(if (askParticiple) other.participle else other.past)
    }
    return Question(verb, askParticiple, pool.toList().shuffled())
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(0xFF4FC3F7),
                    background = Color(0xFF0E1621),
                    surface = Color(0xFF17212B),
                )
            ) {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    QuizScreen()
                }
            }
        }
    }
}

private val Green = Color(0xFF66BB6A)
private val Red = Color(0xFFEF5350)

@Composable
fun QuizScreen() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("verbo_rapido", Context.MODE_PRIVATE) }
    var question by remember { mutableStateOf(newQuestion(null)) }
    var chosen by remember { mutableStateOf<String?>(null) }
    var correct by remember { mutableIntStateOf(0) }
    var total by remember { mutableIntStateOf(0) }
    var streak by remember { mutableIntStateOf(0) }
    var best by remember { mutableIntStateOf(prefs.getInt("best", 0)) }

    fun pick(option: String) {
        if (chosen != null) return
        chosen = option
        total++
        if (option == question.answer) {
            correct++
            streak++
            if (streak > best) {
                best = streak
                prefs.edit().putInt("best", best).apply()
            }
        } else {
            streak = 0
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("Verbo Rápido", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Text("Verbos irregulares en inglés", color = Color.LightGray)
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Stat("Aciertos", "$correct/$total")
            Stat("Racha", "🔥 $streak")
            Stat("Récord", "🏆 $best")
        }
        Spacer(Modifier.height(24.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(20.dp),
        ) {
            Column(Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(question.verb.base, fontSize = 40.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text("(${question.verb.es})", color = Color.LightGray)
                Spacer(Modifier.height(12.dp))
                Text(
                    if (question.askParticiple) "¿Cuál es el PAST PARTICIPLE?" else "¿Cuál es el PAST SIMPLE?",
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center,
                )
            }
        }
        Spacer(Modifier.height(20.dp))
        question.options.forEach { option ->
            val target = when {
                chosen == null -> MaterialTheme.colorScheme.surface
                option == question.answer -> Green
                option == chosen -> Red
                else -> MaterialTheme.colorScheme.surface
            }
            val color by animateColorAsState(target, label = "option")
            Button(
                onClick = { pick(option) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = color, contentColor = Color.White),
                shape = RoundedCornerShape(14.dp),
            ) {
                Text(option, fontSize = 20.sp)
            }
        }
        Spacer(Modifier.height(16.dp))
        if (chosen != null) {
            val ok = chosen == question.answer
            Text(
                if (ok) "¡Bien! ${question.verb.base} → ${question.verb.past} → ${question.verb.participle}"
                else "Era \"${question.answer}\": ${question.verb.base} → ${question.verb.past} → ${question.verb.participle}",
                color = if (ok) Green else Red,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(12.dp))
            Button(onClick = {
                question = newQuestion(question.verb)
                chosen = null
            }) { Text("Siguiente") }
        }
        Spacer(Modifier.weight(1f))
        TextButton(onClick = { correct = 0; total = 0; streak = 0 }) {
            Text("Reiniciar sesión", color = Color.Gray)
        }
    }
}

@Composable
fun Stat(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Text(label, fontSize = 12.sp, color = Color.Gray)
    }
}
