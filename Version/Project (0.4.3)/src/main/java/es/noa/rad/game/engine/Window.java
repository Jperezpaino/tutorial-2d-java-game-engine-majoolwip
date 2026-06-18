package es.noa.rad.game.engine;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;

import es.noa.rad.game.Application;

  /**
   * The Window class description.
   *
   * @since 0.3.0
   */
  public final class Window {

    /**
     * The {@code Application} application variable.
     *
     * @since 0.2.0
     */
    private Application application;

    /**
     * The {@code JFrame} frame variable.
     *
     * @since 0.2.0
     */
    private final JFrame frame;

    /**
     * The {@code BufferedImage} bufferedImage variable.
     *
     * @since 0.2.0
     */
    private final BufferedImage bufferedImage;

    /**
     * The {@code Canvas} canvas variable.
     *
     * @since 0.2.0
     */
    private final Canvas canvas;

    /**
     * The {@code BufferStrategy} bufferStrategy variable.
     *
     * @since 0.2.0
     */
    private final BufferStrategy bufferStrategy;

    /**
     * The {@code Graphics} graphics variable.
     *
     * @since 0.2.0
     */
    private final Graphics graphics;

    /**
     * The public constructor.
     *
     * @param _application {@code Application}
     *   The {@code Application} _application param.
     *
     * @since 0.2.0
     */
    public Window(
        final Application _application) {
      super();
      this.application = _application;

      this.bufferedImage = new BufferedImage(
        this.application.getWidth(),
        this.application.getHeight(),
        BufferedImage.TYPE_INT_RGB
      );

      this.canvas = new Canvas();
      final Dimension size = new Dimension(
        ((int) (this.application.getWidth() * this.application.getScale())),
        ((int) (this.application.getHeight() * this.application.getScale()))
      );
      this.canvas.setPreferredSize(size);
      this.canvas.setMaximumSize(size);
      this.canvas.setMinimumSize(size);

      this.frame = new JFrame(this.application.getTitle());
      this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      this.frame.setLayout(new BorderLayout());
      this.frame.add(this.canvas, BorderLayout.CENTER);
      this.frame.pack();
      this.frame.setLocationRelativeTo(null);
      this.frame.setResizable(false);
      this.frame.setVisible(true);

      this.canvas.createBufferStrategy(2);
      this.bufferStrategy = this.canvas.getBufferStrategy();
      this.graphics = this.bufferStrategy.getDrawGraphics();
    }

    /**
     * The getter method of {@code BufferedImage} bufferedImage variable.
     *
     * @return {@code BufferedImage}
     *   The {@code BufferedImage} bufferedImage variable value.
     *
     * @since 0.3.0
     */
    public final BufferedImage getBufferedImage() {
      return this.bufferedImage;
    }

    /**
     * The getter method of {@code Canvas} canvas variable.
     *
     * @return {@code Canvas}
     *   The {@code Canvas} canvas variable value.
     *
     * @since 0.4.0
     */
    public final Canvas getCanvas() {
      return this.canvas;
    }

    /**
     * The update method.
     *
     * @since 0.2.0
     */
    public final void update() {
      this.graphics.drawImage(
        this.bufferedImage,
        0,
        0,
        this.canvas.getWidth(),
        this.canvas.getHeight(),
        null
      );
      this.bufferStrategy.show();
    }

  }
