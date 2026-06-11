import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Phb extends JDialog {
    Image phb;
    static ArrayList<String> scores = new ArrayList<>();
    JLabel first, second, third;
    Font font = new Font("aa", 3, 15);
    static Socket socket;
    Phb(JFrame frame, String text, boolean a, String file) throws IOException {
        super(frame, text, a);
        phb = Toolkit.getDefaultToolkit().getImage("tp/background/phb.png");
        scoredq(file);
        first = new JLabel(scores.get(0));
        second = new JLabel(scores.get(1));
        third = new JLabel(scores.get(2));
        first.setFont(font);
        second.setFont(font);
        third.setFont(font);
        first.setBounds(150, 50, 90, 40);
        second.setBounds(50, 110, 90, 40);
        third.setBounds(250, 110, 90, 40);
        add(first);
        add(second);
        add(third);
        setBounds(600, 250, 400, 500);
        setResizable(false);
        setDefaultCloseOperation(2);
        setLayout(null);
        setVisible(true);
    }

    static void wl(int sr, String xx) {
        try  {socket = new Socket("36.50.226.92", 65228);
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            int userInput = sr;
            dos.writeInt(userInput);
            dos.flush();
            if (userInput == 1) {
                int fileLength = dis.readInt();
                byte[] buffer = new byte[fileLength];
                dis.readFully(buffer);
                File outputFile = new File("tp/sj.txt");
                try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                    fos.write(buffer);
                    fos.flush();
                }
            } else if (userInput == 2) {
                int serverResponse = dis.readInt();
                if (serverResponse == 2) {
                    String stringToSend = xx;
                    dos.writeUTF(stringToSend);
                    dos.flush();
                }
            }
        } catch (Exception e) {
            MyPanel.remind("服务器连接失败，请让开发者开启服务器");
        }
    }

    static void scorejl(boolean append, String xx, JFrame parent) throws IOException {
        BufferedWriter xr;
        xr = new BufferedWriter(new FileWriter("tp/phb.txt", append));
        if (!append) {
            for (String e : scores) {
                if (e.equalsIgnoreCase("暂无数据")) continue;
                xr.write(e);
                xr.newLine();
            }
            xr.flush();
            xr.close();
        } else {
            JDialog dialog = new JDialog(parent, "输入数据", true);
            dialog.setSize(300, 150);
            dialog.setLayout(new GridLayout(2, 2));
            dialog.setLocationRelativeTo(parent);
            JLabel remind = new JLabel("请输入您的名称:");
            JTextField input = new JTextField(10);
            MyButton confirm = new MyButton("确认记录");
            MyButton cancel = new MyButton("懒得记录");
            dialog.add(remind);
            dialog.add(input);
            dialog.add(confirm);
            dialog.add(cancel);
            confirm.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String str = input.getText();
                    if (str.equalsIgnoreCase("")) {
                        input.setText("你输入了个寂寞");
                    } else {
                        try {
                            xr.write(input.getText() + ":" + xx);
                            xr.newLine();
                            xr.flush();
                            xr.close();
                            int option=JOptionPane.showConfirmDialog(null,"您要上传至网络排行榜吗？","上传服务器",JOptionPane.YES_NO_OPTION);
                            if(option==JOptionPane.YES_OPTION){
                                wl(2,input.getText() + ":" + xx);
                            }
                                else {
                                    JOptionPane.getRootFrame().dispose();
                            }
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                        dialog.dispose();
                    }
                }
            });
            cancel.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    dialog.dispose();
                }
            });
            dialog.setDefaultCloseOperation(2);
            dialog.setResizable(false);
            dialog.setVisible(true);
        }

    }

    void zdpx() {
        Comparator<String> comparator = new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                int num1 = Integer.parseInt(s1.split(":")[1]);
                int num2 = Integer.parseInt(s2.split(":")[1]);
                return Integer.compare(num2, num1);
            }
        };
        Collections.sort(scores, comparator);
    }

    void scoredq(String file) throws IOException {
        String line;
        BufferedReader dq = new BufferedReader(new FileReader(file));
        scores.clear();
        while ((line = dq.readLine()) != null) {
            scores.add(line);
        }
        dq.close();
        zdpx();
        if(file.equalsIgnoreCase("tp/phb.txt"))
        scorejl(false, "null", null);
        if (scores.size() < 10) {
            for (int i = scores.size() - 1; i < 10; i++) {
                scores.add("暂无数据");
            }
        }
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(Color.black);
        g.setFont(new Font("aaa", 1 + 2, 33));
        g.drawOval(175, 30, 50, 50);
        g.drawRoundRect(150, 80, 100, 40, 20, 20);
        g.drawString("1", 190, 65);
        g.drawOval(75, 90, 50, 50);
        g.drawRoundRect(50, 140, 100, 40, 20, 20);
        g.drawString("2", 90, 125);
        g.drawOval(275, 90, 50, 50);
        g.drawRoundRect(250, 140, 100, 40, 20, 20);
        g.drawString("3", 290, 125);
        g.setFont(font);
        g.drawOval(45, 190, 30, 30);
        g.drawRoundRect(75, 190, 280, 30, 20, 20);
        g.drawString("4", 53, 212);
        g.drawString(scores.get(3), 80, 212);
        g.drawOval(45, 230, 30, 30);
        g.drawRoundRect(75, 230, 280, 30, 20, 20);
        g.drawString("5", 53, 252);
        g.drawString(scores.get(4), 80, 252);
        g.drawOval(45, 270, 30, 30);
        g.drawRoundRect(75, 270, 280, 30, 20, 20);
        g.drawString("6", 53, 292);
        g.drawString(scores.get(5), 80, 292);
        g.drawOval(45, 310, 30, 30);
        g.drawRoundRect(75, 310, 280, 30, 20, 20);
        g.drawString("7", 53, 332);
        g.drawString(scores.get(6), 80, 332);
        g.drawOval(45, 350, 30, 30);
        g.drawRoundRect(75, 350, 280, 30, 20, 20);
        g.drawString("8", 53, 372);
        g.drawString(scores.get(7), 80, 372);
        g.drawOval(45, 390, 30, 30);
        g.drawRoundRect(75, 390, 280, 30, 20, 20);
        g.drawString("9", 53, 412);
        g.drawString(scores.get(8), 80, 412);
        g.drawOval(45, 430, 30, 30);
        g.drawRoundRect(75, 430, 280, 30, 20, 20);
        g.drawString("10", 48, 452);
        g.drawString(scores.get(9), 80, 452);
        g.drawString("排行榜只记录2个食物条件下单人前10名哦",65,480);
    }

}
