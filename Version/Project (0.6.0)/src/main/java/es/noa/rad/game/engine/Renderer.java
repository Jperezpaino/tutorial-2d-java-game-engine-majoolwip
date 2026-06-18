package es.noa.rad.game.engine;

import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

  /**
   * The Renderer class description.
   *
   * @since 0.6.0
   */
  public final class Renderer {

    /**
     * The {@code int} pixelWidth variable.
     *
     * @since 0.6.0
     */
    private int pixelWidth;

    /**
     * The {@code int} pixelHeight variable.
     *
     * @since 0.6.0
     */
    private int pixelHeight;

    /**
     * The {@code int[]} pixels variable.
     *
     * @since 0.3.0
     */
    private int[] pixels;

    /**
     * The public constructor.
     *
     * @param _gameManager {@code GameManager}
     *   The {@code GameManager} _gameManager param.
     *
     * @since 0.6.0
     */
    public Renderer(
        final GameManager _gameManager) {
     super();
     this.pixelWidth = _gameManager.getWidth();
     this.pixelHeight = _gameManager.getHeight();

     final BufferedImage bufferedImage
       = _gameManager.getWindow().getBufferedImage();
     this.pixels
       = ((DataBufferInt) bufferedImage.getRaster().getDataBuffer()).getData();

    }

    /**
     * The unitary setter method of {@code int[]} pixels variable.
     *
     * @param _xPosition {@code int}
     *   The {@code int} _xPosition param.
     * @param _yPosition {@code int}
     *   The {@code int} _yPosition param.
     * @param _color {@code int}
     *   The {@code int} _color param.
     *
     * @since 0.6.0
     */
    public final void setPixel(
        final int _xPosition,
        final int _yPosition,
        final int _color) {
      if ((_xPosition >= 0)
       && (_xPosition <= this.pixelWidth)
       && (_yPosition >= 0)
       && (_yPosition <= this.pixelHeight)) {
        this.pixels[_xPosition + (_yPosition * this.pixelWidth)] = _color;
      }
    }

    /**
     * The clear method.
     *
     * @since 0.3.1
     */
    public final void clear() {
      for (int i = 0; i< this.pixels.length; i++) {
        this.pixels[i] = 0;
      }
    }

  }
