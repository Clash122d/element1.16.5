// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.List;
import java.util.function.ToDoubleFunction;
import java.util.Comparator;

public class aQ
{
    static String kd;
    
    public static int ak(String replaceAll) {
        replaceAll = replaceAll.replaceAll(aQ.kd, "");
        if (replaceAll.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(replaceAll);
        }
        catch (final NumberFormatException ex) {
            return 0;
        }
    }
    
    public static Comparator<String> cU() {
        return Comparator.comparingDouble((ToDoubleFunction<? super String>)aQ::ak);
    }
    
    public static List<String> e(final List<String> list) {
        list.sort(cU());
        return list;
    }
    
    static {
        aQ.kd = "[^\\d.]";
    }
}
