package es.noa.rad.game;

import java.awt.event.KeyEvent;

import es.noa.rad.game.engine.AbstractGame;
import es.noa.rad.game.engine.GameManager;
import es.noa.rad.game.engine.Renderer;

  /**
   * The Application class description.
   *
   * The Application class extends:
   *   @see {@link es.noa.rad.game.engine.AbstractGame)}
   *
   * @since 0.6.0
   */
  public final class Application
      extends AbstractGame {

    /**
     * The public empty constructor.
     *
     * @since 0.5.0
     */
    public Application() {
      super();
    }

    /**
     * The update method override:
     *   {@link es.noa.rad.game.engine.AbstractGame#update()}.
     *
     * {@inheritDoc}
     *
     * @since 0.5.0
     */
    @Override
    public final void update(
        final GameManager _gameManager,
        final float _deltaTime) {
      if (_gameManager.getInput().isKey(KeyEvent.VK_A)) {
        System.out.printf("Keyboard A Key is Hold.%n");
      }
      if (_gameManager.getInput().isKeyUp(KeyEvent.VK_W)) {
        System.out.printf("Keyboard W Key is Lift.%n");
      }
      if (_gameManager.getInput().isKeyDown(KeyEvent.VK_D)) {
        System.out.printf("Keyboard D Key is Press.%n");
      }
    }

    /**
     * The render method override:
     *   {@link es.noa.rad.game.engine.AbstractGame#render()}.
     *
     * {@inheritDoc}
     *
     * @since 0.6.0
     */
    @Override
    public final void render(
        final GameManager _gameManager,
        final Renderer _renderer) {

      /* Draw Pixels. */
      for (int i = 0; i < 100; i++) {
        _renderer.setPixel(i, i, 0xFFFFFFFF);
      }
    }

    /**
     * The Application entry point.
     *
     * @param _arguments {@code String...}
     *   The {@code String...} _arguments param.
     *
     * @since 0.5.0
     */
    public static void main(
        final String... _arguments) {
      new GameManager(new Application()).start();
    }

  }
