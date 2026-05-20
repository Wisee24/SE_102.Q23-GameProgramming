package entity;

import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.GamePanel.GameState;
import main.UtilityTool;

public class Entity {
	protected GamePanel gp;

	public int worldX, worldY;
	// everything's hitbox
	public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
	public int solidAreaDefaultX, solidAreaDefaultY;
	// weapon and living things's range
	public Rectangle attackArea = new Rectangle(0, 0, 0, 0);

	public String dialogues[][] = new String[20][20];
	public int dialogueSet = 0;
	public int dialogueIndex = 0;

	// name is used by everything
	public String name; 
	// weapon and living thing's knockback power
	public int knockbackPower; 
	// weapon and living things's motion
	public int motion1_Duration;
	public int motion2_Duration; 
	
	// ENTITY TYPE
	public enum Type {
		PLAYER, NPC, MONSTER, SWORD, AXE, SHIELD, PICKAXE, CONSUMABLE, PICK_UP_ONLY, OBSTACLE, LIGHT
	}

	public Type type;

	public Entity(GamePanel gp) {
		this.gp = gp;
	}

	public int getScreenX() {
		return worldX - gp.player.worldX + gp.player.screenX;
	}
	public int getScreenY() {
		return worldY - gp.player.worldY + gp.player.screenY;
	}
	
	public int getLeftX() {
		return worldX + solidArea.x;
	}

	public int getRightX() {
		return worldX + solidArea.x + solidArea.width;
	}

	public int getTopY() {
		return worldY + solidArea.y;
	}

	public int getBottomY() {
		return worldY + solidArea.y + solidArea.height;
	}

	public int getCol() {
		return (worldX + solidArea.x) / gp.tileSize;
	}

	public int getRow() {
		return (worldY + solidArea.y) / gp.tileSize;
	}

	public void startDialogue(Entity entity, int setNum) {
		gp.gameState = GameState.DIALOGUE;
		gp.ui.dialogueEntity = entity;
		dialogueSet = setNum;
	}

	public boolean inCamera() {
		if (worldX + gp.tileSize * 5 > gp.player.worldX - gp.player.screenX
				&& worldX - gp.tileSize < gp.player.worldX + gp.player.screenX
				&& worldY + gp.tileSize * 5 > gp.player.worldY - gp.player.screenY
				&& worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) 
			return true;
		return false;
	}
	
	public void draw(Graphics2D g2) {
	}

	public void changeAlpha(Graphics2D g2, float alphaValue) {
		g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alphaValue));
	}

	public BufferedImage setup(String imagePath, int width, int height) {
		UtilityTool uTool = new UtilityTool();
		BufferedImage scaledImage = null;
		try {
			scaledImage = ImageIO.read(getClass().getResourceAsStream(imagePath + ".png"));
			scaledImage = uTool.scaledImage(scaledImage, width, height);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return scaledImage;
	}
}