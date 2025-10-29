class resultado {
    public long trocas;
    public long iteracoes;
    public int[] vetorfim;
    public float[] vetorfim_float;

    public resultado(long trocas, long iteracoes, int[] vetorlocal) {
        this.trocas = trocas;
        this.iteracoes = iteracoes;
        this.vetorfim = new int[vetorlocal.length];
        for(int k=0; k < vetorlocal.length; k++) {
            this.vetorfim[k] = vetorlocal[k];
        }
    }
    public resultado(long trocas, long iteracoes, float[] vetorlocal) {
        this.trocas = trocas;
        this.iteracoes = iteracoes;
        this.vetorfim_float = new float[vetorlocal.length];
        for(int k=0; k < vetorlocal.length; k++) {
            this.vetorfim_float[k] = vetorlocal[k];
        }
    }
}