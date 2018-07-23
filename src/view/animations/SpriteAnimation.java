package view.animations;

import javafx.animation.Interpolator;
import javafx.animation.Transition;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class SpriteAnimation extends Transition {

    private final ImageView imageView;
    private final int count;
    private final int columns;
    private final int offsetX;
    private final int offsetY;
    private final int width;
    private final int height;
    private int lastIndex;

    public SpriteAnimation(final ImageView imageView, final Duration duration, final int cycleCount, final int count,
            final int columns, final int offsetX, final int offsetY, final int width, final int height) {
        super();

        this.imageView = imageView;
        this.count = count;
        this.columns = columns;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.width = width;
        this.height = height;
        this.setCycleDuration(duration);
        this.setCycleCount(cycleCount);
        this.setInterpolator(Interpolator.LINEAR);
    }

    protected void interpolate(final double k) {
        final int index = Math.min((int) Math.floor(k * this.count), this.count - 1);
        if (index != this.lastIndex) {
            final int x = (index % this.columns) * this.width + this.offsetX;
            final int y = (index / this.columns) * this.height + this.offsetY;
            this.imageView.setViewport(new Rectangle2D(x, y, this.width, this.height));
            this.lastIndex = index;
        }
    }
}