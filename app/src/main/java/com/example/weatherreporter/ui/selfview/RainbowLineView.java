package com.example.weatherreporter.ui.selfview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;

public class RainbowLineView extends View {

    private Paint linePaint;
    private Paint circlePaint;
    private float[] dataPoints = {0.2f};

    public RainbowLineView(Context context) {
        super(context);
        init();
    }

    public RainbowLineView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        linePaint.setStyle(Paint.Style.STROKE);
        linePaint.setStrokeWidth(13);

        circlePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        circlePaint.setStyle(Paint.Style.FILL);
        circlePaint.setColor(Color.parseColor("#FEFEFE"));
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        int width = getWidth();
        int centerY = getHeight() / 2;

        LinearGradient gradient = new LinearGradient(
                0, centerY, width, centerY,
                new int[]{Color.parseColor("#009FFB"), // 蓝
                        Color.parseColor("#55D2CC"), // 青
                        Color.parseColor("#FBD449"), // 黄
                        Color.parseColor("#FEA736"), // 橙
                        Color.parseColor("#FE3F4F")}, // 红
                null, Shader.TileMode.CLAMP
        );
        linePaint.setShader(gradient);

        canvas.drawLine(0, centerY, width, centerY, linePaint);

        for (float value : dataPoints) {
            float x = value * width;
            canvas.drawCircle(x, centerY, 15, circlePaint);
        }
    }

    public void setDataPoints(float[] dataPoints) { // -50 -> 50 && 0 -> 5
        for(int i = 0; i < dataPoints.length; ++i) {
            if(dataPoints[i] > 0.97f) dataPoints[i] = 0.96f;
            else if(dataPoints[i] < 0.04f) dataPoints[i] = 0.04f;
        }
        this.dataPoints = dataPoints;
        invalidate();
    }
}

