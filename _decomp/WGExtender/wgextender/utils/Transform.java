// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.utils;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class Transform
{
    public static <T, O> List<T> toList(final Iterable<O> list, final Function<T, O> transform) {
        final ArrayList<T> transformedlist = new ArrayList<T>();
        for (final O element : list) {
            transformedlist.add(transform.transform(element));
        }
        return transformedlist;
    }
    
    public static <T, O> List<T> toList(final O[] array, final Function<T, O> transform) {
        final ArrayList<T> transformedlist = new ArrayList<T>();
        for (final O element : array) {
            transformedlist.add(transform.transform(element));
        }
        return transformedlist;
    }
    
    public interface Function<T, O>
    {
        T transform(final O original);
    }
}
