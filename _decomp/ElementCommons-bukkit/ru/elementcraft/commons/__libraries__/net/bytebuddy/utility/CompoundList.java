// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CompoundList
{
    private CompoundList() {
        throw new UnsupportedOperationException("This class is a utility class and not supposed to be instantiated");
    }
    
    public static <S> List<S> of(final S left, final List<? extends S> right) {
        if (right.isEmpty()) {
            return Collections.singletonList(left);
        }
        final List<S> list = new ArrayList<S>(1 + right.size());
        list.add(left);
        list.addAll(right);
        return list;
    }
    
    public static <S> List<S> of(final List<? extends S> left, final S right) {
        if (left.isEmpty()) {
            return Collections.singletonList(right);
        }
        final List<S> list = new ArrayList<S>(left.size() + 1);
        list.addAll(left);
        list.add(right);
        return list;
    }
    
    public static <S> List<S> of(final List<? extends S> left, final List<? extends S> right) {
        final List<S> list = new ArrayList<S>(left.size() + right.size());
        list.addAll(left);
        list.addAll(right);
        return list;
    }
    
    public static <S> List<S> of(final List<? extends S> left, final List<? extends S> middle, final List<? extends S> right) {
        final List<S> list = new ArrayList<S>(left.size() + middle.size() + right.size());
        list.addAll(left);
        list.addAll(middle);
        list.addAll(right);
        return list;
    }
}
