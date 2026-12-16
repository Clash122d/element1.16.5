// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet;

import java.util.Map;
import de.Keyle.MyPet.api.util.ErrorReporter;
import java.lang.reflect.Field;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import de.Keyle.MyPet.skill.skilltree.requirements.SkilltreeRequirement;
import de.Keyle.MyPet.skill.skilltree.requirements.PetLevelRequirement;
import de.Keyle.MyPet.skill.skilltree.requirements.PermissionRequirement;
import de.Keyle.MyPet.api.skill.skilltree.requirements.Requirement;
import de.Keyle.MyPet.skill.skilltree.requirements.NoSkilltreeRequirement;
import de.Keyle.MyPet.entity.leashing.WorldFlag;
import de.Keyle.MyPet.entity.leashing.WildFlag;
import de.Keyle.MyPet.entity.leashing.UserCreatedFlag;
import de.Keyle.MyPet.entity.leashing.TamedFlag;
import de.Keyle.MyPet.entity.leashing.SizeFlag;
import de.Keyle.MyPet.entity.leashing.ScreamingFlag;
import de.Keyle.MyPet.entity.leashing.LowHpFlag;
import de.Keyle.MyPet.entity.leashing.ImpossibleFlag;
import de.Keyle.MyPet.entity.leashing.ChanceFlag;
import de.Keyle.MyPet.entity.leashing.CanBreedFlag;
import de.Keyle.MyPet.entity.leashing.BelowHpFlag;
import de.Keyle.MyPet.entity.leashing.BabyFlag;
import de.Keyle.MyPet.entity.leashing.AngryFlag;
import de.Keyle.MyPet.api.entity.leashing.LeashFlag;
import de.Keyle.MyPet.entity.leashing.AdultFlag;
import de.Keyle.MyPet.skill.skills.ShieldImpl;
import de.Keyle.MyPet.skill.skills.StompImpl;
import de.Keyle.MyPet.skill.skills.SprintImpl;
import de.Keyle.MyPet.skill.skills.RangedImpl;
import de.Keyle.MyPet.skill.skills.KnockbackImpl;
import de.Keyle.MyPet.skill.skills.SlowImpl;
import de.Keyle.MyPet.skill.skills.LightningImpl;
import de.Keyle.MyPet.skill.skills.WitherImpl;
import de.Keyle.MyPet.skill.skills.BeaconImpl;
import de.Keyle.MyPet.skill.skills.FireImpl;
import de.Keyle.MyPet.skill.skills.ThornsImpl;
import de.Keyle.MyPet.skill.skills.RideImpl;
import de.Keyle.MyPet.skill.skills.PoisonImpl;
import de.Keyle.MyPet.skill.skills.LifeImpl;
import de.Keyle.MyPet.skill.skills.ControlImpl;
import de.Keyle.MyPet.skill.skills.DamageImpl;
import de.Keyle.MyPet.skill.skills.BehaviorImpl;
import de.Keyle.MyPet.skill.skills.PickupImpl;
import de.Keyle.MyPet.skill.skills.HealImpl;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.skill.skills.BackpackImpl;
import de.Keyle.MyPet.util.hooks.WorldGuardCustomFlagsHook;
import de.Keyle.MyPet.util.hooks.WorldGuardHook;
import de.Keyle.MyPet.util.hooks.VaultHook;
import de.Keyle.MyPet.util.hooks.UltimateSurvivalGamesHook;
import de.Keyle.MyPet.util.hooks.TownyHook;
import de.Keyle.MyPet.util.hooks.SurvivalGamesHook;
import de.Keyle.MyPet.util.hooks.SuperVanishHook;
import de.Keyle.MyPet.util.hooks.StackMobHook;
import de.Keyle.MyPet.util.hooks.SkillApiHook;
import de.Keyle.MyPet.util.hooks.SimpleClansHook;
import de.Keyle.MyPet.util.hooks.ResidenceHook;
import de.Keyle.MyPet.util.hooks.RedProtectHook;
import de.Keyle.MyPet.util.hooks.PvPManagerHook;
import de.Keyle.MyPet.util.hooks.PvPDiffTimerHook;
import de.Keyle.MyPet.util.hooks.PvPArenaHook;
import de.Keyle.MyPet.util.hooks.ProtocolLibHook;
import de.Keyle.MyPet.util.hooks.PremiumVanishHook;
import de.Keyle.MyPet.util.hooks.PreciousStonesHook;
import de.Keyle.MyPet.util.hooks.PlotSquaredHook;
import de.Keyle.MyPet.util.hooks.PlaceholderApiHook;
import de.Keyle.MyPet.util.hooks.NoCheatPlusHook;
import de.Keyle.MyPet.util.hooks.MythicMobsHook;
import de.Keyle.MyPet.util.hooks.MobStackerBHook;
import de.Keyle.MyPet.util.hooks.MobStackerAHook;
import de.Keyle.MyPet.util.hooks.MobArenaHook;
import de.Keyle.MyPet.util.hooks.MinigamesHook;
import de.Keyle.MyPet.util.hooks.MiniaturePetsHook;
import de.Keyle.MyPet.util.hooks.McMMOHook;
import de.Keyle.MyPet.util.hooks.MagicSpellsHook;
import de.Keyle.MyPet.util.hooks.LandsHook;
import de.Keyle.MyPet.util.hooks.KingdomsHook;
import de.Keyle.MyPet.util.hooks.HeroesHook;
import de.Keyle.MyPet.util.hooks.GuildsHook;
import de.Keyle.MyPet.util.hooks.GriefPreventionPlusHook;
import de.Keyle.MyPet.util.hooks.GriefPreventionHook;
import de.Keyle.MyPet.util.hooks.GangsPlusHook;
import de.Keyle.MyPet.util.hooks.FactionsHook;
import de.Keyle.MyPet.util.hooks.FabledSkyBlockHook;
import de.Keyle.MyPet.util.hooks.CombatLogXHook;
import de.Keyle.MyPet.util.hooks.CitizensHook;
import de.Keyle.MyPet.util.hooks.BossShopProHook;
import de.Keyle.MyPet.util.hooks.BattleArenaHook;
import de.Keyle.MyPet.util.hooks.AncientHook;
import de.Keyle.MyPet.api.skill.skilltree.SkilltreeManager;
import de.Keyle.MyPet.api.skill.SkillManager;
import de.Keyle.MyPet.api.skill.experience.ExperienceCache;
import de.Keyle.MyPet.api.entity.leashing.LeashFlagManager;
import de.Keyle.MyPet.api.util.inventory.material.ItemDatabase;
import de.Keyle.MyPet.services.RepositoryMyPetConverterService;
import java.util.Iterator;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.util.player.MyPetPlayerImpl;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.hooks.PluginHook;
import java.util.HashMap;
import de.Keyle.MyPet.util.metrics.Metrics;
import de.Keyle.MyPet.util.shop.ShopManager;
import de.Keyle.MyPet.api.util.Scheduler;
import de.Keyle.MyPet.repository.Converter;
import de.Keyle.MyPet.repository.types.MongoDbRepository;
import de.Keyle.MyPet.repository.types.MySqlRepository;
import de.Keyle.MyPet.api.repository.RepositoryInitException;
import de.Keyle.MyPet.repository.types.SqLiteRepository;
import org.bukkit.scoreboard.Team;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.permissions.Permission;
import de.Keyle.MyPet.api.skill.skilltree.SkillTreeLoaderJSON;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.WorldGroup;
import de.Keyle.MyPet.commands.CommandShop;
import de.Keyle.MyPet.commands.CommandTrade;
import de.Keyle.MyPet.commands.CommandCaptureHelper;
import de.Keyle.MyPet.commands.CommandList;
import de.Keyle.MyPet.commands.CommandStore;
import de.Keyle.MyPet.commands.CommandSwitch;
import de.Keyle.MyPet.commands.CommandSettings;
import de.Keyle.MyPet.commands.CommandRespawn;
import de.Keyle.MyPet.commands.CommandBeacon;
import de.Keyle.MyPet.commands.CommandChooseSkilltree;
import de.Keyle.MyPet.commands.CommandSkill;
import de.Keyle.MyPet.commands.CommandAdmin;
import de.Keyle.MyPet.commands.CommandInfo;
import de.Keyle.MyPet.commands.CommandBehavior;
import de.Keyle.MyPet.commands.CommandPickup;
import de.Keyle.MyPet.commands.CommandInventory;
import de.Keyle.MyPet.commands.CommandHelp;
import de.Keyle.MyPet.commands.CommandRelease;
import de.Keyle.MyPet.commands.CommandStop;
import de.Keyle.MyPet.commands.CommandSendAway;
import de.Keyle.MyPet.commands.CommandCall;
import org.bukkit.command.CommandExecutor;
import de.Keyle.MyPet.commands.CommandName;
import de.Keyle.MyPet.listeners.WorldListener;
import de.Keyle.MyPet.listeners.LevelListener;
import de.Keyle.MyPet.listeners.MyPetEntityListener;
import de.Keyle.MyPet.listeners.EntityListener;
import de.Keyle.MyPet.listeners.VehicleListener;
import org.bukkit.event.Listener;
import de.Keyle.MyPet.listeners.PlayerListener;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.skill.experience.ExperienceCalculator;
import de.Keyle.MyPet.skill.experience.JavaScriptExperienceCalculator;
import de.Keyle.MyPet.api.util.service.ServiceContainer;
import de.Keyle.MyPet.api.skill.experience.ExperienceCalculatorManager;
import java.io.File;
import de.Keyle.MyPet.util.Updater;
import de.Keyle.MyPet.api.util.service.Load;
import de.Keyle.MyPet.util.ConfigurationLoader;
import java.util.UUID;
import de.Keyle.MyPet.api.MyPetVersion;
import de.Keyle.MyPet.api.util.logger.MyPetLogger;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.util.Timer;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.util.sentry.SentryErrorReporter;
import de.Keyle.MyPet.api.util.service.ServiceManager;
import de.Keyle.MyPet.api.util.hooks.PluginHookManager;
import de.Keyle.MyPet.api.util.hooks.HookHelper;
import de.Keyle.MyPet.api.repository.MyPetManager;
import de.Keyle.MyPet.api.repository.PlayerManager;
import de.Keyle.MyPet.api.util.CompatManager;
import de.Keyle.MyPet.api.util.CompatUtil;
import de.Keyle.MyPet.api.entity.EntityRegistry;
import de.Keyle.MyPet.api.PlatformHelper;
import de.Keyle.MyPet.api.entity.MyPetInfo;
import de.Keyle.MyPet.api.repository.Repository;
import org.bukkit.plugin.java.JavaPlugin;

