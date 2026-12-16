// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity;

import java.text.DecimalFormatSymbols;
import java.util.HashMap;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Map;

public class JumpHelper
{
    public static final Map<String, Double> JUMP_MAP;
    public static final DecimalFormat JUMP_FORMAT;
    
    public static void calcJumpMap() {
        final DecimalFormat df = new DecimalFormat("#.###");
        df.setRoundingMode(RoundingMode.FLOOR);
        int blocks = 0;
        double x = 0.0;
        while (blocks <= 100) {
            final double y = calcJumpHeight(x);
            final String format = df.format(y - blocks / 10.0);
            if (format.equals("0")) {
                JumpHelper.JUMP_MAP.put("" + blocks / 10.0, x);
                ++blocks;
            }
            x += 1.0E-6;
        }
    }
    
    public static double calcJumpHeight(final double x) {
        return -0.1817584952 * (x * x * x) + 3.689713992 * (x * x) + 2.128599134 * x - 0.343930367;
    }
    
    static {
        JUMP_MAP = new HashMap<String, Double>();
        JUMP_FORMAT = new DecimalFormat("#.0");
        final DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setDecimalSeparator('.');
        JumpHelper.JUMP_FORMAT.setRoundingMode(RoundingMode.FLOOR);
        JumpHelper.JUMP_FORMAT.setGroupingUsed(false);
        JumpHelper.JUMP_FORMAT.setDecimalFormatSymbols(symbols);
        JumpHelper.JUMP_MAP.put("0.0", 0.13170400000011104);
        JumpHelper.JUMP_MAP.put("0.1", 0.16291700000014225);
        JumpHelper.JUMP_MAP.put("0.2", 0.19214500000017148);
        JumpHelper.JUMP_MAP.put("0.3", 0.21973000000019907);
        JumpHelper.JUMP_MAP.put("0.4", 0.24592700000022527);
        JumpHelper.JUMP_MAP.put("0.5", 0.27093199999966927);
        JumpHelper.JUMP_MAP.put("0.6", 0.29489799999902805);
        JumpHelper.JUMP_MAP.put("0.7", 0.31794699999841136);
        JumpHelper.JUMP_MAP.put("0.8", 0.3401799999978165);
        JumpHelper.JUMP_MAP.put("0.9", 0.36167999999724126);
        JumpHelper.JUMP_MAP.put("1.0", 0.38251799999668373);
        JumpHelper.JUMP_MAP.put("1.1", 0.40275299999614234);
        JumpHelper.JUMP_MAP.put("1.2", 0.4224359999956157);
        JumpHelper.JUMP_MAP.put("1.3", 0.44161199999510264);
        JumpHelper.JUMP_MAP.put("1.4", 0.46031899999460213);
        JumpHelper.JUMP_MAP.put("1.5", 0.47859099999411325);
        JumpHelper.JUMP_MAP.put("1.6", 0.4964589999936352);
        JumpHelper.JUMP_MAP.put("1.7", 0.5139489999939415);
        JumpHelper.JUMP_MAP.put("1.8", 0.5310859999944343);
        JumpHelper.JUMP_MAP.put("1.9", 0.5478899999949175);
        JumpHelper.JUMP_MAP.put("2.0", 0.5643809999953917);
        JumpHelper.JUMP_MAP.put("2.1", 0.5805759999958574);
        JumpHelper.JUMP_MAP.put("2.2", 0.5964929999963151);
        JumpHelper.JUMP_MAP.put("2.3", 0.6121449999967652);
        JumpHelper.JUMP_MAP.put("2.4", 0.6275459999972081);
        JumpHelper.JUMP_MAP.put("2.5", 0.642707999997644);
        JumpHelper.JUMP_MAP.put("2.6", 0.6576419999980735);
        JumpHelper.JUMP_MAP.put("2.7", 0.6723589999984967);
        JumpHelper.JUMP_MAP.put("2.8", 0.6868689999989139);
        JumpHelper.JUMP_MAP.put("2.9", 0.7011799999993255);
        JumpHelper.JUMP_MAP.put("3.0", 0.7153019999997315);
        JumpHelper.JUMP_MAP.put("3.1", 0.7292410000001324);
        JumpHelper.JUMP_MAP.put("3.2", 0.7430050000005282);
        JumpHelper.JUMP_MAP.put("3.3", 0.7566010000009191);
        JumpHelper.JUMP_MAP.put("3.4", 0.7700350000013054);
        JumpHelper.JUMP_MAP.put("3.5", 0.7833130000016872);
        JumpHelper.JUMP_MAP.put("3.6", 0.7964410000020647);
        JumpHelper.JUMP_MAP.put("3.7", 0.8094240000024381);
        JumpHelper.JUMP_MAP.put("3.8", 0.8222680000028074);
        JumpHelper.JUMP_MAP.put("3.9", 0.8349760000031728);
        JumpHelper.JUMP_MAP.put("4.0", 0.8475530000035345);
        JumpHelper.JUMP_MAP.put("4.1", 0.8600040000038925);
        JumpHelper.JUMP_MAP.put("4.2", 0.8723330000042471);
        JumpHelper.JUMP_MAP.put("4.3", 0.8845430000045982);
        JumpHelper.JUMP_MAP.put("4.4", 0.896637000004946);
        JumpHelper.JUMP_MAP.put("4.5", 0.9086200000052905);
        JumpHelper.JUMP_MAP.put("4.6", 0.920495000005632);
        JumpHelper.JUMP_MAP.put("4.7", 0.9322640000059704);
        JumpHelper.JUMP_MAP.put("4.8", 0.9439300000063059);
        JumpHelper.JUMP_MAP.put("4.9", 0.9554980000066385);
        JumpHelper.JUMP_MAP.put("5.0", 0.9669680000069684);
        JumpHelper.JUMP_MAP.put("5.1", 0.9783440000072955);
        JumpHelper.JUMP_MAP.put("5.2", 0.98962800000762);
        JumpHelper.JUMP_MAP.put("5.3", 1.0008230000078504);
        JumpHelper.JUMP_MAP.put("5.4", 1.0119310000069366);
        JumpHelper.JUMP_MAP.put("5.5", 1.0229530000060298);
        JumpHelper.JUMP_MAP.put("5.6", 1.0338930000051298);
        JumpHelper.JUMP_MAP.put("5.7", 1.0447520000042365);
        JumpHelper.JUMP_MAP.put("5.8", 1.0555310000033498);
        JumpHelper.JUMP_MAP.put("5.9", 1.0662340000024693);
        JumpHelper.JUMP_MAP.put("6.0", 1.076861000001595);
        JumpHelper.JUMP_MAP.put("6.1", 1.0874140000007269);
        JumpHelper.JUMP_MAP.put("6.2", 1.0978959999998645);
        JumpHelper.JUMP_MAP.put("6.3", 1.108306999999008);
        JumpHelper.JUMP_MAP.put("6.4", 1.1186489999981573);
        JumpHelper.JUMP_MAP.put("6.5", 1.128922999997312);
        JumpHelper.JUMP_MAP.put("6.6", 1.1391319999964722);
        JumpHelper.JUMP_MAP.put("6.7", 1.1492749999956378);
        JumpHelper.JUMP_MAP.put("6.8", 1.1593559999948084);
        JumpHelper.JUMP_MAP.put("6.9", 1.1693739999939843);
        JumpHelper.JUMP_MAP.put("7.0", 1.179331999993165);
        JumpHelper.JUMP_MAP.put("7.1", 1.1892289999923509);
        JumpHelper.JUMP_MAP.put("7.2", 1.1990689999915414);
        JumpHelper.JUMP_MAP.put("7.3", 1.2088509999907366);
        JumpHelper.JUMP_MAP.put("7.4", 1.2185769999899365);
        JumpHelper.JUMP_MAP.put("7.5", 1.228247999989141);
        JumpHelper.JUMP_MAP.put("7.6", 1.2378639999883498);
        JumpHelper.JUMP_MAP.put("7.7", 1.2474269999875631);
        JumpHelper.JUMP_MAP.put("7.8", 1.2569389999867806);
        JumpHelper.JUMP_MAP.put("7.9", 1.2663979999860024);
        JumpHelper.JUMP_MAP.put("8.0", 1.2758079999852283);
        JumpHelper.JUMP_MAP.put("8.1", 1.2851679999844583);
        JumpHelper.JUMP_MAP.put("8.2", 1.2944789999836923);
        JumpHelper.JUMP_MAP.put("8.3", 1.3037429999829302);
        JumpHelper.JUMP_MAP.put("8.4", 1.312958999982172);
        JumpHelper.JUMP_MAP.put("8.5", 1.3221289999814176);
        JumpHelper.JUMP_MAP.put("8.6", 1.331253999980667);
        JumpHelper.JUMP_MAP.put("8.7", 1.34033399997992);
        JumpHelper.JUMP_MAP.put("8.8", 1.3493709999791765);
        JumpHelper.JUMP_MAP.put("8.9", 1.3583639999784367);
        JumpHelper.JUMP_MAP.put("9.0", 1.3673139999777004);
        JumpHelper.JUMP_MAP.put("9.1", 1.3762219999769676);
        JumpHelper.JUMP_MAP.put("9.2", 1.3850889999762381);
        JumpHelper.JUMP_MAP.put("9.3", 1.393915999975512);
        JumpHelper.JUMP_MAP.put("9.4", 1.4027019999747892);
        JumpHelper.JUMP_MAP.put("9.5", 1.4114489999740696);
        JumpHelper.JUMP_MAP.put("9.6", 1.4201579999733531);
        JumpHelper.JUMP_MAP.put("9.7", 1.4288279999726399);
        JumpHelper.JUMP_MAP.put("9.8", 1.4374599999719297);
        JumpHelper.JUMP_MAP.put("9.9", 1.4460549999712227);
        JumpHelper.JUMP_MAP.put("10.0", 1.4546129999705186);
    }
}
