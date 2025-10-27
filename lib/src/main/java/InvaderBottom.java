import java.awt.Image;

public class InvaderBottom extends Invader {

	private Image invaderA = getImage("img_invaderbottomA.gif");
	private Image invaderB = getImage("img_invaderbottomB.gif");
	
	protected InvaderBottom(int x, int y, int width, int height, int points) {
		super(x, y, width, height, points = 10);
	}
	
	public boolean collision(InvaderBottom invader, Missile missile) {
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
	
	@Override
	public Image getImageInvader(boolean imageState) {
		if (getHit()) {
			return getHitImage();
		}
		if (imageState) {
			return invaderA;
		}
		else {
			return invaderB;
		}
	}

}
