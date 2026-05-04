package imobiliaria.imobiliaria;

public enum Status {
    ATIVO (1, "Ativo"),
    INATIVO (0,"Inativo");


    private final Integer codigo;
    private final String descricao;

    Status( Integer codigo, String ativo) {
        this.codigo = codigo;
        this.descricao = ativo;
    }
}
