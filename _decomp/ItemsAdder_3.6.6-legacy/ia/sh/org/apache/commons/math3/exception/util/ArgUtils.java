// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception.util;

import java.util.ArrayList;

public class ArgUtils
{
    private ArgUtils() {
    }
    
    public static Object[] flatten(final Object[] array) {
        final ArrayList list = new ArrayList();
        if (array != null) {
            for (final Object o : array) {
                if (o instanceof Object[]) {
                    final Object[] flatten = flatten((Object[])o);
                    for (int length2 = flatten.length, j = 0; j < length2; ++j) {
                        list.add(flatten[j]);
                    }
                }
                else {
                    list.add(o);
                }
            }
        }
        return list.toArray();
    }
}
