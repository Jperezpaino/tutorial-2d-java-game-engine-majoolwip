package es.noa.rad.game;

import java.awt.event.KeyEvent;

import es.noa.rad.game.engine.AbstractGame;
import es.noa.rad.game.engine.GameManager;
import es.noa.rad.game.engine.Renderer;
import es.noa.rad.game.engine.gfx.Image;

  /**
   * The Application class description.
   *
   * The Application class extends:
   *   @see {@link es.noa.rad.game.engine.AbstractGame}
   *
   * @since 0.7.1
   */
  public final class Application
      extends AbstractGame {

    /**
     * The {@code Image} image variable.
     *
     * @since 0.6.1
     */
    private Image image;

    /**
     * The public empty constructor.
     *
     * @since 0.6.1
     */
    public Application() {
      super();
      this.image
        = new Image("/es/noa/rad/game/assets/statue.png");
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
     * @since 0.7.1
     */
    @Override
    public final void render(
        final GameManager _gameManager,
        final Renderer _renderer) {

      /* Draw the Image. */
      _renderer.drawImage(
        this.image,
        (_gameManager.getInput().getMouseXPosition() - (this.image.getImageWidth() / 2)),
        (_gameManager.getInput().getMouseYPosition() - (this.image.getImageHeight() / 2))
      );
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
