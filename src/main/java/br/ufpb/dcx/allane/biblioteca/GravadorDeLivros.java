package br.ufpb.dcx.allane.biblioteca;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GravadorDeLivros {

    private String arquivoLivros;

    private static final String NOME_ARQUIVO_LIVROS_DEFAULT = "livros.txt";

    public GravadorDeLivros(String arquivo) {
        this.arquivoLivros = arquivo;
    }

    public GravadorDeLivros() {
        this(NOME_ARQUIVO_LIVROS_DEFAULT);
    }

    public List<Livro> recuperaLivros() throws IOException {

        List<Livro> livrosEncontrados = new ArrayList<>();
        BufferedReader leitor = null;

        try {
            leitor = new BufferedReader(new FileReader(this.arquivoLivros));

            boolean acabou = false;

            while (!acabou) {
                String linhaLida = leitor.readLine();

                if (linhaLida != null) {
                    String[] dadosLidos = linhaLida.split("###");

                    String codigo = dadosLidos[0];
                    String autor = dadosLidos[1];
                    String titulo = dadosLidos[2];
                    int quantPaginas = Integer.parseInt(dadosLidos[3]);
                    boolean livroLido = Boolean.parseBoolean(dadosLidos[4]);

                    Livro livro;

                    if (codigo.endsWith("F")) {
                        int nota = Integer.parseInt(dadosLidos[5]);
                        String motivo = dadosLidos [6];

                        livro = new LivroFavorito(codigo, autor, titulo, quantPaginas, livroLido, nota, motivo);
                    } else {
                        livro = new Livro(codigo, autor, titulo, quantPaginas, livroLido);
                    }

                    livrosEncontrados.add(livro);

                } else {
                    acabou = true;
                }
            }
        } finally {
            if (leitor != null) {
                leitor.close();
            }
        }
        return livrosEncontrados;
    }

    public void gravarLivros(List<Livro> livrosAGravar) throws IOException {
        BufferedWriter escritor = null;

        try {
            escritor = new BufferedWriter(new FileWriter(this.arquivoLivros));

            for (Livro livro : livrosAGravar) {
                escritor.write(
                        livro.getCodigo() + "###" +
                                livro.getAutor() + "###" +
                                livro.getTitulo() + "###" +
                                livro.getQuantPaginas() + "###" +
                                livro.isLivroLido() +
                                livro.getDadosAdicionais() + "\n");
            }

        } finally {
            if (escritor != null) {
                escritor.close();
            }
        }
    }
}