import java.awt.Graphics2D;
import java.awt.Image;

public abstract class Invader extends Ship{

	public enum Direction { LEFT, RIGHT, DOWN};
	private int points;
	private boolean imageState;
	
	protected Invader(int x, int y, int width, int height, int points) {
		super(x, y, width, height);
		this.points = points;
		this.imageState = true;
	}
	
	public int getPoints() {
		return points;
	}
	
	@Override
	public Image getHitImage() {
		return getImage("img_invaderhit.gif");
	}
	
	abstract public Image getImageInvader(boolean imageState);
	
	@Override
	public void draw(Graphics2D b) {
		b.drawImage(getImageInvader(imageState), getX(), getY(), getWidth(), getHeight(), null);
	}
	
	public Missile fireMissile() {
		var missile = new Missile( getX() + (getWidth()/2) - 1, getY() + getHeight(), 2, 10);
		return missile;
	}
	
	public void move(Direction direction) {
		var x = getX();
		var y = getY();
		switch(direction) {
		case LEFT:
			imageState = !imageState;
			setX( x - 5 );
			break;
		case RIGHT:
			imageState = !imageState;
			setX( x + 5 );
			break;
		case DOWN:
			imageState = !imageState;
			setY( y + 12 );
			break;
		}
	}
}
