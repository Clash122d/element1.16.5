// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant.service;

import java.util.List;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import com.projectkorra.projectkorra.Element;
import ru.elementcraft.grant.ElementWrapper;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.BendingPlayer;
import kotlin.jvm.functions.Function1;
import net.luckperms.api.node.types.InheritanceNode;
import java.util.concurrent.ForkJoinPool;
import kotlin.Unit;
import java.util.OptionalInt;
import net.luckperms.api.model.group.Group;
import java.util.Set;
import net.luckperms.api.model.user.User;
import net.luckperms.api.model.user.UserManager;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.DurationFormat;
import net.kyori.adventure.text.TextComponent;
import org.bukkit.OfflinePlayer;
import java.util.UUID;
import java.util.Iterator;
import net.kyori.adventure.text.minimessage.MiniMessage;
import java.time.Instant;
import java.time.temporal.Temporal;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import java.util.function.Predicate;
import net.luckperms.api.node.NodeType;
import net.luckperms.api.node.Node;
import java.util.Collection;
import ru.elementcraft.grant.repository.entity.GivenDonate;
import net.luckperms.api.LuckPermsProvider;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationFormats;
import java.time.temporal.ChronoUnit;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.Component;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.grant.repository.entity.GivenElementModern;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.scheduler.BukkitScheduler;
import ru.elementcraft.commons.paper.ExtensionsKt;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Duration;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.HandlerList;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.grant.commands.DonateCommand;
import ru.elementcraft.grant.configuration.DonateGiveGuiConfiguration;
import ru.elementcraft.commons.paper.concurrent.BukkitThread;
import org.bukkit.plugin.Plugin;
import org.bukkit.Server;
import ru.elementcraft.grant.repository.GrantRepository;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.grant.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;
import org.bukkit.event.Listener;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000r
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010#
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BM\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u000e\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0017\u0010"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%H\u0002¢\u0006\u0002\u0010&R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006'""" }, d2 = { "Lru/elementcraft/grant/service/PlayerJoinNotifier;", "Lorg/bukkit/event/Listener;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/grant/configuration/Configuration;", "grantRepository", "Lru/elementcraft/grant/repository/GrantRepository;", "server", "Lorg/bukkit/Server;", "plugin", "Lorg/bukkit/plugin/Plugin;", "bukkitThread", "Lru/elementcraft/commons/paper/concurrent/BukkitThread;", "donateGiveGuiConfiguration", "Lru/elementcraft/grant/configuration/DonateGiveGuiConfiguration;", "donateCommand", "Lru/elementcraft/grant/commands/DonateCommand;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/grant/repository/GrantRepository;Lorg/bukkit/Server;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/paper/concurrent/BukkitThread;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/grant/commands/DonateCommand;)V", "setup", "", "destroy", "onPlayerJoin", "event", "Lorg/bukkit/event/player/PlayerJoinEvent;", "notify", "player", "Lorg/bukkit/entity/Player;", "getActiveGivenElements", "", "Lru/elementcraft/grant/repository/entity/GivenElementModern;", "getActiveGivenDonates", "", "Lru/elementcraft/grant/repository/entity/GivenDonate;", "getGroupWeight", "", "group", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "element-grant" })
@SourceDebugExtension({ """
                        SMAP
                        PlayerJoinNotifier.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 PlayerJoinNotifier.kt
                        ru/elementcraft/grant/service/PlayerJoinNotifier
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 4 _Arrays.kt
                        kotlin/collections/ArraysKt___ArraysKt
                        + 5 SessionEnvironment.kt
                        ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment
                        + 6 _Sequences.kt
                        kotlin/sequences/SequencesKt___SequencesKt
                        *L
                        1#1,230:1
                        1755#2,3:231
                        774#2:237
                        865#2,2:238
                        1863#2,2:240
                        1863#2,2:242
                        1#3:234
                        13402#4,2:235
                        63#5:244
                        1317#6,2:245
                        *S KotlinDebug
                        *F
                        + 1 PlayerJoinNotifier.kt
                        ru/elementcraft/grant/service/PlayerJoinNotifier
                        *L
                        103#1:231,3
                        146#1:237
                        146#1:238,2
                        146#1:240,2
                        198#1:242,2
                        153#1:235,2
                        182#1:244
                        187#1:245,2
                        *E
                        """ })
