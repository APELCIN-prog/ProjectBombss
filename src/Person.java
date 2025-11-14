import java.util.Random;

public class Person {
    private int lives;
    private int x;
    private int y;
    private String image;


    Person(int x, int y) {
        this.x = x;
        this.y = y;
        this.image = "$ ";
    }

    Person() {
        Random random = new Random();
        this(9, random.nextInt(10));
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }


    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void Death() {

        System.out.println("Вы проиграли");
        System.exit(0);
    }

    public void move(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public boolean moveCorrect(String[][] board, String str) {
        switch (str) {
            case "w":
                if (this.x - 1 < 0) return false; // проверка верхней границы
                return "  ".equals(board[this.x - 1][this.y]);// || "@ ".equals(board[this.x - 1][this.y]);

            case "s":
                if (this.x + 1 >= board.length) return false; // проверка нижней границы
                return "  ".equals(board[this.x + 1][this.y]);// || "@ ".equals(board[this.x + 1][this.y]);

            case "d":
                if (this.y + 1 >= board[0].length) return false; // проверка правой границы
                return "  ".equals(board[this.x][this.y + 1]);// || "@ ".equals(board[this.x][this.y + 1]);
            case "a":
                if (this.y - 1 < 0) return false; // проверка левой границы
                return "  ".equals(board[this.x][this.y - 1]);// || "@ ".equals(board[this.x][this.y - 1]);
            case "r":
                return true;

            default:
                return false;

        }
    }

    public boolean checkBomb(Bomb bomb) {
        if (bomb.getX() == this.x && bomb.getY() == this.y) {
            return true;
        } else {
            return false;
        }
    }

    public boolean checkedBombs(Bomb bomb, String[][] board) {
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int checkX = this.x + i;
                int checkY = this.y + j;

                if (checkX >= 0 && checkX < board.length && checkY >= 0 && checkY < board[0].length) {
                    if (bomb.getX() == checkX && bomb.getY() == checkY) {
                        return true;
                    }
                }
            }
        }
        return false;

    }

    public String NumberBomb(int countBomb) {
        switch (countBomb) {
            case 0:
                return ("Рядом с вами " + countBomb + " бомб");
            case 1:
                return ("Рядом с вами " + countBomb + " бома");
            case 2:
                return ("Рядом с вами " + countBomb + " бомбы");
            case 3:
                return ("Рядом с вами " + countBomb + " бомбы");
            case 4:
                return ("Рядом с вами " + countBomb + " бомбы");
            case 5:
                return ("Рядом с вами " + countBomb + " бомб");
            case 6:
                return ("Рядом с вами " + countBomb + " бомб");
            default:
                return "";
        }
    }

    public void OpenBomb(Bomb bomb, String[][] board) {
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int checkX = this.x + i;
                int checkY = this.y + j;

                if (checkX >= 0 && checkX < board.length && checkY >= 0 && checkY < board[0].length) {
                    if (bomb.getX() == checkX && bomb.getY() == checkY) {
                        bomb.setImage("@ ");
                        board[checkX][checkY] = "@ ";
                    }
                }
            }
        }
    }

    public void OpenAllBombs(Bomb[] bombs, String[][] board) {
        for (Bomb bomb : bombs) {
            board[bomb.getX()][bomb.getY()] = "@ ";
        }
    }


    public boolean CheckWin() {
        if (this.x == 0) {
            return true;
        }
        return false;
    }
}