public class MyPetPlugin extends JavaPlugin implements de.Keyle.MyPet.api.plugin.MyPetPlugin
{
    private boolean isReady;
    private boolean isDisabling;
    private Repository repo;
    private MyPetInfo petInfo;
    private PlatformHelper platformHelper;
    private EntityRegistry entityRegistry;
    private CompatUtil compatUtil;
    private CompatManager compatManager;
    private PlayerManager playerManager;
    private MyPetManager myPetManager;
    private HookHelper hookHelper;
    private PluginHookManager pluginHookManager;
    private ServiceManager serviceManager;
    private SentryErrorReporter errorReporter;
    
    public MyPetPlugin() {
        this.isReady = false;
        this.isDisabling = false;
        this.errorReporter = null;
    }
    
    public void onDisable() {
        this.isDisabling = true;
        if (this.isReady) {
            for (final MyPet myPet : this.myPetManager.getAllActiveMyPets()) {
                if (myPet.getStatus() == MyPet.PetState.Here) {
                    myPet.removePet(true);
                }
            }
            this.repo.disable();
            this.entityRegistry.unregisterEntityTypes();
        }
        Timer.reset();
        Bukkit.getServer().getScheduler().cancelTasks((Plugin)this);
        if (this.getLogger() instanceof MyPetLogger) {
            ((MyPetLogger)this.getLogger()).disableDebugLogger();
        }
        if (this.pluginHookManager != null) {
            this.pluginHookManager.disableHooks();
        }
        if (this.serviceManager != null) {
            this.serviceManager.disableServices();
        }
        if (this.errorReporter != null) {
            this.errorReporter.onDisable();
        }
    }
    
