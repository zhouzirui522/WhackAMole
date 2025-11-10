package com.ZhouZirui.whackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        // 获取所有地鼠ImageView
        List<ImageView> moleViews = new ArrayList<>();
        int[] moleIds = {
                R.id.iv_mole_1, R.id.iv_mole_2, R.id.iv_mole_3,
                R.id.iv_mole_4, R.id.iv_mole_5, R.id.iv_mole_6,
                R.id.iv_mole_7, R.id.iv_mole_8, R.id.iv_mole_9
        };

        for (int id : moleIds) {
            ImageView moleView = findViewById(id);
            moleViews.add(moleView);
        }

        TextView scoreText = findViewById(R.id.tv_score_text);
        TextView timerText = findViewById(R.id.tv_timer_text);

        // 初始化游戏逻辑
        gameLogic = new GameLogic(this, moleViews, scoreText, timerText);
        gameLogic.startGame();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (gameLogic != null) {
            gameLogic.stopGame();
        }
    }
}