// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.commands;

import net.Zrips.CMILib.FileHandler.ConfigReader;
import org.bukkit.command.CommandSender;
import com.MobFarmManager.Zrips.MFM;

public interface Cmd
{
    boolean perform(final MFM p0, final CommandSender p1, final String[] p2);
    
    void getExtra(final ConfigReader p0);
}
