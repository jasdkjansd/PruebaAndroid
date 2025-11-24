package com.benjamin.crudproducto;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ListarActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<String> listaInformacion;
    ArrayList<Producto> listaProductos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listar); // Asegúrate de crear este XML con el ListView

        SQLiteDatabase db = openOrCreateDatabase("BD_INVENTARIO", Context.MODE_PRIVATE, null);

        listView = findViewById(R.id.lista_productos); // ID en XML: lista_productos
        Button btnAgregar = findViewById(R.id.btn_ir_agregar); // ID en XML: btn_ir_agregar

        listaProductos = new ArrayList<>();
        listaInformacion = new ArrayList<>();

        // SELECT * FROM PRODUCTOS
        Cursor cursor = db.rawQuery("SELECT * FROM PRODUCTOS", null);

        while(cursor.moveToNext()){
            Producto prod = new Producto();
            prod.CODIGO = cursor.getInt(0);
            prod.NOMBRE = cursor.getString(1);
            prod.DESCRIPCION = cursor.getString(2);

            listaProductos.add(prod);
            // Formato visual en la lista
            listaInformacion.add(prod.CODIGO + " - " + prod.NOMBRE);
        }

        ArrayAdapter<String> adaptador = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaInformacion);
        listView.setAdapter(adaptador);

        // CLICK EN ITEM -> IR A "VerActivity"
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Producto seleccionado = listaProductos.get(position);

                Intent intent = new Intent(ListarActivity.this, VerActivity.class);
                intent.putExtra("CODIGO", seleccionado.CODIGO); // Pasamos la PK
                startActivity(intent);
            }
        });

        // BOTÓN AGREGAR -> IR A "AgregarActivity"
        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ListarActivity.this, AgregarActivity.class);
                startActivity(intent);
            }
        });
    }
}