package entity.tile_interactive;

import entity.living.LivingEntity;
import main.GamePanel;

public class IT_Trunk extends InteractiveTile {

	public IT_Trunk(GamePanel gp, int col, int row) {
		super(gp, col, row);
		worldX = gp.tileSize * col;
		worldY = gp.tileSize * row;
		down1 = setup("/tiles_interactive/trunk", gp.tileSize, gp.tileSize);
		
		solidArea = null;
	}

	public boolean isCorrectItem(LivingEntity entity) {
		boolean isCorrectItem = false;
		if (entity.currentWeapon.type == Type.AXE) {
			isCorrectItem = true;
		}
		return isCorrectItem;
	}
	
}
