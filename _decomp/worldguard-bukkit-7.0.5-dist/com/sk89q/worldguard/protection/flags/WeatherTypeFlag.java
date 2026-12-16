// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import com.sk89q.worldedit.world.weather.WeatherTypes;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.weather.WeatherType;

@Deprecated
public class WeatherTypeFlag extends Flag<WeatherType>
{
    protected WeatherTypeFlag(final String name, @Nullable final RegionGroup defaultGroup) {
        super(name, defaultGroup);
    }
    
    protected WeatherTypeFlag(final String name) {
        super(name);
    }
    
    @Override
    public WeatherType parseInput(final FlagContext context) throws InvalidFlagFormat {
        String input = context.getUserInput();
        input = input.trim();
        final WeatherType weatherType = this.unmarshal(input);
        if (weatherType == null) {
            throw new InvalidFlagFormat("Unknown weather type: " + input);
        }
        return weatherType;
    }
    
    @Override
    public WeatherType unmarshal(@Nullable final Object o) {
        return WeatherTypes.get(String.valueOf(o).toLowerCase());
    }
    
    @Override
    public Object marshal(final WeatherType o) {
        return o.getId();
    }
}
