import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class Game extends JPanel {
    Snake snake1, snake2;
    Timer ti;
    Food[] foods;
    Image background;
    boolean showGrid = true;
    boolean touchwallDead = true;
    static boolean networkMode=false;
    int status = 0;
    public Game(int foodCount) throws IOException {
        snake1 = new Snake();
        snake1.body.add(new BodyElement(5, 20));
        snake1.body.add(new BodyElement(6, 20));
        snake1.body.add(new BodyElement(7, 20));
        snake2 = new Snake();
        snake2.body.add(new BodyElement(23, 20));
        snake2.body.add(new BodyElement(24, 20));
        snake2.body.add(new BodyElement(25, 20));
        foods = new Food[foodCount];
        for(int i = 0; i< foods.length; i++){
            foods[i]=new Food();
            foods[i].random();
        }
        setBounds(0, 0, 660, 656);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Image hc = createImage(getWidth(), getHeight());
        Graphics hcg = hc.getGraphics();
        draw(hcg);
        g.drawImage(hc, 0, 0, this);
        if (status == 0) {
            g.setColor(Color.BLACK);
            g.setFont(new Font("提示", Font.BOLD + Font.ITALIC, 33));
            g.drawString("点击空格开始", 210, 300);
            g.drawString("点击ESC退出", 210, 400);
        }
    }

    void draw(Graphics g) {
        g.clearRect(0 ,0 ,660 ,656);
        g.drawImage(background, 0, 0, 660, 656, this);
        if (showGrid) {
            g.setColor(Color.GRAY);
            for (int i = 0; i < 42; i++) {
                g.drawLine(0, 16 * i, 656, 16 * i);
                g.drawLine(16 * i, 0, 16 * i, 656);
            }
        }
        for (int i = 0; i < foods.length; i++) {
            g.drawImage(foods[i].show, foods[i].getX() * 16 - 4, foods[i].getY() * 16 - 4, 25, 25, this);
        }
        if (snake1.isSurvive) {
            for (BodyElement e : snake1.body) {
                if (snake1.body.get(0) == e) continue;
                g.drawImage(snake1.bodyImage, e.getX() * 16, (e.getY() * 16), 16, 16, this);
            }
            g.drawImage(snake1.showHead, snake1.body.get(0).getX() * 16 - 4, snake1.body.get(0).getY() * 16 - 4, 25, 25, this);
        }
        if (!snake1.bullets.isEmpty()) {
            for (Bullet e : snake1.bullets) {
                g.drawImage(snake1.bullet, e.getX() * 16 - 4, e.getY() * 16 - 4, 25, 25, this);
            }
        }
        if (snake2.isSurvive) {
            g.setColor(Color.BLUE);
            for (BodyElement e : snake2.body) {
                if (snake2.body.get(0) == e) continue;
                g.drawImage(snake2.bodyImage, e.getX() * 16, e.getY() * 16, 16, 16, this);
            }
            g.drawImage(snake2.showHead, snake2.body.get(0).getX() * 16 - 4, snake2.body.get(0).getY() * 16 - 4, 21, 21, this);
        }
        if (!snake2.bullets.isEmpty()) {
            for (Bullet e : snake2.bullets) {
                g.drawImage(snake2.bullet, e.getX() * 16 - 4, e.getY() * 16 - 4, 25, 25, this);
            }
        }
    }

    void touchCheck() {
        if (snake1.isSurvive) {
            for (int j = 1; j < snake1.body.size(); j++) {
                BodyElement body = snake1.body.get(j);
                if (snake1.body.get(0).getX() == body.getX() && snake1.body.get(0).getY() == body.getY()) {
                    snake1.isSurvive = false;
                    break;
                }
            }
            snake1.overRange(touchwallDead);
        }
        if (snake2.isSurvive) {
            for (int i = 1; i < snake2.body.size(); i++) {
                BodyElement body = snake2.body.get(i);
                if (snake2.body.get(0).getX() == body.getX() && snake2.body.get(0).getY() == body.getY()) {
                    snake2.isSurvive = false;
                    break;
                }
            }
            snake2.overRange(touchwallDead);
        }
        if (snake1.isSurvive && snake2.isSurvive) {
            for (int i = 1; i < snake2.body.size(); i++) {
                BodyElement body = snake2.body.get(i);
                if (snake1.body.get(0).getX() == body.getX() && snake1.body.get(0).getY() == body.getY()) {
                    snake1.isSurvive = false;
                    break;
                }
            }
            for (int i = 1; i < snake1.body.size(); i++) {
                BodyElement body = snake1.body.get(i);
                if (snake2.body.get(0).getX() == body.getX() && snake2.body.get(0).getY() == body.getY()) {
                    snake2.isSurvive = false;
                    break;
                }
            }
            if (snake1.body.get(0).getX() == snake2.body.get(0).getX() && snake1.body.get(0).getY() == snake2.body.get(0).getY()) {
                if (snake1.body.size() > snake2.body.size()) {
                    snake2.isSurvive = false;
                } else if (snake1.body.size() < snake2.body.size()) {
                    snake1.isSurvive = false;
                } else {
                    snake1.isSurvive = false;
                    snake2.isSurvive = false;
                }
            }

        }
    }

    void timedRefresh() {
        TimerTask task = new TimerTask() {
            public void run() {
                int cs1=snake1.speed;
                int cs2=snake2.speed;
                do{
                if (status == 1) {
                        touchCheck();
                    if (!snake1.isSurvive && !snake2.isSurvive) {
                        status = 0;
                        MyPanel.remind("这局游戏平局了");
                        Main.myPanel.shift.show(Main.myPanel, "菜单");
                        Main.myPanel.shift.removeLayoutComponent(Main.myPanel.panel1);
                        Main.myPanel.panel1 = null;
                    } else if (!snake1.isSurvive) {
                        status = 0;
                        MyPanel.remind("玩家2获胜！！！");
                        Main.myPanel.shift.show(Main.myPanel, "菜单");
                        Main.myPanel.shift.removeLayoutComponent(Main.myPanel.panel1);
                    } else if (!snake2.isSurvive) {
                        status = 0;
                        MyPanel.remind("玩家1获胜！！！");
                        Main.myPanel.shift.show(Main.myPanel, "菜单");
                        Main.myPanel.shift.removeLayoutComponent(Main.myPanel.panel1);
                    }
                    BodyElement tou1 = snake1.body.get(0);
                    BodyElement tou2 = snake2.body.get(0);
                    for (int i = 0; i < foods.length; i++) {
                        if (tou1.getX() == foods[i].getX() && tou1.getY() == foods[i].getY()) {
                            snake1.eat(foods[i].mark);
                            foods[i].random();
                        }
                        if (tou2.getX() == foods[i].getX() && tou2.getY() == foods[i].getY()) {
                            snake2.eat(foods[i].mark);
                            foods[i].random();
                        }
                    }

                    if (!snake2.bullets.isEmpty()) {
                        for (Bullet e : snake2.bullets) {
                            if (e.x < 0 || e.x > 41 || e.y < 0 || e.y > 41) {
                                snake2.bullets.remove(e);
                            }
                            for (BodyElement a : snake1.body) {
                                if (a.getX() == e.getX() && a.getY() == e.getY()) {
                                    snake1.isAttacked(snake2.bullets, e);
                                }
                            }
                            e.move(snake2.speed);
                        }
                    }
                    if (!snake1.bullets.isEmpty()) {
                        for (Bullet e : snake1.bullets) {
                            if (e.x < 0 || e.x > 40 || e.y < 0 || e.y > 40) {
                                snake1.bullets.remove(e);
                            }
                            for (BodyElement a : snake2.body) {
                                if (a.getX() == e.getX() && a.getY() == e.getY()) {
                                    snake2.isAttacked(snake1.bullets, e);
                                }
                            }
                            e.move(snake1.speed);
                        }
                    }
                    snake1.move();
                    snake2.move();
                   cs1--;
                   cs2--;
                }
                repaint();
            } while(cs1>=1||cs2>=1);
            }
        };
        ti = new Timer();
        ti.scheduleAtFixedRate(task, 0, 150);
    }

}