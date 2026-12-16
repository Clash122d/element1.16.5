// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.special;

import ia.sh.org.apache.commons.math3.util.FastMath;

public class Erf
{
    private static final double X_CRIT = 0.4769362762044697;
    
    private Erf() {
    }
    
    public static double erf(final double n) {
        if (FastMath.abs(n) > 40.0) {
            return (n > 0.0) ? 1.0 : -1.0;
        }
        final double regularizedGammaP = Gamma.regularizedGammaP(0.5, n * n, 1.0E-15, 10000);
        return (n < 0.0) ? (-regularizedGammaP) : regularizedGammaP;
    }
    
    public static double erfc(final double n) {
        if (FastMath.abs(n) > 40.0) {
            return (n > 0.0) ? 0.0 : 2.0;
        }
        final double regularizedGammaQ = Gamma.regularizedGammaQ(0.5, n * n, 1.0E-15, 10000);
        return (n < 0.0) ? (2.0 - regularizedGammaQ) : regularizedGammaQ;
    }
    
    public static double erf(final double n, final double n2) {
        if (n > n2) {
            return -erf(n2, n);
        }
        return (n < -0.4769362762044697) ? ((n2 < 0.0) ? (erfc(-n2) - erfc(-n)) : (erf(n2) - erf(n))) : ((n2 > 0.4769362762044697 && n > 0.0) ? (erfc(n) - erfc(n2)) : (erf(n2) - erf(n)));
    }
    
    public static double erfInv(final double n) {
        final double v = -FastMath.log((1.0 - n) * (1.0 + n));
        double n3;
        if (v < 6.25) {
            final double n2 = v - 3.125;
            n3 = 1.6536545626831027 + (0.24015818242558962 + (-0.006033670871430149 + (-7.40702534166267E-4 + (1.8673420803405714E-4 + (-1.3882523362786469E-5 + (-1.3654692000834679E-6 + (4.2347877827932404E-7 + (-2.9070369957882005E-8 + (-4.112633980346984E-9 + (1.0512122733215323E-9 + (-5.415412054294628E-11 + (-1.2975133253453532E-11 + (2.6335093153082323E-12 + (-8.151934197605472E-14 + (-4.054566272975207E-14 + (6.637638134358324E-15 + (2.0972767875968562E-17 + (-1.333171662854621E-16 + (1.1157877678025181E-17 + (1.28584807152564E-18 + (-1.6850591381820166E-19 + -3.64441206401782E-21 * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2) * n2;
        }
        else if (v < 16.0) {
            final double n4 = FastMath.sqrt(v) - 3.25;
            n3 = 3.0838856104922208 + (1.0052589676941592 + (0.005370914553590064 + (-0.003751208507569241 + (0.002491442096107851 + (-0.0016882755560235047 + (9.532893797373805E-4 + (-3.550375203628475E-4 + (2.4031110387097894E-5 + (6.828485145957318E-5 + (-4.7318229009055734E-5 + (1.2475304481671779E-5 + (2.9234449089955446E-6 + (-4.013867526981546E-6 + (1.5027403968909828E-6 + (1.8239629214389228E-8 + (-2.7517406297064545E-7 + (9.075656193888539E-8 + 2.2137376921775787E-9 * n4) * n4) * n4) * n4) * n4) * n4) * n4) * n4) * n4) * n4) * n4) * n4) * n4) * n4) * n4) * n4) * n4) * n4;
        }
        else if (!Double.isInfinite(v)) {
            final double n5 = FastMath.sqrt(v) - 5.0;
            n3 = 4.849906401408584 + (1.0103004648645344 + (-1.3871931833623122E-4 + (-2.1503011930044477E-4 + (7.599527703001776E-5 + (-1.968177810553167E-5 + (4.526062597223154E-6 + (-9.9298272942317E-7 + (2.2900482228026655E-7 + (-6.771199775845234E-8 + (2.914795345090108E-8 + (-1.496002662714924E-8 + (7.61570120807834E-9 + (-3.789465440126737E-9 + (1.5076572693500548E-9 + (-2.555641816996525E-10 + -2.7109920616438573E-11 * n5) * n5) * n5) * n5) * n5) * n5) * n5) * n5) * n5) * n5) * n5) * n5) * n5) * n5) * n5) * n5;
        }
        else {
            n3 = Double.POSITIVE_INFINITY;
        }
        return n3 * n;
    }
    
    public static double erfcInv(final double n) {
        return erfInv(1.0 - n);
    }
}
