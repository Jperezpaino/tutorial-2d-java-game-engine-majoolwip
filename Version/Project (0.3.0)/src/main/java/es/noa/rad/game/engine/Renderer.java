package es.noa.rad.game.engine;

import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

import es.noa.rad.game.Application;

  /**
   * The Renderer class description.
   *
   * @since 0.3.0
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
     * @param _application {@code Application}
     *   The {@code Application} _application param.
     *
     * @since 0.3.0
     */
    public Renderer(
        final Application _application) {
     super();

     final BufferedImage bufferedImage
       = _application.getWindow().getBufferedImage();
     this.pixels
       = ((DataBufferInt) bufferedImage.getRaster().getDataBuffer()).getData();

    }

    /**
     * The clear method.
     *
     * @since 0.3.0
     */
    public final void clear() {
      for (int i = 0; i< this.pixels.length; i++) {
        this.pixels[i] += i;
      }
    }

  }
