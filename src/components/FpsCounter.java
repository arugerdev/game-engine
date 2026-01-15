package components;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;

import core.Window;

public class FpsCounter extends GameObject {
	private int fps;
	private long lastUpdateTime;
	private int frameCount;
	private final Font font;
	private int x = 10;
	private int y = 30;
	private Color color = Color.GREEN;

	public FpsCounter() {
		this.setName("Fps Counter");
		this.font = new Font("Monospaced", Font.BOLD, 14);
		this.lastUpdateTime = System.nanoTime();
	}

	@Override
	public void update(double deltaTime) {

		int screenWidth = Window.Instance.getWidth();
		setPosition(screenWidth - 100, 30);

		frameCount++;
		long currentTime = System.nanoTime();

		if (currentTime - lastUpdateTime >= 1_000_000_000L) {
			fps = frameCount;
			frameCount = 0;
			lastUpdateTime = currentTime;
		}
	}

	@Override
	public void render(Graphics2D g2d) {
		Color originalColor = g2d.getColor();
		Font originalFont = g2d.getFont();

		g2d.setFont(font);
		g2d.setColor(color);

		String fpsText = String.format("FPS: %d", fps);

		FontMetrics metrics = g2d.getFontMetrics();
		int textWidth = metrics.stringWidth(fpsText);
		int textHeight = metrics.getHeight();

		g2d.setColor(new Color(0, 0, 0, 128)); // Negro semitransparente
		g2d.fillRect(x - 2, y - textHeight + 4, textWidth + 4, textHeight);

		g2d.setColor(color);
		g2d.drawString(fpsText, x, y);

		g2d.setColor(originalColor);
		g2d.setFont(originalFont);
	}

	public void setPosition(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public void setColor(Color color) {
		this.color = color;
	}

	public int getFps() {
		return fps;
	}

}