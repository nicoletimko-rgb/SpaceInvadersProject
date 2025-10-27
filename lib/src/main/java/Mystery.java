import java.awt.Image;
import java.util.Random;
import javax.sound.sampled.Clip;

public class Mystery extends Invader {

	private Clip sound;
	private Image mystery;
	
	protected Mystery(int x, int y, int width, int height, int points) {
		super(x, y = 50, width, height, points = 50);
		this.sound = getSound("aud_mystery.wav");
		this.mystery = getImage("img_mystery.gif");
		
		
	}
	
	@Override
	public int getPoints() {
		int[] possiblePoints = {50, 100, 150, 300};
		int randomIndex = new Random().nextInt(0,4);
		int random = possiblePoints[randomIndex];
		return random;
	}
	
	@Override
	public void move(Direction direction) {
		var x = getX();
		switch (direction) {
		case LEFT:
			setX( x - 5);
			break;
		case RIGHT:
			setX( x + 5);
			break;
		case DOWN:
			break;
		}
	}
	
	public boolean collision(Mystery invader, Missile missile) {
		int mStart = missile.getX();
		int mEnd = missile.getX() + missile.getWidth();
		int mTop = missile.getY();
		int iStart = invader.getX();
		int iEnd = invader.getX() + invader.getWidth();
		int iBottom = invader.getY() + invader.getHeight();
		if (mStart >= iStart && mEnd <= iEnd && mTop <= iBottom) {
			setHit(true);
			return true;
		}
		return false;
	}

	public void playSound() {
		sound.setFramePosition(0);
		sound.start();
	}
	
	public void stopSound() {
		sound.stop();
	}
	
	@Override
	public Image getImageInvader(boolean imageState) {
		if (getHit()) {
			return getHitImage();
		}
		return mystery;
	}

}
