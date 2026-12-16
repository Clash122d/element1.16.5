// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.event;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class TrainingStageCompleteEvent extends Event
{
    private static final HandlerList handlers;
    private final Player player;
    private final LevelRunner levelRunner;
    
    public static HandlerList getHandlerList() {
        return TrainingStageCompleteEvent.handlers;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return TrainingStageCompleteEvent.handlers;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public LevelRunner getLevelRunner() {
        return this.levelRunner;
    }
    
    @Generated
    public TrainingStageCompleteEvent(final Player player, final LevelRunner levelRunner) {
        this.player = player;
        this.levelRunner = levelRunner;
    }
    
    static {
        handlers = new HandlerList();
    }
}
