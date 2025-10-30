
public class Main {
    public static void main(String[] args) {

    }

    public static int getDamage(int speed, int armor, int distance) {
        int getDamge = 0;

        if (distance <= 3) {
            getDamge = speed / 10;
        } else if (speed > 500 && distance < 20) {
            getDamge = speed / 10;
        } else if (speed > 500 && distance > 20) {
            getDamge = ((speed / 10) - armor);
        } else {
            getDamge = ((speed / 10) - armor - (distance / 10));
        }
        if (getDamge < 0) {
            return 0;
        } else {
            return getDamge;
        }
    }


    public static boolean isDeadByBodyShot(int life, int damage) {
        if (life - damage <= 0) {
            return true;
        } else {
            return false;
        }

    }

    public static int getNumObjects(boolean[][] map) {
        int objetos = 0;
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map.length; j++) {
                if (map[i][j] == true) {
                    objetos++;
                }
            }
        }
        return objetos;
    }

    public static boolean isHit(boolean[][] screen, int y, int x) {

        for (int i = 0; i < screen.length; i++) {
            for (int j = 0; j < screen.length; j++) {
                if (screen[i = y][j = x]) {
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }

    public static boolean isHeadShot(boolean[][] screen, int y, int x) {
        if (!(x == 0 || x == screen.length) && (y == 0 || !screen[y - 1][x]) && (screen[y][x] && screen[y][x + 1] && screen[y][x - 1])) {
            return true;
        } else {
            return false;
        }
    }

    public static int[] getEnemyPosition(boolean[][] screen) {
        int[] ombligo = new int[2];
        for (int i = 0; i < screen.length; i++) {
            for (int j = 0; j < screen[0].length; j++) {
                if (screen[i][j] == true) {
                    ombligo[0] = i + 2;
                    ombligo[1] = j + 1;
                    return ombligo;
                }
            }

        }
        return ombligo;
    }
}



