package br.edu.ufam.copadomundo;

import android.app.Activity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class ListActivity extends Activity {
    private DBHelper dbHelper;
    private String entity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dbHelper = new DBHelper(this);
        entity = getIntent().getStringExtra("entity");
        if (entity == null) {
            entity = EntityInfo.CIDADES;
        }

        LinearLayout root = UiHelper.createScrollRoot(this, UiHelper.YELLOW);

        Button voltar = UiHelper.button(this, "Voltar");
        root.addView(voltar);
        voltar.setOnClickListener(view -> finish());

        root.addView(UiHelper.title(this, addedTitle(), 24));
        root.addView(UiHelper.label(this, header()));

        TextView list = UiHelper.label(this, buildListText());
        list.setTextSize(17);
        root.addView(list);
    }

    private String addedTitle() {
        switch (entity) {
            case EntityInfo.CIDADES:
                return "Cidades adicionadas:";
            case EntityInfo.AEROPORTOS:
                return "Aeroportos adicionados:";
            case EntityInfo.HOTEIS:
                return "Hotéis adicionados:";
            case EntityInfo.ESTADIOS:
                return "Estádios adicionados:";
            case EntityInfo.JOGOS:
                return "Jogos adicionados:";
            default:
                return "Registros adicionados:";
        }
    }

    private String header() {
        switch (entity) {
            case EntityInfo.CIDADES:
                return "ID da cidade - Nome da cidade";
            case EntityInfo.AEROPORTOS:
                return "ID do aeroporto - Nome do aeroporto - ID da cidade";
            case EntityInfo.HOTEIS:
                return "ID do hotel - Nome do hotel - ID da cidade";
            case EntityInfo.ESTADIOS:
                return "ID do estádio - Nome do estádio - ID da cidade";
            case EntityInfo.JOGOS:
                return "ID do jogo - Nome do jogo - ID do estádio - Data";
            default:
                return "Registros";
        }
    }

    private String buildListText() {
        StringBuilder builder = new StringBuilder();
        Cursor cursor = null;
        try {
            switch (entity) {
                case EntityInfo.CIDADES:
                    cursor = dbHelper.listarCidades();
                    while (cursor.moveToNext()) {
                        builder.append(cursor.getInt(0)).append(" - ")
                                .append(cursor.getString(1)).append("\n\n");
                    }
                    break;
                case EntityInfo.AEROPORTOS:
                    cursor = dbHelper.listarAeroportos();
                    while (cursor.moveToNext()) {
                        builder.append(cursor.getInt(0)).append(" - ")
                                .append(cursor.getString(1)).append(" - ")
                                .append(cursor.getInt(2)).append("\n\n");
                    }
                    break;
                case EntityInfo.HOTEIS:
                    cursor = dbHelper.listarHoteis();
                    while (cursor.moveToNext()) {
                        builder.append(cursor.getInt(0)).append(" - ")
                                .append(cursor.getString(1)).append(" - ")
                                .append(cursor.getInt(2)).append("\n\n");
                    }
                    break;
                case EntityInfo.ESTADIOS:
                    cursor = dbHelper.listarEstadios();
                    while (cursor.moveToNext()) {
                        builder.append(cursor.getInt(0)).append(" - ")
                                .append(cursor.getString(1)).append(" - ")
                                .append(cursor.getInt(2)).append("\n\n");
                    }
                    break;
                case EntityInfo.JOGOS:
                    cursor = dbHelper.listarJogos();
                    while (cursor.moveToNext()) {
                        builder.append(cursor.getInt(0)).append(" - ")
                                .append(cursor.getString(1)).append(" - ")
                                .append(cursor.getInt(2)).append(" - ")
                                .append(cursor.getString(3)).append("\n\n");
                    }
                    break;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }

        if (builder.length() == 0) {
            return "Nenhum registro cadastrado.";
        }
        return builder.toString();
    }
}
