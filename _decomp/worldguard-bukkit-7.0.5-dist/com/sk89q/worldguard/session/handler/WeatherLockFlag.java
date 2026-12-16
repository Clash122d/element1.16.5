// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session.handler;

import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.session.Session;
import com.sk89q.worldedit.world.weather.WeatherType;

public class WeatherLockFlag extends FlagValueChangeHandler<WeatherType>
{
    public static final Factory FACTORY;
    private WeatherType initialWeather;
    
    public WeatherLockFlag(final Session session) {
        super(session, Flags.WEATHER_LOCK);
    }
    
    @Override
    protected void onInitialValue(final LocalPlayer player, final ApplicableRegionSet set, final WeatherType value) {
        this.initialWeather = player.getPlayerWeather();
        if (value != null) {
            player.setPlayerWeather(value);
        }
    }
    
    @Override
    protected boolean onSetValue(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final WeatherType currentValue, final WeatherType lastValue, final MoveType moveType) {
        if (lastValue == null) {
            this.initialWeather = player.getPlayerWeather();
        }
        player.setPlayerWeather(currentValue);
        return true;
    }
    
    @Override
    protected boolean onAbsentValue(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final WeatherType lastValue, final MoveType moveType) {
        if (this.initialWeather != null) {
            player.setPlayerWeather(this.initialWeather);
        }
        else {
            player.resetPlayerWeather();
        }
        this.initialWeather = null;
        return true;
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static class Factory extends Handler.Factory<WeatherLockFlag>
    {
        @Override
        public WeatherLockFlag create(final Session session) {
            return new WeatherLockFlag(session);
        }
    }
}
