package utils;

import java.util.Random;

public final class GMath {

	public static final float PI = (float) Math.PI;

	public static final float TWO_PI = PI * 2.0f;

	public static final float HALF_PI = PI * 0.5f;

	public static final float QUARTER_PI = PI * 0.25f;

	public static final float INV_PI = 1.0f / PI;

	public static final float INV_TWO_PI = 1.0f / TWO_PI;

	public static final float E = (float) Math.E;

	public static final float DEG_TO_RAD = PI / 180.0f;

	public static final float RAD_TO_DEG = 180.0f / PI;

	public static final float PHI = 1.618033988749894f;

	public static final float SQRT2 = (float) Math.sqrt(2.0);

	public static final float SQRT3 = (float) Math.sqrt(3.0);

	public static final float EPSILON = 1.1920928955078125e-07f;

	public static final float POSITIVE_INFINITY = Float.POSITIVE_INFINITY;

	public static final float NEGATIVE_INFINITY = Float.NEGATIVE_INFINITY;

	public static float degToRad(float degrees) {
		return degrees * DEG_TO_RAD;
	}

	public static float radToDeg(float radians) {
		return radians * RAD_TO_DEG;
	}

	public static float sin(float angle) {
		return (float) Math.sin(angle);
	}

	public static float cos(float angle) {
		return (float) Math.cos(angle);
	}

	public static float tan(float angle) {
		return (float) Math.tan(angle);
	}

	public static float asin(float value) {
		return (float) Math.asin(value);
	}

	public static float acos(float value) {
		return (float) Math.acos(value);
	}

	public static float atan(float value) {
		return (float) Math.atan(value);
	}

	public static float atan2(float y, float x) {
		return (float) Math.atan2(y, x);
	}

	public static float sqrt(float value) {
		return (float) Math.sqrt(value);
	}

	public static float abs(float value) {
		return Math.abs(value);
	}

	public static int abs(int value) {
		return Math.abs(value);
	}

	public static float sign(float value) {
		return value < 0 ? -1.0f : (value > 0 ? 1.0f : 0.0f);
	}

	public static float pow(float base, float exponent) {
		return (float) Math.pow(base, exponent);
	}

	public static float exp(float power) {
		return (float) Math.exp(power);
	}

	public static float log(float value) {
		return (float) Math.log(value);
	}

	public static float log10(float value) {
		return (float) Math.log10(value);
	}

	public static float log(float value, float base) {
		return (float) (Math.log(value) / Math.log(base));
	}

	public static float clamp(float value, float min, float max) {
		return value < min ? min : (value > max ? max : value);
	}

	public static float clamp01(float value) {
		return clamp(value, 0.0f, 1.0f);
	}

	public static int clamp(int value, int min, int max) {
		return value < min ? min : (value > max ? max : value);
	}

	public static float clampPositive(float value) {
		return value < 0 ? 0 : value;
	}

	public static float clampNegative(float value) {
		return value > 0 ? 0 : value;
	}

	public static float lerp(float a, float b, float t) {
		return a + (b - a) * clamp01(t);
	}

	public static float lerpUnclamped(float a, float b, float t) {
		return a + (b - a) * t;
	}

	public static float lerpAngle(float a, float b, float t) {
		float delta = repeat((b - a), 360.0f);
		if (delta > 180.0f)
			delta -= 360.0f;
		return a + delta * clamp01(t);
	}

	public static float smoothLerp(float a, float b, float t) {
		t = clamp01(t);
		t = t * t * (3.0f - 2.0f * t);
		return a + (b - a) * t;
	}

	public static float exponentialLerp(float a, float b, float t, float exponent) {
		t = clamp01(t);
		float expT = (float) Math.pow(t, exponent);
		return a + (b - a) * expT;
	}

	public static float map(float value, float fromMin, float fromMax, float toMin, float toMax) {
		float t = (value - fromMin) / (fromMax - fromMin);
		return lerpUnclamped(toMin, toMax, t);
	}

	public static float mapClamped(float value, float fromMin, float fromMax, float toMin, float toMax) {
		float t = (value - fromMin) / (fromMax - fromMin);
		t = clamp01(t);
		return lerpUnclamped(toMin, toMax, t);
	}

