// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.task;

import java.util.Comparator;

public class TaskStateComparator implements Comparator<Task<?>>
{
    @Override
    public int compare(final Task<?> o1, final Task<?> o2) {
        final int ordinal1 = o1.getState().ordinal();
        final int ordinal2 = o2.getState().ordinal();
        return Integer.compare(ordinal1, ordinal2);
    }
}
