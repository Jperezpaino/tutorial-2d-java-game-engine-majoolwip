package es.noa.rad.game.engine.gfx;

  /**
   * The Font class description.
   *
   * @since 0.9.2
   */
  public final class Font {

    /**
     * The {@code Font} DEFAULT_FONT constant.
     *
     * @since 0.9.1
     */
    public static final Font DEFAULT_FONT
      = new Font("/es/noa/rad/game/assets/fonts/font-default.png");

    /**
     * The {@code int} NUMBER_OF_CHARACTER constant.
     *
     * @since 0.9.2
     */
    public static final int NUMBER_OF_CHARACTER = 255;

    /**
     * The {@code int} NUMBER_OF_BASIC_LATIN constant.
     *
     * @since 0.9.2
     */
    public static final int NUMBER_OF_BASIC_LATIN = 126;

    /**
     * The {@code int} NUMBER_OF_LATIN_1_SUPPLEMENT constant.
     *
     * @since 0.9.2
     */
    public static final int NUMBER_OF_LATIN_1_SUPPLEMENT = 255;

    /**
     * The {@code int} BASIC_LATIN_CHARACTERS_OFFSET constant.
     *
     * @since 0.9.2
     */
    public static final int BASIC_LATIN_CHARACTERS_OFFSET = 32;

    /**
     * The {@code int} LATIN_1_SUPPLEMENT_CHARACTERS_OFFSET constant.
     *
     * @since 0.9.2
     */
    public static final int LATIN_1_SUPPLEMENT_CHARACTERS_OFFSET = 34;

    /**
     * The {@code Image} fontImage variable.
     *
     * @since 0.9.0
     */
    private Image fontImage;

    /**
     * The {@code int[]} charactersOffsets variable.
     *
     * @since 0.9.0
     */
    private int[] charactersOffsets;

    /**
     * The {@code int[]} charactersWidths variable.
     *
     * @since 0.9.0
     */
    private int[] charactersWidths;

    /**
     * The public constructor.
     *
     * @param _fontPath {@code String}
     *   The {@code String} _fontPath param.
     *
     * @since 0.9.0
     */
    public Font(
        final String _fontPath) {
      super();
      this.fontImage = new Image(_fontPath);
      this.charactersOffsets = new int[Font.NUMBER_OF_CHARACTER];
      this.charactersWidths = new int[Font.NUMBER_OF_CHARACTER];

      int characterFlag = 0;
      for (int i = 0; i <= this.fontImage.getImageWidth(); i++) {
        if (this.fontImage.getPixel(i, 0) == 0xFF0000FF) {
          this.charactersOffsets[characterFlag] = i;
        }
        if (this.fontImage.getPixel(i, 0) == 0xFFFFFF00) {
          this.charactersWidths[characterFlag]
            = (i - this.charactersOffsets[characterFlag]);
          characterFlag++;
        }
      }
    }

    /**
     * The getter method of {@code Image} fontImage variable.
     *
     * @return {@code Image}
     *   The {@code Image} fontImage variable value.
     *
     * @since 0.9.0
     */
    public final Image getFontImage() {
      return this.fontImage;
    }

    /**
     * The unitary getter method of {@code int[]} charactersOffsets variable.
     *
     * @param _index {@code int}
     *   The {@code int} _index param.
     * @return {@code int}
     *   The {@code int} unitary charactersOffsets variable value.
     *
     * @since 0.9.0
     */
    public final int getCharacterOffset(
        final int _index) {
      return this.charactersOffsets[_index];
    }

    /**
     * The unitary getter method of {@code int[]} charactersWidths variable.
     *
     * @param _index {@code int}
     *   The {@code int} _index param.
     * @return {@code int}
     *   The {@code int} unitary charactersWidths variable value.
     *
     * @since 0.9.0
     */
    public final int getCharacterWidth(
        final int _index) {
      return this.charactersWidths[_index];
    }

  }
