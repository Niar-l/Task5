package org.example;
import java.util.Scanner;

public class Main {

    public static void drawFigure(int h, int w) {
        System.out.print("*");
        for (int j = 0; j < w - 2; j++) {
            System.out.print("-");
        }
        System.out.println("*");

        for (int Serega = 0; Serega < h - 2; Serega++) {
            System.out.print("|");
            for (int j = 0; j < w - 2; j++) {
                if (Serega % 2 == 0) {
                    if (j % 2 == 0) {
                        System.out.print("\\");
                    } else {
                        System.out.print(" ");
                    }
                } else {
                    if (j % 2 == 0) {
                        System.out.print("/");
                    } else {
                        System.out.print(" ");
                    }
                }
            }
            System.out.println("|");
        }

        System.out.print("*");
        for (int j = 0; j < w - 2; j++) {
            System.out.print("-");
        }
        System.out.println("*");
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int hV;
        int wV;

        while (true) {
            System.out.print("Высота h (h >= 4, h - четное): ");
            if (s.hasNextInt()) {
                hV = s.nextInt();
                if (hV >= 4 && hV % 2 == 0) {
                    break;
                } else {
                    System.out.println("Некорректный ввод: h должно быть >= 4 и четным.");
                }
            } else {
                System.out.println("Некорректный ввод. Пожалуйста, введите целое число.");
                s.next();
            }
        }

        while (true) {
            System.out.print("Ширина w (w >= 3): ");
            if (s.hasNextInt()) {
                wV = s.nextInt();
                if (wV >= 3) {
                    break;
                } else {
                    System.out.println("Некорректный ввод: w должно быть >= 3.");
                }
            } else {
                System.out.println("Некорректный ввод. Пожалуйста, введите целое число.");
                s.next();
            }
        }

        s.close();

        drawFigure(hV, wV);
    }
}