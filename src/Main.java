import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sizeBoard = 10;
        Person person = new Person();
        String[][] board = new String[sizeBoard][sizeBoard];
        for (int y = 0; y < sizeBoard; y++) {
            for (int x = 0; x < sizeBoard; x++) {
                board[y][x] = "  ";
            }
        }

        System.out.print("Привет, игрок!\n" + "В этой игре по полю 10Х10 разбросаны бомбы. Твоя цель дойти до самого верха карты, не наткнувшись на бомбу\n" +
                "Ходить ты можешь только в четыре направления:\n" + "w - вверх\n" + "s - вниз\n" + "a - влево\n" + "d - вправо\n"
                + "Также у тебя есть три локатора, с помощью которых ты сможешь посмотреть все бомбы, которые находяться рядом с тобой\n"
                + "Чтобы использовать локатор используй - r\n");
        System.out.println("\nВведи что-то чтобы продолжить");
        scanner.next();

        board[person.getX()][person.getY()] = person.getImage();
        boolean isPaint = true;
        int countOpenBomb = 3;
        int countBomb = 20;
        Bomb[] bombs = new Bomb[countBomb];
        Bomb bomb;
        int count = 0;

        while (count < countBomb) {
            bomb = new Bomb();
            if (board[bomb.getX()][bomb.getY()] == "  " && bomb.Check(bombs)) {
                board[bomb.getX()][bomb.getY()] = bomb.getImage();
                bombs[count] = bomb;
                count += 1;

            }
        }
        outputBoard(board);
        while (true) {
            board[person.getX()][person.getY()] = person.getImage();
            int countB = 0;
            for (Bomb b : bombs) {
                if (person.checkedBombs(b, board)) {
                    countB += 1;
                }
            }

            System.out.println(person.NumberBomb(countB));
            System.out.print("Сделайте ход: ");
            String str = scanner.next();
            if (person.moveCorrect(board, str)) {
                board[person.getX()][person.getY()] = "  ";
                switch (str) {
                    case "w":
                        person.move(person.getX() - 1, person.getY());
                        break;
                    case "s":
                        person.move(person.getX() + 1, person.getY());
                        break;
                    case "d":
                        person.move(person.getX(), person.getY() + 1);
                        break;
                    case "a":
                        person.move(person.getX(), person.getY() - 1);
                        break;
                    case "r":
                        if (countOpenBomb > 0) {
                            countOpenBomb -= 1;
                            for (Bomb b : bombs) {
                                person.OpenBomb(b, board);

                            }
                        } else {
                            System.out.println("Все локаторы использованы");
                            isPaint = false;
                        }
                        break;

                }
                board[person.getX()][person.getY()] = person.getImage();

                if (person.CheckWin()) {
                    person.OpenAllBombs(bombs, board);
                    outputBoard(board);
                    System.out.println("Вы выиграли!");
                    System.exit(0);
                }

                for (int i = 0; i < bombs.length; i++) {
                    if (person.checkBomb(bombs[i])) {
                        person.OpenAllBombs(bombs, board);
                        outputBoard(board);
                        person.Death();
                    }
                }

                if (isPaint) {
                    outputBoard(board);
                }
                isPaint = true;

            } else {
                System.out.println("Неверный ход");
            }
        }
    }

    static void outputBoard(String[][] board) {
        String leftBlock = "| ";
        String rightBlock = "|";
        String wall = "+ —— + —— + —— + —— + —— + —— + —— + —— + —— + —— +";

        for (String[] raw : board) {
            System.out.println(wall);
            for (String col : raw) {
                System.out.print(leftBlock + col + " ");
            }
            System.out.println(rightBlock);
        }
        System.out.println(wall);
    }
}
