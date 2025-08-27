package com.example.airplanetoggle;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView tv = new TextView(this);
        tv.setText("Đang bật / tắt chế độ máy bay...");
        tv.setTextSize(20);
        tv.setPadding(50, 200, 50, 200);
        setContentView(tv);

        Handler handler = new Handler();
        handler.postDelayed(() -> {
            tv.setText("Chờ 5s...");
            handler.postDelayed(this::finish, 5000);
        }, 5000);
    }
}
