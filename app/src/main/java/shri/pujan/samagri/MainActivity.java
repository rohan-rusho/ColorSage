package shri.pujan.samagri;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class MainActivity extends AppCompatActivity {

    private AppCompatButton btnPickColor, btnReset;
    private View viewColorPreview;
    private LinearLayout generatedPalette;
    private TextView textBaseColor;
    private int baseColor = Color.parseColor("#2D9CDB"); // Default base color

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPickColor = findViewById(R.id.btnPickColor);
        btnReset = findViewById(R.id.btnReset);
        viewColorPreview = findViewById(R.id.viewColorPreview);
        generatedPalette = findViewById(R.id.generatedPalette);
        textBaseColor = findViewById(R.id.textBaseColor);

        // Initial Palette
        updateColorPreview(baseColor);
        generatePalette(baseColor);

        btnPickColor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Example: Cycle between some base colors (replace with actual color picker logic)
                int[] colorOptions = {
                        Color.parseColor("#2D9CDB"),
                        Color.parseColor("#FF5733"),
                        Color.parseColor("#33FFBD"),
                        Color.parseColor("#FF33A6"),
                        Color.parseColor("#335BFF")
                };
                baseColor = colorOptions[(int)(Math.random() * colorOptions.length)];
                updateColorPreview(baseColor);
                generatePalette(baseColor);
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                baseColor = Color.parseColor("#2D9CDB");
                updateColorPreview(baseColor);
                generatePalette(baseColor);
            }
        });
    }

    private void updateColorPreview(int color) {
        viewColorPreview.setBackgroundColor(color);
    }

    // Generates harmonious palette (simple: complementary, analogous, triadic)
    private void generatePalette(int color) {
        generatedPalette.removeAllViews();

        int[] palette = getPaletteColors(color);

        float scale = getResources().getDisplayMetrics().density;
        int swatchSize = (int) (48 * scale + 0.5f);
        int margin = (int) (8 * scale + 0.5f);

        for (int paletteColor : palette) {
            View swatch = new View(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(swatchSize, swatchSize);
            params.setMargins(margin, 0, margin, 0);
            swatch.setLayoutParams(params);
            swatch.setBackgroundColor(paletteColor);
            generatedPalette.addView(swatch);
        }
    }

    // Generates palette colors (basic logic for demonstration)
    private int[] getPaletteColors(int color) {
        float[] hsv = new float[3];
        Color.colorToHSV(color, hsv);

        // Complementary
        float[] compHsv = hsv.clone();
        compHsv[0] = (compHsv[0] + 180) % 360;

        // Analogous
        float[] ana1 = hsv.clone();
        ana1[0] = (ana1[0] + 30) % 360;
        float[] ana2 = hsv.clone();
        ana2[0] = (ana2[0] + 330) % 360;

        // Triadic
        float[] tri1 = hsv.clone();
        tri1[0] = (tri1[0] + 120) % 360;
        float[] tri2 = hsv.clone();
        tri2[0] = (tri2[0] + 240) % 360;

        return new int[]{
                color,
                Color.HSVToColor(compHsv),
                Color.HSVToColor(ana1),
                Color.HSVToColor(ana2),
                Color.HSVToColor(tri1),
                Color.HSVToColor(tri2)
        };
    }
}