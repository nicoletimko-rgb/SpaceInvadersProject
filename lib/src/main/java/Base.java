import java.awt.Graphics2D;
import java.awt.Image;

public class Base extends Ship {

	public enum Direction { LEFT, RIGHT };
	private Image base;
	
	
	public Base(int x, int y, int width, int height) {
		super(x, y, width, height);
		base = getImage("img_base.gif");
	}

	@Override
	public void draw(Graphics2D b) {
		b.drawImage(base, getX(), getY(), getWidth(), getHeight(), null);
	}
	
	public void move(Direction direction) {
		var x = getX();
		switch (direction) {
		case LEFT -> setX( x - 5);
		case RIGHT -> setX( x + 5);
		}
	}
		
	public boolean collision(Base base, Missile missile) {
		int mStart = missile.getX();
		int mEnd = missile.getX() + missile.getWidth();
		int mBottom = missile.getY() + missile.getHeight();
		int bStart = base.getX();
		int bEnd = base.getX() + base.getWidth();
		int bTop = base.getY();
		if (mStart >= bStart && mEnd <= bEnd && mBottom >= bTop) {
			setHit(true);
			return true;
		}
		return false;
	}
	
	public Missile fireMissile() {
		var missile = new Missile( getX() + (getWidth()/2) - 1, getY(), 2, 10);
		missile.playSoundM();
		return missile;
	}

	@Override
	public Image getHitImage() {
		this.base = getImage("img_basehit.gif");
		return base;
		
	}
}
