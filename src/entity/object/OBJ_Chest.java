package entity.object;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import main.GamePanel;

public class OBJ_Chest extends OBJ {

	public static final String objName = "Chest";
	
	public OBJ_Chest(GamePanel gp) {
	    super(gp);

	    type = Type.OBSTACLE;
	    name = objName;
	    image = setup("/objects/chest", gp.tileSize, gp.tileSize);
	    image2 = setup("/objects/chest_opened", gp.tileSize, gp.tileSize);
	    collision = true;

	    solidArea.x = 4;
	    solidArea.y = 16;
	    solidArea.width = 40;
	    solidArea.height = 32;
	    solidAreaDefaultX = solidArea.x;
	    solidAreaDefaultY = solidArea.y;
	}
	
	public void setLoot(OBJ loot) {
		this.loot = loot;
		setDialogue();
	}
	
	public void setDialogue() {
		dialogues[0][0] = "You open the chest and find a " + loot.name + "!\n...But you cannot carry any more!";
		dialogues[1][0] = "You open the chest and find a " + loot.name + "\nYou obtain the " + loot.name + "!";
		dialogues[2][0] = "It's empty.";
	}

	public void interact() {
		if (opened == false) {
		    gp.playSE(3);
		    if (!gp.player.canObtainItem(loot)) {
		    	startDialogue(this, 0);
		    }
		    else {
		    	startDialogue(this, 1);
		        opened = true;
		    }
		}
		else {
			startDialogue(this, 2);
		}
	}
	
	public void draw(Graphics2D g2) {
		BufferedImage image = null;
		if (opened == false) {
			image = this.image;
		} else {
			image = this.image2;
		}
		image = opened ? this.image2 : this.image;
		int screenX = getScreenX();
		int screenY = getScreenY();
		if (inCamera()) {
			g2.drawImage(image, screenX, screenY, null);
		}
	}

}
