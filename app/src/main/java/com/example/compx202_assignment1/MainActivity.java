package com.example.compx202_assignment1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void facilitiesToast(View view)
    {
        // User alert (toast)
        CharSequence text = "Opened facilities";
        int duration = Toast.LENGTH_SHORT;

        Toast toast = Toast.makeText(this /* MyActivity */, text, duration);
        toast.show();

        // Move to the details page and pass the type of details needed
        Intent intent = new Intent(this, DetailsActivity.class);

        intent.putExtra("detailsType", "facilities");

        startActivity(intent);
    }

    public void eventsToast(View view)
    {
        // User alert (toast)
        CharSequence text = "Opened events";
        int duration = Toast.LENGTH_SHORT;

        Toast toast = Toast.makeText(this /* MyActivity */, text, duration);
        toast.show();

        // Move to the details page and pass the type of details needed
        Intent intent = new Intent(this, DetailsActivity.class);

        intent.putExtra("detailsType", "events");

        startActivity(intent);
    }

    public void clubsToast(View view)
    {
        // User alert (toast)
        CharSequence text = "Opened clubs";
        int duration = Toast.LENGTH_SHORT;

        Toast toast = Toast.makeText(this /* MyActivity */, text, duration);
        toast.show();

        // Move to the details page and pass the type of details needed
        Intent intent = new Intent(this, DetailsActivity.class);

        intent.putExtra("detailsType", "clubs");

        startActivity(intent);
    }

    public void supportToast(View view)
    {
        // User alert (toast)
        CharSequence text = "Opened support";
        int duration = Toast.LENGTH_SHORT;

        Toast toast = Toast.makeText(this /* MyActivity */, text, duration);
        toast.show();

        // Move to the details page and pass the type of details needed
        Intent intent = new Intent(this, DetailsActivity.class);

        intent.putExtra("detailsType", "support");

        startActivity(intent);
    }
}

