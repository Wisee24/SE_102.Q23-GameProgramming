package entity.object;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import entity.Entity;
import entity.living.Player;
import main.GamePanel;

public class OBJ extends Entity {
	public BufferedImage image, image2, image3;
	public boolean collision = false;
	public boolean temp = false;
	public OBJ loot;
	public boolean opened = false;
	
	// ITEM ATTRIBUTES
	public int value;
	public int attackValue;
	public int defenseValue;
	public String description = "";
	public int price;
	public boolean stackable = false;
	public int amount = 1;
	public int lightRadius;

	public OBJ(GamePanel gp) {
		super(gp);
		// TODO Auto-generated constructor stub
	}
	
	public void setLoot(OBJ loot) {
	}
	
	public void interact() {
	}

	public boolean use(Player player) {
		return false;
	}
	
	public void draw(Graphics2D g2) {
		int screenX = getScreenX();
		int screenY = getScreenY();
		if (inCamera()) {
			g2.drawImage(image, screenX, screenY, null);
		}
	}
}
