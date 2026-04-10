package com.example.myapplication;

import android.app.AlertDialog;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText edtNome, edtTelefone, edtEmail, edtCidade;
    Spinner spinner, spinnerFiltro;
    CheckBox checkBox;
    Button btnSalvar;
    ListView ListViewContatos;

    BancoHelper bancoHelper;
    ArrayAdapter<String> adapter;
    ArrayList<String> listaContatos;
    ArrayList<Integer> listaIds;

    int contatoIdAtual = -1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtNome = findViewById(R.id.edtNome);
        edtTelefone = findViewById(R.id.edtTelefone);
        edtEmail = findViewById(R.id.edtEmail);
        edtCidade = findViewById(R.id.edtCidade);
        spinner = findViewById(R.id.spinner);
        spinnerFiltro = findViewById(R.id.spinnerFiltro);
        checkBox = findViewById(R.id.checkBox);
        btnSalvar = findViewById(R.id.btnSalvar);
        ListViewContatos = findViewById(R.id.listViewContatos);

        String[] catregorias = {"Familia", "Amigos", "Trabalho", "Outros"};
        ArrayAdapter<String> adapterGenero = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, catregorias);
        adapterGenero.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapterGenero);

        String[] filtroCategorias = {"Todos", "Família", "Amigos", "Trabalho", "Outros"};
        ArrayAdapter<String> adapterFiltro = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, filtroCategorias);
        adapterFiltro.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFiltro.setAdapter(adapterFiltro);

        btnSalvar.setOnClickListener(v -> {
            String nome = edtNome.getText().toString().trim();
            String telefone = edtTelefone.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String categoria = spinner.getSelectedItem().toString();
            String cidade = edtCidade.getText().toString().trim();
            boolean favorito = checkBox.isChecked();

            if (nome.isEmpty()) {
                Toast.makeText(this, "O nome não pode estar vazio!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (telefone.isEmpty()) {
                Toast.makeText(this, "O telefone não pode estar vazio!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (email.isEmpty()) {
                Toast.makeText(this, "O e-mail não pode estar vazio!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (contatoIdAtual == -1) {
                long resultado = bancoHelper.inserirContatos(nome, telefone, email, categoria, cidade, favorito);
                if (resultado != -1) {
                    Toast.makeText(this, "Contato salvo!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "impossivel salvar contato!", Toast.LENGTH_SHORT).show();
                }
            } else {
                int resultado = bancoHelper.atualizarContatos(contatoIdAtual, nome, telefone, email, categoria, cidade, favorito);
                if (resultado > 0) {
                    Toast.makeText(this, "Contato atualizado!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "impossivel atualizar contato!", Toast.LENGTH_SHORT).show();
                }
            }

            limparCampos();
            carregarContatos();
        });

        ListViewContatos.setOnItemClickListener((parent, view, position, id) -> {
            Cursor cursor = bancoHelper.listarContatos();

            if (cursor.moveToPosition(position)) {
                int idxId = cursor.getColumnIndexOrThrow("id");
                int idxNome = cursor.getColumnIndexOrThrow("nome");
                int idxTelefone = cursor.getColumnIndexOrThrow("telefone");
                int idxEmail = cursor.getColumnIndexOrThrow("email");
                int idxCategoria = cursor.getColumnIndexOrThrow("categoria");
                int idxCidade = cursor.getColumnIndexOrThrow("cidade");
                int idxFavorito = cursor.getColumnIndexOrThrow("favorito");

                contatoIdAtual = cursor.getInt(idxId);
                edtNome.setText(cursor.getString(idxNome));
                edtTelefone.setText(cursor.getString(idxTelefone));
                edtEmail.setText(cursor.getString(idxEmail));
                edtCidade.setText(cursor.getString(idxCidade));

                String categoria = cursor.getString(idxCategoria);
                ArrayAdapter<String> adapterCat = (ArrayAdapter<String>) spinner.getAdapter();
                int posCategoria = adapterCat.getPosition(categoria);
                spinner.setSelection(posCategoria);

                checkBox.setChecked(cursor.getInt(idxFavorito) == 1);
            }

            cursor.close();
        });

        ListViewContatos.setOnItemLongClickListener((parent, view, position, id) -> {
            if (position >= 0 && position < listaIds.size()) {
                int idContato = listaIds.get(position);

                new AlertDialog.Builder(this)
                        .setTitle("Excluir contato")
                        .setMessage("Excluir contato")
                        .setPositiveButton("Sim", (dialog, which) -> {
                            int resultado = bancoHelper.excluirContatos(idContato);
                            if (resultado > 0) {
                                Toast.makeText(this, "Contato excluído!", Toast.LENGTH_SHORT).show();
                                carregarContatos();
                                limparCampos();
                            }
                        })
                        .setNegativeButton("Não", null)
                        .show();
            }
            return true;
        });

        carregarContatos();
    }

        private void carregarContatos() {
            Cursor cursor = bancoHelper.listarContatos();

            listaContatos = new ArrayList<>();
            listaIds = new ArrayList<>();

            if (cursor.moveToFirst()) {
                int idxId = cursor.getColumnIndexOrThrow("id");
                int idxNome = cursor.getColumnIndexOrThrow("nome");
                int idxTelefone = cursor.getColumnIndexOrThrow("telefone");
                int idxEmail = cursor.getColumnIndexOrThrow("email");
                int idxCategoria = cursor.getColumnIndexOrThrow("categoria");
                int idxCidade = cursor.getColumnIndexOrThrow("cidade");

                do {
                    int id = cursor.getInt(idxId);
                    String nome = cursor.getString(idxNome);
                    String telefone = cursor.getString(idxTelefone);
                    String email = cursor.getString(idxEmail);
                    String categoria = cursor.getString(idxCategoria);
                    String cidade = cursor.getString(idxCidade);

                    listaContatos.add(nome + " | " + telefone + " | " + email + " | " + categoria + " | " + cidade);
                    listaIds.add(id);
                } while (cursor.moveToNext());
            }

            cursor.close();

    };
    private void limparCampos() {
        edtNome.setText("");
        edtTelefone.setText("");
        edtEmail.setText("");
        edtCidade.setText("");
        checkBox.setChecked(false);
        spinner.setSelection(0);
        contatoIdAtual = -1;
        btnSalvar.setText("Salvar");
    }
    }
