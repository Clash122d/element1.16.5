// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.config.message;

import xyz.jpenilla.announcerplus.lib.kotlin.TuplesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.text.MatchResult;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import java.lang.reflect.Type;
import java.util.Set;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.text.Regex;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import xyz.jpenilla.announcerplus.config.Transformations;
import java.util.Locale;
import org.bukkit.permissions.PermissionDefault;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.transformation.TransformAction;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.NodePath;
import xyz.jpenilla.announcerplus.config.NamedConfigurationFactory;
import xyz.jpenilla.announcerplus.config.ConfigurationUpgrader;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.Key;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.bukkit.Material;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import xyz.jpenilla.announcerplus.config.visitor.DuplicateCommentRemovingVisitor;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationVisitor;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience.Audience;
import net.milkbowl.vault.permission.Permission;
import xyz.jpenilla.announcerplus.compatibility.EssentialsHook;
import java.util.Iterator;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.sound.Sound;
import java.util.List;
import xyz.jpenilla.announcerplus.util.FunctionsKt;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import xyz.jpenilla.announcerplus.util.ExtensionsKt;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.config.ConfigManager;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Lambda;
import xyz.jpenilla.announcerplus.AnnouncerPlus;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.transformation.ConfigurationTransformation;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.ArrayDeque;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.util.TaskHandle;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.meta.Comment;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.meta.Setting;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.ConfigSerializable;
import xyz.jpenilla.announcerplus.lib.org.koin.core.component.KoinComponent;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.CommentedConfigurationNode;
import xyz.jpenilla.announcerplus.config.SelfSavable;

@ConfigSerializable
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u0000 E2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0003EFGB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010$\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0002H\u0002J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\fJ\u0010\u0010>\u001a\u00020'2\b\b\u0002\u0010?\u001a\u00020\u001cJ\u0010\u0010>\u001a\u00020'2\u0006\u0010@\u001a\u00020\bH\u0002J\u000e\u0010A\u001a\b\u0012\u0004\u0012\u00020\b0BH\u0002J\u0006\u0010C\u001a\u00020'J\u0010\u0010D\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0002H\u0016R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\nR\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001e\u0010$\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001a\u0010*\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0014\u0010/\u001a\b\u0012\u0002\b\u0003\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u00101\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b3\u00104R\u001b\u00107\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u00106\u001a\u0004\b9\u0010:R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020\b0=X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006H" }, d2 = { "Lxyz/jpenilla/announcerplus/config/message/MessageConfig;", "Lxyz/jpenilla/announcerplus/config/SelfSavable;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;", "<init>", "()V", "messages", "Ljava/util/ArrayList;", "Lxyz/jpenilla/announcerplus/config/message/Message;", "getMessages", "()Ljava/util/ArrayList;", "commands", "", "getCommands", "perPlayerCommands", "getPerPlayerCommands", "asPlayerCommands", "getAsPlayerCommands", "interval", "Lxyz/jpenilla/announcerplus/config/message/MessageConfig$SimpleDuration;", "getInterval", "()Lxyz/jpenilla/announcerplus/config/message/MessageConfig$SimpleDuration;", "setInterval", "(Lxyz/jpenilla/announcerplus/config/message/MessageConfig$SimpleDuration;)V", "initialDelay", "getInitialDelay", "setInitialDelay", "randomOrder", "", "getRandomOrder", "()Z", "setRandomOrder", "(Z)V", "removeDuplicateComments", "getRemoveDuplicateComments", "setRemoveDuplicateComments", "removeDisabledMessageElements", "getRemoveDisabledMessageElements", "setRemoveDisabledMessageElements", "", "node", "populate", "name", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "broadcastTask", "Lxyz/jpenilla/announcerplus/util/TaskHandle;", "announcerPlus", "Lxyz/jpenilla/announcerplus/AnnouncerPlus;", "getAnnouncerPlus", "()Lxyz/jpenilla/announcerplus/AnnouncerPlus;", "announcerPlus$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "configManager", "Lxyz/jpenilla/announcerplus/config/ConfigManager;", "getConfigManager", "()Lxyz/jpenilla/announcerplus/config/ConfigManager;", "configManager$delegate", "broadcastQueue", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/ArrayDeque;", "broadcast", "skipInitialDelay", "message", "shuffledMessages", "", "stop", "saveTo", "Companion", "TimeUnit", "SimpleDuration", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nMessageConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageConfig.kt\nxyz/jpenilla/announcerplus/config/message/MessageConfig\n+ 2 KoinComponent.kt\norg/koin/core/component/KoinComponentKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,377:1\n58#2,6:378\n58#2,6:384\n216#3,2:390\n1863#4,2:392\n1863#4,2:395\n1863#4,2:397\n1863#4,2:399\n1863#4,2:401\n1863#4,2:403\n1863#4,2:405\n1863#4,2:407\n1863#4,2:409\n1#5:394\n*S KotlinDebug\n*F\n+ 1 MessageConfig.kt\nxyz/jpenilla/announcerplus/config/message/MessageConfig\n*L\n201#1:378,6\n202#1:384,6\n168#1:390,2\n180#1:392,2\n235#1:395,2\n240#1:397,2\n243#1:399,2\n244#1:401,2\n247#1:403,2\n248#1:405,2\n253#1:407,2\n254#1:409,2\n*E\n" })
public final class MessageConfig implements SelfSavable<CommentedConfigurationNode>, KoinComponent
{
    @NotNull
    public static final Companion Companion;
    @Setting
    @Comment("The list of messages for a config")
    @NotNull
    private final ArrayList<Message> messages;
    @Setting("every-broadcast-commands")
    @Comment("These commands will run as console once each interval\n  Example: \"broadcast This is a test\"")
    @NotNull
    private final ArrayList<String> commands;
    @Setting("every-broadcast-per-player-commands")
    @Comment("These commands will run as console once per player each interval\n  Example: \"minecraft:give %player_name% dirt\"")
    @NotNull
    private final ArrayList<String> perPlayerCommands;
    @Setting("every-broadcast-as-player-commands")
    @Comment("These commands will run once per player each interval, as the player\n  Example: \"ap about\"")
    @NotNull
    private final ArrayList<String> asPlayerCommands;
    @Setting("interval-time")
    @Comment("The amount of time used for the interval. Parsing is quite flexible for durations of minutes, hours, or seconds. '3 minutes', '10m', '30 sec', and '2hrs' are some examples of valid values.")
    @NotNull
    private SimpleDuration interval;
    @Setting("startup-delay")
    @Comment("Delay before this broadcast starts it's interval at server startup/config reload. Useful to offset configs from each other. Same format as interval-time.")
    @NotNull
    private SimpleDuration initialDelay;
    @Setting("random-message-order")
    @Comment("Should the messages be sent in order of the config or in random order")
    private boolean randomOrder;
    @Comment("Should duplicate comments be removed from this config?")
    private boolean removeDuplicateComments;
    @Comment("Should disabled/inactive message elements be removed from this config?")
    private boolean removeDisabledMessageElements;
    public transient String name;
    @Nullable
    private transient TaskHandle<?> broadcastTask;
    @NotNull
    private final Lazy announcerPlus$delegate;
    @NotNull
    private final Lazy configManager$delegate;
    @NotNull
    private final transient ArrayDeque<Message> broadcastQueue;
    public static final int LATEST_VERSION = 1;
    @NotNull
    private static final ConfigurationTransformation.Versioned upgrader;
    
