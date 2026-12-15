package com.example.pokedex;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class PokemonDao {

    private final BancoHelper helper;

    public PokemonDao(Context context) {
        helper = new BancoHelper(context.getApplicationContext());
    }

    // Cada encontro vira um registro no banco
    public void adicionar(PokemonInfo pokemon) {
        ContentValues valores = new ContentValues();
        valores.put(BancoHelper.COL_NUMERO, pokemon.getNumero());
        valores.put(BancoHelper.COL_NOME, pokemon.getNome());
        valores.put(BancoHelper.COL_TIPO, pokemon.getTipo());
        valores.put(BancoHelper.COL_GERACAO, pokemon.getGeracao());
        valores.put(BancoHelper.COL_ENCONTROS, pokemon.getEncontros());

        try (SQLiteDatabase db = helper.getWritableDatabase()) {
            if (db.insert(BancoHelper.TABELA, null, valores) == -1) {
                throw new SQLException("Falha ao salvar o Pokémon");
            }
        }
    }

    public List<PokemonInfo> listar() {
        List<PokemonInfo> lista = new ArrayList<>();
        String sql = "SELECT * FROM " + BancoHelper.TABELA
                + " ORDER BY " + BancoHelper.COL_NUMERO + ", " + BancoHelper.COL_ENCONTROS;

        try (SQLiteDatabase db = helper.getReadableDatabase();
             Cursor cursor = db.rawQuery(sql, null)) {

            while (cursor.moveToNext()) {
                PokemonInfo pokemon = new PokemonInfo(
                        cursor.getInt(cursor.getColumnIndexOrThrow(BancoHelper.COL_NUMERO)),
                        cursor.getString(cursor.getColumnIndexOrThrow(BancoHelper.COL_NOME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(BancoHelper.COL_TIPO)),
                        cursor.getString(cursor.getColumnIndexOrThrow(BancoHelper.COL_GERACAO)));
                pokemon.setEncontros(
                        cursor.getInt(cursor.getColumnIndexOrThrow(BancoHelper.COL_ENCONTROS)));
                lista.add(pokemon);
            }
        }
        return lista;
    }

    // Usado pelo botão de resetar
    public void limpar() {
        try (SQLiteDatabase db = helper.getWritableDatabase()) {
            db.delete(BancoHelper.TABELA, null, null);
        }
    }
}
