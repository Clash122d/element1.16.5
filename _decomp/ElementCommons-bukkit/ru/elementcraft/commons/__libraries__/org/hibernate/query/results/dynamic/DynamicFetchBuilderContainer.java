// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;

public interface DynamicFetchBuilderContainer
{
    FetchBuilder findFetchBuilder(final String p0);
    
    DynamicFetchBuilderContainer addProperty(final String p0, final String p1);
    
    DynamicFetchBuilderContainer addProperty(final String p0, final String... p1);
    
    DynamicFetchBuilder addProperty(final String p0);
    
    void addFetchBuilder(final String p0, final FetchBuilder p1);
}