    public MessageConfig() {
        this.messages = CollectionsKt__CollectionsKt.arrayListOf(new Message(MessageConfig::messages$lambda$0), new Message(MessageConfig::messages$lambda$1), new Message(MessageConfig::messages$lambda$2), new Message(MessageConfig::messages$lambda$3), new Message(MessageConfig::messages$lambda$4), new Message(MessageConfig::messages$lambda$5), new Message(MessageConfig::messages$lambda$6));
        this.commands = new ArrayList<String>();
        this.perPlayerCommands = new ArrayList<String>();
        this.asPlayerCommands = new ArrayList<String>();
        this.interval = new SimpleDuration(3, TimeUnit.MINUTES, "3 minutes");
        this.initialDelay = SimpleDuration.Companion.getZERO();
        this.removeDuplicateComments = true;
        KoinComponent $this$inject_u24default$iv = this;
        Qualifier qualifier$iv = null;
        LazyThreadSafetyMode mode$iv = KoinPlatformTools.INSTANCE.defaultLazyMode();
        Function0 parameters$iv = null;
        int $i$f$inject = 0;
        this.announcerPlus$delegate = LazyKt__LazyJVMKt.lazy(mode$iv, (Function0<?>)new Function0<AnnouncerPlus>($this$inject_u24default$iv, qualifier$iv, parameters$iv) {
            @NotNull
            @Override
            public final AnnouncerPlus invoke() {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: getfield        xyz/jpenilla/announcerplus/config/message/MessageConfig$special$$inlined$inject$default$1.$this_inject:Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;
                //     4: astore_1       
                //     5: aload_0         /* this */
                //     6: getfield        xyz/jpenilla/announcerplus/config/message/MessageConfig$special$$inlined$inject$default$1.$qualifier:Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
                //     9: astore_2       
                //    10: aload_0         /* this */
                //    11: getfield        xyz/jpenilla/announcerplus/config/message/MessageConfig$special$$inlined$inject$default$1.$parameters:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
                //    14: astore_3        /* parameters$iv */
                //    15: iconst_0       
                //    16: istore          $i$f$get
                //    18: aload_1         /* $this$get$iv */
                //    19: instanceof      Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent;
                //    22: ifeq            54
                //    25: aload_1         /* $this$get$iv */
                //    26: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent;
                //    29: invokeinterface xyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent.getScope:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;
                //    34: astore          this_$iv$iv
                //    36: iconst_0       
                //    37: istore          $i$f$get
                //    39: aload           this_$iv$iv
                //    41: ldc             Lxyz/jpenilla/announcerplus/AnnouncerPlus;.class
                //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
                //    46: aload_2         /* qualifier$iv */
                //    47: aload_3         /* parameters$iv */
                //    48: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Ljava/lang/Object;
                //    51: goto            91
                //    54: aload_1         /* $this$get$iv */
                //    55: invokeinterface xyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent.getKoin:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;
                //    60: astore          this_$iv$iv
                //    62: iconst_0       
                //    63: istore          $i$f$get
                //    65: aload           this_$iv$iv
                //    67: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/Koin.getScopeRegistry:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry;
                //    70: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry.getRootScope:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;
                //    73: astore          this_$iv$iv$iv
                //    75: iconst_0       
                //    76: istore          $i$f$get
                //    78: aload           this_$iv$iv$iv
                //    80: ldc             Lxyz/jpenilla/announcerplus/AnnouncerPlus;.class
                //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
                //    85: aload_2         /* qualifier$iv */
                //    86: aload_3         /* parameters$iv */
                //    87: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Ljava/lang/Object;
                //    90: nop            
                //    91: nop            
                //    92: areturn        
                //    Signature:
                //  ()Lxyz/jpenilla/announcerplus/AnnouncerPlus;
                //    StackMapTable: 00 02 FF 00 36 00 05 07 00 02 07 00 4C 07 00 4E 07 00 07 01 00 00 FF 00 24 00 07 07 00 02 07 00 4C 07 00 4E 07 00 07 01 07 00 5F 01 00 01 07 00 5F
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
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1151)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
        });
        $this$inject_u24default$iv = this;
        qualifier$iv = null;
        mode$iv = KoinPlatformTools.INSTANCE.defaultLazyMode();
        parameters$iv = null;
        $i$f$inject = 0;
        this.configManager$delegate = LazyKt__LazyJVMKt.lazy(mode$iv, (Function0<?>)new Function0<ConfigManager>($this$inject_u24default$iv, qualifier$iv, parameters$iv) {
            @NotNull
            @Override
            public final ConfigManager invoke() {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: getfield        xyz/jpenilla/announcerplus/config/message/MessageConfig$special$$inlined$inject$default$2.$this_inject:Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;
                //     4: astore_1       
                //     5: aload_0         /* this */
                //     6: getfield        xyz/jpenilla/announcerplus/config/message/MessageConfig$special$$inlined$inject$default$2.$qualifier:Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
                //     9: astore_2       
                //    10: aload_0         /* this */
                //    11: getfield        xyz/jpenilla/announcerplus/config/message/MessageConfig$special$$inlined$inject$default$2.$parameters:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
                //    14: astore_3        /* parameters$iv */
                //    15: iconst_0       
                //    16: istore          $i$f$get
                //    18: aload_1         /* $this$get$iv */
                //    19: instanceof      Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent;
                //    22: ifeq            54
                //    25: aload_1         /* $this$get$iv */
                //    26: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent;
                //    29: invokeinterface xyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent.getScope:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;
                //    34: astore          this_$iv$iv
                //    36: iconst_0       
                //    37: istore          $i$f$get
                //    39: aload           this_$iv$iv
                //    41: ldc             Lxyz/jpenilla/announcerplus/config/ConfigManager;.class
                //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
                //    46: aload_2         /* qualifier$iv */
                //    47: aload_3         /* parameters$iv */
                //    48: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Ljava/lang/Object;
                //    51: goto            91
                //    54: aload_1         /* $this$get$iv */
                //    55: invokeinterface xyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent.getKoin:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;
                //    60: astore          this_$iv$iv
                //    62: iconst_0       
                //    63: istore          $i$f$get
                //    65: aload           this_$iv$iv
                //    67: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/Koin.getScopeRegistry:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry;
                //    70: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry.getRootScope:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;
                //    73: astore          this_$iv$iv$iv
                //    75: iconst_0       
                //    76: istore          $i$f$get
                //    78: aload           this_$iv$iv$iv
                //    80: ldc             Lxyz/jpenilla/announcerplus/config/ConfigManager;.class
                //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
                //    85: aload_2         /* qualifier$iv */
                //    86: aload_3         /* parameters$iv */
                //    87: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Ljava/lang/Object;
                //    90: nop            
                //    91: nop            
                //    92: areturn        
                //    Signature:
                //  ()Lxyz/jpenilla/announcerplus/config/ConfigManager;
                //    StackMapTable: 00 02 FF 00 36 00 05 07 00 02 07 00 4C 07 00 4E 07 00 07 01 00 00 FF 00 24 00 07 07 00 02 07 00 4C 07 00 4E 07 00 07 01 07 00 5F 01 00 01 07 00 5F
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
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1151)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
        });
        this.broadcastQueue = new ArrayDeque<Message>();
    }
    
