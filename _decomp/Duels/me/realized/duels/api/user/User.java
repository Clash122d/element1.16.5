// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.user;

import me.realized.duels.api.kit.Kit;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;

public interface User
{
    @NotNull
    UUID getUuid();
    
    @NotNull
    String getName();
    
    int getWins();
    
    void setWins(final int p0);
    
    int getLosses();
    
    void setLosses(final int p0);
    
    boolean canRequest();
    
    void setRequests(final boolean p0);
    
    @NotNull
    List<MatchInfo> getMatches();
    
    int getRating();
    
    @Deprecated
    int getRating(@NotNull final Kit p0);
    
    void resetRating();
    
    @Deprecated
    void resetRating(@NotNull final Kit p0);
    
    void reset();
}
