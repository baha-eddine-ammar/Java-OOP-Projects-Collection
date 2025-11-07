public class Board {
    private char[][] b = new char[3][3];

    public Board() {
        for (int i=0;i<3;i++) for (int j=0;j<3;j++) b[i][j] = '-';
    }

    public boolean play(int r, int c, char p) {
        if (r<0||r>2||c<0||c>2) return false;
        if (b[r][c] != '-') return false;
        b[r][c] = p;
        return true;
    }

    public boolean isFull() {
        for (int i=0;i<3;i++) for (int j=0;j<3;j++) if (b[i][j]=='-') return false;
        return true;
    }

    public char checkWinner() {
        for (int i=0;i<3;i++) {
            if (b[i][0]==b[i][1] && b[i][1]==b[i][2] && b[i][0] != '-') return b[i][0];
            if (b[0][i]==b[1][i] && b[1][i]==b[2][i] && b[0][i] != '-') return b[0][i];
        }
        if (b[0][0]==b[1][1] && b[1][1]==b[2][2] && b[0][0] != '-') return b[0][0];
        if (b[0][2]==b[1][1] && b[1][1]==b[2][0] && b[0][2] != '-') return b[0][2];
        return '-';
    }

    public void print() {
        for (int i=0;i<3;i++) {
            for (int j=0;j<3;j++) System.out.print(b[i][j] + " ");
            System.out.println();
        }
    }
}
