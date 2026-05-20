package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import javax.swing.JPanel;

import ai.PathFinder;
import data.SaveLoad;
import entity.Entity;
import entity.Particle;
import entity.living.Player;
import entity.living.monster.MON;
import entity.living.npc.NPC;
import entity.living.projectile.PRJ;
import entity.object.OBJ;
import entity.tile_interactive.InteractiveTile;
import environment.EnvironmentManager;
import tile.Map;
import tile.TileManager;

public class GamePanel extends JPanel implements Runnable {
	private static final long serialVersionUID = 1L;

	// SCREEN SETTINGS
	final int originalTileSize = 16;
	final int scale = 3;

	public final int tileSize = originalTileSize * scale;
	public final int maxScreenCol = 20;
	public final int maxScreenRow = 12;
	public final int screenWidth = tileSize * maxScreenCol;
	public final int screenHeight = tileSize * maxScreenRow;

	// WORLD SETTINGS
	public int maxWorldCol;
	public int maxWorldRow;
	public final int maxMap = 5; // could expand if needed
	public int currentMap = 0;

	// FULL SCREEN (IF YOU WANT)
	int screenWidth2 = screenWidth;
	int screenHeight2 = screenHeight;
	BufferedImage tempScreen;
	Graphics2D g2;
	public boolean fullScreenOn = false;

	// FPS
	int FPS = 60;

	// SYSTEM
	public TileManager tileM = new TileManager(this);
	public KeyHandler keyH = new KeyHandler(this);
	public EventHandler eHandler = new EventHandler(this);
	Sound music = new Sound();
	Sound se = new Sound();
	public CollisionChecker cChecker = new CollisionChecker(this);
	public AssetSetter aSetter = new AssetSetter(this);
	public UI ui = new UI(this);
	Config config = new Config(this);
	public PathFinder pFinder = new PathFinder(this);
	EnvironmentManager eManager = new EnvironmentManager(this);
	Map map = new Map(this);
	SaveLoad saveLoad = new SaveLoad(this);
	public EntityGenerator eGenerator = new EntityGenerator(this);
	public CutsceneManager csManager = new CutsceneManager(this);
	Thread gameThread;

	// ENTITY AND OBJECT
	public Player player = new Player(this, keyH);
	public OBJ[][] obj = new OBJ[maxMap][20];
	public NPC[][] npc = new NPC[maxMap][10];
	public MON[][] monster = new MON[maxMap][20];
	public PRJ[][] projectile = new PRJ[maxMap][20];
	public InteractiveTile[][] iTile = new InteractiveTile[maxMap][50];
	public ArrayList<Particle> particleList = new ArrayList<Particle>();
	ArrayList<Entity> entityList = new ArrayList<Entity>();

	// AREA
	public int currentArea;
	public int nextArea;
	public final int outside = 50;
	public final int indoor = 51;
	public final int dungeon = 52;

	// GAME STATE
	public enum GameState {
		TITLE, PLAY, PAUSE, DIALOGUE, CHARACTER, OPTIONS, GAME_OVER, TRANSITION, TRADE, SLEEP, MAP, CUTSCENE
	}

	public GameState gameState = null;

	// OTHERS
	public boolean bossBattleOn = false;
	
	public GamePanel() {
		setPreferredSize(new Dimension(screenWidth, screenHeight));
		this.setBackground(Color.BLACK);
		this.setDoubleBuffered(true);
		this.addKeyListener(keyH);
		this.setFocusable(true);
	}

