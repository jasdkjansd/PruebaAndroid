package com.benjamin.crudproducto;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class VerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver); // Crea este XML (antes era activity_detalle)

        SQLiteDatabase db = openOrCreateDatabase("BD_INVENTARIO", Context.MODE_PRIVATE, null);

        // Recibir CODIGO
        int codigo = getIntent().getIntExtra("CODIGO", 0);

        TextView tvCodigo = findViewById(R.id.tv_ver_codigo);
        TextView tvNombre = findViewById(R.id.tv_ver_nombre);
        TextView tvDesc = findViewById(R.id.tv_ver_desc);

        Button btnEditar = findViewById(R.id.btn_ir_editar);
        Button btnEliminar = findViewById(R.id.btn_eliminar);

        // Cargar Datos
        Cursor cursor = db.rawQuery("SELECT * FROM PRODUCTOS WHERE CODIGO = " + codigo, null);
        if(cursor.moveToNext()){
            tvCodigo.setText("Código: " + cursor.getInt(0));
            tvNombre.setText(cursor.getString(1));
            tvDesc.setText(cursor.getString(2));
        }

        // 6. ELIMINAR (Punto 6: Eliminar y redireccionar a ListarActivity)
        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String sql = "DELETE FROM PRODUCTOS WHERE CODIGO = ?";
                    SQLiteStatement stmt = db.compileStatement(sql);
                    stmt.bindLong(1, codigo);
                    stmt.execute();

                    Toast.makeText(VerActivity.this, "Eliminado", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(VerActivity.this, ListarActivity.class);
                    startActivity(intent);
                    finish();
                } catch (Exception e){
                    e.printStackTrace();
                }
            }
        });

        // 5. EDITAR (Botón Editar redirige a EditarActivity)
        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VerActivity.this, EditarActivity.class);
                intent.putExtra("CODIGO", codigo);
                startActivity(intent);
            }
        });
    }
}