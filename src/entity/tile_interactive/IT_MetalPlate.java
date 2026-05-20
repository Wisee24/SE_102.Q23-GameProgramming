package entity.tile_interactive;

import main.GamePanel;

public class IT_MetalPlate extends InteractiveTile {

	public static final String itName = "Metal Plate";
	
	public IT_MetalPlate(GamePanel gp, int col, int row) {
		super(gp, col, row);
		worldX = gp.tileSize * col;
		worldY = gp.tileSize * row;
		name = itName;
		down1 = setup("/tiles_interactive/metalplate", gp.tileSize, gp.tileSize);
		
		solidArea = null;
	}
}
