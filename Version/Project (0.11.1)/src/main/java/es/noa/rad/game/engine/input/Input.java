package es.noa.rad.game.engine.input;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

import es.noa.rad.game.engine.GameManager;

  /**
   * The Input class description.
   *
   * The Input class implements:
   *   @see {@link java.awt.event.KeyListener}
   *   @see {@link java.awt.event.MouseListener}
   *   @see {@link java.awt.event.MouseMotionListener}
   *   @see {@link java.awt.event.MouseWheelListener}
   *
   * @since 0.5.0
   */
  public final class Input
      implements KeyListener,
                 MouseListener,
                 MouseMotionListener,
                 MouseWheelListener {

    /**
     * The {@code int} NUMBER_KEYBOARD_KEYS constant.
     *
     * @since 0.4.1
     */
    private static final int NUMBER_KEYBOARD_KEYS = 256;

    /**
     * The {@code int} NUMBER_MOUSE_BUTTONS constant.
     *
     * @since 0.4.2
     */
    private static final int NUMBER_MOUSE_BUTTONS = 5;

    /**
     * The {@code GameManager} gameManager variable.
     *
     * @since 0.5.0
     */
    private GameManager gameManager;

    /**
     * The {@code boolean[]} nowKeys variable.
     *
     * @since 0.4.1
     */
    private boolean[] nowKeys;

    /**
     * The {@code boolean[]} lastKeys variable.
     *
     * @since 0.4.1
     */
    private boolean[] lastKeys;

    /**
     * The {@code boolean[]} nowButtons variable.
     *
     * @since 0.4.2
     */
    private boolean[] nowButtons;

    /**
     * The {@code boolean[]} lastButtons variable.
     *
     * @since 0.4.2
     */
    private boolean[] lastButtons;

    /**
     * The {@code int} mouseXPosition variable.
     *
     * @since 0.4.4
     */
    private int mouseXPosition;

    /**
     * The {@code int} mouseYPosition variable.
     *
     * @since 0.4.4
     */
    private int mouseYPosition;

    /**
     * The {@code int} mouseScroll variable.
     *
     * @since 0.4.3
     */
    private int mouseScroll;

    /**
     * The public constructor.
     *
     * @param _gameManager {@code GameManager}
     *   The {@code GameManager} _gameManager param.
     *
     * @since 0.5.0
     */
    public Input(
        final GameManager _gameManager) {
      super();
      this.gameManager = _gameManager;
      this.nowKeys = new boolean[Input.NUMBER_KEYBOARD_KEYS];
      this.lastKeys = new boolean[Input.NUMBER_KEYBOARD_KEYS];
      this.nowButtons = new boolean[Input.NUMBER_MOUSE_BUTTONS];
      this.lastButtons = new boolean[Input.NUMBER_MOUSE_BUTTONS];
      this.mouseXPosition = 0;
      this.mouseYPosition = 0;
      this.mouseScroll = 0;

      _gameManager.getWindow().getCanvas().addKeyListener(this);
      _gameManager.getWindow().getCanvas().addMouseListener(this);
      _gameManager.getWindow().getCanvas().addMouseMotionListener(this);
      _gameManager.getWindow().getCanvas().addMouseWheelListener(this);
    }

    /**
     * The getter method of {@code int} mouseXPosition variable.
     *
     * @return {@code int}
     *   The {@code int} mouseXPosition variable value.
     *
     * @since 0.4.4
     */
    public final int getMouseXPosition() {
      return this.mouseXPosition;
    }

    /**
     * The getter method of {@code int} mouseYPosition variable.
     *
     * @return {@code int}
     *   The {@code int} mouseYPosition variable value.
     *
     * @since 0.4.4
     */
    public final int getMouseYPosition() {
      return this.mouseYPosition;
    }

    /**
     * The getter method of {@code int} mouseScroll variable.
     *
     * @return {@code int}
     *   The {@code int} mouseScroll variable value.
     *
     * @since 0.4.3
     */
    public final int getMouseScroll() {
      return this.mouseScroll;
    }

    /**
     * The isKey method.
     *
     * @param _keyCode {@code int}
     *   The {@code int} _keyCode param.
     * @return {@code boolean}
     *   The {@code boolean} isKey value.
     *
     * @since 0.4.1
     */
    public final boolean isKey(
        final int _keyCode) {
      return this.nowKeys[_keyCode];
    }

    /**
     * The isKeyUp method.
     *
     * @param _keyCode {@code int}
     *   The {@code int} _keyCode param.
     * @return {@code boolean}
     *   The {@code boolean} isKeyUp value.
     *
     * @since 0.4.1
     */
    public final boolean isKeyUp(
        final int _keyCode) {
      return ((!this.nowKeys[_keyCode])
           && (this.lastKeys[_keyCode]));
    }

    /**
     * The isKeyDown method.
     *
     * @param _keyCode {@code int}
     *   The {@code int} _keyCode param.
     * @return {@code boolean}
     *   The {@code boolean} isKeyDown value.
     *
     * @since 0.4.1
     */
    public final boolean isKeyDown(
        final int _keyCode) {
      return ((this.nowKeys[_keyCode])
           && (!this.lastKeys[_keyCode]));
    }

    /**
     * The isButton method.
     *
     * @param _button {@code int}
     *   The {@code int} _button param.
     * @return {@code boolean}
     *   The {@code boolean} isButton value.
     *
     * @since 0.4.2
     */
    public final boolean isButton(
        final int _button) {
      return this.nowButtons[_button];
    }

    /**
     * The isButtonUp method.
     *
     * @param _button {@code int}
     *   The {@code int} _button param.
     * @return {@code boolean}
     *   The {@code boolean} isButtonUp value.
     *
     * @since 0.4.2
     */
    public final boolean isButtonUp(
        final int _button) {
      return ((!this.nowButtons[_button])
           && (this.lastButtons[_button]));
    }

    /**
     * The isButtonDown method.
     *
     * @param _button {@code int}
     *   The {@code int} _button param.
     * @return {@code boolean}
     *   The {@code boolean} isButtonDown value.
     *
     * @since 0.4.2
     */
    public final boolean isButtonDown(
        final int _button) {
      return ((this.nowButtons[_button])
           && (!this.lastButtons[_button]));
    }

    /**
     * The update method.
     *
     * @since 0.4.3
     */
    public final void update() {

      /* Update Keyboard. */
      for (int i = 0; i< Input.NUMBER_KEYBOARD_KEYS; i++) {
        this.lastKeys[i] = this.nowKeys[i];
      }

      /* Update Mouse. */
      for (int i = 0; i< Input.NUMBER_MOUSE_BUTTONS; i++) {
        this.lastButtons[i] = this.nowButtons[i];
      }

      /* Update Mouse Wheel. */
      this.mouseScroll = 0;
    }

    /**
     * The keyTyped method override:
     *   {@link java.awt.event.KeyListener#keyTyped()}.
     *
     * {@inheritDoc}
     *
     * @since 0.4.0
     */
    @Override
    public final void keyTyped(
        final KeyEvent _keyEvent) {
    }

    /**
     * The keyPressed method override:
     *   {@link java.awt.event.KeyListener#keyPressed()}.
     *
     * {@inheritDoc}
     *
     * @since 0.4.1
     */
    @Override
    public final void keyPressed(
        final KeyEvent _keyEvent) {
      this.nowKeys[_keyEvent.getKeyCode()] = true;
    }

    /**
     * The keyReleased method override:
     *   {@link java.awt.event.KeyListener#keyReleased()}.
     *
     * {@inheritDoc}
     *
     * @since 0.4.1
     */
    @Override
    public final void keyReleased(
        final KeyEvent _keyEvent) {
      this.nowKeys[_keyEvent.getKeyCode()] = false;
    }

    /**
     * The mouseClicked method override:
     *   {@link java.awt.event.MouseListener#mouseClicked()}.
     *
     * {@inheritDoc}
     *
     * @since 0.4.0
     */
    @Override
    public final void mouseClicked(
        final MouseEvent _mouseEvent) {
    }

    /**
     * The mousePressed method override:
     *   {@link java.awt.event.MouseListener#mousePressed()}.
     *
     * {@inheritDoc}
     *
     * @since 0.4.2
     */
    @Override
    public final void mousePressed(
        final MouseEvent _mouseEvent) {
      this.nowButtons[_mouseEvent.getButton()] = true;
    }

    /**
     * The mouseReleased method override:
     *   {@link java.awt.event.MouseListener#mouseReleased()}.
     *
     * {@inheritDoc}
     *
     * @since 0.4.2
     */
    @Override
    public final void mouseReleased(
        final MouseEvent _mouseEvent) {
      this.nowButtons[_mouseEvent.getButton()] = false;
    }

    /**
     * The mouseEntered method override:
     *   {@link java.awt.event.MouseListener#mouseEntered()}.
     *
     * {@inheritDoc}
     *
     * @since 0.4.0
     */
    @Override
    public final void mouseEntered(
        final MouseEvent _mouseEvent) {
    }

    /**
     * The mouseExited method override:
     *   {@link java.awt.event.MouseListener#mouseExited()}.
     *
     * {@inheritDoc}
     *
     * @since 0.4.0
     */
    @Override
    public final void mouseExited(
        final MouseEvent _mouseEvent) {
    }

    /**
     * The mouseDragged method override:
     *   {@link java.awt.event.MouseMotionListener#mouseDragged()}.
     *
     * {@inheritDoc}
     *
     * @since 0.5.0
     */
    @Override
    public final void mouseDragged(
        final MouseEvent _mouseEvent) {
      this.mouseXPosition
        = ((int) (_mouseEvent.getX() / this.gameManager.getScale()));
      this.mouseYPosition
        = ((int) (_mouseEvent.getY() / this.gameManager.getScale()));
    }

    /**
     * The mouseMoved method override:
     *   {@link java.awt.event.MouseMotionListener#mouseMoved()}.
     *
     * {@inheritDoc}
     *
     * @since 0.5.0
     */
    @Override
    public final void mouseMoved(
        final MouseEvent _mouseEvent) {
      this.mouseXPosition
        = ((int) (_mouseEvent.getX() / this.gameManager.getScale()));
      this.mouseYPosition
        = ((int) (_mouseEvent.getY() / this.gameManager.getScale()));
    }

    /**
     * The mouseWheelMoved method override:
     *   {@link java.awt.event.MouseWheelListener#mouseWheelMoved()}.
     *
     * {@inheritDoc}
     *
     * @since 0.4.3
     */
    @Override
    public final void mouseWheelMoved(
        final MouseWheelEvent _mouseWheelEvent) {
      this.mouseScroll = _mouseWheelEvent.getWheelRotation();
    }

  }
