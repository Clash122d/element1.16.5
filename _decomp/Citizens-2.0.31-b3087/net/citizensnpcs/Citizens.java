// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs;

import net.citizensnpcs.util.PlayerUpdateTask;
import net.citizensnpcs.api.event.CitizensEnableEvent;
import com.comphenix.protocol.ProtocolLibrary;
import net.citizensnpcs.api.ai.speech.SpeechContext;
import java.util.HashMap;
import com.google.common.io.Files;
import net.citizensnpcs.trait.ScriptTrait;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.util.Translator;
import java.util.Locale;
import org.bukkit.plugin.RegisteredServiceProvider;
import net.milkbowl.vault.economy.Economy;
import net.citizensnpcs.api.exception.NPCLoadException;
import net.citizensnpcs.api.event.CitizensReloadEvent;
import net.citizensnpcs.api.event.CitizensPreReloadEvent;
import net.citizensnpcs.api.scripting.ScriptCompiler;
import net.citizensnpcs.api.scripting.ObjectProvider;
import net.citizensnpcs.api.scripting.ContextProvider;
import net.citizensnpcs.api.scripting.EventRegistrar;
import net.citizensnpcs.commands.WaypointCommands;
import net.citizensnpcs.commands.TraitCommands;
import net.citizensnpcs.commands.TemplateCommands;
import net.citizensnpcs.commands.NPCCommands;
import net.citizensnpcs.commands.EditorCommands;
import net.citizensnpcs.commands.AdminCommands;
import net.citizensnpcs.api.command.Injector;
import net.citizensnpcs.trait.CommandTrait;
import net.citizensnpcs.trait.ClickRedirectTrait;
import java.util.regex.Pattern;
import net.citizensnpcs.api.util.Placeholders;
import org.bukkit.event.Listener;
import com.google.common.base.Supplier;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.api.trait.TraitInfo;
import net.citizensnpcs.trait.ShopTrait;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.npc.Template;
import net.citizensnpcs.npc.skin.Skin;
import net.citizensnpcs.npc.profile.ProfileFetcher;
import org.bukkit.event.HandlerList;
import net.citizensnpcs.editor.Editor;
import org.bukkit.event.Event;
import net.citizensnpcs.api.event.CitizensDisableEvent;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import clib.net.byteflux.libby.LibraryManager;
import clib.net.byteflux.libby.Library;
import clib.net.byteflux.libby.logging.LogLevel;
import org.bukkit.plugin.Plugin;
import clib.net.byteflux.libby.BukkitLibraryManager;
import net.citizensnpcs.api.trait.TraitFactory;
import java.util.Iterator;
import net.citizensnpcs.api.event.DespawnReason;
import java.util.Arrays;
import net.citizensnpcs.api.util.Storage;
import net.citizensnpcs.api.npc.SimpleNPCDataStore;
import net.citizensnpcs.api.util.YamlStorage;
import net.citizensnpcs.api.util.NBTStorage;
import java.io.File;
import com.google.common.collect.Maps;
import org.bukkit.event.inventory.InventoryType;
import java.util.UUID;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.Player;
import com.mojang.authlib.GameProfile;
import com.google.common.collect.Iterables;
import com.mojang.authlib.properties.Property;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.entity.Entity;
import net.citizensnpcs.util.NMS;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.BlockCommandSender;
import com.google.common.collect.Lists;
import net.citizensnpcs.npc.CitizensTraitFactory;
import java.util.Map;
import net.citizensnpcs.npc.NPCSelector;
import net.citizensnpcs.api.npc.NPCDataStore;
import net.citizensnpcs.npc.CitizensNPCRegistry;
import net.citizensnpcs.api.NMSHelper;
import net.citizensnpcs.api.LocationLookup;
import net.citizensnpcs.api.command.CommandManager;
import net.citizensnpcs.api.npc.NPCRegistry;
import java.util.List;
import net.citizensnpcs.api.CitizensPlugin;
import org.bukkit.plugin.java.JavaPlugin;

