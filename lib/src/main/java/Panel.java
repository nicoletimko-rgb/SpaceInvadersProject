import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.JPanel;
import javax.swing.Timer;


@SuppressWarnings("serial")
public class Panel extends JPanel{
	private Timer timer;
	private Base base;
	private ArrayList<InvaderTop> invaderTopArray = new ArrayList<InvaderTop>();
	private ArrayList<InvaderMiddle> invaderMiddleArray1 = new ArrayList<InvaderMiddle>();
	private ArrayList<InvaderMiddle> invaderMiddleArray2 = new ArrayList<InvaderMiddle>();
	private ArrayList<InvaderBottom> invaderBottomArray1 = new ArrayList<InvaderBottom>();
	private ArrayList<InvaderBottom> invaderBottomArray2 = new ArrayList<InvaderBottom>();
	private Missile missile;
	private boolean left;
	private boolean right;
	private Mystery mystery;
	private int appear;
	private int randomX;
	private int eighty;
	private int pick;
	private boolean replace;
	private Mystery.Direction directionM;
	private Invader.Direction direction = Invader.Direction.RIGHT;
	private Font font = new Font("Aptos", Font.BOLD, 30);
	private int invaderSpeed;
	private int pacing;
	private boolean gameOver;
	private boolean startNew;
	private int score = 0;
	private Missile missile1;
	private Missile missile2;
	private Missile missile3;
	private int collisions = 0;