    @NotNull
    public final ArrayList<Message> getMessages() {
        return this.messages;
    }
    
    @NotNull
    public final ArrayList<String> getCommands() {
        return this.commands;
    }
    
    @NotNull
    public final ArrayList<String> getPerPlayerCommands() {
        return this.perPlayerCommands;
    }
    
    @NotNull
    public final ArrayList<String> getAsPlayerCommands() {
        return this.asPlayerCommands;
    }
    
    @NotNull
    public final SimpleDuration getInterval() {
        return this.interval;
    }
    
    public final void setInterval(@NotNull final SimpleDuration <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.interval = <set-?>;
    }
    
    @NotNull
    public final SimpleDuration getInitialDelay() {
        return this.initialDelay;
    }
    
    public final void setInitialDelay(@NotNull final SimpleDuration <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.initialDelay = <set-?>;
    }
    
    public final boolean getRandomOrder() {
        return this.randomOrder;
    }
    
    public final void setRandomOrder(final boolean <set-?>) {
        this.randomOrder = <set-?>;
    }
    
    public final boolean getRemoveDuplicateComments() {
        return this.removeDuplicateComments;
    }
    
    public final void setRemoveDuplicateComments(final boolean <set-?>) {
        this.removeDuplicateComments = <set-?>;
    }
    
    public final boolean getRemoveDisabledMessageElements() {
        return this.removeDisabledMessageElements;
    }
    
    public final void setRemoveDisabledMessageElements(final boolean <set-?>) {
        this.removeDisabledMessageElements = <set-?>;
    }
    
