// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.config;

import org.bukkit.permissions.PermissionDefault;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.NodePath;
import org.bukkit.Material;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.Key;
import xyz.jpenilla.announcerplus.config.message.ToastSettings;
import xyz.jpenilla.announcerplus.config.message.BossBarSettings;
import xyz.jpenilla.announcerplus.config.message.ActionBarSettings;
import xyz.jpenilla.announcerplus.config.message.TitleSettings;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import xyz.jpenilla.announcerplus.config.message.MessageElement;
import xyz.jpenilla.announcerplus.util.FunctionsKt;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import xyz.jpenilla.announcerplus.config.visitor.DuplicateCommentRemovingVisitor;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationVisitor;
import xyz.jpenilla.announcerplus.compatibility.EssentialsHook;
import org.bukkit.metadata.MetadataValue;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience.Audience;
import net.milkbowl.vault.permission.Permission;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.sound.Sound;
import java.util.Collection;
import org.bukkit.Bukkit;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.Environment;
import xyz.jpenilla.announcerplus.util.ExtensionsKt;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.Chat;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Lambda;
import xyz.jpenilla.announcerplus.AnnouncerPlus;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.transformation.ConfigurationTransformation;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.meta.Comment;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.meta.Setting;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping.ConfigSerializable;
import xyz.jpenilla.announcerplus.lib.org.koin.core.component.KoinComponent;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.CommentedConfigurationNode;

@ConfigSerializable
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0003345B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.J\u000e\u0010/\u001a\u00020,2\u0006\u0010-\u001a\u00020.J\u0010\u00100\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020\u0002H\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R\u001b\u0010&\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b(\u0010)R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066" }, d2 = { "Lxyz/jpenilla/announcerplus/config/JoinQuitConfig;", "Lxyz/jpenilla/announcerplus/config/SelfSavable;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;", "<init>", "()V", "permission", "", "getPermission", "()Ljava/lang/String;", "setPermission", "(Ljava/lang/String;)V", "join", "Lxyz/jpenilla/announcerplus/config/JoinQuitConfig$JoinSection;", "getJoin", "()Lxyz/jpenilla/announcerplus/config/JoinQuitConfig$JoinSection;", "setJoin", "(Lxyz/jpenilla/announcerplus/config/JoinQuitConfig$JoinSection;)V", "quit", "Lxyz/jpenilla/announcerplus/config/JoinQuitConfig$QuitSection;", "getQuit", "()Lxyz/jpenilla/announcerplus/config/JoinQuitConfig$QuitSection;", "setQuit", "(Lxyz/jpenilla/announcerplus/config/JoinQuitConfig$QuitSection;)V", "removeDuplicateComments", "", "getRemoveDuplicateComments", "()Z", "setRemoveDuplicateComments", "(Z)V", "populate", "name", "announcerPlus", "Lxyz/jpenilla/announcerplus/AnnouncerPlus;", "getAnnouncerPlus", "()Lxyz/jpenilla/announcerplus/AnnouncerPlus;", "announcerPlus$delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "chat", "Lxyz/jpenilla/announcerplus/lib/xyz/jpenilla/pluginbase/legacy/Chat;", "getChat", "()Lxyz/jpenilla/pluginbase/legacy/Chat;", "chat$delegate", "onJoin", "", "player", "Lorg/bukkit/entity/Player;", "onQuit", "isVanished", "saveTo", "node", "JoinSection", "QuitSection", "Companion", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nJoinQuitConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JoinQuitConfig.kt\nxyz/jpenilla/announcerplus/config/JoinQuitConfig\n+ 2 KoinComponent.kt\norg/koin/core/component/KoinComponentKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,284:1\n58#2,6:285\n58#2,6:291\n1#3:297\n1863#4,2:298\n1863#4,2:300\n1863#4,2:302\n1863#4,2:304\n1863#4,2:306\n*S KotlinDebug\n*F\n+ 1 JoinQuitConfig.kt\nxyz/jpenilla/announcerplus/config/JoinQuitConfig\n*L\n184#1:285,6\n185#1:291,6\n197#1:298,2\n209#1:300,2\n211#1:302,2\n215#1:304,2\n235#1:306,2\n*E\n" })
public final class JoinQuitConfig implements SelfSavable<CommentedConfigurationNode>, KoinComponent
{
    @NotNull
    public static final Companion Companion;
    @Setting("visible-permission")
    @Comment("If set to something other than \"\", this setting's value will be the permission required to see these join/quit messages when they are broadcasted for a player")
    @NotNull
    private String permission;
    @Setting("join-section")
    @Comment("Player Join related settings")
    @NotNull
    private JoinSection join;
    @Setting("quit-section")
    @Comment("Player Quit related settings")
    @NotNull
    private QuitSection quit;
    @Comment("Should duplicate comments be removed from this config?")
    private boolean removeDuplicateComments;
    @NotNull
    private final Lazy announcerPlus$delegate;
    @NotNull
    private final Lazy chat$delegate;
    @Nullable
    private transient String name;
    public static final int LATEST_VERSION = 0;
    @NotNull
    private static final ConfigurationTransformation.Versioned upgrader;
    
