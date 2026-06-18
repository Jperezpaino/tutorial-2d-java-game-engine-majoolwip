package es.noa.rad.game;

import java.awt.event.KeyEvent;

import es.noa.rad.game.engine.AbstractGame;
import es.noa.rad.game.engine.GameManager;
import es.noa.rad.game.engine.Renderer;
import es.noa.rad.game.engine.audio.SoundClip;
import es.noa.rad.game.engine.gfx.Font;
import es.noa.rad.game.engine.gfx.Image;
import es.noa.rad.game.engine.gfx.Tile;

  /**
   * The Application class description.
   *
   * The Application class extends:
   *   @see {@link es.noa.rad.game.engine.AbstractGame}
   *
   * @since 0.11.0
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
     * The {@code Tile} tile variable.
     *
     * @since 0.8.0
     */
    private Tile tile;

    /**
     * The {@code Font} font variable.
     *
     * @since 0.9.0
     */
    private Font font;

    /**
     * The {@code SoundClip} soundClip variable.
     *
     * @since 0.10.0
     */
    private SoundClip soundClip;

    /**
     * The {@code SoundClip} soundBackground variable.
     *
     * @since 0.10.1
     */
    private SoundClip soundBackground;

    /**
     * The public empty constructor.
     *
     * @since 0.10.1
     */
    public Application() {
      super();
      this.image
        = new Image("/es/noa/rad/game/assets/statue.png");
      this.tile
        = new Tile("/es/noa/rad/game/assets/tileMap.png", 16, 16);
      this.font
        = new Font("/es/noa/rad/game/assets/fonts/font.png");
      this.soundClip
        = new SoundClip("/es/noa/rad/game/assets/audio/clip/chicken.wav");
      this.soundClip.volume(-10.0f);
      this.soundBackground
        = new SoundClip("/es/noa/rad/game/assets/audio/music/background.wav");
      this.soundBackground.volume(-30.0f);
    }

    /**
     * The init method override:
     *   {@link es.noa.rad.game.engine.AbstractGame#init()}.
     *
     * {@inheritDoc}
     *
     * @since 0.10.1
     */
    @Override
    public final void init(
        final GameManager _gameManager) {
      this.soundBackground.loop();
    }

    /**
     * The update method override:
     *   {@link es.noa.rad.game.engine.AbstractGame#update()}.
     *
     * {@inheritDoc}
     *
     * @since 0.10.0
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
      if (_gameManager.getInput().isKeyDown(KeyEvent.VK_ENTER)) {
        this.soundClip.play();
      }
    }

    /**
     * The render method override:
     *   {@link es.noa.rad.game.engine.AbstractGame#render()}.
     *
     * {@inheritDoc}
     *
     * @since 0.11.1
     */
    @Override
    public final void render(
        final GameManager _gameManager,
        final Renderer _renderer) {

      /* Draw the Text. */
      _renderer.drawText("Special: áÁéÉíÍóÓúÚñÑ", this.font, 10, 10, 0xFF00FFFF);
      _renderer.drawText("Special: áÁéÉíÍóÓúÚñÑ", null, 10, 20, 0xFFFFFF00);
      _renderer.drawText("Special: áÁéÉíÍóÓúÚñÑ", 10, 40, 0xFFCCCCCC);

      /* Draw the Tile Map. */
      _renderer.drawTile(this.tile, 0, 0, 64, 64);
      _renderer.drawTile(this.tile, 1, 0, 80, 64);
      _renderer.drawTile(this.tile, 2, 0, 96, 64);
      _renderer.drawTile(this.tile, 3, 0, 112, 64);
      _renderer.drawTile(this.tile, 0, 1, 64, 80);
      _renderer.drawTile(this.tile, 1, 1, 80, 80);
      _renderer.drawTile(this.tile, 2, 1, 96, 80);
      _renderer.drawTile(this.tile, 3, 1, 112, 80);
      _renderer.drawTile(this.tile, 0, 2, 64, 96);
      _renderer.drawTile(this.tile, 1, 2, 80, 96);
      _renderer.drawTile(this.tile, 2, 2, 96, 96);
      _renderer.drawTile(this.tile, 3, 2, 112, 96);
      _renderer.drawTile(this.tile, 0, 3, 64, 112);
      _renderer.drawTile(this.tile, 1, 3, 80, 112);
      _renderer.drawTile(this.tile, 2, 3, 96, 112);
      _renderer.drawTile(this.tile, 3, 3, 112, 112);

      /* Draw the Image. */
      _renderer.drawImage(
        this.image,
        (_gameManager.getInput().getMouseXPosition() - (this.image.getImageWidth() / 2)),
        (_gameManager.getInput().getMouseYPosition() - (this.image.getImageHeight() / 2))
      );

      /* Draw the Rectangle. */
      _renderer.drawRect(10, 100, 20, 20, 0xFFFFCCFF);
      _renderer.fillRect(40, 100, 20, 20, 0xFFFFCCFF);
      _renderer.drawRect(-10, -10, 20, 20, 0xFFFFFFCC);
      _renderer.fillRect(-8, -8, 16, 16, 0xFFCCFFCC);
      _renderer.drawRect(310, -10, 20, 20, 0xFFFFFFCC);
      _renderer.fillRect(312, -8, 16, 16, 0xFFCCFFCC);
      _renderer.drawRect(-10, 170, 20, 20, 0xFFFFFFCC);
      _renderer.fillRect(-8, 172, 16, 16, 0xFFCCFFCC);
      _renderer.drawRect(310, 170, 20, 20, 0xFFFFFFCC);
      _renderer.fillRect(312, 172, 16, 16, 0xFFCCFFCC);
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
