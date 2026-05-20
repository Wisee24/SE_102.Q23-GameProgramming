package entity.living;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import entity.Entity;
import entity.Particle;
import entity.living.projectile.PRJ;
import entity.object.OBJ;
import main.GamePanel;

public class LivingEntity extends Entity {
	public BufferedImage up1, up2, down1, down2, left1, left2, right1, right2;
	public BufferedImage attackUp1, attackUp2, attackDown1, attackDown2, attackLeft1, attackLeft2, attackRight1,
	attackRight2, guardUp, guardDown, guardLeft, guardRight;
	protected LivingEntity attacker;
	public String direction = "down";
	protected int spriteNum = 1;
	public boolean drawing = true;

	// STATE
	public boolean collisionOn = false;
	public boolean invincible = false;
	public boolean attacking = false;
	public boolean alive = true;
	public boolean dying = false;
	public boolean hpBarOn = false;
	public boolean onPath = false;
	public boolean knockback = false;
	public String knockbackDirection;
	public boolean guarding = false;
	public boolean transparent = false;
	public boolean offBalance = false;
	public boolean sleep = false;

	// COUNTER
	protected int spriteCounter = 0;
	protected int actionLockCounter = 0;
	protected int invincibleCounter = 0;
	protected int shotAvailableCounter = 0;
	protected int dyingCounter = 0;
	protected int knockbackCounter = 0;
	protected int guardCounter = 0;
	protected int offBalanceCounter = 0;
	public int hpBarCounter = 0;
	
	// ATTRIBUTES
	public int speed;
	public int defaultSpeed;
	public int maxLife;
	public int life;
	public int maxMana;
	public int mana;
	public int ammo;
	public int level;
	public int strength;
	public int dexterity;
	public int attack;
	public int defense;
	public int exp;
	public int nextLevelExp;
	public int coin;
	public OBJ currentWeapon;
	public OBJ currentShield;
	public OBJ currentLight;
	public PRJ projectile;
	public final int maxInventorySize = 20;
	public ArrayList<OBJ> inventory = new ArrayList<OBJ>();

	public LivingEntity(GamePanel gp) {
		super(gp);
	}
	
	public int getCenterX() {
		int centerX = worldX + left1.getWidth() / 2;
		return centerX;
	}

	public int getCenterY() {
		int centerY = worldY + up1.getHeight() / 2;
		return centerY;
	}
	
	public int getXDistance(LivingEntity target) {
		int xDistance = Math.abs(getCenterX() - target.getCenterX());
		return xDistance;
	}

	public int getYDistance(LivingEntity target) {
		int yDistance = Math.abs(getCenterY() - target.getCenterY());
		return yDistance;
	}
	
	public int getTileDistance(LivingEntity target) {
		int tileDistance = (getXDistance(target) + getYDistance(target)) / gp.tileSize;
		return tileDistance;
	}
	
	public void setAction() {
	}
	
	public void move(String direction) {
	}
	
	public void resetCounter() {
		spriteCounter = 0;
		actionLockCounter = 0;
		invincibleCounter = 0;
		shotAvailableCounter = 0;
		dyingCounter = 0;
		hpBarCounter = 0;
		knockbackCounter = 0;
		guardCounter = 0;
		offBalanceCounter = 0;
	}
	
	protected void checkCollision() {
		collisionOn = false;
		gp.cChecker.checkTile(this);
		gp.cChecker.checkObject(this, false);
		gp.cChecker.checkLivingEntity(this, gp.npc);
		gp.cChecker.checkLivingEntity(this, gp.monster);
		gp.cChecker.checkLivingEntity(this, gp.iTile);
		boolean contactPlayer = gp.cChecker.checkPlayer(this);

		if (this.type == Type.MONSTER && contactPlayer) {
			damagePlayer(attack);
		}
	}
	
