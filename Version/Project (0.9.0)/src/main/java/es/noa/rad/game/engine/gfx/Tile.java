package es.noa.rad.game.engine.gfx;

  /**
   * The Tile class description.
   *
   * The Tile class extends:
   *   @see {@link es.noa.rad.game.engine.gfx.Image}
   *
   * @since 0.8.1
   */
  public final class Tile
      extends Image {

    /**
     * The {@code int} tileWidth variable.
     *
     * @since 0.8.0
     */
    private int tileWidth;

    /**
     * The {@code int} tileHeight variable.
     *
     * @since 0.8.0
     */
    private int tileHeight;

    /**
     * The public constructor.
     *
     * @param _tilePath {@code String}
     *   The {@code String} _tilePath param.
     * @param _tileWidth {@code int}
     *   The {@code int} _tileWidth param.
     * @param _tileHeight {@code int}
     *   The {@code int} _tileHeight param.
     *
     * @since 0.8.0
     */
    public Tile(
        final String _tilePath,
        final int _tileWidth,
        final int _tileHeight) {
      super(_tilePath);
      this.tileWidth = _tileWidth;
      this.tileHeight = _tileHeight;
    }

    /**
     * The getter method of {@code int} tileWidth variable.
     *
     * @return {@code int}
     *   The {@code int} tileWidth variable value.
     *
     * @since 0.8.0
     */
    public final int getTileWidth() {
      return this.tileWidth;
    }

    /**
     * The getter method of {@code int} tileHeight variable.
     *
     * @return {@code int}
     *   The {@code int} tileHeight variable value.
     *
     * @since 0.8.0
     */
    public final int getTileHeight() {
      return this.tileHeight;
    }

    /**
     * The unitary getter method of {@code int[]} pixels variable.
     *
     * @param _xTile {@code int}
     *   The {@code int} _xTile param.
     * @param _yTile {@code int}
     *   The {@code int} _yTile param.
     * @param _xPosition {@code int}
     *   The {@code int} _xPosition param.
     * @param _yPosition {@code int}
     *   The {@code int} _yPosition param.
     * @return {@code int}
     *   The {@code int} unitary pixels variable value.
     *
     * @since 0.8.1
     */
    public final int getPixel(
        final int _xTile,
        final int _yTile,
        final int _xPosition,
        final int _yPosition) {
      return super.getPixel(
        (_xPosition + (_xTile * this.tileWidth)),
        (_yPosition + (_yTile * this.tileHeight))
      );
    }

  }
