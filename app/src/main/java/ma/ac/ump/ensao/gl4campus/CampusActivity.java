package ma.ac.ump.ensao.gl4campus;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class CampusActivity extends AppCompatActivity {

    private static final String TAG = "TP1_LIFECYCLE";

    private void trace(String evenement) {
        Log.d(TAG, "CampusActivity : " + evenement);
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_campus);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        trace("onCreate");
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