package com.userservice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Sudoku Validator Tests")
class SudokuTest {

    private Sudoku sudoku;

    @BeforeEach
    void setUp() {
        sudoku = new Sudoku();
    }

    // ── Valid Sudoku Boards ────────────────────────────────────────────────────

    @Test
    @DisplayName("Valid complete sudoku board")
    void testValidCompleteSudoku() {
        char[][] board = {
            {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
            {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
            {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
            {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
            {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
            {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
            {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
            {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
            {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        assertTrue(sudoku.isValidSudoku(board), "Valid sudoku board should return true");
    }

    @Test
    @DisplayName("Valid sparse sudoku board with many empty cells")
    void testValidSparseSudoku() {
        char[][] board = {
            {'1', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '2', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '3', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '4', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '5', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '6', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '7', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '8', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '9'}
        };
        assertTrue(sudoku.isValidSudoku(board), "Valid sparse sudoku should return true");
    }

    @Test
    @DisplayName("Empty sudoku board (all dots)")
    void testEmptySudokuBoard() {
        char[][] board = new char[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                board[i][j] = '.';
            }
        }
        assertTrue(sudoku.isValidSudoku(board), "Empty sudoku board should return true");
    }

    // ── Invalid Sudoku Boards - Row Violations ─────────────────────────────────

    @Test
    @DisplayName("Duplicate number in row")
    void testDuplicateInRow() {
        char[][] board = {
            {'5', '5', '.', '.', '7', '.', '.', '.', '.'},
            {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
            {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
            {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
            {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
            {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
            {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
            {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
            {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        assertFalse(sudoku.isValidSudoku(board), "Board with duplicate in row should return false");
    }

    @Test
    @DisplayName("Multiple duplicates in same row")
    void testMultipleDuplicatesInRow() {
        char[][] board = {
            {'1', '2', '3', '4', '5', '6', '7', '8', '1'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'}
        };
        assertFalse(sudoku.isValidSudoku(board), "Board with multiple duplicates in row should return false");
    }

    // ── Invalid Sudoku Boards - Column Violations ──────────────────────────────

    @Test
    @DisplayName("Duplicate number in column")
    void testDuplicateInColumn() {
        char[][] board = {
            {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
            {'5', '.', '.', '1', '9', '5', '.', '.', '.'},
            {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
            {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
            {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
            {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
            {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
            {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
            {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        assertFalse(sudoku.isValidSudoku(board), "Board with duplicate in column should return false");
    }

    @Test
    @DisplayName("Duplicate in last column")
    void testDuplicateInLastColumn() {
        char[][] board = {
            {'1', '.', '.', '.', '.', '.', '.', '.', '9'},
            {'.', '2', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '3', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '4', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '5', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '6', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '7', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '8', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '9'}
        };
        assertFalse(sudoku.isValidSudoku(board), "Board with duplicate in last column should return false");
    }

    // ── Invalid Sudoku Boards - 3x3 Box Violations ─────────────────────────────

    @Test
    @DisplayName("Duplicate number in 3x3 box (top-left)")
    void testDuplicateIn3x3BoxTopLeft() {
        char[][] board = {
            {'1', '2', '.', '.', '.', '.', '.', '.', '.'},
            {'3', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '1', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'}
        };
        assertFalse(sudoku.isValidSudoku(board), "Board with duplicate in top-left 3x3 box should return false");
    }

    @Test
    @DisplayName("Duplicate number in 3x3 box (center)")
    void testDuplicateIn3x3BoxCenter() {
        char[][] board = {
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '1', '2', '.', '.', '.', '.'},
            {'.', '.', '.', '3', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '1', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'}
        };
        assertFalse(sudoku.isValidSudoku(board), "Board with duplicate in center 3x3 box should return false");
    }

    @Test
    @DisplayName("Duplicate number in 3x3 box (bottom-right)")
    void testDuplicateIn3x3BoxBottomRight() {
        char[][] board = {
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '5', '6', '.'},
            {'.', '.', '.', '.', '.', '.', '7', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '5'}
        };
        assertFalse(sudoku.isValidSudoku(board), "Board with duplicate in bottom-right 3x3 box should return false");
    }

    // ── Edge Cases ─────────────────────────────────────────────────────────────

    @Test
    @DisplayName("All 9s in first row (valid pattern)")
    void testAllNinesFirstRow() {
        char[][] board = {
            {'9', '9', '9', '9', '9', '9', '9', '9', '9'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'}
        };
        assertFalse(sudoku.isValidSudoku(board), "Board with all 9s in first row should return false (duplicates)");
    }

    @Test
    @DisplayName("Diagonal pattern with 1-9")
    void testDiagonalPattern() {
        char[][] board = {
            {'1', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '2', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '3', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '4', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '5', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '6', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '7', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '8', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '9'}
        };
        assertTrue(sudoku.isValidSudoku(board), "Diagonal pattern should be valid (no duplicates in rows, cols, or boxes)");
    }

    @Test
    @DisplayName("Single cell with number")
    void testSingleCell() {
        char[][] board = new char[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                board[i][j] = '.';
            }
        }
        board[0][0] = '5';
        assertTrue(sudoku.isValidSudoku(board), "Board with single number should be valid");
    }

    @Test
    @DisplayName("Each row 1-9 without violating columns or boxes")
    void testValidRowPattern() {
        char[][] board = {
            {'1', '2', '3', '4', '5', '6', '7', '8', '9'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.', '.', '.'}
        };
        assertTrue(sudoku.isValidSudoku(board), "Valid row pattern should return true");
    }
}