	public static float easeIn(float t, float power) {
		t = clamp01(t);
		return (float) Math.pow(t, power);
	}

	public static float easeOut(float t, float power) {
		t = clamp01(t);
		return 1.0f - (float) Math.pow(1.0f - t, power);
	}

	public static float easeInOut(float t, float power) {
		t = clamp01(t);
		if (t < 0.5f) {
			return 0.5f * (float) Math.pow(2.0f * t, power);
		} else {
			return 1.0f - 0.5f * (float) Math.pow(2.0f * (1.0f - t), power);
		}
	}

	public static float smoothstep(float t) {
		t = clamp01(t);
		return t * t * (3.0f - 2.0f * t);
	}

	public static float smootherstep(float t) {
		t = clamp01(t);
		return t * t * t * (t * (t * 6.0f - 15.0f) + 10.0f);
	}

	public static float bounceOut(float t) {
		t = clamp01(t);
		if (t < 4.0f / 11.0f) {
			return (121.0f * t * t) / 16.0f;
		} else if (t < 8.0f / 11.0f) {
			return (363.0f / 40.0f * t * t) - (99.0f / 10.0f * t) + 17.0f / 5.0f;
		} else if (t < 9.0f / 10.0f) {
			return (4356.0f / 361.0f * t * t) - (35442.0f / 1805.0f * t) + 16061.0f / 1805.0f;
		} else {
			return (54.0f / 5.0f * t * t) - (513.0f / 25.0f * t) + 268.0f / 25.0f;
		}
	}

	public static boolean approximately(float a, float b) {
		return abs(b - a) < max(0.000001f * max(abs(a), abs(b)), EPSILON * 8.0f);
	}

	public static boolean approximately(float a, float b, float tolerance) {
		return abs(b - a) <= tolerance;
	}

	public static boolean nearZero(float value) {
		return abs(value) < EPSILON;
	}

	public static float max(float a, float b) {
		return a > b ? a : b;
	}

	public static float max(float a, float b, float c) {
		return max(max(a, b), c);
	}

	public static float max(float[] values) {
		if (values == null || values.length == 0)
			return 0;
		float max = values[0];
		for (int i = 1; i < values.length; i++) {
			if (values[i] > max)
				max = values[i];
		}
		return max;
	}

	public static float min(float a, float b) {
		return a < b ? a : b;
	}

	public static float min(float a, float b, float c) {
		return min(min(a, b), c);
	}

	public static float min(float[] values) {
		if (values == null || values.length == 0)
			return 0;
		float min = values[0];
		for (int i = 1; i < values.length; i++) {
			if (values[i] < min)
				min = values[i];
		}
		return min;
	}

	public static float round(float value) {
		return (float) Math.round(value);
	}

	public static int roundToInt(float value) {
		return Math.round(value);
	}

	public static float floor(float value) {
		return (float) Math.floor(value);
	}

	public static int floorToInt(float value) {
		return (int) Math.floor(value);
	}

	public static float ceil(float value) {
		return (float) Math.ceil(value);
	}

	public static int ceilToInt(float value) {
		return (int) Math.ceil(value);
	}

	public static float trunc(float value) {
		return value < 0 ? (float) Math.ceil(value) : (float) Math.floor(value);
	}

	public static int truncToInt(float value) {
		return value < 0 ? (int) Math.ceil(value) : (int) Math.floor(value);
	}

	public static float roundToMultiple(float value, float multiple) {
		return round(value / multiple) * multiple;
	}

	public static float floorToMultiple(float value, float multiple) {
		return floor(value / multiple) * multiple;
	}

	public static float ceilToMultiple(float value, float multiple) {
		return ceil(value / multiple) * multiple;
	}

	public static float repeat(float t, float length) {
		return clamp(t - floor(t / length) * length, 0.0f, length);
	}

	public static float pingPong(float t, float length) {
		t = repeat(t, length * 2.0f);
		return length - abs(t - length);
	}

	public static float moveTowards(float current, float target, float maxDelta) {
		if (abs(target - current) <= maxDelta) {
			return target;
		}
		return current + sign(target - current) * maxDelta;
	}

