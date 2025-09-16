package com.example.practicaacademica01

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // getting the recyclerview by id
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerPersonas)

        // this creates a vertical layout Manager
        recyclerView.layoutManager = LinearLayoutManager(this)

        // ArrayList of class Alumno
        val data = ArrayList<Alumno>()

        // Add elements to my data list
        for (i in 1..50) {
            data.add(
                Alumno(
                    nombre = "Jonathan López Montero",
                    cuenta = "20192025",
                    correo = "J125@ucol.mx",
                    imagen = "https://i.pinimg.com/236x/e0/b8/3e/e0b83e84afe193922892917ddea28109.jpg"
                )
            )

            data.add(
                Alumno(
                    nombre = "Sofía Ramírez Vega",
                    cuenta = "20192030",
                    correo = "sramirez@ujal.mx",
                    imagen = "https://picsum.photos/id/1016/200/200"
                )
            )

            data.add(
                Alumno(
                    nombre = "Lucía Hernández Gómez",
                    cuenta = "20192028",
                    correo = "lhernandez@ujal.mx",
                    imagen = "https://picsum.photos/id/1014/200/200"
                )
            )

            data.add(
                Alumno(
                    nombre = "Carlos Méndez Ruiz",
                    cuenta = "20192027",
                    correo = "cmendez@ujal.mx",
                    imagen = "https://picsum.photos/id/1013/200/200"
                )
            )


            data.add(
                Alumno(
                    nombre = "Ana López Torres",
                    cuenta = "20192026",
                    correo = "alopez@ujal.mx",
                    imagen = "https://picsum.photos/id/1012/200/200"
                )
            )

            data.add(
                Alumno(
                    nombre = "Miguel Ángel Torres",
                    cuenta = "20192029",
                    correo = "mtorres@ujal.mx",
                    imagen = "https://picsum.photos/id/1015/200/200"
                )
            )

            data.add(
                Alumno(
                    nombre = "Diego Castillo Pérez",
                    cuenta = "20192031",
                    correo = "dcastillo@ujal.mx",
                    imagen = "https://picsum.photos/id/1017/200/200"
                )
            )

            data.add(
                Alumno(
                    nombre = "Valeria Mendoza López",
                    cuenta = "20192032",
                    correo = "vmendoza@ujal.mx",
                    imagen = "https://picsum.photos/id/1018/200/200"
                )
            )
            data.add(
                Alumno(
                    nombre = "José Navor Ramirez",
                    cuenta = "20192025",
                    correo = "jmorfin@ujal.mx",
                    imagen = "https://picsum.photos/id/1011/200/200"
                )
            )

            data.add(
                Alumno(
                    nombre = "Fernando García Ruiz",
                    cuenta = "20192033",
                    correo = "fgarcia@ujal.mx",
                    imagen = "https://picsum.photos/id/1019/200/200"
                )
            )
        }

        // Pass the ArrayList to our Adapter
        val adapter = AlumnoAdapter(this, data)

        // Setting the Adapter with the recyclerview
        recyclerView.adapter = adapter
    }
}
