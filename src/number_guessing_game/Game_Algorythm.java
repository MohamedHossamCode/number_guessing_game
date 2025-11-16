/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package number_guessing_game;
import java.util.Scanner;
/**
 *
 * @author El-Taliawy
 */
public class Game_Algorythm {
    boolean gameRunning=true,rePlay=true;
    int tries = 5;
    Scanner input = new Scanner(System.in);
    int userNum,randomNum = 1 + (int) (Math.random() * 100);
    public void startGame() {
        System.out.println("You have only "+ (tries+1)+" tries");
        System.out.print("Guess The Number: ");
        int userNum = input.nextInt();
        
        do {
            check(userNum, randomNum);
            if (gameRunning==false){break;}
            System.out.print("Guess agian: ");
            userNum = input.nextInt();
        } while(gameRunning == true);
    }
    public void check(int num1,int num2) {
        if (tries != 0) {
            if (num1<num2 && (num2 - num1) <= 10) {
                System.out.println("Low");
                System.out.println("You have "+tries--+" left");
            } else if (num1<num2 && (num2 - num1 > 10)) {
                System.out.println("Too Low");
                System.out.println("You have "+tries--+" left");
            } else if (num1 > num2 && (num1 - num2) <= 10){
                System.out.println("High");
                System.out.println("You have "+tries--+" left");
            } else if (num1 > num2 && (num1 - num2) > 10) {
                System.out.println("Too High");
                System.out.println("You have "+tries--+" left");
            } else if(num1==num2) {
                System.out.println("Congratulations your guessing is correct");
                gameRunning = false;
            }
        } else {
            gameRunning = false;
            System.out.println("Sorry, better luck next time");
            System.out.println("The number was "+num2);
        }
    }
    @SuppressWarnings("empty-statement")
    public void rePlay() {
        System.out.println("--------------------");
        System.out.println("Play again?");
        System.out.println("1- Yes\t\t2- No");
        System.out.print("[Choose 1 or 2]: ");
        randomNum = 1 + (int) (Math.random() * 100) ;
        int choice = input.nextInt();
        if (choice == 2) {
            rePlay = false;
            System.out.println("Thanks for playing");
        } else if (choice ==1) {
            gameRunning = true;
            tries = 5;
            startGame();
        }
    }
}
