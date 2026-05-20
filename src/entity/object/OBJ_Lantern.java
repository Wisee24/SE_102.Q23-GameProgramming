package entity.object;

import main.GamePanel;

public class OBJ_Lantern extends OBJ {
	public static final String objName = "Lantern";

	public OBJ_Lantern(GamePanel gp) {
		super(gp);
		type = Type.LIGHT;
		name = objName;
		image = setup("/objects/lantern", gp.tileSize, gp.tileSize);
		description = "[Lantern]\nIlluminates your \nsurroundings.";
		price = 200;
		lightRadius = 350;
	}

}