public class Citizens extends JavaPlugin implements CitizensPlugin
{
    private final List<NPCRegistry> anonymousRegistries;
    private final List<NPCRegistry> citizensBackedRegistries;
    private final CommandManager commands;
    private Settings config;
    private boolean enabled;
    private LocationLookup locationLookup;
    private final NMSHelper nmsHelper;
    private CitizensNPCRegistry npcRegistry;
    private ProtocolLibListener protocolListener;
    private boolean saveOnDisable;
    private NPCDataStore saves;
    private NPCSelector selector;
    private StoredShops shops;
    private final Map<String, NPCRegistry> storedRegistries;
    private CitizensTraitFactory traitFactory;
    
    public Citizens() {
        this.anonymousRegistries = Lists.newArrayList();
        this.citizensBackedRegistries = Lists.newArrayList();
        this.commands = new CommandManager();
        this.nmsHelper = new NMSHelper() {
            private boolean SUPPORT_OWNER_PROFILE = true;
            
            @Override
            public OfflinePlayer getPlayer(final BlockCommandSender sender) {
                final Entity entity = NMS.getSource(sender);
                return (entity != null && entity instanceof OfflinePlayer) ? ((OfflinePlayer)entity) : null;
            }
            
            @Override
            public String getTexture(final SkullMeta meta) {
                final GameProfile profile = NMS.getProfile(meta);
                return (profile == null) ? null : ((Property)Iterables.getFirst((Iterable)profile.getProperties().get((Object)"textures"), (Object)new Property("", ""))).getValue();
            }
            
            @Override
            public InventoryView openAnvilInventory(final Player player, final Inventory inventory, final String title) {
                return NMS.openAnvilInventory(player, inventory, title);
            }
            
            @Override
            public void setTexture(final String texture, final SkullMeta meta) {
                GameProfile profile = NMS.getProfile(meta);
                if (profile == null) {
                    if (this.SUPPORT_OWNER_PROFILE) {
                        try {
                            profile = new GameProfile(meta.getOwnerProfile().getUniqueId(), meta.getOwnerProfile().getName());
                        }
                        catch (final Exception e) {
                            this.SUPPORT_OWNER_PROFILE = false;
                        }
                    }
                    if (profile == null) {
                        profile = new GameProfile(UUID.randomUUID(), (String)null);
                    }
                }
                profile.getProperties().put((Object)"textures", (Object)new Property("textures", texture));
                NMS.setProfile(meta, profile);
            }
            
            @Override
            public void updateInventoryTitle(final Player player, final InventoryView view, final String newTitle) {
                if (view.getTopInventory().getType() == InventoryType.CRAFTING || view.getTopInventory().getType() == InventoryType.CREATIVE || view.getTopInventory().getType() == InventoryType.PLAYER) {
                    return;
                }
                NMS.updateInventoryTitle(player, view, newTitle);
            }
        };
        this.saveOnDisable = true;
        this.storedRegistries = Maps.newHashMap();
    }
    
    public NPCRegistry createAnonymousNPCRegistry(final NPCDataStore store) {
        final CitizensNPCRegistry anon = new CitizensNPCRegistry(store, "anonymous-" + UUID.randomUUID().toString());
        this.anonymousRegistries.add(anon);
        return anon;
    }
    
    public NPCRegistry createCitizensBackedNPCRegistry(final NPCDataStore store) {
        final CitizensNPCRegistry anon = new CitizensNPCRegistry(store, "anonymous-citizens-" + UUID.randomUUID().toString());
        this.citizensBackedRegistries.add(anon);
        return anon;
    }
    
    public NPCRegistry createNamedNPCRegistry(final String name, final NPCDataStore store) {
        final NPCRegistry created = new CitizensNPCRegistry(store, name);
        this.storedRegistries.put(name, created);
        return created;
    }
    
    private NPCDataStore createStorage(final File folder) {
        Storage saves = null;
        final String type = Settings.Setting.STORAGE_TYPE.asString();
        if (type.equalsIgnoreCase("nbt")) {
            saves = new NBTStorage(new File(folder, Settings.Setting.STORAGE_FILE.asString()), "Citizens NPC Storage");
        }
        if (saves == null) {
            saves = new YamlStorage(new File(folder, Settings.Setting.STORAGE_FILE.asString()), "Citizens NPC Storage");
        }
        if (!saves.load()) {
            return null;
        }
        return SimpleNPCDataStore.create(saves);
    }
    
