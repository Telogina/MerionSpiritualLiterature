
package com.merion.spiritualliterature;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.content.Intent;
import android.net.Uri;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(24, 30, 24, 30);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("መርዮን መንፈሳዊ ሥነ ጽሑፍ");
        title.setTextSize(25);
        title.setTextColor(Color.rgb(0, 100, 50));
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("የእውቀት ዓለም በእጅዎ");
        subtitle.setTextSize(18);
        subtitle.setTextColor(Color.DKGRAY);
        subtitle.setGravity(Gravity.CENTER);

        Button readButton = new Button(this);
        readButton.setText("መጽሐፍ አንብብ");

        readButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.setType("application/pdf");
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(intent, 100);
        });

        Button aboutButton = new Button(this);
        aboutButton.setText("ስለ መርዮን");

        aboutButton.setOnClickListener(v -> {
            new android.app.AlertDialog.Builder(this)
                .setTitle("ስለ መርዮን")
                .setMessage("የኦርቶዶክሳዊ መንፈሳዊ ሥነ ጽሑፍ ማንበቢያ መተግበሪያ።")
                .setPositiveButton("ዝጋ", null)
                .show();
        });

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(readButton);
        layout.addView(aboutButton);

        setContentView(layout);
    }
}
