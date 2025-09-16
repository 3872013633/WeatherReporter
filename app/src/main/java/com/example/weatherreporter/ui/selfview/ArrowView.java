package com.example.weatherreporter.ui.selfview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class ArrowView extends View {

    Paint paint;
    float angle = 90;

    public ArrowView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        paint = new Paint();
        paint.setColor(Color.parseColor("#FEFEFE"));
        paint.setStrokeWidth(5);
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f;

        float radius = Math.min(getWidth(), getHeight()) / 2f;
        float endX = centerX + (float) (radius * Math.cos(Math.toRadians(angle)));
        float endY = centerY + (float) (radius * Math.sin(Math.toRadians(angle)));

        canvas.drawLine(centerX, centerY, endX, endY, paint);
    }

    public void setAngle(float angle) {
        this.angle = angle;
        invalidate();
    }
}
