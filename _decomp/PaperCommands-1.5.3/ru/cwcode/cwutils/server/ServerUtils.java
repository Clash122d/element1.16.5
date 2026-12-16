// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.server;

import java.util.regex.Matcher;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import java.util.WeakHashMap;
import java.util.regex.Pattern;

public class ServerUtils
{
    private static final Pattern pattern;
    private static final WeakHashMap<String, Integer> weights;
    
    public static int getVersionWeight(final String version) {
        if (ServerUtils.weights.containsKey(version)) {
            return ServerUtils.weights.get(version);
        }
        final Matcher matcher = ServerUtils.pattern.matcher(version);
        if (!matcher.find()) {
            return 0;
        }
        final String[] data = matcher.group(1).split("\\.");
        int multiplier = 10000;
        int intVersion = 0;
        for (final String num : data) {
            if (!NumbersUtils.isInteger(num)) {
                return 0;
            }
            intVersion += Integer.parseInt(num) * Math.max(multiplier, 1);
            multiplier /= 100;
        }
        ServerUtils.weights.put(version, intVersion);
        return intVersion;
    }
    
    @Deprecated
    public static boolean isVersionBefore1_16_5() {
        return PaperServerUtils.isVersionBefore1_16_5();
    }
    
    @Deprecated
    public static boolean isVersionBeforeOrEqual1_12_2() {
        return PaperServerUtils.isVersionBeforeOrEqual1_12_2();
    }
    
    @Deprecated
    public static boolean isVersionGreater_1_16_5() {
        return PaperServerUtils.isVersionGreater("1.16.5");
    }
    
    @Deprecated
    public static boolean isVersionGreater(final String version) {
        return PaperServerUtils.isVersionGreater(version);
    }
    
    static {
        pattern = Pattern.compile("([\\d.]+)");
        weights = new WeakHashMap<String, Integer>();
    }
}
