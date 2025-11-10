package com.ZhouZirui.whackamole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class PlayerActivity extends AppCompatActivity {

    private TextView tvPlayerScore;
    private EditText etPlayerName;
    private RadioGroup rgAvatar;
    private int finalScore;
    private Leaderboard leaderboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        // 初始化视图
        tvPlayerScore = findViewById(R.id.tv_playerscore);
        etPlayerName = findViewById(R.id.et_playername);
        rgAvatar = findViewById(R.id.rg_avatar);

        // 获取分数
        Intent intent = getIntent();
        finalScore = intent.getIntExtra("score", 0);
        tvPlayerScore.setText(String.format("得分: %d", finalScore));

        // 设置默认选择灰色头像
        RadioButton defaultRadioButton = findViewById(R.id.rb_grey);
        if (defaultRadioButton != null) {
            defaultRadioButton.setChecked(true);
        }

        // 获取排行榜实例
        leaderboard = Leaderboard.getInstance();
    }

    public void onClickSubmit(View view) {
        String playerName = etPlayerName.getText().toString().trim();
        if (playerName.isEmpty()) {
            playerName = "匿名玩家";
        }

        // 获取选择的头像
        Drawable avatar = getSelectedAvatarDrawable();

        // 创建玩家对象
        Player player = new Player(playerName, avatar, finalScore);

        // 更新排行榜
        leaderboard.updateLeaderboard(player);

        // 跳转到排行榜
        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);
        finish();
    }

    private Drawable getSelectedAvatarDrawable() {
        int selectedId = rgAvatar.getCheckedRadioButtonId();

        // 根据选择的RadioButton返回对应的头像
        if (selectedId == R.id.rb_grey) {
            return ContextCompat.getDrawable(this, R.drawable.img_grey_mole);
        } else if (selectedId == R.id.rb_blue) {
            return ContextCompat.getDrawable(this, R.drawable.img_blue_mole);
        } else if (selectedId == R.id.rb_orange) {
            return ContextCompat.getDrawable(this, R.drawable.img_orange_mole);
        } else if (selectedId == R.id.rb_green) {
            return ContextCompat.getDrawable(this, R.drawable.img_green_mole);
        } else if (selectedId == R.id.rb_purple) {
            return ContextCompat.getDrawable(this, R.drawable.img_purple_mole);
        } else if (selectedId == R.id.rb_pink) {
            return ContextCompat.getDrawable(this, R.drawable.img_pink_mole);
        } else {
            // 默认头像
            return ContextCompat.getDrawable(this, R.drawable.img_grey_mole);
        }
    }
}