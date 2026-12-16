// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.user;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public interface MatchInfo
{
    String getName();
    
    @NotNull
    String getWinner();
    
    @NotNull
    String getLoser();
    
    @Nullable
    String getKit();
    
    long getCreation();
    
    long getDuration();
    
    double getHealth();
}