    private void despawnNPCs(final boolean save) {
        for (final NPCRegistry registry : Iterables.concat((Iterable)Arrays.asList(this.npcRegistry), (Iterable)this.citizensBackedRegistries)) {
            if (registry == null) {
                continue;
            }
            if (save) {
                if (registry == this.npcRegistry) {
                    this.storeNPCs(false);
                }
                else {
                    registry.saveToStore();
                }
            }
            registry.despawnNPCs(DespawnReason.RELOAD);
        }
    }
    
    public CommandManager getCommandManager() {
        return this.commands;
    }
    
    public net.citizensnpcs.api.npc.NPCSelector getDefaultNPCSelector() {
        return this.selector;
    }
    
    public LocationLookup getLocationLookup() {
        return this.locationLookup;
    }
    
    public NPCRegistry getNamedNPCRegistry(final String name) {
        if (name.equals(this.npcRegistry.getName())) {
            return this.npcRegistry;
        }
        return this.storedRegistries.get(name);
    }
    
    public NMSHelper getNMSHelper() {
        return this.nmsHelper;
    }
    
    public Iterable<NPCRegistry> getNPCRegistries() {
        return new Iterable<NPCRegistry>() {
            @Override
            public Iterator<NPCRegistry> iterator() {
                return new Iterator<NPCRegistry>() {
                    Iterator<NPCRegistry> stored;
                    
                    @Override
                    public boolean hasNext() {
                        return this.stored == null || this.stored.hasNext();
                    }
                    
                    @Override
                    public NPCRegistry next() {
                        if (this.stored == null) {
                            this.stored = Iterables.concat((Iterable)Citizens.this.storedRegistries.values(), (Iterable)Citizens.this.anonymousRegistries, (Iterable)Citizens.this.citizensBackedRegistries).iterator();
                            return Citizens.this.npcRegistry;
                        }
                        return this.stored.next();
                    }
                    
                    @Override
                    public void remove() {
                        throw new UnsupportedOperationException();
                    }
                };
            }
        };
    }
    
    public NPCRegistry getNPCRegistry() {
        return this.npcRegistry;
    }
    
    public NPCSelector getNPCSelector() {
        return this.selector;
    }
    
    public ClassLoader getOwningClassLoader() {
        return this.getClassLoader();
    }
    
    public File getScriptFolder() {
        return new File(this.getDataFolder(), "scripts");
    }
    
    public StoredShops getShops() {
        return this.shops;
    }
    
    public TraitFactory getTraitFactory() {
        return this.traitFactory;
    }
    
    private void loadMavenLibraries() {
        this.getLogger().info("Loading external libraries");
        final LibraryManager lib = new BukkitLibraryManager((Plugin)this);
        lib.addMavenCentral();
        lib.setLogLevel(LogLevel.WARN);
        lib.loadLibrary(Library.builder().groupId("ch{}ethz{}globis{}phtree").artifactId("phtree").version("2.5.0").relocate("ch{}ethz{}globis{}phtree", "clib{}phtree").build());
        lib.loadLibrary(Library.builder().groupId("net{}sf{}trove4j").artifactId("trove4j").version("3.0.3").relocate("gnu{}trove", "clib{}trove").build());
        lib.loadLibrary(Library.builder().groupId("net{}kyori").artifactId("adventure-text-minimessage").version("4.12.0").relocate("net{}kyori", "clib{}net{}kyori").build());
        lib.loadLibrary(Library.builder().groupId("net{}kyori").artifactId("adventure-platform-bukkit").version("4.2.0").relocate("net{}kyori", "clib{}net{}kyori").build());
        lib.loadLibrary(Library.builder().groupId("net{}kyori").artifactId("adventure-platform-api").version("4.2.0").relocate("net{}kyori", "clib{}net{}kyori").build());
        lib.loadLibrary(Library.builder().groupId("net{}kyori").artifactId("adventure-platform-facet").version("4.2.0").relocate("net{}kyori", "clib{}net{}kyori").build());
        lib.loadLibrary(Library.builder().groupId("net{}kyori").artifactId("adventure-platform-viaversion").version("4.2.0").relocate("net{}kyori", "clib{}net{}kyori").build());
        lib.loadLibrary(Library.builder().groupId("net{}kyori").artifactId("adventure-api").version("4.12.0").relocate("net{}kyori", "clib{}net{}kyori").build());
        lib.loadLibrary(Library.builder().groupId("net{}kyori").artifactId("adventure-text-serializer-bungeecord").version("4.2.0").relocate("net{}kyori", "clib{}net{}kyori").build());
        lib.loadLibrary(Library.builder().groupId("net{}kyori").artifactId("adventure-text-serializer-legacy").version("4.12.0").relocate("net{}kyori", "clib{}net{}kyori").build());
        lib.loadLibrary(Library.builder().groupId("net{}kyori").artifactId("adventure-text-serializer-gson").version("4.12.0").relocate("net{}kyori", "clib{}net{}kyori").build());
        lib.loadLibrary(Library.builder().groupId("net{}kyori").artifactId("adventure-text-serializer-gson-legacy-impl").version("4.12.0").relocate("net{}kyori", "clib{}net{}kyori").build());
        lib.loadLibrary(Library.builder().groupId("net{}kyori").artifactId("adventure-nbt").version("4.12.0").relocate("net{}kyori", "clib{}net{}kyori").build());
        lib.loadLibrary(Library.builder().groupId("net{}kyori").artifactId("adventure-key").version("4.12.0").relocate("net{}kyori", "clib{}net{}kyori").build());
        lib.loadLibrary(Library.builder().groupId("net{}kyori").artifactId("examination-api").version("1.3.0").relocate("net{}kyori", "clib{}net{}kyori").build());
        lib.loadLibrary(Library.builder().groupId("net{}kyori").artifactId("examination-string").version("1.3.0").relocate("net{}kyori", "clib{}net{}kyori").build());
        try {
            Class.forName("org.joml.Vector3f");
        }
        catch (final Throwable t) {
            lib.loadLibrary(Library.builder().groupId("org{}joml").artifactId("joml").version("1.10.5").build());
        }
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String cmdName, final String[] args) {
        final Object[] methodArgs = { sender, (this.selector == null) ? null : this.selector.getSelected(sender) };
        return this.commands.executeSafe(command, args, sender, methodArgs);
    }
    
