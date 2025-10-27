package com.example.tp5

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class AnimalAdapter(
    private val animals: MutableList<Animal>,
    private val onDetailsClick: (Animal) -> Unit,
    private val onDeleteClick: (Int) -> Unit,
    private val onCheckChanged: (Int, Boolean) -> Unit
) : RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder>()  {

    class AnimalViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkBox: CheckBox = itemView.findViewById(R.id.checkBoxAnimal)
        val imageAnimal: ImageView = itemView.findViewById(R.id.imageAnimal)
        val textNom: TextView = itemView.findViewById(R.id.textNomAnimal)
        val textEspece: TextView = itemView.findViewById(R.id.textEspeceAnimal)
        val btnDetails: ImageButton = itemView.findViewById(R.id.btnDetails)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.animal_item, parent, false)
        return AnimalViewHolder(view)
    }

    override fun onBindViewHolder(holder: AnimalViewHolder, position: Int) {
        val animal = animals[position]

        holder.checkBox.isChecked = animal.isChecked
        holder.imageAnimal.setImageResource(animal.image)
        holder.textNom.text = animal.nom
        holder.textEspece.text = animal.espece

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            val currentPosition = holder.adapterPosition
            if (currentPosition != RecyclerView.NO_POSITION) {
                animals[currentPosition].isChecked = isChecked
                onCheckChanged(currentPosition, isChecked)
            }
            else{}
        }

        holder.btnDetails.setOnClickListener {
            onDetailsClick(animal)
        }

        holder.btnDelete.setOnClickListener {
            onDeleteClick(position)
        }
    }

    override fun getItemCount() = animals.size
}