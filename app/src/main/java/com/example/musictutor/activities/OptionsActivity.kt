package com.example.musictutor.activities

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.slider.RangeSlider
import com.example.musictutor.R
import com.example.musictutor.components.PickDialogFragment
import com.example.musictutor.components.SaveDialogFragment
import com.example.musictutor.daos.NotesListDao
import com.example.musictutor.daos.SettingsDao
import com.example.musictutor.entities.AppDatabase
import com.example.musictutor.entities.SettingsEntity
import com.google.gson.Gson
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.random.Random

class OptionsActivity : AppCompatActivity() {

    private lateinit var bBack: Button
    private lateinit var saveButton: Button
    private lateinit var checkboxTreble: CheckBox
    private lateinit var sliderTreble: RangeSlider
    private lateinit var randomTreble: ImageButton
    private lateinit var saveTreble: ImageButton
    private lateinit var pickTreble: ImageButton

    private lateinit var checkboxAlto: CheckBox
    private lateinit var sliderAlto: RangeSlider
    private lateinit var randomAlto: ImageButton
    private lateinit var saveAlto: ImageButton
    private lateinit var pickAlto: ImageButton

    private lateinit var checkboxBass: CheckBox
    private lateinit var sliderBass: RangeSlider
    private lateinit var randomBass: ImageButton
    private lateinit var saveBass: ImageButton
    private lateinit var pickBass: ImageButton

    private lateinit var durationSpinner: Spinner
    private lateinit var noteNamesSpinner: Spinner

    private lateinit var sharpAndFlat: CheckBox


    // Lưu giá trị random dưới dạng danh sách số (1-27)
    private var savedTrebleNotes: List<Int> = emptyList()
    private var savedAltoNotes: List<Int> = emptyList()
    private var savedBassNotes: List<Int> = emptyList()


    // Treble: C3 -> A6
    private val trebleNotes = arrayOf(
        "C3", "D3", "E3", "F3", "G3", "A3", "B3",
        "C4", "D4", "E4", "F4", "G4", "A4", "B4",
        "C5", "D5", "E5", "F5", "G5", "A5", "B5",
        "C6", "D6", "E6", "F6", "G6", "A6"
    )

    // Alto: D2 -> B5
    private val altoNotes = arrayOf(
        "D2", "E2", "F2", "G2", "A2", "B2",
        "C3", "D3", "E3", "F3", "G3", "A3", "B3",
        "C4", "D4", "E4", "F4", "G4", "A4", "B4",
        "C5", "D5", "E5", "F5", "G5", "A5", "B5"
    )

    // Bass: E1 -> C5
    private val bassNotes = arrayOf(
        "E1", "F1", "G1", "A1", "B1",
        "C2", "D2", "E2", "F2", "G2", "A2", "B2",
        "C3", "D3", "E3", "F3", "G3", "A3", "B3",
        "C4", "D4", "E4", "F4", "G4", "A4", "B4",
        "C5"
    )

    private lateinit var notesListDao: NotesListDao
    private lateinit var settingsDao: SettingsDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_options)
        initialDB()
        initialUI()
        loadSettings()
    }

    private fun initialDB(){
        val database = AppDatabase.getInstance(this)
        notesListDao = database.notesListDao()
        settingsDao = database.settingsDao()
    }

    private fun initialUI(){
        // Ánh xạ UI
        bBack = findViewById(R.id.bBack)
        saveButton = findViewById(R.id.save_button)

        checkboxTreble = findViewById(R.id.checkbox_treble_range)
        sliderTreble = findViewById(R.id.slider_treble)
        randomTreble = findViewById(R.id.random_treble)
        saveTreble = findViewById(R.id.save_treble)
        pickTreble = findViewById(R.id.pick_treble)

        checkboxAlto = findViewById(R.id.checkbox_alto_range)
        sliderAlto = findViewById(R.id.slider_alto)
        randomAlto = findViewById(R.id.random_alto)
        saveAlto = findViewById(R.id.save_alto)
        pickAlto = findViewById(R.id.pick_alto)

        checkboxBass = findViewById(R.id.checkbox_bass_range)
        sliderBass = findViewById(R.id.slider_bass)
        randomBass = findViewById(R.id.random_bass)
        saveBass = findViewById(R.id.save_bass)
        pickBass = findViewById(R.id.pick_bass)

        durationSpinner = findViewById(R.id.duration_spinner)
        noteNamesSpinner = findViewById(R.id.note_names_spinner)

        sharpAndFlat = findViewById<CheckBox>(R.id.sharp_flat_checkbox)

        // Xử lý sự kiện
        bBack.setOnClickListener { finish() }
        saveButton.setOnClickListener { saveSettings() }

        setupSliderWithNotes(sliderTreble, trebleNotes)
        setupSliderWithNotes(sliderAlto, altoNotes)
        setupSliderWithNotes(sliderBass, bassNotes)

        randomTreble.setOnClickListener {
            savedTrebleNotes = getRandomNotes(sliderTreble, trebleNotes)
            val showNotes = savedTrebleNotes.sorted().map { index -> trebleNotes[index] }
            Toast.makeText(this, "Random: $showNotes", Toast.LENGTH_SHORT).show()
        }

        randomAlto.setOnClickListener {
            savedAltoNotes = getRandomNotes(sliderAlto, altoNotes)
            val showNotes = savedAltoNotes.sorted().map { index -> altoNotes[index] }
            Toast.makeText(this, "Random: $showNotes", Toast.LENGTH_SHORT).show()
        }

        randomBass.setOnClickListener {
            savedBassNotes = getRandomNotes(sliderBass, bassNotes)
            val showNotes = savedBassNotes.sorted().map { index -> bassNotes[index] }
            Toast.makeText(this, "Random: $showNotes", Toast.LENGTH_SHORT).show()
        }

        saveTreble.setOnClickListener {
            val dialog = SaveDialogFragment(savedTrebleNotes, "treble", notesListDao)
            dialog.show(supportFragmentManager, "SaveDialog")
        }

        saveAlto.setOnClickListener {
            val dialog = SaveDialogFragment(savedAltoNotes, "alto",notesListDao)
            dialog.show(supportFragmentManager, "SaveDialog")
        }

        saveBass.setOnClickListener {
            val dialog = SaveDialogFragment(savedBassNotes, "bass",notesListDao)
            dialog.show(supportFragmentManager, "SaveDialog")
        }

        pickTreble.setOnClickListener {
            val dialog = PickDialogFragment(notesListDao) { pickedIndexes ->
                savedTrebleNotes = pickedIndexes
                Toast.makeText(this, "Đã chọn: $pickedIndexes", Toast.LENGTH_SHORT).show()
            }
            dialog.show(supportFragmentManager, "PickDialog")
        }

        pickAlto.setOnClickListener {
            val dialog = PickDialogFragment(notesListDao) { pickedIndexes ->
                savedAltoNotes = pickedIndexes
                Toast.makeText(this, "Đã chọn: $pickedIndexes", Toast.LENGTH_SHORT).show()
            }
            dialog.show(supportFragmentManager, "PickDialog")
        }

        pickBass.setOnClickListener {
            val dialog = PickDialogFragment(notesListDao) { pickedIndexes ->
                savedBassNotes = pickedIndexes
                Toast.makeText(this, "Đã chọn: $pickedIndexes", Toast.LENGTH_SHORT).show()
            }
            dialog.show(supportFragmentManager, "PickDialog")
        }
    }

    private fun setupSliderWithNotes(slider: RangeSlider, noteRange: Array<String>) {
        slider.setLabelFormatter { value ->
            val index = value.toInt() - 1  // Chuyển đổi giá trị thành index trong mảng
            if (index in noteRange.indices) noteRange[index] else value.toString()
        }
    }

