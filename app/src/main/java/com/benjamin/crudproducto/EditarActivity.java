package com.benjamin.crudproducto;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditarActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar);

        SQLiteDatabase db = openOrCreateDatabase("BD_INVENTARIO", Context.MODE_PRIVATE, null);
        int codigo = getIntent().getIntExtra("CODIGO", 0);

        EditText edtNombre = findViewById(R.id.edt_editar_nombre);
        EditText edtDesc = findViewById(R.id.edt_editar_desc);
        Button btnActualizar = findViewById(R.id.btn_actualizar_final);

        // Cargar datos actuales en los campos
        Cursor cursor = db.rawQuery("SELECT * FROM PRODUCTOS WHERE CODIGO=" + codigo, null);
        if(cursor.moveToNext()){
            edtNombre.setText(cursor.getString(1));
            edtDesc.setText(cursor.getString(2));
        }

        // UPDATE
        btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nuevoNombre = edtNombre.getText().toString();
                String nuevaDesc = edtDesc.getText().toString();

                String sql = "UPDATE PRODUCTOS SET NOMBRE=?, DESCRIPCION=? WHERE CODIGO=?";
                SQLiteStatement stmt = db.compileStatement(sql);
                stmt.bindString(1, nuevoNombre);
                stmt.bindString(2, nuevaDesc);
                stmt.bindLong(3, codigo);
                stmt.execute();

                Toast.makeText(EditarActivity.this, "Actualizado", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(EditarActivity.this, ListarActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}