package userInterface;

import entities.RealocadorArquivos;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.Scanner;

public class Console {

    private final Scanner teclado;
    private final RealocadorArquivos organizador;

    public Console() {
        Locale.setDefault(Locale.US);
        teclado = new Scanner(System.in);
        organizador = new RealocadorArquivos();
    }

    public void iniciar() {
        System.out.println("Vamos começar a organizar esse computador!");
        System.out.print("Digite o nome da pasta que você deseja criar: ");
        Path destino = Paths.get("C:\\temp", teclado.nextLine());

        char resposta = 's';

        while (Character.toLowerCase(resposta) == 's') {
            System.out.print("Digite o endereço do arquivo que você quer realocar: ");
            Path origem = Paths.get(teclado.nextLine());

            try {
                Path resultado = organizador.moverArquivo(origem, destino);
                System.out.println("Arquivo movido para: " + resultado);
            } catch (IOException e) {
                System.out.println("Erro: " + e.getMessage());
            }

            System.out.print("Quer realocar mais um arquivo? (s/n): ");
            resposta = teclado.next().charAt(0);
            teclado.nextLine();
        }

        teclado.close();
    }
}