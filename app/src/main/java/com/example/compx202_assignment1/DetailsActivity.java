package com.example.compx202_assignment1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class DetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.details_activity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Grabbing the intent from the previous activity
        Intent intent = getIntent();
        int typeIndex = intent.getIntExtra("detailsType", 0);

        // Grab the views to change
        ImageView pageLogo = (ImageView)findViewById(R.id.pageLogo);
        TextView bannerText = (TextView)findViewById(R.id.bannerText);
        TextView titleText = (TextView)findViewById(R.id.titleText);
        TextView mainText = (TextView)findViewById(R.id.mainText);


        // Find the image
        String[] imagesArray = getResources().getStringArray(R.array.string_array_images);
        String imageName = imagesArray[typeIndex];
        int imageID = getResources().getIdentifier(imageName, "drawable", getPackageName());
        pageLogo.setImageResource(imageID);

        // Find the text banner
        String[] bannerArray = getResources().getStringArray(R.array.string_array_banner);
        String bannerName = bannerArray[typeIndex];
        bannerText.setText(bannerName);

        // Find the title text
        String[] titleArray = getResources().getStringArray(R.array.string_array_titles);
        String titleName = titleArray[typeIndex];
        titleText.setText(titleName);

        // Find the main text
        String[] mainArray = getResources().getStringArray(R.array.string_array_content);
        String mainName = mainArray[typeIndex];
        mainText.setText(mainName);
    }
}