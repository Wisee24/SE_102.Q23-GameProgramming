package entity.object;

import entity.living.LivingEntity;
import main.GamePanel;

public class OBJ_ManaCrystal extends OBJ {
	public static final String objName = "Mana Crystal";

	public OBJ_ManaCrystal(GamePanel gp) {
		super(gp);
		type = Type.PICK_UP_ONLY;
		name = objName;
		value = 1;
		image = setup("/objects/manacrystal_full", gp.tileSize, gp.tileSize);
		image2 = setup("/objects/manacrystal_blank", gp.tileSize, gp.tileSize);
	}

	public boolean use(LivingEntity entity) {
		gp.playSE(2);
		gp.ui.addMessage("Mana +" + value);
		entity.mana += value;
		return true;
	}

}
