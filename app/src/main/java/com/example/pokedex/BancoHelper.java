package com.example.pokedex;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BancoHelper extends SQLiteOpenHelper {

    private static final String NOME_BANCO = "pokedex.db";
    private static final int VERSAO_BANCO = 1;

    public static final String TABELA = "pokemon";
    public static final String COL_ID = "id";
    public static final String COL_NUMERO = "numero";
    public static final String COL_NOME = "nome";
    public static final String COL_TIPO = "tipo";
    public static final String COL_GERACAO = "geracao";
    public static final String COL_ENCONTROS = "encontros";

    public BancoHelper(Context context) {
        super(context, NOME_BANCO, null, VERSAO_BANCO);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABELA + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NUMERO + " INTEGER NOT NULL, "
                + COL_NOME + " TEXT NOT NULL, "
                + COL_TIPO + " TEXT NOT NULL, "
                + COL_GERACAO + " TEXT NOT NULL, "
                + COL_ENCONTROS + " INTEGER NOT NULL)");
    }

    // Chamado quando VERSAO_BANCO aumenta. Recria a tabela (apaga os dados antigos).
    @Override
    public void onUpgrade(SQLiteDatabase db, int versaoAntiga, int versaoNova) {
        db.execSQL("DROP TABLE IF EXISTS " + TABELA);
        onCreate(db);
    }
}