    private final void removeDisabledMessageElements(final CommentedConfigurationNode node) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: iconst_1       
        //     2: anewarray       Ljava/lang/Object;
        //     5: astore_3       
        //     6: aload_3        
        //     7: iconst_0       
        //     8: ldc_w           "messages"
        //    11: aastore        
        //    12: aload_3        
        //    13: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode.node:([Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ScopedConfigurationNode;
        //    18: checkcast       Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode;
        //    21: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode.childrenList:()Ljava/util/List;
        //    26: checkcast       Ljava/lang/Iterable;
        //    29: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    34: astore_2       
        //    35: iconst_0       
        //    36: istore_3       
        //    37: aload_2        
        //    38: invokeinterface java/util/Iterator.hasNext:()Z
        //    43: ifeq            490
        //    46: iload_3        
        //    47: istore          i
        //    49: iload_3        
        //    50: iconst_1       
        //    51: iadd           
        //    52: istore_3       
        //    53: aload_2        
        //    54: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    59: checkcast       Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode;
        //    62: astore          message
        //    64: iload           i
        //    66: ifeq            37
        //    69: iconst_4       
        //    70: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //    73: astore          6
        //    75: aload           6
        //    77: iconst_0       
        //    78: ldc_w           Lxyz/jpenilla/announcerplus/config/message/ActionBarSettings;.class
        //    81: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //    84: ldc_w           "action-bar"
        //    87: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //    90: aastore        
        //    91: aload           6
        //    93: iconst_1       
        //    94: ldc_w           Lxyz/jpenilla/announcerplus/config/message/BossBarSettings;.class
        //    97: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   100: ldc_w           "boss-bar"
        //   103: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   106: aastore        
        //   107: aload           6
        //   109: iconst_2       
        //   110: ldc_w           Lxyz/jpenilla/announcerplus/config/message/TitleSettings;.class
        //   113: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   116: ldc_w           "title"
        //   119: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   122: aastore        
        //   123: aload           6
        //   125: iconst_3       
        //   126: ldc             Lxyz/jpenilla/announcerplus/config/message/ToastSettings;.class
        //   128: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   131: ldc_w           "toast"
        //   134: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   137: aastore        
        //   138: aload           6
        //   140: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapOf:([Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;)Ljava/util/Map;
        //   143: astore          6
        //   145: nop            
        //   146: iconst_0       
        //   147: istore          $i$f$forEach
        //   149: aload           $this$forEach$iv
        //   151: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   156: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   161: astore          8
        //   163: aload           8
        //   165: invokeinterface java/util/Iterator.hasNext:()Z
        //   170: ifeq            297
        //   173: aload           8
        //   175: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   180: checkcast       Ljava/util/Map$Entry;
        //   183: astore          element$iv
        //   185: aload           element$iv
        //   187: astore          10
        //   189: iconst_0       
        //   190: istore          $i$a$-forEach-MessageConfig$removeDisabledMessageElements$1
        //   192: aload           10
        //   194: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   199: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   202: astore          type
        //   204: aload           10
        //   206: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   211: checkcast       Ljava/lang/String;
        //   214: astore          childName
        //   216: aload           message
        //   218: iconst_1       
        //   219: anewarray       Ljava/lang/Object;
        //   222: astore          14
        //   224: aload           14
        //   226: iconst_0       
        //   227: aload           childName
        //   229: aastore        
        //   230: aload           14
        //   232: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode.node:([Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ScopedConfigurationNode;
        //   237: checkcast       Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode;
        //   240: aload           type
        //   242: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/JvmClassMappingKt.getJavaClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;)Ljava/lang/Class;
        //   245: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode.get:(Ljava/lang/Class;)Ljava/lang/Object;
        //   250: checkcast       Lxyz/jpenilla/announcerplus/config/message/MessageElement;
        //   253: dup            
        //   254: ifnonnull       261
        //   257: pop            
        //   258: goto            293
        //   261: astore          15
        //   263: aload           15
        //   265: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   268: aload           15
        //   270: astore          element
        //   272: aload           element
        //   274: invokeinterface xyz/jpenilla/announcerplus/config/message/MessageElement.isEnabled:()Z
        //   279: ifne            292
        //   282: aload           message
        //   284: aload           childName
        //   286: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode.removeChild:(Ljava/lang/Object;)Z
        //   291: pop            
        //   292: nop            
        //   293: nop            
        //   294: goto            163
        //   297: nop            
        //   298: iconst_4       
        //   299: anewarray       Ljava/lang/String;
        //   302: astore          6
        //   304: aload           6
        //   306: iconst_0       
        //   307: ldc_w           "commands"
        //   310: aastore        
        //   311: aload           6
        //   313: iconst_1       
        //   314: ldc_w           "message-text"
        //   317: aastore        
        //   318: aload           6
        //   320: iconst_2       
        //   321: ldc_w           "per-player-commands"
        //   324: aastore        
        //   325: aload           6
        //   327: iconst_3       
        //   328: ldc_w           "as-player-commands"
        //   331: aastore        
        //   332: aload           6
        //   334: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   337: checkcast       Ljava/lang/Iterable;
        //   340: astore          6
        //   342: nop            
        //   343: iconst_0       
        //   344: istore          $i$f$forEach
        //   346: aload           $this$forEach$iv
        //   348: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   353: astore          8
        //   355: aload           8
        //   357: invokeinterface java/util/Iterator.hasNext:()Z
        //   362: ifeq            431
        //   365: aload           8
        //   367: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   372: astore          element$iv
        //   374: aload           element$iv
        //   376: checkcast       Ljava/lang/String;
        //   379: astore          name
        //   381: iconst_0       
        //   382: istore          $i$a$-forEach-MessageConfig$removeDisabledMessageElements$2
        //   384: aload           message
        //   386: iconst_1       
        //   387: anewarray       Ljava/lang/Object;
        //   390: astore          12
        //   392: aload           12
        //   394: iconst_0       
        //   395: aload           name
        //   397: aastore        
        //   398: aload           12
        //   400: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode.node:([Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ScopedConfigurationNode;
        //   405: checkcast       Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode;
        //   408: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode.empty:()Z
        //   413: ifeq            426
        //   416: aload           message
        //   418: aload           name
        //   420: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode.removeChild:(Ljava/lang/Object;)Z
        //   425: pop            
        //   426: nop            
        //   427: nop            
        //   428: goto            355
        //   431: nop            
        //   432: aload           message
        //   434: iconst_1       
        //   435: anewarray       Ljava/lang/Object;
        //   438: astore          6
        //   440: aload           6
        //   442: iconst_0       
        //   443: ldc_w           "sounds"
        //   446: aastore        
        //   447: aload           6
        //   449: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode.node:([Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ScopedConfigurationNode;
        //   454: checkcast       Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode;
        //   457: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode.empty:()Z
        //   462: ifeq            37
        //   465: aload           message
        //   467: ldc_w           "sounds"
        //   470: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode.removeChild:(Ljava/lang/Object;)Z
        //   475: pop            
        //   476: aload           message
        //   478: ldc_w           "sounds-randomized"
        //   481: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode.removeChild:(Ljava/lang/Object;)Z
        //   486: pop            
        //   487: goto            37
        //   490: return         
        //    StackMapTable: 00 0A FD 00 25 07 01 4D 01 FF 00 7D 00 09 07 00 02 07 01 3E 07 01 4D 01 01 07 01 3E 07 00 63 01 07 01 4D 00 00 FF 00 61 00 0F 07 00 02 07 01 3E 07 01 4D 01 01 07 01 3E 07 00 63 01 07 01 4D 07 00 61 07 00 61 01 07 01 82 07 01 87 07 01 95 00 01 07 01 93 FD 00 1E 07 01 93 07 01 93 F9 00 00 FF 00 03 00 09 07 00 02 07 01 3E 07 01 4D 01 01 07 01 3E 07 00 63 01 07 01 4D 00 00 FF 00 39 00 09 07 00 02 07 01 3E 07 01 4D 01 01 07 01 3E 07 01 47 01 07 01 4D 00 00 FF 00 46 00 0D 07 00 02 07 01 3E 07 01 4D 01 01 07 01 3E 07 01 47 01 07 01 4D 07 00 05 07 01 87 01 07 01 95 00 00 FF 00 04 00 09 07 00 02 07 01 3E 07 01 4D 01 01 07 01 3E 07 01 47 01 07 01 4D 00 00 FF 00 3A 00 04 07 00 02 07 01 3E 07 01 4D 01 00 00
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
    public final MessageConfig populate(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final MessageConfig $this$populate_u24lambda_u249 = this;
        final int n = 0;
        $this$populate_u24lambda_u249.setName(name);
        return this;
    }
    
    @NotNull
    public final String getName() {
        final String name = this.name;
        if (name != null) {
            return name;
        }
        Intrinsics.throwUninitializedPropertyAccessException("name");
        return null;
    }
    
    public final void setName(@NotNull final String <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.name = <set-?>;
    }
    
    private final AnnouncerPlus getAnnouncerPlus() {
        return this.announcerPlus$delegate.getValue();
    }
    
    private final ConfigManager getConfigManager() {
        return this.configManager$delegate.getValue();
    }
    