    public void onDependentPluginDisable() {
        this.storeNPCs(false);
        this.saveOnDisable = false;
    }
    
    public void onDisable() {
        if (!this.enabled) {
            return;
        }
        Bukkit.getPluginManager().callEvent((Event)new CitizensDisableEvent());
        Editor.leaveAll();
        this.despawnNPCs(this.saveOnDisable);
        HandlerList.unregisterAll((Plugin)this);
        this.npcRegistry = null;
        this.locationLookup = null;
        this.enabled = false;
        this.saveOnDisable = true;
        ProfileFetcher.shutdown();
        Skin.clearCache();
        Template.shutdown();
        NMS.shutdown();
        CitizensAPI.shutdown();
    }
    
    public void onEnable() {
        this.loadMavenLibraries();
        CitizensAPI.setImplementation(this);
        this.config = new Settings(this.getDataFolder());
        this.setupTranslator();
        final String mcVersion = Util.getMinecraftRevision();
        try {
            NMS.loadBridge(mcVersion);
        }
        catch (final Exception e) {
            if (Messaging.isDebugging()) {
                e.printStackTrace();
            }
            Messaging.severeTr("citizens.notifications.incompatible-version", this.getDescription().getVersion(), mcVersion);
            this.enabled = true;
            Bukkit.getPluginManager().disablePlugin((Plugin)this);
            return;
        }
        this.registerScriptHelpers();
        this.saves = this.createStorage(this.getDataFolder());
        this.shops = new StoredShops(new YamlStorage(new File(this.getDataFolder(), "shops.yml")));
        if (this.saves == null || !this.shops.loadFromDisk()) {
            Messaging.severeTr("citizens.saves.load-failed", new Object[0]);
            Bukkit.getPluginManager().disablePlugin((Plugin)this);
            return;
        }
        (this.locationLookup = new LocationLookup()).runTaskTimer(CitizensAPI.getPlugin(), 0L, 5L);
        this.npcRegistry = new CitizensNPCRegistry(this.saves, "citizens");
        (this.traitFactory = new CitizensTraitFactory(this)).registerTrait(TraitInfo.create(ShopTrait.class).withSupplier((Supplier<? extends Trait>)(() -> new ShopTrait(this.shops))));
        this.selector = new NPCSelector((Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new EventListen(this.storedRegistries), (Plugin)this);
        Bukkit.getPluginManager().registerEvents((Listener)new Placeholders(), (Plugin)this);
        Placeholders.registerNPCPlaceholder(Pattern.compile("command_[a-zA-Z_0-9]+"), (npc, sender, input) -> {
            npc = (npc.hasTrait(ClickRedirectTrait.class) ? npc.getTraitNullable(ClickRedirectTrait.class).getNPC() : npc);
            final CommandTrait trait = npc.getTraitNullable(CommandTrait.class);
            return (trait == null) ? "" : trait.fillPlaceholder(sender, input);
        });
        final Plugin papi = Bukkit.getPluginManager().getPlugin("PlaceholderAPI");
        if (papi != null && papi.isEnabled()) {
            new CitizensPlaceholders(this.selector).register();
        }
        this.setupEconomy();
        this.registerCommands();
        NMS.load(this.commands);
        Template.migrate();
        Bukkit.getMessenger().registerOutgoingPluginChannel((Plugin)this, "BungeeCord");
        this.commands.registerTabCompletion(this);
        if (this.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this, (Runnable)new CitizensLoadTask(), 1L) == -1) {
            Messaging.severeTr("citizens.load-task-error", new Object[0]);
            Bukkit.getPluginManager().disablePlugin((Plugin)this);
        }
    }
    
