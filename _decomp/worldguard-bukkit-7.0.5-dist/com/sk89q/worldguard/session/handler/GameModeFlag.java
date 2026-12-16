// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session.handler;

import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldedit.world.World;
import javax.annotation.Nullable;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.session.Session;
import com.sk89q.worldedit.world.gamemode.GameMode;

public class GameModeFlag extends FlagValueChangeHandler<GameMode>
{
    public static final Factory FACTORY;
    private GameMode originalGameMode;
    private GameMode setGameMode;
    
    public GameModeFlag(final Session session) {
        super(session, Flags.GAME_MODE);
    }
    
    public GameMode getOriginalGameMode() {
        return this.originalGameMode;
    }
    
    public GameMode getSetGameMode() {
        return this.setGameMode;
    }
    
    private void updateGameMode(final LocalPlayer player, @Nullable final GameMode newValue, final World world) {
        if (!this.getSession().getManager().hasBypass(player, world) && newValue != null) {
            if (player.getGameMode() != newValue) {
                this.originalGameMode = player.getGameMode();
                player.setGameMode(newValue);
            }
            else if (this.originalGameMode == null) {
                this.originalGameMode = WorldGuard.getInstance().getPlatform().getDefaultGameMode();
            }
        }
        else if (this.originalGameMode != null) {
            final GameMode mode = this.originalGameMode;
            this.originalGameMode = null;
            player.setGameMode(mode);
        }
    }
    
    @Override
    protected void onInitialValue(final LocalPlayer player, final ApplicableRegionSet set, final GameMode value) {
        this.updateGameMode(player, value, player.getWorld());
    }
    
    @Override
    protected boolean onSetValue(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final GameMode currentValue, final GameMode lastValue, final MoveType moveType) {
        this.updateGameMode(player, currentValue, (World)to.getExtent());
        return true;
    }
    
    @Override
    protected boolean onAbsentValue(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final GameMode lastValue, final MoveType moveType) {
        this.updateGameMode(player, null, (World)player.getExtent());
        return true;
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static class Factory extends Handler.Factory<GameModeFlag>
    {
        @Override
        public GameModeFlag create(final Session session) {
            return new GameModeFlag(session);
        }
    }
}
