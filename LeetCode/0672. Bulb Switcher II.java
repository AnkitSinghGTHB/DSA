class Solution {
    public int flipLights(int n, int presses) {
        //uh [0,0,0,0] arr for buttons ig
        //then maybe for each 1, we do the operations such
        if (presses == 0) return 1;
        if (n == 1) return 2;
        if (n == 2) {
            return presses == 1 ? 3 : 4;
        }
        //n >= 3
        if (presses == 1) return 4;
        if (presses == 2) return 7;
        return 8;
    }
}
