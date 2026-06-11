import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;


class Main extends KeyAdapter {
    public static void main(String[] args) {
         background = new Music();
        background.playMusicLoop("music/background.wav");
        frame1 = new JFrame("贪吃蛇大作战");
        frame1.addKeyListener(new Main());
        frame1.setLayout(null);
        frame1.add(myPanel);
        frame1.setSize(673, 695);
        frame1.setDefaultCloseOperation(3);
        frame1.setLocationRelativeTo(null);
        frame1.setVisible(true);
        frame1.setFocusable(true);
        frame1.setResizable(false);

    }
    static JFrame frame1;
    static Music background;
    static int model = 0;
    static MyPanel myPanel;
    static String doublePattern;
    static boolean yy=true;
    public Main() {
        myPanel = new MyPanel();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        try {
            if (model ==2) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_SPACE:
                        if (myPanel.panel1.status == 0) {
                            myPanel.panel1.status = 1;

                        } else if (myPanel.panel1.status == 1) {
                            myPanel.panel1.status = 0;
                        }
                        break;
                    case KeyEvent.VK_W:
                        if (myPanel.panel1.snake1.getDirection() != Direction.x) {
                            myPanel.panel1.snake1.setDirection(Direction.s);
                        }
                        break;
                    case KeyEvent.VK_S:
                        if (myPanel.panel1.snake1.getDirection() != Direction.s) {
                            myPanel.panel1.snake1.setDirection(Direction.x);
                        }
                        break;
                    case KeyEvent.VK_A:
                        if (myPanel.panel1.snake1.getDirection() != Direction.y) {
                            myPanel.panel1.snake1.setDirection(Direction.z);
                        }
                        break;
                    case KeyEvent.VK_D:
                        if (myPanel.panel1.snake1.getDirection() != Direction.z) {
                            myPanel.panel1.snake1.setDirection(Direction.y);
                        }
                        break;
                    case KeyEvent.VK_J:
                        if (myPanel.panel1.snake1.body.size() > 1) {
                            myPanel.panel1.snake1.attack(true);
                        }
                        break;
                    case KeyEvent.VK_K:
                        if (myPanel.panel1.snake1.body.size() > 1) {
                            myPanel.panel1.snake1.speed=2;
                        }
                        break;
                    case KeyEvent.VK_UP:
                        if (myPanel.panel1.snake2.getDirection() != Direction.x) {
                            myPanel.panel1.snake2.setDirection(Direction.s);
                        }
                        break;
                    case KeyEvent.VK_DOWN:
                        if (myPanel.panel1.snake2.getDirection() != Direction.s) {
                            myPanel.panel1.snake2.setDirection(Direction.x);
                        }
                        break;
                    case KeyEvent.VK_LEFT:
                        if (myPanel.panel1.snake2.getDirection() != Direction.y) {
                            myPanel.panel1.snake2.setDirection(Direction.z);
                        }
                        break;
                    case KeyEvent.VK_RIGHT:
                        if (myPanel.panel1.snake2.getDirection() != Direction.z) {
                            myPanel.panel1.snake2.setDirection(Direction.y);
                        }
                        break;
                    case KeyEvent.VK_NUMPAD1:
                        if (myPanel.panel1.snake2.body.size() > 1) {
                            myPanel.panel1.snake2.attack(true);
                        }
                        break;
                    case KeyEvent.VK_NUMPAD2:
                        if (myPanel.panel1.snake2.body.size() > 1) {
                            myPanel.panel1.snake2.speed=2;
                        }
                        break;
                    case KeyEvent.VK_ESCAPE:
                        myPanel.shift.show(myPanel, "菜单");
                        myPanel.shift.removeLayoutComponent(myPanel.panel1);
                        myPanel.panel1 = null;
                        break;
                }
            } else if(model ==1){
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_SPACE:
                        if (myPanel.panel2.status == 0) {
                            myPanel.panel2.status = 1;

                        } else if (myPanel.panel2.status == 1) {
                            myPanel.panel2.status = 0;
                        }
                        break;
                    case KeyEvent.VK_W:
                        if (myPanel.panel2.snake1.getDirection() != Direction.x) {
                            myPanel.panel2.snake1.setDirection(Direction.s);
                        }
                        break;
                    case KeyEvent.VK_S:
                        if (myPanel.panel2.snake1.getDirection() != Direction.s) {
                            myPanel.panel2.snake1.setDirection(Direction.x);
                        }
                        break;
                    case KeyEvent.VK_A:
                        if (myPanel.panel2.snake1.getDirection() != Direction.y) {
                            myPanel.panel2.snake1.setDirection(Direction.z);
                        }
                        break;
                    case KeyEvent.VK_D:
                        if (myPanel.panel2.snake1.getDirection() != Direction.z) {
                            myPanel.panel2.snake1.setDirection(Direction.y);
                        }
                        break;
                    case KeyEvent.VK_ESCAPE:
                        myPanel.shift.show(myPanel, "菜单");
                        myPanel.shift.removeLayoutComponent(myPanel.panel2);
                        myPanel.panel2 = null;
                        break;
                }
            }
        } catch (NullPointerException e11) {
            System.out.println("别点了球球了");
        }
    }

}