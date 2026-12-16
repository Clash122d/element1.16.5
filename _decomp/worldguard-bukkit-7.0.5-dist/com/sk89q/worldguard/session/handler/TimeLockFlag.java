// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session.handler;

import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import javax.annotation.Nullable;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.session.Session;
import java.util.regex.Pattern;

public class TimeLockFlag extends FlagValueChangeHandler<String>
{
    public static final Factory FACTORY;
    private long initialTime;
    private boolean initialRelative;
    private static Pattern timePattern;
    
    public TimeLockFlag(final Session session) {
        super(session, Flags.TIME_LOCK);
    }
    
    private void updatePlayerTime(final LocalPlayer player, @Nullable final String value) {
        if (value == null || !TimeLockFlag.timePattern.matcher(value).matches()) {
            return;
        }
        final boolean relative = value.startsWith("+") || value.startsWith("-");
        final long time = Long.parseLong(value);
        player.setPlayerTime(time, relative);
    }
    
    @Override
    protected void onInitialValue(final LocalPlayer player, final ApplicableRegionSet set, final String value) {
        this.initialRelative = player.isPlayerTimeRelative();
        this.initialTime = player.getPlayerTimeOffset();
        this.updatePlayerTime(player, value);
    }
    
    @Override
    protected boolean onSetValue(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final String currentValue, final String lastValue, final MoveType moveType) {
        if (lastValue == null) {
            this.initialRelative = player.isPlayerTimeRelative();
            this.initialTime = player.getPlayerTimeOffset();
        }
        this.updatePlayerTime(player, currentValue);
        return true;
    }
    
    @Override
    protected boolean onAbsentValue(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final String lastValue, final MoveType moveType) {
        player.setPlayerTime(this.initialTime, this.initialRelative);
        this.initialTime = 0L;
        return this.initialRelative = true;
    }
    
    static {
        FACTORY = new Factory();
        TimeLockFlag.timePattern = Pattern.compile("([+\\-])?\\d+");
    }
    
    public static class Factory extends Handler.Factory<TimeLockFlag>
    {
        @Override
        public TimeLockFlag create(final Session session) {
            return new TimeLockFlag(session);
        }
    }
}
