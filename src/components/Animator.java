package components;

import java.awt.Graphics2D;
import java.util.List;

public class Animator extends Component {
	@SuppressWarnings("unused")
	private List<Animation> animations;
	private Animation currentAnimation;
	private float frameTimer;

	public void update(float deltaTime) {
		frameTimer += deltaTime;
		if (frameTimer >= currentAnimation.frameDuration) {
			currentAnimation.nextFrame();
			frameTimer = 0;
		}
	}

	@Override
	public void update(double deltaTime) {

	}

	@Override
	public void render(Graphics2D g2d) {

	}
}