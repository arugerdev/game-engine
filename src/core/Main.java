package core;

import java.awt.Color;

import javax.swing.SwingUtilities;

import components.FpsCounter;
import components.GameObject;
import components.SpriteRenderer;

public class Main {
	private Thread gameThread;
	private Window window;

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			new Main().start();
		});
	}

	private void start() {
		window = new Window(Config.WIDTH, Config.HEIGHT, Config.TITLE);
		gameThread = new Thread();

		createGround();

		GameObject player = createPlayer();
		window.getEntityManager().addGameObject(player);

		FpsCounter fpsCounter = new FpsCounter();

		int screenWidth = window.getWidth();
		fpsCounter.setPosition(screenWidth - 100, 30);
		fpsCounter.setColor(Color.YELLOW);

		window.getEntityManager().addGameObject(fpsCounter);

		gameThread.start();

		Runtime.getRuntime().addShutdownHook(new java.lang.Thread(() -> {
			if (gameThread != null) {
				gameThread.stop();
			}
		}));
	}

	private void createGround() {

		GameObject ground = new GameObject("Ground");
		ground.setPosition(Config.WIDTH / 2, 1200);
		ground.setScale(Config.WIDTH + 200, 5);

		SpriteRenderer groundSprite = ground.addComponent(SpriteRenderer.class);
		groundSprite.setTexture(Texture.createSolidColor((int) (Config.WIDTH + 200), 100, new Color(34, 139, 34)

		));
		groundSprite.setPivot(0.5f, 0.5f);

		window.getEntityManager().addGameObject(ground);
		System.out.println("Suelo creado en posición: " + ground.getTransform().getPosition2D());
	}

	private GameObject createPlayer() {
		GameObject player = new GameObject("Player");
		player.setPosition(Config.WIDTH / 2, 900);
		player.setScale(5, 5);

		SpriteRenderer spriteRenderer = player.addComponent(SpriteRenderer.class);
		Texture playerTexture = Texture.load("assets/player.png");

		if (playerTexture == null) {

			playerTexture = Texture.createSolidColor(32, 32, Color.RED);
			System.out.println("Textura player.png no encontrada, usando color sólido");
		}

		spriteRenderer.setTexture(playerTexture);
		spriteRenderer.setPivot(0.5f, 0.5f);
		spriteRenderer.setTint(Color.WHITE);

		System.out.println("Jugador creado en posición: " + player.getTransform().getPosition2D());
		System.out.println("Escala del jugador: " + player.getTransform().scale);

		return player;
	}
}