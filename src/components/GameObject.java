package components;

import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import core.Renderable;
import utils.GMath.*;

public class GameObject extends Transform {
	private String name = "GameObject";
	private List<Component> components = new ArrayList<>();
	private boolean active = true;

	private GameObject parent = null;
	private List<GameObject> children = new ArrayList<>();

	public GameObject() {
		super();
	}

	public GameObject(String name) {
		super();
		this.name = name;
	}

	public GameObject(String name, Vector2 position) {
		super(position, Vector2.one, 0);
		this.name = name;
	}

	public <T extends Component> T addComponent(Class<T> componentType) {
		try {
			T component = componentType.getDeclaredConstructor().newInstance();
			component.setGameObject(this);
			components.add(component);

			component.onAttach();

			return component;
		} catch (Exception e) {
			System.err.println("Error al añadir componente: " + e.getMessage());
			e.printStackTrace();
			return null;
		}
	}

	public <T extends Component> T addComponent(T component) {
		component.setGameObject(this);
		components.add(component);

		component.onAttach();

		return component;
	}

	public <T extends Component> T getComponent(Class<T> componentType) {
		for (Component component : components) {
			if (componentType.isInstance(component)) {
				return componentType.cast(component);
			}
		}
		return null;
	}

	public <T extends Component> List<T> getComponents(Class<T> componentType) {
		List<T> result = new ArrayList<>();
		for (Component component : components) {
			if (componentType.isInstance(component)) {
				result.add(componentType.cast(component));
			}
		}
		return result;
	}

	public void removeComponent(Component component) {
		components.remove(component);
		component.onDetach();
	}

	@Override
	public void update(double deltaTime) {
		if (!active)
			return;

		for (Component component : components) {
			if (component.isEnabled()) {
				component.update(deltaTime);
			}
		}

		for (GameObject child : children) {
			child.update(deltaTime);
		}
	}

	@Override
	public void render(Graphics2D g) {
		if (!active)
			return;

		for (Component component : components) {
			if (component.isEnabled() && component instanceof Renderable) {
				((Renderable) component).render(g);
			}
		}

		for (GameObject child : children) {
			child.render(g);
		}
	}

	public void addChild(GameObject child) {
		if (child.parent != null) {
			child.parent.removeChild(child);
		}
		children.add(child);
		child.parent = this;
	}

	public void removeChild(GameObject child) {
		children.remove(child);
		child.parent = null;
	}

	public List<GameObject> getChildren() {
		return new ArrayList<>(children);
	}

	public GameObject getParent() {
		return parent;
	}

	public Vector3 getWorldPosition() {
		if (parent == null) {
			return position;
		}

		Vector3 parentWorldPos = parent.getWorldPosition();
		float parentRot = parent.getRotationRadians();

		float cos = (float) Math.cos(parentRot);
		float sin = (float) Math.sin(parentRot);

		float rotatedX = position.x * cos - position.y * sin;
		float rotatedY = position.x * sin + position.y * cos;

		return Vector3.add(parentWorldPos, new Vector3(rotatedX, rotatedY, position.z));
	}

	public double getWorldRotation() {
		if (parent == null) {
			return rotation;
		}
		return parent.getWorldRotation() + rotation;
	}

	public Vector3 getWorldScale() {
		if (parent == null) {
			return scale;
		}
		return Vector3.multiply(parent.getWorldScale(), scale);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	@Override
	public String toString() {
		return String.format("GameObject[name=%s, active=%s, components=%d, children=%d]", name, active,
				components.size(), children.size());
	}
}