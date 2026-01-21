package com.example.piano;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

public class WhiteKey extends View {
    private Paint paint;
    private Paint textPaint;
    private String note;
    private boolean isPressed = false;

    public WhiteKey(Context context) {
        super(context);
        init();
    }

    public WhiteKey(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint = new Paint();
        paint.setColor(0xFFFFFFFF);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);

        textPaint = new Paint();
        textPaint.setColor(0xFF000000);
        textPaint.setTextSize(45);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setAntiAlias(true);

        // Важно для accessibility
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
        float cornerRadius = 15f;

        if (isPressed) {
            paint.setColor(0xFFE0E0E0);
        } else {
            paint.setColor(0xFFFFFFFF);
        }

        canvas.drawRoundRect(rect, cornerRadius, cornerRadius, paint);

        paint.setColor(0xFFCCCCCC);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2);
        canvas.drawRoundRect(rect, cornerRadius, cornerRadius, paint);
        paint.setStyle(Paint.Style.FILL);

        if (note != null) {
            float textY = getHeight() - 80;
            canvas.drawText(note, getWidth() / 2, textY, textPaint);
        }
    }
}