    public JoinQuitConfig() {
        this.permission = "";
        this.join = new JoinSection();
        this.quit = new QuitSection();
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
                //     1: getfield        xyz/jpenilla/announcerplus/config/JoinQuitConfig$special$$inlined$inject$default$1.$this_inject:Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;
                //     4: astore_1       
                //     5: aload_0         /* this */
                //     6: getfield        xyz/jpenilla/announcerplus/config/JoinQuitConfig$special$$inlined$inject$default$1.$qualifier:Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
                //     9: astore_2       
                //    10: aload_0         /* this */
                //    11: getfield        xyz/jpenilla/announcerplus/config/JoinQuitConfig$special$$inlined$inject$default$1.$parameters:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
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
        this.chat$delegate = LazyKt__LazyJVMKt.lazy(mode$iv, (Function0<?>)new Function0<Chat>($this$inject_u24default$iv, qualifier$iv, parameters$iv) {
            @NotNull
            @Override
            public final Chat invoke() {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: getfield        xyz/jpenilla/announcerplus/config/JoinQuitConfig$special$$inlined$inject$default$2.$this_inject:Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;
                //     4: astore_1       
                //     5: aload_0         /* this */
                //     6: getfield        xyz/jpenilla/announcerplus/config/JoinQuitConfig$special$$inlined$inject$default$2.$qualifier:Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
                //     9: astore_2       
                //    10: aload_0         /* this */
                //    11: getfield        xyz/jpenilla/announcerplus/config/JoinQuitConfig$special$$inlined$inject$default$2.$parameters:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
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
                //    41: ldc             Lxyz/jpenilla/announcerplus/lib/xyz/jpenilla/pluginbase/legacy/Chat;.class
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
                //    80: ldc             Lxyz/jpenilla/announcerplus/lib/xyz/jpenilla/pluginbase/legacy/Chat;.class
                //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
                //    85: aload_2         /* qualifier$iv */
                //    86: aload_3         /* parameters$iv */
                //    87: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Ljava/lang/Object;
                //    90: nop            
                //    91: nop            
                //    92: areturn        
                //    Signature:
                //  ()Lxyz/jpenilla/announcerplus/lib/xyz/jpenilla/pluginbase/legacy/Chat;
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
    }
    
    @NotNull
    public final String getPermission() {
        return this.permission;
    }
    
    public final void setPermission(@NotNull final String <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.permission = <set-?>;
    }
    
    @NotNull
    public final JoinSection getJoin() {
        return this.join;
    }
    
    public final void setJoin(@NotNull final JoinSection <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.join = <set-?>;
    }
    
    @NotNull
    public final QuitSection getQuit() {
        return this.quit;
    }
    
    public final void setQuit(@NotNull final QuitSection <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.quit = <set-?>;
    }
    
    public final boolean getRemoveDuplicateComments() {
        return this.removeDuplicateComments;
    }
    
    public final void setRemoveDuplicateComments(final boolean <set-?>) {
        this.removeDuplicateComments = <set-?>;
    }
    
    @NotNull
    public final JoinQuitConfig populate(@Nullable final String name) {
        final JoinQuitConfig $this$populate_u24lambda_u240 = this;
        final int n = 0;
        $this$populate_u24lambda_u240.name = name;
        return this;
    }
    
    private final AnnouncerPlus getAnnouncerPlus() {
        return this.announcerPlus$delegate.getValue();
    }
    
    private final Chat getChat() {
        return this.chat$delegate.getValue();
    }
    
    public final void onJoin(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter(player, "player");
        if (this.name != null && !player.hasPermission("announcerplus.join." + this.name)) {
            return;
        }
        this.getChat().send((CommandSender)player, this.getAnnouncerPlus().getConfigManager().parse((CommandSender)player, this.join.getMessages()));
        ExtensionsKt.schedule((Plugin)this.getAnnouncerPlus(), (Entity)player, 3L, JoinQuitConfig::onJoin$lambda$6);
        ExtensionsKt.scheduleAsync(this.getAnnouncerPlus(), (Environment.majorMinecraftVersion() <= 12) ? 5L : 0L, JoinQuitConfig::onJoin$lambda$8);
    }
    
    public final void onQuit(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter(player, "player");
        if (this.name == null || !player.hasPermission("announcerplus.quit." + this.name) || this.isVanished(player)) {
            return;
        }
        for (final Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            if (!Intrinsics.areEqual(onlinePlayer.getName(), player.getName())) {
                final Permission perms = this.getAnnouncerPlus().getPerms();
                Intrinsics.checkNotNull(perms);
                if (perms.playerHas(onlinePlayer, this.permission) && this.permission.length() != 0) {
                    continue;
                }
                this.getChat().send((CommandSender)onlinePlayer, this.getAnnouncerPlus().getConfigManager().parse((CommandSender)player, this.quit.getBroadcasts()));
                if (this.quit.getSounds().isEmpty()) {
                    continue;
                }
                final Audience player2 = this.getAnnouncerPlus().audiences().player(onlinePlayer);
                Intrinsics.checkNotNullExpressionValue(player2, "player(...)");
                ExtensionsKt.playSounds(player2, this.quit.getSounds(), this.quit.getRandomSound());
            }
        }
        ExtensionsKt.scheduleGlobal$default((Plugin)this.getAnnouncerPlus(), 0L, JoinQuitConfig::onQuit$lambda$10, 1, null);
    }
    
    private final boolean isVanished(final Player player) {
        for (final MetadataValue meta : player.getMetadata("vanished")) {
            if (meta.asBoolean()) {
                return true;
            }
        }
        if (this.getAnnouncerPlus().getEssentials() != null) {
            final EssentialsHook essentials = this.getAnnouncerPlus().getEssentials();
            Intrinsics.checkNotNull(essentials);
            return essentials.isVanished(player);
        }
        return false;
    }
    
    @Override
    public void saveTo(@NotNull final CommentedConfigurationNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        node.set((Object)this);
        final CommentedConfigurationNode $this$saveTo_u24lambda_u2411 = node.node(new Object[] { "version" });
        final int n = 0;
        $this$saveTo_u24lambda_u2411.set((Object)0);
        $this$saveTo_u24lambda_u2411.comment("The version of this configuration. For internal use only, do not modify.");
        if (this.removeDuplicateComments) {
            node.visit((ConfigurationVisitor<Object, Object, Exception>)new DuplicateCommentRemovingVisitor());
        }
    }
    
    @NotNull
    @Override
    public Koin getKoin() {
        return DefaultImpls.getKoin(this);
    }
    
    private static final void onJoin$lambda$6$lambda$2(final Player $player, final JoinQuitConfig this$0) {
        Intrinsics.checkNotNullParameter($player, "$player");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final Collection onlinePlayers = Bukkit.getOnlinePlayers();
        Intrinsics.checkNotNullExpressionValue(onlinePlayers, "getOnlinePlayers(...)");
        final Iterable $this$forEach$iv = CollectionsKt___CollectionsKt.toList((Iterable<?>)onlinePlayers);
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Player onlinePlayer = (Player)element$iv;
            final int n = 0;
            if (!Intrinsics.areEqual(onlinePlayer.getName(), $player.getName())) {
                final Permission perms = this$0.getAnnouncerPlus().getPerms();
                Intrinsics.checkNotNull(perms);
                if (perms.playerHas(onlinePlayer, this$0.permission) && this$0.permission.length() != 0) {
                    continue;
                }
                this$0.getChat().send((CommandSender)onlinePlayer, this$0.getAnnouncerPlus().getConfigManager().parse((CommandSender)$player, this$0.join.getBroadcasts()));
                if (this$0.join.getBroadcastSounds().isEmpty()) {
                    continue;
                }
                final Audience player = this$0.getAnnouncerPlus().audiences().player(onlinePlayer);
                Intrinsics.checkNotNullExpressionValue(player, "player(...)");
                ExtensionsKt.playSounds(player, this$0.join.getBroadcastSounds(), this$0.join.getRandomBroadcastSound());
            }
        }
    }
    
    private static final void onJoin$lambda$6$lambda$4(final JoinQuitConfig this$0, final Player $player) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($player, "$player");
        final Iterable $this$forEach$iv = this$0.join.getCommands();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final String it = (String)element$iv;
            final int n = 0;
            FunctionsKt.dispatchCommandAsConsole(this$0.getAnnouncerPlus().getConfigManager().parse((CommandSender)$player, it));
        }
    }
    
