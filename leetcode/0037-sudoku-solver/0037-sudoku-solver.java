class Solution {
    private final int[] rows = new int[9];
    private final int[] cols = new int[9];
    private final int[] boxes = new int[9];
    private final List<int[]> emptyCells = new ArrayList<>();

    public void solveSudoku(char[][] board) {
        rows[0] = 0; // no-op guard for clarity; arrays start zeroed
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char ch = board[r][c];
                if (ch == '.') {
                    emptyCells.add(new int[]{r, c});
                } else {
                    int bit = 1 << (ch - '1');
                    int box = (r / 3) * 3 + (c / 3);
                    rows[r] |= bit;
                    cols[c] |= bit;
                    boxes[box] |= bit;
                }
            }
        }
        backtrack(board, 0);
    }

    private boolean backtrack(char[][] board, int filledCount) {
        if (filledCount == emptyCells.size()) {
            return true;
        }

        // Choose the unfilled cell with the fewest valid candidates (MRV).
        int bestIdx = -1;
        int bestMask = 0;
        int minOptions = 10;

        for (int i = 0; i < emptyCells.size(); i++) {
            int[] cell = emptyCells.get(i);
            int r = cell[0];
            int c = cell[1];
            if (board[r][c] != '.') {
                continue;
            }
            int box = (r / 3) * 3 + (c / 3);
            int used = rows[r] | cols[c] | boxes[box];
            int available = (~used) & 0x1FF; // 9-bit mask for digits 1..9
            int options = Integer.bitCount(available);

            if (options == 0) {
                return false; // Dead end: prune early
            }
            if (options < minOptions) {
                minOptions = options;
                bestIdx = i;
                bestMask = available;
                if (options == 1) {
                    break;
                }
            }
        }

        int[] target = emptyCells.get(bestIdx);
        int r = target[0];
        int c = target[1];
        int box = (r / 3) * 3 + (c / 3);

        int mask = bestMask;
        while (mask != 0) {
            int bit = mask & -mask; // lowest set bit
            int digit = Integer.numberOfTrailingZeros(bit);

            board[r][c] = (char) ('1' + digit);
            rows[r] |= bit;
            cols[c] |= bit;
            boxes[box] |= bit;

            if (backtrack(board, filledCount + 1)) {
                return true;
            }

            // Undo placement
            board[r][c] = '.';
            rows[r] ^= bit;
            cols[c] ^= bit;
            boxes[box] ^= bit;

            mask ^= bit;
        }

        return false;
    }
}