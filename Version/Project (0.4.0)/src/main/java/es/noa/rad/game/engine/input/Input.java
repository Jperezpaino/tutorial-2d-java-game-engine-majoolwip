package es.noa.rad.game.engine.input;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

import es.noa.rad.game.Application;

  /**
   * The Input class description.
   *
   * The Input class implements:
   *   @see {@link java.awt.event.KeyListener}
   *   @see {@link java.awt.event.MouseListener}
   *   @see {@link java.awt.event.MouseMotionListener}
   *   @see {@link java.awt.event.MouseWheelListener}
   *
   * @since 0.4.0
   */
  public final class Input
      implements KeyListener,
                 MouseListener,
                 MouseMotionListener,
                 MouseWheelListener {

    /**
     * The public constructor.
     *
     * @param _application {@code Application}
     *   The {@code Application} _application param.
     *
     * @since 0.4.0
     */
    public Input(
        final Application _application) {
      super();
      _application.getWindow().getCanvas().addKeyListener(this);
      _application.getWindow().getCanvas().addMouseListener(this);
      _application.getWindow().getCanvas().addMouseMotionListener(this);
      _application.getWindow().getCanvas().addMouseWheelListener(this);
    }

    /**
     * The update method.
     *
     * @since 0.4.0
     */
    public final void update() {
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
     * @since 0.4.0
     */
    @Override
    public final void keyPressed(
        final KeyEvent _keyEvent) {
    }

    /**
     * The keyReleased method override:
     *   {@link java.awt.event.KeyListener#keyReleased()}.
     *
     * {@inheritDoc}
     *
     * @since 0.4.0
     */
    @Override
    public final void keyReleased(
        final KeyEvent _keyEvent) {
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
     * @since 0.4.0
     */
    @Override
    public final void mousePressed(
        final MouseEvent _mouseEvent) {
    }

    /**
     * The mouseReleased method override:
     *   {@link java.awt.event.MouseListener#mouseReleased()}.
     *
     * {@inheritDoc}
     *
     * @since 0.4.0
     */
    @Override
    public final void mouseReleased(
        final MouseEvent _mouseEvent) {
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
     * @since 0.4.0
     */
    @Override
    public final void mouseDragged(
        final MouseEvent _mouseEvent) {
    }

    /**
     * The mouseMoved method override:
     *   {@link java.awt.event.MouseMotionListener#mouseMoved()}.
     *
     * {@inheritDoc}
     *
     * @since 0.4.0
     */
    @Override
    public final void mouseMoved(
        final MouseEvent _mouseEvent) {
    }

    /**
     * The mouseWheelMoved method override:
     *   {@link java.awt.event.MouseWheelListener#mouseWheelMoved()}.
     *
     * {@inheritDoc}
     *
     * @since 0.4.0
     */
    @Override
    public final void mouseWheelMoved(
        final MouseWheelEvent _mouseWheelEvent) {
    }

  }
