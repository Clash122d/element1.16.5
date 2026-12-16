// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi;

public interface MultiIdLoadOptions extends MultiLoadOptions
{
    boolean isSessionCheckingEnabled();
    
    boolean isSecondLevelCacheCheckingEnabled();
}
