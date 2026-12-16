// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.commands.list;

import net.Zrips.CMILib.Container.CMIText;
import com.MobFarmManager.Zrips.commands.CAnnotation;
import java.util.Iterator;
import org.bukkit.Location;
import net.Zrips.CMILib.RawMessages.RawMessage;
import net.Zrips.CMILib.Locale.LC;
import com.MobFarmManager.Zrips.Util.Util;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import java.util.NoSuchElementException;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.Chunk;
import java.util.Map;
import org.bukkit.World;
import org.bukkit.Bukkit;
import java.util.HashMap;
import org.bukkit.command.CommandSender;
import com.MobFarmManager.Zrips.MFM;
import net.Zrips.CMILib.FileHandler.ConfigReader;
import com.MobFarmManager.Zrips.commands.Cmd;

public class list implements Cmd
{
    @Override
    public void getExtra(final ConfigReader configReader) {
        configReader.get("ListP", "&e[place]. &6[x]&e:&6[z] &6Inside: &e[amount]");
        configReader.get("around", " &6Around: &7[near]");
        configReader.get("Command", "/tppos [x] [y] [z] [world]");
        configReader.get("Hover", "&6Teleport: &e[world]:[x]:[y]:[z]");
    }
    
    @CAnnotation(priority = 100, info = "&2List chunks with most entities in them", args = "(range)", tab = { "5" }, explanation = {}, regVar = { 0, 1 }, consoleVar = { 666 })
    @Override
    public boolean perform(final MFM mfm, final CommandSender commandSender, final String[] array) {
        final HashMap hashMap = new HashMap();
        final HashMap hashMap2 = new HashMap();
        final HashMap hashMap3 = new HashMap();
        final HashMap hashMap4 = new HashMap();
        Integer value = null;
        for (final String s : array) {
            try {
                value = Integer.parseInt(s);
            }
            catch (final Exception ex) {}
        }
        if (value == null) {
            for (final World world : Bukkit.getWorlds()) {
                if (mfm.getConfigManager().isExcludeDisabledFromList() && mfm.getConfigManager().getIgnoredWorlds().contains(world.getName())) {
                    continue;
                }
                Chunk[] loadedChunks;
                for (int length2 = (loadedChunks = world.getLoadedChunks()).length, j = 0; j < length2; ++j) {
                    processChunk(loadedChunks[j], hashMap, hashMap2);
                }
            }
        }
        else {
            final Integer value2 = value - 1;
            final Integer value3 = (value2 < 0) ? 0 : value2;
            final Integer value4 = (value3 > 8) ? 8 : value3;
            final Player player = (Player)commandSender;
            final int x = player.getLocation().getChunk().getX();
            final int z = player.getLocation().getChunk().getZ();
            for (int k = -value4; k <= value4; ++k) {
                for (int l = -value4; l <= value4; ++l) {
                    processChunk(player.getWorld().getChunkAt(x + k, z + l), hashMap, hashMap2);
                }
            }
        }
        final Map<Chunk, Integer> sortFeedbackDesc = mfm.sortFeedbackDesc(hashMap2);
        int n = 0;
        final Iterator<Map.Entry<Chunk, Integer>> iterator2 = sortFeedbackDesc.entrySet().iterator();
        while (iterator2.hasNext()) {
            final Chunk key = ((Map.Entry<Chunk, V>)iterator2.next()).getKey();
            if (++n > 5) {
                break;
            }
            final World world2 = key.getWorld();
            final ArrayList list = new ArrayList();
            for (int n2 = key.getX() + 1; n2 >= key.getX() - 1; --n2) {
                for (int n3 = key.getZ() + 1; n3 >= key.getZ() - 1; --n3) {
                    if (n2 != key.getX() || n3 != key.getZ()) {
                        final Chunk chunk = world2.getChunkAt(n2, n3);
                        if (hashMap.containsKey(chunk)) {
                            try {
                                final Entity[] entities = chunk.getEntities();
                                if (entities.length > 0) {
                                    list.addAll(Arrays.asList(entities));
                                }
                            }
                            catch (final NoSuchElementException ex2) {}
                        }
                    }
                }
            }
            final HashMap hashMap5 = (HashMap)hashMap4.computeIfAbsent(key, p0 -> new HashMap());
            int m = 0;
            for (final Entity entity : list) {
                if (!(entity instanceof LivingEntity)) {
                    continue;
                }
                if (entity.getType() == EntityType.PLAYER) {
                    continue;
                }
                final String fullName = Util.getFullName(entity);
                hashMap5.put(fullName, hashMap5.getOrDefault(fullName, 0) + 1);
                ++m;
            }
            hashMap3.put(key, m);
            hashMap4.put(key, hashMap5);
        }
        LC.info_Spliter.sendMessage((Object)commandSender, new Object[0]);
        int i2 = 0;
        for (final Map.Entry entry : sortFeedbackDesc.entrySet()) {
            if (++i2 > 15) {
                break;
            }
            if ((int)entry.getValue() == 0) {
                break;
            }
            final RawMessage rawMessage = new RawMessage();
            final Chunk chunk2 = (Chunk)entry.getKey();
            final Location location = new Location(chunk2.getWorld(), (double)(chunk2.getX() * 16), 64.0, (double)(chunk2.getZ() * 16));
            location.add(8.0, 0.0, 8.0);
            location.setY((double)location.getWorld().getHighestBlockYAt(location));
            location.add(0.5, 0.0, 0.5);
            final Map map = (Map)hashMap.get(chunk2);
            if (map == null) {
                continue;
            }
            if (map.isEmpty()) {
                continue;
            }
            final String generateEntList = generateEntList(map);
            final String generateEntList2 = generateEntList((Map<String, Integer>)hashMap4.get(chunk2));
            final Integer n4 = (Integer)hashMap3.get(chunk2);
            rawMessage.addText(mfm.getIM(this, "ListP", "[place]", i2, "[x]", chunk2.getX(), "[z]", chunk2.getZ(), "[amount]", entry.getValue(), "[near]", n4)).addHover(String.valueOf(mfm.getIM(this, "Hover", "[x]", location.getX(), "[y]", location.getY(), "[z]", location.getZ(), "[world]", location.getWorld().getName())) + (generateEntList.isEmpty() ? "" : ("\n" + generateEntList))).addSuggestion(mfm.getIM(this, "Command", "[x]", location.getX(), "[y]", location.getY(), "[z]", location.getZ(), "[world]", location.getWorld().getName()));
            if (!generateEntList2.isEmpty()) {
                rawMessage.addText(mfm.getIM(this, "around", "[near]", n4)).addHover(generateEntList2);
            }
            rawMessage.show(commandSender);
        }
        LC.info_Spliter.sendMessage((Object)commandSender, new Object[0]);
        return true;
    }
    
