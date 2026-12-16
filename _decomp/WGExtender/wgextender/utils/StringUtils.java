// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.utils;

import java.util.Arrays;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class StringUtils
{
    public static List<String> filterStartsWith(final String part, final List<String> all) {
        final ArrayList<String> result = new ArrayList<String>();
        for (final String element : all) {
            if (element.toLowerCase().startsWith(part.toLowerCase())) {
                result.add(element);
            }
        }
        return result;
    }
    
    public static List<String> filterStartsWith(final String part, final String[] all) {
        return filterStartsWith(part, Arrays.asList(all));
    }
}
