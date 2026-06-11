import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class MyPanel extends JPanel {
    Game panel1;
    Game1 panel2;
    CardLayout shift;
    static int foodCount = 2, overRange = 15;

    static void remind(String reminder) {
        JOptionPane.showMessageDialog(null, reminder, "提示", JOptionPane.INFORMATION_MESSAGE);
    }

    MyPanel() {
        shift = new CardLayout();
        setSize(660, 656);
        setLayout(shift);
        Menu menu = new Menu();
        add(menu, "菜单");
        menu.setSize(660, 656);
        menu.doublePattern.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Main.model = 2;
                try {
                    panel1 = new Game(foodCount);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                add(panel1, "游戏");
                if (Set.grid.getText().equalsIgnoreCase("ON")) {
                    panel1.showGrid = true;
                } else panel1.showGrid = false;
                if (Set.touchDead.getText().equalsIgnoreCase("ON")) {
                    panel1.touchwallDead = true;
                } else panel1.touchwallDead = false;
                shift.show(MyPanel.this, "游戏");
                panel1.timedRefresh();
                for (int i = 0; i < 4; i++) {
                    panel1.snake1.tou[i] = Toolkit.getDefaultToolkit().getImage(Skin.heads.get(Skin.jl1)[i]);
                }
                for (int i = 0; i < 4; i++) {
                    panel1.snake2.tou[i] = Toolkit.getDefaultToolkit().getImage(Skin.heads.get(Skin.jl2)[i]);
                }
                panel1.snake1.showHead = panel1.snake1.tou[0];
                panel1.snake2.showHead = panel1.snake2.tou[0];
                panel1.snake1.bodyImage = Toolkit.getDefaultToolkit().getImage(Skin.skins.get(Skin.jll1));
                panel1.snake2.bodyImage = Toolkit.getDefaultToolkit().getImage(Skin.skins.get(Skin.jll2));
                panel1.snake1.bullet = Toolkit.getDefaultToolkit().getImage(Skin.bullets.get(Skin.jlll1));
                panel1.snake2.bullet = Toolkit.getDefaultToolkit().getImage(Skin.bullets.get(Skin.jlll2));
                panel1.background = Toolkit.getDefaultToolkit().getImage(Skin.maps.get(Skin.jdts));
            }
        });//XIEZG
        menu.singlePattern.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Main.model = 1;
                panel2 = new Game1(foodCount, overRange);
                add(panel2, "游戏");
                if (Set.grid.getText().equalsIgnoreCase("ON")) {
                    panel2.showGrid = true;
                } else panel2.showGrid = false;
                if (Set.touchDead.getText().equalsIgnoreCase("ON")) {
                    panel2.touchwallDead = true;
                } else panel2.touchwallDead = false;
                shift.show(MyPanel.this, "游戏");
                panel2.timedRefresh();
                for (int i = 0; i < 4; i++) {
                    panel2.snake1.tou[i] = Toolkit.getDefaultToolkit().getImage(Skin.heads.get(Skin.jl1)[i]);
                }
                panel2.snake1.showHead = panel2.snake1.tou[0];
                panel2.snake1.bodyImage = Toolkit.getDefaultToolkit().getImage(Skin.skins.get(Skin.jll1));
                panel2.background = Toolkit.getDefaultToolkit().getImage(Skin.maps.get(Skin.jdts));
            }
        });
    }
}

class Menu extends JPanel {
    Image title = Toolkit.getDefaultToolkit().getImage("tp/background/title.png");
    Image h = Toolkit.getDefaultToolkit().getImage("tp/background/hh.jpg");
    MyButton doublePattern, singlePattern, exit, grid, otherSet, help, phb,phbwl;

    Menu() {
        setLayout(null);
        exit = new MyButton("退出");
        doublePattern = new MyButton("双人模式");
        singlePattern = new MyButton("单人模式");
        grid = new MyButton("外观设置");
        otherSet = new MyButton("其它设置");
        help = new MyButton("帮助");
        help.setBounds(67, 288, 100, 100);
        phb = new MyButton("本地排行榜");
        phb.setBounds(465, 288, 150, 50);
        phbwl = new MyButton("网络排行榜");
        phbwl.setBounds(465, 340, 150, 50);
        doublePattern.setBounds(230, 170, 200, 50);
        singlePattern.setBounds(230, 240, 200, 50);
        grid.setBounds(230, 310, 200, 50);
        otherSet.setBounds(230, 380, 200, 50);
        exit.setBounds(230, 450, 200, 50);
        addAction();
        add(doublePattern);
        add(singlePattern);
        add(grid);
        add(exit);
        add(otherSet);
        add(help);
        add(phb);
        add(phbwl);
    }

    void addAction() {
        phb.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    new Phb(Main.frame1, "排行榜", true,"tp/phb.txt");
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        help.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MyPanel.remind("双人模式：玩家1WASD控制移动，J攻击，K加速。\n玩家2上下左右控制移动，1攻击，2加速。\n每次攻击与加速都要消耗一节身体哦。普通食物效果为加一节身体，特殊食物在此基础上有瞬间移动，加速，往上下左右四个方向各发射一颗子弹，额外增加一格长度等效果\n单人模式:WASD控制贪吃蛇移动，游戏难度会随着身体变长而加快哦，努力达到更高分吧。只有使用额定的生成2个食物才可以记录排行榜哦、\n快去试试吧");
            }
        });
        grid.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Skin(Main.frame1, "外观管理", true);
            }
        });
        otherSet.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Set(Main.frame1, "其它设置", true);
            }
        });
        exit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        phbwl.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Phb.wl(1,null);
                    if(Phb.socket!=null){
                        new Phb(Main.frame1, "排行榜", true,"tp/sj.txt");
                    }
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.white);
        g.fillRect(0, 0, 660, 120);
        g.drawImage(h, 0, 0, 660, 656, this);
        g.drawImage(title, 190, 50, 280, 70, this);
        g.setColor(Color.black);
    }
}

class MyButton extends JButton {
    Color color;
    Image an = Toolkit.getDefaultToolkit().getImage("tp/background/an.png");

    MyButton(String name) {
        super(name);
        color = new Color(192, 192, 192);
        setFont(new Font("h", 2 + 1, 20));
        setBorderPainted(false);
        setFocusPainted(false);
        setContentAreaFilled(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        boolean cp = getModel().isRollover();
        if (cp) {
            g2.setColor(color);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 40, 50);
        }
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        super.paintComponent(g2);
        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(Color.black);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 50, 50);
        g2.dispose();
    }
}