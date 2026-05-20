package entity.living;

import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import entity.Entity;
import entity.living.projectile.PRJ;
import entity.living.projectile.PRJ_Fireball;
import entity.object.OBJ;
import entity.object.OBJ_Axe;
import entity.object.OBJ_Key;
import entity.object.OBJ_Lantern;
import entity.object.OBJ_Pickaxe;
import entity.object.OBJ_Shield_Wood;
import entity.object.OBJ_Sword_Normal;
import main.GamePanel;
import main.GamePanel.GameState;
import main.KeyHandler;

public class Player extends LivingEntity {
	KeyHandler keyH;
	public final int screenX;
	public final int screenY;
	public boolean attackCanceled = false;
	public boolean lightUpdated = false;

	public Player(GamePanel gp, KeyHandler keyH) {
		super(gp);
		this.keyH = keyH;
		screenX = gp.screenWidth / 2 - gp.tileSize / 2;
		screenY = gp.screenHeight / 2 - gp.tileSize / 2;

		solidArea = new Rectangle(8, 16, 32, 32);
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		setDefaultValues();
	}

	public void setDefaultValues() {
		worldX = gp.tileSize * 23;
		worldY = gp.tileSize * 21;

		defaultSpeed = 4;
		speed = defaultSpeed;
		direction = "down";

		// PLAYER STATUS
		level = 1;
		maxLife = 6;
		life = maxLife;
		maxMana = 4;
		mana = maxMana;
		strength = 10;
		dexterity = 1;
		exp = 0;
		nextLevelExp = 5;
		coin = 500;
		currentWeapon = new OBJ_Sword_Normal(gp);
		currentShield = new OBJ_Shield_Wood(gp);
		currentLight = null;
		projectile = new PRJ_Fireball(gp);
		attack = getAttack();
		defense = getDefense();

		getImage();
		getAttackImage();
		getGuardImage();
		setItems();
		setDialogue();
	}

	public void setDefaultPositions() {
		gp.currentMap = 0;
		worldX = gp.tileSize * 23;
		worldY = gp.tileSize * 21;

		direction = "down";
	}

	public void setDialogue() {
		dialogues[0][0] = "You are level " + level + " now\n" + "You feel Stronger!";
	}

	public void restoreStatus() {
		life = maxLife;
		mana = maxMana;
		speed = defaultSpeed;
		invincible = false;
		transparent = false;
		attacking = false;
		guarding = false;
		knockback = false;
		lightUpdated = false;
	}

	public void setItems() {
		inventory.clear();
		inventory.add(currentWeapon);
		inventory.add(currentShield);
		inventory.add(new OBJ_Key(gp));
		inventory.add(new OBJ_Axe(gp));
		inventory.add(new OBJ_Pickaxe(gp));
		inventory.add(new OBJ_Lantern(gp));
	}

	public int getAttack() {
		attackArea = currentWeapon.attackArea;
		motion1_Duration = currentWeapon.motion1_Duration;
		motion2_Duration = currentWeapon.motion2_Duration;
		return strength * currentWeapon.attackValue;
	}

	public int getDefense() {
		return dexterity * currentShield.defenseValue;
	}

	public int getCurrentWeaponSlot() {
		int currentWeaponSlot = 0;
		for (int i = 0; i < inventory.size(); i++) {
			if (inventory.get(i) == currentWeapon) {
				currentWeaponSlot = i;
			}
		}
		return currentWeaponSlot;
	}

	public int getCurrentShieldSlot() {
		int currentShieldSlot = 0;
		for (int i = 0; i < inventory.size(); i++) {
			if (inventory.get(i) == currentShield) {
				currentShieldSlot = i;
			}
		}
		return currentShieldSlot;
	}

	public void getImage() {
		up1 = setup("/player/boy_up_1", gp.tileSize, gp.tileSize);
		up2 = setup("/player/boy_up_2", gp.tileSize, gp.tileSize);
		down1 = setup("/player/boy_down_1", gp.tileSize, gp.tileSize);
		down2 = setup("/player/boy_down_2", gp.tileSize, gp.tileSize);
		left1 = setup("/player/boy_left_1", gp.tileSize, gp.tileSize);
		left2 = setup("/player/boy_left_2", gp.tileSize, gp.tileSize);
		right1 = setup("/player/boy_right_1", gp.tileSize, gp.tileSize);
		right2 = setup("/player/boy_right_2", gp.tileSize, gp.tileSize);
	}

	public void getSleepingImage(BufferedImage image) {
		up1 = image;
		up2 = image;
		down1 = image;
		down2 = image;
		left1 = image;
		left2 = image;
		right1 = image;
		right2 = image;
	}

