package com.example.musictutor.activities

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.graphics.drawable.Drawable
import android.media.MediaPlayer
import android.view.View
import android.widget.GridLayout
import com.example.musictutor.R
import com.example.musictutor.daos.ScoreDao
import com.example.musictutor.daos.SettingsDao
import com.example.musictutor.entities.AppDatabase
import com.example.musictutor.entities.ScoreEntity
import com.example.musictutor.entities.SettingsEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.lifecycle.lifecycleScope


class QuizActivity : AppCompatActivity() {

    private lateinit var tvTime: TextView
    private lateinit var tvScore: TextView
    private lateinit var tvTotal: TextView
    private lateinit var ivNote: ImageView
    private lateinit var ivClef: ImageView
    private lateinit var glAnswerSharpNotes: GridLayout
    private lateinit var glAnswerFlatNotes: GridLayout
    private lateinit var answerEmptyBlock: View
    private lateinit var noteIds: List<Int>
    private var currentNotationType = 1

    private var score = 0
    private var totalQuestions = 0
    private var timeLeftInMillis: Long = 60000 // 60 giây
    private var showFlatSharp = false
    private val noteNumbers = mutableMapOf<String, List<Int>>()
    private lateinit var countDownTimer: CountDownTimer

    private var settings: SettingsEntity? = null

    private val noteButtons = mutableListOf<Button>()
    private lateinit var settingsDao: SettingsDao
    private lateinit var scoreDao: ScoreDao


