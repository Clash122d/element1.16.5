// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterConfiguration;
import java.util.List;
import java.util.Map;

public interface Filterable
{
    void addFilter(final String p0, final String p1, final boolean p2, final Map<String, String> p3, final Map<String, String> p4);
    
    List<FilterConfiguration> getFilters();
}
