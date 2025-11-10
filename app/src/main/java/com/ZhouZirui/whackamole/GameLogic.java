package com.ZhouZirui.whackamole;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameLogic {
    private static final long MOLE_DISPLAY_TIME = 1000; // 地鼠显示时间1秒
    private static final long GAME_DURATION = 30000;    // 游戏总时长30秒

    private int currentScore = 0;
    private int timeRemaining = 30;
    private int currentMoleIndex = -1;

    private final Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private final Random random;

    private final List<Mole> moles;
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private boolean isGameRunning = false;
    private final Context context;

    public GameLogic(Context context, List<ImageView> moleViews, TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.random = new Random();
        this.moleHandler = new Handler();

        // 初始化地鼠
        moles = new ArrayList<>();
        for (int i = 0; i < moleViews.size(); i++) {
            moles.add(new Mole(i, moleViews.get(i)));
        }

        // 设置点击监听器
        setupClickListeners();
    }

    public void startGame() {
        currentScore = 0;
        timeRemaining = 30;
        isGameRunning = true;

        updateScoreText();
        updateTimerText();

        // 启动地鼠循环
        startMoleLoop();

        // 启动游戏计时器
        startTimer();
    }

    private void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000);
                updateTimerText();
            }

            @Override
            public void onFinish() {
                endGame();
            }
        };
        gameTimer.start();
    }

    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (isGameRunning) {
                    showRandomMole();
                    moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
                }
            }
        };
        moleHandler.post(moleRunnable);
    }

    private void showRandomMole() {
        // 隐藏当前地鼠
        hideCurrentMole();

        // 显示新的随机地鼠
        currentMoleIndex = random.nextInt(moles.size());
        Mole mole = moles.get(currentMoleIndex);
        mole.setVisible(true);
    }

    private void hideCurrentMole() {
        if (currentMoleIndex != -1) {
            Mole mole = moles.get(currentMoleIndex);
            mole.setVisible(false);
        }
    }

    private void setupClickListeners() {
        for (int i = 0; i < moles.size(); i++) {
            final int index = i;
            moles.get(i).getImageView().setOnClickListener(v -> {
                if (isGameRunning && index == currentMoleIndex && moles.get(index).isVisible()) {
                    // 击中地鼠
                    currentScore++;
                    updateScoreText();
                    moles.get(index).setVisible(false);
                }
            });
        }
    }

    private void updateScoreText() {
        scoreTextView.setText(String.format("分数: %d", currentScore));
    }

    private void updateTimerText() {
        timerTextView.setText(String.format("时间: %d", timeRemaining));
    }

    private void endGame() {
        isGameRunning = false;
        if (moleHandler != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
        hideCurrentMole();

        // 跳转到玩家信息界面
        Intent intent = new Intent(context, PlayerActivity.class);
        intent.putExtra("score", currentScore);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);
    }

    public void stopGame() {
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        if (moleHandler != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
        isGameRunning = false;
    }
}