	public static float moveTowardsAngle(float current, float target, float maxDelta) {
		float deltaAngle = deltaAngle(current, target);
		if (-maxDelta < deltaAngle && deltaAngle < maxDelta) {
			return target;
		}
		target = current + deltaAngle;
		return moveTowards(current, target, maxDelta);
	}

	public static float deltaAngle(float current, float target) {
		float delta = repeat((target - current), 360.0f);
		if (delta > 180.0f)
			delta -= 360.0f;
		return delta;
	}

	private static final Random random = new Random();
	private static final int[] permutation = new int[512];
	private static final float[] gradients1D = new float[256];
	private static final Vector2[] gradients2D = new Vector2[256];
	private static final Vector3[] gradients3D = new Vector3[256];

	static {
		initializeNoise();
	}

	private static void initializeNoise() {
		int[] p = new int[256];
		for (int i = 0; i < 256; i++) {
			p[i] = i;
		}

		for (int i = 255; i > 0; i--) {
			int n = random.nextInt(i + 1);
			int temp = p[i];
			p[i] = p[n];
			p[n] = temp;
		}

		for (int i = 0; i < 512; i++) {
			permutation[i] = p[i & 255];
		}

		for (int i = 0; i < 256; i++) {
			gradients1D[i] = (random.nextFloat() * 2.0f) - 1.0f;
		}

		for (int i = 0; i < 256; i++) {
			float angle = random.nextFloat() * TWO_PI;
			gradients2D[i] = new Vector2(cos(angle), sin(angle));
		}

		for (int i = 0; i < 256; i++) {
			float u = random.nextFloat() * 2.0f - 1.0f;
			float v = random.nextFloat() * 2.0f - 1.0f;
			float w = random.nextFloat() * 2.0f - 1.0f;

			float len = sqrt(u * u + v * v + w * w);
			if (len > 0) {
				u /= len;
				v /= len;
				w /= len;
			}

			gradients3D[i] = new Vector3(u, v, w);
		}
	}

	public static float perlinNoise(float x) {
		int xi = floorToInt(x) & 255;
		float xf = x - floor(x);

		float u = fade(xf);

		int a = permutation[xi];
		int b = permutation[xi + 1];

		float gradA = gradients1D[a] * xf;
		float gradB = gradients1D[b] * (xf - 1.0f);

		return lerp(gradA, gradB, u);
	}

	public static float perlinNoise(float x, float y) {
		int xi = floorToInt(x) & 255;
		int yi = floorToInt(y) & 255;

		float xf = x - floor(x);
		float yf = y - floor(y);

		float u = fade(xf);
		float v = fade(yf);

		int aa = permutation[permutation[xi] + yi];
		int ab = permutation[permutation[xi] + yi + 1];
		int ba = permutation[permutation[xi + 1] + yi];
		int bb = permutation[permutation[xi + 1] + yi + 1];

		float x1 = lerp(dot(gradients2D[aa], xf, yf), dot(gradients2D[ba], xf - 1.0f, yf), u);
		float x2 = lerp(dot(gradients2D[ab], xf, yf - 1.0f), dot(gradients2D[bb], xf - 1.0f, yf - 1.0f), u);

		return lerp(x1, x2, v);
	}

