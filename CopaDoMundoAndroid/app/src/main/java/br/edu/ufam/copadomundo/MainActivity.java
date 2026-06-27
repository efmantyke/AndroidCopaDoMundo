package br.edu.ufam.copadomundo;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = UiHelper.createRoot(this, UiHelper.YELLOW);
        root.addView(UiHelper.title(this, "Copa do Mundo", 28));

        Button cidades = UiHelper.button(this, "Cidades");
        Button jogos = UiHelper.button(this, "Jogos");
        root.addView(cidades);
        root.addView(jogos);

        cidades.setOnClickListener(view -> openMenu(EntityInfo.CIDADES));
        jogos.setOnClickListener(view -> openMenu(EntityInfo.JOGOS));
    }

    private void openMenu(String entity) {
        Intent intent = new Intent(this, EntityMenuActivity.class);
        intent.putExtra("entity", entity);
        startActivity(intent);
    }
}
