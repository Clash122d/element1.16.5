// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.action;

import java.util.concurrent.ThreadLocalRandom;
import com.google.common.primitives.Doubles;
import com.google.common.primitives.Longs;
import com.extendedclip.deluxemenus.menu.MenuHolder;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public class ClickAction
{
    private ActionType type;
    private String executable;
    private String delay;
    private String chance;
    
    public ClickAction(@NotNull final ActionType type, @NotNull final String executable) {
        this.type = type;
        this.executable = executable;
        this.delay = null;
        this.chance = null;
    }
    
    @NotNull
    public ActionType getType() {
        return this.type;
    }
    
    public void setType(@NotNull final ActionType type) {
        this.type = type;
    }
    
    @NotNull
    public String getExecutable() {
        return this.executable;
    }
    
    public void setExecutable(@NotNull final String executable) {
        this.executable = executable;
    }
    
    public boolean hasDelay() {
        return this.delay != null;
    }
    
    public void setDelay(@Nullable final String delay) {
        this.delay = delay;
    }
    
    @Nullable
    public String getChance() {
        return this.chance;
    }
    
    public void setChance(@Nullable final String chance) {
        this.chance = chance;
    }
    
    public long getDelay(@NotNull final MenuHolder holder) {
        if (this.delay == null || this.delay.isEmpty()) {
            return 0L;
        }
        final Long parsed = Longs.tryParse(holder.setPlaceholders(this.delay));
        return (parsed == null) ? 0L : parsed;
    }
    
    public boolean checkChance(@NotNull final MenuHolder holder) {
        if (this.chance == null) {
            return true;
        }
        final Double parsedChance = Doubles.tryParse(holder.setPlaceholders(this.chance));
        if (parsedChance == null) {
            return false;
        }
        if (parsedChance >= 100.0) {
            return true;
        }
        final double random = ThreadLocalRandom.current().nextInt(10000) / 100.0;
        return random <= parsedChance;
    }
}
