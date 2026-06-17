package jp.dev.gameapp

import android.app.AlertDialog
import android.content.DialogInterface
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import jp.dev.gameapp.ui.theme.GameAppTheme
import jp.dev.gameapp.R


class MainActivity : ComponentActivity() {
    private var secret: Int = 0
    private var nombreEssais: Int = 1
    private var nombreMaxEssais: Int = 6
    private var scoreCumule = 0
    private val historique = mutableListOf<String>()
    private lateinit var adapter: ArrayAdapter<String>
    //déclaration des variables
    private lateinit var buttonOK: Button
    private lateinit var editTextNumber: EditText
    private lateinit var listViewHisto: ListView
    private lateinit var textViewIndication: TextView
    private lateinit var progressBarScore: ProgressBar
    private lateinit var textViewScore: TextView
    private lateinit var textViewScoreCumul: TextView
    private lateinit var stringArrayAdapter: ArrayAdapter<String?>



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
        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            historique)
        listViewHisto.setAdapter(adapter)
        //listViewHisto.adapter = adapter
        initialisation()

        buttonOK.setOnClickListener {
            val str = editTextNumber.text.toString()
            var number: Int
            try {
                number = str.toInt()
            } catch (ex: NumberFormatException) {
                ex.printStackTrace()
                return@setOnClickListener
            }
            historique.add("$nombreEssais =>:$number")
            adapter.notifyDataSetChanged()
            Log.i(
                "MyInfos",
                getString(R.string.essai_numero) +
                        nombreEssais +
                        "=>" +
                        number
            )
            textViewScore.text = nombreEssais.toString()
            progressBarScore.progress = nombreEssais

            if (number > secret) {
                textViewIndication.text =
                    getString(R.string.nombre_plus_grand)
            } else if (number < secret) {
                textViewIndication.text =
                    getString(R.string.nombre_plus_petit)
            } else {
                textViewIndication.setText(R.string.bravo)
                scoreCumule += 5
                retry()
            }
            editTextNumber.setText("")
            if (number != secret && nombreEssais > nombreMaxEssais) {
                retry()
            }
            nombreEssais++
        }
    }

        private fun initialisation() {
            this.nombreEssais = 1
            this.secret = 1 + ((Math.random() * 100).toInt())
            this.editTextNumber.requestFocus()
            this.progressBarScore.setProgress(nombreEssais)
            this.textViewIndication.setText("")
            this.editTextNumber.setText("")
            this.textViewScore.setText(nombreEssais.toString())
            textViewScoreCumul.setText(scoreCumule.toString())
            historique.clear()
            adapter.notifyDataSetChanged()
        }

    private fun retry() {
        val alertDialog = AlertDialog.Builder(this).create()
        alertDialog.setTitle(getString(R.string.str_nouvel_essai))
        alertDialog.setButton(
            AlertDialog.BUTTON_POSITIVE,
            "OK",
            object : DialogInterface.OnClickListener {
                override fun onClick(dialog: DialogInterface?, which: Int) {
                    initialisation()
                }
            })
        alertDialog.setButton(
            AlertDialog.BUTTON_NEGATIVE,
            "Finish",
            object : DialogInterface.OnClickListener {
                override fun onClick(dialog: DialogInterface?, which: Int) {
                    finish()
                }
            })
        alertDialog.show()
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