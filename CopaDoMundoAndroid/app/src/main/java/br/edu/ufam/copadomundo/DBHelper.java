package br.edu.ufam.copadomundo;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "CopaBD.db";
    private static final int DATABASE_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE cidades (" +
                "id_cidade INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, " +
                "nome_cidade TEXT NOT NULL)");

        db.execSQL("CREATE TABLE estadios (" +
                "id_estadio INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, " +
                "nome_estadio TEXT NOT NULL, " +
                "id_cidade_estadio INTEGER NOT NULL, " +
                "FOREIGN KEY (id_cidade_estadio) REFERENCES cidades(id_cidade))");

        db.execSQL("CREATE TABLE aeroportos (" +
                "id_aeroporto INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, " +
                "nome_aeroporto TEXT NOT NULL, " +
                "id_cidade_aeroporto INTEGER NOT NULL, " +
                "FOREIGN KEY (id_cidade_aeroporto) REFERENCES cidades(id_cidade))");

        db.execSQL("CREATE TABLE hoteis (" +
                "id_hotel INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, " +
                "nome_hotel TEXT NOT NULL, " +
                "id_cidade_hotel INTEGER NOT NULL, " +
                "FOREIGN KEY (id_cidade_hotel) REFERENCES cidades(id_cidade))");

        db.execSQL("CREATE TABLE jogos (" +
                "id_jogo INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, " +
                "nome_jogo TEXT NOT NULL, " +
                "id_estadio_jogo INTEGER NOT NULL, " +
                "data_jogo TEXT NOT NULL, " +
                "FOREIGN KEY (id_estadio_jogo) REFERENCES estadios(id_estadio))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS jogos");
        db.execSQL("DROP TABLE IF EXISTS hoteis");
        db.execSQL("DROP TABLE IF EXISTS aeroportos");
        db.execSQL("DROP TABLE IF EXISTS estadios");
        db.execSQL("DROP TABLE IF EXISTS cidades");
        onCreate(db);
    }

    public long inserirCidade(String nomeCidade) {
        ContentValues values = new ContentValues();
        values.put("nome_cidade", nomeCidade);
        return getWritableDatabase().insertOrThrow("cidades", null, values);
    }

    public int atualizarCidade(int idCidade, String novoNome) {
        ContentValues values = new ContentValues();
        values.put("nome_cidade", novoNome);
        return getWritableDatabase().update("cidades", values, "id_cidade = ?", new String[]{String.valueOf(idCidade)});
    }

    public int removerCidade(int idCidade) {
        return getWritableDatabase().delete("cidades", "id_cidade = ?", new String[]{String.valueOf(idCidade)});
    }

    public Cursor listarCidades() {
        return getReadableDatabase().rawQuery(
                "SELECT id_cidade, nome_cidade FROM cidades ORDER BY id_cidade", null);
    }

    public long inserirAeroporto(int idCidade, String nomeAeroporto) {
        ContentValues values = new ContentValues();
        values.put("nome_aeroporto", nomeAeroporto);
        values.put("id_cidade_aeroporto", idCidade);
        return getWritableDatabase().insertOrThrow("aeroportos", null, values);
    }

    public int removerAeroporto(int idAeroporto) {
        return getWritableDatabase().delete("aeroportos", "id_aeroporto = ?", new String[]{String.valueOf(idAeroporto)});
    }

    public Cursor listarAeroportos() {
        return getReadableDatabase().rawQuery(
                "SELECT id_aeroporto, nome_aeroporto, id_cidade_aeroporto FROM aeroportos ORDER BY id_aeroporto", null);
    }

    public long inserirHotel(int idCidade, String nomeHotel) {
        ContentValues values = new ContentValues();
        values.put("nome_hotel", nomeHotel);
        values.put("id_cidade_hotel", idCidade);
        return getWritableDatabase().insertOrThrow("hoteis", null, values);
    }

    public int removerHotel(int idHotel) {
        return getWritableDatabase().delete("hoteis", "id_hotel = ?", new String[]{String.valueOf(idHotel)});
    }

    public Cursor listarHoteis() {
        return getReadableDatabase().rawQuery(
                "SELECT id_hotel, nome_hotel, id_cidade_hotel FROM hoteis ORDER BY id_hotel", null);
    }

    public long inserirEstadio(int idCidade, String nomeEstadio) {
        ContentValues values = new ContentValues();
        values.put("nome_estadio", nomeEstadio);
        values.put("id_cidade_estadio", idCidade);
        return getWritableDatabase().insertOrThrow("estadios", null, values);
    }

    public int removerEstadio(int idEstadio) {
        return getWritableDatabase().delete("estadios", "id_estadio = ?", new String[]{String.valueOf(idEstadio)});
    }

    public Cursor listarEstadios() {
        return getReadableDatabase().rawQuery(
                "SELECT id_estadio, nome_estadio, id_cidade_estadio FROM estadios ORDER BY id_estadio", null);
    }

    public long inserirJogo(int idEstadio, String nomeJogo, String dataJogo) {
        ContentValues values = new ContentValues();
        values.put("nome_jogo", nomeJogo);
        values.put("id_estadio_jogo", idEstadio);
        values.put("data_jogo", dataJogo);
        return getWritableDatabase().insertOrThrow("jogos", null, values);
    }

    public int atualizarJogo(int idJogo, int idEstadio, String nomeJogo, String dataJogo) {
        ContentValues values = new ContentValues();
        values.put("nome_jogo", nomeJogo);
        values.put("id_estadio_jogo", idEstadio);
        values.put("data_jogo", dataJogo);
        return getWritableDatabase().update("jogos", values, "id_jogo = ?", new String[]{String.valueOf(idJogo)});
    }

    public int removerJogo(int idJogo) {
        return getWritableDatabase().delete("jogos", "id_jogo = ?", new String[]{String.valueOf(idJogo)});
    }

    public Cursor listarJogos() {
        return getReadableDatabase().rawQuery(
                "SELECT id_jogo, nome_jogo, id_estadio_jogo, data_jogo FROM jogos ORDER BY id_jogo", null);
    }
}
