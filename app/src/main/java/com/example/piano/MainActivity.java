package com.example.piano;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final String[] whiteNotes = {"C", "D", "E", "F", "G", "A", "B", "C2"};
    private final String[] blackNotes = {"C#", "D#", "F#", "G#", "A#"};
    private final int[] blackBetween = {0, 1, 3, 4, 5};

    private final int[] whiteSoundIds = {
            R.raw.c, R.raw.d, R.raw.e, R.raw.f, R.raw.g, R.raw.a, R.raw.b, R.raw.c2
    };

    private final int[] blackSoundIds = {
            R.raw.c_sharp, R.raw.d_sharp, R.raw.f_sharp, R.raw.g_sharp, R.raw.a_sharp
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        FrameLayout pianoContainer = findViewById(R.id.pianoContainer);

        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int screenHeight = getResources().getDisplayMetrics().heightPixels;

        int whiteKeyWidth = screenWidth / whiteNotes.length;
        int whiteKeyHeight = (int) (screenHeight * 0.65);
        int blackKeyWidth = (int) (whiteKeyWidth * 0.6);
        int blackKeyHeight = (int) (whiteKeyHeight * 0.5);

        for (int i = 0; i < whiteNotes.length; i++) {
            final int soundIndex = i;
            WhiteKey whiteKey = new WhiteKey(this);
            whiteKey.setNote(whiteNotes[i]);

            FrameLayout.LayoutParams whiteParams = new FrameLayout.LayoutParams(
                    whiteKeyWidth, whiteKeyHeight);
            whiteParams.leftMargin = i * whiteKeyWidth;
            whiteParams.gravity = android.view.Gravity.BOTTOM;
            whiteKey.setLayoutParams(whiteParams);

            whiteKey.setOnTouchListener((v, event) -> {
                WhiteKey key = (WhiteKey) v;
                int action = event.getAction();
                if (action == MotionEvent.ACTION_DOWN) {
                    playWhiteNote(soundIndex);
                    key.setPressed(true);
                    key.performClick();
                    return true;
                } else if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) {
                    key.setPressed(false);
                    return true;
                }
                return false;
            });
            pianoContainer.addView(whiteKey);
        }

        for (int i = 0; i < blackNotes.length; i++) {
            final int soundIndex = i;
            BlackKey blackKey = new BlackKey(this);
            blackKey.setNote(blackNotes[i]);

            int position = blackBetween[i];
            int leftMargin = (position + 1) * whiteKeyWidth - (blackKeyWidth / 2);

            int additionalLift = (int) (blackKeyHeight * 0.175);
            int topMargin = screenHeight - whiteKeyHeight - (blackKeyHeight / 2) - additionalLift;

            FrameLayout.LayoutParams blackParams = new FrameLayout.LayoutParams(
                    blackKeyWidth, blackKeyHeight);
            blackParams.leftMargin = leftMargin;
            blackParams.topMargin = topMargin;
            blackKey.setLayoutParams(blackParams);

            blackKey.setOnTouchListener((v, event) -> {
                BlackKey key = (BlackKey) v;
                int action = event.getAction();
                if (action == MotionEvent.ACTION_DOWN) {
                    playBlackNote(soundIndex);
                    key.setPressed(true);
                    key.performClick();
                    return true;
                } else if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) {
                    key.setPressed(false);
                    return true;
                }
                return false;
            });
            pianoContainer.addView(blackKey);
        }
    }

    private void playWhiteNote(int index) {
        if (index >= 0 && index < whiteSoundIds.length) {
            playSound(whiteSoundIds[index]);
        }
    }

    private void playBlackNote(int index) {
        if (index >= 0 && index < blackSoundIds.length) {
            playSound(blackSoundIds[index]);
        }
    }

    private void playSound(int resId) {
        MediaPlayer player = MediaPlayer.create(this, resId);
        player.setOnCompletionListener(MediaPlayer::release);
        player.start();
    }

    @Deprecated
    private void playNote(String note) {
    }
}