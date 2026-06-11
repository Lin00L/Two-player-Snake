import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class Game1 extends JPanel {
    Snake snake1;
    Timer ti;
    Food[] foods;
    int sd = 150;
    Image background;
    boolean showGrid = true;
    boolean touchwallDead = true;
    int overRange = 0;
    int foodcount;
    int status = 0;

    public Game1(int foodCount, int overRange) {
        this.foodcount = foodCount;
        this.overRange = overRange;
        snake1 = new Snake();
        snake1.body.add(new BodyElement(5, 20));
        snake1.body.add(new BodyElement(6, 20));
        snake1.body.add(new BodyElement(7, 20));
        foods = new Food[foodCount];
        for (int i = 0; i < foods.length; i++) {
            foods[i] = new Food();
        }
        setBounds(0, 0, 660, 656);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Image hc = createImage(getWidth(), getHeight());
        Graphics hcg = hc.getGraphics();
        draw(hcg);
        g.drawImage(hc, 0, 0, this);
    }

    void draw(Graphics g) {
        g.clearRect(0, 0, 660, 656);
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
            snake1.overRange(touchwallDead);
        }


        if (status == 0) {
            g.setColor(Color.BLACK);
            g.setFont(new Font("提示", Font.BOLD + Font.ITALIC, 33));
            g.drawString("点击空格开始", 210, 300);
            g.drawString("点击ESC退出", 210, 400);
        }

    }

    void touchCheck() {
        if (snake1.isSurvive) {
            for (int i = 1; i < snake1.body.size(); i++) {
                BodyElement body = snake1.body.get(i);
                if (snake1.body.get(0).getX() == body.getX() && snake1.body.get(0).getY() == body.getY()) {
                    snake1.isSurvive = false;
                }
            }
        }

    }

    void timedRefresh() {
        if (ti != null) {
            ti.cancel();
        }
        ti = new Timer();
        TimerTask task = new TimerTask() {
            public void run() {
                if (status == 1) {
                    touchCheck();
                    if (snake1.score >= overRange) {
                        status = 0;
                        MyPanel.remind("玩家获胜！！！");
                        if (foodcount == 2) {
                            try {
                                Phb.scorejl(true, String.valueOf(snake1.score), null);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        Main.myPanel.shift.show(Main.myPanel, "菜单");
                        Main.myPanel.shift.removeLayoutComponent(Main.myPanel.panel2);
                        Main.myPanel.panel2 = null;
                    } else if (!snake1.isSurvive) {
                        status = 0;
                        MyPanel.remind("玩家死亡！！！");
                        if (foodcount == 2) {
                            try {
                                Phb.scorejl(true, String.valueOf(snake1.score), null);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        Main.myPanel.shift.show(Main.myPanel, "菜单");
                        Main.myPanel.shift.removeLayoutComponent(Main.myPanel.panel2);
                        Main.myPanel.panel2 = null;
                    }
                    snake1.move();
                    BodyElement tou1 = snake1.body.get(0);
                    for (int i = 0; i < foods.length; i++) {
                        if (tou1.getX() == foods[i].getX() && tou1.getY() == foods[i].getY()) {
                            snake1.eat(0);
                            if (sd > 60) {
                                sd = sd - 5;
                                timedRefresh();
                            }
                            foods[i].random();
                        }
                    }
                }
                repaint();

            }
        };
        ti.scheduleAtFixedRate(task, 0, sd);
    }

}