	public static float perlinNoise(float x, float y, float z) {
		int xi = floorToInt(x) & 255;
		int yi = floorToInt(y) & 255;
		int zi = floorToInt(z) & 255;

		float xf = x - floor(x);
		float yf = y - floor(y);
		float zf = z - floor(z);

		float u = fade(xf);
		float v = fade(yf);
		float w = fade(zf);

		int aaa = permutation[permutation[permutation[xi] + yi] + zi];
		int aba = permutation[permutation[permutation[xi] + yi + 1] + zi];
		int aab = permutation[permutation[permutation[xi] + yi] + zi + 1];
		int abb = permutation[permutation[permutation[xi] + yi + 1] + zi + 1];
		int baa = permutation[permutation[permutation[xi + 1] + yi] + zi];
		int bba = permutation[permutation[permutation[xi + 1] + yi + 1] + zi];
		int bab = permutation[permutation[permutation[xi + 1] + yi] + zi + 1];
		int bbb = permutation[permutation[permutation[xi + 1] + yi + 1] + zi + 1];

		float x1 = lerp(dot(gradients3D[aaa], xf, yf, zf), dot(gradients3D[baa], xf - 1.0f, yf, zf), u);
		float x2 = lerp(dot(gradients3D[aba], xf, yf - 1.0f, zf), dot(gradients3D[bba], xf - 1.0f, yf - 1.0f, zf), u);
		float y1 = lerp(x1, x2, v);

		x1 = lerp(dot(gradients3D[aab], xf, yf, zf - 1.0f), dot(gradients3D[bab], xf - 1.0f, yf, zf - 1.0f), u);
		x2 = lerp(dot(gradients3D[abb], xf, yf - 1.0f, zf - 1.0f),
				dot(gradients3D[bbb], xf - 1.0f, yf - 1.0f, zf - 1.0f), u);
		float y2 = lerp(x1, x2, v);

		return lerp(y1, y2, w);
	}

	private static float fade(float t) {
		return t * t * t * (t * (t * 6.0f - 15.0f) + 10.0f);
	}

	private static float dot(Vector2 grad, float x, float y) {
		return grad.x * x + grad.y * y;
	}

	private static float dot(Vector3 grad, float x, float y, float z) {
		return grad.x * x + grad.y * y + grad.z * z;
	}

	public static float valueNoise(float x) {
		int xi = floorToInt(x);
		float xf = x - xi;

		xi &= 255;
		int xi1 = (xi + 1) & 255;

		float u = fade(xf);

		float a = gradients1D[permutation[xi]];
		float b = gradients1D[permutation[xi1]];

		return lerp(a, b, u);
	}

	public static float simplexNoise(float x, float y) {

		final float F2 = 0.366025403f;
		final float G2 = 0.211324865f;

		float s = (x + y) * F2;
		float xs = x + s;
		float ys = y + s;

		int i = floorToInt(xs);
		int j = floorToInt(ys);

		float t = (i + j) * G2;
		float X0 = i - t;
		float Y0 = j - t;
		@SuppressWarnings("unused")
		float x0 = x - X0;
		@SuppressWarnings("unused")
		float y0 = y - Y0;

		return perlinNoise(x, y) * 0.5f + 0.5f;
	}

	public static float random() {
		return random.nextFloat();
	}

	public static float random(float min, float max) {
		return min + random.nextFloat() * (max - min);
	}

	public static int random(int min, int max) {
		return min + random.nextInt(max - min);
	}

	public static int randomSign() {
		return random.nextBoolean() ? 1 : -1;
	}

	public static float randomGaussian(float mean, float standardDeviation) {
		float u1 = 1.0f - random.nextFloat();
		float u2 = 1.0f - random.nextFloat();
		float randStdNormal = (float) (Math.sqrt(-2.0 * Math.log(u1)) * Math.sin(TWO_PI * u2));
		return mean + standardDeviation * randStdNormal;
	}

	public static void setSeed(long seed) {
		random.setSeed(seed);
		initializeNoise();
	}

	public static float distance(float x1, float y1, float x2, float y2) {
		float dx = x2 - x1;
		float dy = y2 - y1;
		return sqrt(dx * dx + dy * dy);
	}

	public static float distanceSquared(float x1, float y1, float x2, float y2) {
		float dx = x2 - x1;
		float dy = y2 - y1;
		return dx * dx + dy * dy;
	}

	public static float angle(float x1, float y1, float x2, float y2) {
		return atan2(y2 - y1, x2 - x1);
	}

	public static float normalizeAngle(float angle) {
		angle %= 360.0f;
		if (angle < 0)
			angle += 360.0f;
		return angle;
	}

	public static float normalizeAngle180(float angle) {
		angle %= 360.0f;
		if (angle > 180.0f)
			angle -= 360.0f;
		if (angle < -180.0f)
			angle += 360.0f;
		return angle;
	}

