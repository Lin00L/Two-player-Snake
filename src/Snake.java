import java.awt.*;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;

public class Snake extends BasicInfos {
    CopyOnWriteArrayList<BodyElement> body;
    Image[] tou;
    Image showHead;
    Image bullet;
    int score;
    int mark = 0;
    Direction direction;
    boolean isSurvive = true;
    Image bodyImage;
    ConcurrentLinkedQueue<Bullet> bullets;
    int speed = 1;

    public Snake() {
        super();
        tou = new Image[4];
        direction = Direction.s;
        body = new CopyOnWriteArrayList<>();
        bullets = new ConcurrentLinkedQueue<>();
    }

    void eat(int xh) {
        if (Main.yy)
            Main.background.playMusicOnce("music/eat.wav");
        score++;
        BodyElement tou = body.get(0);
        BodyElement temp = null;
        switch (direction) {
            case s:
                temp = new BodyElement(tou.getX(), tou.getY() - speed);
                break;
            case x:
                temp = new BodyElement(tou.getX(), tou.getY() + speed);
                break;
            case z:
                temp = new BodyElement(tou.getX() - speed, tou.getY());
                break;
            case y:
                temp = new BodyElement(tou.getX() + speed, tou.getY());
                break;
        }
        body.add(0, temp);
        switch (xh) {
            case 0:
                break;
            case 1:
                int x = body.get(0).getX();
                int y = body.get(0).getY();
                bullets.add(new Bullet(x, y - 1, direction.s));
                bullets.add(new Bullet(x, y + 1, direction.x));
                bullets.add(new Bullet(x - 1, y, direction.z));
                bullets.add(new Bullet(x + 1, y, direction.y));
                break;
            case 2:
                speed++;
                break;
            case 3:
                eat(0);
                break;
            case 4:  Random a=new Random();
           int xxx;
           int yyy;
                 xxx=a.nextInt(41);
                 yyy=a.nextInt(41);
            body.get(0).setX(xxx);
                body.get(0).setY(yyy);
                break;
        }

    }

    void attack(boolean remove) {
        if(remove)
        body.remove(body.size() - 1);
        Direction lsf = getDirection();
        int x = body.get(0).getX();
        int y = body.get(0).getY();
        Bullet temp = null;
        if (lsf == Direction.s) temp = new Bullet(x, y - 1, direction.s);
        else if (lsf == Direction.x) temp = new Bullet(x, y + 1, direction.x);
        else if (lsf == Direction.z) temp = new Bullet(x - 1, y, direction.z);
        else if (lsf == Direction.y) temp = new Bullet(x + 1, y, direction.y);
        bullets.add(temp);
    }

    void isAttacked(ConcurrentLinkedQueue bullets, Bullet bullet) {
        if (body.size() > 2) {
            body.remove(body.size() - 1);
            body.remove(body.size() - 1);
            bullets.remove(bullet);
        } else
            isSurvive = false;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    void move() {
        BodyElement touu = body.get(0);
        BodyElement newtou = null;
        if (isSurvive) {
            switch (direction) {
                case s:
                    newtou = new BodyElement(touu.getX(), touu.getY() - 1);
                    showHead = tou[1];
                    break;
                case x:
                    newtou = new BodyElement(touu.getX(), touu.getY() + 1);
                    showHead = tou[3];
                    break;
                case z:
                    newtou = new BodyElement(touu.getX() - 1, touu.getY());
                    showHead = tou[0];
                    break;
                case y:
                    newtou = new BodyElement(touu.getX() + 1, touu.getY());
                    showHead = tou[2];
                    break;
            }
            body.add(0, newtou);
            body.remove(body.size() - 1);
            if (speed > 1) {
                mark++;
                if (speed == mark) {
                    speed = 1;
                    mark = 0;
                    body.remove(body.size() - 1);
                }
            }
        } else {
            BodyElement temp = body.remove(0);
            body.clear();
            body.add(temp);
        }
    }

    void overRange(boolean a) {
        BodyElement tou = body.get(0);
        if (a) {
            if (tou.getX() < 0 || tou.getX() > 40 || tou.getY() < 0 || tou.getY() > 40) {
                isSurvive = false;
            }
        } else {
            if (tou.getX() < 0) tou.setX(40);
            if (tou.getX() > 40) tou.setX(0);
            if (tou.getY() < 0) tou.setY(40);
            if (tou.getY() > 40) tou.setY(0);
        }
    }
}