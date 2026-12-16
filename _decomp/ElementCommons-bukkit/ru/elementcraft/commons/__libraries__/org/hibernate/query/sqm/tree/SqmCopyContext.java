// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.NoParamSqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SimpleSqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

public interface SqmCopyContext
{
     <T> T getCopy(final T p0);
    
     <T> T registerCopy(final T p0, final T p1);
    
    @Incubating
    default boolean copyFetchedFlag() {
        return true;
    }
    
    @Incubating
    default SqmQuerySource getQuerySource() {
        return null;
    }
    
    default SqmCopyContext simpleContext() {
        return new SimpleSqmCopyContext();
    }
    
    default SqmCopyContext simpleContext(final SqmQuerySource querySource) {
        return new SimpleSqmCopyContext(querySource);
    }
    
    default SqmCopyContext noParamCopyContext() {
        return new NoParamSqmCopyContext();
    }
    
    default SqmCopyContext noParamCopyContext(final SqmQuerySource querySource) {
        return new NoParamSqmCopyContext(querySource);
    }
}
