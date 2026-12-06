package br.ufpb.dcx.allane.biblioteca;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GravadorDeLivros {

    private String arquivoLivros;
     //constante
    private static final String NOME_ARQUIVO_LIVROS_DEFAULT = "livros.txt";
    //construtor
    public GravadorDeLivros(String arquivo) {
        this.arquivoLivros = arquivo;
    }

    public GravadorDeLivros() {
        this(NOME_ARQUIVO_LIVROS_DEFAULT);
    }

    public List<Livro> recuperaLivros() throws IOException {
        //criando a lista vazia
        List<Livro> livrosEncontrados = new ArrayList<>();
        //criando o leitor começando com null pq não abriu o arquivo ainda, só na execução
        BufferedReader leitor = null;

        try {
            leitor = new BufferedReader(new FileReader(this.arquivoLivros));
            //variável para controlar a repetição
            boolean acabou = false;

            while (!acabou) {
                //readLine() lê uma linha do arquivo e devolve o conteúdo como uma string
                String linhaLida = leitor.readLine();

                if (linhaLida != null) {
                    //seprando os dados
                    String[] dadosLidos = linhaLida.split("###");
                    // recuperando cada atributo
                    String codigo = dadosLidos[0];
                    String autor = dadosLidos[1];
                    String titulo = dadosLidos[2];
                    int quantPaginas = Integer.parseInt(dadosLidos[3]);
                    boolean livroLido = Boolean.parseBoolean(dadosLidos[4]);

                    //criando a referÊncia do livro, mas sem criar o objeto, preparando pra ver se vai ser livro ou livroFavorito
                    Livro livro;
                    //verificação se o código termina em F
                    if (codigo.endsWith("F")) {
                        int nota = Integer.parseInt(dadosLidos[5]);
                        String motivo = dadosLidos [6];

                        livro = new LivroFavorito(codigo, autor, titulo, quantPaginas, livroLido, nota, motivo);
                    } else {
                        livro = new Livro(codigo, autor, titulo, quantPaginas, livroLido);
                    }

                    livrosEncontrados.add(livro);

                } else {
                    //chegou ao final da leitura do arquivo
                    acabou = true;
                }
            }
            //fechar o arquivo
        } finally {
            if (leitor != null) {
                leitor.close();
            }
        }
        //retorna a lista
        return livrosEncontrados;
    }

    public void gravarLivros(List<Livro> livrosAGravar) throws IOException {
        //criando o escritor, que é null por não ter iniciado a execução e não abrimos o arquivo
        BufferedWriter escritor = null;

        try {
            escritor = new BufferedWriter(new FileWriter(this.arquivoLivros));
            //percorrendo a lista
            for (Livro livro : livrosAGravar) {
                //escrevendo os dados
                escritor.write(
                        livro.getCodigo() + "###" +
                                livro.getAutor() + "###" +
                                livro.getTitulo() + "###" +
                                livro.getQuantPaginas() + "###" +
                                livro.isLivroLido() +
                                //informações extras se for livroFavorito, sobrescrevendo o getDadosAdicionais() de Livro
                                livro.getDadosAdicionais() + "\n");
            }

        } finally {
            if (escritor != null) {
                escritor.close();
            }
        }
    }
}