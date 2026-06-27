package br.edu.ufam.copadomundo;

public final class EntityInfo {
    public static final String CIDADES = "cidades";
    public static final String AEROPORTOS = "aeroportos";
    public static final String HOTEIS = "hoteis";
    public static final String ESTADIOS = "estadios";
    public static final String JOGOS = "jogos";

    public static final String ACTION_ADD = "adicionar";
    public static final String ACTION_UPDATE = "atualizar";
    public static final String ACTION_REMOVE = "remover";

    private EntityInfo() {
    }

    public static String title(String entity) {
        switch (entity) {
            case CIDADES:
                return "Cidades";
            case AEROPORTOS:
                return "Aeroportos";
            case HOTEIS:
                return "Hotéis";
            case ESTADIOS:
                return "Estádios";
            case JOGOS:
                return "Jogos";
            default:
                return "Copa do Mundo";
        }
    }

    public static String singular(String entity) {
        switch (entity) {
            case CIDADES:
                return "Cidade";
            case AEROPORTOS:
                return "Aeroporto";
            case HOTEIS:
                return "Hotel";
            case ESTADIOS:
                return "Estádio";
            case JOGOS:
                return "Jogo";
            default:
                return "Registro";
        }
    }

    public static int menuBackground(String entity) {
        if (CIDADES.equals(entity)) {
            return UiHelper.GREEN;
        }
        if (AEROPORTOS.equals(entity) || HOTEIS.equals(entity) || ESTADIOS.equals(entity) || JOGOS.equals(entity)) {
            return UiHelper.BLUE;
        }
        return UiHelper.YELLOW;
    }
}
