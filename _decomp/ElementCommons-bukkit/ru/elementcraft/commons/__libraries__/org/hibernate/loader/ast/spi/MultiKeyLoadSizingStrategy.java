// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi;

@FunctionalInterface
public interface MultiKeyLoadSizingStrategy
{
    int determineOptimalBatchLoadSize(final int p0, final int p1, final boolean p2);
}
