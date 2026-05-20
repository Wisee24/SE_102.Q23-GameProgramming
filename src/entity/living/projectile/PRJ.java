package entity.living.projectile;

import entity.Entity;
import entity.living.LivingEntity;
import main.GamePanel;

public class PRJ extends LivingEntity {

	LivingEntity user;
	public int useCost;

	public PRJ(GamePanel gp) {
		super(gp);
	}

	public void set(int worldX, int worldY, String direction, boolean alive, LivingEntity user) {
		this.worldX = worldX;
		this.worldY = worldY;
		this.direction = direction;
		this.alive = alive;
		this.user = user;
		this.life = maxLife;
	}

	public void update() {
		if (user == gp.player) {
			int monsterIndex = gp.cChecker.checkLivingEntity(this, gp.monster);

			if (monsterIndex != -1) {
				gp.player.damageMonster(monsterIndex, this, attack * (gp.player.level / 2), knockbackPower);
				generateParticle(user.projectile, gp.monster[gp.currentMap][monsterIndex]);
				alive = false;
			}

		} else {
			boolean contactPlayer = gp.cChecker.checkPlayer(this);
			if (!gp.player.invincible && contactPlayer) {
				damagePlayer(attack);
				generateParticle(user.projectile, user.projectile);
				alive = false;
			}
		}

		switch (direction) {
		case "up":
			worldY -= speed;
			break;
		case "down":
			worldY += speed;
			break;
		case "left":
			worldX -= speed;
			break;
		case "right":
			worldX += speed;
			break;
		}

		life--;
		if (life <= 0) {
			alive = false;
		}

		spriteCounter++;
		if (spriteCounter > 12) {
			spriteNum = spriteNum == 1 ? 2 : 1;
			spriteCounter = 0;
		}
	}

	public boolean haveResource(Entity user) {
		boolean haveResource = false;
		return haveResource;
	}

	public void subtractResource(Entity user) {
	}
}
