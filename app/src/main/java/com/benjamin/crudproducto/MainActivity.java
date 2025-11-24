package com.benjamin.crudproducto;

import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main); // Layout sencillo (Bienvenida/Cargando)

        // 1. CREAR BASE DE DATOS Y TABLA "PRODUCTOS"
        // Usamos openOrCreateDatabase como en tu ejemplo
        try {
            SQLiteDatabase db = openOrCreateDatabase("BD_INVENTARIO", Context.MODE_PRIVATE, null);
            db.execSQL("CREATE TABLE IF NOT EXISTS PRODUCTOS (CODIGO INTEGER PRIMARY KEY AUTOINCREMENT, NOMBRE VARCHAR, DESCRIPCION VARCHAR)");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 2. HILO DE 5 SEGUNDOS
        Thread thread = new Thread() {
            @Override
            public void run() {
                try {
                    sleep(5000); // Espera 5 segundos
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    // 3. REDIRIGIR A "ListarActivity"
                    Intent intent = new Intent(MainActivity.this, ListarActivity.class);
                    startActivity(intent);
                    finish(); // Finaliza esta activity para no volver atrás
                }
            }
        };
        thread.start();
    }
}