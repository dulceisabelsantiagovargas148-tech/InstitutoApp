package com.example.institutoapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    lateinit var db: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtId = findViewById<EditText>(R.id.txtId)
        val txtNombre = findViewById<EditText>(R.id.txtNombre)
        val txtCarrera = findViewById<EditText>(R.id.txtCarrera)
        val txtAsistencia = findViewById<EditText>(R.id.txtAsistencia)

        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnMostrar = findViewById<Button>(R.id.btnMostrar)
        val btnActualizar = findViewById<Button>(R.id.btnActualizar)
        val btnEliminar = findViewById<Button>(R.id.btnEliminar)

        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        db = DBHelper(this)

        // GUARDAR
        btnGuardar.setOnClickListener {

            val nombre = txtNombre.text.toString()
            val carrera = txtCarrera.text.toString()
            val asistencia = txtAsistencia.text.toString()

            if(nombre.isEmpty() || carrera.isEmpty() || asistencia.isEmpty()){

                Toast.makeText(
                    this,
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT
                ).show()

            }else{

                val res = db.insertar(
                    nombre,
                    carrera,
                    asistencia
                )

                if(res){

                    Toast.makeText(
                        this,
                        "Registro guardado",
                        Toast.LENGTH_SHORT
                    ).show()

                    txtNombre.setText("")
                    txtCarrera.setText("")
                    txtAsistencia.setText("")

                }else{

                    Toast.makeText(
                        this,
                        "Error al guardar",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        // MOSTRAR
        btnMostrar.setOnClickListener {

            val cursor = db.consultar()

            var datos = ""

            if(cursor.count == 0){

                txtResultado.text = "No hay registros"

            }else{

                while(cursor.moveToNext()){

                    datos +=
                        "ID: ${cursor.getString(0)}\n" +
                                "Nombre: ${cursor.getString(1)}\n" +
                                "Carrera: ${cursor.getString(2)}\n" +
                                "Asistencia: ${cursor.getString(3)}\n\n"
                }

                txtResultado.text = datos
            }
        }

        // ACTUALIZAR
        btnActualizar.setOnClickListener {

            val id = txtId.text.toString()
            val nombre = txtNombre.text.toString()
            val carrera = txtCarrera.text.toString()
            val asistencia = txtAsistencia.text.toString()

            if(id.isEmpty()){

                Toast.makeText(
                    this,
                    "Ingresa el ID",
                    Toast.LENGTH_SHORT
                ).show()

            }else{

                val res = db.actualizar(
                    id,
                    nombre,
                    carrera,
                    asistencia
                )

                if(res){

                    Toast.makeText(
                        this,
                        "Registro actualizado",
                        Toast.LENGTH_SHORT
                    ).show()

                }else{

                    Toast.makeText(
                        this,
                        "No existe el ID",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        // ELIMINAR
        btnEliminar.setOnClickListener {

            val id = txtId.text.toString()

            if(id.isEmpty()){

                Toast.makeText(
                    this,
                    "Ingresa el ID",
                    Toast.LENGTH_SHORT
                ).show()

            }else{

                val res = db.eliminar(id)

                if(res){

                    Toast.makeText(
                        this,
                        "Registro eliminado",
                        Toast.LENGTH_SHORT
                    ).show()

                    txtId.setText("")
                    txtNombre.setText("")
                    txtCarrera.setText("")
                    txtAsistencia.setText("")

                }else{

                    Toast.makeText(
                        this,
                        "No existe el ID",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}