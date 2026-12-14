package ma.ac.ump.ensao.gl4campus;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.content.Intent;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    private static final String TAG = "TP1_LIFECYCLE";



    private void trace(String evenement) {
        Log.d(TAG, "MainActivity : " + evenement);
    }

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        trace("onCreate");
        /*
        findViewById(R.id.btnInfos).setOnClickListener(v ->
                startActivity(new Intent(this, InfoActivity.class)));
        */
        findViewById(R.id.btnCampus).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CampusActivity.class);
            startActivity(intent);
        });
    }


    @Override protected void onStart() {
        super.onStart(); trace("onStart");
    }
    @Override protected void onResume() {
        super.onResume(); trace("onResume");
    }
    @Override protected void onPause() {
        trace("onPause"); super.onPause();
    }
    @Override protected void onStop() {
        trace("onStop"); super.onStop();
    }
    @Override protected void onRestart() {
        super.onRestart(); trace("onRestart");
    }
    @Override protected void onDestroy() {
        trace("onDestroy"); super.onDestroy();
    }
}