	public static float quadraticBezier(float p0, float p1, float p2, float t) {
		float oneMinusT = 1.0f - t;
		return oneMinusT * oneMinusT * p0 + 2.0f * oneMinusT * t * p1 + t * t * p2;
	}

	public static float cubicBezier(float p0, float p1, float p2, float p3, float t) {
		float oneMinusT = 1.0f - t;
		float oneMinusT2 = oneMinusT * oneMinusT;
		float t2 = t * t;

		return oneMinusT2 * oneMinusT * p0 + 3.0f * oneMinusT2 * t * p1 + 3.0f * oneMinusT * t2 * p2 + t2 * t * p3;
	}

	public static class Vector2 {
		public float x;
		public float y;
		public final static Vector2 zero = new Vector2(0, 0);
		public final static Vector2 one = new Vector2(1, 1);
		public final static Vector2 up = new Vector2(0, -1);
		public final static Vector2 down = new Vector2(0, 1);
		public final static Vector2 left = new Vector2(-1, 0);
		public final static Vector2 right = new Vector2(1, 0);

		public Vector2(float x, float y) {
			this.x = x;
			this.y = y;
		}

		public static Vector2 multiply(Vector2 vector2, float value) {
			return new Vector2(vector2.x * value, vector2.y * value);
		}

		public static Vector2 multiply(Vector2 a, Vector2 b) {
			return new Vector2(a.x * b.x, a.y * b.y);
		}

		public static Vector2 add(Vector2 value1, Vector2 value2) {
			return new Vector2(value1.x + value2.x, value1.y + value2.y);
		}

		public static Vector2 subtract(Vector2 value1, Vector2 value2) {
			return new Vector2(value1.x - value2.x, value1.y - value2.y);
		}

		public static Vector2 divide(Vector2 vector2, float divisor) {
			if (divisor == 0)
				return zero;
			return new Vector2(vector2.x / divisor, vector2.y / divisor);
		}

		public static Vector2 divide(Vector2 a, Vector2 b) {
			return new Vector2(a.x / b.x, a.y / b.y);
		}

		public static float dot(Vector2 a, Vector2 b) {
			return a.x * b.x + a.y * b.y;
		}

		public static float magnitude(Vector2 vector) {
			return (float) Math.sqrt(vector.x * vector.x + vector.y * vector.y);
		}

		public static float sqrMagnitude(Vector2 vector) {
			return vector.x * vector.x + vector.y * vector.y;
		}

		public static Vector2 normalize(Vector2 vector) {
			float mag = magnitude(vector);
			if (mag > 0) {
				return divide(vector, mag);
			}
			return zero;
		}

		public static float distance(Vector2 a, Vector2 b) {
			float dx = b.x - a.x;
			float dy = b.y - a.y;
			return (float) Math.sqrt(dx * dx + dy * dy);
		}

		public static float distanceSquared(Vector2 a, Vector2 b) {
			float dx = b.x - a.x;
			float dy = b.y - a.y;
			return dx * dx + dy * dy;
		}

		public static Vector2 lerp(Vector2 a, Vector2 b, float t) {
			t = clamp01(t);
			return new Vector2(a.x + (b.x - a.x) * t, a.y + (b.y - a.y) * t);
		}

		public static Vector2 moveTowards(Vector2 current, Vector2 target, float maxDistanceDelta) {
			Vector2 direction = subtract(target, current);
			float magnitude = magnitude(direction);

			if (magnitude <= maxDistanceDelta || magnitude == 0) {
				return target;
			}

			return add(current, multiply(direction, maxDistanceDelta / magnitude));
		}

		@Override
		public String toString() {
			return String.format("(%.2f, %.2f)", x, y);
		}

		public Vector2 copy() {
			return new Vector2(x, y);
		}
	}

	public static class Vector3 {
		public final float x, y, z;
		public final static Vector3 zero = new Vector3(0, 0, 0);
		public final static Vector3 one = new Vector3(1, 1, 1);
		public final static Vector3 up = new Vector3(0, 1, 0);
		public final static Vector3 down = new Vector3(0, -1, 0);
		public final static Vector3 left = new Vector3(-1, 0, 0);
		public final static Vector3 right = new Vector3(1, 0, 0);
		public final static Vector3 forward = new Vector3(0, 0, 1);
		public final static Vector3 back = new Vector3(0, 0, -1);

