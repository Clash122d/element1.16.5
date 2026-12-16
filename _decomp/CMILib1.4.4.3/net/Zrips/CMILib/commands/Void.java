// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.commands;

import net.Zrips.CMILib.Container.CMICommandSender;
import net.Zrips.CMILib.CMILib;
import net.Zrips.CMILib.FileHandler.ConfigReader;

public class Void implements Cmd
{
    @Override
    public void getExtra(final ConfigReader c) {
    }
    
    @CAnnotation(others = false)
    @Override
    public Boolean perform(final CMILib plugin, final CMICommandSender sender, final String[] args) {
        return true;
    }
}
