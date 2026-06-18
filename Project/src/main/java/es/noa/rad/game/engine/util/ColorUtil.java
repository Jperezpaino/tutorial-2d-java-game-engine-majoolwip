package es.noa.rad.game.engine.util;

  /**
   * The ColorUtil class description.
   *
   * @since 0.11.2
   */
  public final class ColorUtil {

    /**
     * The private constructor.
     *
     * @since 0.11.2
     */
    private ColorUtil() {
      super();
      throw new UnsupportedOperationException(
        "Non-instantable utility class"
      );
    }

    /**
     * The isTransparent method.
     *
     * @param _color {@code int}
     *   The {@code int} _color param.
     * @return {@code boolean}
     *   The {@code boolean} isTransparent value.
     *
     * @since 0.11.2
     */
    public static boolean isTransparent(
        final int _color) {
      return (((_color >> 24) & 0xFF) == 0);
    }

  }