	public void getAttackImage() {
		if (currentWeapon instanceof OBJ_Sword_Normal) {
			attackUp1 = setup("/player/boy_attack_up_1", gp.tileSize, gp.tileSize * 2);
			attackUp2 = setup("/player/boy_attack_up_2", gp.tileSize, gp.tileSize * 2);
			attackDown1 = setup("/player/boy_attack_down_1", gp.tileSize, gp.tileSize * 2);
			attackDown2 = setup("/player/boy_attack_down_2", gp.tileSize, gp.tileSize * 2);
			attackLeft1 = setup("/player/boy_attack_left_1", gp.tileSize * 2, gp.tileSize);
			attackLeft2 = setup("/player/boy_attack_left_2", gp.tileSize * 2, gp.tileSize);
			attackRight1 = setup("/player/boy_attack_right_1", gp.tileSize * 2, gp.tileSize);
			attackRight2 = setup("/player/boy_attack_right_2", gp.tileSize * 2, gp.tileSize);
		} else if (currentWeapon instanceof OBJ_Axe) {
			attackUp1 = setup("/player/boy_axe_up_1", gp.tileSize, gp.tileSize * 2);
			attackUp2 = setup("/player/boy_axe_up_2", gp.tileSize, gp.tileSize * 2);
			attackDown1 = setup("/player/boy_axe_down_1", gp.tileSize, gp.tileSize * 2);
			attackDown2 = setup("/player/boy_axe_down_2", gp.tileSize, gp.tileSize * 2);
			attackLeft1 = setup("/player/boy_axe_left_1", gp.tileSize * 2, gp.tileSize);
			attackLeft2 = setup("/player/boy_axe_left_2", gp.tileSize * 2, gp.tileSize);
			attackRight1 = setup("/player/boy_axe_right_1", gp.tileSize * 2, gp.tileSize);
			attackRight2 = setup("/player/boy_axe_right_2", gp.tileSize * 2, gp.tileSize);
		} else if (currentWeapon instanceof OBJ_Pickaxe) {
			attackUp1 = setup("/player/boy_pick_up_1", gp.tileSize, gp.tileSize * 2);
			attackUp2 = setup("/player/boy_pick_up_2", gp.tileSize, gp.tileSize * 2);
			attackDown1 = setup("/player/boy_pick_down_1", gp.tileSize, gp.tileSize * 2);
			attackDown2 = setup("/player/boy_pick_down_2", gp.tileSize, gp.tileSize * 2);
			attackLeft1 = setup("/player/boy_pick_left_1", gp.tileSize * 2, gp.tileSize);
			attackLeft2 = setup("/player/boy_pick_left_2", gp.tileSize * 2, gp.tileSize);
			attackRight1 = setup("/player/boy_pick_right_1", gp.tileSize * 2, gp.tileSize);
			attackRight2 = setup("/player/boy_pick_right_2", gp.tileSize * 2, gp.tileSize);
		}
	}

	public void getGuardImage() {
		guardUp = setup("/player/boy_guard_up", gp.tileSize, gp.tileSize);
		guardDown = setup("/player/boy_guard_down", gp.tileSize, gp.tileSize);
		guardLeft = setup("/player/boy_guard_left", gp.tileSize, gp.tileSize);
		guardRight = setup("/player/boy_guard_right", gp.tileSize, gp.tileSize);
	}

