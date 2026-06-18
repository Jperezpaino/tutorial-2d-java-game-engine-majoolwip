package es.noa.rad.game.engine;

import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

  /**
   * The Renderer class description.
   *
   * @since 0.5.0
   */
  public final class Renderer {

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
     * @since 0.5.0
     */
    public Renderer(
        final GameManager _gameManager) {
     super();

     final BufferedImage bufferedImage
       = _gameManager.getWindow().getBufferedImage();
     this.pixels
       = ((DataBufferInt) bufferedImage.getRaster().getDataBuffer()).getData();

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
