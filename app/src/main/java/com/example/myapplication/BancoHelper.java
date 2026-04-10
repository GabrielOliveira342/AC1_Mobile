package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BancoHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "Contatos.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_NAME = "contatos";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NOME = "nome";
    private static final String COLUMN_TELEFONE = "telefone";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_CATEGORIA = "categoria";
    private static final String COLUMN_CIDADE = "cidade";
    private static final String COLUMN_FAVORITOS = "favoritos";

    public BancoHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_NOME + " TEXT, "
                + COLUMN_TELEFONE + " TEXT, "
                + COLUMN_EMAIL + " TEXT, "
                + COLUMN_CATEGORIA + " TEXT, "
                + COLUMN_CIDADE + " TEXT,"
                + COLUMN_FAVORITOS + " INTEGER )";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public long inserirContatos(String nome, String telefone, String email, String categoria, String cidade, boolean favoritos) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOME, nome);
        values.put(COLUMN_TELEFONE, telefone);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_CATEGORIA, categoria);
        values.put(COLUMN_CIDADE, cidade);
        values.put(COLUMN_FAVORITOS, favoritos ? 1 : 0);

        return db.insert(TABLE_NAME, null, values);
    }

    public Cursor listarContatos() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }

    public int atualizarContatos(int id, String nome, String telefone, String email, String categoria, String cidade, boolean favoritos) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOME, nome);
        values.put(COLUMN_TELEFONE, telefone);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_CATEGORIA, categoria);
        values.put(COLUMN_CIDADE, cidade);
        values.put(COLUMN_FAVORITOS, favoritos ? 1 : 0);

        return db.update(TABLE_NAME, values, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }

    public int excluirContatos(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_NAME, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }
}