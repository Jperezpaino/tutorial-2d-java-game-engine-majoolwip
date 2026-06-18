package es.noa.rad.game.engine.gfx;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

  /**
   * The Image class description.
   *
   * @since 0.6.1
   */
  public final class Image {

    /**
     * The {@code int} imageWidth variable.
     *
     * @since 0.6.1
     */
    private int imageWidth;

    /**
     * The {@code int} imageHeight variable.
     *
     * @since 0.6.1
     */
    private int imageHeight;

    /**
     * The {@code int[]} pixels variable.
     *
     * @since 0.6.1
     */
    private int[] pixels;

    /**
     * The public constructor.
     *
     * @param _imagePath {@code String}
     *   The {@code String} _imagePath param.
     *
     * @since 0.6.1
     */
    public Image(
        final String _imagePath) {
      super();

      BufferedImage image = null;

      try {
        image = ImageIO.read(Image.class.getResourceAsStream(_imagePath));
      } catch (
          final IOException _iOException) {
        _iOException.printStackTrace();
      }

      this.imageWidth = image.getWidth();
      this.imageHeight = image.getHeight();
      this.pixels = image.getRGB(
        0, /* Initial X coordinate (top left corner). */
        0, /* Initial Y coordinate (top left corner). */
        image.getWidth(), /* Width of the region to read. */
        image.getHeight(), /* Height of the region to read. */
        null, /* Array where to store the pixels (null = create a new one) */
        0, /* Initial position in the array where to start saving */
        image.getWidth() /* Width of each "row" in the pixel array */
      );

      image.flush();
    }

    /**
     * The getter method of {@code int} imageWidth variable.
     *
     * @return {@code int}
     *   The {@code int} imageWidth variable value.
     *
     * @since 0.6.1
     */
    public final int getImageWidth() {
      return this.imageWidth;
    }

    /**
     * The getter method of {@code int} imageHeight variable.
     *
     * @return {@code int}
     *   The {@code int} imageHeight variable value.
     *
     * @since 0.6.1
     */
    public final int getImageHeight() {
      return this.imageHeight;
    }

    /**
     * The unitary getter method of {@code int[]} pixels variable.
     *
     * @param _xPosition {@code int}
     *   The {@code int} _xPosition param.
     * @param _yPosition {@code int}
     *   The {@code int} _yPosition param.
     * @return {@code int}
     *   The {@code int} unitary pixels variable value.
     *
     * @since 0.6.1
     */
    public final int getPixel(
        final int _xPosition,
        final int _yPosition) {
      return this.pixels[_xPosition + (_yPosition * this.imageWidth)];
    }

  }
