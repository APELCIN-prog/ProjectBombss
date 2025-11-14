import java.util.Random;

public class Bomb {
    private String image;
    private int x;
    private int y;
    Random random = new Random();

    Bomb() {
        this.image = "  ";
        this.x = random.nextInt(10);
        this.y = random.nextInt(10);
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

    public boolean Check(Bomb[] bombs) {
        for (Bomb bomb : bombs) {
            if (bomb != null) {
                if (bomb.getX() == this.x && bomb.getY() == this.y) {
                    return false;
                }
            }
        }
        return true;
    }
}
