package entity.object;

import entity.living.Player;
import main.GamePanel;

public class OBJ_Potion_Red extends OBJ {
	public static final String objName = "Red Potion";

	public OBJ_Potion_Red(GamePanel gp) {
		super(gp);

		type = Type.CONSUMABLE;
		name = objName;
		value = 5;
		image = setup("/objects/potion_red", gp.tileSize, gp.tileSize);
		description = "[" + name + "]\nHeals your life by " + value + ".";
		price = 25;
		stackable = true;
		setDialogue();
	}

	public void setDialogue() {
		dialogues[0][0] = "You drink the " + name + "!\n" + "Your life has been recovered by " + value + ".";
	}

	public boolean use(Player player) {
		startDialogue(this, 0);
		player.life += value;
		gp.playSE(2);
		return true;
	}

}
