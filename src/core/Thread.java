package core;

public class Thread implements Runnable {
	private static final int TARGET_FPS = 60;
	private static final long NANOS_PER_SECOND = 1_000_000_000L;

	private final java.lang.Thread gameThread;
	private volatile boolean running = false;

	private int fps = 0;
	private int frameCount = 0;
	private long lastFpsTime = 0;

	private double deltaTime = 0;

	public Thread() {
		this.gameThread = new java.lang.Thread(this, "Game-Thread");
	}

	public void start() {
		if (running)
			return;

		running = true;
		gameThread.start();
	}

	public void stop() {
		running = false;
		try {
			gameThread.join();

			gameThread.setUncaughtExceptionHandler((thread, throwable) -> {
				System.err.println("Error en game thread: " + throwable.getMessage());
				throwable.printStackTrace();
			});

		} catch (InterruptedException e) {
			java.lang.Thread.currentThread().interrupt();
		}
	}

	@Override
	public void run() {
		long lastTime = System.nanoTime();
		double nsPerFrame = NANOS_PER_SECOND / (double) TARGET_FPS;
		double delta = 0;

		lastFpsTime = System.nanoTime();

		while (running) {
			long now = System.nanoTime();
			delta += (now - lastTime) / nsPerFrame;
			lastTime = now;

			updateFpsStats(now);

			while (delta >= 1) {
				update();
				delta--;
			}

			render();

			try {
				java.lang.Thread.sleep(1);
			} catch (InterruptedException e) {
				java.lang.Thread.currentThread().interrupt();
				running = false;
			}
		}
	}

	private void update() {

		deltaTime = 1.0 / TARGET_FPS;

		Window.Instance.updateGameEntities((float) deltaTime);
	}

	private void render() {
		Window.Instance.repaint();
	}

	public double getDeltaTime() {
		return deltaTime;
	}

	private void updateFpsStats(long currentTime) {
		frameCount++;

		if (currentTime - lastFpsTime >= NANOS_PER_SECOND) {
			fps = frameCount;
			frameCount = 0;
			lastFpsTime = currentTime;

		}
	}

	public int getFps() {
		return fps;
	}
}