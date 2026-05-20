package entity.object;

import entity.Entity;
import main.GamePanel;
import main.GamePanel.GameState;

public class OBJ_BlueHeart extends OBJ {
	public static final String objName = "Blue Heart";

	public OBJ_BlueHeart(GamePanel gp) {
	    super(gp);

	    type = Type.PICK_UP_ONLY;
	    name = objName;
	    image = setup("/objects/blueheart",gp.tileSize,gp.tileSize);

	    setDialogues();
	}
	public void setDialogues() {

	    dialogues[0][0] = "You pick up a beautiful blue gem.";
	    dialogues[0][1] = "You find the Blue Heart, the legendary treasure!";
	}
	
	public boolean use(Entity entity) {
	    gp.gameState = GameState.CUTSCENE;
	    gp.csManager.sceneNum = gp.csManager.ending;
	    return true;
	}

}