    public final void broadcast(final boolean skipInitialDelay) {
        this.stop();
        this.broadcastQueue.clear();
        this.broadcastQueue.addAll(this.shuffledMessages());
        if (!this.broadcastQueue.isEmpty()) {
            this.broadcastTask = ExtensionsKt.asyncTimer(this.getAnnouncerPlus(), skipInitialDelay ? 0L : this.initialDelay.getTicks(), this.interval.getTicks(), MessageConfig::broadcast$lambda$10);
        }
    }
    
    private final void broadcast(final Message message) {
        final Collection onlinePlayers = Bukkit.getOnlinePlayers();
        Intrinsics.checkNotNullExpressionValue(onlinePlayers, "getOnlinePlayers(...)");
        for (final Player onlinePlayer : CollectionsKt___CollectionsKt.toList((Iterable<? extends Player>)onlinePlayers)) {
            if (this.getAnnouncerPlus().getEssentials() != null) {
                final EssentialsHook essentials = this.getAnnouncerPlus().getEssentials();
                Intrinsics.checkNotNull(essentials);
                Intrinsics.checkNotNull(onlinePlayer);
                if (essentials.isAfk(onlinePlayer)) {
                    final Permission perms = this.getAnnouncerPlus().getPerms();
                    Intrinsics.checkNotNull(perms);
                    if (perms.playerHas(onlinePlayer, this.getAnnouncerPlus().getName() + ".messages." + this.getName() + ".afk")) {
                        continue;
                    }
                }
            }
            final Permission perms2 = this.getAnnouncerPlus().getPerms();
            Intrinsics.checkNotNull(perms2);
            if (perms2.playerHas(onlinePlayer, this.getAnnouncerPlus().getName() + ".messages." + this.getName())) {
                final Message $this$broadcast_u24lambda_u2413 = message;
                final int n = 0;
                final Audience player = this.getAnnouncerPlus().audiences().player(onlinePlayer);
                Intrinsics.checkNotNullExpressionValue(player, "player(...)");
                final Audience audience = player;
                if ($this$broadcast_u24lambda_u2413.getMessageText().size() != 0) {
                    final Iterable $this$forEach$iv = $this$broadcast_u24lambda_u2413.getMessageText();
                    final int $i$f$forEach = 0;
                    for (final Object element$iv : $this$forEach$iv) {
                        final String it = (String)element$iv;
                        final int n2 = 0;
                        audience.sendMessage(FunctionsKt.miniMessage(this.getConfigManager().parse((CommandSender)onlinePlayer, it)));
                    }
                }
                ExtensionsKt.playSounds(audience, $this$broadcast_u24lambda_u2413.getSounds(), $this$broadcast_u24lambda_u2413.getSoundsRandomized());
                final Iterable $this$forEach$iv = $this$broadcast_u24lambda_u2413.messageElements();
                final int $i$f$forEach = 0;
                for (final Object element$iv : $this$forEach$iv) {
                    final MessageElement it2 = (MessageElement)element$iv;
                    final int n3 = 0;
                    final MessageElement messageElement = it2;
                    Intrinsics.checkNotNull(onlinePlayer);
                    messageElement.displayIfEnabled(onlinePlayer);
                }
                ExtensionsKt.scheduleGlobal$default((Plugin)this.getAnnouncerPlus(), 0L, MessageConfig::broadcast$lambda$16, 1, null);
                final Plugin plugin = (Plugin)this.getAnnouncerPlus();
                Intrinsics.checkNotNull(onlinePlayer);
                ExtensionsKt.schedule$default(plugin, (Entity)onlinePlayer, 0L, MessageConfig::broadcast$lambda$19, 2, null);
            }
        }
        ExtensionsKt.scheduleGlobal$default((Plugin)this.getAnnouncerPlus(), 0L, MessageConfig::broadcast$lambda$22, 1, null);
    }
    
    private final List<Message> shuffledMessages() {
        if (this.randomOrder) {
            return CollectionsKt__CollectionsJVMKt.shuffled((Iterable<? extends Message>)this.messages);
        }
        return this.messages;
    }
    
    public final void stop() {
        final TaskHandle<?> broadcastTask = this.broadcastTask;
        if (broadcastTask != null) {
            broadcastTask.cancel();
        }
    }
    
    @Override
    public void saveTo(@NotNull final CommentedConfigurationNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        node.set((Object)this);
        final CommentedConfigurationNode $this$saveTo_u24lambda_u2423 = node.node(new Object[] { "version" });
        final int n = 0;
        $this$saveTo_u24lambda_u2423.set((Object)1);
        $this$saveTo_u24lambda_u2423.comment("The version of this configuration. For internal use only, do not modify.");
        if (this.removeDisabledMessageElements) {
            this.removeDisabledMessageElements(node);
        }
        if (this.removeDuplicateComments) {
            node.visit((ConfigurationVisitor<Object, Object, Exception>)new DuplicateCommentRemovingVisitor());
        }
    }
    
    @NotNull
    @Override
    public Koin getKoin() {
        return DefaultImpls.getKoin(this);
    }
    
    private static final Unit messages$lambda$0(final Message $this$Message) {
        Intrinsics.checkNotNullParameter($this$Message, "$this$Message");
        $this$Message.messages("<center><rainbow>Test AnnouncerPlus broadcast!");
        return Unit.INSTANCE;
    }
    
    private static final Unit messages$lambda$1(final Message $this$Message) {
        Intrinsics.checkNotNullParameter($this$Message, "$this$Message");
        $this$Message.setBossBar(new BossBarSettings(25, "{animate:flash:YELLOW:PURPLE:40}", "<green>-| <white>{animate:scrolltext:Hello this is an example Boss Bar announcement:20:3}</white> |-"));
        return Unit.INSTANCE;
    }
    
    private static final Unit messages$lambda$2(final Message $this$Message) {
        Intrinsics.checkNotNullParameter($this$Message, "$this$Message");
        $this$Message.messages("{prefix1} 1. <gradient:blue:green:blue>Multi-line test AnnouncerPlus broadcast", "{prefix1} 2. <gradient:red:gold:red>Line number two of three", "{prefix1} 3. <bold><rainbow>this is the last line (line 3)");
        $this$Message.setToast(new ToastSettings(Material.NETHER_STAR, ToastSettings.FrameType.CHALLENGE, "<gradient:green:blue><bold><italic>AnnouncerPlus", "<rainbow>This is a Toast message!", false, 0, 48, null));
        return Unit.INSTANCE;
    }
    
