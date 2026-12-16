// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate;

import java.util.Arrays;

public interface GroupBy
{
    default GroupBy fieldNames(final String... names) {
        return new GroupParams(Arrays.asList(names));
    }
    
    GroupBy reducers(final Reducer... p0);
}
