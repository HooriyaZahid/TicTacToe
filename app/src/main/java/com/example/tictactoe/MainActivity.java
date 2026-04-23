package com.example.tictactoe;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Game board: 3x3, stores 'X', 'O', or ' '
    private char[][] board = new char[3][3];
    private char currentPlayer = 'X';
    private boolean gameActive = true;

    // UI elements
    private TextView tvStatus;
    private Button[][] buttons = new Button[3][3];
    private Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvStatus = findViewById(R.id.tv_status);
        btnReset = findViewById(R.id.btn_reset);

        // Link all buttons from the GridLayout
        buttons[0][0] = findViewById(R.id.btn_00);
        buttons[0][1] = findViewById(R.id.btn_01);
        buttons[0][2] = findViewById(R.id.btn_02);
        buttons[1][0] = findViewById(R.id.btn_10);
        buttons[1][1] = findViewById(R.id.btn_11);
        buttons[1][2] = findViewById(R.id.btn_12);
        buttons[2][0] = findViewById(R.id.btn_20);
        buttons[2][1] = findViewById(R.id.btn_21);
        buttons[2][2] = findViewById(R.id.btn_22);

        // Initialize board and click listeners
        initGame();

        btnReset.setOnClickListener(v -> resetGame());
    }

    private void initGame() {
        // Clear board array
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
                buttons[i][j].setText("");
                buttons[i][j].setEnabled(true);
                buttons[i][j].setOnClickListener(new CellClickListener(i, j));
            }
        }
        currentPlayer = 'X';
        gameActive = true;
        tvStatus.setText("Player X's turn");
        tvStatus.setBackgroundColor(getColor(R.color.dark_accent)); // optional color
    }

    // Inner class to handle clicks on each cell
    private class CellClickListener implements View.OnClickListener {
        int row, col;

        CellClickListener(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public void onClick(View v) {
            if (!gameActive) return;
            if (board[row][col] != ' ') return; // already occupied

            // Place the move
            board[row][col] = currentPlayer;
            buttons[row][col].setText(String.valueOf(currentPlayer));

            // Check for win or draw
            if (checkWin(row, col)) {
                tvStatus.setText("Player " + currentPlayer + " wins! ✨");
                gameActive = false;
                disableAllButtons();
                return;
            }

            if (isDraw()) {
                tvStatus.setText("It's a draw... 📜");
                gameActive = false;
                return;
            }

            // Switch player
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            tvStatus.setText("Player " + currentPlayer + "'s turn");
        }
    }

    private boolean checkWin(int row, int col) {
        char symbol = board[row][col];

        // Check row
        if (board[row][0] == symbol && board[row][1] == symbol && board[row][2] == symbol)
            return true;
        // Check column
        if (board[0][col] == symbol && board[1][col] == symbol && board[2][col] == symbol)
            return true;
        // Check main diagonal
        if (row == col && board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol)
            return true;
        // Check anti-diagonal
        if (row + col == 2 && board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)
            return true;

        return false;
    }

    private boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') return false;
            }
        }
        return true;
    }

    private void disableAllButtons() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setEnabled(false);
            }
        }
    }

    private void resetGame() {
        initGame();
    }
}