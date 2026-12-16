// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.data.level;

import lombok.Generated;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.arena.ArenaSession;
import org.bukkit.entity.Player;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelRunnerService;

public class LevelRunner
{
    private static LevelRunnerService levelRunnerService;
    private final Level level;
    private final Player player;
    private LifeCycleStage lifeCycleStage;
    private ArenaSession arenaSession;
    private Stage<? extends Level> stage;
    
    public boolean isRegistered() {
        return this.getLifeCycleStage() == LifeCycleStage.REGISTERED;
    }
    
    public boolean canRegister() {
        return this.getLifeCycleStage() == LifeCycleStage.NONE && !LevelRunner.levelRunnerService.hasRunner(this.player);
    }
    
    public void register() {
        LevelRunner.levelRunnerService.register(this);
    }
    
    public void complete() {
        LevelRunner.levelRunnerService.completeRunner(this.getPlayer());
    }
    
    public void giveReward() {
        LevelRunner.levelRunnerService.giveReward(this.getPlayer());
    }
    
    public void remove() {
        LevelRunner.levelRunnerService.removeRunner(this.getPlayer());
    }
    
    @Generated
    public Level getLevel() {
        return this.level;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public LifeCycleStage getLifeCycleStage() {
        return this.lifeCycleStage;
    }
    
    @Generated
    public ArenaSession getArenaSession() {
        return this.arenaSession;
    }
    
    @Generated
    public Stage<? extends Level> getStage() {
        return this.stage;
    }
    
    @Generated
    public void setLifeCycleStage(final LifeCycleStage lifeCycleStage) {
        this.lifeCycleStage = lifeCycleStage;
    }
    
    @Generated
    public void setArenaSession(final ArenaSession arenaSession) {
        this.arenaSession = arenaSession;
    }
    
    @Generated
    public void setStage(final Stage<? extends Level> stage) {
        this.stage = stage;
    }
    
    @Generated
    public LevelRunner(final Level level, final Player player) {
        this.lifeCycleStage = LifeCycleStage.NONE;
        this.level = level;
        this.player = player;
    }
}
