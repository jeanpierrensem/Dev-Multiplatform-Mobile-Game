package jp.dev.gameapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import jp.dev.gameapp.ui.theme.GameAppTheme

class MainActivity : ComponentActivity() {

    private lateinit var buttonOK: Button
    private lateinit var editTextNumber: EditText
    private lateinit var listViewHisto: ListView
    private lateinit var textViewIndication: TextView
    private lateinit var progressBarScore: ProgressBar
    private lateinit var textViewScore: TextView
    private lateinit var textViewScoreCumul: TextView

    private var secret: Int = 0
    private var nombreEssais: Int = 1
    private var nombreMaxEssais: Int = 6

    private var historique: MutableList<String> = ArrayList()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        buttonOK = findViewById(R.id.buttonOK)
        editTextNumber = findViewById(R.id.editTextNumber)
        listViewHisto = findViewById(R.id.listViewHisto)
        textViewIndication = findViewById(R.id.textViewIndication)
        progressBarScore = findViewById(R.id.progressBarScore)
        textViewScore = findViewById(R.id.textViewScore)
        textViewScoreCumul = findViewById(R.id.textViewScoreCumul)

    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GameAppTheme {
        Greeting("Android")
    }
}