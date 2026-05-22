package com.example.androidhistoryapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Android Versions");
        }

        ListView listView = findViewById(R.id.listView);

        ArrayList<AndroidVersion> versionList = new ArrayList<>();

        // 1. KUMPLETONG LISTAHAN - SWAK SA LAHAT NG FILE NAMES MO SA DRAWABLE FOLDER
        versionList.add(new AndroidVersion("Android 1.0", "Android 1.0 is the very first version of...", "Android 1.0 was Google's first Android release. Web browser support, camera support, Gmail accounts, Google Maps, and a YouTube application were among the basic capabilities.", R.drawable.android_1_0));
        versionList.add(new AndroidVersion("Android 1.1", "Android 1.1 had all the features that...", "Google released Android 1.1, which is the second version of the operating system. It included all of the features seen in the previous version, including 'Save attachments' and detailed caller ID options.", R.drawable.android_1_1));
        versionList.add(new AndroidVersion("Cupcake", "Cupcake introduced numerous...", "The tradition of Android version names started with the release of Android 1.5 Cupcake in early 2009. Cupcake brought a slew of improvements to the Android interface, including the first on-screen keyboard.", R.drawable.cupcake));
        versionList.add(new AndroidVersion("Donut", "Donut operate on a variety of different...", "Donut, Android 1.6, was introduced in the fall of 2009. Donut fixed key important holes in Android's core, including the OS's ability to function on a wide range of screen sizes and resolutions.", R.drawable.donut));
        versionList.add(new AndroidVersion("Eclair", "Eclair was its successor...", "Android 2.0 Eclair is an Android version based on the Linux kernel. Android 1.6 Donut was its predecessor, while Android 2.1 Eclair was its successor.", R.drawable.eclair));
        versionList.add(new AndroidVersion("Froyo", "Froyo operating system is the...", "Google's Android 2.2 Froyo operating system is the company's third major release. Google tried its best to update the OS with some much-needed updates as well as new features.", R.drawable.froyo));
        versionList.add(new AndroidVersion("Gingerbread", "Gingerbread in 2010, Android's first...", "With the introduction of Gingerbread in 2010, Android's first genuine visual identity came into prominence. Bright green had long been the color of Android's robot mascot.", R.drawable.gingerbread));
        versionList.add(new AndroidVersion("Honeycomb", "Honeycomb is unique in that it is...", "Honeycomb is unique in that it is a tablet-only operating system that, according to Google, will not be coming to smartphones. Physical buttons are no longer required.", R.drawable.honey_comb));
        versionList.add(new AndroidVersion("Ice Cream Sandwich", "Ice Cream Sandwich improves...", "Android 4.0 improves on the features that users love about Android, such as simple multitasking, rich alerts, customized home screens, resizable widgets, and deep interaction.", R.drawable.ice_cream_sandwich));
        versionList.add(new AndroidVersion("Jelly Bean", "Jelly Bean improves on the speed...", "Android 4.3 improves on the speed enhancements introduced in Jelly Bean, such as vsync timing, triple buffering, decreased touch latency, CPU input boost, and hardware-accelerated 2D graphics.", R.drawable.jelly_bean));
        versionList.add(new AndroidVersion("KitKat", "Android 4.4 KitKat is an Android version...", "Android 4.4 KitKat is an Android version. Android 4.3 Jellybean is its predecessor, while Android 5.0 Lollipop is its successor. KitKat aims to improve the overall user experience.", R.drawable.kitkat));
        versionList.add(new AndroidVersion("Lollipop", "With the introduction of Android 5.0...", "With the introduction of Android 5.0 Lollipop in the autumn of 2014, Google fundamentally revamped Android once more. Lollipop introduced the still-in-use Material Design standard.", R.drawable.lollipop));
        versionList.add(new AndroidVersion("Marshmallow", "Android 6.0 Marshmallow was...", "Android 6.0 Marshmallow was launched under the code name Android M during Google I/O 2015, and it is the successor to Android 5.1 Lollipop. It is accessible to developers as a preview.", R.drawable.marsmallow));
        versionList.add(new AndroidVersion("Nougat", "Google released Android Nougat...", "In 2016, Google released Android Nougat, which included a native split-screen mode, a new bundled-by-app notification system, and a Data Saver feature.", R.drawable.nougat));
        versionList.add(new AndroidVersion("Oreo", "It was also the first Android...", "Oreo was also the first Android version to include Project Treble, an ambitious effort to provide a modular base for Android's code in the hopes ng making it easier for device manufacturers to update software.", R.drawable.oreo));
        versionList.add(new AndroidVersion("Pie", "In August of 2018, the aroma...", "In August of 2018, the aroma of freshly baked Android Pie, also known as Android 9, filled the Android ecosystem. The most significant change in Pie was its hybrid gesture/button navigation system.", R.drawable.pie));

        // INAYOS DITO: Ginawang android10 (walang underscore) para tugma sa file mo!
        versionList.add(new AndroidVersion("Android 10", "Android environment has changed...", "The Android environment has changed dramatically since Android 10. The rebranding marks the end of the age of dessert names, as Google has now fully embraced gesture controls.", R.drawable.android10));

        versionList.add(new AndroidVersion("Android 11", "Android 11, which was released...", "Android 11, which was released in early September 2020, is a significant Android update both inside and outside. The most notable improvements in this version concern privacy.", R.drawable.android11));
        versionList.add(new AndroidVersion("Android 12", "Android 12 is our most personal...", "Android 12 is our most personal operating system ever, with dynamic color capabilities that change depending on your wallpaper and responsive motion that responds to your touch.", R.drawable.android12));

        // 2. I-setup ang Custom Adapter
        VersionAdapter adapter = new VersionAdapter(this, R.layout.list_item, versionList);
        listView.setAdapter(adapter);

        // 3. Set a Click Listener para sa Detail Screen
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                AndroidVersion selectedVersion = versionList.get(position);

                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("version_name", selectedVersion.getName());
                intent.putExtra("version_desc", selectedVersion.getFullDesc());
                intent.putExtra("version_image", selectedVersion.getImageResourceId());

                startActivity(intent);
            }
        });
    }
}