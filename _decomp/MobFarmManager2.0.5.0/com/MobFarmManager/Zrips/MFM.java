// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips;

import java.net.URLConnection;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.bukkit.Chunk;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Map;
import java.util.List;
import java.util.Arrays;
import com.MobFarmManager.Zrips.Locale.MFMLC;
import org.bukkit.command.CommandSender;
import net.Zrips.CMILib.Colors.CMIChatColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.plugin.PluginManager;
import org.bukkit.ChatColor;
import com.MobFarmManager.Zrips.Hoppers.HopperListener;
import com.MobFarmManager.Zrips.BlockTracker.BlockTrackerListener;
import com.MobFarmManager.Zrips.Listeners.BlockListener;
import com.MobFarmManager.Zrips.Listeners.PlayerListener;
import com.MobFarmManager.Zrips.Listeners.EntityListener;
import org.bukkit.plugin.Plugin;
import com.MobFarmManager.Zrips.Listeners.EntityItemPickupListener;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;
import com.MobFarmManager.Zrips.Locale.Language;
import com.MobFarmManager.Zrips.Hoppers.HopperManager;
import com.MobFarmManager.Zrips.Util.TotalClean;
import com.MobFarmManager.Zrips.commands.CommandsHandler;
import com.MobFarmManager.Zrips.Util.EntityGroupManager;
import com.MobFarmManager.Zrips.Util.EntityTypeManager;
import com.MobFarmManager.Zrips.Util.SpawnReasonManager;
import com.MobFarmManager.Zrips.Util.ChunkManager;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class MFM extends JavaPlugin implements Listener
{
    public static MFM instance;
    protected ConfigManager CManager;
    protected ChunkManager chManager;
    protected SpawnReasonManager sManager;
    protected EntityTypeManager eManager;
    protected EntityGroupManager egManager;
    protected CommandsHandler cManager;
    protected TotalClean totalClean;
    private HopperManager HopperManager;
    private Reflections ref;
    Language language;
    
    public static MFM getInstance() {
        return MFM.instance;
    }
    
    public void onDisable() {
        this.getChunkManager().stopScheduler();
        this.getChunkManager().closeStream();
    }
    
    public void onEnable() {
        loadConfig0();
        MFM.instance = this;
        this.language = new Language(this);
        if (this.CManager == null) {
            this.CManager = new ConfigManager(this);
        }
        if (this.sManager == null) {
            this.sManager = new SpawnReasonManager();
        }
        if (this.chManager == null) {
            this.chManager = new ChunkManager(this);
        }
        if (this.eManager == null) {
            this.eManager = new EntityTypeManager(this);
        }
        if (this.egManager == null) {
            this.egManager = new EntityGroupManager();
        }
        this.cManager = new CommandsHandler(this);
        this.getCommand("mfm").setExecutor((CommandExecutor)this.cManager);
        this.getCommand("mfm").setTabCompleter((TabCompleter)new TabComplete(this));
        final PluginManager pluginManager = this.getServer().getPluginManager();
        try {
            Class.forName("org.bukkit.event.entity.EntityPickupItemEvent");
            pluginManager.registerEvents((Listener)new EntityItemPickupListener(), (Plugin)this);
        }
        catch (final Exception | Error exception | Error) {}
        pluginManager.registerEvents((Listener)new EntityListener(), (Plugin)this);
        pluginManager.registerEvents((Listener)new PlayerListener(), (Plugin)this);
        pluginManager.registerEvents((Listener)new BlockListener(), (Plugin)this);
        pluginManager.registerEvents((Listener)new BlockTrackerListener(), (Plugin)this);
        pluginManager.registerEvents((Listener)new HopperListener(), (Plugin)this);
        final ConsoleCommandSender consoleSender = this.getServer().getConsoleSender();
        final PluginDescriptionFile description = this.getDescription();
        consoleSender.sendMessage(ChatColor.DARK_AQUA + description.getName() + " Version " + description.getVersion() + " has been enabled");
        this.getConfigManager().load();
        this.getLM().reload();
        if (this.getConfigManager().isAutoCleanUse()) {
            this.getChunkManager().RunScheduler();
        }
        this.getConfigManager().LoadLang("EN");
        if (!this.getConfigManager().getLanguage().equalsIgnoreCase("EN")) {
            this.getConfigManager().LoadLang(this.getConfigManager().getLanguage());
        }
    }
    
    public ConfigManager getConfigManager() {
        return this.CManager;
    }
    
    public SpawnReasonManager getSpawnReasonManager() {
        return this.sManager;
    }
    
    public ChunkManager getChunkManager() {
        return this.chManager;
    }
    
    public EntityTypeManager getEntityTypeManager() {
        return this.eManager;
    }
    
    public EntityGroupManager getEntityGroupTypeManager() {
        return this.egManager;
    }
    
    public Language getLM() {
        return this.language;
    }
    
    public void sendMessage(final Object o, final String s) {
        if (s == null || s.isEmpty()) {
            return;
        }
        if (o instanceof Player) {
            ((Player)o).sendMessage(CMIChatColor.translate(s));
        }
        else {
            ((CommandSender)o).sendMessage(CMIChatColor.translate(s));
        }
    }
    
    public void sendMessage(final Object o, final MFMLC mfmlc, final Object... array) {
        final String msg = this.getMsg(mfmlc, array);
        if (msg.isEmpty()) {
            return;
        }
        if (o instanceof Player) {
            ((Player)o).sendMessage(CMIChatColor.translate(msg));
            return;
        }
        ((CommandSender)o).sendMessage(msg);
    }
    
    public String getIM(final Object o, final String s, final Object... array) {
        return this.getIM(o.getClass().getSimpleName(), s, array);
    }
    
    public String getIM(final String str, final String str2, final Object... array) {
        return this.getLM().getMessage("command." + str + ".info." + str2, array);
    }
    
    public String getMsg(MFMLC mfmlc, Object... copyOfRange) {
        MFMLC mfmlc2 = null;
        if (copyOfRange.length > 0 && copyOfRange[0] instanceof MFMLC) {
            mfmlc2 = mfmlc;
            mfmlc = (MFMLC)copyOfRange[0];
            copyOfRange = Arrays.copyOfRange(copyOfRange, 1, copyOfRange.length);
        }
        if (mfmlc == null) {
            return "";
        }
        if (mfmlc2 == null) {
            if (!this.getLM().isList(mfmlc.getPt())) {
                return this.getLM().getMessage(mfmlc.getPt(), copyOfRange);
            }
            final List<String> messageList = this.getLM().getMessageList(mfmlc.getPt(), copyOfRange);
            String s = "";
            for (int i = 0; i < messageList.size(); ++i) {
                s = String.valueOf(s) + (String)messageList.get(i);
                if (i < messageList.size()) {
                    s = String.valueOf(s) + " /n ";
                }
            }
            return s;
        }
        else {
            if (!this.getLM().isList(mfmlc2.getPt())) {
                return String.valueOf(this.getLM().getMessage(mfmlc2.getPt(), new Object[0])) + this.getLM().getMessage(mfmlc.getPt(), copyOfRange);
            }
            final List<String> messageList2 = this.getLM().getMessageList(mfmlc2.getPt(), copyOfRange);
            String s2 = "";
            for (int j = 0; j < messageList2.size(); ++j) {
                s2 = String.valueOf(s2) + (String)messageList2.get(j);
                if (j < messageList2.size()) {
                    s2 = String.valueOf(s2) + " /n ";
                }
            }
            return s2;
        }
    }
    
    public void sendMessage(final Object o, final Player player, final String str, final Object... array) {
        if (o instanceof String) {
            this.sendMessage((String)o, player, str, array);
            return;
        }
        if (player != null) {
            final String message = this.getLM().getMessage("command." + o.getClass().getSimpleName() + ".info." + str, array);
            if (!message.isEmpty()) {
                player.sendMessage(message);
            }
        }
    }
    
    public void sendMessage(final String str, final CommandSender commandSender, final String str2, final Object... array) {
        if (commandSender != null) {
            final String message = this.getLM().getMessage("command." + str + ".info." + str2, array);
            if (!message.isEmpty()) {
                commandSender.sendMessage(message);
            }
        }
    }
    
    public void sendMessage(final String str, final Player player, final String str2, final Object... array) {
        if (player != null) {
            final String message = this.getLM().getMessage("command." + str + ".info." + str2, array);
            if (!message.isEmpty()) {
                player.sendMessage(message);
            }
        }
    }
    
    public void sendMessage(final Object o, final CommandSender commandSender, final String s, final Object... array) {
        this.sendMessage(o.getClass().getSimpleName(), commandSender, s, array);
    }
    
    public CommandsHandler getCommandManager() {
        return this.cManager;
    }
    
    public Map<String, Integer> sortEntityTypeDesc(final Map<String, Integer> map) {
        final LinkedList list = new LinkedList((Collection<? extends E>)map.entrySet());
        Collections.sort((List<Object>)list, (Comparator<? super Object>)new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(final Map.Entry<String, Integer> entry, final Map.Entry<String, Integer> entry2) {
                return entry2.getValue().compareTo(entry.getValue());
            }
        });
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (final Map.Entry entry : list) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return linkedHashMap;
    }
    
    public Map<Chunk, Integer> sortFeedbackDesc(final Map<Chunk, Integer> map) {
        final LinkedList list = new LinkedList((Collection<? extends E>)map.entrySet());
        Collections.sort((List<Object>)list, (Comparator<? super Object>)new Comparator<Map.Entry<Chunk, Integer>>() {
            @Override
            public int compare(final Map.Entry<Chunk, Integer> entry, final Map.Entry<Chunk, Integer> entry2) {
                return entry2.getValue().compareTo(entry.getValue());
            }
        });
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (final Map.Entry entry : list) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return linkedHashMap;
    }
    
    public Map<Chunk, Integer> sortDesc(final Map<Chunk, Integer> map) {
        final LinkedList list = new LinkedList((Collection<? extends E>)map.entrySet());
        Collections.sort((List<Object>)list, (Comparator<? super Object>)new Comparator<Map.Entry<Chunk, Integer>>() {
            @Override
            public int compare(final Map.Entry<Chunk, Integer> entry, final Map.Entry<Chunk, Integer> entry2) {
                return entry2.getValue().compareTo(entry.getValue());
            }
        });
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (final Map.Entry entry : list) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return linkedHashMap;
    }
    
    public HopperManager getHopperManager() {
        if (this.HopperManager == null) {
            this.HopperManager = new HopperManager();
        }
        return this.HopperManager;
    }
    
    public Reflections getRef() {
        if (this.ref == null) {
            this.ref = new Reflections(this);
        }
        return this.ref;
    }
    
    public TotalClean getTotalClean() {
        if (this.totalClean == null) {
            this.totalClean = new TotalClean();
        }
        return this.totalClean;
    }
}
