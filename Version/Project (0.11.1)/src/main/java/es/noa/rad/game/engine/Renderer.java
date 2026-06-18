package es.noa.rad.game.engine;

import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

import es.noa.rad.game.engine.gfx.Font;
import es.noa.rad.game.engine.gfx.Image;
import es.noa.rad.game.engine.gfx.Tile;

  /**
   * The Renderer class description.
   *
   * @since 0.11.1
   */
  public final class Renderer {

    /**
     * The {@code int} TRANSPARENT_COLOR constant.
     *
     * @since 0.6.2
     */
    public static final int TRANSPARENT_COLOR = 0xFFFF00FF;

    /**
     * The {@code int} pixelWidth variable.
     *
     * @since 0.6.0
     */
    private int pixelWidth;

    /**
     * The {@code int} pixelHeight variable.
     *
     * @since 0.6.0
     */
    private int pixelHeight;

    /**
     * The {@code int[]} pixels variable.
     *
     * @since 0.3.0
     */
    private int[] pixels;

    /**
     * The public constructor.
     *
     * @param _gameManager {@code GameManager}
     *   The {@code GameManager} _gameManager param.
     *
     * @since 0.5.0
     */
    public Renderer(
        final GameManager _gameManager) {
     super();
     this.pixelWidth = _gameManager.getWidth();
     this.pixelHeight = _gameManager.getHeight();

     final BufferedImage bufferedImage
       = _gameManager.getWindow().getBufferedImage();
     this.pixels
       = ((DataBufferInt) bufferedImage.getRaster().getDataBuffer()).getData();

    }

    /**
     * The unitary setter method of {@code int[]} pixels variable.
     *
     * @param _xPosition {@code int}
     *   The {@code int} _xPosition param.
     * @param _yPosition {@code int}
     *   The {@code int} _yPosition param.
     * @param _color {@code int}
     *   The {@code int} _color param.
     *
     * @since 0.6.2
     */
    public final void setPixel(
        final int _xPosition,
        final int _yPosition,
        final int _color) {
      if ((_xPosition >= 0)
       && (_xPosition <= this.pixelWidth)
       && (_yPosition >= 0)
       && (_yPosition <= this.pixelHeight)
       && (_color != Renderer.TRANSPARENT_COLOR)) {
        this.pixels[_xPosition + (_yPosition * this.pixelWidth)] = _color;
      }
    }

    /**
     * The clear method.
     *
     * @since 0.3.1
     */
    public final void clear() {
      for (int i = 0; i< this.pixels.length; i++) {
        this.pixels[i] = 0;
      }
    }

    /**
     * The drawText method.
     *
     * @param _text {@code String}
     *   The {@code String} _text param.
     * @param _xOffset {@code int}
     *   The {@code int} _xOffset param.
     * @param _yOffset {@code int}
     *   The {@code int} _yOffset param.
     * @param _color {@code int}
     *   The {@code int} _color param.
     *
     * @since 0.9.2
     */
    public final void drawText(
        final String _text,
        final int _xOffset,
        final int _yOffset,
        final int _color) {
      this.drawText(_text, Font.DEFAULT_FONT, _xOffset, _yOffset, _color);
    }

    /**
     * The drawText method.
     *
     * @param _text {@code String}
     *   The {@code String} _text param.
     * @param _font {@code Font}
     *   The {@code Font} _font param.
     * @param _xOffset {@code int}
     *   The {@code int} _xOffset param.
     * @param _yOffset {@code int}
     *   The {@code int} _yOffset param.
     * @param _color {@code int}
     *   The {@code int} _color param.
     *
     * @since 0.9.2
     */
    public final void drawText(
        final String _text,
        final Font _font,
        final int _xOffset,
        final int _yOffset,
        final int _color) {

      /* Verify that the fount is defined and, if not, we use the default. */
      Font font = Font.DEFAULT_FONT;
      if (_font != null) {
        font = _font;
      }
      final Image fontImage = font.getFontImage();

      int testOffset = 0;
      for (int i = 0; i < _text.length(); i++) {
        int characterUnicode = _text.codePointAt(i);
        if (characterUnicode > Font.NUMBER_OF_BASIC_LATIN) {
          characterUnicode
            = (characterUnicode
             - Font.BASIC_LATIN_CHARACTERS_OFFSET
             - Font.LATIN_1_SUPPLEMENT_CHARACTERS_OFFSET
              );
        } else {
          characterUnicode
            = (characterUnicode
             - Font.BASIC_LATIN_CHARACTERS_OFFSET
              );
        }

        for (int y = 0; y < fontImage.getImageHeight(); y++) {
          for (int x = 0; x < font.getCharacterWidth(characterUnicode); x++) {
            final int characterOffset
              = (x + font.getCharacterOffset(characterUnicode));
            if (fontImage.getPixel(characterOffset, y) == 0xFF000000) {
              this.setPixel(
                (x + _xOffset + testOffset),
                (y + _yOffset),
                _color
              );
            }
          }
        }
        testOffset += font.getCharacterWidth(characterUnicode);
      }
    }

    /**
     * The drawImage method.
     *
     * @param _image {@code Image}
     *   The {@code Image} _image param.
     * @param _xOffset {@code int}
     *   The {@code int} _xOffset param.
     * @param _yOffset {@code int}
     *   The {@code int} _yOffset param.
     *
     * @since 0.8.0
     */
    public final void drawImage(
        final Image _image,
        final int _xOffset,
        final int _yOffset) {
      int clippingX = 0;
      int clippingY = 0;
      int clippingWidth = _image.getImageWidth();
      int clippingHeight =_image.getImageHeight();

      /*
       * Control the image position so it doesn't go completely off the
       * screen.
       */
      if ((_xOffset >= -_image.getImageWidth())
       && (_yOffset >= -_image.getImageHeight())
       && (_xOffset < this.pixelWidth)
       && (_yOffset < this.pixelHeight)) {

        /*
         * Control the width of the image when it goes off the screen on the
         * left.
         */
        if (_xOffset < 0) {
          clippingX -= _xOffset;
        }

        /*
         * Control the height of the image when it goes off the screen on the
         * top.
         */
        if (_yOffset < 0) {
          clippingY -= _yOffset;
        }

        /*
         * Control the width of the image when it goes off the screen on the
         * right.
         */
        if ((clippingWidth + _xOffset) >= this.pixelWidth) {
          clippingWidth -= ((clippingWidth + _xOffset) - this.pixelWidth);
        }

        /*
         * Control the height of the image when it goes off the screen on the
         * bottom.
         */
        if ((clippingHeight + _yOffset) >= this.pixelHeight) {
          clippingHeight -= ((clippingHeight + _yOffset) - this.pixelHeight);
        }

        for (int y = clippingY; y < clippingHeight; y++) {
          for (int x = clippingX; x < clippingWidth; x++) {
            this.setPixel(
              (x + _xOffset),
              (y + _yOffset),
              _image.getPixel(x, y)
            );
          }
        }
      }
    }

    /**
     * The drawTile method.
     *
     * @param _tile {@code Tile}
     *   The {@code Tile} _tile param.
     * @param _xTile {@code int}
     *   The {@code int} _xTile param.
     * @param _yTile {@code int}
     *   The {@code int} _YTile param.
     * @param _xOffset {@code int}
     *   The {@code int} _xOffset param.
     * @param _yOffset {@code int}
     *   The {@code int} _yOffset param.
     *
     * @since 0.8.1
     */
    public final void drawTile(
        final Tile _tile,
        final int _xTile,
        final int _yTile,
        final int _xOffset,
        final int _yOffset) {

      /*
       * Control the tile position so it doesn't go completely off the
       * screen.
       */
      if ((_xOffset >= -_tile.getTileWidth())
       && (_yOffset >= -_tile.getTileHeight())
       && (_xOffset < this.pixelWidth)
       && (_yOffset < this.pixelHeight)) {

        int clippingX = 0;
        int clippingY = 0;
        int clippingWidth = _tile.getTileWidth();
        int clippingHeight =_tile.getTileHeight();

        /*
         * Control the width of the tile when it goes off the screen on the
         * left.
         */
        if (_xOffset < 0) {
          clippingX -= _xOffset;
        }

        /*
         * Control the height of the tile when it goes off the screen on the
         * top.
         */
        if (_yOffset < 0) {
          clippingY -= _yOffset;
        }

        /*
         * Control the width of the tile when it goes off the screen on the
         * right.
         */
        if ((clippingWidth + _xOffset) >= this.pixelWidth) {
          clippingWidth -= ((clippingWidth + _xOffset) - this.pixelWidth);
        }

        /*
         * Control the height of the tile when it goes off the screen on the
         * bottom.
         */
        if ((clippingHeight + _yOffset) >= this.pixelHeight) {
          clippingHeight -= ((clippingHeight + _yOffset) - this.pixelHeight);
        }

        for (int y = clippingY; y < clippingHeight; y++) {
          for (int x = clippingX; x < clippingWidth; x++) {
            this.setPixel(
              (x + _xOffset),
              (y + _yOffset),
              _tile.getPixel(_xTile, _yTile, x, y)
            );
          }
        }
      }
    }

    /**
     * The drawRect method.
     *
     * @param _xOffset {@code int}
     *   The {@code int} _xOffset param.
     * @param _yOffset {@code int}
     *   The {@code int} _yOffset param.
     * @param _width {@code int}
     *   The {@code int} _width param.
     * @param _height {@code int}
     *   The {@code int} _height param.
     * @param _color {@code int}
     *   The {@code int} _color param.
     *
     * @since 0.11.1
     */
    public final void drawRect(
        final int _xOffset,
        final int _yOffset,
        final int _width,
        final int _height,
        final int _color) {

      /*
       * Control the rectangle position so it doesn't go completely off the
       * screen.
       */
      if ((_xOffset >= -_width)
       && (_yOffset >= -_height)
       && (_xOffset < this.pixelWidth)
       && (_yOffset < this.pixelHeight)) {

        int clippingX = 0;
        int clippingY = 0;
        int clippingWidth = _width;
        int clippingHeight = _height;

        /*
         * Control the width of the rectangle when it goes off the screen on the
         * left.
         */
        if (_xOffset < 0) {
          clippingX -= _xOffset;
        }

        /*
         * Control the height of the rectangle when it goes off the screen on the
         * top.
         */
        if (_yOffset < 0) {
          clippingY -= _yOffset;
        }

        /*
         * Control the width of the rectangle when it goes off the screen on the
         * right.
         */
        if ((clippingWidth + _xOffset) >= this.pixelWidth) {
          clippingWidth -= ((clippingWidth + _xOffset) - this.pixelWidth);
        }

        /*
         * Control the height of the rectangle when it goes off the screen on the
         * bottom.
         */
        if ((clippingHeight + _yOffset) >= this.pixelHeight) {
          clippingHeight -= ((clippingHeight + _yOffset) - this.pixelHeight);
        }

        /* Draw the vertical lines. */
        for (int y = clippingY; y < clippingHeight; y++) {
          this.setPixel(_xOffset, (y + _yOffset), _color);
          this.setPixel((_xOffset + (_width - 1)), (y + _yOffset), _color);
        }
        /* Draw the horizontal lines. */
        for (int x = clippingX; x < clippingWidth; x++) {
          this.setPixel((x +_xOffset), _yOffset, _color);
          this.setPixel((x +_xOffset), (_yOffset + (_height - 1)), _color);
        }
      }
    }

    /**
     * The fillRect method.
     *
     * @param _xOffset {@code int}
     *   The {@code int} _xOffset param.
     * @param _yOffset {@code int}
     *   The {@code int} _yOffset param.
     * @param _width {@code int}
     *   The {@code int} _width param.
     * @param _height {@code int}
     *   The {@code int} _height param.
     * @param _color {@code int}
     *   The {@code int} _color param.
     *
     * @since 0.11.1
     */
    public final void fillRect(
        final int _xOffset,
        final int _yOffset,
        final int _width,
        final int _height,
        final int _color) {

      /*
       * Control the rectangle position so it doesn't go completely off the
       * screen.
       */
      if ((_xOffset >= -_width)
       && (_yOffset >= -_height)
       && (_xOffset < this.pixelWidth)
       && (_yOffset < this.pixelHeight)) {

        int clippingX = 0;
        int clippingY = 0;
        int clippingWidth = _width;
        int clippingHeight = _height;

        /*
         * Control the width of the rectangle when it goes off the screen on the
         * left.
         */
        if (_xOffset < 0) {
          clippingX -= _xOffset;
        }

        /*
         * Control the height of the rectangle when it goes off the screen on the
         * top.
         */
        if (_yOffset < 0) {
          clippingY -= _yOffset;
        }

        /*
         * Control the width of the rectangle when it goes off the screen on the
         * right.
         */
        if ((clippingWidth + _xOffset) >= this.pixelWidth) {
          clippingWidth -= ((clippingWidth + _xOffset) - this.pixelWidth);
        }

        /*
         * Control the height of the rectangle when it goes off the screen on the
         * bottom.
         */
        if ((clippingHeight + _yOffset) >= this.pixelHeight) {
          clippingHeight -= ((clippingHeight + _yOffset) - this.pixelHeight);
        }

        for (int y = clippingY; y < clippingHeight; y++) {
          for (int x = clippingX; x < clippingWidth; x++) {
            this.setPixel((x +_xOffset), (y + _yOffset), _color);
          }
        }
      }
    }

  }
