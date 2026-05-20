package entity.object;

import entity.living.LivingEntity;
import entity.living.Player;
import main.GamePanel;
import main.GamePanel.GameState;

public class OBJ_Key extends OBJ {
	public static final String objName = "Key";

	public OBJ_Key(GamePanel gp) {
		super(gp);
		type = Type.CONSUMABLE;
		name = objName;
		image = setup("/objects/key", gp.tileSize, gp.tileSize);
		description = "[" + name + "]\nIt opens a door.";
		price = 100;
		stackable = true;
		setDialogue();
	}

	public void setDialogue() {
		dialogues[0][0] = "You use the " + name + " and open the door";
		dialogues[1][0] = "What are you doing?";
	}

	public boolean use(Player player) {
		gp.gameState = GameState.DIALOGUE;
		int objIndex = getDetected(player, gp.obj, "Door");
		if (objIndex != -1) {
			startDialogue(this, 0);
			gp.playSE(3);
			gp.obj[gp.currentMap][objIndex] = null;
			return true;
		} else {
			startDialogue(this, 1);
			return false;
		}
	}
	
	public int getDetected(LivingEntity user, OBJ target[][], String targetName) {
		int index = -1;
		// Check the surrounding object
		int nextWorldX = user.getLeftX();
		int nextWorldY = user.getTopY();

		switch (user.direction) {
		case "up":
			nextWorldY = user.getTopY() - user.speed;
			break;
		case "down":
			nextWorldY = user.getBottomY() + user.speed;
			break;
		case "left":
			nextWorldX = user.getLeftX() - user.speed;
			break;
		case "right":
			nextWorldX = user.getRightX() + user.speed;
			break;
		}
		int col = nextWorldX / gp.tileSize;
		int row = nextWorldY / gp.tileSize;

		for (int i = 0; i < target[1].length; i++) {
			if (target[gp.currentMap][i] != null) {
				if (target[gp.currentMap][i].getCol() == col && target[gp.currentMap][i].getRow() == row
						&& target[gp.currentMap][i].name.equals(targetName)) {
					index = i;
					break;
				}
			}
		}
		return index;
	}

}