    private static final Unit messages$lambda$3(final Message $this$Message) {
        Intrinsics.checkNotNullParameter($this$Message, "$this$Message");
        $this$Message.messages("{prefix1} Test <gradient:blue:aqua>AnnouncerPlus</gradient> broadcast with sound<green>!");
        $this$Message.sounds(Sound.sound().type(Key.key("minecraft:entity.strider.happy")).source(Sound.Source.MASTER).volume(1.0f).pitch(1.0f).seed(1234L).build(), Sound.sound(Key.key("minecraft:entity.villager.ambient"), Sound.Source.MASTER, 1.0f, 1.0f), Sound.sound(Key.key("minecraft:block.note_block.cow_bell"), Sound.Source.MASTER, 1.0f, 1.0f));
        return Unit.INSTANCE;
    }
    
    private static final Unit messages$lambda$4(final Message $this$Message) {
        Intrinsics.checkNotNullParameter($this$Message, "$this$Message");
        $this$Message.messages("{prefix1} Use <click:run_command:/ap about><hover:show_text:'<rainbow>Click to run!'><rainbow>/ap about</rainbow></hover></click> to check the plugin version");
        $this$Message.setActionBar(new ActionBarSettings(true, 15, "<{animate:randomcolor:pulse:25}>-| <white>{animate:scrolltext:Hello there this is some very long text being displayed in a scrolling window!! =):20:3}</white> |-"));
        return Unit.INSTANCE;
    }
    
    private static final Unit messages$lambda$5(final Message $this$Message) {
        Intrinsics.checkNotNullParameter($this$Message, "$this$Message");
        $this$Message.messages("<bold><italic>Hello,</italic></bold> {nick} {prefix1} {r}!!!!!!!!!{rc}");
        $this$Message.setTitle(new TitleSettings(1, 13, 2, "<gradient:green:blue:green:{animate:scroll:0.1}>||||||||||||||||||||||||||||||||||||||||||||", "<{animate:pulse:red:blue:10}>{animate:type:This is a test... typing...:6}"));
        return Unit.INSTANCE;
    }
    
    private static final Unit messages$lambda$6(final Message $this$Message) {
        Intrinsics.checkNotNullParameter($this$Message, "$this$Message");
        $this$Message.messages("<center><gradient:red:blue>Centered text Example");
        $this$Message.setBossBar(new BossBarSettings(25, "PINK", "<bold>This is an example <italic><gradient:blue:light_purple>Boss Bar"));
        return Unit.INSTANCE;
    }
    
