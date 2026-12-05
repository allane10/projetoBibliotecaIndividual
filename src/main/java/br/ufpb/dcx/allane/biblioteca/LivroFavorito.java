package br.ufpb.dcx.allane.biblioteca;

public class LivroFavorito extends Livro{
    private int nota;
    private String motivo;

    public LivroFavorito(String codigo, String autor, String titulo, int quantPaginas, boolean livroLido, int nota, String motivo){
        super(codigo, titulo, autor, quantPaginas, livroLido);
        this.nota = nota;
        this.motivo = motivo;
    }
    public int getNota(){
        return this.nota;
    }
    public void setNota(int nota){
        this.nota = nota;
    }
    public String getMotivo(){
        return this.motivo;
    }
    public void setMotivo(String motivo){
        this.motivo = motivo;
    }

    @Override
    public String toString() {
        return "LivroFavorito{" +
                super.toString() +
                "nota =" + nota +
                ", motivo ='" + motivo + '\'' +
                '}';
    }
}
