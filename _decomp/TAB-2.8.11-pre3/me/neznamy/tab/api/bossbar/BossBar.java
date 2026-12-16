// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.api.bossbar;

public interface BossBar
{
    String getName();
    
    int getEntityId();
    
    void setTitle(final String p0);
    
    void setProgress(final String p0);
    
    void setProgress(final float p0);
    
    void setColor(final String p0);
    
    void setColor(final BarColor p0);
    
    void setStyle(final String p0);
    
    void setStyle(final BarStyle p0);
}
