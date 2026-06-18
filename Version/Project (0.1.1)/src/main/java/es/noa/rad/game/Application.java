package es.noa.rad.game;

  /**
   * The Application class description.
   *
   * The Application class implements:
   *   @see {@link java.lang.Runnable)}
   *
   * @since 0.1.1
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
     * The {@code boolean} running variable.
     *
     * @since 0.1.0
     */
    private boolean running;

    /**
     * The private empty constructor.
     *
     * @since 0.1.0
     */
    private Application() {
      super();
      this.running = false;
    }

    /**
     * The start method.
     *
     * @since 0.1.0
     */
    public final void start() {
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
     * @since 0.1.1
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
