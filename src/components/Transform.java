package components;

import utils.GMath.Vector2;
import utils.GMath.Vector3;

public abstract class Transform extends Component {
	public Transform transform = this;
	public Vector3 scale = Vector3.one;
	public Vector3 position = Vector3.zero;
	public double rotation = 0;

	public Transform() {
	}

	public Transform(Vector3 position, Vector3 scale, double rotation) {
		this.position = position;
		this.scale = scale;
		this.rotation = rotation;
	}

	public Transform(Vector2 position, Vector2 scale, double rotation) {
		this.position = new Vector3(position.x, position.y, 0);
		this.scale = new Vector3(scale.x, scale.y, 1);
		this.rotation = rotation;
	}

	public Transform getTransform() {
		return this;
	}

	public void translate(Vector3 amount) {
		this.position = Vector3.add(this.position, amount);
	}

	public void translate(Vector2 amount) {
		this.position = Vector3.add(this.position, new Vector3(amount.x, amount.y, 0));
	}

	public void translate(float x, float y) {
		this.position = Vector3.add(this.position, new Vector3(x, y, 0));
	}

	public void translate(float x, float y, float z) {
		this.position = Vector3.add(this.position, new Vector3(x, y, z));
	}

	public void rotate(double degrees) {
		this.rotation += degrees;
		this.rotation %= 360;
	}

	public void setRotation(double degrees) {
		this.rotation = degrees % 360;
	}

	public void scale(Vector3 amount) {
		this.scale = Vector3.multiply(this.scale, amount);
	}

	public void scale(Vector2 amount) {
		this.scale = Vector3.multiply(this.scale, new Vector3(amount.x, amount.y, 1));
	}

	public void scale(float amount) {
		this.scale = Vector3.multiply(this.scale, amount);
	}

	public void setScale(Vector3 scale) {
		this.scale = scale;
	}

	public void setScale(Vector2 scale) {
		this.scale = new Vector3(scale.x, scale.y, 1);
	}

	public void setScale(float x, float y) {
		this.scale = new Vector3(x, y, 1);
	}

	public void setPosition(Vector3 position) {
		this.position = position;
	}

	public void setPosition(Vector2 position) {
		this.position = new Vector3(position.x, position.y, 0);
	}

	public void setPosition(float x, float y) {
		this.position = new Vector3(x, y, 0);
	}

	public Vector2 getPosition2D() {
		return new Vector2(position.x, position.y);
	}

	public float getRotationRadians() {
		return (float) Math.toRadians(rotation);
	}

	@Override
	public String toString() {
		return String.format("Transform[pos=(%.1f, %.1f, %.1f), scale=(%.1f, %.1f, %.1f), rot=%.1f°]", position.x,
				position.y, position.z, scale.x, scale.y, scale.z, rotation);
	}

}