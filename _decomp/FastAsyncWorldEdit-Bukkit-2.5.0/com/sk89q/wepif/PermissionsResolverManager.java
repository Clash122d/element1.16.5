// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.wepif;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import org.bukkit.event.Listener;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.util.Collection;
import java.util.Arrays;
import com.sk89q.util.yaml.YAMLFormat;
import java.io.IOException;
import org.bukkit.OfflinePlayer;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.io.File;
import java.util.ArrayList;
import org.bukkit.plugin.Plugin;
import java.util.List;
import com.sk89q.util.yaml.YAMLProcessor;
import org.bukkit.Server;
import org.apache.logging.log4j.Logger;

public class PermissionsResolverManager implements PermissionsResolver
{
    private static final String CONFIG_HEADER = """
                                                #\r
                                                # WEPIF Configuration File\r
                                                #\r
                                                # This file handles permissions configuration for every plugin using WEPIF\r
                                                #\r
                                                # About editing this file:\r
                                                # - DO NOT USE TABS. You MUST use spaces or Bukkit will complain. If\r
                                                #   you use an editor like Notepad++ (recommended for Windows users), you\r
                                                #   must configure it to "replace tabs with spaces." In Notepad++, this can\r
                                                #   be changed in Settings > Preferences > Language Menu.\r
                                                # - Don't get rid of the indents. They are indented so some entries are\r
                                                #   in categories (like "enforce-single-session" is in the "protection"\r
                                                #   category.\r
                                                # - If you want to check the format of this file before putting it\r
                                                #   into WEPIF, paste it into https://yaml-online-parser.appspot.com/\r
                                                #   and see if it gives "ERROR:".\r
                                                # - Lines starting with # are comments and so they are ignored.\r
                                                \r
                                                """;
    private static final Logger LOGGER;
    private static PermissionsResolverManager instance;
    private final Server server;
    private PermissionsResolver permissionResolver;
    private YAMLProcessor config;
    private final List<Class<? extends PermissionsResolver>> enabledResolvers;
    protected Class<? extends PermissionsResolver>[] availableResolvers;
    
    public static void initialize(final Plugin plugin) {
        if (!isInitialized()) {
            PermissionsResolverManager.instance = new PermissionsResolverManager(plugin);
        }
    }
    
    public static boolean isInitialized() {
        return PermissionsResolverManager.instance != null;
    }
    
    public static PermissionsResolverManager getInstance() {
        if (!isInitialized()) {
            throw new WEPIFRuntimeException("WEPIF has not yet been initialized!");
        }
        return PermissionsResolverManager.instance;
    }
    
    protected PermissionsResolverManager(final Plugin plugin) {
        this.enabledResolvers = new ArrayList<Class<? extends PermissionsResolver>>();
        this.availableResolvers = new Class[] { PluginPermissionsResolver.class, PermissionsExResolver.class, bPermissionsResolver.class, GroupManagerResolver.class, NijiPermissionsResolver.class, VaultResolver.class, DinnerPermsResolver.class, FlatFilePermissionsResolver.class };
        this.server = plugin.getServer();
        new ServerListener().register(plugin);
        this.loadConfig(new File("wepif.yml"));
        this.findResolver();
    }
    
    public void findResolver() {
        for (Class<? extends PermissionsResolver> resolverClass : this.enabledResolvers) {
            try {
                final Method factoryMethod = resolverClass.getMethod("factory", Server.class, YAMLProcessor.class);
                this.permissionResolver = (PermissionsResolver)factoryMethod.invoke(null, this.server, this.config);
                if (this.permissionResolver != null) {
                    break;
                }
                continue;
            }
            catch (final Throwable e) {
                PermissionsResolverManager.LOGGER.warn("Error in factory method for " + resolverClass.getSimpleName(), e);
            }
        }
        if (this.permissionResolver == null) {
            this.permissionResolver = new ConfigurationPermissionsResolver(this.config);
        }
        this.permissionResolver.load();
        PermissionsResolverManager.LOGGER.info("WEPIF: " + this.permissionResolver.getDetectionMessage());
    }
    
