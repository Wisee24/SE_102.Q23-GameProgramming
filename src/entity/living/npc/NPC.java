package entity.living.npc;

import entity.living.LivingEntity;
import entity.tile_interactive.InteractiveTile;
import main.GamePanel;

public class NPC extends LivingEntity {
	protected InteractiveTile linkedEntity;

	public NPC(GamePanel gp) {
		super(gp);
	}
	
	public void move(String direction) {
	}

	public void speak() {
	}

	public void facePlayer() {
		switch (gp.player.direction) {
		case "up":
			direction = "down";
			break;
		case "down":
			direction = "up";
			break;
		case "left":
			direction = "right";
			break;
		case "right":
			direction = "left";
			break;
		}
	}
}
