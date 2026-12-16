// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.utils.strings;

import lombok.Generated;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public final class StringsFormater
{
    public static List<String> center(final List<String> strings, final String charTo, final int borders) {
        final List<String> out = new ArrayList<String>();
        final int maxLength = getMaxLength(strings) + borders * 2;
        for (final String s : strings) {
            final int compensate = maxLength - s.length();
            if (compensate == 0) {
                out.add(s);
            }
            else {
                final StringBuilder sb = new StringBuilder();
                sb.append(charTo.repeat(compensate / 2));
                sb.append(s);
                sb.append(charTo.repeat(compensate / 2));
                if (compensate % 2 != 0) {
                    sb.append(charTo);
                }
                out.add(sb.toString());
            }
        }
        return out;
    }
    
    private static int getMaxLength(final List<String> strings) {
        int max = 0;
        for (final String string : strings) {
            if (string.length() > max) {
                max = string.length();
            }
        }
        return max;
    }
    
    @Generated
    private StringsFormater() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
