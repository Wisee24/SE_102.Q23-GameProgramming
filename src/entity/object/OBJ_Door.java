package entity.object;

import main.GamePanel;

public class OBJ_Door extends OBJ {
	public static final String objName = "Door";

	public OBJ_Door(GamePanel gp) {
		super(gp);
		type = Type.OBSTACLE;
		name = objName;
		image = setup("/objects/door", gp.tileSize, gp.tileSize);
		collision = true;

		solidArea.x = 0;
		solidArea.y = 16;
		solidArea.width = 48;
		solidArea.height = 32;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		setDialogue();
	}

	public void setDialogue() {
		dialogues[0][0] = "You need a key to open this.";
	}

	public void interact() {
		startDialogue(this, 0);
	}
}
