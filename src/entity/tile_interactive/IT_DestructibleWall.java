package entity.tile_interactive;

import java.awt.Color;

import entity.living.LivingEntity;
import main.GamePanel;

public class IT_DestructibleWall extends InteractiveTile {

	public IT_DestructibleWall(GamePanel gp, int col, int row) {
		super(gp, col, row);
		worldX = gp.tileSize * col;
		worldY = gp.tileSize * row;
		down1 = setup("/tiles_interactive/destructiblewall", gp.tileSize, gp.tileSize);
		destructible = true;
		life = 3;
	}
	

	public boolean isCorrectItem(LivingEntity entity) {
		boolean isCorrectItem = false;
		if (entity.currentWeapon.type == Type.PICKAXE) {
			isCorrectItem = true;
		}
		return isCorrectItem;
	}
	
	public void playSE() {
		gp.playSE(20);
	}

	public InteractiveTile getDestroyedForm() {
		InteractiveTile tile = null;
		return tile;
	}

	public Color getParticleColor() {
		Color color = new Color(65, 65, 65);
		return color;
	}

	public int getParticleSize() {
		int size = 6; // 6 pixels
		return size;
	}

	public int getParticleSpeed() {
		int speed = 1;
		return speed;
	}

	public int getParticleMaxLife() {
		int maxLife = 20;
		return maxLife;
	}

//	public void checkDrop() {
//		// Cast a dice
//		int i = new Random().nextInt(100) + 1;
//		
//		// Set drop
//		if (i <= 50) {
//			dropItem(new OBJ_Coin_Bronze(gp));
//		} else if (i > 50 && i <= 75) {
//			dropItem(new OBJ_Heart(gp));
//		} else {
//			dropItem(new OBJ_ManaCrystal(gp));
//		}
//	}
	
}
