// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio;

import java.util.Map;

public final class MappingUtil
{
    public static final String NS_SOURCE_FALLBACK = "source";
    public static final String NS_TARGET_FALLBACK = "target";
    
    private MappingUtil() {
    }
    
    public static String mapDesc(final String desc, final Map<String, String> clsMap) {
        return mapDesc(desc, 0, desc.length(), clsMap);
    }
    
    public static String mapDesc(final String desc, int start, final int end, final Map<String, String> clsMap) {
        StringBuilder ret = null;
        int clsStart;
        int clsEnd;
        for (int searchStart = start; (clsStart = desc.indexOf(76, searchStart)) >= 0; searchStart = clsEnd + 1) {
            clsEnd = desc.indexOf(59, clsStart + 1);
            if (clsEnd < 0) {
                throw new IllegalArgumentException();
            }
            final String cls = desc.substring(clsStart + 1, clsEnd);
            final String mappedCls = clsMap.get(cls);
            if (mappedCls != null) {
                if (ret == null) {
                    ret = new StringBuilder(end - start);
                }
                ret.append(desc, start, clsStart + 1);
                ret.append(mappedCls);
                start = clsEnd;
            }
        }
        if (ret == null) {
            return desc.substring(start, end);
        }
        ret.append(desc, start, end);
        return ret.toString();
    }
    
    static String[] toArray(final String s) {
        return (String[])((s != null) ? new String[] { s } : null);
    }
}