	public Panel() {
		setBackground(Color.BLACK);
		
		setUp();
		
		timer = new Timer(10, e -> {
			
				Random random = new Random();
				
				// if all the invaders have been hit by a missile
				if (collisions >= 50) {
					if (mystery == null) {
						collisions = 0;
						setUp();
					}
					else {
						collisions += 1;
					}
				}

				// moving base cannot go out of screen (1 pace/ pulse)
				if (base.getX() > getX()){
					if (left) 	base.move( Base.Direction.LEFT );
				}
				if (base.getX() < (getWidth() - base.getWidth())) {
					if (right) 	base.move( Base.Direction.RIGHT );
				}
				
				// if base is hit by missile (1 pace/ pulse)
				if (base != null && missile1 != null) {
					base.collision(base, missile1);
				}
				if (base != null && missile2 != null) {
					base.collision(base, missile2);
				}
				if (base != null && missile3 != null) {
					base.collision(base, missile3);
				}
				
				// base missile moving up and if hits invader in each row (1 pace/ pulse)
				replace = false;
				if (missile != null) {
					missile.move( Missile.Direction.UP );
					for (InvaderTop invader1 : invaderTopArray) {
						if (invader1 != null && missile != null) {
							if (invader1.collision(invader1, missile)){
								invader1.getImageInvader(true);
								score += invader1.getPoints();
								collisions += 1;
								replace = true;
								missile = null;
								break;
							}
						}
					}
					for (InvaderMiddle invader2 : invaderMiddleArray1) {
						if (invader2 != null && missile != null) {
							if (invader2.collision(invader2, missile)){
								invader2.getImageInvader(true);
								score += invader2.getPoints();
								collisions += 1;
								replace = true;
								missile = null;
								break;
							}
						}
					}
					for (InvaderMiddle invader3 : invaderMiddleArray2) {
						if (invader3 != null && missile != null) {
							if (invader3.collision(invader3, missile)){
								invader3.getImageInvader(true);
								score += invader3.getPoints();
								collisions += 1;
								replace = true;
								missile = null;
								break;
							}
						}
					}
					for (InvaderBottom invader4 : invaderBottomArray1) {
						if (invader4 != null && missile != null) {
							if (invader4.collision(invader4, missile)){
								invader4.getImageInvader(true);
								score += invader4.getPoints();
								collisions += 1;
								replace = true;
								missile = null;
								break;
							}
						}
					}
					for (InvaderBottom invader5 : invaderBottomArray2) {
						if (invader5 != null && missile != null) {
							if (invader5.collision(invader5, missile)){
								invader5.getImageInvader(true);
								score += invader5.getPoints();
								collisions += 1;
								replace = true;
								missile = null;
								break;
							}
						}
					}
					
					// if missile exits screen
					if (missile != null) {
						if (missile.getY() < (getY() - missile.getHeight())) {
							missile = null;
						}
					}
				}
				
				// check if mystery is hit by base missile each pulse
				if (mystery != null && missile != null) {
					if (mystery.collision(mystery, missile)){
						mystery.getImageInvader(true);
						mystery.stopSound();
						score += mystery.getPoints();
						replace = true;
					}
				}
				
				appear = random.nextInt(1,1001);
				randomX = random.nextInt(0,2);
				
				// create new mystery ship 3% of the time
				if (mystery == null) {
					if (appear > 997) {
						if (randomX == 0) {
							mystery = new Mystery(500, 50, 36, 18, 0);
							directionM = Mystery.Direction.LEFT;
							mystery.playSound();
						}
						if (randomX == 1) {
							mystery = new Mystery(getX() - 36, 50, 36, 18, 0);
							directionM = Mystery.Direction.RIGHT;
							mystery.playSound();
						}
					}
				}
				
				
				
				// 80% chance at least one will fire each pulse -> 41% chance each one has of firing
				// create invader missiles 80% of the time (max 3)
				
				eighty = random.nextInt(0,10);
				if (eighty < 4) {
					if (missile1 == null) {
						pick = random.nextInt(0,10);
							if (invaderBottomArray1.get(pick) != null) {
								missile1 = invaderBottomArray1.get(pick).fireMissile();
							} else {
								if (invaderBottomArray2.get(pick) != null) {
									missile1 = invaderBottomArray2.get(pick).fireMissile();
								} else {
									if (invaderMiddleArray1.get(pick) != null) {
										missile1 = invaderMiddleArray1.get(pick).fireMissile();
									} else {
										if (invaderMiddleArray2.get(pick) != null) {
											missile1 = invaderMiddleArray2.get(pick).fireMissile();
										} else {
											if (invaderTopArray.get(pick) != null) {
												missile1 = invaderTopArray.get(pick).fireMissile();
											}
										}
									}
								}
							}
					}
						
				}
				if (eighty < 4) {
					if (missile2 == null) {
						pick = random.nextInt(0,10);
							if (invaderBottomArray1.get(pick) != null) {
								missile2 = invaderBottomArray1.get(pick).fireMissile();
							} else {
								if (invaderBottomArray2.get(pick) != null) {
									missile2 = invaderBottomArray2.get(pick).fireMissile();
								} else {
									if (invaderMiddleArray1.get(pick) != null) {
										missile2 = invaderMiddleArray1.get(pick).fireMissile();
									} else {
										if (invaderMiddleArray2.get(pick) != null) {
											missile2 = invaderMiddleArray2.get(pick).fireMissile();
										} else {
											if (invaderTopArray.get(pick) != null) {
												missile2 = invaderTopArray.get(pick).fireMissile();
											}
										}
									}
								}
							}
					}
				}
				if (eighty < 4) {
					if (missile3 == null) {
						pick = random.nextInt(0,10);
							if (invaderBottomArray1.get(pick) != null) {
								missile3 = invaderBottomArray1.get(pick).fireMissile();
							} else {
								if (invaderBottomArray2.get(pick) != null) {
									missile3 = invaderBottomArray2.get(pick).fireMissile();
								} else {
									if (invaderMiddleArray1.get(pick) != null) {
										missile3 = invaderMiddleArray1.get(pick).fireMissile();
									} else {
										if (invaderMiddleArray2.get(pick) != null) {
											missile3 = invaderMiddleArray2.get(pick).fireMissile();
										} else {
											if (invaderTopArray.get(pick) != null) {
												missile3 = invaderTopArray.get(pick).fireMissile();
											}
										}
									}
								}
							}
					}
				}
	
				
			// invader missiles move every 2 pulses
			// if go below screen, now null
			if (pacing % 2 == 0) {	
				if (missile1 != null) {
					missile1.move( Missile.Direction.DOWN );
					if (missile1 != null) {
						if ((missile1.getY() + missile1.getHeight()) > getHeight()) {
							missile1 = null;
						}
					}
				}
				
				if (missile2 != null) {
					missile2.move( Missile.Direction.DOWN );
					if (missile2 != null) {
						if ((missile2.getY() + missile2.getHeight()) > getHeight()) {
							missile2 = null;
						}
					}
				}
				
				if (missile3 != null) {
					missile3.move( Missile.Direction.DOWN );
					if (missile3 != null) {
						if ((missile3.getY() + missile3.getHeight()) > getHeight()) {
							missile3 = null;
						}
					}
				}
				
				// mystery ship moves every 2 pulses
				// if goes outside of screen, now null and sound stops
				if (mystery != null) {
					mystery.move( directionM );
					if (direction == Mystery.Direction.LEFT && mystery.getX() < (getX() - mystery.getWidth())){
						mystery.stopSound();
						mystery = null;
					}
					if (direction == Mystery.Direction.RIGHT && (mystery.getX() + mystery.getWidth()) > (getWidth() + mystery.getWidth())) {
						mystery.stopSound();
						mystery = null;
					}
				}
			}	
			
			// invaders move every 40 pulses (to start) but this decreases 20% when drop a level
			if ((pacing % invaderSpeed) == 0) {
				boolean move = false;
				for (InvaderTop invader1 : invaderTopArray) {		
					if (invader1 != null) {
						if (direction == Invader.Direction.RIGHT) {
							if ((invader1.getX() + invader1.getWidth()) > getWidth()) {
								move = true;
								break;
							}
						} else {
							if (invader1.getX() < getX()) {
								move = true;
								break;
							}
					
						}
					}
				}
				for (InvaderMiddle invader2 : invaderMiddleArray1) {		
					if (invader2 != null) {
						if (direction == Invader.Direction.RIGHT) {
							if ((invader2.getX() + invader2.getWidth()) > getWidth()) {
								move = true;
								break;
							}
						} else {
							if (invader2.getX() < getX()) {
								move = true;
								break;
							}
					
						}
					}
				}
				for (InvaderMiddle invader3 : invaderMiddleArray2) {		
					if (invader3 != null) {
						if (direction == Invader.Direction.RIGHT) {
							if ((invader3.getX() + invader3.getWidth()) > getWidth()) {
								move = true;
								break;
							}
						} else {
							if (invader3.getX() < getX()) {
								move = true;
								break;
							}
					
						}
					}
				}
				for (InvaderBottom invader4 : invaderBottomArray1) {		
					if (invader4 != null) {
						if (direction == Invader.Direction.RIGHT) {
							if ((invader4.getX() + invader4.getWidth()) > getWidth()) {
								move = true;
								break;
							}
						} else {
							if (invader4.getX() < getX()) {
								move = true;
								break;
							}
					
						}
					}
				}
				for (InvaderBottom invader5 : invaderBottomArray2) {		
					if (invader5 != null) {
						if (direction == Invader.Direction.RIGHT) {
							if ((invader5.getX() + invader5.getWidth()) > getWidth()) {
								move = true;
								break;
							}
						} else {
							if (invader5.getX() < getX()) {
								move = true;
								break;
							}
					
						}
					}
				}
				
				if (!move) {
					for (InvaderTop invader1 : invaderTopArray) {
						if (invader1 != null) {
							if ((invader1.getY() +  invader1.getHeight()) >= base.getY()) {
								gameOver = true;
								timer.stop();
							}
							invader1.move(direction);
						}
					}
					for (InvaderMiddle invader2 : invaderMiddleArray1) {
						if (invader2 != null) {
							if ((invader2.getY() +  invader2.getHeight()) >= base.getY()) {
								gameOver = true;
								timer.stop();
							}
							invader2.move(direction);
						}
					}
					for (InvaderMiddle invader3 : invaderMiddleArray2) {
						if (invader3 != null) {
							if ((invader3.getY() +  invader3.getHeight()) >= base.getY()) {
								gameOver = true;
								timer.stop();
							}
							invader3.move(direction);
						}
					}
					for (InvaderBottom invader4 : invaderBottomArray1) {
						if (invader4 != null) {
							if ((invader4.getY() +  invader4.getHeight()) >= base.getY()) {
								gameOver = true;
								timer.stop();
							}
							invader4.move(direction);
						}
					}
					for (InvaderBottom invader5 : invaderBottomArray2) {
						if (invader5 != null) {
							if ((invader5.getY() +  invader5.getHeight()) >= base.getY()) {
								gameOver = true;
								timer.stop();
							}
							invader5.move(direction);
						}
					}
				} else {
					for (InvaderTop invader1 : invaderTopArray) {
						if (invader1 != null) {
							invader1.move(Invader.Direction.DOWN);
						}
					}
					for (InvaderMiddle invader2 : invaderMiddleArray1) {
						if (invader2 != null) {
							invader2.move(Invader.Direction.DOWN);
						}
					}
					for (InvaderMiddle invader3 : invaderMiddleArray2) {
						if (invader3 != null) {
							invader3.move(Invader.Direction.DOWN);
						}	
					}
					for (InvaderBottom invader4 : invaderBottomArray1) {
						if (invader4 != null) {
							invader4.move(Invader.Direction.DOWN);
						}
					}
					for (InvaderBottom invader5 : invaderBottomArray2) {
						if (invader5 != null) {
							invader5.move(Invader.Direction.DOWN);
						}
					}
					if (invaderSpeed != 1) {
						invaderSpeed = (invaderSpeed*4)/5;
					}
					if (direction == Invader.Direction.RIGHT) {
						direction = Invader.Direction.LEFT;
					} else {
						direction = Invader.Direction.RIGHT;
					}
				}
			}
			pacing += 1;
			repaint();
		});
		timer.start();

		setFocusable( true );
		addKeyListener( new KeyListener() {
		
			@Override
			public void keyPressed(KeyEvent e) {
				switch(e.getKeyCode()) {
				case KeyEvent.VK_LEFT -> left = true;
				case KeyEvent.VK_RIGHT -> right = true;
				case KeyEvent.VK_SPACE -> {
					if (missile == null) {
						missile = base.fireMissile();
					}
				}
				}
			}
				
			@Override
			public void keyReleased(KeyEvent e) {
				switch(e.getKeyCode()) {					
				case KeyEvent.VK_LEFT -> left = false;
				case KeyEvent.VK_RIGHT -> right = false;
				}
			}

			// how do i get rid of this?
			@Override
			public void keyTyped(KeyEvent e) {
						
			}
		});	
		
	}
	
