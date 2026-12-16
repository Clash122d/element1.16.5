// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.commands.list;

import com.MobFarmManager.Zrips.commands.CAnnotation;
import org.bukkit.command.CommandSender;
import com.MobFarmManager.Zrips.MFM;
import net.Zrips.CMILib.FileHandler.ConfigReader;
import com.MobFarmManager.Zrips.commands.Cmd;

public class reload implements Cmd
{
    @Override
    public void getExtra(final ConfigReader configReader) {
        configReader.get("response", "&eConfiguration files was reloaded");
    }
    
    @CAnnotation(priority = 100, info = "&eReload config and locale file", args = "", tab = { "" }, explanation = {}, regVar = { 0 }, consoleVar = { 0 })
    @Override
    public boolean perform(final MFM mfm, final CommandSender commandSender, final String[] array) {
        mfm.getConfigManager().reload();
        mfm.sendMessage(this, commandSender, "response", new Object[0]);
        return true;
    }
}
