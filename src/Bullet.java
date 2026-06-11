public class Bullet extends BasicInfos {
	Direction direction;
	int speed=2;
	Bullet() {
		super();

	}
	public Bullet(int x, int y, Direction direction) {
		super(x, y);
		this.direction = direction;
	}
	void move(int sspeed){
		if (direction == Direction.x)
			y += (speed+sspeed);
		else if (direction == Direction.s)
			y -= (speed+sspeed);
		else if (direction == Direction.y)
			x += (speed+sspeed);
		else if (direction == Direction.z)
			x -= (speed+sspeed);
	}
}
