// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.storage;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;

public interface PlayerStorage
{
    boolean setup(final AnimatedScoreboard p0);
    
    boolean isValid(final AnimatedScoreboard p0);
    
    boolean exists(final AnimatedScoreboard p0);
    
    CompletableFuture<Boolean> isScoreboardEnabled(final UUID p0);
    
    void setScoreboardEnabled(final UUID p0, final boolean p1);
    
    void close();
    
    Map<UUID, Boolean> clearAll(final AnimatedScoreboard p0);
    
    void importAll(final Map<UUID, Boolean> p0);
}
