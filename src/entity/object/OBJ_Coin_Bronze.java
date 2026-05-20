package entity.object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Coin_Bronze extends OBJ {
	public static final String objName = "Bronze Coin";

	public OBJ_Coin_Bronze(GamePanel gp) {
		super(gp);
		type = Type.PICK_UP_ONLY;
		name = objName;
		value = 1;
		image = setup("/objects/coin_bronze", gp.tileSize, gp.tileSize);
	}
	
	public boolean use(Entity entity) {
		gp.playSE(1);
		gp.ui.addMessage("Coin + " + value);
		gp.player.coin += value;
		return true;
	}

}
