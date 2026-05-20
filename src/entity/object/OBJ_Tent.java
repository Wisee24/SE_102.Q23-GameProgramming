package entity.object;

import entity.living.Player;
import main.GamePanel;
import main.GamePanel.GameState;

public class OBJ_Tent extends OBJ {
	public static final String objName = "Tent";

	public OBJ_Tent(GamePanel gp) {
		super(gp);
		type = Type.CONSUMABLE;
		name = objName;
		image = setup("/objects/tent", gp.tileSize, gp.tileSize);
		description = "[Tent]\nYou can sleep until\nnext morning.";
		price = 300;
		stackable = true;
	}

	public boolean use(Player player) {
		gp.gameState = GameState.SLEEP;
		gp.playSE(14);
		gp.player.life = gp.player.maxLife;
		gp.player.mana = gp.player.maxMana;
		gp.player.getSleepingImage(image);
		return true;
	}

}
