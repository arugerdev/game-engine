package components;

import core.Entity;

public abstract class Component extends Entity {

	protected GameObject gameObject;
	protected boolean enabled = true;

	public void setGameObject(GameObject gameObject) {
		this.gameObject = gameObject;
		onAttach();
	}

	public GameObject getGameObject() {
		return gameObject;
	}

	public Transform getTransform() {
		return gameObject != null ? gameObject.getTransform() : null;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public boolean isEnabled() {
		return enabled && gameObject != null && gameObject.isActive();
	}

	public void onAttach() {
	}

	public void onDetach() {
	}

	public void update(float deltaTime) {
	}

	public void start() {
	}
}