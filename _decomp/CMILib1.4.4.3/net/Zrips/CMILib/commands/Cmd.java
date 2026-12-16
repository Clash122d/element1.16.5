// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.commands;

import net.Zrips.CMILib.FileHandler.ConfigReader;
import net.Zrips.CMILib.Container.CMICommandSender;
import net.Zrips.CMILib.CMILib;

public interface Cmd
{
    Boolean perform(final CMILib p0, final CMICommandSender p1, final String[] p2);
    
    void getExtra(final ConfigReader p0);
}