    private static final void broadcast$lambda$10(final MessageConfig this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.broadcastQueue.isEmpty()) {
            this$0.broadcast(this$0.broadcastQueue.removeFirst());
        }
        else {
            this$0.broadcast(true);
        }
    }
    
    private static final void broadcast$lambda$16(final Message $message, final MessageConfig this$0, final Player $onlinePlayer) {
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Iterable $this$forEach$iv = $message.getPerPlayerCommands();
        int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final String it = (String)element$iv;
            final int n = 0;
            FunctionsKt.dispatchCommandAsConsole(this$0.getConfigManager().parse((CommandSender)$onlinePlayer, it));
        }
        $this$forEach$iv = this$0.perPlayerCommands;
        $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final String it = (String)element$iv;
            final int n2 = 0;
            FunctionsKt.dispatchCommandAsConsole(this$0.getConfigManager().parse((CommandSender)$onlinePlayer, it));
        }
    }
    
    private static final void broadcast$lambda$19(final Message $message, final MessageConfig this$0, final Player $onlinePlayer) {
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Iterable $this$forEach$iv = $message.getAsPlayerCommands();
        int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final String it = (String)element$iv;
            final int n = 0;
            $onlinePlayer.performCommand(this$0.getConfigManager().parse((CommandSender)$onlinePlayer, it));
        }
        $this$forEach$iv = this$0.asPlayerCommands;
        $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final String it = (String)element$iv;
            final int n2 = 0;
            $onlinePlayer.performCommand(this$0.getConfigManager().parse((CommandSender)$onlinePlayer, it));
        }
    }
    
    private static final void broadcast$lambda$22(final Message $message, final MessageConfig this$0) {
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Iterable $this$forEach$iv = $message.getCommands();
        int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final String it = (String)element$iv;
            final int n = 0;
            FunctionsKt.dispatchCommandAsConsole(this$0.getConfigManager().parse((CommandSender)null, it));
        }
        $this$forEach$iv = this$0.commands;
        $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final String it = (String)element$iv;
            final int n2 = 0;
            FunctionsKt.dispatchCommandAsConsole(this$0.getConfigManager().parse((CommandSender)null, it));
        }
    }
    
    public static final /* synthetic */ ConfigurationTransformation.Versioned access$getUpgrader$cp() {
        return MessageConfig.upgrader;
    }
    
    static {
        Companion = new Companion(null);
        final ConfigurationTransformation.Versioned build = ConfigurationTransformation.versionedBuilder().addVersion(0, MessageConfig.Companion.initial()).addVersion(1, MessageConfig.Companion.zeroToOne()).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        upgrader = build;
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0015\u0010\u0010\u001a\n \u0011*\u0004\u0018\u00010\u000f0\u000fH\u0002¢\u0006\u0002\u0010\u0012J\u001a\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\u00070\n¢\u0006\u0002\b\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017" }, d2 = { "Lxyz/jpenilla/announcerplus/config/message/MessageConfig$Companion;", "Lxyz/jpenilla/announcerplus/config/ConfigurationUpgrader;", "Lxyz/jpenilla/announcerplus/config/NamedConfigurationFactory;", "Lxyz/jpenilla/announcerplus/config/message/MessageConfig;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode;", "<init>", "()V", "LATEST_VERSION", "", "upgrader", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/transformation/ConfigurationTransformation$Versioned;", "Lorg/checkerframework/checker/nullness/qual/NonNull;", "getUpgrader", "()Lorg/spongepowered/configurate/transformation/ConfigurationTransformation$Versioned;", "zeroToOne", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/transformation/ConfigurationTransformation;", "initial", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "()Lorg/spongepowered/configurate/transformation/ConfigurationTransformation;", "loadFrom", "node", "configName", "", "AnnouncerPlus" })
    @SourceDebugExtension({ "SMAP\nMessageConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageConfig.kt\nxyz/jpenilla/announcerplus/config/message/MessageConfig$Companion\n+ 2 ConfigurationNodeExtensions.kt\norg/spongepowered/configurate/kotlin/extensions/ConfigurationNodeExtensionsKt\n+ 3 ObjectMapping.kt\norg/spongepowered/configurate/kotlin/ObjectMappingKt\n*L\n1#1,377:1\n61#2:378\n61#2:380\n76#3:379\n76#3:381\n*S KotlinDebug\n*F\n+ 1 MessageConfig.kt\nxyz/jpenilla/announcerplus/config/message/MessageConfig$Companion\n*L\n320#1:378\n297#1:380\n320#1:379\n297#1:381\n*E\n" })
    public static final class Companion implements ConfigurationUpgrader, NamedConfigurationFactory<MessageConfig, CommentedConfigurationNode>
    {
        private Companion() {
        }
        
        @NotNull
        @Override
        public ConfigurationTransformation.Versioned getUpgrader() {
            return MessageConfig.access$getUpgrader$cp();
        }
        
        private final ConfigurationTransformation zeroToOne() {
            final ConfigurationTransformation chain = ConfigurationTransformation.chain(ConfigurationTransformation.builder().addAction(NodePath.path("interval-time-amount"), TransformAction.rename("interval-time")).build(), ConfigurationTransformation.builder().addAction(NodePath.path("interval-time"), Companion::zeroToOne$lambda$0).build(), ConfigurationTransformation.builder().addAction(NodePath.path("interval-time-unit"), TransformAction.remove()).build());
            Intrinsics.checkNotNullExpressionValue(chain, "chain(...)");
            return chain;
        }
        
        private final ConfigurationTransformation initial() {
            return ConfigurationTransformation.builder().addAction(NodePath.path("messages"), Companion::initial$lambda$1).build();
        }
        
        @NotNull
        @Override
        public MessageConfig loadFrom(@NotNull final CommentedConfigurationNode node, @Nullable final String configName) {
            Intrinsics.checkNotNullParameter(node, "node");
            if (configName == null) {
                throw new IllegalStateException("Message configs require a name!".toString());
            }
            final ConfigurationNode $this$get$iv = node;
            final int $i$f$get = 0;
            final ConfigurationNode configurationNode = $this$get$iv;
            final int $i$f$typeTokenOf = 0;
            final MessageConfig messageConfig = configurationNode.get((TypeToken<MessageConfig>)new TypeToken<MessageConfig>() {});
            if (messageConfig != null) {
                final MessageConfig populate = messageConfig.populate(configName);
                if (populate != null) {
                    final MessageConfig config = populate;
                    FunctionsKt.addDefaultPermission("announcerplus.messages." + config.getName(), PermissionDefault.FALSE);
                    return config;
                }
            }
            throw new IllegalStateException("Failed to deserialize MessageConfig".toString());
        }
        
        @NotNull
        @Override
        public <N extends ConfigurationNode> UpgradeResult<N> upgrade(@NotNull final N node) {
            return ConfigurationUpgrader.DefaultImpls.upgrade(this, node);
        }
        
        private static final Object[] zeroToOne$lambda$0(final NodePath path, final ConfigurationNode value) {
            final ConfigurationNode parent = value.parent();
            TimeUnit minutes = null;
            Label_0069: {
                if (parent != null) {
                    final ConfigurationNode node = parent.node("interval-time-unit");
                    if (node != null) {
                        final ConfigurationNode $this$get$iv = node;
                        final int $i$f$get = 0;
                        final ConfigurationNode configurationNode = $this$get$iv;
                        final int $i$f$typeTokenOf = 0;
                        if ((minutes = configurationNode.get((TypeToken<TimeUnit>)new TypeToken<TimeUnit>() {})) != null) {
                            break Label_0069;
                        }
                    }
                }
                minutes = TimeUnit.MINUTES;
            }
            final TimeUnit oldUnit = minutes;
            String string;
            if ((string = value.getString()) == null) {
                string = "3";
            }
            final String oldNum = string;
            final StringBuilder append = new StringBuilder().append(oldNum).append(' ');
            final String lowerCase = oldUnit.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            value.set(append.append(lowerCase).toString());
            return null;
        }
        
        private static final Object[] initial$lambda$1(final NodePath path, final ConfigurationNode value) {
            for (final ConfigurationNode childNode : value.childrenList()) {
                final ConfigurationNode soundsNode = childNode.node("sounds");
                Transformations.INSTANCE.getUpgradeSoundsString().visitPath(path, soundsNode);
            }
            return null;
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/config/message/MessageConfig$TimeUnit;", "", "ticks", "", "<init>", "(Ljava/lang/String;IJ)V", "getTicks", "()J", "SECONDS", "MINUTES", "HOURS", "units", "", "AnnouncerPlus" })
    public enum TimeUnit
    {
        private final long ticks;
        
        SECONDS(20L), 
        MINUTES(1200L), 
        HOURS(72000L);
        
        private static final /* synthetic */ TimeUnit[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;
        
        private TimeUnit(final long ticks) {
            this.ticks = ticks;
        }
        
        public final long getTicks() {
            return this.ticks;
        }
        
        public final long getTicks(final int units) {
            return this.ticks * units;
        }
        
        @NotNull
        public static EnumEntries<TimeUnit> getEntries() {
            return TimeUnit.$ENTRIES;
        }
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])TimeUnit.$VALUES);
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J)\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f" }, d2 = { "Lxyz/jpenilla/announcerplus/config/message/MessageConfig$SimpleDuration;", "", "value", "", "timeUnit", "Lxyz/jpenilla/announcerplus/config/message/MessageConfig$TimeUnit;", "input", "", "<init>", "(ILxyz/jpenilla/announcerplus/config/message/MessageConfig$TimeUnit;Ljava/lang/String;)V", "getValue", "()I", "getTimeUnit", "()Lxyz/jpenilla/announcerplus/config/message/MessageConfig$TimeUnit;", "getInput", "()Ljava/lang/String;", "ticks", "", "getTicks", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "Serializer", "AnnouncerPlus" })
    public static final class SimpleDuration
    {
        @NotNull
        public static final Companion Companion;
        private final int value;
        @NotNull
        private final TimeUnit timeUnit;
        @Nullable
        private final String input;
        @NotNull
        private static final SimpleDuration ZERO;
        
        public SimpleDuration(final int value, @NotNull final TimeUnit timeUnit, @Nullable final String input) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.value = value;
            this.timeUnit = timeUnit;
            this.input = input;
        }
        
        public final int getValue() {
            return this.value;
        }
        
        @NotNull
        public final TimeUnit getTimeUnit() {
            return this.timeUnit;
        }
        
        @Nullable
        public final String getInput() {
            return this.input;
        }
        
        public final long getTicks() {
            return this.timeUnit.getTicks(this.value);
        }
        
        public final int component1() {
            return this.value;
        }
        
        @NotNull
        public final TimeUnit component2() {
            return this.timeUnit;
        }
        
        @Nullable
        public final String component3() {
            return this.input;
        }
        
        @NotNull
        public final SimpleDuration copy(final int value, @NotNull final TimeUnit timeUnit, @Nullable final String input) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            return new SimpleDuration(value, timeUnit, input);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "SimpleDuration(value=" + this.value + ", timeUnit=" + this.timeUnit + ", input=" + this.input + ')';
        }
        
        @Override
        public int hashCode() {
            int result = Integer.hashCode(this.value);
            result = result * 31 + this.timeUnit.hashCode();
            result = result * 31 + ((this.input == null) ? 0 : this.input.hashCode());
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SimpleDuration)) {
                return false;
            }
            final SimpleDuration simpleDuration = (SimpleDuration)other;
            return this.value == simpleDuration.value && this.timeUnit == simpleDuration.timeUnit && Intrinsics.areEqual(this.input, simpleDuration.input);
        }
        
        public static final /* synthetic */ SimpleDuration access$getZERO$cp() {
            return SimpleDuration.ZERO;
        }
        
        static {
            Companion = new Companion(null);
            ZERO = new SimpleDuration(0, TimeUnit.SECONDS, null);
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b" }, d2 = { "Lxyz/jpenilla/announcerplus/config/message/MessageConfig$SimpleDuration$Companion;", "", "<init>", "()V", "ZERO", "Lxyz/jpenilla/announcerplus/config/message/MessageConfig$SimpleDuration;", "getZERO", "()Lxyz/jpenilla/announcerplus/config/message/MessageConfig$SimpleDuration;", "AnnouncerPlus" })
        public static final class Companion
        {
            private Companion() {
            }
            
            @NotNull
            public final SimpleDuration getZERO() {
                return SimpleDuration.access$getZERO$cp();
            }
        }
        
        @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014" }, d2 = { "Lxyz/jpenilla/announcerplus/config/message/MessageConfig$SimpleDuration$Serializer;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/serialize/TypeSerializer;", "Lxyz/jpenilla/announcerplus/config/message/MessageConfig$SimpleDuration;", "<init>", "()V", "regex", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/Regex;", "map", "", "", "", "Lxyz/jpenilla/announcerplus/config/message/MessageConfig$TimeUnit;", "deserialize", "type", "Ljava/lang/reflect/Type;", "node", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;", "serialize", "", "obj", "AnnouncerPlus" })
        @SourceDebugExtension({ "SMAP\nMessageConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageConfig.kt\nxyz/jpenilla/announcerplus/config/message/MessageConfig$SimpleDuration$Serializer\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,377:1\n216#2:378\n217#2:382\n1755#3,3:379\n*S KotlinDebug\n*F\n+ 1 MessageConfig.kt\nxyz/jpenilla/announcerplus/config/message/MessageConfig$SimpleDuration$Serializer\n*L\n355#1:378\n355#1:382\n356#1:379,3\n*E\n" })
        public static final class Serializer implements TypeSerializer<SimpleDuration>
        {
            @NotNull
            public static final Serializer INSTANCE;
            @NotNull
            private static final Regex regex;
            @NotNull
            private static final Map<Set<String>, TimeUnit> map;
            
            private Serializer() {
            }
            
            @NotNull
            @Override
            public SimpleDuration deserialize(@NotNull final Type type, @NotNull final ConfigurationNode node) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(node, "node");
                String string;
                if ((string = node.getString()) == null) {
                    string = "0s";
                }
                final String s = string;
                final MatchResult matchEntire = Serializer.regex.matchEntire(s);
                if (matchEntire == null) {
                    throw new SerializationException("Invalid duration '" + s + "', does not match pattern " + Serializer.regex.getPattern());
                }
                final MatchResult result = matchEntire;
                final int num = Integer.parseInt(result.getGroupValues().get(1));
                final String textPart = result.getGroupValues().get(3);
                final Map $this$forEach$iv = Serializer.map;
                final int $i$f$forEach = 0;
                for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
                    final Map.Entry element$iv = entry;
                    final int n = 0;
                    final Set set = (Set)entry.getKey();
                    final TimeUnit unit = (TimeUnit)entry.getValue();
                    final Iterable $this$any$iv = set;
                    final int $i$f$any = 0;
                    boolean b = false;
                    Label_0287: {
                        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                            b = false;
                        }
                        else {
                            for (final Object element$iv2 : $this$any$iv) {
                                final String it = (String)element$iv2;
                                final int n2 = 0;
                                if (StringsKt__StringsJVMKt.equals(it, textPart, true)) {
                                    b = true;
                                    break Label_0287;
                                }
                            }
                            b = false;
                        }
                    }
                    if (b) {
                        return new SimpleDuration(num, unit, s);
                    }
                }
                throw new SerializationException("Invalid time unit '" + textPart + "', expected one of " + Serializer.map.keySet());
            }
            
            @Override
            public void serialize(@NotNull final Type type, @Nullable final SimpleDuration obj, @NotNull final ConfigurationNode node) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(node, "node");
                SimpleDuration obj2 = obj;
                if (obj2 == null) {
                    obj2 = SimpleDuration.Companion.getZERO();
                }
                final String input = obj2.getInput();
                if (input != null) {
                    final String it = input;
                    final int n = 0;
                    node.set(it);
                    return;
                }
                final StringBuilder append = new StringBuilder().append(obj2.getValue()).append(' ');
                final String lowerCase = obj2.getTimeUnit().name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                node.set(append.append(lowerCase).toString());
            }
            
            static {
                INSTANCE = new Serializer();
                regex = new Regex("^([0-9]+)( |)([a-zA-Z]+)$");
                map = MapsKt__MapsKt.mapOf(TuplesKt.to(SetsKt__SetsKt.setOf(new String[] { "s", "second", "seconds", "sec", "secs" }), TimeUnit.SECONDS), TuplesKt.to(SetsKt__SetsKt.setOf(new String[] { "m", "minute", "minutes", "min", "mins" }), TimeUnit.MINUTES), TuplesKt.to(SetsKt__SetsKt.setOf(new String[] { "h", "hour", "hours", "hr", "hrs" }), TimeUnit.HOURS));
            }
        }
    }
}