    public void onLoad() {
        MyPetApi.setPlugin(this);
        this.replaceLogger();
        this.getDataFolder().mkdirs();
        MyPetVersion.reset();
        if (this.getConfig().contains("MyPet.Log.Unique-ID")) {
            try {
                final UUID serverUUID = UUID.fromString(this.getConfig().getString("MyPet.Log.Report-Errors"));
                SentryErrorReporter.setServerUUID(serverUUID);
            }
            catch (final Throwable t) {}
        }
        this.errorReporter = new SentryErrorReporter();
        if (this.getConfig().getBoolean("MyPet.Log.Report-Errors", true)) {
            this.errorReporter.onEnable();
            MyPetApi.getLogger().info("Error-Reporter ENABLED");
        }
        this.compatUtil = new CompatUtil();
        ConfigurationLoader.upgradeConfig();
        ConfigurationLoader.setDefault();
        ConfigurationLoader.loadConfiguration();
        this.serviceManager = new ServiceManager();
        this.pluginHookManager = new PluginHookManager();
        if (this.compatUtil.getInternalVersion() == null || !MyPetVersion.isValidBukkitPacket(this.compatUtil.getInternalVersion())) {
            return;
        }
        this.petInfo = this.compatUtil.getCompatInstance((Class<? extends MyPetInfo>)MyPetInfo.class, "entity", "MyPetInfo", new Object[0]);
        this.platformHelper = this.compatUtil.getCompatInstance((Class<? extends PlatformHelper>)PlatformHelper.class, "", "PlatformHelper", new Object[0]);
        this.entityRegistry = this.compatUtil.getCompatInstance((Class<? extends EntityRegistry>)EntityRegistry.class, "entity", "EntityRegistry", new Object[0]);
        this.myPetManager = new de.Keyle.MyPet.repository.MyPetManager();
        this.playerManager = new de.Keyle.MyPet.repository.PlayerManager();
        this.hookHelper = new de.Keyle.MyPet.util.HookHelper();
        this.registerServices();
        (this.compatManager = this.compatUtil.getCompatInstance((Class<? extends CompatManager>)CompatManager.class, "", "CompatManager", new Object[0])).init();
        this.serviceManager.activate(Load.State.OnLoad);
        this.registerHooks();
    }
    