		public Vector3(float x, float y, float z) {
			this.x = x;
			this.y = y;
			this.z = z;
		}

		public static Vector3 multiply(Vector3 vector3, float value) {
			return new Vector3(vector3.x * value, vector3.y * value, vector3.z * value);
		}

		public static Vector3 multiply(Vector3 a, Vector3 b) {
			return new Vector3(a.x * b.x, a.y * b.y, a.z * b.z);
		}

		public static Vector3 add(Vector3 value1, Vector3 value2) {
			return new Vector3(value1.x + value2.x, value1.y + value2.y, value1.z + value2.z);
		}

		public static Vector3 subtract(Vector3 value1, Vector3 value2) {
			return new Vector3(value1.x - value2.x, value1.y - value2.y, value1.z - value2.z);
		}

		public static Vector3 divide(Vector3 vector3, float divisor) {
			if (divisor == 0)
				return zero;
			return new Vector3(vector3.x / divisor, vector3.y / divisor, vector3.z / divisor);
		}

		public static Vector3 divide(Vector3 a, Vector3 b) {
			return new Vector3(a.x / b.x, a.y / b.y, a.z / b.z);
		}

		public static Vector3 fromVector2(Vector2 value) {
			return new Vector3(value.x, value.y, 0);
		}

		public static Vector2 toVector2(Vector3 value) {
			return new Vector2(value.x, value.y);
		}

		public static float dot(Vector3 a, Vector3 b) {
			return a.x * b.x + a.y * b.y + a.z * b.z;
		}

		public static Vector3 cross(Vector3 a, Vector3 b) {
			return new Vector3(a.y * b.z - a.z * b.y, a.z * b.x - a.x * b.z, a.x * b.y - a.y * b.x);
		}

		public static float magnitude(Vector3 vector) {
			return (float) Math.sqrt(vector.x * vector.x + vector.y * vector.y + vector.z * vector.z);
		}

		public static float sqrMagnitude(Vector3 vector) {
			return vector.x * vector.x + vector.y * vector.y + vector.z * vector.z;
		}

		public static Vector3 normalize(Vector3 vector) {
			float mag = magnitude(vector);
			if (mag > 0) {
				return divide(vector, mag);
			}
			return zero;
		}

		public static float distance(Vector3 a, Vector3 b) {
			float dx = b.x - a.x;
			float dy = b.y - a.y;
			float dz = b.z - a.z;
			return (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
		}

		public static Vector3 lerp(Vector3 a, Vector3 b, float t) {
			t = clamp01(t);
			return new Vector3(a.x + (b.x - a.x) * t, a.y + (b.y - a.y) * t, a.z + (b.z - a.z) * t);
		}

		@Override
		public String toString() {
			return String.format("(%.2f, %.2f, %.2f)", x, y, z);
		}

		public Vector3 copy() {
			return new Vector3(x, y, z);
		}
	}

	public static boolean inRange(float value, float min, float max) {
		return value >= min && value <= max;
	}

	public static boolean inRangeExclusive(float value, float min, float max) {
		return value > min && value < max;
	}

	public static float wrap(float value, float min, float max) {
		float range = max - min;
		if (range == 0)
			return min;

		value -= min;
		if (value >= 0) {
			return (value % range) + min;
		} else {
			float mod = (-value) % range;
			if (mod == 0)
				return min;
			return (range - mod) + min;
		}
	}

	public static float average(float a, float b) {
		return (a + b) * 0.5f;
	}

	public static float average(float a, float b, float c) {
		return (a + b + c) / 3.0f;
	}

	public static float average(float[] values) {
		if (values == null || values.length == 0)
			return 0;

		float sum = 0;
		for (float value : values) {
			sum += value;
		}
		return sum / values.length;
	}

	public static float inverseLerp(float a, float b, float value) {
		if (a != b) {
			return clamp01((value - a) / (b - a));
		}
		return 0.0f;
	}

	private GMath() {
	}
}