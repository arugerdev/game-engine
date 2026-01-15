package core;

import java.awt.Graphics2D;

public abstract class Entity {
	protected boolean active = true;

	public abstract void update(double deltaTime);

	public abstract void render(Graphics2D g2d);

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}
}