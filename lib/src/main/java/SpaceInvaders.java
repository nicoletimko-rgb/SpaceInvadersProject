import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

@SuppressWarnings("serial")
public class SpaceInvaders extends JFrame {
	
	private Panel panel;
	
	public SpaceInvaders() {
		super( "Space Invaders" );
		
		setSize( 500, 450 );
		
		add (panel = new Panel());
		panel.stopTimer();
		panel.setNew(true);
		
		// main menu bar
		JMenuBar main = new JMenuBar();
		setJMenuBar( main );
		
		// game menu bar
		JMenu game = new JMenu( "Game" );
		JMenuItem newGame = game.add( "New Game" );
		game.addSeparator();
		JMenuItem pause = game.add( "Pause" );
		JMenuItem resume = game.add( "Resume" );
		game.addSeparator();
		JMenuItem quit = game.add( "Quit" );
		main.add(game);
		
		if (panel.getNew() == true) {
			pause.setEnabled(false);
			resume.setEnabled(false);
		}
		
		// help menu bar
		JMenu help = new JMenu( "Help" );
		JMenuItem about = help.add( "About..." );
		main.add(help);
		
		//menu listeners
		pause.addActionListener( e -> {
			panel.stopTimer();
			panel.stopMystery();
			pause.setEnabled(false);
			resume.setEnabled(true);
		});
		
		//resume
		resume.addActionListener( e -> {
			panel.startTimer();
			panel.playMystery();
			pause.setEnabled(true);
			resume.setEnabled(false);
		});
		
		//quit
		quit.addActionListener( e -> {
				panel.stopTimer();
				panel.stopMystery();
				var results = JOptionPane.showConfirmDialog( SpaceInvaders.this, "Dare to Quit?");
				if (results == JOptionPane.OK_OPTION) {
					dispose();
				} else if( panel.getNew() == false ) {
					panel.startTimer();
					panel.playMystery();
				}
		});
		
		// new game
		newGame.addActionListener( e -> {
				panel.stopTimer();
				var results = JOptionPane.showConfirmDialog( SpaceInvaders.this, "Start a new game?");
				if (results == JOptionPane.OK_OPTION) {
					this.remove(panel);
					panel = new Panel();
					this.add(panel);
					SwingUtilities.updateComponentTreeUI(this);
					panel.setNew(false);	
					pause.setEnabled(true);
					resume.setEnabled(false);
				} else if( panel.getNew() == false ) {
					panel.startTimer();
					panel.playMystery();
				}
		});
		
		//about
		about.addActionListener(
			e -> {		
				if (panel.isRunningTimer()) {
					panel.stopTimer();
					panel.stopMystery();
					JOptionPane.showMessageDialog(SpaceInvaders.this, 
							new JLabel("Space Invaders by Nicole Timko"), "About...", 
							JOptionPane.INFORMATION_MESSAGE );
					panel.startTimer();
					panel.playMystery();
				}
				else {
					JOptionPane.showMessageDialog(SpaceInvaders.this, 
							new JLabel("Space Invaders by Nicole Timko"), "About...", 
							JOptionPane.INFORMATION_MESSAGE );
				}
			});
		

		// if close with red x
		addWindowListener( new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent arg0) {
				panel.stopTimer();
				panel.stopMystery();
				int result = JOptionPane.showConfirmDialog(SpaceInvaders.this, "Dare to Quit?");					
				if (result == JOptionPane.YES_OPTION) {
					dispose();
				} else {
					panel.startTimer();
					panel.playMystery();
				}
			}
		});
		
		setDefaultCloseOperation( DO_NOTHING_ON_CLOSE );
		setLocationRelativeTo( null );
		setResizable(false);
	}

	public static void main(String[] args) {
		JFrame f = new SpaceInvaders();
		f.setVisible( true );
	}

}
