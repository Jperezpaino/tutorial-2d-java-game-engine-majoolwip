package es.noa.rad.game;

  /**
   * The Application class description.
   *
   * @since 0.0.0
   */
  public final class Application {

    /**
     * The private empty constructor.
     *
     * @since 0.0.0
     */
    private Application() {
      super();
      System.out.printf("Hello, World!%n");
    }

    /**
     * The Application entry point.
     *
     * @param _arguments {@code String...}
     *   The {@code String...} _arguments param.
     *
     * @since 0.0.0
     */
    public static void main(
        final String... _arguments) {
      new Application();
    }

  }
