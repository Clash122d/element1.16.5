// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.commands;

import com.sk89q.worldguard.commands.region.MemberCommands;
import com.sk89q.worldguard.commands.region.RegionCommands;
import com.sk89q.minecraft.util.commands.NestedCommand;
import com.sk89q.minecraft.util.commands.Command;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.minecraft.util.commands.CommandContext;
import com.sk89q.worldguard.WorldGuard;

public class ProtectionCommands
{
    private final WorldGuard worldGuard;
    
    public ProtectionCommands(final WorldGuard worldGuard) {
        this.worldGuard = worldGuard;
    }
    
    @Command(aliases = { "region", "regions", "rg" }, desc = "Region management commands")
    @NestedCommand({ RegionCommands.class, MemberCommands.class })
    public void region(final CommandContext args, final Actor sender) {
    }
    
    @Command(aliases = { "worldguard", "wg" }, desc = "WorldGuard commands")
    @NestedCommand({ WorldGuardCommands.class })
    public void worldGuard(final CommandContext args, final Actor sender) {
    }
}
