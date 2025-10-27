package com.example.tp5

import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AnimalAdapter
    private lateinit var radioLinear: RadioButton
    private lateinit var radioGrid: RadioButton
    private lateinit var btnDeleteSelected: Button
    private lateinit var btnEdit: Button
    private val animalList = mutableListOf<Animal>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewAnimals)
        radioLinear = findViewById(R.id.radioLinear)
        radioGrid = findViewById(R.id.radioGrid)
        btnDeleteSelected = findViewById(R.id.btnDeleteSelected)
        btnEdit = findViewById(R.id.btnEdit)

        // Initialiser la liste d'animaux
        animalList.add(Animal("Chat", "Mammifère", R.drawable.chat))
        animalList.add(Animal("Perroquet", "Oiseau", R.drawable.chat))
        animalList.add(Animal("Tigre", "Mammifère", R.drawable.chat))
        animalList.add(Animal("Éléphant", "Mammifère", R.drawable.chat))
        animalList.add(Animal("Serpent", "Reptile", R.drawable.ic_launcher_foreground))

        // Configurer l'adapter
        adapter = AnimalAdapter(
            animalList,
            onDetailsClick = { animal -> showAnimalDetails(animal) },
            onDeleteClick = { position -> deleteAnimal(position) },
            onCheckChanged = { position, isChecked -> onAnimalChecked(position, isChecked) }
        )

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Gérer les changements de layout
        radioLinear.setOnClickListener {
            recyclerView.layoutManager = LinearLayoutManager(this)
        }

        radioGrid.setOnClickListener {
            recyclerView.layoutManager = GridLayoutManager(this, 2)
        }

        // Bouton supprimer les éléments sélectionnés
        btnDeleteSelected.setOnClickListener {
            deleteSelectedAnimals()
        }

        // Bouton éditer
        btnEdit.setOnClickListener {
            editSelectedAnimal()
        }
    }

    private fun onAnimalChecked(position: Int, isChecked: Boolean) {
        if (isChecked) {
            Toast.makeText(this, "👉 Vous avez coché la position : $position", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showAnimalDetails(animal: Animal) {
        val message = "Nom : ${animal.nom}\nEspèce : ${animal.espece}"
        AlertDialog.Builder(this)
            .setTitle("Détails de l'animal")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }

    private fun deleteAnimal(position: Int) {
        animalList.removeAt(position)
        adapter.notifyItemRemoved(position)
        Toast.makeText(this, "Animal supprimé", Toast.LENGTH_SHORT).show()
    }

    private fun deleteSelectedAnimals() {
        val selectedAnimals = animalList.filter { it.isChecked }

        if (selectedAnimals.isEmpty()) {
            Toast.makeText(this, "Aucun élément sélectionné", Toast.LENGTH_SHORT).show()
            return
        }

        AlertDialog.Builder(this)
            .setTitle("Confirmation")
            .setMessage("Supprimer les éléments sélectionnés ?")
            .setPositiveButton("Oui") { _, _ ->
                animalList.removeAll(selectedAnimals)
                adapter.notifyDataSetChanged()
                Toast.makeText(this, "${selectedAnimals.size} élément(s) supprimé(s)", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Non", null)
            .show()
    }

    private fun editSelectedAnimal() {
        val selectedIndex = animalList.indexOfFirst { it.isChecked }

        if (selectedIndex == -1) {
            Toast.makeText(this, "Veuillez sélectionner un élément à éditer", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedAnimal = animalList[selectedIndex]
        val editText = EditText(this)
        editText.inputType = InputType.TYPE_CLASS_TEXT
        editText.setText(selectedAnimal.nom)

        AlertDialog.Builder(this)
            .setTitle("Éditer l'animal")
            .setMessage("Modifier le nom :")
            .setView(editText)
            .setPositiveButton("Valider") { _, _ ->
                val newName = editText.text.toString().trim()
                if (newName.isNotEmpty()) {
                    animalList[selectedIndex] = selectedAnimal.copy(nom = newName)
                    adapter.notifyItemChanged(selectedIndex)
                    Toast.makeText(this, "Animal modifié avec succès", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Le nom ne peut pas être vide", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Annuler", null)
            .show()
    }
}