    public void onImplementationChanged() {
        Messaging.severeTr("citizens.changed-implementation", new Object[0]);
        Bukkit.getPluginManager().disablePlugin((Plugin)this);
    }
    
    public void registerCommandClass(final Class<?> clazz) {
        try {
            this.commands.register(clazz);
        }
        catch (final Throwable ex) {
            Messaging.logTr("citizens.commands.invalid.class", new Object[0]);
            ex.printStackTrace();
        }
    }
    
    private void registerCommands() {
        this.commands.setInjector(new Injector(new Object[] { this }));
        this.commands.register(AdminCommands.class);
        this.commands.register(EditorCommands.class);
        this.commands.register(NPCCommands.class);
        this.commands.register(TemplateCommands.class);
        this.commands.register(TraitCommands.class);
        this.commands.register(WaypointCommands.class);
    }
    
    private void registerScriptHelpers() {
        final ScriptCompiler compiler = CitizensAPI.getScriptCompiler();
        compiler.registerGlobalContextProvider(new EventRegistrar((Plugin)this));
        compiler.registerGlobalContextProvider(new ObjectProvider("plugin", this));
    }
    
    public void reload() throws NPCLoadException {
        Editor.leaveAll();
        this.config.reload();
        this.despawnNPCs(false);
        ProfileFetcher.reset();
        Skin.clearCache();
        this.getServer().getPluginManager().callEvent((Event)new CitizensPreReloadEvent());
        this.saves.reloadFromSource();
        this.saves.loadInto(this.npcRegistry);
        this.shops.loadFromDisk();
        this.shops.load();
        Template.shutdown();
        this.getServer().getPluginManager().callEvent((Event)new CitizensReloadEvent());
    }
    
    public void removeNamedNPCRegistry(final String name) {
        this.storedRegistries.remove(name);
    }
    
