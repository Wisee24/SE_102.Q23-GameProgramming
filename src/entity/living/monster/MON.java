package entity.living.monster;

import java.util.Random;

import entity.Entity;
import entity.living.LivingEntity;
import entity.living.projectile.PRJ_Rock;
import entity.object.OBJ;
import main.GamePanel;

public class MON extends LivingEntity{
	public boolean boss;

	public MON(GamePanel gp) {
		super(gp);
	}
	
	public int getGoalCol(Entity target) {
		int goalCol = (target.worldX + target.solidArea.x) / gp.tileSize;
		return goalCol;
	}

	public int getGoalRow(Entity target) {
		int goalRow = (target.worldY + target.solidArea.y) / gp.tileSize;
		return goalRow;
	}
	
	public void checkAttackOrNot(int rate, int straight, int horizontal) {

		boolean targetInRange = false;
		int xDis = getXDistance(gp.player);
		int yDis = getYDistance(gp.player);

		switch (direction) {
		case "up":
			if (gp.player.getCenterY() < getCenterY() && yDis < straight && xDis < horizontal) {
				targetInRange = true;
			}
			break;
		case "down":
			if (gp.player.getCenterY() > getCenterY() && yDis < straight && xDis < horizontal) {
				targetInRange = true;
			}
			break;
		case "left":
			if (gp.player.getCenterX() < getCenterX() && xDis < straight && yDis < horizontal) {
				targetInRange = true;
			}
			break;
		case "right":
			if (gp.player.getCenterX() > getCenterX() && xDis < straight && yDis < horizontal) {
				targetInRange = true;
			}
			break;
		}

		if (targetInRange == true) {
			// Check if it initiates an attack
			int i = new Random().nextInt(rate);
			if (i == 0) {
				attacking = true;
				spriteNum = 1;
				spriteCounter = 0;
				shotAvailableCounter = 0;
			}
		}
	}
	
	public void damageReaction() {
	}
	
	public void checkDrop() {
	}

	public void dropItem(OBJ droppedItem) {
		for (int i = 0; i < gp.obj[1].length; i++) {
			if (gp.obj[gp.currentMap][i] == null) {
				gp.obj[gp.currentMap][i] = droppedItem;
				gp.obj[gp.currentMap][i].worldX = worldX;
				gp.obj[gp.currentMap][i].worldY = worldY;
				break;
			}
		}
	}


	public void checkShootOrNot(int rate, int shotInterval) {
		int i = new Random().nextInt(rate);
		if (i == 0 && !projectile.alive && shotAvailableCounter == shotInterval) {
			projectile = new PRJ_Rock(gp);
			projectile.set(worldX, worldY, direction, true, this);
			for (int ii = 0; ii < gp.projectile[1].length; ii++) {
				if (gp.projectile[gp.currentMap][ii] == null) {
					gp.projectile[gp.currentMap][ii] = projectile;
					break;
				}
			}
			shotAvailableCounter = 0;
		}
	}

	public void checkStartChasingOrNot(LivingEntity target, int distance, int rate) {
		if (getTileDistance(target) < distance) {
			int i = new Random().nextInt(rate);
			if (i == 0) {
				onPath = true;
			}
		}
	}

	public void checkStopChasingOrNot(LivingEntity target, int distance, int rate) {
		if (getTileDistance(target) > distance) {
			int i = new Random().nextInt(rate);
			if (i == 0) {
				onPath = false;
			}
		}
	}

	public void getRandomDirection(int interval) {
		actionLockCounter++;

		if (actionLockCounter == interval) {
			Random random = new Random();
			int i = random.nextInt(100) + 1;

			if (i <= 25) {
				direction = "up";
			} else if (i > 25 && i <= 50) {
				direction = "down";
			} else if (i > 50 && i <= 75) {
				direction = "left";
			} else {
				direction = "right";
			}

			actionLockCounter = 0;
		}
	}
	
}
