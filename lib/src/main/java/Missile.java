import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

import javax.sound.sampled.Clip;


public class Missile extends Drawable{
	
	public enum Direction { UP, DOWN };
	private Clip sound;
	
	protected Missile(int x, int y, int width, int height) {
		super(x, y, width = 2, height = 10);
		sound = getSound("aud_basefire.wav");
	}

	@Override
	public void draw(Graphics2D b) {
		b.setColor(Color.WHITE);
		b.fill(new Rectangle2D.Double(getX(), getY(), 2.0, 10.0));
	}

	public void move(Direction direction) {
		switch(direction) {
		case UP -> setY( getY() - 5);
		case DOWN -> setY( getY() + 5);
		}
	}
	
	public void playSoundM() {
		sound.setFramePosition(0);
		sound.start();
	}
	
}
