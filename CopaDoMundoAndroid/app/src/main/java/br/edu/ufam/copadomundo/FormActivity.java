package br.edu.ufam.copadomundo;

import android.app.Activity;
import android.app.AlertDialog;
import android.database.sqlite.SQLiteConstraintException;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;

import java.util.ArrayList;
import java.util.List;

public class FormActivity extends Activity {
    private DBHelper dbHelper;
    private String entity;
    private String action;
    private final List<EditText> fields = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dbHelper = new DBHelper(this);
        entity = getIntent().getStringExtra("entity");
        action = getIntent().getStringExtra("action");
        if (entity == null) {
            entity = EntityInfo.CIDADES;
        }
        if (action == null) {
            action = EntityInfo.ACTION_ADD;
        }

        LinearLayout root = UiHelper.createScrollRoot(this, UiHelper.YELLOW);

        Button voltar = UiHelper.button(this, "Voltar");
        root.addView(voltar);
        voltar.setOnClickListener(view -> finish());

        root.addView(UiHelper.title(this, formTitle(), 25));
        addFields(root);

        Button ok = UiHelper.button(this, "OK");
        root.addView(ok);
        ok.setOnClickListener(view -> executeAction());
    }

    private String formTitle() {
        if (EntityInfo.ACTION_ADD.equals(action)) {
            switch (entity) {
                case EntityInfo.CIDADES:
                    return "Adicione uma cidade:";
                case EntityInfo.AEROPORTOS:
                    return "Adicione um aeroporto:";
                case EntityInfo.HOTEIS:
                    return "Adicione um hotel:";
                case EntityInfo.ESTADIOS:
                    return "Adicione um estádio:";
                case EntityInfo.JOGOS:
                    return "Adicione um jogo:";
                default:
                    return "Adicionar registro:";
            }
        }
        if (EntityInfo.ACTION_UPDATE.equals(action)) {
            if (EntityInfo.JOGOS.equals(entity)) {
                return "Atualize um jogo:";
            }
            return "Atualize uma cidade:";
        }
        switch (entity) {
            case EntityInfo.CIDADES:
                return "Remova uma cidade:";
            case EntityInfo.AEROPORTOS:
                return "Remova um aeroporto:";
            case EntityInfo.HOTEIS:
                return "Remova um hotel:";
            case EntityInfo.ESTADIOS:
                return "Remova um estádio:";
            case EntityInfo.JOGOS:
                return "Remova um jogo:";
            default:
                return "Remover registro:";
        }
    }

    private void addFields(LinearLayout root) {
        fields.clear();
        if (EntityInfo.ACTION_REMOVE.equals(action)) {
            switch (entity) {
                case EntityInfo.CIDADES:
                    addNumberField(root, "ID da Cidade:", "Ex.: 1");
                    break;
                case EntityInfo.AEROPORTOS:
                    addNumberField(root, "ID do aeroporto:", "Ex.: 1");
                    break;
                case EntityInfo.HOTEIS:
                    addNumberField(root, "ID do hotel:", "Ex.: 1");
                    break;
                case EntityInfo.ESTADIOS:
                    addNumberField(root, "ID do estádio:", "Ex.: 1");
                    break;
                case EntityInfo.JOGOS:
                    addNumberField(root, "ID do jogo:", "Ex.: 1");
                    break;
            }
            return;
        }

        if (EntityInfo.ACTION_UPDATE.equals(action)) {
            if (EntityInfo.CIDADES.equals(entity)) {
                addNumberField(root, "ID da Cidade:", "Ex.: 1");
                addTextField(root, "Novo nome da Cidade:", "Ex.: Manaus");
            } else if (EntityInfo.JOGOS.equals(entity)) {
                addNumberField(root, "ID do jogo:", "Ex.: 1");
                addNumberField(root, "ID do estádio:", "Ex.: 1");
                addTextField(root, "Quem vai participar do jogo?", "Ex.: Alemanha X Argentina");
                addTextField(root, "Quando vai ser o jogo?", "Ex.: 13/07/2014");
            }
            return;
        }

        switch (entity) {
            case EntityInfo.CIDADES:
                addTextField(root, "Nome da Cidade:", "Ex.: Manaus");
                break;
            case EntityInfo.AEROPORTOS:
                addNumberField(root, "ID da cidade:", "Ex.: 1");
                addTextField(root, "Nome do aeroporto:", "Ex.: Eduardo Gomes");
                break;
            case EntityInfo.HOTEIS:
                addNumberField(root, "ID da cidade:", "Ex.: 1");
                addTextField(root, "Nome do hotel:", "Ex.: Hotel Central");
                break;
            case EntityInfo.ESTADIOS:
                addNumberField(root, "ID da cidade:", "Ex.: 1");
                addTextField(root, "Nome do estádio:", "Ex.: Maracanã");
                break;
            case EntityInfo.JOGOS:
                addNumberField(root, "ID do estádio:", "Ex.: 1");
                addTextField(root, "Quem vai participar do jogo?", "Ex.: Alemanha X Argentina");
                addTextField(root, "Quando vai ser o jogo?", "Ex.: 13/07/2014");
                break;
        }
    }

    private void addTextField(LinearLayout root, String label, String hint) {
        root.addView(UiHelper.label(this, label));
        EditText editText = UiHelper.input(this, hint);
        fields.add(editText);
        root.addView(editText);
    }

    private void addNumberField(LinearLayout root, String label, String hint) {
        root.addView(UiHelper.label(this, label));
        EditText editText = UiHelper.input(this, hint);
        editText.setInputType(InputType.TYPE_CLASS_NUMBER);
        fields.add(editText);
        root.addView(editText);
    }

    private void executeAction() {
        try {
            if (EntityInfo.ACTION_ADD.equals(action)) {
                addRecord();
            } else if (EntityInfo.ACTION_UPDATE.equals(action)) {
                updateRecord();
            } else {
                removeRecord();
            }
        } catch (NumberFormatException e) {
            showMessage("Dados inválidos", "Preencha os campos de ID usando apenas números.");
        } catch (SQLiteConstraintException e) {
            showMessage("Erro", "Verifique se o ID informado existe e se não há registros vinculados.");
        } catch (IllegalArgumentException e) {
            showMessage("Dados inválidos", e.getMessage());
        } catch (Exception e) {
            showMessage("Erro", "Não foi possível realizar a operação: " + e.getMessage());
        }
    }

    private void addRecord() {
        long result;
        switch (entity) {
            case EntityInfo.CIDADES:
                result = dbHelper.inserirCidade(required(0));
                showSaved(result, "Cidade Adicionada");
                break;
            case EntityInfo.AEROPORTOS:
                result = dbHelper.inserirAeroporto(number(0), required(1));
                showSaved(result, "Aeroporto Adicionado");
                break;
            case EntityInfo.HOTEIS:
                result = dbHelper.inserirHotel(number(0), required(1));
                showSaved(result, "Hotel Adicionado");
                break;
            case EntityInfo.ESTADIOS:
                result = dbHelper.inserirEstadio(number(0), required(1));
                showSaved(result, "Estádio Adicionado");
                break;
            case EntityInfo.JOGOS:
                result = dbHelper.inserirJogo(number(0), required(1), required(2));
                showSaved(result, "Jogo Adicionado");
                break;
        }
    }

    private void updateRecord() {
        int rows = 0;
        if (EntityInfo.CIDADES.equals(entity)) {
            rows = dbHelper.atualizarCidade(number(0), required(1));
            showUpdated(rows, "Cidade Atualizada");
        } else if (EntityInfo.JOGOS.equals(entity)) {
            rows = dbHelper.atualizarJogo(number(0), number(1), required(2), required(3));
            showUpdated(rows, "Jogo Atualizado");
        }
    }

    private void removeRecord() {
        int rows = 0;
        String title = removedTitle();
        switch (entity) {
            case EntityInfo.CIDADES:
                rows = dbHelper.removerCidade(number(0));
                break;
            case EntityInfo.AEROPORTOS:
                rows = dbHelper.removerAeroporto(number(0));
                break;
            case EntityInfo.HOTEIS:
                rows = dbHelper.removerHotel(number(0));
                break;
            case EntityInfo.ESTADIOS:
                rows = dbHelper.removerEstadio(number(0));
                break;
            case EntityInfo.JOGOS:
                rows = dbHelper.removerJogo(number(0));
                break;
        }
        showUpdated(rows, title);
    }

    private String removedTitle() {
        switch (entity) {
            case EntityInfo.CIDADES:
                return "Cidade Removida";
            case EntityInfo.AEROPORTOS:
                return "Aeroporto Removido";
            case EntityInfo.HOTEIS:
                return "Hotel Removido";
            case EntityInfo.ESTADIOS:
                return "Estádio Removido";
            case EntityInfo.JOGOS:
                return "Jogo Removido";
            default:
                return "Registro Removido";
        }
    }

    private String required(int index) {
        String value = fields.get(index).getText().toString().trim();
        if (value.isEmpty()) {
            throw new IllegalArgumentException("Preencha todos os campos antes de clicar em OK.");
        }
        return value;
    }

    private int number(int index) {
        return Integer.parseInt(required(index));
    }

    private void showSaved(long result, String title) {
        if (result > 0) {
            clearFields();
            showMessage(title, title + " com sucesso.");
        } else {
            showMessage("Erro", "O registro não foi adicionado.");
        }
    }

    private void showUpdated(int rows, String title) {
        if (rows > 0) {
            clearFields();
            showMessage(title, title + " com sucesso.");
        } else {
            showMessage("Não encontrado", "Nenhum registro foi alterado. Verifique o ID informado.");
        }
    }

    private void clearFields() {
        for (EditText field : fields) {
            field.setText("");
        }
    }

    private void showMessage(String title, String message) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}
