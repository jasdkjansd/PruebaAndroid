package com.benjamin.crudproducto;

import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AgregarActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar);

        SQLiteDatabase db = openOrCreateDatabase("BD_INVENTARIO", Context.MODE_PRIVATE, null);

        Button btnGuardar = findViewById(R.id.btn_guardar_nuevo); // ID en XML
        EditText edtNombre = findViewById(R.id.input_nuevo_nombre);
        EditText edtDesc = findViewById(R.id.input_nueva_descripcion);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = edtNombre.getText().toString();
                String desc = edtDesc.getText().toString();

                if(!nombre.isEmpty() && !desc.isEmpty()){
                    // INSERT INTO PRODUCTOS
                    String sql = "INSERT INTO PRODUCTOS (NOMBRE, DESCRIPCION) VALUES (?, ?)";
                    SQLiteStatement stmt = db.compileStatement(sql);
                    stmt.bindString(1, nombre);
                    stmt.bindString(2, desc);
                    stmt.execute();

                    Toast.makeText(AgregarActivity.this, "Producto Agregado", Toast.LENGTH_SHORT).show();

                    // Volver a la lista
                    Intent intent = new Intent(AgregarActivity.this, ListarActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(AgregarActivity.this, "Complete los campos", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}