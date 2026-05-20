package entity.object;

import entity.living.LivingEntity;
import main.GamePanel;

public class OBJ_Heart extends OBJ {
	public static final String objName = "Heart";
	public OBJ_Heart(GamePanel gp) {
		super(gp);
		type = Type.PICK_UP_ONLY;
		name = objName;
		value = 2;
		image = setup("/objects/heart_full", gp.tileSize, gp.tileSize);
		image2 = setup("/objects/heart_half", gp.tileSize, gp.tileSize);
		image3 = setup("/objects/heart_blank", gp.tileSize, gp.tileSize);
	}
	
	public boolean use(LivingEntity entity) {
		gp.playSE(2);
		gp.ui.addMessage("Life +" + value);
		entity.life += value;
		return true;
	}

}
