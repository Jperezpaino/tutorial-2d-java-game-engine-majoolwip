package es.noa.rad.game;

import java.awt.event.MouseEvent;

import es.noa.rad.game.engine.Renderer;
import es.noa.rad.game.engine.Window;
import es.noa.rad.game.engine.input.Input;

  /**
   * The Application class description.
   *
   * The Application class implements:
   *   @see {@link java.lang.Runnable)}
   *
   * @since 0.4.2
   */
  public final class Application
      implements Runnable {

    /**
     * The {@code double} UPDATE_CAP constant.
     *
     * @since 0.1.0
     */
    private static final double UPDATE_CAP = (1.0d/60.0d);

    /**
     * The {@code Thread} thread variable.
     *
     * @since 0.1.0
     */
    private Thread thread;

    /**
     * The {@code Window} window variable.
     *
     * @since 0.2.0
     */
    private Window window;

    /**
     * The {@code Renderer} renderer variable.
     *
     * @since 0.3.0
     */
    private Renderer renderer;

    /**
     * The {@code Input} input variable.
     *
     * @since 0.4.0
     */
    private Input input;

    /**
     * The {@code boolean} running variable.
     *
     * @since 0.1.0
     */
    private boolean running;

    /**
     * The {@code int} width variable.
     *
     * @since 0.2.0
     */
    private int width;

    /**
     * The {@code int} height variable.
     *
     * @since 0.2.0
     */
    private int height;

    /**
     * The {@code float} scale variable.
     *
     * @since 0.2.0
     */
    private float scale;

    /**
     * The {@code String} title variable.
     *
     * @since 0.2.0
     */
    private String title;

    /**
     * The private empty constructor.
     *
     * @since 0.2.1
     */
    private Application() {
      super();
      this.running = false;
      this.width = 320;
      this.height = 180;
      this.scale = 4.0f;
      this.title = "MajEngine v1.0 (16:9) Perspective";
    }

    /**
     * The getter method of {@code Window} window variable.
     *
     * @return {@code Window}
     *   The {@code Window} window variable value.
     *
     * @since 0.3.0
     */
    public final Window getWindow() {
      return this.window;
    }

    /**
     * The getter method of {@code int} width variable.
     *
     * @return {@code int}
     *   The {@code int} width variable value.
     *
     * @since 0.2.0
     */
    public final int getWidth() {
      return this.width;
    }

    /**
     * The getter method of {@code int} height variable.
     *
     * @return {@code int}
     *   The {@code int} height variable value.
     *
     * @since 0.2.0
     */
    public final int getHeight() {
      return this.height;
    }

    /**
     * The getter method of {@code float} scale variable.
     *
     * @return {@code float}
     *   The {@code float} scale variable value.
     *
     * @since 0.2.0
     */
    public final float getScale() {
      return this.scale;
    }

    /**
     * The getter method of {@code String} title variable.
     *
     * @return {@code String}
     *   The {@code String} title variable value.
     *
     * @since 0.2.0
     */
    public final String getTitle() {
      return this.title;
    }

    /**
     * The start method.
     *
     * @since 0.4.0
     */
    public final void start() {
      this.window = new Window(this);
      this.renderer = new Renderer(this);
      this.input = new Input(this);

      this.thread = new Thread(this);
      this.thread.run();
    }

    /**
     * The stop method.
     *
     * @since 0.1.0
     */
    public final void stop() {

    }

    /**
     * The run method override:
     *   {@link java.lang.Runnable#run()}.
     *
     * {@inheritDoc}
     *
     * @since 0.4.2
     */
    @Override
    public final void run() {
      this.running = true;

      boolean render = false;
      double firstTime = 0;
      double lastTime = (System.nanoTime() / 1000000000.0d);
      double passedTime = 0;
      double unprocessedTime = 0;

      double frameTime = 0;
      int frames = 0;
      int fps = 0;

      while(this.running) {
        render = false;

        firstTime = (System.nanoTime() / 1000000000.0d);
        passedTime = (firstTime - lastTime);
        lastTime = firstTime;

        unprocessedTime += passedTime;
        frameTime += passedTime;

        while (unprocessedTime >= Application.UPDATE_CAP) {
          unprocessedTime -= Application.UPDATE_CAP;
          render = true;

          if (this.input.isButton(MouseEvent.BUTTON1)) {
            System.out.printf("Mouse Left Button is Hold.%n");
          }
          if (this.input.isButtonUp(MouseEvent.BUTTON2)) {
            System.out.printf("Mouse Center Button is Lift.%n");
          }
          if (this.input.isButtonDown(MouseEvent.BUTTON3)) {
            System.out.printf("Mouse Right Button is Press.%n");
          }

          /* Update Input Data. */
          this.input.update();

          if (frameTime >= 1.0d) {
            frameTime = 0;
            fps = frames;
            frames = 0;
            System.out.printf(
              "Frames Per Second (FPS): %d.%n",
              fps
            );
          }
        }

        if (render) {

          /* Clear The Screen. */
          this.renderer.clear();

          /* Update The Window. */
          this.window.update();
          frames++;
        } else {
          try {
            Thread.sleep(1);
          } catch (
              final InterruptedException interruptedException) {
            interruptedException.printStackTrace();
          }
        }

      }
      this.dispose();
    }

    /**
     * The dispose method.
     *
     * @since 0.1.0
     */
    public final void dispose() {

    }

    /**
     * The Application entry point.
     *
     * @param _arguments {@code String...}
     *   The {@code String...} _arguments param.
     *
     * @since 0.1.0
     */
    public static void main(
        final String... _arguments) {
      new Application().start();
    }

  }
