import java.awt.*;
import java.util.Random;

public class Food extends BasicInfos {
	Image[] foodPicture;
	Image show;
	int mark;
Food(){
	foodPicture =new Image[5];
	foodPicture[0]=Toolkit.getDefaultToolkit().getImage("tp/food/sw2.png");
	foodPicture[1]=Toolkit.getDefaultToolkit().getImage("tp/food/sw3.png");
	foodPicture[2]=Toolkit.getDefaultToolkit().getImage("tp/food/sw4.png");
	foodPicture[3]=Toolkit.getDefaultToolkit().getImage("tp/food/sw1.png");
	foodPicture[4]=Toolkit.getDefaultToolkit().getImage("tp/food/sw5.png");
	random();
}
void random() {
	Random random = new Random();
	setX(random.nextInt(41));
	setY(random.nextInt(41));
	mark=random.nextInt(5);
	show = foodPicture[mark];
}
}