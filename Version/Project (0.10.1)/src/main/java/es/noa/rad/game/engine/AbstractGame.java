package es.noa.rad.game.engine;

  /**
   * The AbstractGame abstract class description.
   *
   * @since 0.10.1
   */
  public abstract class AbstractGame {

    /**
     * The abstract init method.
     *
     * @param _gameManager {@code GameManager}
     *   The {@code GameManager} _gameManager param.
     *
     * @since 0.10.1
     */
    public abstract void init(
        final GameManager _gameManager);

    /**
     * The abstract update method.
     *
     * @param _gameManager {@code GameManager}
     *   The {@code GameManager} _gameManager param.
     * @param _deltaTime {@code float}
     *   The {@code float} _deltaTime param.
     *
     * @since 0.5.0
     */
    public abstract void update(
        final GameManager _gameManager,
        final float _deltaTime);

    /**
     * The abstract render method.
     *
     * @param _gameManager {@code GameManager}
     *   The {@code GameManager} _gameManager param.
     * @param _renderer {@code Renderer}
     *   The {@code Renderer} _renderer param.
     *
     * @since 0.5.0
     */
    public abstract void render(
        final GameManager _gameManager,
        final Renderer _renderer);

}
