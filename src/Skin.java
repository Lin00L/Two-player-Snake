import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Skin extends JDialog {
    MyButton leftHead, rightHead, leftBody, rightBody, leftBullet, rightBullet, player, leftMap, rightMap;
    static String a1 = "tp/head/";
    static String a2 = "tp/body/";
    static String a3 = "tp/background/";
    static String a4 = "tp/bullet/";
    static String[][] a11 = {{"tou11.png", "tou12.png", "tou13.png", "tou14.png"}, {"tou21.png", "tou22.png", "tou23.png", "tou24.png"}, {"tou31.png", "tou32.png", "tou33.png", "tou34.png"}, {"tou41.png", "tou42.png", "tou43.png", "tou44.png"}, {"tou51.png", "tou52.png", "tou53.png", "tou54.png"}, {"tou61.png", "tou62.png", "tou63.png", "tou64.png"}, {"tou71.png", "tou72.png", "tou73.png", "tou74.png"}, {"tou81.png", "tou82.png", "tou83.png", "tou84.png"}, {"tou91.png", "tou92.png", "tou93.png", "tou94.png"}};
    static String[] a22 = {"st1.png", "st2.png", "st3.png", "st4.png", "st5.png"};
    static String[] a33 = {"bj1.jpeg", "bj2.jpg", "bj3.jpeg", "bj4.jpg", "bj5.jpg", "bj6.jpg"};
    static String[] a44 = {"zd1.png", "zd2.png", "zd3.png", "zd4.png", "zd5.png"};
    static ArrayList<String> skins;
    static ArrayList<String> maps;
    static ArrayList<String> bullets;
    static ArrayList<String[]> heads;

    static Image skin;
    static Image map;
    static Image bullet;
    static Image[] head;
    static int jdts = 0;
    static int jl1 = 7;
    static int jll1 = 0;
    static int jl2 = 1;
    static int jll2 = 1;
    static int jlll1 = 1;
    static int jlll2 = 1;

    static {
        heads = new ArrayList<>();
        skins = new ArrayList<>();
        maps = new ArrayList<>();
        bullets=new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            heads.add(new String[]{a1 + a11[i][0], a1 + a11[i][1], a1 + a11[i][2], a1 + a11[i][3]});
        }
        a11 = null;
        for (int i = 0; i < 5; i++) {
            skins.add(a2 + a22[i]);
        }
        a22 = null;
        for (int i =0; i <6; i++) {
            maps.add(a3 + a33[i]);
        }
        a33 = null;
        for (int i = 0; i < 5; i++) {
            bullets.add(a4 + a44[i]);
        }
        head = new Image[4];
    }

    public void setSkin() {
        if (player.getText().equalsIgnoreCase("玩家1"))
            skin = Toolkit.getDefaultToolkit().getImage(skins.get(jll1));
        else skin = Toolkit.getDefaultToolkit().getImage(skins.get(jll2));
    }
    public void setBullet() {
        if (player.getText().equalsIgnoreCase("玩家1"))
            bullet = Toolkit.getDefaultToolkit().getImage(bullets.get(jlll1));
        else bullet = Toolkit.getDefaultToolkit().getImage(bullets.get(jlll2));
    }
    public void setMap() {
        map = Toolkit.getDefaultToolkit().getImage(maps.get(jdts));
    }

    public void setHead() {
        if (player.getText().equalsIgnoreCase("玩家1"))
            head[0] = Toolkit.getDefaultToolkit().getImage(heads.get(jl1)[1]);
        else head[0] = Toolkit.getDefaultToolkit().getImage(heads.get(jl2)[1]);
    }

    Skin(JFrame frame, String text, boolean a) {
        super(frame, text, a);
        head[0] = Toolkit.getDefaultToolkit().getImage(heads.get(jl1)[1]);
        skin = Toolkit.getDefaultToolkit().getImage(skins.get(jll1));
        map = Toolkit.getDefaultToolkit().getImage(maps.get(jdts));
        bullet= Toolkit.getDefaultToolkit().getImage(bullets.get(jlll1));
        player = new MyButton("玩家1");
        leftHead = new MyButton("<");
        rightHead = new MyButton(">");
        leftBody = new MyButton("<");
        rightBody = new MyButton(">");
        leftMap = new MyButton("<");
        rightMap = new MyButton(">");
        leftBullet = new MyButton("<");
        rightBullet = new MyButton(">");
        player.setBounds(90, 20, 200, 25);
        leftHead.setBounds(20, 100, 50, 25);
        rightHead.setBounds(120, 100, 50, 25);
        leftBody.setBounds(20, 160, 50, 25);
        rightBody.setBounds(120, 160, 50, 25);
        leftBullet.setBounds(220, 120, 50, 25);
        rightBullet.setBounds(320, 120, 50, 25);
        leftMap.setBounds(87, 280, 50, 25);
        rightMap.setBounds(267, 280, 50, 25);
        addAction();
        add(player);
        add(leftHead);
        add(rightHead);
        add(leftBody);
        add(rightBody);
        add(leftBullet);
        add(rightBullet);
        add(leftMap);
        add(rightMap);
        setBounds(600, 250, 400, 400);
        setResizable(false);
        setDefaultCloseOperation(2);
        setLayout(null);
        setVisible(true);
    }

    void addAction(){
        player.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (player.getText().equalsIgnoreCase("玩家1")) {
                    player.setText("玩家2");
                } else {
                    player.setText("玩家1");
                }
                setHead();
                setSkin();
                setBullet();
                repaint();
            }
        });
        leftHead.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (player.getText().equalsIgnoreCase("玩家1")) {
                    if (jl1 - 1 >= 0) {
                        jl1 -= 1;
                    }
                } else {
                    if (jl2 - 1 >= 0) {
                        jl2 -= 1;
                    }
                }
                setHead();
                repaint();
            }
        });
        rightHead.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (player.getText().equalsIgnoreCase("玩家1")) {
                    if (jl1 + 1 <= heads.size() - 1) {
                        jl1 += 1;
                    }
                } else {
                    if (jl2 + 1 <= heads.size() - 1) {
                        jl2 += 1;
                    }
                }
                setHead();
                repaint();
            }
        });
        leftBody.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (player.getText().equalsIgnoreCase("玩家1")) {
                    if (jll1 - 1 >= 0) {
                        jll1 -= 1;
                    }
                } else {
                    if (jll2 - 1 >= 0) {
                        jll2 -= 1;
                    }
                }
                setSkin();
                repaint();
            }
        });
        rightBody.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (player.getText().equalsIgnoreCase("玩家1")) {
                    if (jll1 + 1 <= skins.size() - 1) {
                        jll1 += 1;
                    }
                } else {
                    if (jll2 + 1 <= skins.size() - 1) {
                        jll2 += 1;
                    }
                }
                setSkin();
                repaint();
            }
        });
        leftMap.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (jdts - 1 >= 0) {
                    jdts -= 1;
                    setMap();
                    repaint();
                }
            }
        });
        rightMap.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (jdts + 1 <= maps.size() - 1) {
                    jdts += 1;
                    setMap();
                    repaint();
                }
            }
        });
        leftBullet.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (player.getText().equalsIgnoreCase("玩家1")) {
                    if (jlll1 - 1 >= 0) {
                        jlll1 -= 1;
                    }
                } else {
                    if (jlll2 - 1 >= 0) {
                        jlll2 -= 1;
                    }
                }
                setBullet();
                repaint();
            }
        });
        rightBullet.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (player.getText().equalsIgnoreCase("玩家1")) {
                    if (jlll1 + 1 <= bullets.size() - 1) {
                        jlll1 += 1;
                    }
                } else {
                    if (jlll2 + 1 <= bullets.size() - 1) {
                        jlll2 += 1;
                    }
                }
                setBullet();
                repaint();
            }
        });
    }
    @Override
    public void paint(Graphics g) {
        Image hc = createImage(getWidth(), getHeight());
        Graphics2D hcg = (Graphics2D) hc.getGraphics();
        hcg.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        hcg.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        draw(hcg);
        g.drawImage(hc, 0, 0, this);
    }

    void draw(Graphics2D g) {
        super.paintComponents(g);
        g.drawImage(head[0], 85, 120, 35, 35, this);
        g.drawImage(skin, 90, 155, 25, 25, this);
        g.drawImage(skin, 90, 180, 25, 25, this);
        g.drawImage(bullet, 287, 150, 30, 30, this);
        g.drawImage(map, 160, 260, 100, 100, this);
    }
}