private fun getRandomNotes(slider: RangeSlider, noteRange: Array<String>): List<Int> {
    val currentValues = slider.values
    val minIndex = currentValues[0].toInt() - 1
    val maxIndex = currentValues[1].toInt() - 1

    if (minIndex !in noteRange.indices || maxIndex !in noteRange.indices) return emptyList()

    // Create list of available indices within the selected range
    val availableIndices = (minIndex..maxIndex).toList()
    
    // Get random number of notes to select, between 1 and the range size
    val randomCount = Random.nextInt(1, minOf(availableIndices.size + 1, maxIndex - minIndex + 1))
    
    // Shuffle indices within the valid range and take random amount
    return availableIndices.subList(minIndex, maxIndex + 1).shuffled().take(randomCount)
}

    private fun saveSettings() {
        val gson = com.google.gson.Gson()

        val settings = SettingsEntity(
            id = 1,
            savedTrebleNotes = gson.toJson(savedTrebleNotes),
            savedAltoNotes = gson.toJson(savedAltoNotes),
            savedBassNotes = gson.toJson(savedBassNotes),
            sharpAndFlat = sharpAndFlat.isChecked,
            durationSpinner = durationSpinner.selectedItemPosition,
            noteNamesSpinner = noteNamesSpinner.selectedItemPosition,
            // Lưu giá trị min - max của các slider
            trebleMin = sliderTreble.values[0],
            trebleMax = sliderTreble.values[1],
            altoMin = sliderAlto.values[0],
            altoMax = sliderAlto.values[1],
            bassMin = sliderBass.values[0],
            bassMax = sliderBass.values[1]
        )

        CoroutineScope(Dispatchers.IO).launch {
            settingsDao.saveSettings(settings)
        }
        Toast.makeText(this, "Cài đặt đã được lưu!", Toast.LENGTH_SHORT).show()
    }

    private fun loadSettings() {
        val gson = Gson()

        CoroutineScope(Dispatchers.IO).launch {
            val settings = settingsDao.getSettings()
            if (settings != null) {
                savedTrebleNotes = gson.fromJson(settings.savedTrebleNotes, Array<Int>::class.java).toList()
                savedAltoNotes = gson.fromJson(settings.savedAltoNotes, Array<Int>::class.java).toList()
                savedBassNotes = gson.fromJson(settings.savedBassNotes, Array<Int>::class.java).toList()

                if(savedTrebleNotes.size > 0){
                    checkboxTreble.isChecked = true
                }

                if(savedAltoNotes.size > 0){
                    checkboxAlto.isChecked = true
                }

                if(savedBassNotes.size > 0){
                    checkboxBass.isChecked = true
                }

                sharpAndFlat.isChecked = settings.sharpAndFlat
                durationSpinner.setSelection(settings.durationSpinner)
                noteNamesSpinner.setSelection(settings.noteNamesSpinner)

                // Cập nhật giá trị min - max cho slider
                sliderTreble.setValues(settings.trebleMin, settings.trebleMax)
                sliderAlto.setValues(settings.altoMin, settings.altoMax)
                sliderBass.setValues(settings.bassMin, settings.bassMax)
            }
        }
    }
}
