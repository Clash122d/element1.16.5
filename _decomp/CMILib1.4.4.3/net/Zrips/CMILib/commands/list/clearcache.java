// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.commands.list;

import net.Zrips.CMILib.commands.CAnnotation;
import net.Zrips.CMILib.Entities.CMIEntityType;
import net.Zrips.CMILib.Container.CMICommandSender;
import net.Zrips.CMILib.CMILib;
import net.Zrips.CMILib.FileHandler.ConfigReader;
import net.Zrips.CMILib.commands.Cmd;

public class clearcache implements Cmd
{
    @Override
    public void getExtra(final ConfigReader c) {
    }
    
    @CAnnotation(info = "&eClear cache", regVar = { 0 }, consoleVar = { 0 }, others = false)
    @Override
    public Boolean perform(final CMILib plugin, final CMICommandSender sender, final String[] args) {
        plugin.getItemManager().clearHeadCache();
        CMIEntityType.cache.clear();
        return true;
    }
}
