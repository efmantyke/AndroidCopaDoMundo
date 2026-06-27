package br.edu.ufam.copadomundo;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

public class EntityMenuActivity extends Activity {
    private String entity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        entity = getIntent().getStringExtra("entity");
        if (entity == null) {
            entity = EntityInfo.CIDADES;
        }

        LinearLayout root = UiHelper.createRoot(this, EntityInfo.menuBackground(entity));

        Button voltar = UiHelper.button(this, "Voltar");
        root.addView(voltar);
        voltar.setOnClickListener(view -> finish());

        root.addView(UiHelper.title(this, EntityInfo.title(entity), 28));

        Button mostrar = UiHelper.button(this, "Mostrar");
        root.addView(mostrar);
        mostrar.setOnClickListener(view -> openList(entity));

        if (EntityInfo.CIDADES.equals(entity)) {
            LinearLayout acessoRow = UiHelper.row(this);
            Button aeroporto = UiHelper.rowButton(this, "Aeroporto");
            Button hotel = UiHelper.rowButton(this, "Hotel");
            Button estadio = UiHelper.rowButton(this, "Estádio");
            acessoRow.addView(aeroporto);
            acessoRow.addView(hotel);
            acessoRow.addView(estadio);
            root.addView(acessoRow);

            aeroporto.setOnClickListener(view -> openMenu(EntityInfo.AEROPORTOS));
            hotel.setOnClickListener(view -> openMenu(EntityInfo.HOTEIS));
            estadio.setOnClickListener(view -> openMenu(EntityInfo.ESTADIOS));
        }

        LinearLayout actionsRow = UiHelper.row(this);
        Button adicionar = UiHelper.rowButton(this, "Adicionar");
        Button atualizar = UiHelper.rowButton(this, "Atualizar");
        Button remover = UiHelper.rowButton(this, "Remover");

        actionsRow.addView(adicionar);
        if (EntityInfo.CIDADES.equals(entity) || EntityInfo.JOGOS.equals(entity)) {
            actionsRow.addView(atualizar);
        }
        actionsRow.addView(remover);
        root.addView(actionsRow);

        adicionar.setOnClickListener(view -> openForm(entity, EntityInfo.ACTION_ADD));
        atualizar.setOnClickListener(view -> openForm(entity, EntityInfo.ACTION_UPDATE));
        remover.setOnClickListener(view -> openForm(entity, EntityInfo.ACTION_REMOVE));
    }

    private void openMenu(String selectedEntity) {
        Intent intent = new Intent(this, EntityMenuActivity.class);
        intent.putExtra("entity", selectedEntity);
        startActivity(intent);
    }

    private void openList(String selectedEntity) {
        Intent intent = new Intent(this, ListActivity.class);
        intent.putExtra("entity", selectedEntity);
        startActivity(intent);
    }

    private void openForm(String selectedEntity, String action) {
        Intent intent = new Intent(this, FormActivity.class);
        intent.putExtra("entity", selectedEntity);
        intent.putExtra("action", action);
        startActivity(intent);
    }
}
