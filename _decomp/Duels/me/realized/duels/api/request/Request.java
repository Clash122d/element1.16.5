// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.request;

import me.realized.duels.api.arena.Arena;
import org.jetbrains.annotations.Nullable;
import me.realized.duels.api.kit.Kit;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;

public interface Request
{
    @NotNull
    UUID getSender();
    
    @NotNull
    UUID getTarget();
    
    @Nullable
    Kit getKit();
    
    @Nullable
    Arena getArena();
    
    boolean canBetItems();
    
    int getBet();
}
