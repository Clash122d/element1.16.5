// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Bukkit;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class TrainingLevelStartEvent extends Event
{
    private static final HandlerList handlers;
    private final Player player;
    private final LevelRunner levelRunner;
    
    public static HandlerList getHandlerList() {
        return TrainingLevelStartEvent.handlers;
    }
    
    public TrainingLevelStartEvent(final Player player, final LevelRunner levelRunner) {
        super(!Bukkit.isPrimaryThread());
        this.player = player;
        this.levelRunner = levelRunner;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return TrainingLevelStartEvent.handlers;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public LevelRunner getLevelRunner() {
        return this.levelRunner;
    }
    
    static {
        handlers = new HandlerList();
    }
}
