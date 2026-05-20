package entity.object;

import main.GamePanel;

public class OBJ_Pickaxe extends OBJ {

	public static final String objName = "Pickaxe";
	
	public OBJ_Pickaxe(GamePanel gp) {
		super(gp);
		type = Type.PICKAXE;
		name = objName;
		image = setup("/objects/pickaxe", gp.tileSize, gp.tileSize);
		attackValue = 2;
		attackArea.width = 30;
		attackArea.height = 30;
		description = "[" + name + "]\nYou will dig it!.";
		price = 75;
		knockbackPower = 10;
		motion1_Duration = 10;
		motion2_Duration = 20;
	}

}