	public void setGameOver(boolean reset) {
		this.gameOver = reset;
	}
	
	public void setNew(boolean reset) {
		this.startNew = reset;
	}
	
	public boolean getNew() {
		return this.startNew;
	}
	
	public void stopTimer() {
		timer.stop();
	}
	
	public void startTimer() {
		timer.start();
	}
	
	public boolean isRunningTimer() {
		return timer.isRunning();
	}
	
	public void playMystery() {
		if (mystery != null) {
			mystery.playSound();
		}
	}
	
	public void stopMystery() {
		if (mystery != null) {
			mystery.stopSound();
		}
	}
	
	public void setUp() {
		base = new Base( 230, 380, 26, 20);
			
		for (int i = 0; i <= 315; i= i+35) {
			invaderTopArray.add(new InvaderTop(75 + i, 80, 30, 24, 30));
		}			
		for (int i = 0; i <= 315; i= i+35) {
			invaderMiddleArray1.add(new InvaderMiddle(75 + i, 105, 30, 24, 20));
		}
		for (int i = 0; i <= 315; i= i+35) {
			invaderMiddleArray2.add(new InvaderMiddle(75 + i, 130, 30, 24, 20));
		}
		for (int i = 0; i <= 315; i= i+35) {
			invaderBottomArray1.add(new InvaderBottom(75 + i, 155, 30, 24, 10));
		}			
		for (int i = 0; i <= 315; i= i+35) {
			invaderBottomArray2.add(new InvaderBottom(75 + i, 180, 30, 24, 10));
		}
		this.invaderSpeed = 40;
		this.pacing = 0;
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D b = (Graphics2D)g;	

		if (base.getHit()) {
			base.getHitImage();
			if (mystery != null) {
				mystery.stopSound();
			}
			gameOver = true;
			timer.stop();
		}
		base.draw(b);

		for (InvaderTop invader1 : invaderTopArray) {
			if (invader1 != null) {
				invader1.draw(b);
			}
		}
		
		for (InvaderMiddle invader2 : invaderMiddleArray1) {
			if (invader2 != null) {
				invader2.draw(b);
			}
		}
		
		for (InvaderMiddle invader3 : invaderMiddleArray2) {
			if (invader3 != null) {
				invader3.draw(b);
			}
		}
		
		for (InvaderBottom invader4 : invaderBottomArray1) {
			if (invader4 != null) {
				invader4.draw(b);
			}
		}
		
		for (InvaderBottom invader5 : invaderBottomArray2) {
			if (invader5 != null) {
				invader5.draw(b);
			}
		}
		
		
		if (mystery != null) {
			mystery.draw(b);
		}
		
		if (replace) {
			if (mystery != null) {
				if (mystery.getHit()) {
					mystery = null;
				}
			}
			for (InvaderTop invader1 : invaderTopArray) {
				if (invader1 != null) {
					if (invader1.getHit()) {
						invaderTopArray.set(invaderTopArray.indexOf(invader1), null);
					}
				}
			}
			for (InvaderMiddle invader2 : invaderMiddleArray1) {
				if (invader2 != null) {
					if (invader2.getHit()) {
						invaderMiddleArray1.set(invaderMiddleArray1.indexOf(invader2), null);
					}
				}
			}
			for (InvaderMiddle invader3 : invaderMiddleArray2) {
				if (invader3 != null) {
					if (invader3.getHit()) {
						invaderMiddleArray2.set(invaderMiddleArray2.indexOf(invader3), null);
					}
				}
			}
			for (InvaderBottom invader4 : invaderBottomArray1) {
				if (invader4 != null) {
					if (invader4.getHit()) {
						invaderBottomArray1.set(invaderBottomArray1.indexOf(invader4), null);
					}
				}
			}
			for (InvaderBottom invader5 : invaderBottomArray2) {
				if (invader5 != null) {
					if (invader5.getHit()) {
						invaderBottomArray2.set(invaderBottomArray2.indexOf(invader5), null);
					}
				}
			}
		}
		
		if (missile != null) {
			missile.draw(b);
		}
		
		if (missile1 != null) {
			missile1.draw(b);
		}
		
		if (missile2 != null) {
			missile2.draw(b);
		}
		
		if (missile3 != null) {
			missile3.draw(b);
		}
		
		
		b.setFont( font );
		b.setColor( Color.YELLOW );
		var w = getWidth();
		var h = getHeight();
		var fm = b.getFontMetrics();
		var as = fm.getAscent();
		
		// Game over font (centered on screen)
		if (gameOver) {
			var m = "GAMEOVER";
			var ws = fm.stringWidth( m );
			b.drawString(m, (w-ws)/2 , (h + as)/2 );
		}
			
		if (startNew) {
			var m = "START A NEW GAME";
			var ws = fm.stringWidth( m );						
			b.drawString(m, (w-ws)/2 , 250 );
			
		}
		
		b.setFont( new Font("Aptos", Font.BOLD, 15));
		var scoreboard = "Score: " + Integer.toString(score);
		var ws = fm.stringWidth( scoreboard);
		b.drawString(scoreboard, getWidth() - (ws + 10), 24 );
		
	}
	
}
