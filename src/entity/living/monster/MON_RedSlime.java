package entity.living.monster;

import java.util.Random;

import entity.living.projectile.PRJ_Rock;
import entity.object.OBJ_Coin_Bronze;
import entity.object.OBJ_Heart;
import entity.object.OBJ_ManaCrystal;
import main.GamePanel;

public class MON_RedSlime extends MON {

	public MON_RedSlime(GamePanel gp) {
		super(gp);

		type = Type.MONSTER;
		name = "Red Slime";
		defaultSpeed = 2;
		speed = defaultSpeed;
		maxLife = 8;
		life = maxLife;
		attack = 7;
		defense = 0;
		exp = 5;
		projectile = new PRJ_Rock(gp);
		
		solidArea.x = 3;
		solidArea.y = 18;
		solidArea.width = 42;
		solidArea.height = 30;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		
		getImage();
	}
	
	public void getImage() {
		up1 = setup("/monster/redslime_down_1", gp.tileSize, gp.tileSize);
		up2 = setup("/monster/redslime_down_2", gp.tileSize, gp.tileSize);
		down1 = setup("/monster/redslime_down_1", gp.tileSize, gp.tileSize);
		down2 = setup("/monster/redslime_down_2", gp.tileSize, gp.tileSize);
		left1 = setup("/monster/redslime_down_1", gp.tileSize, gp.tileSize);
		left2 = setup("/monster/redslime_down_2", gp.tileSize, gp.tileSize);
		right1 = setup("/monster/redslime_down_1", gp.tileSize, gp.tileSize);
		right2 = setup("/monster/redslime_down_2", gp.tileSize, gp.tileSize);
	}
	
	public void setAction() {
		if (onPath) {
			checkStopChasingOrNot(gp.player, 15, 100);
			searchPath(getGoalCol(gp.player), getGoalRow(gp.player));
			checkShootOrNot(200, 30);
		} else {
			checkStartChasingOrNot(gp.player, 5, 100);
			getRandomDirection(120);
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
