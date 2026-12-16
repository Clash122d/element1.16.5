// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects;

import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.enums.LineType;

public abstract class PlayerScoreboardDisplayLine
{
    private static final long BASE_COOLDOWN = 30000L;
    private static final long MAX_ATTEMPTS = 2L;
    private final boolean placeholders;
    private final LineType lineType;
    private long lastError;
    private long attempts;
    
    public boolean updateLastError() {
        if (this.attempts > 2L) {
            return false;
        }
        this.lastError = System.currentTimeMillis() + 30000L * this.attempts++;
        return this.attempts > 2L;
    }
    
    public boolean shouldReplacePlaceholders() {
        return this.hasPlaceholders() && this.attempts <= 2L && (this.lastError == 0L || System.currentTimeMillis() - this.lastError >= 0L);
    }
    
    public boolean hasPlaceholders() {
        return this.placeholders;
    }
    
    public LineType getType() {
        return this.lineType;
    }
    
    public abstract Player getPlayer();
    
    public abstract boolean shouldStay();
    
    public abstract boolean shouldUpdate();
    
    public abstract String update();
    
    public abstract void removeAll();
    
    public PlayerScoreboardDisplayLine(final boolean placeholders, final LineType lineType) {
        this.attempts = 1L;
        this.placeholders = placeholders;
        this.lineType = lineType;
    }
}
