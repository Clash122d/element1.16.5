// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects;

import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.DisplaySlot;
import me.jasperjh.animatedscoreboard.enums.ScoreboardState;
import me.jasperjh.animatedscoreboard.objects.trigger.Trigger;
import me.jasperjh.animatedscoreboard.objects.trigger.PlayerScoreboardTriggerTemplate;
import me.jasperjh.animatedscoreboard.enums.WorldOption;
import org.bukkit.World;
import me.jasperjh.animatedscoreboard.objects.trigger.PlayerTriggerScoreboard;
import java.util.logging.Level;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.core.PlayerScoreboardHandler;

public class ScoreboardPlayer
{
    private final PlayerScoreboardHandler scoreboardHandler;
    private final ScoreboardImplementation implementation;
    private final Player player;
    private final String objectiveName;
    private PlayerScoreboard scoreboard;
    private long ticksLeft;
    private boolean awaitingRemoval;
    private boolean scoreboardEnabled;
    private PlayerScoreboardTemplate nextScoreboard;
    private final AtomicBoolean initializing;
    private boolean paused;
    
    public ScoreboardPlayer(final AnimatedScoreboard plugin, final Player player) {
        this.scoreboardHandler = plugin.getScoreboardHandler();
        this.implementation = plugin.getScoreboardImplementation();
        this.player = player;
        String tempScoreboardName = player.getPlayer().getName() + "-SB";
        if (tempScoreboardName.length() >= 16) {
            tempScoreboardName = tempScoreboardName.substring(15);
        }
        this.objectiveName = tempScoreboardName;
        plugin.getPlayerStorage().isScoreboardEnabled(player.getUniqueId()).exceptionally(exception -> {
            plugin.getLogger().log(Level.SEVERE, "Something went wrong when trying to load the scoreboard enabled status", exception);
            return Boolean.valueOf(true);
        }).thenAccept(enabled -> this.scoreboardEnabled = enabled);
        this.initializing = new AtomicBoolean(false);
    }
    
    public void setScoreboardEnabled(final boolean enabled) {
        this.scoreboardEnabled = enabled;
    }
    
    public void enableScoreboard() {
        this.switchScoreboard(this.player.getWorld());
        this.scoreboardEnabled = true;
    }
    
    public void disableScoreboard() {
        this.removeScoreboard();
        this.scoreboardEnabled = false;
    }
    
    public boolean toggle() {
        this.scoreboardEnabled = !this.isScoreboardEnabled();
        if (this.scoreboardEnabled) {
            this.switchScoreboard(this.player.getWorld());
        }
        else {
            this.removeScoreboard();
        }
        return this.scoreboardEnabled;
    }
    
    public boolean hasScoreboard() {
        return this.scoreboard != null && this.implementation.hasScoreboard(this.player, this.objectiveName);
    }
    
    public boolean hasTemporaryScoreboard() {
        return this.hasScoreboard() && this.scoreboard instanceof PlayerTriggerScoreboard;
    }
    
    public PlayerScoreboard getScoreboard() {
        return this.scoreboard;
    }
    
    public void tickTemporaryScoreboard() {
        if (this.ticksLeft <= 0L) {
            return;
        }
        --this.ticksLeft;
    }
    
    public void switchScoreboard(final World world) {
        final ScoreboardWorld scoreboardWorld = this.scoreboardHandler.getScoreboardWorldByName(world.getName());
        if (scoreboardWorld == null) {
            this.switchScoreboard(WorldOption.GLOBAL);
        }
        else {
            this.switchScoreboard(scoreboardWorld);
        }
    }
    
    public void recalculateScoreboard(final World world) {
        final ScoreboardWorld scoreboardWorld = this.scoreboardHandler.getScoreboardWorldByName(world.getName());
        if (scoreboardWorld == null) {
            this.recalculateScoreboard(WorldOption.GLOBAL);
        }
        else {
            this.recalculateScoreboard(scoreboardWorld);
        }
    }
    
    public void switchScoreboard(final World world, final PlayerScoreboardTemplate template) {
        final ScoreboardWorld scoreboardWorld = this.scoreboardHandler.getScoreboardWorldByName(world.getName());
        if (scoreboardWorld == null || template == null) {
            this.switchScoreboard(WorldOption.GLOBAL, template);
        }
        else {
            this.switchScoreboard(template);
        }
    }
    
    public void recalculateScoreboard(final World world, final PlayerScoreboardTemplate template) {
        final ScoreboardWorld scoreboardWorld = this.scoreboardHandler.getScoreboardWorldByName(world.getName());
        if (scoreboardWorld == null || template == null) {
            this.recalculateScoreboard(WorldOption.GLOBAL);
        }
        else {
            this.recalculateScoreboard(template);
        }
    }
    
    public void switchScoreboard(final WorldOption option) {
        final ScoreboardOption scoreboardOption = this.scoreboardHandler.getOption(option);
        if (scoreboardOption == null) {
            this.removeScoreboard();
            return;
        }
        final PlayerScoreboardTemplate template = scoreboardOption.chooseBest(this);
        if (template == null) {
            this.removeScoreboard();
            return;
        }
        this.nextScoreboard = template;
    }
    
    public void recalculateScoreboard(final WorldOption option) {
        final ScoreboardOption scoreboardOption = this.scoreboardHandler.getOption(option);
        if (scoreboardOption == null) {
            return;
        }
        final PlayerScoreboardTemplate template = scoreboardOption.chooseBest(this);
        if (template == null) {
            return;
        }
        if (this.scoreboard != null && this.scoreboard.getName().equalsIgnoreCase(template.getName())) {
            return;
        }
        this.nextScoreboard = template;
    }
    