	public void update() {
		if (!sleep) {
			if (knockback) {
				checkCollision();
				if (collisionOn) {
					knockbackCounter = 0;
					knockback = false;
					speed = defaultSpeed;
				} else {
					switch (knockbackDirection) {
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
				}
				knockbackCounter++;
				if (knockbackCounter == 10) {
					knockbackCounter = 0;
					knockback = false;
					speed = defaultSpeed;
				}
			} else if (attacking) {
				attacking();
			} else {
				setAction();
				checkCollision();
				// IF COLLISION IS FALSE, ENTITY CAN MOVE
				if (!collisionOn) {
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
				}
				spriteCounter++;
				if (spriteCounter > 24) {
					spriteNum = spriteNum == 1 ? 2 : 1;
					spriteCounter = 0;
				}

			}

			if (invincible) {
				invincibleCounter++;
				if (invincibleCounter > 40) {
					invincible = false;
					invincibleCounter = 0;
				}
			}
			if (shotAvailableCounter < 30) {
				shotAvailableCounter++;
			}
			if (offBalance) {
				offBalanceCounter++;
				if (offBalanceCounter > 60) {
					offBalance = false;
					offBalanceCounter = 0;
				}
			}
		}
	}
	
	public void draw(Graphics2D g2) {
		BufferedImage image = null;
		int screenX = getScreenX();
		int screenY = getScreenY();

		if (inCamera()) {
			int tempScreenX = screenX;
			int tempScreenY = screenY;

			switch (direction) {
			case "up":
				if (!attacking) {
					if (spriteNum == 1)
						image = up1;
					if (spriteNum == 2)
						image = up2;
				} else {
					tempScreenY -= up1.getHeight();
					if (spriteNum == 1)
						image = attackUp1;
					if (spriteNum == 2)
						image = attackUp2;
				}
				break;
			case "down":
				if (!attacking) {
					if (spriteNum == 1)
						image = down1;
					if (spriteNum == 2)
						image = down2;
				} else {
					if (spriteNum == 1)
						image = attackDown1;
					if (spriteNum == 2)
						image = attackDown2;
				}
				break;
			case "left":
				if (!attacking) {
					if (spriteNum == 1)
						image = left1;
					if (spriteNum == 2)
						image = left2;
				} else {
					tempScreenX -= left1.getWidth();
					if (spriteNum == 1)
						image = attackLeft1;
					if (spriteNum == 2)
						image = attackLeft2;
				}
				break;
			case "right":
				if (!attacking) {
					if (spriteNum == 1)
						image = right1;
					if (spriteNum == 2)
						image = right2;
				} else {
					if (spriteNum == 1)
						image = attackRight1;
					if (spriteNum == 2)
						image = attackRight2;
				}
				break;
			}

			if (invincible) {
				hpBarOn = true;
				hpBarCounter = 0;
				changeAlpha(g2, 0.4f);
			}
			if (dying) {
				dyingAnimation(g2);
			}
			g2.drawImage(image, tempScreenX, tempScreenY, null);
			changeAlpha(g2, 1f);
		}
	}
	
	private void dyingAnimation(Graphics2D g2) {
		dyingCounter++;
		if (dyingCounter <= 40) {
			// alternates every 5 frames
			float alpha = (dyingCounter / 5) % 2 == 0 ? 0f : 1f;
			changeAlpha(g2, alpha);
		} else {
			alive = false;
		}
	}

	protected void searchPath(int goalCol, int goalRow) {
		int startCol = (worldX + solidArea.x) / gp.tileSize;
		int startRow = (worldY + solidArea.y) / gp.tileSize;

		gp.pFinder.setNodes(startCol, startRow, goalCol, goalRow);

		if (gp.pFinder.search() == true) {

			// Next worldX & worldY
			int nextX = gp.pFinder.pathList.get(0).col * gp.tileSize;
			int nextY = gp.pFinder.pathList.get(0).row * gp.tileSize;

			// Entity's solidArea position
			int enLeftX = worldX + solidArea.x;
			int enRightX = worldX + solidArea.x + solidArea.width;
			int enTopY = worldY + solidArea.y;
			int enBottomY = worldY + solidArea.y + solidArea.height;

			if (enTopY > nextY && enLeftX >= nextX && enRightX < nextX + gp.tileSize) {
				direction = "up";
			} else if (enTopY < nextY && enLeftX >= nextX && enRightX < nextX + gp.tileSize) {
				direction = "down";
			} else if (enTopY >= nextY && enBottomY < nextY + gp.tileSize) {
				// left or right
				if (enLeftX > nextX) {
					direction = "left";
				} else if (enLeftX < nextX) {
					direction = "right";
				}
			} else if (enTopY > nextY && enLeftX > nextX) {
				// up or left
				direction = "up";
				checkCollision();
				if (collisionOn == true) {
					direction = "left";
				}
			} else if (enTopY > nextY && enLeftX < nextX) {
				// up or right
				direction = "up";
				checkCollision();
				if (collisionOn == true) {
					direction = "right";
				}
			} else if (enTopY < nextY && enLeftX > nextX) {
				// down or left
				direction = "down";
				checkCollision();
				if (collisionOn == true) {
					direction = "left";
				}
			} else if (enTopY < nextY && enLeftX < nextX) {
				// down or right
				direction = "down";
				checkCollision();
				if (collisionOn == true) {
					direction = "right";
				}
			}
			// If reaches the goal, stop the search
//			int nextCol = gp.pFinder.pathList.get(0).col;
//			int nextRow = gp.pFinder.pathList.get(0).row;
//			if (nextCol == goalCol && nextRow == goalRow) {
//			    onPath = false;
//			}
		}
	}

	private String getOppositeDirection(String direction) {
		String oppositeDirection = "";

		switch (direction) {
		case "up":
			oppositeDirection = "down";
			break;
		case "down":
			oppositeDirection = "up";
			break;
		case "left":
			oppositeDirection = "right";
			break;
		case "right":
			oppositeDirection = "left";
			break;
		}
		return oppositeDirection;
	}

	protected void setKnockback(LivingEntity target, LivingEntity attacker, int knockbackPower) {
		this.attacker = attacker;
		target.knockbackDirection = attacker.direction;
		target.speed += knockbackPower;
		target.knockback = true;
	}

	protected void damagePlayer(int attack) {
		if (!gp.player.invincible) {
			int damage = attack - gp.player.defense;

			// Get an opposite direction of this attacker
			String canGuardDirection = getOppositeDirection(direction);

			if (gp.player.guarding == true && gp.player.direction.equals(canGuardDirection)) {

				// Parry
				if (gp.player.guardCounter < 10) {
					damage = 0;
					gp.playSE(16);
					setKnockback(this, gp.player, knockbackPower);
					offBalance = true;
					spriteCounter = -60;
				} else { // Normal guard
					damage /= 3;
					gp.playSE(15);
				}
			} else {
				// Not guarding
				gp.playSE(6);
				if (damage < 1) {
					damage = 1;
				}
			}

			if (damage != 0) {
				gp.player.transparent = true;
				setKnockback(gp.player, this, knockbackPower);
			}

			gp.player.life -= damage;
			gp.player.invincible = true;
		}
	}

	protected void attacking() {
		spriteCounter++;
		if (spriteCounter <= motion1_Duration) {
			spriteNum = 1;
		} else if (spriteCounter > motion1_Duration && spriteCounter <= motion2_Duration) {
			spriteNum = 2;

			int currentWorldX = worldX;
			int currentWorldY = worldY;
			int solidAreaWidth = solidArea.width;
			int solidAreaHeight = solidArea.height;

			switch (direction) {
			case "up":
				worldY -= attackArea.height;
				break;
			case "down":
				worldY += attackArea.height;
				break;
			case "left":
				worldX -= attackArea.width;
				break;
			case "right":
				worldX += attackArea.width;
				break;
			}

			// solid area becomes attack area then we check collision
			solidArea.width = attackArea.width;
			solidArea.height = attackArea.height;

			if (type == Type.MONSTER) {
				if (gp.cChecker.checkPlayer(this)) {
					damagePlayer(attack);
				}
			} else { // Player
				int monsterIndex = gp.cChecker.checkLivingEntity(this, gp.monster);
				gp.player.damageMonster(monsterIndex, this, attack, currentWeapon.knockbackPower);

				int iTileIndex = gp.cChecker.checkLivingEntity(this, gp.iTile);
				gp.player.damageInteractiveTile(iTileIndex);

				int projectileIndex = gp.cChecker.checkLivingEntity(this, gp.projectile);
				gp.player.damageProjectile(projectileIndex);
			}

			worldX = currentWorldX;
			worldY = currentWorldY;
			solidArea.width = solidAreaWidth;
			solidArea.height = solidAreaHeight;

		} else {
			spriteNum = 1;
			spriteCounter = 0;
			attacking = false;
		}
	}

	// Particle stuffs
	public Color getParticleColor() {
		Color color = null;
		return color;
	}

	public int getParticleSize() {
		int size = 0;
		return size;
	}

	public int getParticleSpeed() {
		int speed = 0;
		return speed;
	}

	public int getParticleMaxLife() {
		int maxLife = 0;
		return maxLife;
	}
	
	public void generateParticle(LivingEntity generator, LivingEntity target) {
		Color color = generator.getParticleColor();
		int size = generator.getParticleSize();
		int speed = generator.getParticleSpeed();
		int maxLife = generator.getParticleMaxLife();
		Particle p1 = new Particle(gp, target, color, size, speed, maxLife, -2, -1);
		Particle p2 = new Particle(gp, target, color, size, speed, maxLife, 2, -1);
		Particle p3 = new Particle(gp, target, color, size, speed, maxLife, -2, 1);
		Particle p4 = new Particle(gp, target, color, size, speed, maxLife, 2, 1);
		gp.particleList.add(p1);
		gp.particleList.add(p2);
		gp.particleList.add(p3);
		gp.particleList.add(p4);
	}
}