    private static final void onJoin$lambda$6(final JoinQuitConfig this$0, final Player $player) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($player, "$player");
        if (!this$0.isVanished($player)) {
            ExtensionsKt.scheduleAsync$default(this$0.getAnnouncerPlus(), 0L, JoinQuitConfig::onJoin$lambda$6$lambda$2, 1, null);
            ExtensionsKt.scheduleGlobal$default((Plugin)this$0.getAnnouncerPlus(), 0L, JoinQuitConfig::onJoin$lambda$6$lambda$4, 1, null);
            final Iterable $this$forEach$iv = this$0.join.getAsPlayerCommands();
            final int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final String it = (String)element$iv;
                final int n = 0;
                $player.performCommand(this$0.getAnnouncerPlus().getConfigManager().parse((CommandSender)$player, it));
            }
        }
    }
    
    private static final void onJoin$lambda$8(final JoinQuitConfig this$0, final Player $player) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($player, "$player");
        final Iterable $this$forEach$iv = this$0.join.messageElements();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final MessageElement it = (MessageElement)element$iv;
            final int n = 0;
            it.displayIfEnabled($player);
        }
        if (!this$0.join.getSounds().isEmpty()) {
            final Audience player = this$0.getAnnouncerPlus().audiences().player($player);
            Intrinsics.checkNotNullExpressionValue(player, "player(...)");
            ExtensionsKt.playSounds(player, this$0.join.getSounds(), this$0.join.getRandomSound());
        }
    }
    
    private static final void onQuit$lambda$10(final JoinQuitConfig this$0, final Player $player) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($player, "$player");
        final Iterable $this$forEach$iv = this$0.quit.getCommands();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final String it = (String)element$iv;
            final int n = 0;
            FunctionsKt.dispatchCommandAsConsole(this$0.getAnnouncerPlus().getConfigManager().parse((CommandSender)$player, it));
        }
    }
    
    public static final /* synthetic */ ConfigurationTransformation.Versioned access$getUpgrader$cp() {
        return JoinQuitConfig.upgrader;
    }
    
    public static final /* synthetic */ String access$getName$p(final JoinQuitConfig $this) {
        return $this.name;
    }
    
    static {
        Companion = new Companion(null);
        final ConfigurationTransformation.Versioned build = ConfigurationTransformation.versionedBuilder().addVersion(0, JoinQuitConfig.Companion.initial()).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        upgrader = build;
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u00107\u001a\b\u0012\u0004\u0012\u00020908R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR&\u0010\n\u001a\u0012\u0012\u000e\u0012\f0\f¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e0\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR&\u0010\u0014\u001a\u0012\u0012\u000e\u0012\f0\f¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e0\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010R\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0010R\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010+\u001a\u00020,8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00101\u001a\u0002028\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006:" }, d2 = { "Lxyz/jpenilla/announcerplus/config/JoinQuitConfig$JoinSection;", "", "<init>", "()V", "randomBroadcastSound", "", "getRandomBroadcastSound", "()Z", "setRandomBroadcastSound", "(Z)V", "broadcastSounds", "Ljava/util/ArrayList;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound;", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/EnhancedNullability;", "Lorg/jetbrains/annotations/NotNull;", "getBroadcastSounds", "()Ljava/util/ArrayList;", "randomSound", "getRandomSound", "setRandomSound", "sounds", "getSounds", "messages", "", "getMessages", "broadcasts", "getBroadcasts", "commands", "getCommands", "asPlayerCommands", "getAsPlayerCommands", "title", "Lxyz/jpenilla/announcerplus/config/message/TitleSettings;", "getTitle", "()Lxyz/jpenilla/announcerplus/config/message/TitleSettings;", "setTitle", "(Lxyz/jpenilla/announcerplus/config/message/TitleSettings;)V", "actionBar", "Lxyz/jpenilla/announcerplus/config/message/ActionBarSettings;", "getActionBar", "()Lxyz/jpenilla/announcerplus/config/message/ActionBarSettings;", "setActionBar", "(Lxyz/jpenilla/announcerplus/config/message/ActionBarSettings;)V", "bossBar", "Lxyz/jpenilla/announcerplus/config/message/BossBarSettings;", "getBossBar", "()Lxyz/jpenilla/announcerplus/config/message/BossBarSettings;", "setBossBar", "(Lxyz/jpenilla/announcerplus/config/message/BossBarSettings;)V", "toast", "Lxyz/jpenilla/announcerplus/config/message/ToastSettings;", "getToast", "()Lxyz/jpenilla/announcerplus/config/message/ToastSettings;", "setToast", "(Lxyz/jpenilla/announcerplus/config/message/ToastSettings;)V", "messageElements", "", "Lxyz/jpenilla/announcerplus/config/message/MessageElement;", "AnnouncerPlus" })
    public static final class JoinSection
    {
        @Setting("randomize-join-broadcast-sounds")
        @Comment("Should a random join sound be chosen(true) or should all of them play(false)")
        private boolean randomBroadcastSound;
        @Setting("join-broadcast-sounds")
        @Comment("These sound(s) will be played to online players on player join.")
        @NotNull
        private final ArrayList<Sound> broadcastSounds;
        @Setting("randomize-join-sounds")
        @Comment("Should a random join sound be chosen(true) or should all of them play(false)")
        private boolean randomSound;
        @Setting("join-sounds")
        @Comment("These sound(s) will be played to the joining player.")
        @NotNull
        private final ArrayList<Sound> sounds;
        @Setting("join-messages")
        @Comment("These messages will be sent to the joining Player. These messages are sometimes called a \"Message of the Day\" or a \"MotD\"")
        @NotNull
        private final ArrayList<String> messages;
        @Setting("join-broadcasts")
        @Comment("These messages will be sent to every Player online except the joining Player. Also known as join messages.")
        @NotNull
        private final ArrayList<String> broadcasts;
        @Setting("join-commands")
        @Comment("These commands will be run by the console on Player join.\n  Example: \"minecraft:give %player_name% dirt\"")
        @NotNull
        private final ArrayList<String> commands;
        @Setting("as-player-join-commands")
        @Comment("These commands will be run as the Player on Player join.\n  Example: \"ap about\"")
        @NotNull
        private final ArrayList<String> asPlayerCommands;
        @Setting("title-settings")
        @Comment("Settings relating to showing a title to the joining Player")
        @NotNull
        private TitleSettings title;
        @Setting("action-bar-settings")
        @Comment("Settings relating to showing an Action Bar to the joining Player")
        @NotNull
        private ActionBarSettings actionBar;
        @Setting("boss-bar-settings")
        @Comment("Settings relating to showing a Boss Bar to the joining Player")
        @NotNull
        private BossBarSettings bossBar;
        @Setting("toast-settings")
        @Comment("Configure the Toast that will be showed to the joining player")
        @NotNull
        private ToastSettings toast;
        
        public JoinSection() {
            this.randomBroadcastSound = true;
            this.broadcastSounds = CollectionsKt__CollectionsKt.arrayListOf(Sound.sound(Key.key("minecraft:entity.enderman.teleport"), Sound.Source.MASTER, 1.0f, 1.0f));
            this.randomSound = true;
            this.sounds = CollectionsKt__CollectionsKt.arrayListOf(Sound.sound(Key.key("minecraft:entity.strider.happy"), Sound.Source.MASTER, 1.0f, 1.0f), Sound.sound(Key.key("minecraft:entity.villager.ambient"), Sound.Source.MASTER, 1.0f, 1.0f), Sound.sound(Key.key("minecraft:block.note_block.cow_bell"), Sound.Source.MASTER, 1.0f, 1.0f));
            this.messages = CollectionsKt__CollectionsKt.arrayListOf("<hover:show_text:'<yellow>Username</yellow><gray>:</gray> {user}'>{nick}</hover> <yellow>joined the game", "<center><rainbow><italic>Welcome,</rainbow> {user}<yellow>!", "<center><gradient:black:white:black>------------------------------------</gradient>", "This server is using <blue>Announcer<italic>Plus<reset>!", "<gradient:green:white>Configure these messages by editing the config files!");
            this.broadcasts = CollectionsKt__CollectionsKt.arrayListOf("<hover:show_text:'<yellow>Username</yellow><gray>:</gray> {user}'>{nick}</hover> <yellow>joined the game");
            this.commands = new ArrayList<String>();
            this.asPlayerCommands = new ArrayList<String>();
            this.title = new TitleSettings(1, 7, 1, "<bold><italic><gradient:green:blue:green:{animate:scroll:0.1}>Welcome</gradient><yellow>{animate:flash:!:!!:!!!:10}", "<{animate:pulse:red:blue:yellow:green:10}>{user}");
            this.actionBar = new ActionBarSettings(false, 8, "<gradient:green:blue:green:{animate:scroll:0.1}>|||||||||||||||||||||||||||||||||||||||</gradient>");
            this.bossBar = new BossBarSettings();
            this.toast = new ToastSettings(Material.DIAMOND, ToastSettings.FrameType.CHALLENGE, "<gradient:green:blue><bold><italic>AnnouncerPlus", "<rainbow>Welcome to the server!", false, 0, 48, null);
        }
        
        public final boolean getRandomBroadcastSound() {
            return this.randomBroadcastSound;
        }
        
        public final void setRandomBroadcastSound(final boolean <set-?>) {
            this.randomBroadcastSound = <set-?>;
        }
        
        @NotNull
        public final ArrayList<Sound> getBroadcastSounds() {
            return this.broadcastSounds;
        }
        
        public final boolean getRandomSound() {
            return this.randomSound;
        }
        
        public final void setRandomSound(final boolean <set-?>) {
            this.randomSound = <set-?>;
        }
        
        @NotNull
        public final ArrayList<Sound> getSounds() {
            return this.sounds;
        }
        
        @NotNull
        public final ArrayList<String> getMessages() {
            return this.messages;
        }
        
        @NotNull
        public final ArrayList<String> getBroadcasts() {
            return this.broadcasts;
        }
        
        @NotNull
        public final ArrayList<String> getCommands() {
            return this.commands;
        }
        
        @NotNull
        public final ArrayList<String> getAsPlayerCommands() {
            return this.asPlayerCommands;
        }
        
        @NotNull
        public final TitleSettings getTitle() {
            return this.title;
        }
        
        public final void setTitle(@NotNull final TitleSettings <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.title = <set-?>;
        }
        
        @NotNull
        public final ActionBarSettings getActionBar() {
            return this.actionBar;
        }
        
        public final void setActionBar(@NotNull final ActionBarSettings <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.actionBar = <set-?>;
        }
        
        @NotNull
        public final BossBarSettings getBossBar() {
            return this.bossBar;
        }
        
        public final void setBossBar(@NotNull final BossBarSettings <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.bossBar = <set-?>;
        }
        
        @NotNull
        public final ToastSettings getToast() {
            return this.toast;
        }
        
        public final void setToast(@NotNull final ToastSettings <set-?>) {
            Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
            this.toast = <set-?>;
        }
        
        @NotNull
        public final Collection<MessageElement> messageElements() {
            return SetsKt__SetsKt.setOf(new MessageElement[] { this.actionBar, this.bossBar, this.title, this.toast });
        }
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR&\u0010\n\u001a\u0012\u0012\u000e\u0012\f0\f¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e0\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006\u0016" }, d2 = { "Lxyz/jpenilla/announcerplus/config/JoinQuitConfig$QuitSection;", "", "<init>", "()V", "randomSound", "", "getRandomSound", "()Z", "setRandomSound", "(Z)V", "sounds", "Ljava/util/ArrayList;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound;", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/EnhancedNullability;", "Lorg/jetbrains/annotations/NotNull;", "getSounds", "()Ljava/util/ArrayList;", "broadcasts", "", "getBroadcasts", "commands", "getCommands", "AnnouncerPlus" })
    public static final class QuitSection
    {
        @Setting("randomize-quit-sounds")
        @Comment("Should a random join sound be chosen(true) or should all of them play(false)")
        private boolean randomSound;
        @Setting("quit-sounds")
        @Comment("These sound(s) will be played to online players on player quit")
        @NotNull
        private final ArrayList<Sound> sounds;
        @Setting("quit-broadcasts")
        @Comment("These messages will be sent to online players on player quit. Also known as quit messages")
        @NotNull
        private final ArrayList<String> broadcasts;
        @Setting("quit-commands")
        @Comment("These commands will be run by the console on Player quit.\n  Example: \"broadcast %player_name% left\"")
        @NotNull
        private final ArrayList<String> commands;
        
        public QuitSection() {
            this.randomSound = true;
            this.sounds = CollectionsKt__CollectionsKt.arrayListOf(Sound.sound(Key.key("minecraft:entity.enderman.teleport"), Sound.Source.MASTER, 1.0f, 1.0f));
            this.broadcasts = CollectionsKt__CollectionsKt.arrayListOf("<hover:show_text:'<yellow>Username</yellow><gray>:</gray> {user}'>{nick}</hover> <yellow>left the game");
            this.commands = new ArrayList<String>();
        }
        
        public final boolean getRandomSound() {
            return this.randomSound;
        }
        
        public final void setRandomSound(final boolean <set-?>) {
            this.randomSound = <set-?>;
        }
        
        @NotNull
        public final ArrayList<Sound> getSounds() {
            return this.sounds;
        }
        
        @NotNull
        public final ArrayList<String> getBroadcasts() {
            return this.broadcasts;
        }
        
        @NotNull
        public final ArrayList<String> getCommands() {
            return this.commands;
        }
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\u00070\n¢\u0006\u0002\b\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0014" }, d2 = { "Lxyz/jpenilla/announcerplus/config/JoinQuitConfig$Companion;", "Lxyz/jpenilla/announcerplus/config/ConfigurationUpgrader;", "Lxyz/jpenilla/announcerplus/config/NamedConfigurationFactory;", "Lxyz/jpenilla/announcerplus/config/JoinQuitConfig;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/CommentedConfigurationNode;", "<init>", "()V", "LATEST_VERSION", "", "upgrader", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/transformation/ConfigurationTransformation$Versioned;", "Lorg/checkerframework/checker/nullness/qual/NonNull;", "getUpgrader", "()Lorg/spongepowered/configurate/transformation/ConfigurationTransformation$Versioned;", "initial", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/transformation/ConfigurationTransformation;", "loadFrom", "node", "configName", "", "AnnouncerPlus" })
    @SourceDebugExtension({ "SMAP\nJoinQuitConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JoinQuitConfig.kt\nxyz/jpenilla/announcerplus/config/JoinQuitConfig$Companion\n+ 2 ConfigurationNodeExtensions.kt\norg/spongepowered/configurate/kotlin/extensions/ConfigurationNodeExtensionsKt\n+ 3 ObjectMapping.kt\norg/spongepowered/configurate/kotlin/ObjectMappingKt\n*L\n1#1,284:1\n61#2:285\n76#3:286\n*S KotlinDebug\n*F\n+ 1 JoinQuitConfig.kt\nxyz/jpenilla/announcerplus/config/JoinQuitConfig$Companion\n*L\n275#1:285\n275#1:286\n*E\n" })
    public static final class Companion implements ConfigurationUpgrader, NamedConfigurationFactory<JoinQuitConfig, CommentedConfigurationNode>
    {
        private Companion() {
        }
        
        @NotNull
        @Override
        public ConfigurationTransformation.Versioned getUpgrader() {
            return JoinQuitConfig.access$getUpgrader$cp();
        }
        
        private final ConfigurationTransformation initial() {
            final ConfigurationTransformation build = ConfigurationTransformation.builder().addAction(NodePath.path("join-section", "join-sounds"), Transformations.INSTANCE.getUpgradeSoundsString()).addAction(NodePath.path("join-section", "join-broadcast-sounds"), Transformations.INSTANCE.getUpgradeSoundsString()).addAction(NodePath.path("quit-section", "quit-sounds"), Transformations.INSTANCE.getUpgradeSoundsString()).build();
            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
            return build;
        }
        
        @NotNull
        @Override
        public JoinQuitConfig loadFrom(@NotNull final CommentedConfigurationNode node, @Nullable final String configName) {
            Intrinsics.checkNotNullParameter(node, "node");
            final ConfigurationNode $this$get$iv = node;
            final int $i$f$get = 0;
            final ConfigurationNode configurationNode = $this$get$iv;
            final int $i$f$typeTokenOf = 0;
            final JoinQuitConfig joinQuitConfig = configurationNode.get((TypeToken<JoinQuitConfig>)new TypeToken<JoinQuitConfig>() {});
            if (joinQuitConfig != null) {
                final JoinQuitConfig populate = joinQuitConfig.populate(configName);
                if (populate != null) {
                    final JoinQuitConfig config = populate;
                    if (configName != null) {
                        FunctionsKt.addDefaultPermission("announcerplus.join." + JoinQuitConfig.access$getName$p(config), PermissionDefault.FALSE);
                        FunctionsKt.addDefaultPermission("announcerplus.quit." + JoinQuitConfig.access$getName$p(config), PermissionDefault.FALSE);
                    }
                    return config;
                }
            }
            throw new IllegalStateException("Failed to deserialize JoinQuitConfig".toString());
        }
        
        @NotNull
        @Override
        public <N extends ConfigurationNode> UpgradeResult<N> upgrade(@NotNull final N node) {
            return ConfigurationUpgrader.DefaultImpls.upgrade(this, node);
        }
    }
}
