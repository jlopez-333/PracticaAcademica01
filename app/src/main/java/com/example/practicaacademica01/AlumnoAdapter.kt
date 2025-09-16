package com.example.practicaacademica01

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class AlumnoAdapter(
    private val context: Context,
    private val listAlumnos: List<Alumno>
) : RecyclerView.Adapter<AlumnoAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // inflates the item_persona view
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_personas, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val alumno = listAlumnos[position]

        // sets the image to the imageview from our itemHolder class
        Glide.with(context).load(alumno.imagen).into(holder.imgFoto)

        // sets the text to the textview from our itemHolder class
        holder.nombre.text = alumno.nombre
        holder.numCuenta.text = alumno.cuenta
    }

    override fun getItemCount(): Int {
        return listAlumnos.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgFoto: ImageView = itemView.findViewById(R.id.imgPersona)
        val nombre: TextView = itemView.findViewById(R.id.tvNombre)
        val numCuenta: TextView = itemView.findViewById(R.id.tvCuenta)
    }
}