	public void update() {
		if (knockback) {
			collisionOn = false;
			gp.cChecker.checkTile(this);
			gp.cChecker.checkObject(this, true);
			gp.cChecker.checkLivingEntity(this, gp.npc);
			gp.cChecker.checkLivingEntity(this, gp.monster);
			gp.cChecker.checkLivingEntity(this, gp.iTile);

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
		} else if (keyH.spacePressed) {
			guarding = true;
			guardCounter++;
		} else if (keyH.upPressed == true || keyH.downPressed == true || keyH.leftPressed == true
				|| keyH.rightPressed == true || keyH.enterPressed == true) {
			if (keyH.upPressed == true) {
				direction = "up";
			} else if (keyH.downPressed == true) {
				direction = "down";
			} else if (keyH.leftPressed == true) {
				direction = "left";
			} else if (keyH.rightPressed == true) {
				direction = "right";
			}

			// CHECK TILE COLLISION
			collisionOn = false;
			gp.cChecker.checkTile(this);

			// CHECK OBJECT COLLISION
			int objIndex = gp.cChecker.checkObject(this, true);
			pickUpObject(objIndex);

			// CHECK NPC COLLISION
			int npcIndex = gp.cChecker.checkLivingEntity(this, gp.npc);
			interactNPC(npcIndex);

			// CHECK MONSTER COLLISION
			int monsterIndex = gp.cChecker.checkLivingEntity(this, gp.monster);
			contactMonster(monsterIndex);

			// CHECK INTERACTIVE TILE COLLISION
			gp.cChecker.checkLivingEntity(this, gp.iTile);

			// CHECK EVENT
			gp.eHandler.checkEvent();

			// IF COLLISION IS FALSE, PLAYER CAN MOVE
			if (!collisionOn && !gp.keyH.enterPressed) {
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

			if (gp.keyH.enterPressed && !attackCanceled) {
				gp.playSE(7);
				attacking = true;
				spriteCounter = 0;
			}

			gp.keyH.enterPressed = false;
			attackCanceled = false;
			guarding = false;
			guardCounter = 0;

			spriteCounter++;
			if (spriteCounter > 10) {
				spriteNum = spriteNum == 1 ? 2 : 1;
				spriteCounter = 0;
			}
		}

		if (gp.keyH.shotKeyPressed && !projectile.alive && shotAvailableCounter == 30
				&& projectile.haveResource(this)) {
			projectile = new PRJ_Fireball(gp);
			projectile.set(worldX, worldY, direction, true, this);
			projectile.subtractResource(this);
			for (int i = 0; i < gp.projectile[1].length; i++) {
				if (gp.projectile[gp.currentMap][i] == null) {
					gp.projectile[gp.currentMap][i] = projectile;
					break;
				}
			}
			shotAvailableCounter = 0;
			gp.playSE(10);
		}

		// This needs to be outside of key if statement!
		if (invincible) {
			invincibleCounter++;
			if (invincibleCounter > 60) {
				invincible = false;
				transparent = false;
				invincibleCounter = 0;
			}
		}

		if (shotAvailableCounter < 30) {
			shotAvailableCounter++;
		}
		if (life > maxLife) {
			life = maxLife;
		}
		if (!keyH.godModeOn) {
			if (life <= 0) {
				gp.gameState = GameState.GAME_OVER;
				gp.ui.commandNum = -1;
				gp.stopMusic();
				gp.playSE(12);
			}
		}

		if (mana > maxMana) {
			mana = maxMana;
		}
	}

	
	public void pickUpObject(int i) {
		if (i != -1) {

			// PICK UP ONLY ITEMS
			if (gp.obj[gp.currentMap][i].type == Type.PICK_UP_ONLY) {
				gp.obj[gp.currentMap][i].use(this);
				gp.obj[gp.currentMap][i] = null;
			}

			// OBSTACLE
			else if (gp.obj[gp.currentMap][i].type == Type.OBSTACLE) {
				if (keyH.enterPressed) {
					attackCanceled = true;
					gp.obj[gp.currentMap][i].interact();
				}
			}

			// INVENTORY ITEMS
			else {
				String text;
				if (canObtainItem(gp.obj[gp.currentMap][i])) {
					gp.playSE(1);
					text = "Got a " + gp.obj[gp.currentMap][i].name + "!";
					gp.obj[gp.currentMap][i] = null;
				} else {
					text = "You cannot carry anymore!";
				}
				gp.ui.addMessage(text);
			}
		}
	}

	public void interactNPC(int i) {
		if (i != -1) {
			if (gp.keyH.enterPressed) {
				attackCanceled = true;
				gp.npc[gp.currentMap][i].speak();
			}
			gp.npc[gp.currentMap][i].move(direction);
		}
	}

	public void contactMonster(int i) {
		if (i != -1) {
			if (!invincible && !gp.monster[gp.currentMap][i].dying) {
				gp.playSE(6);

				int damage = gp.monster[gp.currentMap][i].attack - defense;
				if (damage < 1) {
					damage = 1;
				}
				life -= damage;
				invincible = true;
				transparent = true;
			}
		}
	}

	public void damageMonster(int i, LivingEntity attacker, int attack, int knockbackPower) {
		if (i != -1) {
			if (!gp.monster[gp.currentMap][i].invincible) {
				gp.playSE(5);
				if (knockbackPower > 0) {
					setKnockback(gp.monster[gp.currentMap][i], attacker, knockbackPower);
				}

				if (gp.monster[gp.currentMap][i].offBalance) {
					attack *= 5;
				}

				int damage = attack - gp.monster[gp.currentMap][i].defense;
				if (damage < 0) {
					damage = 0;
				}

				gp.monster[gp.currentMap][i].life -= damage;
				gp.ui.addMessage(damage + " damage!");

				gp.monster[gp.currentMap][i].invincible = true;
				gp.monster[gp.currentMap][i].damageReaction();
				if (gp.monster[gp.currentMap][i].life <= 0) {
					gp.monster[gp.currentMap][i].dying = true;
					gp.ui.addMessage("Killed the " + gp.monster[gp.currentMap][i].name + "!");
					gp.ui.addMessage("Exp + " + gp.monster[gp.currentMap][i].exp);
					exp += gp.monster[gp.currentMap][i].exp;
					checkLevelUp();
				}
			}
		}
	}

	private void checkLevelUp() {
		while (exp >= nextLevelExp) {
			level++;
			exp -= nextLevelExp;
			nextLevelExp *= 1.5;
			maxLife += 2;
			maxMana += 1;
			life = maxLife;
			mana = maxMana;
			strength++;
			dexterity++;
			attack = getAttack();
			defense = getDefense();

			gp.playSE(8);
			gp.gameState = GameState.DIALOGUE;
			setDialogue();
			startDialogue(this, 0);
		}
	}

	public void damageInteractiveTile(int i) {
		if (i != -1 && gp.iTile[gp.currentMap][i].destructible && gp.iTile[gp.currentMap][i].isCorrectItem(this)
				&& !gp.iTile[gp.currentMap][i].invincible) {
			gp.iTile[gp.currentMap][i].playSE();
			gp.iTile[gp.currentMap][i].life--;
			gp.iTile[gp.currentMap][i].invincible = true;

			generateParticle(gp.iTile[gp.currentMap][i], gp.iTile[gp.currentMap][i]);

			if (gp.iTile[gp.currentMap][i].life == 0) {
//				gp.iTile[gp.currentMap][i].checkDrop();
				gp.iTile[gp.currentMap][i] = gp.iTile[gp.currentMap][i].getDestroyedForm();
			}
		}
	}

	public void damageProjectile(int i) {
		if (i != -1) {
			PRJ projectile = gp.projectile[gp.currentMap][i];
			projectile.alive = false;
			generateParticle(projectile, projectile);
		}
	}

	public void selectItem() {
		int itemIndex = gp.ui.getItemIndexOnSlot(gp.ui.playerSlotCol, gp.ui.playerSlotRow);
		if (itemIndex < inventory.size()) {
			OBJ selectedItem = inventory.get(itemIndex);
			if (selectedItem.type == Type.SWORD || selectedItem.type == Type.AXE || selectedItem.type == Type.PICKAXE) {
				currentWeapon = inventory.get(itemIndex);
				attack = getAttack();
				getAttackImage();
			} else if (selectedItem.type == Type.SHIELD) {
				currentShield = inventory.get(itemIndex);
				defense = getDefense();
			} else if (selectedItem.type == Type.LIGHT) {
				currentLight = currentLight == selectedItem ? null : selectedItem;
				lightUpdated = true;
			} else if (selectedItem.type == Type.CONSUMABLE) {
				if (selectedItem.use(this)) {
					if (selectedItem.amount > 1) {
						selectedItem.amount--;
					} else {
						inventory.remove(itemIndex);
					}
				}
			}
		}
	}

	public int searchItemInInventory(String itemName) {
		int itemIndex = -1;

		for (int i = 0; i < inventory.size(); i++) {
			if (inventory.get(i).name.equals(itemName)) {
				itemIndex = i;
				break;
			}
		}
		return itemIndex;
	}

	public boolean canObtainItem(Entity item) {

		boolean canObtain = false;

		OBJ newItem = gp.eGenerator.getObject(item.name);

		// CHECK IF STACKABLE
		if (newItem.stackable == true) {

			int index = searchItemInInventory(newItem.name);

			if (index != -1) {
				inventory.get(index).amount++;
				canObtain = true;
			} else { // New item so need to check vacancy
				if (inventory.size() != maxInventorySize) {
					inventory.add(newItem);
					canObtain = true;
				}
			}
		} else { // NOT STACKABLE so check vacancy
			if (inventory.size() != maxInventorySize) {
				inventory.add(newItem);
				canObtain = true;
			}
		}

		return canObtain;
	}

	public void draw(Graphics2D g2) {
		BufferedImage image = null;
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
				tempScreenY -= gp.tileSize;
				if (spriteNum == 1)
					image = attackUp1;
				if (spriteNum == 2)
					image = attackUp2;
			}
			if (guarding) {
				image = guardUp;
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
			if (guarding) {
				image = guardDown;
			}
			break;
		case "left":
			if (!attacking) {
				if (spriteNum == 1)
					image = left1;
				if (spriteNum == 2)
					image = left2;
			} else {
				tempScreenX -= gp.tileSize;
				if (spriteNum == 1)
					image = attackLeft1;
				if (spriteNum == 2)
					image = attackLeft2;
			}
			if (guarding) {
				image = guardLeft;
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
			if (guarding) {
				image = guardRight;
			}
			break;
		}

		if (transparent) {
			g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.4F));
		}
		if (drawing)
			g2.drawImage(image, tempScreenX, tempScreenY, null);
		// Reset alpha
		g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1F));

		// DEBUG
//		g2.setFont(new Font("Arial", Font.PLAIN, 26));
//		g2.setColor(Color.WHITE);
//		g2.drawString("Invincible: " + invincibleCounter, 10, 400);
	}
}
