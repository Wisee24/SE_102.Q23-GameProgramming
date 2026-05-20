package entity.living.npc;

import java.awt.Rectangle;

import entity.object.OBJ_Axe;
import entity.object.OBJ_Key;
import entity.object.OBJ_Potion_Red;
import entity.object.OBJ_Shield_Blue;
import entity.object.OBJ_Shield_Wood;
import entity.object.OBJ_Sword_Normal;
import main.GamePanel;
import main.GamePanel.GameState;

public class NPC_Merchant extends NPC {

	public NPC_Merchant(GamePanel gp) {
		super(gp);
		direction = "down";
		speed = 1;
		solidArea = new Rectangle(8, 16, 32, 32);
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y; 
		getImage();
		setDialogue();
		setItems();
	}

	
	public void getImage() {
		up1 = setup("/npc/merchant_down_1", gp.tileSize, gp.tileSize);
		up2 = setup("/npc/merchant_down_2", gp.tileSize, gp.tileSize);
		down1 = setup("/npc/merchant_down_1", gp.tileSize, gp.tileSize);
		down2 = setup("/npc/merchant_down_2", gp.tileSize, gp.tileSize);
		left1 = setup("/npc/merchant_down_1", gp.tileSize, gp.tileSize);
		left2 = setup("/npc/merchant_down_2", gp.tileSize, gp.tileSize);
		right1 = setup("/npc/merchant_down_1", gp.tileSize, gp.tileSize);
		right2 = setup("/npc/merchant_down_2", gp.tileSize, gp.tileSize);
	}
	
	public void setDialogue() {
		
		dialogues[0][0] = "He he, so you found me.\nI have some good stuff.\nDo you want to trade?";
		dialogues[1][0] = "Come again, hehe!";
		dialogues[2][0] = "You need more coin to buy that!";
		dialogues[3][0] = "You cannot carry any more!";
		dialogues[4][0] = "You cannot sell an equipped item!";
		
	}
	
	public void setItems() {
		inventory.add(new OBJ_Potion_Red(gp));
		inventory.add(new OBJ_Key(gp));
		inventory.add(new OBJ_Sword_Normal(gp));
		inventory.add(new OBJ_Axe(gp));
		inventory.add(new OBJ_Shield_Wood(gp));
		inventory.add(new OBJ_Shield_Blue(gp));
	}
	
	public void speak() {
		facePlayer();
		gp.gameState = GameState.TRADE;
		gp.ui.dialogueEntity = this;
	}
	
}
