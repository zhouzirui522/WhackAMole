package com.ZhouZirui.whackamole;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        // 获取排行榜数据
        Leaderboard leaderboard = Leaderboard.getInstance();
        ArrayList<Player> topPlayers = leaderboard.getLeaderboard();

        // 更新UI显示前5名
        updateLeaderboardUI(topPlayers);
    }

    private void updateLeaderboardUI(ArrayList<Player> players) {
        // 头像ImageView的ID
        int[] avatarIds = {
                R.id.iv_leaderboard_avatar1, R.id.iv_leaderboard_avatar2,
                R.id.iv_leaderboard_avatar3, R.id.iv_leaderboard_avatar4,
                R.id.iv_leaderboard_avatar5
        };

        // 名字TextView的ID
        int[] nameIds = {
                R.id.tv_leaderboard_name1, R.id.tv_leaderboard_name2,
                R.id.tv_leaderboard_name3, R.id.tv_leaderboard_name4,
                R.id.tv_leaderboard_name5
        };

        // 分数TextView的ID
        int[] scoreIds = {
                R.id.tv_leaderboard_score1, R.id.tv_leaderboard_score2,
                R.id.tv_leaderboard_score3, R.id.tv_leaderboard_score4,
                R.id.tv_leaderboard_score5
        };

        // 更新前5名
        for (int i = 0; i < 5; i++) {
            ImageView avatarView = findViewById(avatarIds[i]);
            TextView nameView = findViewById(nameIds[i]);
            TextView scoreView = findViewById(scoreIds[i]);

            if (i < players.size()) {
                Player player = players.get(i);
                nameView.setText(player.getPlayerName());
                scoreView.setText(String.valueOf(player.getPlayerScore()));

                // 设置玩家头像
                Drawable avatar = player.getPlayerAvatar();
                if (avatar != null) {
                    avatarView.setImageDrawable(avatar);
                }
            } else {
                // 没有数据时显示默认内容
                nameView.setText("--");
                scoreView.setText("--");
                // 设置默认头像
                avatarView.setImageResource(getDefaultAvatarResource(i));
            }
        }
    }

    private int getDefaultAvatarResource(int rank) {
        // 根据排名返回不同的默认头像
        switch (rank) {
            case 0: return R.drawable.img_grey_mole;    // 第1名
            case 1: return R.drawable.img_blue_mole;     // 第2名
            case 2: return R.drawable.img_orange_mole;   // 第3名
            case 3: return R.drawable.img_green_mole;    // 第4名
            case 4: return R.drawable.img_pink_mole;     // 第5名
            default: return R.drawable.img_purple_mole;  // 默认
        }
    }
}