public final class PlayerJoinNotifier implements Listener
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final GrantRepository grantRepository;
    @NotNull
    private final Server server;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final BukkitThread bukkitThread;
    @NotNull
    private final ConfigurationProvider<DonateGiveGuiConfiguration> donateGiveGuiConfiguration;
    @NotNull
    private final DonateCommand donateCommand;
    
    @Inject
    public PlayerJoinNotifier(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final GrantRepository grantRepository, @NotNull final Server server, @NotNull final Plugin plugin, @NotNull final BukkitThread bukkitThread, @NotNull final ConfigurationProvider<DonateGiveGuiConfiguration> donateGiveGuiConfiguration, @NotNull final DonateCommand donateCommand) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)grantRepository, "grantRepository");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)bukkitThread, "bukkitThread");
        Intrinsics.checkNotNullParameter((Object)donateGiveGuiConfiguration, "donateGiveGuiConfiguration");
        Intrinsics.checkNotNullParameter((Object)donateCommand, "donateCommand");
        this.configurationProvider = configurationProvider;
        this.grantRepository = grantRepository;
        this.server = server;
        this.plugin = plugin;
        this.bukkitThread = bukkitThread;
        this.donateGiveGuiConfiguration = donateGiveGuiConfiguration;
        this.donateCommand = donateCommand;
    }
    
    public final void setup() {
        this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    public final void destroy() {
        HandlerList.unregisterAll((Listener)this);
    }
    
    @EventHandler
    public final void onPlayerJoin(@NotNull final PlayerJoinEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final BukkitScheduler scheduler = this.server.getScheduler();
        Intrinsics.checkNotNullExpressionValue((Object)scheduler, "getScheduler(...)");
        final Plugin plugin = this.plugin;
        final Duration.Companion companion = Duration.Companion;
        ExtensionsKt.runTaskLater-exY8QGI(scheduler, plugin, DurationKt.toDuration(1.5, DurationUnit.SECONDS), PlayerJoinNotifier::onPlayerJoin$lambda$1);
    }
    
    public final void notify(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        final Configuration config = (Configuration)this.configurationProvider.get();
        for (final GivenElementModern givenElement : this.getActiveGivenElements(player)) {
            final java.time.Duration remainingTime = givenElement.remainingTime();
            if (!remainingTime.isZero()) {
                if (remainingTime.isNegative()) {
                    continue;
                }
                String playerFrom = "Console";
                if (givenElement.getFrom() != null) {
                    final Server server = this.server;
                    final UUID from = givenElement.getFrom();
                    Intrinsics.checkNotNull((Object)from);
                    final OfflinePlayer offlinePlayer = server.getOfflinePlayer(from);
                    String name;
                    if (offlinePlayer == null || (name = offlinePlayer.getName()) == null) {
                        name = "";
                    }
                    playerFrom = name;
                }
                final ComponentLike componentLike = (ComponentLike)config.getMessageJoinNotify();
                final String s = "{element}";
                final ComponentWrapper componentWrapper = config.getElementTranslations().get(givenElement.getElement());
                ComponentLike componentLike2;
                if (componentWrapper != null) {
                    componentLike2 = (ComponentLike)componentWrapper;
                }
                else {
                    final TextComponent text = Component.text("?");
                    Intrinsics.checkNotNullExpressionValue((Object)text, "text(...)");
                    componentLike2 = (ComponentLike)text;
                }
                final ComponentLike componentLike3 = (ComponentLike)AdventureExtensionsKt.replace(AdventureExtensionsKt.replace(componentLike, s, componentLike2), "{player}", playerFrom);
                final String s2 = "{duration}";
                final java.time.Duration truncate$default = ru.elementcraft.commons.universal.ExtensionsKt.truncate$default(remainingTime, ChronoUnit.SECONDS, false, 2, (Object)null);
                final DurationFormat mediumLengthRussian = DurationFormats.mediumLengthRussian();
                Intrinsics.checkNotNullExpressionValue((Object)mediumLengthRussian, "mediumLengthRussian(...)");
                player.sendMessage(AdventureExtensionsKt.replace(componentLike3, s2, ru.elementcraft.commons.universal.ExtensionsKt.format(truncate$default, mediumLengthRussian)));
            }
        }
        final UserManager userManager = LuckPermsProvider.get().getUserManager();
        Intrinsics.checkNotNullExpressionValue((Object)userManager, "getUserManager(...)");
        final UUID uniqueId = player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final User user = ExtensionsKt.getOrLoadUser(userManager, uniqueId);
    Label_0275:
        for (final GivenDonate donate : this.getActiveGivenDonates(player)) {
            final String grantedGroupId = donate.getGrantedGroupId();
            Intrinsics.checkNotNull((Object)grantedGroupId);
            final Integer groupWeight = this.getGroupWeight(grantedGroupId);
            if (groupWeight != null) {
                final int weight = groupWeight;
                final Collection collection = user.data().toCollection();
                Intrinsics.checkNotNullExpressionValue((Object)collection, "toCollection(...)");
                final Collection nodes = collection;
                final Iterable $this$any$iv = nodes;
                final int $i$f$any = 0;
                boolean b = false;
                Label_0448: {
                    if (((Collection)$this$any$iv).isEmpty()) {
                        b = false;
                    }
                    else {
                        for (final Object element$iv : $this$any$iv) {
                            final Node it = (Node)element$iv;
                            final int n = 0;
                            if (NodeType.INHERITANCE.tryCast(it).filter(PlayerJoinNotifier::notify$lambda$4$lambda$3).isPresent()) {
                                b = true;
                                break Label_0448;
                            }
                        }
                        b = false;
                    }
                }
                final boolean hasBetterGroup = b;
                if (!hasBetterGroup) {
                    while (true) {
                        for (final Object next : ((DonateGiveGuiConfiguration)this.donateGiveGuiConfiguration.get()).getDonates().values()) {
                            final DonateGiveGuiConfiguration.Donate it2 = (DonateGiveGuiConfiguration.Donate)next;
                            final int n2 = 0;
                            if (Intrinsics.areEqual((Object)it2.getGroup(), (Object)donate.getGrantedGroupId())) {
                                final DonateGiveGuiConfiguration.Donate donate3;
                                final DonateGiveGuiConfiguration.Donate donate2 = donate3 = (DonateGiveGuiConfiguration.Donate)next;
                                Intrinsics.checkNotNull((Object)donate3);
                                final DonateGiveGuiConfiguration.Donate donateConfig = donate2;
                                final String messageDonateJoinNotify = config.getMessageDonateJoinNotify();
                                final TagResolver[] array2;
                                final TagResolver[] array = array2 = new TagResolver[3];
                                final int n3 = 0;
                                final String s3 = "issuer";
                                final Server server2 = this.server;
                                final UUID issuerUuid = donate.getIssuerUuid();
                                Intrinsics.checkNotNull((Object)issuerUuid);
                                final OfflinePlayer offlinePlayer2 = server2.getOfflinePlayer(issuerUuid);
                                String name2;
                                if (offlinePlayer2 == null || (name2 = offlinePlayer2.getName()) == null) {
                                    name2 = "?";
                                }
                                array2[n3] = (TagResolver)Placeholder.unparsed(s3, name2);
                                array[1] = (TagResolver)Placeholder.component("group", (ComponentLike)donateConfig.getGroupName());
                                final TagResolver[] array3 = array;
                                final int n4 = 2;
                                final String s4 = "duration";
                                final Temporal startInclusive = Instant.now();
                                final Instant expiryDate = donate.getExpiryDate();
                                Intrinsics.checkNotNull((Object)expiryDate);
                                final java.time.Duration between = java.time.Duration.between(startInclusive, expiryDate);
                                Intrinsics.checkNotNullExpressionValue((Object)between, "between(...)");
                                final java.time.Duration truncate$default2 = ru.elementcraft.commons.universal.ExtensionsKt.truncate$default(between, ChronoUnit.SECONDS, false, 2, (Object)null);
                                final DurationFormat mediumLengthRussian2 = DurationFormats.mediumLengthRussian();
                                Intrinsics.checkNotNullExpressionValue((Object)mediumLengthRussian2, "mediumLengthRussian(...)");
                                array3[n4] = (TagResolver)Placeholder.unparsed(s4, ru.elementcraft.commons.universal.ExtensionsKt.format(truncate$default2, mediumLengthRussian2));
                                player.sendMessage(ExtensionsKt.parseMiniMessage$default(messageDonateJoinNotify, array, (MiniMessage)null, 2, (Object)null));
                                continue Label_0275;
                            }
                        }
                        DonateGiveGuiConfiguration.Donate donate3;
                        final DonateGiveGuiConfiguration.Donate donate2 = donate3 = null;
                        continue;
                    }
                }
                continue;
            }
        }
    }
    
    private final Set<GivenElementModern> getActiveGivenElements(final Player player) {
        final Configuration config = (Configuration)this.configurationProvider.get();
        return (Set)this.grantRepository.openSession(PlayerJoinNotifier::getActiveGivenElements$lambda$10);
    }
    
    private final Collection<GivenDonate> getActiveGivenDonates(final Player player) {
        return (Collection)this.grantRepository.openSession(PlayerJoinNotifier::getActiveGivenDonates$lambda$16);
    }
    
    private final Integer getGroupWeight(final String group) {
        final Group group2 = LuckPermsProvider.get().getGroupManager().getGroup(group);
        if (group2 != null) {
            final OptionalInt weight2 = group2.getWeight();
            if (weight2 != null) {
                final OptionalInt weight = weight2;
                if (weight.isEmpty()) {
                    return null;
                }
                return weight.getAsInt();
            }
        }
        return null;
    }
    
    private static final void onPlayerJoin$lambda$1$lambda$0(final PlayerJoinNotifier this$0, final PlayerJoinEvent $event) {
        try {
            final Player player = $event.getPlayer();
            Intrinsics.checkNotNullExpressionValue((Object)player, "getPlayer(...)");
            this$0.notify(player);
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    private static final Unit onPlayerJoin$lambda$1(final PlayerJoinNotifier this$0, final PlayerJoinEvent $event) {
        ForkJoinPool.commonPool().submit(PlayerJoinNotifier::onPlayerJoin$lambda$1$lambda$0);
        return Unit.INSTANCE;
    }
    
    private static final boolean notify$lambda$4$lambda$2(final PlayerJoinNotifier this$0, final int $weight, final InheritanceNode node) {
        final String groupName = node.getGroupName();
        Intrinsics.checkNotNullExpressionValue((Object)groupName, "getGroupName(...)");
        final Integer groupWeight = this$0.getGroupWeight(groupName);
        return ((groupWeight != null) ? groupWeight : -1) > $weight;
    }
    
    private static final boolean notify$lambda$4$lambda$3(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    private static final Unit getActiveGivenElements$lambda$10$lambda$9$lambda$8(final GivenElementModern $it, final Player $player) {
        final ElementWrapper element2 = $it.getElement();
        Intrinsics.checkNotNull((Object)element2);
        final ElementWrapper element = element2;
        final BendingPlayer bendingPlayer2 = BendingPlayer.getBendingPlayer($player);
        Intrinsics.checkNotNull((Object)bendingPlayer2);
        final BendingPlayer bendingPlayer = bendingPlayer2;
        bendingPlayer.removeElement(element.getElement());
        final Object[] $this$forEach$iv = element.getSubElements();
        final int $i$f$forEach = 0;
        for (int i = 0; i < $this$forEach$iv.length; ++i) {
            final Element.SubElement someElement;
            final Object element$iv = someElement = (Element.SubElement)$this$forEach$iv[i];
            final int n = 0;
            bendingPlayer.removeSubElement(someElement);
        }
        GeneralMethods.saveElements(bendingPlayer);
        GeneralMethods.saveSubElements(bendingPlayer);
        return Unit.INSTANCE;
    }
    
    private static final Set getActiveGivenElements$lambda$10(final Player $player, final PlayerJoinNotifier this$0, final Configuration $config, final SessionEnvironment $this$openSession) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$openSession"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_3         /* $this$openSession */
        //     8: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getCriteriaBuilder:()Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/CriteriaBuilder;
        //    11: astore          criteriaBuilder
        //    13: aload           criteriaBuilder
        //    15: ldc             Lru/elementcraft/grant/repository/entity/GivenElementModern;.class
        //    17: invokeinterface ru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/CriteriaBuilder.createQuery:(Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/CriteriaQuery;
        //    22: astore          query
        //    24: aload           query
        //    26: ldc             Lru/elementcraft/grant/repository/entity/GivenElementModern;.class
        //    28: invokeinterface ru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/CriteriaQuery.from:(Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/Root;
        //    33: astore          root
        //    35: aload_3         /* $this$openSession */
        //    36: aload           query
        //    38: aload           root
        //    40: checkcast       Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/Selection;
        //    43: invokeinterface ru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/CriteriaQuery.select:(Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/Selection;)Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/CriteriaQuery;
        //    48: iconst_1       
        //    49: anewarray       Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/Predicate;
        //    52: astore          10
        //    54: aload           10
        //    56: iconst_0       
        //    57: aload           criteriaBuilder
        //    59: aload           root
        //    61: ldc_w           "to"
        //    64: invokeinterface ru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/Root.get:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/Path;
        //    69: checkcast       Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/Expression;
        //    72: aload_0         /* $player */
        //    73: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    78: invokeinterface ru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/CriteriaBuilder.equal:(Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/Expression;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/Predicate;
        //    83: aastore        
        //    84: aload           10
        //    86: invokeinterface ru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/CriteriaQuery.where:([Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/Predicate;)Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/CriteriaQuery;
        //    91: dup            
        //    92: ldc_w           "where(...)"
        //    95: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    98: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.createQuery:(Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/CriteriaQuery;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/Query;
        //   101: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/Query.getResultList:()Ljava/util/List;
        //   106: astore          8
        //   108: aload           8
        //   110: ldc_w           "getResultList(...)"
        //   113: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   116: aload           8
        //   118: checkcast       Ljava/lang/Iterable;
        //   121: invokestatic    kotlin/collections/CollectionsKt.toMutableSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   124: astore          givenElements
        //   126: aload           givenElements
        //   128: checkcast       Ljava/lang/Iterable;
        //   131: astore          $this$filter$iv
        //   133: iconst_0       
        //   134: istore          $i$f$filter
        //   136: aload           $this$filter$iv
        //   138: astore          10
        //   140: new             Ljava/util/ArrayList;
        //   143: dup            
        //   144: invokespecial   java/util/ArrayList.<init>:()V
        //   147: checkcast       Ljava/util/Collection;
        //   150: astore          destination$iv$iv
        //   152: iconst_0       
        //   153: istore          $i$f$filterTo
        //   155: aload           $this$filterTo$iv$iv
        //   157: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   162: astore          13
        //   164: aload           13
        //   166: invokeinterface java/util/Iterator.hasNext:()Z
        //   171: ifeq            214
        //   174: aload           13
        //   176: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   181: astore          element$iv$iv
        //   183: aload           element$iv$iv
        //   185: checkcast       Lru/elementcraft/grant/repository/entity/GivenElementModern;
        //   188: astore          it
        //   190: iconst_0       
        //   191: istore          $i$a$-filter-PlayerJoinNotifier$getActiveGivenElements$1$1
        //   193: aload           it
        //   195: invokevirtual   ru/elementcraft/grant/repository/entity/GivenElementModern.getExpired:()Z
        //   198: ifeq            164
        //   201: aload           destination$iv$iv
        //   203: aload           element$iv$iv
        //   205: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   210: pop            
        //   211: goto            164
        //   214: aload           destination$iv$iv
        //   216: checkcast       Ljava/util/List;
        //   219: nop            
        //   220: checkcast       Ljava/lang/Iterable;
        //   223: astore          8
        //   225: nop            
        //   226: iconst_0       
        //   227: istore          $i$f$forEach
        //   229: aload           $this$forEach$iv
        //   231: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   236: astore          10
        //   238: aload           10
        //   240: invokeinterface java/util/Iterator.hasNext:()Z
        //   245: ifeq            428
        //   248: aload           10
        //   250: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   255: astore          element$iv
        //   257: aload           element$iv
        //   259: checkcast       Lru/elementcraft/grant/repository/entity/GivenElementModern;
        //   262: astore          it
        //   264: iconst_0       
        //   265: istore          $i$a$-forEach-PlayerJoinNotifier$getActiveGivenElements$1$2
        //   267: aload_1         /* this$0 */
        //   268: getfield        ru/elementcraft/grant/service/PlayerJoinNotifier.bukkitThread:Lru/elementcraft/commons/paper/concurrent/BukkitThread;
        //   271: aload           it
        //   273: aload_0         /* $player */
        //   274: invokedynamic   BootstrapMethod #6, invoke:(Lru/elementcraft/grant/repository/entity/GivenElementModern;Lorg/bukkit/entity/Player;)Lkotlin/jvm/functions/Function0;
        //   279: invokevirtual   ru/elementcraft/commons/paper/concurrent/BukkitThread.execute:(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
        //   282: pop            
        //   283: aload_3         /* $this$openSession */
        //   284: aload           it
        //   286: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   289: aload           it
        //   291: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.remove:(Ljava/lang/Object;)V
        //   294: aload           givenElements
        //   296: aload           it
        //   298: invokeinterface java/util/Set.remove:(Ljava/lang/Object;)Z
        //   303: pop            
        //   304: ldc             "Console"
        //   306: astore          playerFrom
        //   308: aload           it
        //   310: invokevirtual   ru/elementcraft/grant/repository/entity/GivenElementModern.getFrom:()Ljava/util/UUID;
        //   313: ifnull          352
        //   316: aload_1         /* this$0 */
        //   317: getfield        ru/elementcraft/grant/service/PlayerJoinNotifier.server:Lorg/bukkit/Server;
        //   320: aload           it
        //   322: invokevirtual   ru/elementcraft/grant/repository/entity/GivenElementModern.getFrom:()Ljava/util/UUID;
        //   325: dup            
        //   326: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   329: invokeinterface org/bukkit/Server.getOfflinePlayer:(Ljava/util/UUID;)Lorg/bukkit/OfflinePlayer;
        //   334: dup            
        //   335: ifnull          347
        //   338: invokeinterface org/bukkit/OfflinePlayer.getName:()Ljava/lang/String;
        //   343: dup            
        //   344: ifnonnull       350
        //   347: pop            
        //   348: ldc             ""
        //   350: astore          playerFrom
        //   352: aload_0         /* $player */
        //   353: aload_2         /* $config */
        //   354: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getMessageElementExpired:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   357: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   360: ldc_w           "{element}"
        //   363: aload_2         /* $config */
        //   364: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getElementTranslations:()Ljava/util/Map;
        //   367: aload           it
        //   369: invokevirtual   ru/elementcraft/grant/repository/entity/GivenElementModern.getElement:()Lru/elementcraft/grant/ElementWrapper;
        //   372: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   377: checkcast       Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   380: dup            
        //   381: ifnull          390
        //   384: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   387: goto            407
        //   390: pop            
        //   391: ldc_w           "?"
        //   394: invokestatic    net/kyori/adventure/text/Component.text:(Ljava/lang/String;)Lnet/kyori/adventure/text/TextComponent;
        //   397: dup            
        //   398: ldc_w           "text(...)"
        //   401: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   404: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   407: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/ComponentLike;
        //   410: ldc_w           "{player}"
        //   413: aload           playerFrom
        //   415: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   418: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   423: nop            
        //   424: nop            
        //   425: goto            238
        //   428: nop            
        //   429: aload           givenElements
        //   431: areturn        
        //    MethodParameters:
        //  Name               Flags      
        //  -----------------  ---------
        //  $player            SYNTHETIC
        //  this$0             SYNTHETIC
        //  $config            SYNTHETIC
        //  $this$openSession  
        //    StackMapTable: 00 09 FF 00 A4 00 0E 07 00 FA 07 00 02 07 00 C4 07 02 B0 07 02 B6 07 02 BC 07 02 CC 07 00 C9 07 01 7F 01 07 01 7F 07 01 61 01 07 00 CF 00 00 31 FF 00 17 00 0C 07 00 FA 07 00 02 07 00 C4 07 02 B0 07 02 B6 07 02 BC 07 02 CC 07 00 C9 07 01 7F 01 07 00 CF 07 00 04 00 00 FF 00 6C 00 0F 07 00 FA 07 00 02 07 00 C4 07 02 B0 07 02 B6 07 02 BC 07 02 CC 07 00 C9 07 01 7F 01 07 00 CF 07 00 04 07 00 D8 01 07 00 FC 00 01 07 00 04 42 07 00 FC 01 FF 00 25 00 0F 07 00 FA 07 00 02 07 00 C4 07 02 B0 07 02 B6 07 02 BC 07 02 CC 07 00 C9 07 01 7F 01 07 00 CF 07 00 04 07 00 D8 01 07 00 FC 00 04 07 00 FA 07 01 03 07 00 FC 07 01 14 FF 00 10 00 0F 07 00 FA 07 00 02 07 00 C4 07 02 B0 07 02 B6 07 02 BC 07 02 CC 07 00 C9 07 01 7F 01 07 00 CF 07 00 04 07 00 D8 01 07 00 FC 00 04 07 00 FA 07 01 03 07 00 FC 07 01 03 F8 00 14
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
    
    private static final boolean getActiveGivenDonates$lambda$16$lambda$11(final GivenDonate it) {
        return it.getExpired();
    }
    
    private static final Unit getActiveGivenDonates$lambda$16$lambda$15$lambda$14(final Player $player, final GivenDonate $donate) {
        final BendingPlayer bendingPlayer2 = BendingPlayer.getBendingPlayer($player);
        Intrinsics.checkNotNull((Object)bendingPlayer2);
        final BendingPlayer bendingPlayer = bendingPlayer2;
        final Iterable $this$forEach$iv = $donate.getGivenElements();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final String it = (String)element$iv;
            final int n = 0;
            bendingPlayer.removeElement(Element.getElement(it));
        }
        GeneralMethods.saveElements(bendingPlayer);
        GeneralMethods.saveSubElements(bendingPlayer);
        return Unit.INSTANCE;
    }
    
    private static final List getActiveGivenDonates$lambda$16(final Player $player, final PlayerJoinNotifier this$0, final SessionEnvironment $this$openSession) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$openSession"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* $this$openSession */
        //     8: astore          5
        //    10: ldc_w           "FROM GivenDonate WHERE targetUuid = :uuid"
        //    13: astore          hql$iv
        //    15: iconst_0       
        //    16: istore          $i$f$createSelectionQuery
        //    18: aload           this_$iv
        //    20: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //    23: aload           hql$iv
        //    25: ldc_w           Lru/elementcraft/grant/repository/entity/GivenDonate;.class
        //    28: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.createSelectionQuery:(Ljava/lang/String;Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    33: dup            
        //    34: ldc_w           "createSelectionQuery(...)"
        //    37: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    40: ldc_w           "uuid"
        //    43: aload_0         /* $player */
        //    44: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    49: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.setParameter:(Ljava/lang/String;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    54: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.list:()Ljava/util/List;
        //    59: dup            
        //    60: ldc_w           "list(...)"
        //    63: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    66: checkcast       Ljava/util/Collection;
        //    69: invokestatic    kotlin/collections/CollectionsKt.toMutableList:(Ljava/util/Collection;)Ljava/util/List;
        //    72: astore_3        /* donates */
        //    73: aload_3         /* donates */
        //    74: checkcast       Ljava/lang/Iterable;
        //    77: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //    80: checkcast       Ljava/lang/Iterable;
        //    83: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //    86: invokedynamic   BootstrapMethod #7, invoke:()Lkotlin/jvm/functions/Function1;
        //    91: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    94: astore          $this$forEach$iv
        //    96: iconst_0       
        //    97: istore          $i$f$forEach
        //    99: aload           $this$forEach$iv
        //   101: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //   106: astore          6
        //   108: aload           6
        //   110: invokeinterface java/util/Iterator.hasNext:()Z
        //   115: ifeq            395
        //   118: aload           6
        //   120: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   125: astore          element$iv
        //   127: aload           element$iv
        //   129: checkcast       Lru/elementcraft/grant/repository/entity/GivenDonate;
        //   132: astore          donate
        //   134: iconst_0       
        //   135: istore          $i$a$-forEach-PlayerJoinNotifier$getActiveGivenDonates$1$2
        //   137: aload_3         /* donates */
        //   138: aload           donate
        //   140: invokeinterface java/util/List.remove:(Ljava/lang/Object;)Z
        //   145: pop            
        //   146: aload_2         /* $this$openSession */
        //   147: aload           donate
        //   149: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   152: aload           donate
        //   154: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.remove:(Ljava/lang/Object;)V
        //   157: aload_1         /* this$0 */
        //   158: getfield        ru/elementcraft/grant/service/PlayerJoinNotifier.donateGiveGuiConfiguration:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   161: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   166: checkcast       Lru/elementcraft/grant/configuration/DonateGiveGuiConfiguration;
        //   169: invokevirtual   ru/elementcraft/grant/configuration/DonateGiveGuiConfiguration.getDonates:()Ljava/util/Map;
        //   172: invokeinterface java/util/Map.values:()Ljava/util/Collection;
        //   177: checkcast       Ljava/lang/Iterable;
        //   180: astore          10
        //   182: aload           10
        //   184: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   189: astore          11
        //   191: aload           11
        //   193: invokeinterface java/util/Iterator.hasNext:()Z
        //   198: ifeq            241
        //   201: aload           11
        //   203: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   208: astore          12
        //   210: aload           12
        //   212: checkcast       Lru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate;
        //   215: astore          it
        //   217: iconst_0       
        //   218: istore          $i$a$-find-PlayerJoinNotifier$getActiveGivenDonates$1$2$donateConfig$1
        //   220: aload           it
        //   222: invokevirtual   ru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate.getGroup:()Ljava/lang/String;
        //   225: aload           donate
        //   227: invokevirtual   ru/elementcraft/grant/repository/entity/GivenDonate.getGrantedGroupId:()Ljava/lang/String;
        //   230: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   233: ifeq            191
        //   236: aload           12
        //   238: goto            242
        //   241: aconst_null    
        //   242: dup            
        //   243: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   246: checkcast       Lru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate;
        //   249: astore          donateConfig
        //   251: aload           donate
        //   253: invokevirtual   ru/elementcraft/grant/repository/entity/GivenDonate.getGivenElements:()Ljava/util/Set;
        //   256: checkcast       Ljava/util/Collection;
        //   259: invokeinterface java/util/Collection.isEmpty:()Z
        //   264: ifne            271
        //   267: iconst_1       
        //   268: goto            272
        //   271: iconst_0       
        //   272: ifeq            292
        //   275: aload_0         /* $player */
        //   276: aload           donate
        //   278: invokedynamic   BootstrapMethod #8, invoke:(Lorg/bukkit/entity/Player;Lru/elementcraft/grant/repository/entity/GivenDonate;)Lkotlin/jvm/functions/Function0;
        //   283: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.runSync:(Lkotlin/jvm/functions/Function0;)Lme/lucko/helper/promise/Promise;
        //   286: invokeinterface me/lucko/helper/promise/Promise.join:()Ljava/lang/Object;
        //   291: pop            
        //   292: aload_0         /* $player */
        //   293: aload_1         /* this$0 */
        //   294: getfield        ru/elementcraft/grant/service/PlayerJoinNotifier.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   297: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   302: checkcast       Lru/elementcraft/grant/configuration/Configuration;
        //   305: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getMessageDonateExpired:()Ljava/lang/String;
        //   308: iconst_2       
        //   309: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   312: astore          16
        //   314: aload           16
        //   316: iconst_0       
        //   317: ldc_w           "issuer"
        //   320: aload_1         /* this$0 */
        //   321: getfield        ru/elementcraft/grant/service/PlayerJoinNotifier.server:Lorg/bukkit/Server;
        //   324: aload           donate
        //   326: invokevirtual   ru/elementcraft/grant/repository/entity/GivenDonate.getIssuerUuid:()Ljava/util/UUID;
        //   329: dup            
        //   330: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   333: invokeinterface org/bukkit/Server.getOfflinePlayer:(Ljava/util/UUID;)Lorg/bukkit/OfflinePlayer;
        //   338: dup            
        //   339: ifnull          351
        //   342: invokeinterface org/bukkit/OfflinePlayer.getName:()Ljava/lang/String;
        //   347: dup            
        //   348: ifnonnull       355
        //   351: pop            
        //   352: ldc_w           "?"
        //   355: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   358: aastore        
        //   359: aload           16
        //   361: iconst_1       
        //   362: ldc_w           "group"
        //   365: aload           donateConfig
        //   367: invokevirtual   ru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate.getGroupName:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   370: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   373: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   376: aastore        
        //   377: aload           16
        //   379: aconst_null    
        //   380: iconst_2       
        //   381: aconst_null    
        //   382: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   385: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   390: nop            
        //   391: nop            
        //   392: goto            108
        //   395: nop            
        //   396: aload_3         /* donates */
        //   397: areturn        
        //    MethodParameters:
        //  Name               Flags      
        //  -----------------  ---------
        //  $player            SYNTHETIC
        //  this$0             SYNTHETIC
        //  $this$openSession  
        //    StackMapTable: 00 0A FF 00 6C 00 07 07 00 FA 07 00 02 07 02 B0 07 02 F7 07 03 60 01 07 00 CF 00 00 FF 00 52 00 0C 07 00 FA 07 00 02 07 02 B0 07 02 F7 07 03 60 01 07 00 CF 07 00 04 07 01 66 01 07 01 7F 07 00 CF 00 00 31 40 07 00 04 FF 00 1C 00 10 07 00 FA 07 00 02 07 02 B0 07 02 F7 07 03 60 01 07 00 CF 07 00 04 07 01 66 01 07 01 7F 07 00 CF 00 00 00 07 00 4B 00 00 40 01 13 FF 00 3A 00 11 07 00 FA 07 00 02 07 02 B0 07 02 F7 07 03 60 01 07 00 CF 07 00 04 07 01 66 01 07 01 7F 07 00 CF 00 00 00 07 00 4B 07 01 C5 00 06 07 00 FA 07 00 FC 07 01 C5 01 07 00 FC 07 00 04 FF 00 03 00 11 07 00 FA 07 00 02 07 02 B0 07 02 F7 07 03 60 01 07 00 CF 07 00 04 07 01 66 01 07 01 7F 07 00 CF 00 00 00 07 00 4B 07 01 C5 00 06 07 00 FA 07 00 FC 07 01 C5 01 07 00 FC 07 00 FC FF 00 27 00 07 07 00 FA 07 00 02 07 02 B0 07 02 F7 07 03 60 01 07 00 CF 00 00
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
}
