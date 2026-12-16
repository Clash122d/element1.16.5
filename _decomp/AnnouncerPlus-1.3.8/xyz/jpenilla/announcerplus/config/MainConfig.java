// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.config;

import java.util.Iterator;
import java.util.Set;
import xyz.jpenilla.announcerplus.util.FunctionsKt;
import org.bukkit.permissions.PermissionDefault;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.config.visitor.DuplicateCommentRemovingVisitor;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationVisitor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.CommentedConfigurationNode;
import xyz.jpenilla.announcerplus.lib.kotlin.TuplesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.meta.Comment;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\tR\u001e\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0007\"\u0004\b\u0014\u0010\tR\u001e\u0010\u0015\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0017\u0010\tR\u001e\u0010\u0018\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0007\"\u0004\b\u001a\u0010\tR(\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000eR(\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u000e¨\u0006'" }, d2 = { "Lxyz/jpenilla/announcerplus/config/MainConfig;", "", "<init>", "()V", "checkForUpdates", "", "getCheckForUpdates", "()Z", "setCheckForUpdates", "(Z)V", "customPlaceholders", "Ljava/util/HashMap;", "", "getCustomPlaceholders", "()Ljava/util/HashMap;", "enableBroadcasts", "getEnableBroadcasts", "setEnableBroadcasts", "joinFeatures", "getJoinFeatures", "setJoinFeatures", "quitFeatures", "getQuitFeatures", "setQuitFeatures", "firstJoinConfigEnabled", "getFirstJoinConfigEnabled", "setFirstJoinConfigEnabled", "randomJoinConfigs", "Ljava/util/ArrayList;", "Lxyz/jpenilla/announcerplus/config/MainConfig$JoinQuitPair;", "getRandomJoinConfigs", "randomQuitConfigs", "getRandomQuitConfigs", "saveTo", "", "node", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode;", "JoinQuitPair", "Companion", "AnnouncerPlus" })
public final class MainConfig
{
    @NotNull
    public static final Companion Companion;
    @Comment("Set whether to check for updates on startup")
    private boolean checkForUpdates;
    @Comment("Here you can define custom placeholders for use in plugin messages\n  These placeholders can be used like \"{placeholder}\", i.e. \"{nick}\" or \"{r}rainbow text{rc}\"")
    @NotNull
    private final HashMap<String, String> customPlaceholders;
    @Comment("This setting enables or disables all timed broadcasts")
    private boolean enableBroadcasts;
    @Comment("This setting enables or disables all Join event features")
    private boolean joinFeatures;
    @Comment("This setting enables or disables all Quit event features")
    private boolean quitFeatures;
    @Comment("This setting enables or disables the first-join.conf\nIf enabled, on a player's first join the first-join.conf will be used instead of any other join configs.")
    private boolean firstJoinConfigEnabled;
    @Comment("Here you can define randomized join configs.\n  To assign randomized join configs, give the announcerplus.randomjoin.demo permission, replacing demo with your randomized config\n  NOTE: The randomized config named 'demo' will be ignored by the plugin. You must choose a new name to use this feature.")
    @NotNull
    private final HashMap<String, ArrayList<JoinQuitPair>> randomJoinConfigs;
    @Comment("Here you can define randomized quit configs.\n  To assign randomized quit configs, give the announcerplus.randomquit.demo permission, replacing demo with your randomized config\n  NOTE: The randomized config named 'demo' will be ignored by the plugin. You must choose a new name to use this feature.")
    @NotNull
    private final HashMap<String, ArrayList<JoinQuitPair>> randomQuitConfigs;
    
    public MainConfig() {
        this.checkForUpdates = true;
        this.customPlaceholders = MapsKt__MapsKt.hashMapOf(TuplesKt.to("nick", "%essentials_nickname%"), TuplesKt.to("user", "%player_name%"), TuplesKt.to("prefix1", "<bold><blue>[<green>!</green>]</blue></bold>"), TuplesKt.to("r", "<rainbow>"), TuplesKt.to("rc", "</rainbow>"));
        this.enableBroadcasts = true;
        this.joinFeatures = true;
        this.quitFeatures = true;
        this.randomJoinConfigs = MapsKt__MapsKt.hashMapOf(TuplesKt.to("demo", CollectionsKt__CollectionsKt.arrayListOf(new JoinQuitPair("config_a", 0.1), new JoinQuitPair("config_b", 0.2))));
        this.randomQuitConfigs = MapsKt__MapsKt.hashMapOf(TuplesKt.to("demo", CollectionsKt__CollectionsKt.arrayListOf(new JoinQuitPair("config_a", 0.2), new JoinQuitPair("config_b", 0.1))));
    }
    
    public final boolean getCheckForUpdates() {
        return this.checkForUpdates;
    }
    
    public final void setCheckForUpdates(final boolean <set-?>) {
        this.checkForUpdates = <set-?>;
    }
    
    @NotNull
    public final HashMap<String, String> getCustomPlaceholders() {
        return this.customPlaceholders;
    }
    
    public final boolean getEnableBroadcasts() {
        return this.enableBroadcasts;
    }
    
    public final void setEnableBroadcasts(final boolean <set-?>) {
        this.enableBroadcasts = <set-?>;
    }
    
    public final boolean getJoinFeatures() {
        return this.joinFeatures;
    }
    
    public final void setJoinFeatures(final boolean <set-?>) {
        this.joinFeatures = <set-?>;
    }
    
    public final boolean getQuitFeatures() {
        return this.quitFeatures;
    }
    
    public final void setQuitFeatures(final boolean <set-?>) {
        this.quitFeatures = <set-?>;
    }
    
    public final boolean getFirstJoinConfigEnabled() {
        return this.firstJoinConfigEnabled;
    }
    
    public final void setFirstJoinConfigEnabled(final boolean <set-?>) {
        this.firstJoinConfigEnabled = <set-?>;
    }
    
    @NotNull
    public final HashMap<String, ArrayList<JoinQuitPair>> getRandomJoinConfigs() {
        return this.randomJoinConfigs;
    }
    
    @NotNull
    public final HashMap<String, ArrayList<JoinQuitPair>> getRandomQuitConfigs() {
        return this.randomQuitConfigs;
    }
    
    public final void saveTo(@NotNull final CommentedConfigurationNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        node.set((Object)this);
        node.visit((ConfigurationVisitor<Object, Object, Exception>)new DuplicateCommentRemovingVisitor());
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011" }, d2 = { "Lxyz/jpenilla/announcerplus/config/MainConfig$JoinQuitPair;", "", "<init>", "()V", "configName", "", "weight", "", "(Ljava/lang/String;D)V", "getConfigName", "()Ljava/lang/String;", "setConfigName", "(Ljava/lang/String;)V", "getWeight", "()D", "setWeight", "(D)V", "AnnouncerPlus" })
    public static final class JoinQuitPair
    {
        @Comment("The name of the config (the text before .conf in the file name)")
        @NotNull
        private String configName;
        @Comment("The weight of this config for random selection, 0.0-1.0")
        private double weight;
        
        public JoinQuitPair() {
            this.configName = "default";
            this.weight = 0.1;
        }
        
        public JoinQuitPair(@NotNull final String configName, final double weight) {
            Intrinsics.checkNotNullParameter(configName, "configName");
            this.configName = "default";
            this.weight = 0.1;
            this.configName = configName;
            this.weight = weight;
        }
        
        @NotNull
        public final String getConfigName() {
            return this.configName;
        }
        
        public final void setConfigName(@NotNull final String <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.configName = <set-?>;
        }
        
        public final double getWeight() {
            return this.weight;
        }
        
        public final void setWeight(final double <set-?>) {
            this.weight = <set-?>;
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b" }, d2 = { "Lxyz/jpenilla/announcerplus/config/MainConfig$Companion;", "", "<init>", "()V", "loadFrom", "Lxyz/jpenilla/announcerplus/config/MainConfig;", "node", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode;", "AnnouncerPlus" })
    @SourceDebugExtension({ "SMAP\nMainConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainConfig.kt\nxyz/jpenilla/announcerplus/config/MainConfig$Companion\n+ 2 ConfigurationNodeExtensions.kt\norg/spongepowered/configurate/kotlin/extensions/ConfigurationNodeExtensionsKt\n+ 3 ObjectMapping.kt\norg/spongepowered/configurate/kotlin/ObjectMappingKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,122:1\n61#2:123\n76#3:124\n1863#4,2:125\n1863#4,2:127\n*S KotlinDebug\n*F\n+ 1 MainConfig.kt\nxyz/jpenilla/announcerplus/config/MainConfig$Companion\n*L\n105#1:123\n105#1:124\n106#1:125,2\n109#1:127,2\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final MainConfig loadFrom(@NotNull final CommentedConfigurationNode node) {
            Intrinsics.checkNotNullParameter(node, "node");
            final ConfigurationNode $this$get$iv = node;
            final int $i$f$get = 0;
            final ConfigurationNode configurationNode = $this$get$iv;
            final int $i$f$typeTokenOf = 0;
            final MainConfig mainConfig = configurationNode.get((TypeToken<MainConfig>)new TypeToken<MainConfig>() {});
            if (mainConfig == null) {
                throw new IllegalStateException("Failed to deserialize MainConfig".toString());
            }
            final MainConfig config = mainConfig;
            final Set<String> keySet = config.getRandomJoinConfigs().keySet();
            Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
            Iterable $this$forEach$iv = keySet;
            int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final String it = (String)element$iv;
                final int n = 0;
                FunctionsKt.addDefaultPermission("announcerplus.randomjoin." + it, PermissionDefault.FALSE);
            }
            final Set<String> keySet2 = config.getRandomQuitConfigs().keySet();
            Intrinsics.checkNotNullExpressionValue(keySet2, "<get-keys>(...)");
            $this$forEach$iv = keySet2;
            $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final String it = (String)element$iv;
                final int n2 = 0;
                FunctionsKt.addDefaultPermission("announcerplus.randomquit." + it, PermissionDefault.FALSE);
            }
            return config;
        }
    }
}
