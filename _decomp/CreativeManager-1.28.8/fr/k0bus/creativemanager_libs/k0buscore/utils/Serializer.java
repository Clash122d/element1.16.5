// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.utils;

import java.util.Iterator;
import java.util.stream.IntStream;
import java.util.ArrayList;
import java.util.List;

public class Serializer
{
    public static int[] readIntArray(final List<?> objectList) {
        int i = 0;
        final List<Integer> values = new ArrayList<Integer>();
        for (final Object o : objectList) {
            if (o instanceof Integer) {
                values.add((int)o);
            }
            else if (o instanceof String) {
                final String[] args = ((String)o).split("-");
                if (args.length >= 2) {
                    final int n0 = Integer.parseInt(args[0]);
                    final int n2 = Integer.parseInt(args[1]) + 1;
                    for (final int n3 : IntStream.range(n0, n2).toArray()) {
                        values.add(n3);
                        ++i;
                    }
                    continue;
                }
            }
            ++i;
        }
        return values.stream().mapToInt(Integer::intValue).toArray();
    }
}
