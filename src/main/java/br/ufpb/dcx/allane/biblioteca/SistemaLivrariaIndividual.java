package br.ufpb.dcx.allane.biblioteca;

import java.io.IOException;
import java.util.List;

public interface SistemaLivrariaIndividual {
    public void cadastrarLivro(String codigo, String autor, String titulo, int quantPaginas, boolean foiLido)
            throws LivroJaCadastradoException;
    public void cadastrarLivroFavorito(String codigo, String autor, String titulo, int quantPaginas, boolean foiLido, int nota, String motivo)
            throws LivroJaCadastradoException;
    public List<Livro> pesquisarLivrosPorAutor(String autor);
    public List<Livro> pesquisarLivrosLidosENaoLidos(boolean foiLido);
    public void leituraFinalizada(String codigo) throws LivroNaoEncontradoException;
    public List<Livro> mostarLivrosCadastrados();
}
