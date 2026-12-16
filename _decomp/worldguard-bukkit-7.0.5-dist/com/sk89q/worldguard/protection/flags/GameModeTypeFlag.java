// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import com.sk89q.worldedit.world.gamemode.GameModes;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.gamemode.GameMode;

@Deprecated
public class GameModeTypeFlag extends Flag<GameMode>
{
    protected GameModeTypeFlag(final String name, @Nullable final RegionGroup defaultGroup) {
        super(name, defaultGroup);
    }
    
    protected GameModeTypeFlag(final String name) {
        super(name);
    }
    
    @Override
    public GameMode parseInput(final FlagContext context) throws InvalidFlagFormat {
        String input = context.getUserInput();
        input = input.trim();
        final GameMode gamemode = this.unmarshal(input);
        if (gamemode == null) {
            throw new InvalidFlagFormat("Unknown game mode: " + input);
        }
        return gamemode;
    }
    
    @Override
    public GameMode unmarshal(@Nullable final Object o) {
        return GameModes.get(String.valueOf(o).toLowerCase());
    }
    
    @Override
    public Object marshal(final GameMode o) {
        return o.getId();
    }
}