    public void setPluginPermissionsResolver(final Plugin plugin) {
        if (!(plugin instanceof PermissionsProvider)) {
            return;
        }
        this.permissionResolver = new PluginPermissionsResolver((PermissionsProvider)plugin, plugin);
        PermissionsResolverManager.LOGGER.info("WEPIF: " + this.permissionResolver.getDetectionMessage());
    }
    
    @Override
    public void load() {
        this.findResolver();
    }
    
    @Override
    public boolean hasPermission(final String name, final String permission) {
        return this.permissionResolver.hasPermission(name, permission);
    }
    
    @Override
    public boolean hasPermission(final String worldName, final String name, final String permission) {
        return this.permissionResolver.hasPermission(worldName, name, permission);
    }
    
    @Override
    public boolean inGroup(final String player, final String group) {
        return this.permissionResolver.inGroup(player, group);
    }
    
    @Override
    public String[] getGroups(final String player) {
        return this.permissionResolver.getGroups(player);
    }
    
    @Override
    public boolean hasPermission(final OfflinePlayer player, final String permission) {
        return this.permissionResolver.hasPermission(player, permission);
    }
    
    @Override
    public boolean hasPermission(final String worldName, final OfflinePlayer player, final String permission) {
        return this.permissionResolver.hasPermission(worldName, player, permission);
    }
    
    @Override
    public boolean inGroup(final OfflinePlayer player, final String group) {
        return this.permissionResolver.inGroup(player, group);
    }
    
    @Override
    public String[] getGroups(final OfflinePlayer player) {
        return this.permissionResolver.getGroups(player);
    }
    
    @Override
    public String getDetectionMessage() {
        return "Using WEPIF for permissions";
    }
    
