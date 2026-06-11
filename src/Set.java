import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Set extends JDialog {
    static MyButton grid,touchDead,bgMusic,setFoodCount, singleWin;
    static JLabel showGrid;
    static JLabel touchwallDead;
    static JLabel openbgMusic;
     static JTextField doublePattern, singlePattern;
    static {
    grid = new MyButton("ON");
    touchDead = new MyButton("ON");
    bgMusic = new MyButton("ON");
    doublePattern = new JTextField(10);
    doublePattern.setText(MyPanel.foodCount + "");
    singlePattern = new JTextField(10);
    singlePattern.setText(MyPanel.overRange + "");
    setFoodCount = new MyButton("设置食物数量");
    showGrid = new JLabel("显示网格:");
    touchwallDead = new JLabel("碰壁死亡:");
    openbgMusic = new JLabel("开启音效");
    singleWin= new MyButton("单人获胜条件");
    addAction();
}
    Set(JFrame frame, String text, boolean a) {
        super(frame, text, a);
        setLayout(new GridLayout(5, 2));
        add(showGrid);
        add(grid);
        add(touchwallDead);
        add(touchDead);
        add(openbgMusic);
        add(bgMusic);
        add(doublePattern);
        add(setFoodCount);
        add(singlePattern);
        add(singleWin);
        setBounds(600, 250, 400, 250);
        setResizable(false);
        setDefaultCloseOperation(2);
        setVisible(true);
    }

    static void addAction() {
        grid.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (grid.getText().equalsIgnoreCase("ON")) {
                    grid.setText("OFF");
                } else grid.setText("ON");
            }
        });
        touchDead.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (touchDead.getText().equalsIgnoreCase("ON")) {
                    touchDead.setText("OFF");
                } else touchDead.setText("ON");
            }
        });
        bgMusic.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (bgMusic.getText().equalsIgnoreCase("ON")) {
                    bgMusic.setText("OFF");
                    Main.background.stopAllMusic();
                } else {
                    bgMusic.setText("ON");
                    Main.background.playMusicLoop("music/background.wav");
                }
            }
        });
        setFoodCount.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                doublePattern.setText(doublePattern.getText());
                MyPanel.foodCount = Integer.parseInt(doublePattern.getText());
                MyPanel.remind("食物数量更改成功");
            }
        });
        singleWin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                singlePattern.setText(singlePattern.getText());
                MyPanel.overRange = Integer.parseInt(singlePattern.getText());
                MyPanel.remind("单人模式胜利条件更改成功");
            }
        });
    }
}
