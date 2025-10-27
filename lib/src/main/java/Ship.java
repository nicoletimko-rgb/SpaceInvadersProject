import java.awt.Image;
import javax.sound.sampled.Clip;

public abstract class Ship extends Drawable{
	
	private boolean hit;
	private Clip soundHit;
	private Image imageHit; 
	
	protected Ship(int x, int y, int width, int height) {
		super(x, y, width, height);
		soundHit = getSound("aud_hit.wav");
		this.hit = false;
	}
	
	// change to hit
	protected void setHit(boolean collide) {
		this.hit = collide;
		if (collide) {
			playHitSound();
		}
	}
	
	// find out if hit
	public boolean getHit() {
		return hit;
	}
	
	// audio clip
	public void playHitSound() {
		soundHit.setFramePosition(0);
		soundHit.start();
	}
	
	// image of ship being hit
	public Image getHitImage(){
		return imageHit;
	}
}