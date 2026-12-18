package iscteiul.ista.blackbattleship;

import java.util.Random;
import java.util.Scanner;

public class BattleshipGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int shipRow = random.nextInt(5);
        int shipCol = random.nextInt(5);
        boolean[][] shots = new boolean[5][5];
        int attempts = 0;

        System.out.println("=== BLACK BATTLESHIP ===");
        System.out.println("Encontra o navio escondido numa grelha 5x5!");
        System.out.println("Tens 10 tentativas.");

        while (attempts < 10) {
            System.out.println("\n  1 2 3 4 5");

            for (int row = 0; row < 5; row++) {
                System.out.print((row + 1) + " ");

                for (int col = 0; col < 5; col++) {
                    System.out.print(shots[row][col] ? "X " : "~ ");
                }

                System.out.println();
            }

            System.out.print("\nLinha (1-5): ");
            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Introduz um número válido.");
                continue;
            }
            int row = scanner.nextInt() - 1;

            System.out.print("Coluna (1-5): ");
            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Introduz um número válido.");
                continue;
            }
            int col = scanner.nextInt() - 1;

            if (row < 0 || row >= 5 || col < 0 || col >= 5) {
                System.out.println("Coordenadas inválidas!");
                continue;
            }

            if (shots[row][col]) {
                System.out.println("Já disparaste nessa posição!");
                continue;
            }

            shots[row][col] = true;
            attempts++;

            if (row == shipRow && col == shipCol) {
                System.out.println("\nAcertaste! Afundaste o navio!");
                System.out.println("Tentativas utilizadas: " + attempts);
                return;
            }

            System.out.println("Água! Tentativas restantes: " + (10 - attempts));
        }

        System.out.println("\nFim do jogo!");
        System.out.println("O navio estava na linha " + (shipRow + 1)
                + ", coluna " + (shipCol + 1) + ".");
    }
}