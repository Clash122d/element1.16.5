// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.commands.list;

import com.MobFarmManager.Zrips.commands.CAnnotation;
import org.bukkit.World;
import com.MobFarmManager.Zrips.Hoppers.HopperManager;
import java.util.Iterator;
import org.bukkit.Location;
import net.Zrips.CMILib.RawMessages.RawMessage;
import net.Zrips.CMILib.Locale.LC;
import org.bukkit.Chunk;
import org.bukkit.Bukkit;
import java.util.Map;
import java.util.HashMap;
import org.bukkit.command.CommandSender;
import com.MobFarmManager.Zrips.MFM;
import net.Zrips.CMILib.FileHandler.ConfigReader;
import com.MobFarmManager.Zrips.commands.Cmd;

public class hoppers implements Cmd
{
    @Override
    public void getExtra(final ConfigReader configReader) {
        configReader.get("RemovedList", "&6[target](&e[amount]&6)");
        configReader.get("Removed", "&6Removed: [list]!");
        configReader.get("List", "&e[place]. &6[x]&e:&6[z] &e(&6[amount]&e)");
        configReader.get("Command", "/tppos [x] [y] [z] [world]");
        configReader.get("Hover", "&6Teleport \n&e[world]");
        configReader.get("notEnabled", "&cHoper control is not enabled!");
    }
    
    @CAnnotation(priority = 100, info = "&2List chunks with most active hoppers in them", args = "", tab = { "" }, explanation = {}, regVar = { 0 }, consoleVar = { 666 })
    @Override
    public boolean perform(final MFM mfm, final CommandSender commandSender, final String[] array) {
        if (!mfm.getConfigManager().isHopperControlEnabled()) {
            mfm.sendMessage(this, commandSender, "notEnabled", new Object[0]);
            return true;
        }
        final HashMap hashMap = new HashMap();
        for (final Map.Entry entry : mfm.getHopperManager().getMap().entrySet()) {
            final World world = Bukkit.getWorld((String)entry.getKey());
            if (world == null) {
                continue;
            }
            for (final Map.Entry entry2 : ((HashMap)entry.getValue()).entrySet()) {
                int int1;
                int int2;
                try {
                    final String[] split = ((String)entry2.getKey()).split(":", 2);
                    int1 = Integer.parseInt(split[0]);
                    int2 = Integer.parseInt(split[1]);
                }
                catch (final Throwable t) {
                    continue;
                }
                hashMap.put(world.getChunkAt(int1, int2), ((HashMap)entry2.getValue()).size());
            }
        }
        final Map<Chunk, Integer> sortDesc = mfm.sortDesc(hashMap);
        LC.info_Spliter.sendMessage((Object)commandSender, new Object[0]);
        int i = 0;
        for (final Map.Entry entry3 : sortDesc.entrySet()) {
            if (++i > 20) {
                break;
            }
            if ((int)entry3.getValue() == 0) {
                break;
            }
            final RawMessage rawMessage = new RawMessage();
            final Location location = new Location(((Chunk)entry3.getKey()).getWorld(), (double)(((Chunk)entry3.getKey()).getX() * 16), 64.0, (double)(((Chunk)entry3.getKey()).getZ() * 16));
            location.add(8.0, 0.0, 8.0);
            location.setY((double)location.getWorld().getHighestBlockYAt(location));
            location.add(0.5, 0.0, 0.5);
            rawMessage.addText(mfm.getIM(this, "List", "[place]", i, "[x]", ((Chunk)entry3.getKey()).getX(), "[z]", ((Chunk)entry3.getKey()).getZ(), "[amount]", entry3.getValue())).addHover(mfm.getIM(this, "Hover", "[x]", location.getX(), "[y]", location.getY(), "[z]", location.getZ(), "[world]", location.getWorld().getName())).addSuggestion(mfm.getIM(this, "Command", "[x]", location.getX(), "[y]", location.getY(), "[z]", location.getZ(), "[world]", location.getWorld().getName()));
            rawMessage.show(commandSender);
        }
        if (i == 0) {
            LC.info_NoInformation.sendMessage((Object)commandSender, new Object[0]);
        }
        LC.info_Spliter.sendMessage((Object)commandSender, new Object[0]);
        return true;
    }
}
