// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs;

import io.github.gonalez.znpcs.utility.itemstack.ItemStackSerializer;
import org.bukkit.inventory.ItemStack;
import java.lang.reflect.Type;
import com.google.gson.GsonBuilder;
import io.github.gonalez.znpcs.utility.location.ZLocation;
import java.util.Collections;
import io.github.gonalez.znpcs.npc.NPCModel;
import io.github.gonalez.znpcs.npc.NPC;
import org.bukkit.Location;
import io.github.gonalez.znpcs.npc.NPCType;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.FileVisitor;
import io.github.gonalez.znpcs.npc.NPCPath;
import java.nio.file.FileVisitResult;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import io.github.gonalez.znpcs.configuration.Configuration;
import java.nio.file.Path;
import io.github.gonalez.znpcs.listeners.InventoryListener;
import io.github.gonalez.znpcs.listeners.PlayerListener;
import io.github.gonalez.znpcs.npc.task.NpcRefreshSkinTask;
import io.github.gonalez.znpcs.configuration.ConfigurationConstants;
import io.github.gonalez.znpcs.npc.task.NPCSaveTask;
import io.github.gonalez.znpcs.npc.task.NPCManagerTask;
import java.util.function.Consumer;
import io.github.gonalez.znpcs.user.ZUser;
import org.bukkit.Bukkit;
import io.github.gonalez.znpcs.commands.list.DefaultCommand;
import io.github.gonalez.znpcs.utility.MetricsLite;
import org.bukkit.plugin.Plugin;
import java.io.IOException;
import java.util.logging.Level;
import io.github.gonalez.znpcs.utility.BungeeUtils;
import io.github.gonalez.znpcs.utility.SchedulerUtils;
import com.google.gson.Gson;
import java.io.File;
import org.bukkit.plugin.java.JavaPlugin;

public class ServersNPC extends JavaPlugin
{
    public static final String PATH_EXTENSION = ".path";
    public static final File PLUGIN_FOLDER;
    public static final Gson GSON;
    public static SchedulerUtils SCHEDULER;
    public static BungeeUtils BUNGEE_UTILS;
    
    public void onEnable() {
        final Path pluginPath = this.getDataFolder().toPath();
        final Path pathPath = pluginPath.resolve("paths");
        try {
            this.loadAllPaths(pathPath);
        }
        catch (final IOException e) {
            this.getLogger().log(Level.WARNING, "Could not load paths", e);
        }
        this.getServer().getMessenger().registerOutgoingPluginChannel((Plugin)this, "BungeeCord");
        new MetricsLite((Plugin)this, 8054);
        new DefaultCommand(pathPath);
        ServersNPC.SCHEDULER = new SchedulerUtils((Plugin)this);
        ServersNPC.BUNGEE_UTILS = new BungeeUtils((Plugin)this);
        Bukkit.getOnlinePlayers().forEach(ZUser::find);
        new NPCManagerTask(this);
        new NPCSaveTask(this, ConfigurationConstants.SAVE_DELAY);
        new NpcRefreshSkinTask().runTaskTimerAsynchronously((Plugin)this, 0L, 20L);
        new PlayerListener(this);
        new InventoryListener(this);
    }
    
    public void onDisable() {
        Configuration.SAVE_CONFIGURATIONS.forEach(Configuration::save);
        Bukkit.getOnlinePlayers().forEach(ZUser::unregister);
    }
    
    private void loadAllPaths(final Path directory) throws IOException {
        if (Files.isDirectory(directory, new LinkOption[0])) {
            Files.walkFileTree(directory, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult visitFile(final Path file, final BasicFileAttributes attrs) {
                    if (!Files.isDirectory(file, new LinkOption[0]) && file.getFileName().toString().endsWith(".path")) {
                        this.loadPath(file.toFile());
                    }
                    return FileVisitResult.CONTINUE;
                }
                
                void loadPath(final File file) {
                    final NPCPath.AbstractTypeWriter abstractTypeWriter = NPCPath.AbstractTypeWriter.forFile(file, NPCPath.AbstractTypeWriter.TypeWriter.MOVEMENT);
                    abstractTypeWriter.load();
                }
            });
        }
        Files.createDirectories(directory, (FileAttribute<?>[])new FileAttribute[0]);
    }
    
    public static NPC createNPC(final int id, final NPCType npcType, final Location location, final String name) {
        final NPC find = NPC.find(id);
        if (find != null) {
            return find;
        }
        final NPCModel pojo = new NPCModel(id).withHologramLines(Collections.singletonList(name)).withLocation(new ZLocation(location)).withNpcType(npcType);
        ConfigurationConstants.NPC_LIST.add(pojo);
        return new NPC(pojo, true);
    }
    
    public static void deleteNPC(final int npcID) {
        final NPC npc = NPC.find(npcID);
        if (npc == null) {
            throw new IllegalStateException("can't find npc:  " + npcID);
        }
        NPC.unregister(npcID);
        ConfigurationConstants.NPC_LIST.remove(npc.getNpcPojo());
    }
    
    static {
        PLUGIN_FOLDER = new File("plugins/ServersNPC");
        GSON = new GsonBuilder().registerTypeAdapter((Type)ZLocation.class, (Object)ZLocation.SERIALIZER).registerTypeHierarchyAdapter((Class)ItemStack.class, (Object)new ItemStackSerializer()).setPrettyPrinting().disableHtmlEscaping().create();
    }
}