    private static void processChunk(final Chunk key, final Map<Chunk, HashMap<String, Integer>> map, final Map<Chunk, Integer> map2) {
        final HashMap hashMap = map.computeIfAbsent(key, p0 -> new HashMap());
        int i = 0;
        Entity[] entities;
        for (int length = (entities = key.getEntities()).length, j = 0; j < length; ++j) {
            final Entity entity = entities[j];
            if (entity instanceof LivingEntity) {
                if (entity.getType() != EntityType.PLAYER) {
                    final String fullName = Util.getFullName(entity);
                    hashMap.put(fullName, (int)hashMap.getOrDefault(fullName, 0) + 1);
                    ++i;
                }
            }
        }
        map2.put(key, i);
        map.put(key, hashMap);
    }
    
    private static String generateEntList(final Map<String, Integer> map) {
        String obj = "";
        if (map == null) {
            return "";
        }
        final Map<String, Integer> sortEntityTypeDesc = MFM.getInstance().sortEntityTypeDesc(map);
        int n = 0;
        int n2 = 0;
        for (final Map.Entry entry : sortEntityTypeDesc.entrySet()) {
            ++n;
            ++n2;
            if (n > 20) {
                break;
            }
            if (!obj.isEmpty()) {
                obj = String.valueOf(obj) + LC.info_ListSpliter.getLocale(new Object[0]);
            }
            if (n2 > 5 && !obj.isEmpty()) {
                n2 = 0;
                obj = String.valueOf(obj) + "\n";
            }
            obj = String.valueOf(obj) + "&f" + CMIText.firstToUpperCase((String)entry.getKey()) + "&7:" + entry.getValue();
        }
        return obj;
    }
}