    val midiMapping = listOf(
        listOf(48, 47, 49), // C3
        listOf(50, 49, 51), // D3
        listOf(52, 51, 53), // E3
        listOf(53, 52, 54), // F3
        listOf(55, 54, 56), // G3
        listOf(57, 56, 58), // A3
        listOf(59, 58, 60), // B3
        listOf(60, 59, 61), // C4
        listOf(62, 61, 63), // D4
        listOf(64, 63, 65), // E4
        listOf(65, 64, 66), // F4
        listOf(67, 66, 68), // G4
        listOf(69, 68, 70), // A4
        listOf(71, 70, 72), // B4
        listOf(72, 71, 73), // C5
        listOf(74, 73, 75), // D5
        listOf(76, 75, 77), // E5
        listOf(77, 76, 78), // F5
        listOf(79, 78, 80), // G5
        listOf(81, 80, 82), // A5
        listOf(83, 82, 84), // B5
        listOf(84, 83, 85), // C6
        listOf(86, 85, 87), // D6
        listOf(88, 87, 89), // E6
        listOf(89, 88, 90), // F6
        listOf(91, 90, 92), // G6
        listOf(93, 92, 94)  // A6
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)
        initialDB()
        initialUI()
        loadSettings()
    }

    private fun initialDB() {
        val database = AppDatabase.getInstance(this)
        settingsDao = database.settingsDao()
        scoreDao = database.scoreDao()
    }

    private fun loadSettings() {
        try {
            lifecycleScope.launch {
                settings = settingsDao.getSettings()
                settings?.let {
                    timeLeftInMillis = when (it.durationSpinner) {
                        1 -> 60000     // 1 phút
                        2 -> 300000   // 5 phút
                        3 -> 600000    // 10 phút
                        4 -> Long.MAX_VALUE // Vô hạn thời gian
                        else -> 60000  // Mặc định 1 phút
                    }
                    showFlatSharp = it.sharpAndFlat
                    currentNotationType = it.noteNamesSpinner
                    runOnUiThread {
                        updateNoteNames(it.noteNamesSpinner)
                    }

                    noteNumbers.clear()

                    val trebleList = it.savedTrebleNotes
                        .removeSurrounding("[", "]")
                        .split(",")
                        .mapNotNull { s -> s.trim().toIntOrNull() }

                    if (trebleList.isNotEmpty()) {
                        noteNumbers["treble"] = trebleList
                    }

                    val bassList = it.savedBassNotes
                        .removeSurrounding("[", "]")
                        .split(",")
                        .mapNotNull { s -> s.trim().toIntOrNull() }

                    if (bassList.isNotEmpty()) {
                        noteNumbers["bass"] = bassList
                    }

                    val altoList = it.savedAltoNotes
                        .removeSurrounding("[", "]")
                        .split(",")
                        .mapNotNull { s -> s.trim().toIntOrNull() }

                    if (altoList.isNotEmpty()) {
                        noteNumbers["alto"] = altoList
                    }
                }

                startGame()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun updateNoteNames(formatIndex: Int) {
        val noteNames = when (formatIndex) {
            1 -> listOf("C", "D", "E", "F", "G", "A", "B")
            2 -> listOf("C", "D", "E", "F", "G", "A", "H")
            3 -> listOf("Do", "Re", "Mi", "Fa", "Sol", "La", "Si")
            4 -> listOf("Do", "Re", "Mi", "Fa", "Sol", "La", "Ti")
            else -> return
        }

        val sharpNames = when (formatIndex) {
            1, 2 -> listOf("C♯", "D♯", "F♯", "G♯", "A♯")
            3, 4 -> listOf("Do♯", "Re♯", "Fa♯", "Sol♯", "La♯")
            else -> return
        }

        val flatNames = when (formatIndex) {
            1, 2 -> listOf("C♭", "D♭", "F♭", "G♭", "A♭")
            3, 4 -> listOf("Do♭", "Re♭", "Fa♭", "Sol♭", "La♭")
            else -> return
        }

        val noteMap = mapOf(
            R.id.btnCSharp to sharpNames[0],
            R.id.btnDSharp to sharpNames[1],
            R.id.btnFSharp to sharpNames[2],
            R.id.btnGSharp to sharpNames[3],
            R.id.btnASharp to sharpNames[4],

            R.id.btnCFlat to flatNames[0],
            R.id.btnDFlat to flatNames[1],
            R.id.btnFFlat to flatNames[2],
            R.id.btnGFlat to flatNames[3],
            R.id.btnAFlat to flatNames[4],

            R.id.btnC to noteNames[0],
            R.id.btnD to noteNames[1],
            R.id.btnE to noteNames[2],
            R.id.btnF to noteNames[3],
            R.id.btnG to noteNames[4],
            R.id.btnA to noteNames[5],
            R.id.btnB to noteNames[6]
        )

        noteMap.forEach { (id, text) ->
            findViewById<Button>(id).text = text
        }
    }

    private fun initialUI() {
        // Ánh xạ View
        tvTime = findViewById(R.id.tvTime)
        tvScore = findViewById(R.id.tvScore)
        tvTotal = findViewById(R.id.tvTotal)
        ivNote = findViewById(R.id.ivNote)
        ivClef = findViewById(R.id.ivClef)
        glAnswerFlatNotes = findViewById(R.id.answerFlatNotes)
        glAnswerSharpNotes = findViewById(R.id.answerSharpNotes)
        answerEmptyBlock = findViewById(R.id.answerEmptyBlock)


        // Lấy danh sách button trả lời
        noteIds = listOf(
            R.id.btnCSharp, R.id.btnDSharp, R.id.btnFSharp, R.id.btnGSharp, R.id.btnASharp,
            R.id.btnCFlat, R.id.btnDFlat, R.id.btnFFlat, R.id.btnGFlat, R.id.btnAFlat,
            R.id.btnC, R.id.btnD, R.id.btnE, R.id.btnF, R.id.btnG, R.id.btnA, R.id.btnB
        )
        noteIds.forEach { id ->
            val button = findViewById<Button>(id)
            button.setOnClickListener { checkAnswer(button.text.toString()) }
            noteButtons.add(button)
        }
    }

    private fun startGame() {
        score = 0
        totalQuestions = 0
        tvScore.text = "Score: $score"
        tvTotal.text = "Total: $totalQuestions"
        startTimer()
        generateNewNoteAndClef()
    }

    private fun startTimer() {
        countDownTimer = object : CountDownTimer(timeLeftInMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMillis = millisUntilFinished
                tvTime.text = "Time: ${millisUntilFinished / 1000}s"
            }

            override fun onFinish() {
                tvTime.text = "Time: 0s"
                endGame()
            }
        }.start()
    }

    private fun generateNewNoteAndClef() {
        if(noteNumbers.isNotEmpty()){
            // 🎼 Random clef từ danh sách có sẵn
            val clefName = noteNumbers.keys.random()

            // 🎵 Random nốt từ 1-27
            val noteNumber = noteNumbers[clefName]?.random()?.plus(1)
            val modifiers = if (showFlatSharp) {
                listOf("", "_flat", "_sharp")
            } else {
                listOf("")
            }
            val modifier = if (noteNumber in 2..25) modifiers.random() else ""

            val noteName = "$noteNumber$modifier"

            // 📷 Load hình ảnh từ assets
            val noteDrawable = getDrawableFromAssets("images/notes/$noteName.png")
            val clefDrawable = getDrawableFromAssets("images/clefs/$clefName.png")

            // 🎶 Hiển thị hình ảnh trên giao diện
            noteDrawable?.let { ivNote.setImageDrawable(it) }
            clefDrawable?.let { ivClef.setImageDrawable(it) }

            // 🏷️ Lưu tag để kiểm tra đáp án
            ivNote.tag = noteName
            ivClef.tag = clefName
            val modifierIndex: Int
            // 👀 Hiển thị GridLayout phù hợp
            when (modifier) {
                "_sharp" -> {
                    glAnswerSharpNotes.visibility = View.VISIBLE
                    glAnswerFlatNotes.visibility = View.GONE
                    answerEmptyBlock.visibility = View.GONE
                    modifierIndex = 2
                }

                "_flat" -> {
                    glAnswerSharpNotes.visibility = View.GONE
                    glAnswerFlatNotes.visibility = View.VISIBLE
                    answerEmptyBlock.visibility = View.GONE
                    modifierIndex = 1
                }

                else -> {
                    glAnswerSharpNotes.visibility = View.GONE
                    glAnswerFlatNotes.visibility = View.GONE
                    answerEmptyBlock.visibility = View.VISIBLE // Hiện block giữ chỗ
                    modifierIndex = 0
                }
            }

            val midi = midiMapping[noteNumber?.minus(1) ?: 0][modifierIndex]
            val audioFileNumber = midi - 41
            val audioFileName = "$audioFileNumber.mp3"
            val afd = assets.openFd("audio/$audioFileName")
            val mediaPlayer = MediaPlayer()
            mediaPlayer.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
            mediaPlayer.prepare()
            mediaPlayer.start()
        }
    }

    private fun checkAnswer(answer: String) {
        try {
            val correctNote = getNoteNameFromTag(ivNote.tag.toString(), ivClef.tag.toString())

            val standardizedAnswer = convertAnswerToStandard(answer, currentNotationType)

            if (standardizedAnswer == correctNote) {
                score++
            }
            totalQuestions++
            tvScore.text = "Score: $score"
            tvTotal.text = "Total: $totalQuestions"
            generateNewNoteAndClef()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun getNoteNameFromTag(tag: String, clef: String): String {
        val parts = tag.split("_")
        val position = parts[0].toInt()
        val accidental = parts.getOrNull(1) ?: ""

        // Xác định danh sách nốt nhạc dựa theo loại khóa nhạc
        val notes = when (clef) {
            "bass" -> listOf(
                "E", "F", "G", "A", "B", "C", "D",
                "E", "F", "G", "A", "B", "C", "D",
                "E", "F", "G", "A", "B", "C", "D",
                "E", "F", "G", "A", "B", "C"
            )

            "alto" -> listOf(
                "G", "A", "B", "C", "D", "E", "F",
                "G", "A", "B", "C", "D", "E", "F",
                "G", "A", "B", "C", "D", "E", "F",
                "G", "A", "B", "C", "D"
            )

            else -> listOf( // treble
                "C", "D", "E", "F", "G", "A", "B",
                "C", "D", "E", "F", "G", "A", "B",
                "C", "D", "E", "F", "G", "A", "B",
                "C", "D", "E"
            )
        }

        // Kiểm tra vị trí có hợp lệ
        if (position < 1 || position > notes.size) {
            return "Unknown" // Trả về giá trị mặc định nếu vị trí không hợp lệ
        }

        val baseNote = notes[position - 1]

        // Áp dụng dấu hóa
        return when (accidental) {
            "sharp" -> "${baseNote}#"
            "flat" -> "${baseNote}b" // Đơn giản hóa bằng cách sử dụng 'b' cho tất cả các nốt
            else -> baseNote
        }
    }

    private fun convertAnswerToStandard(note: String, notationType: Int): String {
        val normalizedNote =
            note.lowercase().replace("♯", "#").replace("♭", "b") // Hỗ trợ cả kí hiệu đặc biệt

        return when (notationType) {
            1 -> normalizedNote.uppercase() // C, D, E, F, G, A, B (+ sharp/flat)
            2 -> if (normalizedNote == "h") "B" else normalizedNote.uppercase()
            3 -> when (normalizedNote) {
                "do" -> "C"
                "re" -> "D"
                "mi" -> "E"
                "fa" -> "F"
                "sol" -> "G"
                "la" -> "A"
                "si" -> "B"
                "dob" -> "Cb"
                "reb" -> "Db"
                "mib" -> "Eb"
                "fab" -> "Fb"
                "solb" -> "Gb"
                "lab" -> "Ab"
                "sib" -> "Bb"
                "do#" -> "C#"  // nếu bạn dùng `do♯` hoặc `do#`
                "re#" -> "D#"
                "mi#" -> "E#"
                "fa#" -> "F#"
                "sol#" -> "G#"
                "la#" -> "A#"
                "si#" -> "B#"
                else -> normalizedNote.uppercase()
            }

            4 -> when (normalizedNote) {
                "do" -> "C"
                "re" -> "D"
                "mi" -> "E"
                "fa" -> "F"
                "sol" -> "G"
                "la" -> "A"
                "ti" -> "B"
                "dob" -> "Cb"
                "reb" -> "Db"
                "mib" -> "Eb"
                "fab" -> "Fb"
                "solb" -> "Gb"
                "lab" -> "Ab"
                "tib" -> "Bb"
                "do#" -> "C#"
                "re#" -> "D#"
                "mi#" -> "E#"
                "fa#" -> "F#"
                "sol#" -> "G#"
                "la#" -> "A#"
                "ti#" -> "B#"
                else -> normalizedNote.uppercase()
            }

            else -> normalizedNote.uppercase()
        }
    }

    fun getDrawableFromAssets(filePath: String): Drawable? {
        return try {
            val inputStream = assets.open(filePath)
            Drawable.createFromStream(inputStream, null)
        } catch (e: IOException) {
            e.printStackTrace()
            null
        }
    }

    private fun endGame() {
        noteButtons.forEach { it.isEnabled = false }
        val currentDate =
            SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())

        val scoreEntity = ScoreEntity(
            date = currentDate,
            score = score,
            totalQuestions = totalQuestions,
            duration = timeLeftInMillis
        )
        lifecycleScope.launch {
            scoreDao.insert(scoreEntity)

            val intent = Intent(this@QuizActivity, ScoreActivity::class.java).apply {
                putExtra("score", score)
                putExtra("totalQuestions", totalQuestions)
                putExtra("duration", timeLeftInMillis)
                putExtra("date", currentDate)
            }
            startActivity(intent)
            finish()
        }
    }
}
