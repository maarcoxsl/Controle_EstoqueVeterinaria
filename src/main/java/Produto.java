public record Produto(String nomeProduto, String quantidade,String preco) {
    public String toCsv() {
        return limpar(nomeProduto) + ";" + limpar(quantidade) + ";" + limpar(preco);
    }

    public static Produto fromCsv(String linha) {
        String[] p = linha.split(";", -1);
        return new Produto(p[0], p[1], p[2]);
    }

    private static String limpar(String s) {
        return s.replace(";", ",").replace("\n", " ");
    }
}
