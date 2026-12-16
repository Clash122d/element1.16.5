// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.commands.list;

import com.MobFarmManager.Zrips.commands.CAnnotation;
import java.util.Iterator;
import com.MobFarmManager.Zrips.Util.Feedback;
import net.Zrips.CMILib.Colors.CMIChatColor;
import net.Zrips.CMILib.Locale.LC;
import java.util.Map;
import org.bukkit.command.CommandSender;
import com.MobFarmManager.Zrips.MFM;
import net.Zrips.CMILib.FileHandler.ConfigReader;
import com.MobFarmManager.Zrips.commands.Cmd;

public class clean implements Cmd
{
    @Override
    public void getExtra(final ConfigReader configReader) {
        configReader.get("RemovedList", "&6[target](&e[amount]&6)");
        configReader.get("Removed", "&6Removed: [list]!");
        configReader.get("Nothing", "&6Nothing to remove");
    }
    
    @CAnnotation(priority = 100, info = "&2Cleans chunks around players", args = "", tab = { "" }, explanation = {}, regVar = { 0, 1 }, consoleVar = { 0, 1 })
    @Override
    public boolean perform(final MFM mfm, final CommandSender commandSender, final String[] array) {
        final Feedback runCleaner = mfm.getChunkManager().runCleaner(mfm.getConfigManager().getCommandsCleanMaxRemoved(), commandSender, mfm.getConfigManager().isCommandsCleanGroupChunks(), mfm.getConfigManager().isCommandsCleanGroupChunks() ? mfm.getConfigManager().getCommandsCleanGroupChunksRadius() : 0, false);
        String s = "";
        int n = 0;
        for (final Map.Entry entry : runCleaner.getRemovedMap().entrySet()) {
            n += (int)entry.getValue();
            if (!s.isEmpty()) {
                s = String.valueOf(s) + LC.info_ListSpliter.getLocale(new Object[0]);
            }
            s = String.valueOf(s) + mfm.getIM(this, "RemovedList", "[target]", entry.getKey(), "[amount]", entry.getValue());
        }
        if (n >= mfm.getConfigManager().getLogFrom()) {
            mfm.getChunkManager().log(commandSender, String.valueOf(commandSender.getName()) + " Removed with clean command: " + CMIChatColor.stripColor(s));
        }
        if (s.isEmpty()) {
            mfm.sendMessage(this, commandSender, "Nothing", new Object[0]);
        }
        else {
            mfm.sendMessage(this, commandSender, "Removed", "[list]", s);
        }
        return true;
    }
}
