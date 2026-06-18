package es.noa.rad.game.engine.audio;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

  /**
   * The SoundClip class description.
   *
   * @since 0.10.0
   */
  public final class SoundClip {

    /**
     * The {@code Clip} clip variable.
     *
     * @since 0.10.0
     */
    private Clip clip;

    /**
     * The {@code FloatControl} control variable.
     *
     * @since 0.10.0
     */
    private FloatControl control;

    /**
     * The public constructor.
     *
     * @param _soundPath {@code String}
     *   The {@code String} _soundPath param.
     *
     * @since 0.10.0
     */
    public SoundClip(
        final String _soundPath) {
      super();
      this.clip = null;
      this.control = null;
      try {
        final InputStream audioStream
          = SoundClip.class.getResourceAsStream(_soundPath);
        final InputStream audioStreamBufferd
          = new BufferedInputStream(audioStream);
        final AudioInputStream audioInputStream
          = AudioSystem.getAudioInputStream(audioStreamBufferd);
        final AudioFormat audioBaseFormat = audioInputStream.getFormat();
        final AudioFormat audioDecodeFormat = new AudioFormat(
          AudioFormat.Encoding.PCM_SIGNED,
          audioBaseFormat.getSampleRate(),
          16,
          audioBaseFormat.getChannels(),
          (audioBaseFormat.getChannels() * 2),
          audioBaseFormat.getSampleRate(),
          false
        );
        final AudioInputStream decodedAudioInputStream
          = AudioSystem.getAudioInputStream(
            audioDecodeFormat,
            audioInputStream
          );
        this.clip = AudioSystem.getClip();
        this.clip.open(decodedAudioInputStream);

        this.control
          = (FloatControl) this.clip.getControl(FloatControl.Type.MASTER_GAIN);

      } catch (
          final IOException _iOException) {
        _iOException.printStackTrace();
      } catch (
          final UnsupportedAudioFileException _unsupportedAudioFileException) {
        _unsupportedAudioFileException.printStackTrace();
      } catch (
          final LineUnavailableException _lineUnavailableException) {
        _lineUnavailableException.printStackTrace();
      }
    }

    /**
     * The volume method.
     *
     * @param _volume {@code float}
     *   The {@code float} _volume param.
     *
     * @since 0.10.0
     */
    public final void volume(
        final float _volume) {
      if (this.control != null) {
        this.control.setValue(_volume);
      }
    }

    /**
     * The play method.
     *
     * @since 0.10.0
     */
    public final void play() {
      if (this.clip != null) {
        this.stop();
        this.clip.setFramePosition(0);
        while (!this.clip.isRunning()) {
          this.clip.start();
        }
      }
    }

    /**
     * The stop method.
     *
     * @since 0.10.0
     */
    public final void stop() {
      if ((this.clip != null)
       && (this.clip.isRunning())) {
        this.clip.stop();
      }
    }

    /**
     * The loop method.
     *
     * @since 0.10.0
     */
    public final void loop() {
      if (this.clip != null) {
        this.clip.loop(Clip.LOOP_CONTINUOUSLY);
        this.play();
      }
    }

    /**
     * The isPlaying method.
     *
     * @return {@code boolean}
     *   The {@code boolean} isPlaying value.
     *
     * @since 0.10.0
     */
    public final boolean isPlaying() {
      if (this.clip != null) {
        return this.clip.isRunning();
      }
      return false;
    }

    /**
     * The close method.
     *
     * @since 0.10.0
     */
    public final void close() {
      if (this.clip != null) {
        this.clip.stop();
        this.clip.drain();
        this.clip.close();
      }
    }

  }
