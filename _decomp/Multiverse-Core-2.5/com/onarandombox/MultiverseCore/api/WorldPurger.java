// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.api;

import org.bukkit.entity.Entity;
import org.bukkit.command.CommandSender;
import java.util.List;

public interface WorldPurger
{
    void purgeWorlds(final List<MultiverseWorld> p0);
    
    void purgeWorld(final MultiverseWorld p0);
    
    void purgeWorld(final MultiverseWorld p0, final List<String> p1, final boolean p2, final boolean p3);
    
    void purgeWorld(final MultiverseWorld p0, final List<String> p1, final boolean p2, final boolean p3, final CommandSender p4);
    
    boolean shouldWeKillThisCreature(final Entity p0, final List<String> p1, final boolean p2, final boolean p3);
    
    boolean shouldWeKillThisCreature(final MultiverseWorld p0, final Entity p1);
}
