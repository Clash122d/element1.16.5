// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.platform;

import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldedit.extension.platform.Actor;

public interface DebugHandler
{
    void testBreak(final Actor p0, final LocalPlayer p1, final boolean p2, final boolean p3) throws CommandException;
    
    void testPlace(final Actor p0, final LocalPlayer p1, final boolean p2, final boolean p3) throws CommandException;
    
    void testInteract(final Actor p0, final LocalPlayer p1, final boolean p2, final boolean p3) throws CommandException;
    
    void testDamage(final Actor p0, final LocalPlayer p1, final boolean p2, final boolean p3) throws CommandException;
}
