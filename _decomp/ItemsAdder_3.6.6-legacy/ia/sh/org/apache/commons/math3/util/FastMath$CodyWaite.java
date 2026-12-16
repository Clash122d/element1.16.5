// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

class FastMath$CodyWaite
{
    private final int finalK;
    private final double finalRemA;
    private final double finalRemB;
    
    FastMath$CodyWaite(final double n) {
        int finalK = (int)(n * 0.6366197723675814);
        double finalRemA;
        double finalRemB;
        while (true) {
            final double n2 = -finalK * 1.570796251296997;
            final double n3 = n + n2;
            final double n4 = -(n3 - n - n2);
            final double n5 = -finalK * 7.549789948768648E-8;
            final double n6 = n3;
            final double n7 = n5 + n6;
            final double n8 = n4 + -(n7 - n6 - n5);
            final double n9 = -finalK * 6.123233995736766E-17;
            final double n10 = n7;
            finalRemA = n9 + n10;
            finalRemB = n8 + -(finalRemA - n10 - n9);
            if (finalRemA > 0.0) {
                break;
            }
            --finalK;
        }
        this.finalK = finalK;
        this.finalRemA = finalRemA;
        this.finalRemB = finalRemB;
    }
    
    int getK() {
        return this.finalK;
    }
    
    double getRemA() {
        return this.finalRemA;
    }
    
    double getRemB() {
        return this.finalRemB;
    }
}
