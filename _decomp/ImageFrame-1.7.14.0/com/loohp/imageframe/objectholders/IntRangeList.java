// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.ArrayList;

public class IntRangeList extends ArrayList<IntRange>
{
    public boolean satisfies(final int value) {
        return this.stream().anyMatch(r -> r.satisfies(value));
    }
}