    public void switchScoreboard(final WorldOption option, final PlayerScoreboardTemplate template) {
        final ScoreboardOption scoreboardOption = this.scoreboardHandler.getOption(option);
        if (scoreboardOption == null) {
            this.removeScoreboard();
            return;
        }
        if (!scoreboardOption.hasScoreboard(template)) {
            this.removeScoreboard();
            return;
        }
        this.nextScoreboard = template;
    }
    
    public void recalculateScoreboard(final WorldOption option, final PlayerScoreboardTemplate template) {
        final ScoreboardOption scoreboardOption = this.scoreboardHandler.getOption(option);
        if (scoreboardOption == null) {
            return;
        }
        if (!scoreboardOption.hasScoreboard(template)) {
            return;
        }
        if (this.scoreboard != null && this.scoreboard.getName().equalsIgnoreCase(template.getName())) {
            return;
        }
        this.nextScoreboard = template;
    }
    
    public void switchScoreboard(final ScoreboardWorld world) {
        final PlayerScoreboardTemplate template = world.chooseBest(this);
        if (template != null) {
            this.nextScoreboard = template;
        }
        else {
            this.switchScoreboard(WorldOption.GLOBAL);
        }
    }
    
    public void recalculateScoreboard(final ScoreboardWorld world) {
        final PlayerScoreboardTemplate template = world.chooseBest(this);
        if (template != null) {
            if (this.scoreboard != null && this.scoreboard.getName().equalsIgnoreCase(template.getName())) {
                return;
            }
            this.nextScoreboard = template;
        }
        else {
            this.recalculateScoreboard(WorldOption.GLOBAL);
        }
    }
    
    public void switchScoreboard(final PlayerScoreboardTemplate template) {
        if (template == null) {
            this.removeScoreboard();
        }
        this.nextScoreboard = template;
    }
    
    public void recalculateScoreboard(final PlayerScoreboardTemplate template) {
        if (this.scoreboard != null && this.scoreboard.getName().equalsIgnoreCase(template.getName())) {
            return;
        }
        this.nextScoreboard = template;
    }
    
    public void switchTemporaryScoreboard(final PlayerScoreboardTriggerTemplate template, final long stayTime) {
        if (stayTime > 0L) {
            this.ticksLeft = stayTime;
        }
        else {
            this.ticksLeft = Long.MIN_VALUE;
        }
        if (this.hasTemporaryScoreboard() && this.scoreboard.getName().equalsIgnoreCase(template.getName())) {
            return;
        }
        this.nextScoreboard = template;
    }
    
    public void switchTemporaryScoreboard(final Trigger trigger) {
        final long stayTime = trigger.getStayTime();
        if (stayTime > 0L) {
            this.ticksLeft = stayTime;
        }
        else {
            this.ticksLeft = Long.MIN_VALUE;
        }
        final PlayerScoreboardTriggerTemplate template = trigger.getBoardToTrigger();
        if (this.hasTemporaryScoreboard() && !trigger.resetScoreboard() && this.scoreboard.getName().equalsIgnoreCase(template.getName())) {
            return;
        }
        this.nextScoreboard = template;
    }
    
    public boolean tickScoreboards() {
        if (!this.player.isOnline()) {
            return false;
        }
        if (this.awaitingRemoval) {
            this.removeScoreboardNow();
            this.awaitingRemoval = false;
        }
        if (!this.isScoreboardEnabled() || this.initializing.get()) {
            return true;
        }
        if (this.shouldPause()) {
            if (!this.paused) {
                this.removeScoreboardNow();
                this.paused = true;
            }
            return true;
        }
        if (this.paused) {
            this.switchScoreboard(this.player.getWorld());
            this.paused = false;
        }
        final PlayerScoreboardTemplate template = this.nextScoreboard;
        this.nextScoreboard = null;
        if (template != null) {
            try {
                this.initializing.set(true);
                this.removeScoreboardNow();
                (this.scoreboard = template.newScoreboard(this)).initialize();
                return true;
            }
            finally {
                this.initializing.set(false);
            }
        }
        if (this.hasScoreboard()) {
            if (this.hasTemporaryScoreboard()) {
                this.tickTemporaryScoreboard();
                if (this.ticksLeft == 0L) {
                    this.switchScoreboard(this.player.getWorld());
                    return true;
                }
            }
            this.scoreboard.update();
        }
        else if (this.scoreboard != null) {
            if (this.scoreboard.getState() == ScoreboardState.UNINITIALIZED) {
                this.switchScoreboard(this.player.getWorld());
            }
        }
        else if (!this.implementation.hasScoreboard(this.player, (this.scoreboard == null) ? null : this.objectiveName)) {
            this.switchScoreboard(this.player.getWorld());
        }
        return true;
    }
    
    private boolean shouldPause() {
        final Player player = this.getPlayer();
        final Objective objective = player.getScoreboard().getObjective(DisplaySlot.SIDEBAR);
        return objective != null && !objective.getName().equalsIgnoreCase(this.objectiveName);
    }
    
    public void removeScoreboard() {
        if (!this.hasScoreboard()) {
            return;
        }
        this.awaitingRemoval = true;
    }
    
    public void removeScoreboardNow() {
        if (!this.hasScoreboard()) {
            return;
        }
        this.scoreboard.remove();
        this.scoreboard = null;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public String getObjectiveName() {
        return this.objectiveName;
    }
    
    public boolean isAwaitingRemoval() {
        return this.awaitingRemoval;
    }
    
    public boolean isScoreboardEnabled() {
        return this.scoreboardEnabled;
    }
    
    public boolean isPaused() {
        return this.paused;
    }
}
