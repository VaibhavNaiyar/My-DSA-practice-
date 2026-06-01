package GreedyAlgo;

import java.util.Arrays;
import java.util.Collections;

// problem available of SPOJ
public class ChocolaProblem {
    public static void main(String[] args) {
        int n = 4, m = 6;
        Integer costVer[] = { 2, 1, 3, 1, 4 }; // m-1
        Integer costHor[] = { 4, 1, 2 }; // n-1

        Arrays.sort(costHor, Collections.reverseOrder());
        Arrays.sort(costVer, Collections.reverseOrder());

        int h = 0, v = 0; // h and v is ki me konsa horizontal cut or vertical cut lagane vala hu
        int hp = 1, vp = 1;// start me toh ek dairy milk hai naa
        int cost = 0;

        while (h < costHor.length && v < costVer.length) {
            if (costVer[v] <= costHor[h]) { // horizontal cut
                cost += (costHor[h] * vp); // horizontal cuts mare * kr diya pieces se
                hp++;
                h++;
            } else { // vertical cuts
                cost += (costVer[v] * hp);// vertical cuts mare * kr diya pieces se
                vp++;
                v++;
            }
        }

        // upar ke cuts hone ke baad jo bachega voh yaha pr katega

        while (h < costHor.length) {
            cost += (costHor[h] * vp);
            hp++;
            h++;
        }

        while (v < costVer.length) {
            cost += (costVer[v] * hp);
            vp++;
            v++;
        }

        System.out.println(" min cost of cuts = " + cost);
    }
}
