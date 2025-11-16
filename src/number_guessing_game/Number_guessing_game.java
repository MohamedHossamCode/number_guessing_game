/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package number_guessing_game;
import java.util.Scanner;

public class Number_guessing_game {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Game_Algorythm algo = new Game_Algorythm();
        
        System.out.println("Welcome to Number Guessing Game");
        System.out.println("You will guess number between 1 and 100");
        System.out.println("I'll give you hints if it Low (the number is between 10 numbers backword),Too Low (the number is more than 10 numbers backword)");
        System.out.println("Or High (the number is between 10 numbers foreward),Too High (the number is more than 10 numbers foreward)");
        System.out.println("-------------------------------");
        algo.startGame();
        do {
            algo.rePlay();
        } while (algo.rePlay == true);
    }
}
