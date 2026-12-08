package br.ufpb.dcx.allane.biblioteca;

import javax.swing.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TestaSistemaLivrariaIndividual {
    public static void main(String[] args) {
        //criando um objeto da classe GravadorDeLivros
        GravadorDeLivros gravador = new GravadorDeLivros();

        //criando e inicializando a lista vazia para armazenar os livros
        List<Livro> livros = new ArrayList<>();

        try {
            livros = gravador.recuperaLivros();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Não foi possível recuperar os livros. " +
                    "Um novo arquivo será utilizado.");
        }

        SistemaLivrariaIndividual sistema = new MeuSistemaLivraria(livros);
        //criando livros diretamente sem o menu e o usuário:
        //Livro livro1 = new Livro("001", "Machado", "Dom Casmurro", 256, true);
        //LivroFavorito livro2 = new LivroFavorito("002F", "Clarice", "A Hora da Estrela", 96, false, 5, "Ótimo livro");
        int opcao = -1;

        while (opcao != 0) {
            String menu =
                    """
                    MENU 
                    MEU SISTEMA LIVRARIA
                    
                    1 - Cadastrar livro
                    2 - Cadastrar livro favorito
                    3 - Pesquisar livros por autor
                    4 - Pesquisar livros lidos
                    5 - Pesquisar livros não lidos
                    6 - Finalizar leitura de um livro
                    7 - Mostrar livros cadastrados
                    0 - Sair
                    """;

            String entrada = JOptionPane.showInputDialog(menu);
            //caso clique no "cancelar" ou no "x" retorna null
            if (entrada == null) {
                opcao = 0;
            } else {
                opcao = Integer.parseInt(entrada);
                switch (opcao) {
                    case 1:
                        // Cadastrar livro
                        String codigo = JOptionPane.showInputDialog("Digite o código do livro:");
                        String autor = JOptionPane.showInputDialog("Digite o autor:");
                        String titulo = JOptionPane.showInputDialog("Digite o título:");
                        int quantPaginas = Integer.parseInt(
                                JOptionPane.showInputDialog("Digite a quantidade de páginas:"));
                        String livroFoiLido = JOptionPane.showInputDialog("O livro já foi lido? (digite sim ou não): ");
                        boolean foiLido;
                        if (livroFoiLido.equalsIgnoreCase("sim")){
                            foiLido = true;
                        } else {
                            foiLido = false;
                        }

                        try {
                            sistema.cadastrarLivro(codigo, autor, titulo, quantPaginas, foiLido);

                            JOptionPane.showMessageDialog(null, "Livro cadastrado com sucesso!");
                        } catch (LivroJaCadastradoException e) {
                            JOptionPane.showMessageDialog(null, "Esse livro já foi cadastrado!");
                        }
                        break;

                    case 2:
                        //cadastrar livro favorito
                        String codigoFav = JOptionPane.showInputDialog("Digite o código do livro:");
                        String autorFav = JOptionPane.showInputDialog("Digite o autor:");
                        String tituloFav = JOptionPane.showInputDialog("Digite o título:");

                        int paginasFav = Integer.parseInt(
                                JOptionPane.showInputDialog("Digite a quantidade de páginas:"));

                        int nota = Integer.parseInt(
                                JOptionPane.showInputDialog("Digite uma nota para o livro (7 a 10):"));

                        String motivo = JOptionPane.showInputDialog(
                                "Por que esse livro é seu favorito?");

                        try {
                            sistema.cadastrarLivroFavorito(codigoFav, autorFav, tituloFav, paginasFav, true, nota, motivo);
                            JOptionPane.showMessageDialog(null, "Livro favorito cadastrado com sucesso!");
                        } catch (LivroJaCadastradoException e){
                            JOptionPane.showMessageDialog(null, "Esse livro já foi cadastrado no seu sistema.");
                        }
                        break;

                    case 3:
                        //pesquisae livros por autor
                        String nomeAutor = JOptionPane.showInputDialog("Digite o nome do autor: ");

                        List<Livro> livrosPorAutor = sistema.pesquisarLivrosPorAutor(nomeAutor);
                        if (livrosPorAutor.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "Nenhum livro encontrado desse autor.");
                        } else {
                            JOptionPane.showMessageDialog(null, livrosPorAutor);
                        }
                        break;

                    case 4:
                        //pesquisar livros lidos
                        List<Livro> livrosLidos = sistema.pesquisarLivrosLidosENaoLidos(true);

                        if (livrosLidos.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "Nenhum livro lido cadastrado");

                        } else {
                            JOptionPane.showMessageDialog(null, livrosLidos);
                        }
                        break;

                    case 5:
                        //pesquisar livros não lidos
                        List<Livro> livrosNaoLidos = sistema.pesquisarLivrosLidosENaoLidos(false);
                        //verifica se a lista de livrosNaoLidos se está vazia
                        //poderia ser '.size() == 0'
                        if (livrosNaoLidos.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "Nenhum livro 'não lido' encontrado.");
                        } else {
                            JOptionPane.showMessageDialog(null, livrosNaoLidos);
                        }
                        break;

                    case 6:
                        //finalizar leitura
                        String codigoLivro = JOptionPane.showInputDialog("Digite o código do livro que você terminou de ler: ");
                        try {
                            sistema.leituraFinalizada(codigoLivro);
                            JOptionPane.showMessageDialog(null, "Leitura finalizada com sucesso!");
                        } catch (LivroNaoEncontradoException e) {
                            JOptionPane.showMessageDialog(null, "Livro desejado não encontrado no sistema.");
                        }
                        break;

                    case 7:
                        List<Livro> livrosCadastrados = sistema.mostarLivrosCadastrados();

                        if (livrosCadastrados.isEmpty()) {
                            JOptionPane.showMessageDialog(null,
                                        "Não existem livros cadastrados!");
                        } else {
                            JOptionPane.showMessageDialog(null,
                                        "Livros cadastrados no sistema:\n" + livrosCadastrados);
                        }
                        break;

                    case 0:
                        // salvar os livros antes de sair
                        try {
                            gravador.gravarLivros(livros);
                            JOptionPane.showMessageDialog(null, "Dados salvos com sucesso. Programa encerrado!");
                        } catch (IOException e) {
                            JOptionPane.showMessageDialog(null, "Erro ao salvar os livros.");
                        }
                        break;


                    default:
                        JOptionPane.showMessageDialog(null, "Opção inválida!");

                    }

                }
            }

    }
}