	public void setUpGame() {
		aSetter.setObject();
		aSetter.setNPC();
		aSetter.setMonster();
		aSetter.setInteractiveTile();
		eManager.setup();
		gameState = GameState.TITLE;
		currentArea = outside;
		tempScreen = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB);
		g2 = (Graphics2D) tempScreen.getGraphics();
		if (fullScreenOn) {
			setFullScreen();
		}
	}

	public void resetGame(boolean restart) {
		stopMusic();
		currentArea = outside;
		removeTempEntity();
		bossBattleOn = false;
		player.setDefaultPositions();
		player.restoreStatus();
		player.resetCounter();
		aSetter.setNPC();
		aSetter.setMonster();
		if (restart) {
			player.setDefaultValues();
			aSetter.setObject();
			aSetter.setInteractiveTile();
			eManager.lighting.resetDay();
		}
	}

	public void setFullScreen() {
		// GET LOCAL SCREEN DEVICE
		GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
		GraphicsDevice gd = ge.getDefaultScreenDevice();
		gd.setFullScreenWindow(Main.window);

		// GET FULLSCREEN WIDTH AND HEIGHT
		screenWidth2 = Main.window.getWidth();
		screenHeight2 = Main.window.getHeight();
	}

	public void startGameThread() {
		gameThread = new Thread(this);
		gameThread.start();
	}

	@Override
	public void run() {
		double drawInterval = 1000000000 / FPS;
		double delta = 0;
		long lastTime = System.nanoTime();
		long currentTime;
//		long timer = 0;
//		int drawCount = 0;

		while (gameThread != null) {
			currentTime = System.nanoTime();
			delta += (currentTime - lastTime) / drawInterval;
//			timer += (currentTime - lastTime);
			lastTime = currentTime;

			if (delta >= 1) {
				update();
				drawToTempScreen();
				drawToScreen();
				delta--;
//				drawCount++;
			}
//			if (timer >= 1000000000) {
//				System.out.println("FPS: " + drawCount);
//				drawCount = 0;
//				timer = 0;
//			}
		}
	}

	public void update() {
		if (gameState == GameState.PLAY) {
			// PLAYER
			player.update();
			// NPC
			for (int i = 0; i < npc[1].length; i++) {
				if (npc[currentMap][i] != null) {
					npc[currentMap][i].update();
				}
			}
			// MONSTER
			for (int i = 0; i < monster[1].length; i++) {
				if (monster[currentMap][i] != null) {
					if (monster[currentMap][i].alive && !monster[currentMap][i].dying)
						monster[currentMap][i].update();
					else if (!monster[currentMap][i].alive) {
						monster[currentMap][i].checkDrop();
						monster[currentMap][i] = null;
					}
				}
			}

			// PROJECTILE
			for (int i = 0; i < projectile[1].length; i++) {
				if (projectile[currentMap][i] != null) {
					if (projectile[currentMap][i].alive == true) {
						projectile[currentMap][i].update();
					}
					if (projectile[currentMap][i].alive == false) {
						projectile[currentMap][i] = null;
					}
				}
			}

			// PARTICLE
			for (int i = particleList.size() - 1; i >= 0; i--) {
				if (particleList.get(i).alive) {
					particleList.get(i).update();
				} else {
					particleList.remove(i);
				}
			}

			// INTERATIVE TILE
			for (int i = 0; i < iTile[1].length; i++) {
				if (iTile[currentMap][i] != null) {
					iTile[currentMap][i].update();
				}
			}
			eManager.update();
		} else if (gameState == GameState.PAUSE) {
			// do nothing
		}
	}

	public void drawToTempScreen() {
		// DEBUG
		long drawStart = 0;
		if (keyH.showDebugText) {
			drawStart = System.nanoTime();
		}

		// TITLE SCREEN
		if (gameState == GameState.TITLE) {
			ui.draw(g2);
		} else if (gameState == GameState.MAP) {
			map.drawFullMapScreen(g2);
		}

		// OTHERS
		else {
			// TILE
			tileM.draw(g2);

			// INTERACTIVE TILE
			for (int i = 0; i < iTile[1].length; i++) {
				if (iTile[currentMap][i] != null) {
					iTile[currentMap][i].draw(g2);
				}
			}

			// ADD ENTITIES TO THE LIST
			entityList.add(player);

			for (int i = 0; i < npc[1].length; i++) {
				if (npc[currentMap][i] != null) {
					entityList.add(npc[currentMap][i]);
				}
			}

			for (int i = 0; i < obj[1].length; i++) {
				if (obj[currentMap][i] != null) {
					entityList.add(obj[currentMap][i]);
				}
			}

			for (int i = 0; i < monster[1].length; i++) {
				if (monster[currentMap][i] != null) {
					entityList.add(monster[currentMap][i]);
				}
			}

			for (int i = 0; i < projectile[1].length; i++) {
				if (projectile[currentMap][i] != null) {
					entityList.add(projectile[currentMap][i]);
				}
			}

			for (int i = 0; i < particleList.size(); i++) {
				entityList.add(particleList.get(i));
			}

			// SORT
			Collections.sort(entityList, new Comparator<Entity>() {
				@Override
				public int compare(Entity e1, Entity e2) {
					int result = Integer.compare(e1.worldY, e2.worldY);
					return result;
				}
			});

			// DRAW ENTITIES
			for (int i = 0; i < entityList.size(); i++) {
				entityList.get(i).draw(g2);
			}

			// EMPTY ENTITIES LIST
			entityList.clear();

			// ENVIRONMENT
			eManager.draw(g2);

			// MINI MAP
			map.drawMiniMap(g2);

			// CUTSCENE
			csManager.draw(g2);
			
			// UI
			ui.draw(g2);
		}

		// DEBUG
		if (keyH.showDebugText) {
			long drawEnd = System.nanoTime();
			long passed = drawEnd - drawStart;
			g2.setFont(new Font("Arial", Font.PLAIN, 20));
			g2.setColor(Color.WHITE);
			int x = 10;
			int y = 400;
			int lineHeight = 20;

			g2.drawString("WorldX: " + player.worldX, x, y);
			y += lineHeight;
			g2.drawString("WorldY: " + player.worldY, x, y);
			y += lineHeight;
			g2.drawString("Col: " + (player.worldX + player.solidArea.x) / tileSize, x, y);
			y += lineHeight;
			g2.drawString("Row: " + (player.worldY + player.solidArea.y) / tileSize, x, y);
			y += lineHeight;
			g2.drawString("Draw time: " + passed, x, y);
			y += lineHeight;
			g2.drawString("God mode: " + keyH.godModeOn, x, y);
		}
	}

	public void drawToScreen() {
		Graphics g = getGraphics();
		g.drawImage(tempScreen, 0, 0, screenWidth2, screenHeight2, null);
		g.dispose();
	}

	public void playMusic(int i) {
		music.setFile(i);
		music.play();
		music.loop();
	}

	public void stopMusic() {
		music.stop();
	}

	public void playSE(int i) {
		se.setFile(i);
		se.play();
	}

	public void changeArea() {
		if (nextArea != currentArea) {
			stopMusic();
			if (nextArea == outside) {
				playMusic(0);
			}
			if (nextArea == indoor) {
				playMusic(18);
			}
			if (nextArea == dungeon) {
				playMusic(19);
			}
		}
		currentArea = nextArea;
		aSetter.setMonster();
	}
	
	public void removeTempEntity() {
	    for(int mapNum = 0; mapNum < maxMap; mapNum++) {

	        for(int i = 0; i < obj[1].length; i++) {
	            if(obj[mapNum][i] != null && obj[mapNum][i].temp == true) {
	                obj[mapNum][i] = null;
	            }
	        }
	    }
	}
}
