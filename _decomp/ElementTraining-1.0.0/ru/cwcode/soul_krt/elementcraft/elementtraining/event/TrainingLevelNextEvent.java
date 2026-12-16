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

public class TrainingLevelNextEvent extends Event
{
    private static final HandlerList handlers;
    private final Player player;
    private final LevelRunner nextLevelRunner;
    
    public static HandlerList getHandlerList() {
        return TrainingLevelNextEvent.handlers;
    }
    
    @NotNull
    public HandlerList getHandlers() {
        return TrainingLevelNextEvent.handlers;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public LevelRunner getNextLevelRunner() {
        return this.nextLevelRunner;
    }
    
    @Generated
    public TrainingLevelNextEvent(final Player player, final LevelRunner nextLevelRunner) {
        this.player = player;
        this.nextLevelRunner = nextLevelRunner;
    }
    
    static {
        handlers = new HandlerList();
    }
}
