package entity.tile_interactive;

import java.awt.Color;

import entity.living.LivingEntity;
import main.GamePanel;

public class IT_DryTree extends InteractiveTile {

	public IT_DryTree(GamePanel gp, int col, int row) {
		super(gp, col, row);
		worldX = gp.tileSize * col;
		worldY = gp.tileSize * row;
		down1 = setup("/tiles_interactive/drytree", gp.tileSize, gp.tileSize);
		destructible = true;
		life = 1;
	}

	public boolean isCorrectItem(LivingEntity entity) {
		boolean isCorrectItem = false;
		if (entity.currentWeapon.type == Type.AXE) {
			isCorrectItem = true;
		}
		return isCorrectItem;
	}

	public void playSE() {
		gp.playSE(11);
	}

	public InteractiveTile getDestroyedForm() {
		InteractiveTile tile = new IT_Trunk(gp, worldX / gp.tileSize, worldY / gp.tileSize);
		return tile;
	}

	public Color getParticleColor() {
		Color color = new Color(65, 50, 30);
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
}
