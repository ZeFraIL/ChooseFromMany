package zeev.fraiman.choosefrommany;

import android.app.Dialog;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.VideoView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    Button bLVmain, bRVmain, bCCmain, bNavMain, bSideNavMain, bViewPagerMain, bWheelPickerMain, bListWithPickersMain, bCircularListMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bLVmain = findViewById(R.id.bLVmain);
        bRVmain = findViewById(R.id.bRVmain);
        bCCmain = findViewById(R.id.bCCmain);
        bNavMain = findViewById(R.id.bNavMain);
        bSideNavMain = findViewById(R.id.bSideNavMain);
        bViewPagerMain = findViewById(R.id.bViewPagerMain);
        bWheelPickerMain = findViewById(R.id.bWheelPickerMain);
        bListWithPickersMain = findViewById(R.id.bListWithPickersMain);
        bCircularListMain = findViewById(R.id.bCircularListMain);

        bLVmain.setOnClickListener(this);
        bRVmain.setOnClickListener(this);
        bCCmain.setOnClickListener(this);
        bNavMain.setOnClickListener(this);
        bSideNavMain.setOnClickListener(this);
        bViewPagerMain.setOnClickListener(this);
        bWheelPickerMain.setOnClickListener(this);
        bListWithPickersMain.setOnClickListener(this);
        bCircularListMain.setOnClickListener(this);

        // Show the video splash screen
        showVideoSplashScreen();
    }

    private void showVideoSplashScreen() {
        // Use a direct Dialog object for more control over the window
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE); // Removes the default title bar
        dialog.setContentView(R.layout.dialog_video_splash);
        dialog.setCancelable(false);

        // --- Make the dialog window fully custom and transparent ---
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent); // Make background transparent
            window.setLayout(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT); // Adjust to content size
            window.setGravity(Gravity.CENTER); // Ensure it's centered
        }
        // --------------------------------------------------------

        VideoView videoView = dialog.findViewById(R.id.videoViewSplash);
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.one_from_many;
        Uri uri = Uri.parse(videoPath);
        videoView.setVideoURI(uri);

        videoView.setOnCompletionListener(mp -> {
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
        });

        dialog.show();
        videoView.start();
    }

    @Override
    public void onClick(View v) {
        Intent intent = null;
        int id = v.getId();
        if (id == R.id.bLVmain) {
            intent = new Intent(this, ListViewSection.class);
        } else if (id == R.id.bRVmain) {
            intent = new Intent(this, RecyclerViewSection.class);
        } else if (id == R.id.bCCmain) {
            intent = new Intent(this, ChooseComponentsSection.class);
        } else if (id == R.id.bNavMain) {
            intent = new Intent(this, NavigationSection.class);
        } else if (id == R.id.bSideNavMain) {
            intent = new Intent(this, SideNavigationBar.class);
        } else if (id == R.id.bViewPagerMain) {
            intent = new Intent(this, ViewPagerActivity.class);
        } else if (id == R.id.bWheelPickerMain) {
            intent = new Intent(this, WheelPickerSection.class);
        } else if (id == R.id.bListWithPickersMain) {
            intent = new Intent(this, ListWithPickersActivity.class);
        } else if (id == R.id.bCircularListMain) {
            intent = new Intent(this, CircularListActivity.class);
        }

        if (intent != null) {
            startActivity(intent);
        }
    }
}
