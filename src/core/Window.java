package core;

import java.awt.*;
import javax.swing.*;

public class Window extends JFrame {
	private static final long serialVersionUID = 6276705443864597581L;

	public static Window Instance;

	private final int width;
	private final int height;
	private final String title;

	private final EntityManager entityManager = EntityManager.getInstance();
	private JPanel mainPanel;

	public Window(int width, int height, String title) {
		this.width = width;
		this.height = height;
		this.title = title;

		initWindow();
		initComponents();

		Instance = this;
	}

	private void initWindow() {
		setTitle(title);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(width, height);
		setLocationRelativeTo(null);
		setResizable(true);
	}

	private void initComponents() {
		mainPanel = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);

				Graphics2D g2d = (Graphics2D) g;

				g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
						RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);

				entityManager.renderAll(g2d);
			}
		};

		mainPanel.setPreferredSize(new Dimension(width, height));
		mainPanel.setBackground(Color.BLACK);
		mainPanel.setDoubleBuffered(true);

		add(mainPanel);
		pack();

		setVisible(true);
	}

	public JPanel getMainPanel() {
		return mainPanel;
	}

	public EntityManager getEntityManager() {
		return entityManager;
	}

	public void updateGameEntities(float deltaTime) {
		entityManager.updateAll(deltaTime);
	}

	public int getWidth() {
		return mainPanel.getWidth();
	}

	public int getHeight() {
		return mainPanel.getHeight();
	}

	@Override
	public String toString() {
		return String.format("Window[title=%s, width=%d, height=%d]", title, width, height);
	}
}