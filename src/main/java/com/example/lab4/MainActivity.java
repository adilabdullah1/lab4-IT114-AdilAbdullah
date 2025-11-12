package com.example.lab4;

import androidx.appcompat.app.AppCompatActivity;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.view.SimpleDraweeView;

public class MainActivity extends AppCompatActivity {

    private SimpleDraweeView imageArea;
    private EditText urlInput;
    private Button displayButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Fresco.initialize(this);
        setContentView(R.layout.activity_main);

        imageArea = findViewById(R.id.image_area);
        urlInput = findViewById(R.id.url_input);
        displayButton = findViewById(R.id.display_button);

        displayButton.setOnClickListener(v -> {
            String url = urlInput.getText().toString().trim();
            if (!url.isEmpty()) {
                Uri uri = Uri.parse(url);
                imageArea.setImageURI(uri);
            }
        });
    }
}
