package entity.living.monster;

import java.util.Random;

import entity.object.OBJ_Coin_Bronze;
import entity.object.OBJ_Heart;
import entity.object.OBJ_ManaCrystal;
import main.GamePanel;

public class MON_Bat extends MON {

	public MON_Bat(GamePanel gp) {
		super(gp);
		
		type = Type.MONSTER;
		name = "Bat";
		defaultSpeed = 4;
		speed = defaultSpeed;
		maxLife = 7;
		life = maxLife;
		attack = 5;
		defense = 0;
		exp = 7;
		
		solidArea.x = 3;
		solidArea.y = 15;
		solidArea.width = 42;
		solidArea.height = 21;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		
		getImage();
	}
	
	public void getImage() {
		up1 = setup("/monster/bat_down_1", gp.tileSize, gp.tileSize);
		up2 = setup("/monster/bat_down_2", gp.tileSize, gp.tileSize);
		down1 = setup("/monster/bat_down_1", gp.tileSize, gp.tileSize);
		down2 = setup("/monster/bat_down_2", gp.tileSize, gp.tileSize);
		left1 = setup("/monster/bat_down_1", gp.tileSize, gp.tileSize);
		left2 = setup("/monster/bat_down_2", gp.tileSize, gp.tileSize);
		right1 = setup("/monster/bat_down_1", gp.tileSize, gp.tileSize);
		right2 = setup("/monster/bat_down_2", gp.tileSize, gp.tileSize);
	}
	
	public void setAction() {
		if (onPath) {
//			checkStopChasingOrNot(gp.player, 15, 100);
//			searchPath(getGoalCol(gp.player), getGoalRow(gp.player));
		} else {
//			checkStartChasingOrNot(gp.player, 5, 100);
			getRandomDirection(10);
		}
	}
	
	public void damageReaction() {
		actionLockCounter = 0;
//		direction = gp.player.direction;
		onPath = true;
	}

	public void checkDrop() {
		// Cast a dice
		int i = new Random().nextInt(100) + 1;
		
		// Set the monster drop
		if (i <= 50) {
			dropItem(new OBJ_Coin_Bronze(gp));
		} else if (i > 50 && i <= 75) {
			dropItem(new OBJ_Heart(gp));
		} else {
			dropItem(new OBJ_ManaCrystal(gp));
		}
	}

}
