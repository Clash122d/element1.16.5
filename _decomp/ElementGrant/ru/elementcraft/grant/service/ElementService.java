// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant.service;

import kotlin.text.StringsKt;
import java.util.UUID;
import java.time.temporal.TemporalAmount;
import kotlin.jvm.functions.Function2;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.DurationFormat;
import net.kyori.adventure.text.TextComponent;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationFormats;
import ru.elementcraft.commons.universal.ExtensionsKt;
import java.time.temporal.ChronoUnit;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.Temporal;
import net.kyori.adventure.text.Component;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.ComponentLike;
import kotlin.Unit;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.BendingPlayer;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import java.util.Map;
import kotlin.sequences.SequencesKt;
import kotlin.collections.MapsKt;
import net.luckperms.api.LuckPermsProvider;
import java.util.function.BiFunction;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.grant.ElementWrapper;
import ru.elementcraft.grant.repository.entity.GivenElementModern;
import java.util.Collection;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.plugin.Plugin;
import org.bukkit.Server;
import ru.elementcraft.grant.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.grant.repository.GrantRepository;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000T
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u001e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001c""" }, d2 = { "Lru/elementcraft/grant/service/ElementService;", "", "grantRepository", "Lru/elementcraft/grant/repository/GrantRepository;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/grant/configuration/Configuration;", "server", "Lorg/bukkit/Server;", "plugin", "Lorg/bukkit/plugin/Plugin;", "<init>", "(Lru/elementcraft/grant/repository/GrantRepository;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/Server;Lorg/bukkit/plugin/Plugin;)V", "giveElement", "", "player", "Lorg/bukkit/entity/Player;", "targetPlayer", "givenElements", "", "Lru/elementcraft/grant/repository/entity/GivenElementModern;", "element", "Lru/elementcraft/grant/ElementWrapper;", "giveElementRaw", "time", "", "getMaxElementPlayerCanGive", "", "element-grant" })
@SourceDebugExtension({ """
                        SMAP
                        ElementService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ElementService.kt
                        ru/elementcraft/grant/service/ElementService
                        + 2 SessionEnvironment.kt
                        ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 4 _Arrays.kt
                        kotlin/collections/ArraysKt___ArraysKt
                        *L
                        1#1,185:1
                        63#2:186
                        774#3:187
                        865#3,2:188
                        1755#3,3:190
                        13402#4,2:193
                        13402#4,2:195
                        *S KotlinDebug
                        *F
                        + 1 ElementService.kt
                        ru/elementcraft/grant/service/ElementService
                        *L
                        64#1:186
                        41#1:187
                        41#1:188,2
                        46#1:190,3
                        95#1:193,2
                        151#1:195,2
                        *E
                        """ })
public final class ElementService
{
    @NotNull
    private final GrantRepository grantRepository;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Server server;
    @NotNull
    private final Plugin plugin;
    
    @Inject
    public ElementService(@NotNull final GrantRepository grantRepository, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Server server, @NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter((Object)grantRepository, "grantRepository");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        this.grantRepository = grantRepository;
        this.configurationProvider = configurationProvider;
        this.server = server;
        this.plugin = plugin;
    }
    
    public final void giveElement(@NotNull final Player player, @NotNull final Player targetPlayer, @NotNull final Collection<? extends GivenElementModern> givenElements, @NotNull final ElementWrapper element) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)targetPlayer, "targetPlayer");
        Intrinsics.checkNotNullParameter((Object)givenElements, "givenElements");
        Intrinsics.checkNotNullParameter((Object)element, "element");
        final Configuration config = (Configuration)this.configurationProvider.get();
        CompletableFuture.supplyAsync(ElementService::giveElement$lambda$3).handle((BiFunction<? super GivenElementModern, Throwable, ?>)ElementService::giveElement$lambda$8);
    }
    
    public final void giveElementRaw(@NotNull final Player targetPlayer, @NotNull final ElementWrapper element, final long time) {
        Intrinsics.checkNotNullParameter((Object)targetPlayer, "targetPlayer");
        Intrinsics.checkNotNullParameter((Object)element, "element");
        final Configuration config = (Configuration)this.configurationProvider.get();
        CompletableFuture.supplyAsync(ElementService::giveElementRaw$lambda$10).handle((BiFunction<? super GivenElementModern, Throwable, ?>)ElementService::giveElementRaw$lambda$15);
    }
    
    public final int getMaxElementPlayerCanGive(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final Map permissionMap2 = LuckPermsProvider.get().getPlayerAdapter((Class)Player.class).getUser((Object)player).getCachedData().getPermissionData().getPermissionMap();
        Intrinsics.checkNotNullExpressionValue((Object)permissionMap2, "getPermissionMap(...)");
        final Map permissionMap = permissionMap2;
        final Integer n = (Integer)SequencesKt.maxOrNull(SequencesKt.mapNotNull(SequencesKt.filter(SequencesKt.map(SequencesKt.filter(MapsKt.asSequence(permissionMap), ElementService::getMaxElementPlayerCanGive$lambda$16), ElementService::getMaxElementPlayerCanGive$lambda$17), ElementService::getMaxElementPlayerCanGive$lambda$18), ElementService::getMaxElementPlayerCanGive$lambda$19));
        return (n != null) ? n : 0;
    }
    
    private static final GivenElementModern giveElement$lambda$3$lambda$2(final Player $targetPlayer, final Player $player, final Configuration $config, final ElementWrapper $element, final SessionEnvironment $this$openSession) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: ldc_w           "$this$openSession"
        //     5: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     8: aload           $this$openSession
        //    10: astore          6
        //    12: ldc_w           "FROM GivenElementModern WHERE to = :to"
        //    15: astore          hql$iv
        //    17: iconst_0       
        //    18: istore          $i$f$createSelectionQuery
        //    20: aload           this_$iv
        //    22: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //    25: aload           hql$iv
        //    27: ldc_w           Lru/elementcraft/grant/repository/entity/GivenElementModern;.class
        //    30: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.createSelectionQuery:(Ljava/lang/String;Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    35: dup            
        //    36: ldc_w           "createSelectionQuery(...)"
        //    39: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    42: ldc_w           "to"
        //    45: aload_0         /* $targetPlayer */
        //    46: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    51: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.setParameter:(Ljava/lang/String;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    56: iconst_1       
        //    57: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.setReadOnly:(Z)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    62: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.getSingleResultOrNull:()Ljava/lang/Object;
        //    67: checkcast       Lru/elementcraft/grant/repository/entity/GivenElementModern;
        //    70: astore          exitingGivenElement
        //    72: aload           exitingGivenElement
        //    74: ifnull          100
        //    77: aload           exitingGivenElement
        //    79: invokevirtual   ru/elementcraft/grant/repository/entity/GivenElementModern.getExpired:()Z
        //    82: ifne            100
        //    85: aload_1         /* $player */
        //    86: aload_2         /* $config */
        //    87: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getMessageSomeoneAlreadyGaveElementToThisPlayer:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //    90: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //    93: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/ComponentLike;)V
        //    98: aconst_null    
        //    99: areturn        
        //   100: invokestatic    java/time/Instant.now:()Ljava/time/Instant;
        //   103: aload_2         /* $config */
        //   104: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getElementGivePeriod:()Ljava/time/Duration;
        //   107: checkcast       Ljava/time/temporal/TemporalAmount;
        //   110: invokevirtual   java/time/Instant.plus:(Ljava/time/temporal/TemporalAmount;)Ljava/time/Instant;
        //   113: astore          until
        //   115: new             Lru/elementcraft/grant/repository/entity/GivenElementModern;
        //   118: dup            
        //   119: aload_1         /* $player */
        //   120: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   125: aload_0         /* $targetPlayer */
        //   126: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   131: aload_3         /* $element */
        //   132: aload           until
        //   134: invokespecial   ru/elementcraft/grant/repository/entity/GivenElementModern.<init>:(Ljava/util/UUID;Ljava/util/UUID;Lru/elementcraft/grant/ElementWrapper;Ljava/time/Instant;)V
        //   137: astore          givenElementModern
        //   139: aload           $this$openSession
        //   141: aload           givenElementModern
        //   143: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.persist:(Ljava/lang/Object;)Ljava/lang/Object;
        //   146: pop            
        //   147: aload           givenElementModern
        //   149: areturn        
        //    MethodParameters:
        //  Name               Flags      
        //  -----------------  ---------
        //  $targetPlayer      SYNTHETIC
        //  $player            SYNTHETIC
        //  $config            SYNTHETIC
        //  $element           SYNTHETIC
        //  $this$openSession  
        //    StackMapTable: 00 01 FF 00 64 00 09 07 00 B3 07 00 B3 07 00 5E 07 01 53 07 01 22 07 01 28 07 01 22 07 01 55 01 00 00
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
    
    private static final GivenElementModern giveElement$lambda$3(final Collection $givenElements, final ElementService this$0, final Player $player, final Configuration $config, final Player $targetPlayer, final ElementWrapper $element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Iterable;
        //     4: astore          $this$filter$iv
        //     6: iconst_0       
        //     7: istore          $i$f$filter
        //     9: aload           $this$filter$iv
        //    11: astore          8
        //    13: new             Ljava/util/ArrayList;
        //    16: dup            
        //    17: invokespecial   java/util/ArrayList.<init>:()V
        //    20: checkcast       Ljava/util/Collection;
        //    23: astore          destination$iv$iv
        //    25: iconst_0       
        //    26: istore          $i$f$filterTo
        //    28: aload           $this$filterTo$iv$iv
        //    30: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    35: astore          11
        //    37: aload           11
        //    39: invokeinterface java/util/Iterator.hasNext:()Z
        //    44: ifeq            95
        //    47: aload           11
        //    49: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    54: astore          element$iv$iv
        //    56: aload           element$iv$iv
        //    58: checkcast       Lru/elementcraft/grant/repository/entity/GivenElementModern;
        //    61: astore          it
        //    63: iconst_0       
        //    64: istore          $i$a$-filter-ElementService$giveElement$1$1
        //    66: aload           it
        //    68: invokevirtual   ru/elementcraft/grant/repository/entity/GivenElementModern.getExpired:()Z
        //    71: ifne            78
        //    74: iconst_1       
        //    75: goto            79
        //    78: iconst_0       
        //    79: ifeq            37
        //    82: aload           destination$iv$iv
        //    84: aload           element$iv$iv
        //    86: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    91: pop            
        //    92: goto            37
        //    95: aload           destination$iv$iv
        //    97: checkcast       Ljava/util/List;
        //   100: nop            
        //   101: invokeinterface java/util/List.size:()I
        //   106: aload_1         /* this$0 */
        //   107: aload_2         /* $player */
        //   108: invokevirtual   ru/elementcraft/grant/service/ElementService.getMaxElementPlayerCanGive:(Lorg/bukkit/entity/Player;)I
        //   111: if_icmplt       129
        //   114: aload_2         /* $player */
        //   115: aload_3         /* $config */
        //   116: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getMessageTooMuchGivenElements:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   119: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   122: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/ComponentLike;)V
        //   127: aconst_null    
        //   128: areturn        
        //   129: aload_0         /* $givenElements */
        //   130: checkcast       Ljava/lang/Iterable;
        //   133: astore          $this$any$iv
        //   135: iconst_0       
        //   136: istore          $i$f$any
        //   138: aload           $this$any$iv
        //   140: instanceof      Ljava/util/Collection;
        //   143: ifeq            163
        //   146: aload           $this$any$iv
        //   148: checkcast       Ljava/util/Collection;
        //   151: invokeinterface java/util/Collection.isEmpty:()Z
        //   156: ifeq            163
        //   159: iconst_0       
        //   160: goto            224
        //   163: aload           $this$any$iv
        //   165: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   170: astore          8
        //   172: aload           8
        //   174: invokeinterface java/util/Iterator.hasNext:()Z
        //   179: ifeq            223
        //   182: aload           8
        //   184: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   189: astore          element$iv
        //   191: aload           element$iv
        //   193: checkcast       Lru/elementcraft/grant/repository/entity/GivenElementModern;
        //   196: astore          givenElement
        //   198: iconst_0       
        //   199: istore          $i$a$-any-ElementService$giveElement$1$2
        //   201: aload           givenElement
        //   203: invokevirtual   ru/elementcraft/grant/repository/entity/GivenElementModern.getTo:()Ljava/util/UUID;
        //   206: aload           $targetPlayer
        //   208: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   213: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   216: ifeq            172
        //   219: iconst_1       
        //   220: goto            224
        //   223: iconst_0       
        //   224: ifeq            242
        //   227: aload_2         /* $player */
        //   228: aload_3         /* $config */
        //   229: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getMessageAlreadyGivenElement:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   232: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   235: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/ComponentLike;)V
        //   240: aconst_null    
        //   241: areturn        
        //   242: aload           $targetPlayer
        //   244: invokestatic    com/projectkorra/projectkorra/BendingPlayer.getBendingPlayer:(Lorg/bukkit/entity/Player;)Lcom/projectkorra/projectkorra/BendingPlayer;
        //   247: astore          bendingPlayer
        //   249: aload           bendingPlayer
        //   251: ifnonnull       269
        //   254: aload_2         /* $player */
        //   255: aload_3         /* $config */
        //   256: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getMessageAlreadyHasElement:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   259: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   262: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/ComponentLike;)V
        //   267: aconst_null    
        //   268: areturn        
        //   269: aload           bendingPlayer
        //   271: aload           $element
        //   273: invokevirtual   ru/elementcraft/grant/ElementWrapper.getElement:()Lcom/projectkorra/projectkorra/Element;
        //   276: iconst_0       
        //   277: invokevirtual   com/projectkorra/projectkorra/BendingPlayer.hasElement:(Lcom/projectkorra/projectkorra/Element;Z)Z
        //   280: ifeq            298
        //   283: aload_2         /* $player */
        //   284: aload_3         /* $config */
        //   285: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getMessageAlreadyHasElement:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   288: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   291: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/ComponentLike;)V
        //   296: aconst_null    
        //   297: areturn        
        //   298: aload_1         /* this$0 */
        //   299: getfield        ru/elementcraft/grant/service/ElementService.grantRepository:Lru/elementcraft/grant/repository/GrantRepository;
        //   302: aload           $targetPlayer
        //   304: aload_2         /* $player */
        //   305: aload_3         /* $config */
        //   306: aload           $element
        //   308: invokedynamic   BootstrapMethod #10, invoke:(Lorg/bukkit/entity/Player;Lorg/bukkit/entity/Player;Lru/elementcraft/grant/configuration/Configuration;Lru/elementcraft/grant/ElementWrapper;)Lkotlin/jvm/functions/Function1;
        //   313: invokevirtual   ru/elementcraft/grant/repository/GrantRepository.openSession:(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
        //   316: checkcast       Lru/elementcraft/grant/repository/entity/GivenElementModern;
        //   319: areturn        
        //    MethodParameters:
        //  Name            Flags      
        //  --------------  ---------
        //  $givenElements  SYNTHETIC
        //  this$0          SYNTHETIC
        //  $player         SYNTHETIC
        //  $config         SYNTHETIC
        //  $targetPlayer   SYNTHETIC
        //  $element        SYNTHETIC
        //    StackMapTable: 00 0C FF 00 25 00 0C 07 01 7E 07 00 02 07 00 B3 07 00 5E 07 00 B3 07 01 53 07 01 79 01 07 01 79 07 01 7E 01 07 01 84 00 00 FE 00 28 07 00 04 07 01 28 01 40 01 F8 00 0F 21 21 FF 00 08 00 0A 07 01 7E 07 00 02 07 00 B3 07 00 5E 07 00 B3 07 01 53 07 01 79 01 07 01 84 07 00 04 00 00 32 FF 00 00 00 0A 07 01 7E 07 00 02 07 00 B3 07 00 5E 07 00 B3 07 01 53 07 01 79 01 07 00 04 07 00 04 00 01 01 11 FF 00 1A 00 0A 07 01 7E 07 00 02 07 00 B3 07 00 5E 07 00 B3 07 01 53 07 01 A7 01 07 00 04 07 00 04 00 00 1C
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
    
    private static final void giveElement$lambda$7$lambda$6$lambda$5(final BendingPlayer $bendingPlayer, final ElementWrapper $element) {
        $bendingPlayer.addElement($element.getElement());
        final Object[] $this$forEach$iv = $element.getSubElements();
        final int $i$f$forEach = 0;
        for (int i = 0; i < $this$forEach$iv.length; ++i) {
            final Element.SubElement it;
            final Object element$iv = it = (Element.SubElement)$this$forEach$iv[i];
            final int n = 0;
            $bendingPlayer.addSubElement(it);
        }
        GeneralMethods.saveElements($bendingPlayer);
        GeneralMethods.saveSubElements($bendingPlayer);
    }
    
    private static final Unit giveElement$lambda$7(final Player $player, final Configuration $config, final Player $targetPlayer, final ElementWrapper $element, final ElementService this$0, final GivenElementModern data, final Throwable error) {
        if (error != null) {
            error.printStackTrace();
            $player.sendMessage((ComponentLike)$config.getMessageError());
            return Unit.INSTANCE;
        }
        if (data == null) {
            return Unit.INSTANCE;
        }
        final BendingPlayer bendingPlayer2 = BendingPlayer.getBendingPlayer($targetPlayer);
        if (bendingPlayer2 != null) {
            final BendingPlayer bendingPlayer = bendingPlayer2;
            final int n = 0;
            this$0.server.getScheduler().runTask(this$0.plugin, ElementService::giveElement$lambda$7$lambda$6$lambda$5);
        }
        final ComponentWrapper componentWrapper = $config.getElementTranslations().get($element);
        ComponentLike componentLike;
        if (componentWrapper != null) {
            componentLike = (ComponentLike)componentWrapper;
        }
        else {
            final TextComponent text = Component.text("?");
            Intrinsics.checkNotNullExpressionValue((Object)text, "text(...)");
            componentLike = (ComponentLike)text;
        }
        final ComponentLike translatedElement = componentLike;
        final Temporal startInclusive = Instant.now();
        final Instant expiryDate = data.getExpiryDate();
        Intrinsics.checkNotNull((Object)expiryDate);
        final Duration between = Duration.between(startInclusive, expiryDate);
        Intrinsics.checkNotNullExpressionValue((Object)between, "between(...)");
        final Duration truncate$default = ExtensionsKt.truncate$default(between, ChronoUnit.SECONDS, false, 2, (Object)null);
        final DurationFormat mediumLengthRussian = DurationFormats.mediumLengthRussian();
        Intrinsics.checkNotNullExpressionValue((Object)mediumLengthRussian, "mediumLengthRussian(...)");
        final String formattedTime = ExtensionsKt.format(truncate$default, mediumLengthRussian);
        final ComponentLike componentLike2 = (ComponentLike)$config.getMessageGaveFrom();
        final String s = "{player}";
        final String name = $targetPlayer.getName();
        Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
        $player.sendMessage(AdventureExtensionsKt.replace(AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace(componentLike2, s, name), "{element}", translatedElement), "{duration}", formattedTime));
        final ComponentLike componentLike3 = (ComponentLike)$config.getMessageGaveTo();
        final String s2 = "{player}";
        final String name2 = $player.getName();
        Intrinsics.checkNotNullExpressionValue((Object)name2, "getName(...)");
        $targetPlayer.sendMessage(AdventureExtensionsKt.replace(AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace(componentLike3, s2, name2), "{element}", translatedElement), "{duration}", formattedTime));
        return Unit.INSTANCE;
    }
    
    private static final Unit giveElement$lambda$8(final Function2 $tmp0, final Object p0, final Throwable p1) {
        return (Unit)$tmp0.invoke(p0, (Object)p1);
    }
    
    private static final GivenElementModern giveElementRaw$lambda$10$lambda$9(final long $time, final Player $targetPlayer, final ElementWrapper $element, final SessionEnvironment $this$openSession) {
        Intrinsics.checkNotNullParameter((Object)$this$openSession, "$this$openSession");
        final Instant until = Instant.now().plus((TemporalAmount)Duration.ofMillis($time));
        final GivenElementModern givenElementModern = new GivenElementModern(null, $targetPlayer.getUniqueId(), $element, until);
        $this$openSession.persist((Object)givenElementModern);
        return givenElementModern;
    }
    
    private static final GivenElementModern giveElementRaw$lambda$10(final ElementService this$0, final long $time, final Player $targetPlayer, final ElementWrapper $element) {
        return (GivenElementModern)this$0.grantRepository.openSession(ElementService::giveElementRaw$lambda$10$lambda$9);
    }
    
    private static final void giveElementRaw$lambda$14$lambda$13$lambda$12(final BendingPlayer $bendingPlayer, final ElementWrapper $element) {
        $bendingPlayer.addElement($element.getElement());
        final Object[] $this$forEach$iv = $element.getSubElements();
        final int $i$f$forEach = 0;
        for (int i = 0; i < $this$forEach$iv.length; ++i) {
            final Element.SubElement it;
            final Object element$iv = it = (Element.SubElement)$this$forEach$iv[i];
            final int n = 0;
            $bendingPlayer.addSubElement(it);
        }
        GeneralMethods.saveElements($bendingPlayer);
        GeneralMethods.saveSubElements($bendingPlayer);
    }
    
    private static final Unit giveElementRaw$lambda$14(final Player $targetPlayer, final Configuration $config, final ElementWrapper $element, final ElementService this$0, final GivenElementModern data, final Throwable error) {
        if (error != null) {
            error.printStackTrace();
            return Unit.INSTANCE;
        }
        if (data == null) {
            return Unit.INSTANCE;
        }
        final BendingPlayer bendingPlayer2 = BendingPlayer.getBendingPlayer($targetPlayer);
        if (bendingPlayer2 != null) {
            final BendingPlayer bendingPlayer = bendingPlayer2;
            final int n = 0;
            this$0.server.getScheduler().runTask(this$0.plugin, ElementService::giveElementRaw$lambda$14$lambda$13$lambda$12);
        }
        final ComponentWrapper componentWrapper = $config.getElementTranslations().get($element);
        ComponentLike componentLike;
        if (componentWrapper != null) {
            componentLike = (ComponentLike)componentWrapper;
        }
        else {
            final TextComponent text = Component.text("?");
            Intrinsics.checkNotNullExpressionValue((Object)text, "text(...)");
            componentLike = (ComponentLike)text;
        }
        final ComponentLike translatedElement = componentLike;
        final ComponentLike replace = AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace((ComponentLike)$config.getMessageGaveTo(), "{player}", "Console"), "{element}", translatedElement);
        final String s = "{duration}";
        final Temporal startInclusive = Instant.now();
        final Instant expiryDate = data.getExpiryDate();
        Intrinsics.checkNotNull((Object)expiryDate);
        final Duration between = Duration.between(startInclusive, expiryDate);
        Intrinsics.checkNotNullExpressionValue((Object)between, "between(...)");
        final Duration truncate$default = ExtensionsKt.truncate$default(between, ChronoUnit.SECONDS, false, 2, (Object)null);
        final DurationFormat mediumLengthRussian = DurationFormats.mediumLengthRussian();
        Intrinsics.checkNotNullExpressionValue((Object)mediumLengthRussian, "mediumLengthRussian(...)");
        $targetPlayer.sendMessage(AdventureExtensionsKt.replace(replace, s, ExtensionsKt.format(truncate$default, mediumLengthRussian)));
        return Unit.INSTANCE;
    }
    
    private static final Unit giveElementRaw$lambda$15(final Function2 $tmp0, final Object p0, final Throwable p1) {
        return (Unit)$tmp0.invoke(p0, (Object)p1);
    }
    
    private static final boolean getMaxElementPlayerCanGive$lambda$16(final Map.Entry it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return Intrinsics.areEqual(it.getValue(), (Object)true);
    }
    
    private static final String getMaxElementPlayerCanGive$lambda$17(final Map.Entry it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return it.getKey();
    }
    
    private static final boolean getMaxElementPlayerCanGive$lambda$18(final String it) {
        Intrinsics.checkNotNull((Object)it);
        return StringsKt.startsWith$default(it, "elementgrant.max.", false, 2, (Object)null);
    }
    
    private static final Integer getMaxElementPlayerCanGive$lambda$19(final String it) {
        Intrinsics.checkNotNull((Object)it);
        return StringsKt.toIntOrNull(StringsKt.removePrefix(it, (CharSequence)"elementgrant.max."));
    }
}
