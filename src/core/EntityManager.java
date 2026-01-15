package core;

import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import components.GameObject;

public class EntityManager {
	private static EntityManager instance;
	private final List<GameObject> gameObjects = new ArrayList<>();
	private final List<GameObject> gameObjectsToAdd = new ArrayList<>();
	private final List<GameObject> gameObjectsToRemove = new ArrayList<>();

	private EntityManager() {
	}

	public static EntityManager getInstance() {
		if (instance == null) {
			instance = new EntityManager();
		}
		return instance;
	}

	public void addGameObject(GameObject gameObject) {
		gameObjectsToAdd.add(gameObject);
	}

	public void removeGameObject(GameObject gameObject) {
		gameObjectsToRemove.add(gameObject);
	}

	public void updateAll(double deltaTime) {
		if (!gameObjectsToAdd.isEmpty()) {
			gameObjects.addAll(gameObjectsToAdd);
			gameObjectsToAdd.clear();
		}

		if (!gameObjectsToRemove.isEmpty()) {
			gameObjects.removeAll(gameObjectsToRemove);
			gameObjectsToRemove.clear();
		}

		for (GameObject gameObject : gameObjects) {
			if (gameObject.isActive()) {
				gameObject.update(deltaTime);
			}
		}

	}

	public void renderAll(Graphics2D g2d) {
		for (GameObject gameObject : gameObjects) {
			if (gameObject.isActive()) {
				gameObject.render(g2d);
			}
		}
	}

	public List<GameObject> findGameObjectsByName(String name) {
		List<GameObject> result = new ArrayList<>();
		for (GameObject gameObject : gameObjects) {
			if (gameObject.getName().equals(name)) {
				result.add(gameObject);
			}
		}
		return result;
	}

	public GameObject findGameObjectByName(String name) {
		for (GameObject gameObject : gameObjects) {
			if (gameObject.getName().equals(name)) {
				return gameObject;
			}
		}
		return null;
	}

	public void clearAll() {
		gameObjects.clear();
		gameObjectsToAdd.clear();
		gameObjectsToRemove.clear();
	}

	public int getGameObjectCount() {
		return gameObjects.size();
	}
}