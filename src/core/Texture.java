package core;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;

public class Texture {
	private BufferedImage image;
	private String path;
	public int width, height;

	private static Map<String, Texture> textureCache = new HashMap<>();

	private Texture(BufferedImage image, String path) {
		this.image = image;
		this.path = path;
		this.width = image.getWidth();
		this.height = image.getHeight();
	}

	public static Texture load(String path) {
		if (textureCache.containsKey(path)) {
			return textureCache.get(path);
		}

		try {
			File file = new File(path);
			if (!file.exists()) {
				BufferedImage img = ImageIO.read(Texture.class.getResourceAsStream(path));
				if (img == null) {
					System.err.println("No se pudo cargar la textura: " + path);
					return null;
				}
				Texture texture = new Texture(img, path);
				textureCache.put(path, texture);
				return texture;
			}

			BufferedImage img = ImageIO.read(file);
			if (img == null) {
				System.err.println("No se pudo cargar la textura: " + path);
				return null;
			}

			Texture texture = new Texture(img, path);
			textureCache.put(path, texture);
			System.out.println("Textura cargada: " + path + " (" + texture.width + "x" + texture.height + ")");
			return texture;

		} catch (IOException e) {
			System.err.println("Error al cargar textura: " + path);
			e.printStackTrace();
			return null;
		}
	}

	public static Texture createSolidColor(int width, int height, java.awt.Color color) {
		BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
		java.awt.Graphics2D g2d = img.createGraphics();
		g2d.setColor(color);
		g2d.fillRect(0, 0, width, height);
		g2d.dispose();

		return new Texture(img, "generated_solid_" + color.getRGB());
	}

	public static Texture createCheckerboard(int width, int height, int tileSize, java.awt.Color color1,
			java.awt.Color color2) {
		BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
		java.awt.Graphics2D g2d = img.createGraphics();

		for (int y = 0; y < height; y += tileSize) {
			for (int x = 0; x < width; x += tileSize) {
				boolean isEven = ((x / tileSize) + (y / tileSize)) % 2 == 0;
				g2d.setColor(isEven ? color1 : color2);
				g2d.fillRect(x, y, tileSize, tileSize);
			}
		}

		g2d.dispose();
		return new Texture(img, "generated_checkerboard");
	}

	public BufferedImage getImage() {
		return image;
	}

	public String getPath() {
		return path;
	}

	public void dispose() {
		if (image != null) {
			image.flush();
			image = null;
		}
		textureCache.remove(path);
	}

	public static void clearCache() {
		for (Texture texture : textureCache.values()) {
			texture.dispose();
		}
		textureCache.clear();
	}

	public Texture getSubTexture(int x, int y, int width, int height) {
		if (x + width > this.width || y + height > this.height) {
			System.err.println("Subtextura fuera de los límites");
			return null;
		}

		BufferedImage subImage = image.getSubimage(x, y, width, height);
		return new Texture(subImage, path + "_sub_" + x + "_" + y);
	}
}