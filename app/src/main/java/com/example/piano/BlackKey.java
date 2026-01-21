package com.example.piano;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

public class BlackKey extends View {
    private Paint paint;
    private Paint textPaint;
    private String note;
    private boolean isPressed = false;

    public BlackKey(Context context) {
        super(context);
        init();
    }

    public BlackKey(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint = new Paint();
        paint.setColor(0xFF000000);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);

        textPaint = new Paint();
        textPaint.setColor(0xFFFFFFFF);
        textPaint.setTextSize(35);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setAntiAlias(true);

        setClickable(true);
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setPressed(boolean pressed) {
        this.isPressed = pressed;
        invalidate();
    }

    @Override
    public boolean performClick() {
        super.performClick();
        return true;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        RectF rect = new RectF(0, 0, getWidth(), getHeight());
        float cornerRadius = 10f;

        if (isPressed) {
            paint.setColor(0xFF333333);
        } else {
            paint.setColor(0xFF000000);
        }

        canvas.drawRoundRect(rect, cornerRadius, cornerRadius, paint);

        if (note != null) {
            float textY = getHeight() - 50;
            canvas.drawText(note, getWidth() / 2, textY, textPaint);
        }
    }
}