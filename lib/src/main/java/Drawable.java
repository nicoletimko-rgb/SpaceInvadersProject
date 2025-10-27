import java.awt.Graphics2D;
import java.awt.Image;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.ImageIcon;


public abstract class Drawable {
	private int x;
	private int y;
	private int width;
	private int height;

	protected Drawable(int x, int y, int width, int height) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
	}
	
	public abstract void draw(Graphics2D b);

	public int getX() {
		return x;
	}
	protected void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}
	protected void setY(int y) {
		this.y = y;
	}
	
	public int getWidth() {
		return  width;
	}
	
	protected void setWidth(int width) {
		this.width = width;
	}

	public int getHeight() {
		return height;
	}
	protected void setHeight(int height) {
		this.height = height;
	}
	
	protected Image getImage(String filename) {
		URL       url  = getClass().getResource( filename );
		ImageIcon icon = new ImageIcon( url );
		return    icon.getImage();
	}
	protected Clip getSound(String filename) {
		Clip clip = null;
		try {
			InputStream      in     = getClass().getResourceAsStream( filename );
			InputStream      buf    = new BufferedInputStream( in );
			AudioInputStream stream = AudioSystem.getAudioInputStream( buf );
			clip = AudioSystem.getClip();
			clip.open( stream );
		} catch (UnsupportedAudioFileException | 
				IOException | LineUnavailableException e) {
			e.printStackTrace();
		}
		return clip;
	}
}
