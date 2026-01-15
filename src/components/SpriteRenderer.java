package components;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

import core.Renderable;
import core.Texture;
import utils.GMath;

public class SpriteRenderer extends Component implements Renderable {
	private Texture texture;
	private Color tint = Color.WHITE;
	private GMath.Vector2 pivot = new GMath.Vector2(0.5f, 0.5f);
	private boolean flipX = false;
	private boolean flipY = false;

	private java.awt.Rectangle sourceRect = null;
	private int currentFrame = 0;
	private int frameWidth = 0;
	private int frameHeight = 0;
	private int columns = 1;

	@Override
	public void render(Graphics2D g) {
		if (texture == null || !isEnabled())
			return;

		AffineTransform oldTransform = g.getTransform();

		Transform transform = getTransform();
		if (transform == null)
			return;

		GMath.Vector3 worldPosition = gameObject.getWorldPosition();
		double worldRotation = gameObject.getWorldRotation();
		GMath.Vector3 worldScale = gameObject.getWorldScale();

		g.translate(worldPosition.x, worldPosition.y);
		g.rotate(Math.toRadians(worldRotation));
		g.scale(worldScale.x * (flipX ? -1 : 1), worldScale.y * (flipY ? -1 : 1));

		int renderWidth = texture.width;
		int renderHeight = texture.height;
		int srcX = 0;
		int srcY = 0;

		if (sourceRect != null) {
			renderWidth = sourceRect.width;
			renderHeight = sourceRect.height;
			srcX = sourceRect.x;
			srcY = sourceRect.y;
		} else if (frameWidth > 0 && frameHeight > 0 && columns > 0) {
			int row = currentFrame / columns;
			int col = currentFrame % columns;
			renderWidth = frameWidth;
			renderHeight = frameHeight;
			srcX = col * frameWidth;
			srcY = row * frameHeight;
		}

		float pivotX = renderWidth * pivot.x;
		float pivotY = renderHeight * pivot.y;

		if (!tint.equals(Color.WHITE)) {
			g.setColor(tint);
			g.fillRect((int) -pivotX, (int) -pivotY, renderWidth, renderHeight);
		}

		if (srcX == 0 && srcY == 0 && renderWidth == texture.width && renderHeight == texture.height) {
			g.drawImage(texture.getImage(), (int) -pivotX, (int) -pivotY, renderWidth, renderHeight, null);
		} else {
			g.drawImage(texture.getImage().getSubimage(srcX, srcY, renderWidth, renderHeight), (int) -pivotX,
					(int) -pivotY, renderWidth, renderHeight, null);
		}

		g.setTransform(oldTransform);
	}

	public void setTexture(Texture texture) {
		this.texture = texture;
		if (sourceRect == null && texture != null) {
			sourceRect = new java.awt.Rectangle(0, 0, texture.width, texture.height);
		}
	}

	public void setTexture(String path) {
		setTexture(Texture.load(path));
	}

	public void setTint(Color tint) {
		this.tint = tint;
	}

	public void setPivot(GMath.Vector2 pivot) {
		this.pivot = pivot;
	}

	public void setPivot(float x, float y) {
		this.pivot = new GMath.Vector2(x, y);
	}

	public void setFlipX(boolean flipX) {
		this.flipX = flipX;
	}

	public void setFlipY(boolean flipY) {
		this.flipY = flipY;
	}

	public void setSpriteSheet(int frameWidth, int frameHeight, int columns) {
		this.frameWidth = frameWidth;
		this.frameHeight = frameHeight;
		this.columns = columns;
		this.sourceRect = null;
	}

	public void setFrame(int frame) {
		if (texture == null)
			return;

		int totalFrames = (texture.width / frameWidth) * (texture.height / frameHeight);
		if (frame >= 0 && frame < totalFrames) {
			this.currentFrame = frame;
		}
	}

	public void nextFrame() {
		if (texture == null || frameWidth == 0)
			return;

		int totalFrames = (texture.width / frameWidth) * (texture.height / frameHeight);
		currentFrame = (currentFrame + 1) % totalFrames;
	}

	public void setSourceRect(int x, int y, int width, int height) {
		this.sourceRect = new java.awt.Rectangle(x, y, width, height);
		this.frameWidth = 0;
		this.frameHeight = 0;
		this.columns = 1;
	}

	public Texture getTexture() {
		return texture;
	}

	public Color getTint() {
		return tint;
	}

	public GMath.Vector2 getPivot() {
		return pivot;
	}

	public int getCurrentFrame() {
		return currentFrame;
	}

	@Override
	public void update(double deltaTime) {
		// TODO Auto-generated method stub

	}
}