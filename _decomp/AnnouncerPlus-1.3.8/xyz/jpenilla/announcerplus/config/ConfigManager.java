// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.config;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.loader.AbstractConfigurationLoader;
import org.bukkit.Bukkit;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4.ConfigurateComponentSerializer;
import xyz.jpenilla.announcerplus.config.serializer.SoundSerializer;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.sound.Sound;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializerCollection;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.meta.NodeResolver;
import java.lang.reflect.AnnotatedElement;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.ChatCentering;
import xyz.jpenilla.announcerplus.util.FunctionsKt;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.command.BukkitCommander;
import xyz.jpenilla.announcerplus.command.Commander;
import xyz.jpenilla.announcerplus.compatibility.PlaceholderAPIMiniMessagePreprocessor;
import java.util.Iterator;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import java.nio.file.LinkOption;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.CommentedConfigurationNode;
import java.nio.file.Files;
import java.util.Arrays;
import java.nio.file.attribute.FileAttribute;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationOptions;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.config.message.MessageConfig;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.hocon.HoconConfigurationLoader;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.ObjectMapper;
import xyz.jpenilla.announcerplus.util.LegacyChecker;
import java.nio.file.Path;
import java.util.logging.Logger;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.AnnouncerPlus;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.koin.core.component.KoinComponent;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ&\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u00072\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.0-H\u0002J\u0006\u0010/\u001a\u000200J\b\u00101\u001a\u000200H\u0002J\b\u00102\u001a\u000200H\u0002J\b\u00103\u001a\u000200H\u0002J\b\u00104\u001a\u000200H\u0002JZ\u00105\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u0002H706\"\u000e\b\u0000\u00107*\b\u0012\u0004\u0012\u00020908*\u00020\u00072\u0006\u0010:\u001a\u00020$2\u0006\u0010;\u001a\u00020<2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u0002H7\u0012\u0004\u0012\u0002090>2\f\u0010?\u001a\b\u0012\u0004\u0012\u0002000@H\u0002J=\u0010A\u001a\b\u0012\u0004\u0012\u0002HC0B\"\b\b\u0000\u0010C*\u00020D2\u0006\u0010;\u001a\u00020<2\u0006\u0010E\u001a\u0002HC2\u0006\u0010F\u001a\u00020$2\u0006\u0010G\u001a\u00020$H\u0002¢\u0006\u0002\u0010HJ\u0016\u0010O\u001a\u00020$2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020$J\u0018\u0010O\u001a\u00020$2\b\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010R\u001a\u00020$J$\u0010O\u001a\b\u0012\u0004\u0012\u00020$0U2\b\u0010V\u001a\u0004\u0018\u00010T2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020$0UR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0018\u0010\u0010\u001a\n \u000e*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\n \u000e*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001d\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001d\u0010(\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001d0#¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u001d\u0010I\u001a\u0004\u0018\u00010J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bK\u0010L¨\u0006X" }, d2 = { "Lxyz/jpenilla/announcerplus/config/ConfigManager;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;", "announcerPlus", "Lxyz/jpenilla/announcerplus/AnnouncerPlus;", "logger", "Ljava/util/logging/Logger;", "dataDirectory", "Ljava/nio/file/Path;", "<init>", "(Lxyz/jpenilla/announcerplus/AnnouncerPlus;Ljava/util/logging/Logger;Ljava/nio/file/Path;)V", "legacyChecker", "Lxyz/jpenilla/announcerplus/util/LegacyChecker;", "mapperFactory", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/ObjectMapper$Factory;", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/objectmapping/ObjectMapper$Factory;", "mainConfigPath", "Ljava/nio/file/Path;", "mainConfigLoader", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/hocon/HoconConfigurationLoader;", "mainConfig", "Lxyz/jpenilla/announcerplus/config/MainConfig;", "getMainConfig", "()Lxyz/jpenilla/announcerplus/config/MainConfig;", "setMainConfig", "(Lxyz/jpenilla/announcerplus/config/MainConfig;)V", "firstJoinConfigPath", "firstJoinConfigLoader", "firstJoinConfig", "Lxyz/jpenilla/announcerplus/config/JoinQuitConfig;", "getFirstJoinConfig", "()Lxyz/jpenilla/announcerplus/config/JoinQuitConfig;", "setFirstJoinConfig", "(Lxyz/jpenilla/announcerplus/config/JoinQuitConfig;)V", "messageConfigs", "Ljava/util/HashMap;", "", "Lxyz/jpenilla/announcerplus/config/message/MessageConfig;", "getMessageConfigs", "()Ljava/util/HashMap;", "joinQuitConfigs", "getJoinQuitConfigs", "createLoader", "path", "modifier", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationOptions;", "reload", "", "load", "save", "loadJoinQuitConfigs", "loadMessageConfigs", "loadConfigs", "", "T", "Lxyz/jpenilla/announcerplus/config/SelfSavable;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode;", "configTypeName", "upgrader", "Lxyz/jpenilla/announcerplus/config/ConfigurationUpgrader;", "factory", "Lxyz/jpenilla/announcerplus/config/NamedConfigurationFactory;", "noConfigs", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "upgradeNode", "Lxyz/jpenilla/announcerplus/config/ConfigurationUpgrader$UpgradeResult;", "N", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;", "node", "configType", "fileName", "(Lxyz/jpenilla/announcerplus/config/ConfigurationUpgrader;Lorg/spongepowered/configurate/ConfigurationNode;Ljava/lang/String;Ljava/lang/String;)Lxyz/jpenilla/announcerplus/config/ConfigurationUpgrader$UpgradeResult;", "preprocessor", "Lxyz/jpenilla/announcerplus/compatibility/PlaceholderAPIMiniMessagePreprocessor;", "getPreprocessor", "()Lxyz/jpenilla/announcerplus/compatibility/PlaceholderAPIMiniMessagePreprocessor;", "preprocessor$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "parse", "commander", "Lxyz/jpenilla/announcerplus/command/Commander;", "message", "commandSender", "Lorg/bukkit/command/CommandSender;", "", "player", "messages", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nConfigManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigManager.kt\nxyz/jpenilla/announcerplus/config/ConfigManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,302:1\n1863#2,2:303\n1863#2,2:305\n1557#2:309\n1628#2,3:310\n216#3,2:307\n*S KotlinDebug\n*F\n+ 1 ConfigManager.kt\nxyz/jpenilla/announcerplus/config/ConfigManager\n*L\n190#1:303,2\n232#1:305,2\n300#1:309\n300#1:310,3\n281#1:307,2\n*E\n" })
public final class ConfigManager implements KoinComponent
{
    @NotNull
    private final AnnouncerPlus announcerPlus;
    @NotNull
    private final Logger logger;
    @NotNull
    private final Path dataDirectory;
    @NotNull
    private final LegacyChecker legacyChecker;
    private final ObjectMapper.Factory mapperFactory;
    private final Path mainConfigPath;
    @NotNull
    private final HoconConfigurationLoader mainConfigLoader;
    public MainConfig mainConfig;
    private final Path firstJoinConfigPath;
    @NotNull
    private final HoconConfigurationLoader firstJoinConfigLoader;
    public JoinQuitConfig firstJoinConfig;
    @NotNull
    private final HashMap<String, MessageConfig> messageConfigs;
    @NotNull
    private final HashMap<String, JoinQuitConfig> joinQuitConfigs;
    @NotNull
    private final Lazy preprocessor$delegate;
    
    public ConfigManager(@NotNull final AnnouncerPlus announcerPlus, @NotNull final Logger logger, @NotNull final Path dataDirectory) {
        Intrinsics.checkNotNullParameter(announcerPlus, "announcerPlus");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(dataDirectory, "dataDirectory");
        this.announcerPlus = announcerPlus;
        this.logger = logger;
        this.dataDirectory = dataDirectory;
        this.legacyChecker = new LegacyChecker(this.logger);
        this.mapperFactory = ObjectMapper.factoryBuilder().addNodeResolver(ConfigManager::mapperFactory$lambda$0).build();
        this.mainConfigPath = this.dataDirectory.resolve("main.conf");
        final Path mainConfigPath = this.mainConfigPath;
        Intrinsics.checkNotNullExpressionValue(mainConfigPath, "mainConfigPath");
        this.mainConfigLoader = this.createLoader(mainConfigPath, ConfigManager::mainConfigLoader$lambda$1);
        this.firstJoinConfigPath = this.dataDirectory.resolve("first-join.conf");
        final Path firstJoinConfigPath = this.firstJoinConfigPath;
        Intrinsics.checkNotNullExpressionValue(firstJoinConfigPath, "firstJoinConfigPath");
        this.firstJoinConfigLoader = this.createLoader(firstJoinConfigPath, ConfigManager::firstJoinConfigLoader$lambda$2);
        this.messageConfigs = new HashMap<String, MessageConfig>();
        this.joinQuitConfigs = new HashMap<String, JoinQuitConfig>();
        this.reload();
        this.preprocessor$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)ConfigManager::preprocessor_delegate$lambda$11);
    }
    
    @NotNull
    public final MainConfig getMainConfig() {
        final MainConfig mainConfig = this.mainConfig;
        if (mainConfig != null) {
            return mainConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mainConfig");
        return null;
    }
    
    public final void setMainConfig(@NotNull final MainConfig <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.mainConfig = <set-?>;
    }
    
    @NotNull
    public final JoinQuitConfig getFirstJoinConfig() {
        final JoinQuitConfig firstJoinConfig = this.firstJoinConfig;
        if (firstJoinConfig != null) {
            return firstJoinConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("firstJoinConfig");
        return null;
    }
    
    public final void setFirstJoinConfig(@NotNull final JoinQuitConfig <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.firstJoinConfig = <set-?>;
    }
    
    @NotNull
    public final HashMap<String, MessageConfig> getMessageConfigs() {
        return this.messageConfigs;
    }
    
    @NotNull
    public final HashMap<String, JoinQuitConfig> getJoinQuitConfigs() {
        return this.joinQuitConfigs;
    }
    
    private final HoconConfigurationLoader createLoader(final Path path, final Function1<? super ConfigurationOptions, ? extends ConfigurationOptions> modifier) {
        final HoconConfigurationLoader build = ((AbstractConfigurationLoader.Builder<HoconConfigurationLoader.Builder, L>)((AbstractConfigurationLoader.Builder<HoconConfigurationLoader.Builder, L>)HoconConfigurationLoader.builder()).path(path)).defaultOptions(ConfigManager::createLoader$lambda$5).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }
    
    static /* synthetic */ HoconConfigurationLoader createLoader$default(final ConfigManager configManager, final Path path, Function1 modifier, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            modifier = ConfigManager::createLoader$lambda$3;
        }
        return configManager.createLoader(path, modifier);
    }
    
    public final void reload() {
        this.load();
        this.save();
    }
    
    private final void load() {
        final Path dataDirectory = this.dataDirectory;
        final FileAttribute[] original = new FileAttribute[0];
        Intrinsics.checkNotNullExpressionValue(Files.createDirectories(dataDirectory, (FileAttribute<?>[])Arrays.copyOf(original, original.length)), "createDirectories(...)");
        try {
            final CommentedConfigurationNode mainConfigRoot = this.mainConfigLoader.load();
            final MainConfig.Companion companion = MainConfig.Companion;
            Intrinsics.checkNotNull(mainConfigRoot);
            this.setMainConfig(companion.loadFrom(mainConfigRoot));
        }
        catch (final Exception e) {
            throw new IllegalArgumentException("Failed to load the 'main.conf' config file. This is likely due to misconfiguration.", e);
        }
        try {
            final CommentedConfigurationNode node = this.firstJoinConfigLoader.load();
            final Path firstJoinConfigPath = this.firstJoinConfigPath;
            Intrinsics.checkNotNullExpressionValue(firstJoinConfigPath, "firstJoinConfigPath");
            final Path path = firstJoinConfigPath;
            final LinkOption[] original2 = new LinkOption[0];
            if (Files.isRegularFile(path, (LinkOption[])Arrays.copyOf(original2, original2.length))) {
                final ConfigurationUpgrader upgrader = JoinQuitConfig.Companion;
                Intrinsics.checkNotNull(node);
                final ConfigurationNode node2 = node;
                final String configType = "first join";
                final Path firstJoinConfigPath2 = this.firstJoinConfigPath;
                Intrinsics.checkNotNullExpressionValue(firstJoinConfigPath2, "firstJoinConfigPath");
                this.upgradeNode(upgrader, node2, configType, PathsKt__PathUtilsKt.getName(firstJoinConfigPath2));
            }
            final JoinQuitConfig.Companion companion2 = JoinQuitConfig.Companion;
            Intrinsics.checkNotNull(node);
            this.setFirstJoinConfig(companion2.loadFrom(node, (String)null));
        }
        catch (final Exception e) {
            throw new IllegalArgumentException("Failed to load the 'first-join.conf' config file. This is likely due to misconfiguration.", e);
        }
        this.loadMessageConfigs();
        this.loadJoinQuitConfigs();
    }
    
    private final void save() {
        final CommentedConfigurationNode mainConfigRoot = this.mainConfigLoader.createNode();
        final MainConfig mainConfig = this.getMainConfig();
        Intrinsics.checkNotNull(mainConfigRoot);
        mainConfig.saveTo(mainConfigRoot);
        this.mainConfigLoader.save(mainConfigRoot);
        final CommentedConfigurationNode firstJoinConfigRoot = this.firstJoinConfigLoader.createNode();
        final JoinQuitConfig firstJoinConfig = this.getFirstJoinConfig();
        Intrinsics.checkNotNull(firstJoinConfigRoot);
        firstJoinConfig.saveTo(firstJoinConfigRoot);
        firstJoinConfigRoot.removeChild("quit-section");
        this.firstJoinConfigLoader.save(firstJoinConfigRoot);
    }
    
    private final void loadJoinQuitConfigs() {
        this.joinQuitConfigs.clear();
        final Path joinQuitConfigsDirectory = this.dataDirectory.resolve("join-quit-configs");
        final Function0 createDefaultConfig = ConfigManager::loadJoinQuitConfigs$lambda$7;
        final Map map = this.joinQuitConfigs;
        Intrinsics.checkNotNull(joinQuitConfigsDirectory);
        map.putAll(this.loadConfigs(joinQuitConfigsDirectory, "join quit", JoinQuitConfig.Companion, (NamedConfigurationFactory<? extends V, CommentedConfigurationNode>)JoinQuitConfig.Companion, createDefaultConfig));
    }
    
    private final void loadMessageConfigs() {
        final Collection<MessageConfig> values = this.messageConfigs.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        final Iterable $this$forEach$iv = values;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final MessageConfig p0 = (MessageConfig)element$iv;
            final int n = 0;
            p0.stop();
        }
        this.messageConfigs.clear();
        final Path messageConfigsDirectory = this.dataDirectory.resolve("message-configs");
        final Function0 createDefaultConfig = ConfigManager::loadMessageConfigs$lambda$9;
        final Map map = this.messageConfigs;
        Intrinsics.checkNotNull(messageConfigsDirectory);
        map.putAll(this.loadConfigs(messageConfigsDirectory, "message", MessageConfig.Companion, (NamedConfigurationFactory<? extends V, CommentedConfigurationNode>)MessageConfig.Companion, createDefaultConfig));
    }
    
    private final <T extends SelfSavable<CommentedConfigurationNode>> Map<String, T> loadConfigs(final Path $this$loadConfigs, final String configTypeName, final ConfigurationUpgrader upgrader, final NamedConfigurationFactory<T, CommentedConfigurationNode> factory, final Function0<Unit> noConfigs) {
        final LinkOption[] original = new LinkOption[0];
        if (Files.notExists($this$loadConfigs, (LinkOption[])Arrays.copyOf(original, original.length))) {
            final FileAttribute[] original2 = new FileAttribute[0];
            Intrinsics.checkNotNullExpressionValue(Files.createDirectories($this$loadConfigs, (FileAttribute<?>[])Arrays.copyOf(original2, original2.length)), "createDirectories(...)");
        }
        if (PathsKt__PathUtilsKt.listDirectoryEntries($this$loadConfigs, "*.conf").isEmpty()) {
            noConfigs.invoke();
        }
        final HashMap result = new HashMap();
        final Iterable $this$forEach$iv = PathsKt__PathUtilsKt.listDirectoryEntries($this$loadConfigs, "*.conf");
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Path configFile = (Path)element$iv;
            final int n = 0;
            final HoconConfigurationLoader loader = createLoader$default(this, configFile, null, 2, null);
            final String configName = PathsKt__PathUtilsKt.getNameWithoutExtension(configFile);
            try {
                final CommentedConfigurationNode node = loader.load();
                Intrinsics.checkNotNull(node);
                this.upgradeNode(upgrader, (ConfigurationNode)node, configTypeName, configName);
                final SelfSavable loadedConfiguration = factory.loadFrom(node, configName);
                loadedConfiguration.saveTo(node);
                result.put(configName, loadedConfiguration);
                loader.save(node);
            }
            catch (final Exception ex) {
                throw new IllegalArgumentException("Failed to load " + configTypeName + " config: " + PathsKt__PathUtilsKt.getName(configFile) + ". This is likely due to an invalid config file.", ex);
            }
        }
        return result;
    }
    
    private final <N extends ConfigurationNode> ConfigurationUpgrader.UpgradeResult<N> upgradeNode(final ConfigurationUpgrader upgrader, final N node, final String configType, final String fileName) {
        final ConfigurationUpgrader.UpgradeResult result = upgrader.upgrade(node);
        final int old = result.component1();
        final int new1 = result.component2();
        final boolean didUpgrade = result.component4();
        if (didUpgrade) {
            this.logger.info("Upgraded " + configType + " config '" + fileName + "' from " + ((old == -1) ? "un-versioned" : new StringBuilder().append('v').append(old).toString()) + " to v" + new1);
        }
        return result;
    }
    
    private final PlaceholderAPIMiniMessagePreprocessor getPreprocessor() {
        return this.preprocessor$delegate.getValue();
    }
    
    @NotNull
    public final String parse(@NotNull final Commander commander, @NotNull final String message) {
        Intrinsics.checkNotNullParameter(commander, "commander");
        Intrinsics.checkNotNullParameter(message, "message");
        if (commander instanceof BukkitCommander) {
            return this.parse(((BukkitCommander)commander).getCommandSender(), message);
        }
        throw new IllegalStateException(("Unknown sender type: " + commander.getClass().getName()).toString());
    }
    
    @NotNull
    public final String parse(@Nullable final CommandSender commandSender, @NotNull final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Object msg = null;
        msg = message;
        final Map $this$forEach$iv = this.getMainConfig().getCustomPlaceholders();
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n = 0;
            final String token = (String)entry.getKey();
            final String replacement = (String)entry.getValue();
            msg = StringsKt__StringsJVMKt.replace$default((String)msg, '{' + token + '}', replacement, false, 4, null);
        }
        msg = this.legacyChecker.check((String)msg);
        if (commandSender instanceof Player) {
            final PlaceholderAPIMiniMessagePreprocessor preprocessor = this.getPreprocessor();
            if (preprocessor != null) {
                final PlaceholderAPIMiniMessagePreprocessor $this$parse_u24lambda_u2413 = preprocessor;
                final int n2 = 0;
                msg = $this$parse_u24lambda_u2413.process((Player)commandSender, (String)msg);
            }
        }
        if (StringsKt__StringsJVMKt.startsWith$default((String)msg, "<center>", false, 2, null)) {
            msg = StringsKt__StringsJVMKt.replaceFirst$default((String)msg, "<center>", "", false, 4, null);
            final String spacePrefix = ChatCentering.spacePrefix(FunctionsKt.miniMessage((String)msg));
            Intrinsics.checkNotNullExpressionValue(spacePrefix, "spacePrefix(...)");
            final String spaces = spacePrefix;
            return spaces + (String)msg;
        }
        return (String)msg;
    }
    
    @NotNull
    public final List<String> parse(@Nullable final CommandSender player, @NotNull final List<String> messages) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "messages"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* messages */
        //     8: checkcast       Ljava/lang/Iterable;
        //    11: astore_3        /* $this$map$iv */
        //    12: iconst_0       
        //    13: istore          $i$f$map
        //    15: aload_3         /* $this$map$iv */
        //    16: astore          5
        //    18: new             Ljava/util/ArrayList;
        //    21: dup            
        //    22: aload_3         /* $this$map$iv */
        //    23: bipush          10
        //    25: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    28: invokespecial   java/util/ArrayList.<init>:(I)V
        //    31: checkcast       Ljava/util/Collection;
        //    34: astore          destination$iv$iv
        //    36: iconst_0       
        //    37: istore          $i$f$mapTo
        //    39: aload           $this$mapTo$iv$iv
        //    41: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    46: astore          8
        //    48: aload           8
        //    50: invokeinterface java/util/Iterator.hasNext:()Z
        //    55: ifeq            100
        //    58: aload           8
        //    60: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    65: astore          item$iv$iv
        //    67: aload           destination$iv$iv
        //    69: aload           item$iv$iv
        //    71: checkcast       Ljava/lang/String;
        //    74: astore          10
        //    76: astore          12
        //    78: iconst_0       
        //    79: istore          $i$a$-map-ConfigManager$parse$3
        //    81: aload_0         /* this */
        //    82: aload_1         /* player */
        //    83: aload           it
        //    85: invokevirtual   xyz/jpenilla/announcerplus/config/ConfigManager.parse:(Lorg/bukkit/command/CommandSender;Ljava/lang/String;)Ljava/lang/String;
        //    88: aload           12
        //    90: swap           
        //    91: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    96: pop            
        //    97: goto            48
        //   100: aload           destination$iv$iv
        //   102: checkcast       Ljava/util/List;
        //   105: nop            
        //   106: areturn        
        //    Signature:
        //  (Lorg/bukkit/command/CommandSender;Ljava/util/List<Ljava/lang/String;>;)Ljava/util/List<Ljava/lang/String;>;
        //    StackMapTable: 00 02 FF 00 30 00 09 07 00 02 07 02 A4 07 02 1B 07 01 EB 01 07 01 EB 07 02 EB 01 07 01 F1 00 00 33
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Koin getKoin() {
        return DefaultImpls.getKoin(this);
    }
    
    private static final NodeResolver mapperFactory$lambda$0(final String name, final AnnotatedElement annotatedElement) {
        Intrinsics.checkNotNull(name);
        return StringsKt__StringsJVMKt.endsWith$default(name, "$delegate", false, 2, null) ? NodeResolver.SKIP_FIELD : null;
    }
    
    private static final ConfigurationOptions mainConfigLoader$lambda$1(final ConfigManager this$0, final ConfigurationOptions it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        final ConfigurationOptions header = it.header(StringsKt__IndentKt.trimMargin$default(" \n          |     ___                                                 ____  __               __    \n          |    /   |  ____  ____  ____  __  ______  ________  _____/ __ \\/ /_  _______  __/ /_\n          |   / /| | / __ \\/ __ \\/ __ \\/ / / / __ \\/ ___/ _ \\/ ___/ /_/ / / / / / ___/ /_  __/\n          |  / ___ |/ / / / / / / /_/ / /_/ / / / / /__/  __/ /  / ____/ / /_/ (__  )   /_/   \n          | /_/  |_/_/ /_/_/ /_/\\____/\\__,_/_/ /_/\\___/\\___/_/  /_/   /_/\\__,_/____/  \n          | \n          |     v" + this$0.announcerPlus.getDescription().getVersion() + "\n      ", null, 1, null));
        Intrinsics.checkNotNullExpressionValue(header, "header(...)");
        return header;
    }
    
    private static final ConfigurationOptions firstJoinConfigLoader$lambda$2(final ConfigurationOptions it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final ConfigurationOptions header = it.header("If enabled in main.conf, this join config will be used when players join the server for the first time.\nAll other join configs will be skipped for first-join if this is enabled.");
        Intrinsics.checkNotNullExpressionValue(header, "header(...)");
        return header;
    }
    
    private static final ConfigurationOptions createLoader$lambda$3(final ConfigurationOptions it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }
    
    private static final void createLoader$lambda$5$lambda$4(final ConfigManager this$0, final TypeSerializerCollection.Builder it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        it.register(Sound.class, SoundSerializer.INSTANCE).register(MessageConfig.SimpleDuration.class, MessageConfig.SimpleDuration.Serializer.INSTANCE).registerAll(ConfigurateComponentSerializer.configurate().serializers()).registerAnnotatedObjects(this$0.mapperFactory);
    }
    
    private static final ConfigurationOptions createLoader$lambda$5(final Function1 $modifier, final ConfigManager this$0, final ConfigurationOptions options) {
        Intrinsics.checkNotNullParameter($modifier, "$modifier");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return $modifier.invoke(options.serializers(ConfigManager::createLoader$lambda$5$lambda$4));
    }
    
    private static final ConfigurationOptions loadJoinQuitConfigs$lambda$7$lambda$6(final ConfigurationOptions it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final ConfigurationOptions header = it.header("To give a player these join/quit messages give them the announcerplus.join.default\n  and announcerplus.quit.default permissions");
        Intrinsics.checkNotNullExpressionValue(header, "header(...)");
        return header;
    }
    
    private static final Unit loadJoinQuitConfigs$lambda$7(final ConfigManager this$0, final Path $joinQuitConfigsDirectory) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.logger.info("No join/quit configs found, creating default.conf");
        final Path defaultConfig = $joinQuitConfigsDirectory.resolve("default.conf");
        Intrinsics.checkNotNull(defaultConfig);
        final HoconConfigurationLoader defaultConfigLoader = this$0.createLoader(defaultConfig, ConfigManager::loadJoinQuitConfigs$lambda$7$lambda$6);
        final CommentedConfigurationNode defaultConfigRoot = defaultConfigLoader.createNode();
        final JoinQuitConfig joinQuitConfig = new JoinQuitConfig();
        Intrinsics.checkNotNull(defaultConfigRoot);
        joinQuitConfig.saveTo(defaultConfigRoot);
        defaultConfigLoader.save(defaultConfigRoot);
        return Unit.INSTANCE;
    }
    
    private static final ConfigurationOptions loadMessageConfigs$lambda$9$lambda$8(final ConfigurationOptions it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final ConfigurationOptions header = it.header("For a player to get these messages give them the announcerplus.messages.demo permission\n  If EssentialsX is installed, then giving a player the announcerplus.messages.demo.afk permission\n  will stop them from receiving these messages while afk");
        Intrinsics.checkNotNullExpressionValue(header, "header(...)");
        return header;
    }
    
    private static final Unit loadMessageConfigs$lambda$9(final ConfigManager this$0, final Path $messageConfigsDirectory) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.logger.info("No message configs found, creating demo.conf");
        final Path defaultConfig = $messageConfigsDirectory.resolve("demo.conf");
        Intrinsics.checkNotNull(defaultConfig);
        final HoconConfigurationLoader defaultConfigLoader = this$0.createLoader(defaultConfig, ConfigManager::loadMessageConfigs$lambda$9$lambda$8);
        final CommentedConfigurationNode defaultConfigRoot = defaultConfigLoader.createNode();
        final MessageConfig messageConfig = new MessageConfig();
        Intrinsics.checkNotNull(defaultConfigRoot);
        messageConfig.saveTo(defaultConfigRoot);
        defaultConfigLoader.save(defaultConfigRoot);
        return Unit.INSTANCE;
    }
    
    private static final PlaceholderAPIMiniMessagePreprocessor preprocessor_delegate$lambda$11() {
        return Bukkit.getServer().getPluginManager().isPluginEnabled("PlaceholderAPI") ? new PlaceholderAPIMiniMessagePreprocessor(FunctionsKt.getMiniMessage()) : null;
    }
}