    private boolean loadConfig(final File file) {
        boolean isUpdated = false;
        if (!file.exists()) {
            try {
                file.createNewFile();
            }
            catch (final IOException e) {
                PermissionsResolverManager.LOGGER.warn("Failed to create new configuration file", (Throwable)e);
            }
        }
        this.config = new YAMLProcessor(file, false, YAMLFormat.EXTENDED);
        try {
            this.config.load();
        }
        catch (final IOException e) {
            PermissionsResolverManager.LOGGER.warn("Error loading WEPIF configuration", (Throwable)e);
        }
        final List<String> keys = this.config.getKeys(null);
        this.config.setHeader("""
                              #\r
                              # WEPIF Configuration File\r
                              #\r
                              # This file handles permissions configuration for every plugin using WEPIF\r
                              #\r
                              # About editing this file:\r
                              # - DO NOT USE TABS. You MUST use spaces or Bukkit will complain. If\r
                              #   you use an editor like Notepad++ (recommended for Windows users), you\r
                              #   must configure it to "replace tabs with spaces." In Notepad++, this can\r
                              #   be changed in Settings > Preferences > Language Menu.\r
                              # - Don't get rid of the indents. They are indented so some entries are\r
                              #   in categories (like "enforce-single-session" is in the "protection"\r
                              #   category.\r
                              # - If you want to check the format of this file before putting it\r
                              #   into WEPIF, paste it into https://yaml-online-parser.appspot.com/\r
                              #   and see if it gives "ERROR:".\r
                              # - Lines starting with # are comments and so they are ignored.\r
                              \r
                              """);
        if (!keys.contains("ignore-nijiperms-bridges")) {
            this.config.setProperty("ignore-nijiperms-bridges", true);
            isUpdated = true;
        }
        if (!keys.contains("resolvers")) {
            final List<String> resolvers = new ArrayList<String>();
            for (final Class<?> clazz : this.availableResolvers) {
                resolvers.add(clazz.getSimpleName());
            }
            this.enabledResolvers.addAll(Arrays.asList(this.availableResolvers));
            this.config.setProperty("resolvers.enabled", resolvers);
            isUpdated = true;
        }
        else {
            final List<String> disabledResolvers = this.config.getStringList("resolvers.disabled", new ArrayList<String>());
            final List<String> stagedEnabled = this.config.getStringList("resolvers.enabled", null);
            final Iterator<String> i = stagedEnabled.iterator();
            while (i.hasNext()) {
                final String nextName = i.next();
                Class<?> next = null;
                try {
                    next = Class.forName(this.getClass().getPackage().getName() + "." + nextName);
                }
                catch (final ClassNotFoundException ex) {}
                if (next == null || !PermissionsResolver.class.isAssignableFrom(next)) {
                    PermissionsResolverManager.LOGGER.warn("WEPIF: Invalid or unknown class found in enabled resolvers: " + nextName + ". Moving to disabled resolvers list.");
                    i.remove();
                    disabledResolvers.add(nextName);
                    isUpdated = true;
                }
                else {
                    this.enabledResolvers.add(next.asSubclass(PermissionsResolver.class));
                }
            }
            final Class<? extends PermissionsResolver>[] availableResolvers2 = this.availableResolvers;
            for (int length2 = availableResolvers2.length, k = 0; k < length2; ++k) {
                final Class<?> clazz2 = availableResolvers2[k];
                if (!stagedEnabled.contains(clazz2.getSimpleName()) && !disabledResolvers.contains(clazz2.getSimpleName())) {
                    disabledResolvers.add(clazz2.getSimpleName());
                    PermissionsResolverManager.LOGGER.info("New permissions resolver: " + clazz2.getSimpleName() + " detected. Added to disabled resolvers list.");
                    isUpdated = true;
                }
            }
            this.config.setProperty("resolvers.disabled", disabledResolvers);
            this.config.setProperty("resolvers.enabled", stagedEnabled);
        }
        if (keys.contains("dinner-perms") || keys.contains("dinnerperms")) {
            this.config.removeProperty("dinner-perms");
            this.config.removeProperty("dinnerperms");
            isUpdated = true;
        }
        if (!keys.contains("permissions")) {
            ConfigurationPermissionsResolver.generateDefaultPerms(this.config.addNode("permissions"));
            isUpdated = true;
        }
        if (isUpdated) {
            PermissionsResolverManager.LOGGER.info("WEPIF: Updated config file");
            this.config.save();
        }
        return isUpdated;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
    
    public static class MissingPluginException extends Exception
    {
    }
    
    class ServerListener implements Listener
    {
        @EventHandler
        public void onPluginEnable(final PluginEnableEvent event) {
            final Plugin plugin = event.getPlugin();
            final String name = plugin.getDescription().getName();
            if (plugin instanceof PermissionsProvider) {
                PermissionsResolverManager.this.setPluginPermissionsResolver(plugin);
            }
            else if ("permissions".equalsIgnoreCase(name) || "permissionsex".equalsIgnoreCase(name) || "bpermissions".equalsIgnoreCase(name) || "groupmanager".equalsIgnoreCase(name) || "vault".equalsIgnoreCase(name)) {
                PermissionsResolverManager.this.load();
            }
        }
        
        @EventHandler
        public void onPluginDisable(final PluginDisableEvent event) {
            final String name = event.getPlugin().getDescription().getName();
            if (event.getPlugin() instanceof PermissionsProvider || "permissions".equalsIgnoreCase(name) || "permissionsex".equalsIgnoreCase(name) || "bpermissions".equalsIgnoreCase(name) || "groupmanager".equalsIgnoreCase(name) || "vault".equalsIgnoreCase(name)) {
                PermissionsResolverManager.this.load();
            }
        }
        
        void register(final Plugin plugin) {
            plugin.getServer().getPluginManager().registerEvents((Listener)this, plugin);
        }
    }
}