    public void onEnable() {
        this.isReady = false;
        final Updater updater = new Updater("MyPet");
        updater.update();
        if (this.compatUtil.getInternalVersion() == null || !MyPetVersion.isValidBukkitPacket(this.compatUtil.getInternalVersion())) {
            this.getLogger().warning("This version of MyPet is not compatible with \"" + this.compatUtil.getInternalVersion() + " on " + this.compatUtil.getMinecraftVersion() + "\". Is MyPet up to date?");
            updater.waitForDownload();
            this.setEnabled(false);
            return;
        }
        this.serviceManager.activate(Load.State.OnEnable);
        this.entityRegistry.registerEntityTypes();
        if (this.getLogger() instanceof MyPetLogger) {
            ((MyPetLogger)this.getLogger()).updateDebugLoggerLogLevel();
        }
        this.compatManager.enable();
        this.getLogger().info("Compat mode for " + this.compatUtil.getInternalVersion() + " loaded.");
        ConfigurationLoader.loadCompatConfiguration();
        registerLeashFlags();
        registerSkilltreeRequirements();
        if (!new File(this.getDataFolder(), "exp.js").exists()) {
            this.platformHelper.copyResource((Plugin)this, "exp.js", new File(this.getDataFolder(), "exp.js"));
        }
        this.serviceManager.getService((Class<? extends ServiceContainer>)ExperienceCalculatorManager.class).ifPresent(calculatorManager -> {
            calculatorManager.registerCalculator("JS", JavaScriptExperienceCalculator.class);
            calculatorManager.registerCalculator("JavaScript", JavaScriptExperienceCalculator.class);
            calculatorManager.switchCalculator(Configuration.LevelSystem.CALCULATION_MODE.toLowerCase());
            return;
        });
        final PlayerListener playerListener = new PlayerListener();
        this.getServer().getPluginManager().registerEvents((Listener)playerListener, (Plugin)this);
        final VehicleListener vehicleListener = new VehicleListener();
        this.getServer().getPluginManager().registerEvents((Listener)vehicleListener, (Plugin)this);
        final EntityListener entityListener = new EntityListener();
        this.getServer().getPluginManager().registerEvents((Listener)entityListener, (Plugin)this);
        final MyPetEntityListener myPetEntityListener = new MyPetEntityListener();
        this.getServer().getPluginManager().registerEvents((Listener)myPetEntityListener, (Plugin)this);
        final LevelListener levelupListener = new LevelListener();
        this.getServer().getPluginManager().registerEvents((Listener)levelupListener, (Plugin)this);
        final WorldListener worldListener = new WorldListener();
        this.getServer().getPluginManager().registerEvents((Listener)worldListener, (Plugin)this);
        this.getCommand("petname").setExecutor((CommandExecutor)new CommandName());
        this.getCommand("petcall").setExecutor((CommandExecutor)new CommandCall());
        this.getCommand("petsendaway").setExecutor((CommandExecutor)new CommandSendAway());
        this.getCommand("petstop").setExecutor((CommandExecutor)new CommandStop());
        this.getCommand("petrelease").setExecutor((CommandExecutor)new CommandRelease());
        this.getCommand("mypet").setExecutor((CommandExecutor)new CommandHelp());
        this.getCommand("petinventory").setExecutor((CommandExecutor)new CommandInventory());
        this.getCommand("petpickup").setExecutor((CommandExecutor)new CommandPickup());
        this.getCommand("petbehavior").setExecutor((CommandExecutor)new CommandBehavior());
        this.getCommand("petinfo").setExecutor((CommandExecutor)new CommandInfo());
        this.getCommand("mypetadmin").setExecutor((CommandExecutor)new CommandAdmin());
        this.getCommand("petskill").setExecutor((CommandExecutor)new CommandSkill());
        this.getCommand("petchooseskilltree").setExecutor((CommandExecutor)new CommandChooseSkilltree());
        this.getCommand("petbeacon").setExecutor((CommandExecutor)new CommandBeacon());
        this.getCommand("petrespawn").setExecutor((CommandExecutor)new CommandRespawn());
        this.getCommand("petsettings").setExecutor((CommandExecutor)new CommandSettings());
        this.getCommand("petswitch").setExecutor((CommandExecutor)new CommandSwitch());
        this.getCommand("petstore").setExecutor((CommandExecutor)new CommandStore());
        this.getCommand("petlist").setExecutor((CommandExecutor)new CommandList());
        this.getCommand("petcapturehelper").setExecutor((CommandExecutor)new CommandCaptureHelper());
        this.getCommand("pettrade").setExecutor((CommandExecutor)new CommandTrade());
        this.getCommand("petshop").setExecutor((CommandExecutor)new CommandShop());
        WorldGroup.loadGroups(new File(this.getDataFolder().getPath(), "worldgroups.yml"));
        registerSkills();
        final File skilltreeFolder = new File(this.getDataFolder().getPath(), "skilltrees");
        this.getDataFolder().mkdirs();
        boolean createDefaultSkilltree = skilltreeFolder.mkdirs();
        final boolean createLocaleReadme = new File(this.getDataFolder(), "locale").mkdirs();
        new File(this.getDataFolder(), "logs").mkdirs();
        if (!createDefaultSkilltree) {
            final File legacyDefaultSkilltree = new File(skilltreeFolder, "default.st");
            if (legacyDefaultSkilltree.exists() && Util.getSha256FromFile(legacyDefaultSkilltree) == -4323392001800132707L) {
                createDefaultSkilltree = true;
                legacyDefaultSkilltree.delete();
            }
        }
        if (createDefaultSkilltree) {
            File skilltreeFile = new File(skilltreeFolder, "Combat.st.json");
            if (!skilltreeFile.exists()) {
                this.platformHelper.copyResource((Plugin)this, "skilltrees/Combat.st.json", new File(skilltreeFolder, "Combat.st.json"));
            }
            skilltreeFile = new File(skilltreeFolder, "Farm.st.json");
            if (!skilltreeFile.exists()) {
                this.platformHelper.copyResource((Plugin)this, "skilltrees/Farm.st.json", new File(skilltreeFolder, "Farm.st.json"));
            }
            skilltreeFile = new File(skilltreeFolder, "PvP.st.json");
            if (!skilltreeFile.exists()) {
                this.platformHelper.copyResource((Plugin)this, "skilltrees/PvP.st.json", new File(skilltreeFolder, "PvP.st.json"));
            }
            skilltreeFile = new File(skilltreeFolder, "Ride.st.json");
            if (!skilltreeFile.exists()) {
                this.platformHelper.copyResource((Plugin)this, "skilltrees/Ride.st.json", new File(skilltreeFolder, "Ride.st.json"));
            }
            skilltreeFile = new File(skilltreeFolder, "Utility.st.json");
            if (!skilltreeFile.exists()) {
                this.platformHelper.copyResource((Plugin)this, "skilltrees/Utility.st.json", new File(skilltreeFolder, "Utility.st.json"));
            }
            MyPetApi.getLogger().info("Default skilltree files created.");
        }
        MyPetApi.getSkilltreeManager().clearSkilltrees();
        SkillTreeLoaderJSON.loadSkilltrees(new File(this.getDataFolder(), "skilltrees"));
        for (int i = 0; i <= Configuration.Misc.MAX_STORED_PET_COUNT; ++i) {
            try {
                Bukkit.getPluginManager().addPermission(new Permission("MyPet.petstorage.limit." + i));
            }
            catch (final Exception ex) {}
        }
        if (createLocaleReadme) {
            this.platformHelper.copyResource((Plugin)this, "locale-readme.txt", new File(this.getDataFolder(), "locale" + File.separator + "readme.txt"));
        }
        Translation.init();
        for (final Team team : Bukkit.getScoreboardManager().getMainScoreboard().getTeams()) {
            if (team.getName().startsWith("MyPet-")) {
                team.unregister();
            }
        }
        if (Configuration.Repository.REPOSITORY_TYPE.equalsIgnoreCase("NBT")) {
            Configuration.Repository.REPOSITORY_TYPE = "SQLite";
            Configuration.Repository.CONVERT_FROM = "NBT";
            this.repo = new SqLiteRepository();
            try {
                this.repo.init();
            }
            catch (final RepositoryInitException e) {
                e.printStackTrace();
                this.repo = null;
            }
        }
        else if (Configuration.Repository.REPOSITORY_TYPE.equalsIgnoreCase("MySQL")) {
            MyPetApi.getLogger().info("Connect to MySQL database...");
            this.repo = new MySqlRepository();
            try {
                this.repo.init();
                MyPetApi.getLogger().info("MySQL connection successful.");
            }
            catch (final RepositoryInitException e) {
                MyPetApi.getLogger().warning("MySQL connection failed!");
                e.printStackTrace();
                this.repo = null;
            }
        }
        else if (Configuration.Repository.REPOSITORY_TYPE.equalsIgnoreCase("MongoDB")) {
            MyPetApi.getLogger().info("Connect to MongoDB database...");
            this.repo = new MongoDbRepository();
            try {
                this.repo.init();
                MyPetApi.getLogger().info("MongoDB connection successful.");
            }
            catch (final RepositoryInitException e) {
                MyPetApi.getLogger().warning("MongoDB connection failed!");
                e.printStackTrace();
                this.repo = null;
            }
        }
        if (this.repo == null) {
            MyPetApi.getLogger().info("Connect to SQLite database...");
            this.repo = new SqLiteRepository();
            try {
                this.repo.init();
                MyPetApi.getLogger().info("SQLite connection successful.");
            }
            catch (final RepositoryInitException ignored) {
                MyPetApi.getLogger().warning("SQLite connection failed!");
                this.setEnabled(false);
                return;
            }
        }
        Converter.convert();
        if (this.repo instanceof Scheduler) {
            Timer.addTask((Scheduler)this.repo);
        }
        final File shopConfig = new File(this.getDataFolder(), "pet-shops.yml");
        if (!shopConfig.exists()) {
            this.platformHelper.copyResource((Plugin)this, "pet-shops.yml", shopConfig);
        }
        new ShopManager();
        Timer.startTimer();
        updater.waitForDownload();
        this.pluginHookManager.enableHooks();
        this.serviceManager.activate(Load.State.AfterHooks);
        try {
            final Metrics metrics = new Metrics((Plugin)this, 778);
            if (metrics.isEnabled()) {
                metrics.addCustomChart(new Metrics.SingleLineChart("active_pets", () -> this.myPetManager.countActiveMyPets()));
                metrics.addCustomChart(new Metrics.SimplePie("build", MyPetVersion::getBuild));
                metrics.addCustomChart(new Metrics.SimplePie("update_mode", () -> {
                    String mode = "Disabled";
                    if (Configuration.Update.CHECK) {
                        mode = "Check";
                        if (Configuration.Update.DOWNLOAD) {
                            mode += " & Download";
                        }
                    }
                    return mode;
                }));
                metrics.addCustomChart(new Metrics.AdvancedPie("hooks", () -> {
                    final HashMap<String, Integer> activatedHooks = new HashMap<String, Integer>();
                    MyPetApi.getPluginHookManager().getHooks().iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final PluginHook hook = iterator2.next();
                        activatedHooks.put(hook.getPluginName(), 1);
                    }
                    return activatedHooks;
                }));
            }
        }
        catch (final Throwable e2) {
            this.errorReporter.sendError(e2, "Init Metrics failed");
        }
        this.getLogger().info("Version " + MyPetVersion.getVersion() + "-b" + MyPetVersion.getBuild() + ChatColor.GREEN + " ENABLED");
        this.isReady = true;
        this.serviceManager.activate(Load.State.OnReady);
        new BukkitRunnable() {
            public void run() {
                for (final Player player : MyPetPlugin.this.getServer().getOnlinePlayers()) {
                    MyPetPlugin.this.repo.getMyPetPlayer(player, new RepositoryCallback<MyPetPlayer>() {
                        @Override
                        public void callback(final MyPetPlayer p) {
                            if (p != null) {
                                final MyPetPlayerImpl onlinePlayer = (MyPetPlayerImpl)p;
                                onlinePlayer.setLastKnownName(player.getName());
                                if (!player.getUniqueId().equals(onlinePlayer.getOfflineUUID())) {
                                    if (onlinePlayer.getMojangUUID() == null) {
                                        onlinePlayer.setMojangUUID(player.getUniqueId());
                                    }
                                    onlinePlayer.setOnlineMode(true);
                                }
                                MyPetPlugin.this.playerManager.setOnline(onlinePlayer);
                                final WorldGroup joinGroup = WorldGroup.getGroupByWorld(player.getWorld().getName());
                                if (joinGroup.isDisabled()) {
                                    return;
                                }
                                if (onlinePlayer.hasMyPet()) {
                                    final MyPet myPet = onlinePlayer.getMyPet();
                                    if (!myPet.getWorldGroup().equals(joinGroup.getName())) {
                                        MyPetPlugin.this.myPetManager.deactivateMyPet(onlinePlayer, true);
                                    }
                                }
                                if (!onlinePlayer.hasMyPet() && onlinePlayer.hasMyPetInWorldGroup(joinGroup.getName())) {
                                    final UUID petUUID = onlinePlayer.getMyPetForWorldGroup(joinGroup.getName());
                                    MyPetApi.getRepository().getMyPet(petUUID, new RepositoryCallback<StoredMyPet>() {
                                        @Override
                                        public void callback(final StoredMyPet storedMyPet) {
                                            MyPetPlugin.this.myPetManager.activateMyPet(storedMyPet);
                                            if (onlinePlayer.hasMyPet()) {
                                                final MyPet myPet = onlinePlayer.getMyPet();
                                                final MyPetPlayer myPetPlayer = myPet.getOwner();
                                                if (myPet.wantsToRespawn() && myPetPlayer.hasMyPet()) {
                                                    final MyPet runMyPet = myPetPlayer.getMyPet();
                                                    switch (runMyPet.createEntity()) {
                                                        case Canceled: {
                                                            runMyPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Spawn.Prevent", myPet.getOwner()), runMyPet.getPetName()));
                                                            break;
                                                        }
                                                        case NoSpace: {
                                                            runMyPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Spawn.NoSpace", myPet.getOwner()), runMyPet.getPetName()));
                                                            break;
                                                        }
                                                        case NotAllowed: {
                                                            runMyPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.No.AllowedHere", myPet.getOwner()), myPet.getPetName()));
                                                            break;
                                                        }
                                                        case Dead: {
                                                            if (Configuration.Respawn.DISABLE_AUTO_RESPAWN) {
                                                                runMyPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Call.Dead", myPet.getOwner()), myPet.getPetName()));
                                                                break;
                                                            }
                                                            runMyPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Spawn.Respawn.In", myPet.getOwner()), myPet.getPetName(), myPet.getRespawnTime()));
                                                            break;
                                                        }
                                                        case Flying: {
                                                            runMyPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Spawn.Flying", myPet.getOwner()), myPet.getPetName()));
                                                            break;
                                                        }
                                                        case Success: {
                                                            runMyPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Command.Call.Success", myPet.getOwner()), runMyPet.getPetName()));
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    });
                                }
                                onlinePlayer.checkForDonation();
                            }
                        }
                    });
                }
            }
        }.runTaskLater((Plugin)this, 0L);
    }
    
    private void registerServices() {
        this.serviceManager.registerService(RepositoryMyPetConverterService.class);
        this.serviceManager.registerService(ItemDatabase.class);
        this.serviceManager.registerService(LeashFlagManager.class);
        this.serviceManager.registerService(ExperienceCache.class);
        this.serviceManager.registerService(ExperienceCalculatorManager.class);
        this.serviceManager.registerService(SkillManager.class);
        this.serviceManager.registerService(SkilltreeManager.class);
        this.serviceManager.registerService(ShopManager.class);
    }
    
    private void registerHooks() {
        this.pluginHookManager.registerHook(AncientHook.class);
        this.pluginHookManager.registerHook(BattleArenaHook.class);
        this.pluginHookManager.registerHook(BossShopProHook.class);
        this.pluginHookManager.registerHook(CitizensHook.class);
        this.pluginHookManager.registerHook(CombatLogXHook.class);
        this.pluginHookManager.registerHook(FabledSkyBlockHook.class);
        this.pluginHookManager.registerHook(FactionsHook.class);
        this.pluginHookManager.registerHook(GangsPlusHook.class);
        this.pluginHookManager.registerHook(GriefPreventionHook.class);
        this.pluginHookManager.registerHook(GriefPreventionPlusHook.class);
        this.pluginHookManager.registerHook(GuildsHook.class);
        this.pluginHookManager.registerHook(HeroesHook.class);
        this.pluginHookManager.registerHook(KingdomsHook.class);
        this.pluginHookManager.registerHook(LandsHook.class);
        this.pluginHookManager.registerHook(MagicSpellsHook.class);
        this.pluginHookManager.registerHook(McMMOHook.class);
        this.pluginHookManager.registerHook(MiniaturePetsHook.class);
        this.pluginHookManager.registerHook(MinigamesHook.class);
        this.pluginHookManager.registerHook(MobArenaHook.class);
        this.pluginHookManager.registerHook(MobStackerAHook.class);
        this.pluginHookManager.registerHook(MobStackerBHook.class);
        this.pluginHookManager.registerHook(MythicMobsHook.class);
        this.pluginHookManager.registerHook(NoCheatPlusHook.class);
        this.pluginHookManager.registerHook(PlaceholderApiHook.class);
        this.pluginHookManager.registerHook(PlotSquaredHook.class);
        this.pluginHookManager.registerHook(PreciousStonesHook.class);
        this.pluginHookManager.registerHook(PremiumVanishHook.class);
        this.pluginHookManager.registerHook(ProtocolLibHook.class);
        this.pluginHookManager.registerHook(PvPArenaHook.class);
        this.pluginHookManager.registerHook(PvPDiffTimerHook.class);
        this.pluginHookManager.registerHook(PvPManagerHook.class);
        this.pluginHookManager.registerHook(RedProtectHook.class);
        this.pluginHookManager.registerHook(ResidenceHook.class);
        this.pluginHookManager.registerHook(SimpleClansHook.class);
        this.pluginHookManager.registerHook(SkillApiHook.class);
        this.pluginHookManager.registerHook(StackMobHook.class);
        this.pluginHookManager.registerHook(SuperVanishHook.class);
        this.pluginHookManager.registerHook(SurvivalGamesHook.class);
        this.pluginHookManager.registerHook(TownyHook.class);
        this.pluginHookManager.registerHook(UltimateSurvivalGamesHook.class);
        this.pluginHookManager.registerHook(VaultHook.class);
        this.pluginHookManager.registerHook(WorldGuardHook.class);
        this.pluginHookManager.registerHook(WorldGuardCustomFlagsHook.class);
    }
    
    public static void registerSkills() {
        MyPetApi.getSkillManager().registerSkill(BackpackImpl.class);
        MyPetApi.getSkillManager().registerSkill(HealImpl.class);
        MyPetApi.getSkillManager().registerSkill(PickupImpl.class);
        MyPetApi.getSkillManager().registerSkill(BehaviorImpl.class);
        MyPetApi.getSkillManager().registerSkill(DamageImpl.class);
        MyPetApi.getSkillManager().registerSkill(ControlImpl.class);
        MyPetApi.getSkillManager().registerSkill(LifeImpl.class);
        MyPetApi.getSkillManager().registerSkill(PoisonImpl.class);
        MyPetApi.getSkillManager().registerSkill(RideImpl.class);
        MyPetApi.getSkillManager().registerSkill(ThornsImpl.class);
        MyPetApi.getSkillManager().registerSkill(FireImpl.class);
        MyPetApi.getSkillManager().registerSkill(BeaconImpl.class);
        MyPetApi.getSkillManager().registerSkill(WitherImpl.class);
        MyPetApi.getSkillManager().registerSkill(LightningImpl.class);
        MyPetApi.getSkillManager().registerSkill(SlowImpl.class);
        MyPetApi.getSkillManager().registerSkill(KnockbackImpl.class);
        MyPetApi.getSkillManager().registerSkill(RangedImpl.class);
        MyPetApi.getSkillManager().registerSkill(SprintImpl.class);
        MyPetApi.getSkillManager().registerSkill(StompImpl.class);
        MyPetApi.getSkillManager().registerSkill(ShieldImpl.class);
    }
    
    public static void registerLeashFlags() {
        MyPetApi.getLeashFlagManager().registerLeashFlag(new AdultFlag());
        MyPetApi.getLeashFlagManager().registerLeashFlag(new AngryFlag());
        MyPetApi.getLeashFlagManager().registerLeashFlag(new BabyFlag());
        MyPetApi.getLeashFlagManager().registerLeashFlag(new BelowHpFlag());
        MyPetApi.getLeashFlagManager().registerLeashFlag(new CanBreedFlag());
        MyPetApi.getLeashFlagManager().registerLeashFlag(new ChanceFlag());
        MyPetApi.getLeashFlagManager().registerLeashFlag(new ImpossibleFlag());
        MyPetApi.getLeashFlagManager().registerLeashFlag(new LowHpFlag());
        MyPetApi.getLeashFlagManager().registerLeashFlag(new ScreamingFlag());
        MyPetApi.getLeashFlagManager().registerLeashFlag(new SizeFlag());
        MyPetApi.getLeashFlagManager().registerLeashFlag(new TamedFlag());
        MyPetApi.getLeashFlagManager().registerLeashFlag(new UserCreatedFlag());
        MyPetApi.getLeashFlagManager().registerLeashFlag(new WildFlag());
        MyPetApi.getLeashFlagManager().registerLeashFlag(new WorldFlag());
    }
    
    public static void registerSkilltreeRequirements() {
        MyPetApi.getSkilltreeManager().registerRequirement(new NoSkilltreeRequirement());
        MyPetApi.getSkilltreeManager().registerRequirement(new PermissionRequirement());
        MyPetApi.getSkilltreeManager().registerRequirement(new PetLevelRequirement());
        MyPetApi.getSkilltreeManager().registerRequirement(new SkilltreeRequirement());
    }
    
    public PluginHookManager getPluginHookManager() {
        return this.pluginHookManager;
    }
    
    public ServiceManager getServiceManager() {
        return this.serviceManager;
    }
    
    public File getFile() {
        return super.getFile();
    }
    
    public MyPetInfo getMyPetInfo() {
        return this.petInfo;
    }
    
    public EntityRegistry getEntityRegistry() {
        return this.entityRegistry;
    }
    
    public CompatUtil getCompatUtil() {
        return this.compatUtil;
    }
    
    public PlayerManager getPlayerManager() {
        return this.playerManager;
    }
    
    public MyPetManager getMyPetManager() {
        return this.myPetManager;
    }
    
    public HookHelper getHookHelper() {
        return this.hookHelper;
    }
    
    public Repository getRepository() {
        return this.repo;
    }
    
    public PlatformHelper getPlatformHelper() {
        return this.platformHelper;
    }
    
    public SentryErrorReporter getErrorReporter() {
        return this.errorReporter;
    }
    
    private void replaceLogger() {
        try {
            final Field logger = ReflectionUtil.getField(JavaPlugin.class, "logger");
            if (logger != null) {
                logger.set(this, new MyPetLogger((Plugin)this));
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public boolean isDisabling() {
        return this.isDisabling;
    }
}
