package com.example.weatherreporter.ui.selfview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;

public class RainbowCircleView extends View{
    private Paint linePaint;
    private Paint circlePaint;
    private float[] dataPoints = {0.2f};

    public RainbowCircleView(Context context) {
        super(context);
        init();
    }

    public RainbowCircleView(Context context, AttributeSet attrs) {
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

        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f;
        float radius = Math.min(getWidth(), getHeight()) / 2f - linePaint.getStrokeWidth();

        RectF oval = new RectF(
                centerX - radius,
                centerY - radius,
                centerX + radius,
                centerY + radius
        );

        float startAngle = 150f;
        float sweepAngle = 240f;

        SweepGradient sweepGradient = new SweepGradient(centerX, centerY,
                new int[]{
                        Color.parseColor("#009FFB"), // 蓝
                        Color.parseColor("#55D2CC"), // 青
                        Color.parseColor("#FBD449"), // 黄
                        Color.parseColor("#FEA736"), // 橙
                        Color.parseColor("#FE3F4F"), // 红
                        Color.parseColor("#FEFEFE"),
                        Color.parseColor("#FEFEFE"),
                },
                null);

        Matrix matrix = new Matrix();
        matrix.setRotate(startAngle, centerX, centerY); // 旋转渐变起点
        sweepGradient.setLocalMatrix(matrix);
        linePaint.setShader(sweepGradient);

        canvas.drawArc(oval, startAngle, sweepAngle, false, linePaint);

        for (float value : dataPoints) {
            float angle = startAngle + value * sweepAngle;
            float rad = (float) Math.toRadians(angle);
            float x = centerX + radius * (float) Math.cos(rad);
            float y = centerY + radius * (float) Math.sin(rad);
            canvas.drawCircle(x, y, 15, circlePaint);
        }
    }

    public void setDataPoints(float[] dataPoints) {
        for(int i = 0; i < dataPoints.length; ++i) {
            if(dataPoints[i] > 0.96f) dataPoints[i] = 0.96f;
            else if(dataPoints[i] < 0.04f) dataPoints[i] = 0.04f;
        }
        this.dataPoints = dataPoints;
        invalidate();
    }
}