    private void scheduleSaveTask(final int delay) {
        Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)this, (Runnable)new CitizensSaveTask(), (long)delay, (long)delay);
    }
    
    public void setDefaultNPCDataStore(final NPCDataStore store) {
        if (store == null) {
            throw new IllegalArgumentException("must be non-null");
        }
        this.despawnNPCs(true);
        this.saves = store;
        this.npcRegistry = new CitizensNPCRegistry(this.saves, "citizens-global-" + UUID.randomUUID().toString());
        this.saves.loadInto(this.npcRegistry);
    }
    
    private void setupEconomy() {
        try {
            final RegisteredServiceProvider<Economy> provider = (RegisteredServiceProvider<Economy>)Bukkit.getServicesManager().getRegistration((Class)Economy.class);
            if (provider != null && provider.getProvider() != null) {
                final Economy economy = (Economy)provider.getProvider();
                Bukkit.getPluginManager().registerEvents((Listener)new PaymentListener(economy), (Plugin)this);
            }
            Messaging.logTr("citizens.economy.loaded", new Object[0]);
        }
        catch (final NoClassDefFoundError noClassDefFoundError) {}
    }
    
    private void setupTranslator() {
        Locale locale = Locale.getDefault();
        final String setting = Settings.Setting.LOCALE.asString();
        if (!setting.isEmpty()) {
            final String[] parts = setting.split("[\\._]");
            switch (parts.length) {
                case 1: {
                    locale = new Locale(parts[0]);
                    break;
                }
                case 2: {
                    locale = new Locale(parts[0], parts[1]);
                    break;
                }
                case 3: {
                    locale = new Locale(parts[0], parts[1], parts[2]);
                    break;
                }
            }
        }
        Translator.setInstance(new File(this.getDataFolder(), "lang"), locale);
    }
    
    private void startMetrics() {
        try {
            final Metrics metrics = new Metrics(this, 2463);
            metrics.addCustomChart(new Metrics.SingleLineChart("total_npcs", () -> {
                if (this.npcRegistry == null) {
                    return Integer.valueOf(0);
                }
                else {
                    return Integer.valueOf(Iterables.size((Iterable)this.npcRegistry));
                }
            }));
            metrics.addCustomChart(new Metrics.AdvancedPie("traits", () -> {
                final HashMap res = Maps.newHashMap();
                this.npcRegistry.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final NPC npc = iterator.next();
                    npc.getTraits().iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final Trait trait = iterator2.next();
                        if (this.traitFactory.trackStats(trait)) {
                            res.put(trait.getName(), (int)res.getOrDefault(trait.getName(), 0) + 1);
                        }
                    }
                }
                return res;
            }));
            metrics.addCustomChart(new Metrics.AdvancedPie("script_extensions", () -> {
                final HashMap res2 = Maps.newHashMap();
                this.npcRegistry.iterator();
                final Iterator iterator3;
                while (iterator3.hasNext()) {
                    final NPC npc2 = iterator3.next();
                    final ScriptTrait trait2 = npc2.getTraitNullable(ScriptTrait.class);
                    if (trait2 != null) {
                        trait2.getScripts().iterator();
                        final Iterator iterator4;
                        while (iterator4.hasNext()) {
                            final String file = iterator4.next();
                            final String ext = Files.getFileExtension(file);
                            res2.put(ext, (int)res2.getOrDefault(ext, 0) + 1);
                        }
                    }
                }
                return res2;
            }));
        }
        catch (final Exception e) {
            Messaging.logTr("citizens.notifications.metrics-load-error", e.getMessage());
        }
    }
    
    public void storeNPCs() {
        this.storeNPCs(false);
    }
    
    public void storeNPCs(final boolean async) {
        if (this.saves == null) {
            return;
        }
        this.saves.storeAll(this.npcRegistry);
        this.shops.storeShops();
        if (async) {
            new Thread(() -> {
                this.shops.saveToDisk();
                this.saves.saveToDiskImmediate();
            }).start();
        }
        else {
            this.shops.saveToDisk();
            this.saves.saveToDiskImmediate();
        }
    }
    
    public void talk(final SpeechContext context) {
        Util.talk(context);
    }
    
    private class CitizensLoadTask implements Runnable
    {
        @Override
        public void run() {
            final Plugin plib = Bukkit.getPluginManager().getPlugin("ProtocolLib");
            if (plib != null && plib.isEnabled() && ProtocolLibrary.getProtocolManager() != null) {
                try {
                    Citizens.this.protocolListener = new ProtocolLibListener(Citizens.this);
                }
                catch (final Throwable t) {
                    Messaging.severe("ProtocolLib support not enabled: enable debug to see error");
                    if (Messaging.isDebugging()) {
                        t.printStackTrace();
                    }
                }
            }
            Citizens.this.saves.loadInto(Citizens.this.npcRegistry);
            Citizens.this.shops.load();
            Messaging.logTr("citizens.notifications.npcs-loaded", Iterables.size((Iterable)Citizens.this.npcRegistry), "?");
            Citizens.this.startMetrics();
            Citizens.this.scheduleSaveTask(Settings.Setting.SAVE_TASK_DELAY.asTicks());
            Bukkit.getPluginManager().callEvent((Event)new CitizensEnableEvent());
            new PlayerUpdateTask().runTaskTimer((Plugin)Citizens.this, 0L, 1L);
            Citizens.this.enabled = true;
        }
    }
    
    private class CitizensSaveTask implements Runnable
    {
        @Override
        public void run() {
            Citizens.this.storeNPCs(false);
        }
    }
}
