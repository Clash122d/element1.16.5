// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.controller;

import kotlin.enums.EnumEntriesKt;
import org.bukkit.ChatColor;
import kotlin.enums.EnumEntries;
import java.util.concurrent.locks.ReentrantLock;
import net.luckperms.api.model.data.NodeMap;
import net.luckperms.api.model.data.TemporaryNodeMergeStrategy;
import java.time.temporal.TemporalAccessor;
import net.luckperms.api.node.Node;
import net.luckperms.api.node.types.InheritanceNode;
import net.luckperms.api.model.user.User;
import kotlin.collections.MapsKt;
import org.bukkit.World;
import java.util.LinkedHashSet;
import ru.elementcraft.clans.model.exception.ClanRecallCooldownException;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import java.util.HashSet;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.PlayerPointsAPI;
import ru.elementcraft.clans.model.exception.CallerNotEnoughPlayerPointsBalanceException;
import org.black_ixx.playerpoints.PlayerPoints;
import ru.elementcraft.clans.model.exception.CallerClanIsOnMaxLevelException;
import ru.elementcraft.clans.model.exception.LeaderCannotLeaveClanException;
import ru.elementcraft.clans.model.exception.TargetNotMutedException;
import ru.elementcraft.clans.model.exception.TargetAlreadyMutedException;
import ru.elementcraft.clans.model.exception.TargetRoleIsTooHighException;
import ru.elementcraft.clans.model.exception.TargetNotInCallerClanException;
import ru.elementcraft.clans.model.exception.BroadcastCooldownException;
import ru.elementcraft.clans.model.exception.NoClanHomeException;
import ru.elementcraft.commons.paper.location.LocationSerializer;
import ru.elementcraft.clans.model.exception.VaultTransactionException;
import ru.elementcraft.clans.model.exception.NotEnoughBankClanBalanceException;
import ru.elementcraft.clans.model.BankTransaction;
import ru.elementcraft.clans.model.exception.ClanBankLimitExceeded;
import ru.elementcraft.clans.model.exception.NoClanFeatureException;
import kotlin.jvm.internal.TypeIntrinsics;
import ru.elementcraft.clans.model.exception.NoSuchInviteException;
import ru.elementcraft.clans.model.exception.NoSuchClanException;
import java.time.temporal.TemporalAmount;
import java.util.function.BiFunction;
import ru.elementcraft.clans.model.exception.NoPermissionException;
import ru.elementcraft.clans.model.exception.CallerNotInClanException;
import ru.elementcraft.clans.model.exception.TargetInClanException;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntSet;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl.IntSetFactory;
import ru.elementcraft.clans.model.exception.CallerNotEnoughVaultBalanceException;
import org.bukkit.OfflinePlayer;
import ru.elementcraft.clans.model.exception.CallerInClanException;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectList;
import ru.elementcraft.clans.model.event.PlayerFriendlyFireDamageEvent;
import java.time.LocalDate;
import kotlin.jdk7.AutoCloseableKt;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.bukkit.plugin.Plugin;
import java.util.function.IntFunction;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.inventory.InventoryHolder;
import java.util.Map;
import ru.elementcraft.clans.model.entity.ClanData;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.TuplesKt;
import ru.elementcraft.clans.model.PlayerKill;
import me.realized.duels.api.request.RequestManager;
import java.util.function.Function;
import ru.elementcraft.clans.model.exception.CallerAlreadyUsedRecallException;
import ru.elementcraft.clans.model.exception.ClanRecallCallerIsOfflineException;
import ru.elementcraft.clans.model.exception.NoRecallPresentException;
import ru.elementcraft.clans.model.exception.CallerInDuelException;
import ru.elementcraft.clans.model.result.RecallResult;
import ru.elementcraft.clans.model.result.RenameClanResult;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.clans.model.result.ClanDisbandResult;
import ru.elementcraft.clans.model.result.ToggleClanEffectsResult;
import ru.elementcraft.clans.model.result.BuyExperienceBoostResult;
import ru.elementcraft.clans.model.result.BuyLevelResult;
import ru.elementcraft.clans.model.result.ClanLeaveResult;
import ru.elementcraft.clans.model.result.KickResult;
import ru.elementcraft.clans.model.MemberPermission;
import ru.elementcraft.clans.model.MemberRole;
import ru.elementcraft.clans.model.PlayerDataSnapshot;
import kotlin.sequences.SequencesKt;
import kotlin.collections.ArraysKt;
import ru.elementcraft.commons.paper.LocalOfflinePlayer;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import ru.elementcraft.clans.model.result.ToggleFriendlyFireResult;
import ru.elementcraft.clans.model.exception.CallerIsWarMemberException;
import me.lucko.helper.promise.Promise;
import org.bukkit.Location;
import ru.elementcraft.clans.model.exception.ClanHomeForbiddenInThisWorldException;
import ru.elementcraft.clans.model.result.ClanBankWithdrawResult;
import ru.elementcraft.clans.model.result.ClanBankDepositResult;
import ru.elementcraft.clans.model.ClanFeature;
import org.jetbrains.annotations.Nullable;
import kotlin.Unit;
import ru.elementcraft.clans.model.entity.PlayerData;
import kotlin.jvm.functions.Function2;
import ru.elementcraft.clans.model.result.InvitationRejectResult;
import ru.elementcraft.clans.model.result.InvitationAcceptResult;
import ru.elementcraft.clans.model.exception.InviteCooldownException;
import ru.elementcraft.clans.model.exception.CallerIsTargetHimselfException;
import ru.elementcraft.clans.model.result.InvitationSendResult;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.apache.commons.text.RandomStringGenerator;
import ru.elementcraft.clans.model.ClanDataSnapshot;
import kotlin.Pair;
import net.kyori.adventure.text.Component;
import ru.elementcraft.clans.model.logging.LogEntry;
import ru.elementcraft.clans.model.event.PlayerToggleClanEffectsEvent;
import org.bukkit.event.Event;
import kotlin.jvm.internal.Ref;
import ru.elementcraft.clans.model.result.ClanCreateResult;
import org.bukkit.entity.Player;
import me.lucko.helper.scheduler.builder.TaskBuilder;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Duration;
import ru.elementcraft.commons.paper.ExtensionsKt;
import me.lucko.helper.Schedulers;
import ru.elementcraft.comets.api.CometDestroyEvent;
import ru.elementcraft.clans.model.event.ClanToggleFriendlyFireEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import ru.elementcraft.clans.model.event.PlayerQuitClanEvent;
import ru.elementcraft.clans.model.event.PlayerJoinClanEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import me.lucko.helper.Events;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerJoinEvent;
import kotlin.jvm.functions.Function1;
import me.lucko.helper.terminable.TerminableConsumer;
import me.realized.duels.api.Duels;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Sets;
import kotlin.LazyKt;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.FastList;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import net.kyori.adventure.text.minimessage.tag.standard.StandardTags;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import kotlin.Lazy;
import kotlin.text.Regex;
import ru.elementcraft.clans.model.Faction;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntList;
import java.util.concurrent.locks.Lock;
import org.bukkit.inventory.Inventory;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.kyori.adventure.text.minimessage.MiniMessage;
import java.time.Instant;
import java.util.Collection;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import org.slf4j.Logger;
import ru.elementcraft.clans.model.menu.impl.ClanChestViewMenu;
import org.bukkit.Server;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import net.milkbowl.vault.economy.Economy;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u00e2\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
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
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u001f
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0006
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0019
                                                   \u0002\b\u0005
                                                   \u0002\u0010#
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010"
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0010\u0006
                                                   \u0002\b\u0002
                                                   \u0002\u0010	
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\f
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010 
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0011
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\b	
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u00eb\u0001By\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\b\u0012\f\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\b\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020VH\u0016J \u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\2\u0006\u0010]\u001a\u00020@H\u0016J\b\u0010^\u001a\u00020_H\u0016J\u0018\u0010`\u001a\u00020a2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010b\u001a\u00020ZH\u0016J\u0018\u0010c\u001a\u00020d2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010e\u001a\u00020\H\u0016J\u0018\u0010f\u001a\u00020g2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010e\u001a\u00020\H\u0016J*\u0010h\u001a\u00020T2\u0006\u0010e\u001a\u00020\2\u0018\u0010i\u001a\u0014\u0012\u0004\u0012\u00020k\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020T0jH\u0016J*\u0010h\u001a\u00020T2\u0006\u0010l\u001a\u00020)2\u0018\u0010i\u001a\u0014\u0012\u0004\u0012\u00020k\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020T0jH\u0016J\u0018\u0010m\u001a\u00020T2\u0006\u0010n\u001a\u00020Z2\u0006\u0010o\u001a\u00020\H\u0016J\u0018\u0010p\u001a\u00020T2\u0006\u0010e\u001a\u00020\2\u0006\u0010]\u001a\u00020@H\u0016J\u0018\u0010q\u001a\u00020T2\u0006\u0010e\u001a\u00020\2\u0006\u0010r\u001a\u00020sH\u0016J\u0010\u0010t\u001a\u00020)2\u0006\u0010r\u001a\u00020sH\u0016J\u0017\u0010u\u001a\u0004\u0018\u00010v2\u0006\u0010r\u001a\u00020sH\u0016¢\u0006\u0002\u0010wJ\u0017\u0010x\u001a\u0004\u0018\u00010)2\u0006\u0010r\u001a\u00020sH\u0016¢\u0006\u0002\u0010yJ\u0018\u0010z\u001a\u00020{2\u0006\u0010r\u001a\u00020s2\u0006\u0010|\u001a\u00020}H\u0016J\u0019\u0010~\u001a\u00020\u007f2\u0006\u0010Y\u001a\u00020Z2\u0007\u0010\u0080\u0001\u001a\u00020vH\u0016J\u001b\u0010\u0081\u0001\u001a\u00030\u0082\u00012\u0006\u0010Y\u001a\u00020Z2\u0007\u0010\u0080\u0001\u001a\u00020vH\u0016J\u0011\u0010\u0083\u0001\u001a\u00020T2\u0006\u0010Y\u001a\u00020ZH\u0016J\u0018\u0010\u0084\u0001\u001a	\u0012\u0004\u0012\u00020{0\u0085\u00012\u0006\u0010Y\u001a\u00020ZH\u0016J\u0012\u0010\u0086\u0001\u001a\u00030\u0087\u00012\u0006\u0010Y\u001a\u00020ZH\u0016J\u001a\u0010\u0088\u0001\u001a\u00020T2\u0006\u0010Y\u001a\u00020Z2\u0007\u0010\u0089\u0001\u001a\u00020\H\u0016J\u0015\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u00012\u0007\u0010\u008c\u0001\u001a\u00020ZH\u0016J\u0012\u0010\u008d\u0001\u001a\u00020T2\u0007\u0010\u008c\u0001\u001a\u00020ZH\u0016J\u0012\u0010\u008e\u0001\u001a\u00020s2\u0007\u0010\u008f\u0001\u001a\u00020'H\u0016J\u0012\u0010\u0090\u0001\u001a\u00020s2\u0007\u0010\u008f\u0001\u001a\u00020'H\u0016J\u0012\u0010\u0091\u0001\u001a\u00020v2\u0007\u0010\u008f\u0001\u001a\u00020'H\u0016J\u0019\u0010\u0092\u0001\u001a\u0004\u0018\u00010v2\u0006\u0010l\u001a\u00020)H\u0016¢\u0006\u0003\u0010\u0093\u0001J\u001b\u0010\u0094\u0001\u001a\u00020T2\u0007\u0010\u0095\u0001\u001a\u00020'2\u0007\u0010\u0096\u0001\u001a\u00020'H\u0016J\u001a\u0010\u0097\u0001\u001a\u00020T2\u0006\u0010Y\u001a\u00020Z2\u0007\u0010b\u001a\u00030\u0098\u0001H\u0016J\u0019\u0010\u0099\u0001\u001a\u0004\u0018\u00010)2\u0006\u0010l\u001a\u00020)H\u0016¢\u0006\u0003\u0010\u009a\u0001J@\u0010\u009b\u0001\u001a	\u0012\u0004\u0012\u00020_0\u009c\u00012\u0007\u0010\u009d\u0001\u001a\u00020)2\u0007\u0010\u009e\u0001\u001a\u00020)2\u0016\u0010\u009f\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030¡\u00010 \u0001"\u00030¡\u0001H\u0016¢\u0006\u0003\u0010¢\u0001J/\u0010£\u0001\u001a\u00020_2\u0006\u0010e\u001a\u00020\2\u0016\u0010\u009f\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030¡\u00010 \u0001"\u00030¡\u0001H\u0016¢\u0006\u0003\u0010¤\u0001J1\u0010£\u0001\u001a\u0004\u0018\u00010_2\u0006\u0010l\u001a\u00020)2\u0016\u0010\u009f\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030¡\u00010 \u0001"\u00030¡\u0001H\u0016¢\u0006\u0003\u0010¥\u0001J1\u0010¦\u0001\u001a\u00030§\u00012\u0007\u0010\u008f\u0001\u001a\u00020'2\u0016\u0010\u009f\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030¨\u00010 \u0001"\u00030¨\u0001H\u0016¢\u0006\u0003\u0010©\u0001J%\u0010ª\u0001\u001a\u00020T2\u0007\u0010«\u0001\u001a\u00020'2\u0007\u0010\u0096\u0001\u001a\u00020'2\b\u0010¬\u0001\u001a\u00030\u00ad\u0001H\u0016J\u001c\u0010®\u0001\u001a\u00030¯\u00012\u0007\u0010«\u0001\u001a\u00020'2\u0007\u0010°\u0001\u001a\u00020'H\u0016J\u0013\u0010±\u0001\u001a\u00030²\u00012\u0007\u0010«\u0001\u001a\u00020'H\u0016J\u0019\u0010³\u0001\u001a\u0004\u0018\u00010s2\u0006\u0010r\u001a\u00020sH\u0016¢\u0006\u0003\u0010´\u0001J\u001a\u0010µ\u0001\u001a\u0004\u0018\u00010s2\u0007\u0010¶\u0001\u001a\u00020)H\u0016¢\u0006\u0003\u0010·\u0001J\u0013\u0010¸\u0001\u001a\u00030¹\u00012\u0007\u0010\u0095\u0001\u001a\u00020'H\u0016J\u001c\u0010º\u0001\u001a\u00030»\u00012\u0007\u0010\u0095\u0001\u001a\u00020'2\u0007\u0010\u0080\u0001\u001a\u00020)H\u0016J\u0012\u0010¼\u0001\u001a\u00030½\u00012\u0006\u0010Y\u001a\u00020ZH\u0016J\u0019\u0010¾\u0001\u001a\u0004\u0018\u00010)2\u0006\u0010]\u001a\u00020@H\u0016¢\u0006\u0003\u0010¿\u0001J\u0012\u0010\u00c0\u0001\u001a\u00030\u00c1\u00012\u0006\u0010Y\u001a\u00020ZH\u0016J\u0012\u0010\u00c0\u0001\u001a\u00030\u00c1\u00012\u0006\u0010e\u001a\u00020\H\u0016J@\u0010\u00c2\u0001\u001a	\u0012\u0004\u0012\u00020_0\u009c\u00012\u0007\u0010\u009d\u0001\u001a\u00020)2\u0007\u0010\u009e\u0001\u001a\u00020)2\u0016\u0010\u009f\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030¡\u00010 \u0001"\u00030¡\u0001H\u0016¢\u0006\u0003\u0010¢\u0001J$\u0010\u00c3\u0001\u001a	\u0012\u0004\u0012\u00020\0\u00c4\u00012\u0007\u0010\u008c\u0001\u001a\u00020Z2	\u0010\u00c5\u0001\u001a\u0004\u0018\u00010\H\u0016J\u001a\u0010\u00c6\u0001\u001a\u00030\u00c7\u00012\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\H\u0016J\u0013\u0010\u00c8\u0001\u001a\u00030\u00c9\u00012\u0007\u0010\u0095\u0001\u001a\u00020'H\u0016J\u0011\u0010\u00ca\u0001\u001a\u00020T2\u0006\u0010Y\u001a\u00020ZH\u0016J\u001b\u0010\u00cb\u0001\u001a\u00020T2\u0007\u0010\u0095\u0001\u001a\u00020'2\u0007\u0010\u0096\u0001\u001a\u00020'H\u0016J\u0012\u0010\u00cc\u0001\u001a\u00020T2\u0007\u0010\u0095\u0001\u001a\u00020'H\u0016J\u0012\u0010\u00cd\u0001\u001a\u00020T2\u0007\u0010\u008f\u0001\u001a\u00020'H\u0016J\u0013\u0010\u00ce\u0001\u001a\u00020T2\b\u0010\u00cf\u0001\u001a\u00030\u00d0\u0001H\u0016J\u0012\u0010\u00d1\u0001\u001a\u00020T2\u0007\u0010\u008f\u0001\u001a\u00020'H\u0016J\u0012\u0010\u00d2\u0001\u001a\u00020T2\u0007\u0010\u008f\u0001\u001a\u00020'H\u0016J	\u0010\u00d3\u0001\u001a\u00020TH\u0016J\u0012\u0010\u00d4\u0001\u001a\u00020s2\u0007\u0010\u00d5\u0001\u001a\u00020)H\u0016J\u0012\u0010\u00d6\u0001\u001a\u00020k2\u0007\u0010\u008f\u0001\u001a\u00020'H\u0016J\u001f\u0010\u00d7\u0001\u001a\u0010\u0012\u0004\u0012\u00020\\u0012\u0005\u0012\u00030\u008b\u00010\u00d8\u00012\u0006\u0010[\u001a\u00020\H\u0002J	\u0010\u00d9\u0001\u001a\u00020TH\u0002J\u0013\u0010\u00da\u0001\u001a\u00020s2\b\u0010\u00db\u0001\u001a\u00030\u00d0\u0001H\u0002J\u0013\u0010\u0092\u0001\u001a\u00020v2\b\u0010\u00dc\u0001\u001a\u00030\u00dd\u0001H\u0002J.\u0010\u00de\u0001\u001a\u00020T2\u0007\u0010\u008c\u0001\u001a\u00020Z2\u0006\u0010l\u001a\u00020)2	\u0010\u00df\u0001\u001a\u0004\u0018\u00010\2\u0007\u0010\u00e0\u0001\u001a\u00020)H\u0002J.\u0010\u00e1\u0001\u001a\u00020T2\u0007\u0010\u008c\u0001\u001a\u00020Z2\u0006\u0010l\u001a\u00020)2	\u0010\u00df\u0001\u001a\u0004\u0018\u00010\2\u0007\u0010\u00e0\u0001\u001a\u00020)H\u0002J,\u0010h\u001a\u00020T2\b\u0010\u00dc\u0001\u001a\u00030\u00dd\u00012\u0018\u0010i\u001a\u0014\u0012\u0004\u0012\u00020k\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020T0jH\u0002J\u0013\u0010\u00e2\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0089\u0001\u001a\u00020\H\u0002J	\u0010\u00e3\u0001\u001a\u00020TH\u0002J	\u0010\u00e4\u0001\u001a\u00020TH\u0002J\u0015\u0010\u00e5\u0001\u001a\u0004\u0018\u00010Z2\b\u0010\u00e6\u0001\u001a\u00030\u00e7\u0001H\u0002J\u0014\u0010\u00e8\u0001\u001a\u0004\u0018\u00010\2\u0007\u0010\u00e9\u0001\u001a\u00020'H\u0002J\u0019\u0010\u00ea\u0001\u001a
                                                    2*\u0004\u0018\u000104042\u0006\u0010l\u001a\u00020)H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u001c\u001a\u00020	8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010"\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R \u0010%\u001a\u0014\u0012\u0004\u0012\u00020'\u0012
                                                   \u0012\b\u0012\u0004\u0012\u00020)0(0&X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u0010*\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020+0&X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0013\u0010,\u001a\u00070-¢\u0006\u0002\b.X\u0082\u0004¢\u0006\u0002
                                                   \u0000R!\u0010/\u001a\u0015\u0012\f\u0012
                                                    2*\u0004\u0018\u0001010100¢\u0006\u0002\b.X\u0082\u0004¢\u0006\u0002
                                                   \u0000R!\u00103\u001a\u0015\u0012\f\u0012
                                                    2*\u0004\u0018\u0001040400¢\u0006\u0002\b.X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0013\u00105\u001a\u000706¢\u0006\u0002\b.X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u00109\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020+0&X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u0010:\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020+0&X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u0010;\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020+0&X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u0010<\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020'0&X\u0082\u0004¢\u0006\u0002
                                                   \u0000R \u0010=\u001a\u0014\u0012\u0004\u0012\u00020)\u0012
                                                   \u0012\b\u0012\u0004\u0012\u00020'0(0&X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001c\u0010>\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0006\u0012\u0004\u0018\u00010)0?X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010A\u001a\u00020BX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001b\u0010C\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f
                                                   \u0004\bG\u0010H\u001a\u0004\bE\u0010FR-\u0010I\u001a!\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020' 2*
                                                   \u0012\u0004\u0012\u00020'\u0018\u00010J0J00¢\u0006\u0002\b.X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010K\u001a\u000208X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001b\u0010L\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f
                                                   \u0004\bP\u0010H\u001a\u0004\bN\u0010OR2\u0010Q\u001a&\u0012\f\u0012
                                                    2*\u0004\u0018\u00010'0' 2*\u0012\u0012\f\u0012
                                                    2*\u0004\u0018\u00010'0'\u0018\u00010R0JX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u00ec\u0001""" }, d2 = { "Lru/elementcraft/clans/controller/ActualClanController;", "Lru/elementcraft/clans/controller/ClanController;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "economy", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lnet/milkbowl/vault/economy/Economy;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/Configuration;", "messagesProvider", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "server", "Lorg/bukkit/Server;", "clanChestViewMenu", "Lru/elementcraft/clans/model/menu/impl/ClanChestViewMenu;", "logger", "Lorg/slf4j/Logger;", "menusProvider", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "textInputService", "Lru/elementcraft/clans/controller/TextInputService;", "loggingService", "Lru/elementcraft/clans/controller/LoggingService;", "clanWarController", "Lru/elementcraft/clans/controller/ClanWarController;", "<init>", "(Lru/elementcraft/clans/controller/DataService;Ljakarta/inject/Provider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/Server;Lru/elementcraft/clans/model/menu/impl/ClanChestViewMenu;Lorg/slf4j/Logger;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/clans/controller/TextInputService;Lru/elementcraft/clans/controller/LoggingService;Lru/elementcraft/clans/controller/ClanWarController;)V", "config", "getConfig", "()Lru/elementcraft/clans/configuration/Configuration;", "messages", "getMessages", "()Lru/elementcraft/clans/configuration/MessagesConfiguration;", "menus", "getMenus", "()Lru/elementcraft/clans/configuration/MenusConfiguration;", "activeInvites", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/UUID;", "", "", "invitesUnlockDates", "Ljava/time/Instant;", "miniMessageWithDecorationsOnly", "Lnet/kyori/adventure/text/minimessage/MiniMessage;", "Lorg/jetbrains/annotations/NotNull;", "loadedChests", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/ints/Int2ObjectMap;", "Lorg/bukkit/inventory/Inventory;", "kotlin.jvm.PlatformType", "loadedChestsLocks", "Ljava/util/concurrent/locks/Lock;", "clanRatingTop", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/ints/IntList;", "clanRatingTopLock", "", "clanChatUnlockDates", "broadcastUnlockDates", "recallUnlockDates", "activeRecalls", "activeRecallsUsages", "cachedFactionLeaderClansId", "Ljava/util/HashMap;", "Lru/elementcraft/clans/model/Faction;", "clanNamePattern", "Lkotlin/text/Regex;", "clanNamePatternSupportedChars", "", "getClanNamePatternSupportedChars", "()[C", "clanNamePatternSupportedChars$delegate", "Lkotlin/Lazy;", "friendlyFireProtectedClans", "", "friendlyFireProtectedClansLock", "duelsApi", "Lme/realized/duels/api/Duels;", "getDuelsApi", "()Lme/realized/duels/api/Duels;", "duelsApi$delegate", "clanChatSpies", "", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "createClan", "Lru/elementcraft/clans/model/result/ClanCreateResult;", "caller", "Lorg/bukkit/entity/Player;", "rawName", "", "faction", "createRandomClan", "Lru/elementcraft/clans/model/ClanDataSnapshot;", "invite", "Lru/elementcraft/clans/model/result/InvitationSendResult;", "target", "acceptInvitation", "Lru/elementcraft/clans/model/result/InvitationAcceptResult;", "clanName", "rejectInvitation", "Lru/elementcraft/clans/model/result/InvitationRejectResult;", "forEachOnlineMember", "action", "Lkotlin/Function2;", "Lru/elementcraft/clans/model/entity/PlayerData;", "clanId", "sendClanChatMessage", "sender", "content", "changeFaction", "setExperience", "experience", "", "getClanLevel", "getClanBankLimit", "", "(D)Ljava/lang/Long;", "getClanChestSlots", "(D)Ljava/lang/Integer;", "isClanFeatureAccessible", "", "feature", "Lru/elementcraft/clans/model/ClanFeature;", "depositToClanBank", "Lru/elementcraft/clans/model/result/ClanBankDepositResult;", "amount", "withdrawFromClanBank", "Lru/elementcraft/clans/model/result/ClanBankWithdrawResult;", "setClanHome", "teleportToClanHome", "Lme/lucko/helper/promise/Promise;", "toggleFriendlyFire", "Lru/elementcraft/clans/model/result/ToggleFriendlyFireResult;", "broadcastClanMessage", "text", "fetchBroadcastMessageFor", "Lnet/kyori/adventure/text/Component;", "player", "openClanChest", "getPlayerDeathRating", "playerUuid", "getPlayerKillRating", "getPlayerTotalRating", "getClanTotalRating", "(I)Ljava/lang/Long;", "mute", "callerUuid", "targetUuid", "unmute", "Lru/elementcraft/commons/paper/LocalOfflinePlayer;", "getClanRatingTopPosition", "(I)Ljava/lang/Integer;", "getRatingTop", "", "skip", "limit", "parameters", "", "Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;", "(II[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Ljava/util/List;", "getClanInformation", "(Ljava/lang/String;[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Lru/elementcraft/clans/model/ClanDataSnapshot;", "(I[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Lru/elementcraft/clans/model/ClanDataSnapshot;", "getPlayerInformation", "Lru/elementcraft/clans/model/PlayerDataSnapshot;", "Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;", "(Ljava/util/UUID;[Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;)Lru/elementcraft/clans/model/PlayerDataSnapshot;", "setRole", "callerUUID", "role", "Lru/elementcraft/clans/model/MemberRole;", "kick", "Lru/elementcraft/clans/model/result/KickResult;", "targetUUID", "leaveClan", "Lru/elementcraft/clans/model/result/ClanLeaveResult;", "getExperienceUntilNextLevel", "(D)Ljava/lang/Double;", "getExperienceForLevel", "level", "(I)Ljava/lang/Double;", "buyLevel", "Lru/elementcraft/clans/model/result/BuyLevelResult;", "buyExpBoost", "Lru/elementcraft/clans/model/result/BuyExperienceBoostResult;", "toggleClanEffects", "Lru/elementcraft/clans/model/result/ToggleClanEffectsResult;", "getCachedFactionLeaderClanId", "(Lru/elementcraft/clans/model/Faction;)Ljava/lang/Integer;", "disbandClan", "Lru/elementcraft/clans/model/result/ClanDisbandResult;", "getClanTopByExperience", "inputUniqueClanName", "Ljava/util/concurrent/CompletableFuture;", "currentName", "renameClan", "Lru/elementcraft/clans/model/result/RenameClanResult;", "recall", "Lru/elementcraft/clans/model/result/RecallResult;", "recallAccept", "transfer", "toggleFactionLeaderPrefix", "handleDeath", "handlePlayerKill", "playerKill", "Lru/elementcraft/clans/model/PlayerKill;", "enableClanChatSpy", "disableClanChatSpy", "updateClanRatingTop", "getPassiveExpGainPerMinute", "boostCount", "getPlayerData", "decomposeToNameAndDisplayName", "Lkotlin/Pair;", "tickPassiveExperienceGain", "calculateKillCost", "kill", "clanData", "Lru/elementcraft/clans/model/entity/ClanData;", "openChestRead", "contentsJson", "slots", "openChestWrite", "formatBroadcastMessage", "updateFactionLeaders", "tickChests", "extractDamagerPlayer", "event", "Lorg/bukkit/event/entity/EntityDamageByEntityEvent;", "getName", "uuid", "getLoadedChestLock", "ChestData", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ActualClanController.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ActualClanController.kt
                        ru/elementcraft/clans/controller/ActualClanController
                        + 2 _Sequences.kt
                        kotlin/sequences/SequencesKt___SequencesKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 4 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 5 _Maps.kt
                        kotlin/collections/MapsKt___MapsKt
                        + 6 _Arrays.kt
                        kotlin/collections/ArraysKt___ArraysKt
                        + 7 Maps.kt
                        kotlin/collections/MapsKt__MapsKt
                        *L
                        1#1,1586:1
                        618#2:1587
                        127#2,2:1588
                        618#2:1590
                        183#2,2:1591
                        618#2:1593
                        183#2,2:1594
                        1317#2,2:1597
                        1317#2,2:1599
                        1317#2,2:1627
                        1317#2,2:1629
                        618#2:1635
                        1#3:1596
                        1782#4,4:1601
                        1863#4,2:1607
                        1557#4:1611
                        1628#4,3:1612
                        1755#4,3:1617
                        1557#4:1620
                        1628#4,3:1621
                        774#4:1624
                        865#4,2:1625
                        1557#4:1631
                        1628#4,3:1632
                        1863#4,2:1636
                        1279#4,2:1638
                        1293#4,4:1640
                        216#5,2:1605
                        216#5,2:1609
                        216#5,2:1651
                        12567#6,2:1615
                        503#7,7:1644
                        *S KotlinDebug
                        *F
                        + 1 ActualClanController.kt
                        ru/elementcraft/clans/controller/ActualClanController
                        *L
                        506#1:1587
                        507#1:1588,2
                        515#1:1590
                        516#1:1591,2
                        524#1:1593
                        525#1:1594,2
                        1116#1:1597,2
                        1141#1:1599,2
                        467#1:1627,2
                        478#1:1629,2
                        1364#1:1635
                        1449#1:1601,4
                        1502#1:1607,2
                        128#1:1611
                        128#1:1612,3
                        191#1:1617,3
                        209#1:1620
                        209#1:1621,3
                        320#1:1624
                        320#1:1625,2
                        1156#1:1631
                        1156#1:1632,3
                        1408#1:1636,2
                        1516#1:1638,2
                        1516#1:1640,4
                        1493#1:1605,2
                        1541#1:1609,2
                        1521#1:1651,2
                        180#1:1615,2
                        1518#1:1644,7
                        *E
                        """ })
public final class ActualClanController implements ClanController
{
    @NotNull
    private final DataService dataService;
    @NotNull
    private final Provider<Economy> economy;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messagesProvider;
    @NotNull
    private final Server server;
    @NotNull
    private final ClanChestViewMenu clanChestViewMenu;
    @NotNull
    private final Logger logger;
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menusProvider;
    @NotNull
    private final TextInputService textInputService;
    @NotNull
    private final LoggingService loggingService;
    @NotNull
    private final ClanWarController clanWarController;
    @NotNull
    private final ConcurrentHashMap<UUID, Collection<Integer>> activeInvites;
    @NotNull
    private final ConcurrentHashMap<UUID, Instant> invitesUnlockDates;
    @NotNull
    private final MiniMessage miniMessageWithDecorationsOnly;
    @NotNull
    private final Int2ObjectMap<Inventory> loadedChests;
    @NotNull
    private final Int2ObjectMap<Lock> loadedChestsLocks;
    @NotNull
    private final IntList clanRatingTop;
    @NotNull
    private final Object clanRatingTopLock;
    @NotNull
    private final ConcurrentHashMap<UUID, Instant> clanChatUnlockDates;
    @NotNull
    private final ConcurrentHashMap<UUID, Instant> broadcastUnlockDates;
    @NotNull
    private final ConcurrentHashMap<Integer, Instant> recallUnlockDates;
    @NotNull
    private final ConcurrentHashMap<Integer, UUID> activeRecalls;
    @NotNull
    private final ConcurrentHashMap<Integer, Collection<UUID>> activeRecallsUsages;
    @NotNull
    private final HashMap<Faction, Integer> cachedFactionLeaderClansId;
    @NotNull
    private final Regex clanNamePattern;
    @NotNull
    private final Lazy clanNamePatternSupportedChars$delegate;
    @NotNull
    private final Int2ObjectMap<Set<UUID>> friendlyFireProtectedClans;
    @NotNull
    private final Object friendlyFireProtectedClansLock;
    @NotNull
    private final Lazy duelsApi$delegate;
    private final Set<UUID> clanChatSpies;
    
    @Inject
    public ActualClanController(@NotNull final DataService dataService, @NotNull final Provider<Economy> economy, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ConfigurationProvider<MessagesConfiguration> messagesProvider, @NotNull final Server server, @NotNull final ClanChestViewMenu clanChestViewMenu, @NotNull final Logger logger, @NotNull final ConfigurationProvider<MenusConfiguration> menusProvider, @NotNull final TextInputService textInputService, @NotNull final LoggingService loggingService, @NotNull final ClanWarController clanWarController) {
        Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
        Intrinsics.checkNotNullParameter((Object)economy, "economy");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)messagesProvider, "messagesProvider");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)clanChestViewMenu, "clanChestViewMenu");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        Intrinsics.checkNotNullParameter((Object)menusProvider, "menusProvider");
        Intrinsics.checkNotNullParameter((Object)textInputService, "textInputService");
        Intrinsics.checkNotNullParameter((Object)loggingService, "loggingService");
        Intrinsics.checkNotNullParameter((Object)clanWarController, "clanWarController");
        this.dataService = dataService;
        this.economy = economy;
        this.configurationProvider = configurationProvider;
        this.messagesProvider = messagesProvider;
        this.server = server;
        this.clanChestViewMenu = clanChestViewMenu;
        this.logger = logger;
        this.menusProvider = menusProvider;
        this.textInputService = textInputService;
        this.loggingService = loggingService;
        this.clanWarController = clanWarController;
        this.activeInvites = new ConcurrentHashMap<UUID, Collection<Integer>>();
        this.invitesUnlockDates = new ConcurrentHashMap<UUID, Instant>();
        final MiniMessage build = MiniMessage.builder().tags(TagResolver.resolver(new TagResolver[] { StandardTags.decorations(), StandardTags.color() })).build();
        Intrinsics.checkNotNullExpressionValue((Object)build, "build(...)");
        this.miniMessageWithDecorationsOnly = build;
        final Int2ObjectMap synchronize = FastMap.synchronize(FastMap.newInt2ObjectMap());
        Intrinsics.checkNotNullExpressionValue((Object)synchronize, "synchronize(...)");
        this.loadedChests = (Int2ObjectMap<Inventory>)synchronize;
        final Int2ObjectMap synchronize2 = FastMap.synchronize(FastMap.newInt2ObjectMap());
        Intrinsics.checkNotNullExpressionValue((Object)synchronize2, "synchronize(...)");
        this.loadedChestsLocks = (Int2ObjectMap<Lock>)synchronize2;
        final List build2 = FastList.ints.builder().threadsafe().build();
        Intrinsics.checkNotNullExpressionValue((Object)build2, "build(...)");
        this.clanRatingTop = (IntList)build2;
        this.clanRatingTopLock = new Object();
        this.clanChatUnlockDates = new ConcurrentHashMap<UUID, Instant>();
        this.broadcastUnlockDates = new ConcurrentHashMap<UUID, Instant>();
        this.recallUnlockDates = new ConcurrentHashMap<Integer, Instant>();
        this.activeRecalls = new ConcurrentHashMap<Integer, UUID>();
        this.activeRecallsUsages = new ConcurrentHashMap<Integer, Collection<UUID>>();
        this.cachedFactionLeaderClansId = new HashMap<Faction, Integer>(Faction.getEntries().size(), 0.25f);
        this.clanNamePattern = new Regex("^[a-zA-Z\u0430-\u044f\u0410-\u042f0-9-_&]+$");
        this.clanNamePatternSupportedChars$delegate = LazyKt.lazy(ActualClanController::clanNamePatternSupportedChars_delegate$lambda$0);
        final Int2ObjectMap int2ObjectMap = FastMap.newInt2ObjectMap();
        Intrinsics.checkNotNullExpressionValue((Object)int2ObjectMap, "newInt2ObjectMap(...)");
        this.friendlyFireProtectedClans = (Int2ObjectMap<Set<UUID>>)int2ObjectMap;
        this.friendlyFireProtectedClansLock = new Object();
        this.duelsApi$delegate = LazyKt.lazy(ActualClanController::duelsApi_delegate$lambda$1);
        this.clanChatSpies = Sets.newConcurrentHashSet();
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    private final MessagesConfiguration getMessages() {
        return (MessagesConfiguration)this.messagesProvider.get();
    }
    
    private final MenusConfiguration getMenus() {
        return (MenusConfiguration)this.menusProvider.get();
    }
    
    private final char[] getClanNamePatternSupportedChars() {
        return (char[])this.clanNamePatternSupportedChars$delegate.getValue();
    }
    
    private final Duels getDuelsApi() {
        return (Duels)this.duelsApi$delegate.getValue();
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
        this.logger.info("Loading friendly fire protected clans data");
        this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ?>)ActualClanController::setup$lambda$9);
        this.logger.info("Now " + this.friendlyFireProtectedClans.size() + " clans protected from friendly fire");
        Events.subscribe((Class)PlayerJoinEvent.class, EventPriority.LOWEST).handler(ActualClanController::setup$lambda$14).bindWith(consumer);
        Events.subscribe((Class)PlayerQuitEvent.class).handler(ActualClanController::setup$lambda$16).bindWith(consumer);
        Events.subscribe((Class)PlayerJoinClanEvent.class).handler(ActualClanController::setup$lambda$19).bindWith(consumer);
        Events.subscribe((Class)PlayerQuitClanEvent.class).handler(ActualClanController::setup$lambda$22).bindWith(consumer);
        Events.subscribe((Class)EntityDamageByEntityEvent.class, EventPriority.HIGH).handler(ActualClanController::setup$lambda$27).bindWith(consumer);
        Events.subscribe((Class)ClanToggleFriendlyFireEvent.class).handler(ActualClanController::setup$lambda$34).bindWith(consumer);
        Events.subscribe((Class)CometDestroyEvent.class).handler(ActualClanController::setup$lambda$40).bindWith(consumer);
        Schedulers.builder().async().every(ExtensionsKt.toTicks(this.getConfig().getClanChestSaveRate())).run(ActualClanController::setup$lambda$41).bindWith(consumer);
        Schedulers.builder().async().every(ExtensionsKt.toTicks(this.getConfig().getClanRatingTopUpdateRate())).run(ActualClanController::setup$lambda$42).bindWith(consumer);
        final TaskBuilder.ThreadContextual async = Schedulers.builder().async();
        final Duration.Companion companion = Duration.Companion;
        async.every(ExtensionsKt.toTicks-LRDsOJo(DurationKt.toDuration(10, DurationUnit.SECONDS))).run(ActualClanController::setup$lambda$43).bindWith(consumer);
        final TaskBuilder.ThreadContextual async2 = Schedulers.builder().async();
        Intrinsics.checkNotNullExpressionValue((Object)async2, "async(...)");
        ExtensionsKt.every(async2, this.getConfig().getPassiveExpTickRate()).run(ActualClanController::setup$lambda$44).bindWith(consumer);
    }
    
    @NotNull
    @Override
    public ClanCreateResult createClan(@NotNull final Player caller, @NotNull final String rawName, @NotNull final Faction faction) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        Intrinsics.checkNotNullParameter((Object)rawName, "rawName");
        Intrinsics.checkNotNullParameter((Object)faction, "faction");
        ExtensionsKt.asyncOnly();
        final Ref.ObjectRef clanId = new Ref.ObjectRef();
        final Ref.ObjectRef name = new Ref.ObjectRef();
        final Ref.ObjectRef displayName = new Ref.ObjectRef();
        final Pair it = this.decomposeToNameAndDisplayName(rawName);
        final int n = 0;
        name.element = it.getFirst();
        displayName.element = it.getSecond();
        this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::createClan$lambda$46);
        Events.call((Event)new PlayerToggleClanEffectsEvent(caller, true));
        final Object element = clanId.element;
        Intrinsics.checkNotNull(element);
        Events.call((Event)new PlayerJoinClanEvent(caller, ((Number)element).intValue()));
        final LoggingService loggingService = this.loggingService;
        final Instant now = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
        final String name2 = caller.getName();
        Intrinsics.checkNotNullExpressionValue((Object)name2, "getName(...)");
        loggingService.log(new LoggingService.ClanCreateOperation(now, name2, (String)name.element));
        return new ClanCreateResult((Component)displayName.element);
    }
    
    @NotNull
    @Override
    public ClanDataSnapshot createRandomClan() {
        ExtensionsKt.asyncOnly();
        final RandomStringGenerator.Builder builder = new RandomStringGenerator.Builder();
        final char[] clanNamePatternSupportedChars = this.getClanNamePatternSupportedChars();
        final RandomStringGenerator generator = builder.selectFrom(Arrays.copyOf(clanNamePatternSupportedChars, clanNamePatternSupportedChars.length)).build();
        return this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ? extends ClanDataSnapshot>)ActualClanController::createRandomClan$lambda$49);
    }
    
    @NotNull
    @Override
    public InvitationSendResult invite(@NotNull final Player caller, @NotNull final Player target) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        ExtensionsKt.asyncOnly();
        if (Intrinsics.areEqual((Object)caller.getUniqueId(), (Object)target.getUniqueId())) {
            throw new CallerIsTargetHimselfException();
        }
        final Instant unlockDate = this.invitesUnlockDates.get(target.getUniqueId());
        if (unlockDate != null && unlockDate.isAfter(Instant.now())) {
            throw new InviteCooldownException(target, unlockDate);
        }
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends InvitationSendResult>)ActualClanController::invite$lambda$53);
    }
    
    @NotNull
    @Override
    public InvitationAcceptResult acceptInvitation(@NotNull final Player caller, @NotNull final String clanName) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        ExtensionsKt.asyncOnly();
        final InvitationAcceptResult result = this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ? extends InvitationAcceptResult>)ActualClanController::acceptInvitation$lambda$54);
        this.server.getPluginManager().callEvent((Event)new PlayerJoinClanEvent(caller, result.getJoinedClanId()));
        return result;
    }
    
    @NotNull
    @Override
    public InvitationRejectResult rejectInvitation(@NotNull final Player caller, @NotNull final String clanName) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        ExtensionsKt.asyncOnly();
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends InvitationRejectResult>)ActualClanController::rejectInvitation$lambda$58);
    }
    
    @Override
    public void forEachOnlineMember(@NotNull final String clanName, @NotNull final Function2<? super PlayerData, ? super Player, Unit> action) {
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        Intrinsics.checkNotNullParameter((Object)action, "action");
        ExtensionsKt.asyncOnly();
        this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ?>)ActualClanController::forEachOnlineMember$lambda$60);
    }
    
    @Override
    public void forEachOnlineMember(final int clanId, @NotNull final Function2<? super PlayerData, ? super Player, Unit> action) {
        Intrinsics.checkNotNullParameter((Object)action, "action");
        ExtensionsKt.asyncOnly();
        this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ?>)ActualClanController::forEachOnlineMember$lambda$62);
    }
    
    @Override
    public void sendClanChatMessage(@NotNull final Player sender, @NotNull final String content) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        Intrinsics.checkNotNullParameter((Object)content, "content");
        ExtensionsKt.asyncOnly();
        final UUID uniqueId = sender.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final UUID senderUuid = uniqueId;
        this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ?>)ActualClanController::sendClanChatMessage$lambda$68);
    }
    
    @Override
    public void changeFaction(@NotNull final String clanName, @NotNull final Faction faction) {
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        Intrinsics.checkNotNullParameter((Object)faction, "faction");
        ExtensionsKt.asyncOnly();
        this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::changeFaction$lambda$69);
    }
    
    @Override
    public void setExperience(@NotNull final String clanName, final double experience) {
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        ExtensionsKt.asyncOnly();
        this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::setExperience$lambda$70);
    }
    
    @Override
    public int getClanLevel(final double experience) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   ru/elementcraft/clans/controller/ActualClanController.getConfig:()Lru/elementcraft/clans/configuration/Configuration;
        //     4: invokevirtual   ru/elementcraft/clans/configuration/Configuration.getClanLevelExperience:()Ljava/util/Map;
        //     7: invokestatic    kotlin/collections/MapsKt.asSequence:(Ljava/util/Map;)Lkotlin/sequences/Sequence;
        //    10: astore_3       
        //    11: nop            
        //    12: iconst_0       
        //    13: istore          $i$f$sortedByDescending
        //    15: aload_3         /* $this$sortedByDescending$iv */
        //    16: new             Lru/elementcraft/clans/controller/ActualClanController$getClanLevel$$inlined$sortedByDescending$1;
        //    19: dup            
        //    20: invokespecial   ru/elementcraft/clans/controller/ActualClanController$getClanLevel$$inlined$sortedByDescending$1.<init>:()V
        //    23: checkcast       Ljava/util/Comparator;
        //    26: invokestatic    kotlin/sequences/SequencesKt.sortedWith:(Lkotlin/sequences/Sequence;Ljava/util/Comparator;)Lkotlin/sequences/Sequence;
        //    29: astore_3        /* $this$sortedByDescending$iv */
        //    30: nop            
        //    31: iconst_0       
        //    32: istore          $i$f$first
        //    34: aload_3         /* $this$first$iv */
        //    35: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    40: astore          5
        //    42: aload           5
        //    44: invokeinterface java/util/Iterator.hasNext:()Z
        //    49: ifeq            103
        //    52: aload           5
        //    54: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    59: astore          element$iv
        //    61: aload           element$iv
        //    63: checkcast       Ljava/util/Map$Entry;
        //    66: astore          it
        //    68: iconst_0       
        //    69: istore          $i$a$-first-ActualClanController$getClanLevel$2
        //    71: dload_1         /* experience */
        //    72: aload           it
        //    74: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //    79: checkcast       Ljava/lang/Number;
        //    82: invokevirtual   java/lang/Number.intValue:()I
        //    85: i2d            
        //    86: dcmpl          
        //    87: iflt            94
        //    90: iconst_1       
        //    91: goto            95
        //    94: iconst_0       
        //    95: ifeq            42
        //    98: aload           element$iv
        //   100: goto            114
        //   103: new             Ljava/util/NoSuchElementException;
        //   106: dup            
        //   107: ldc_w           "Sequence contains no element matching the predicate."
        //   110: invokespecial   java/util/NoSuchElementException.<init>:(Ljava/lang/String;)V
        //   113: athrow         
        //   114: checkcast       Ljava/util/Map$Entry;
        //   117: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   122: checkcast       Ljava/lang/Number;
        //   125: invokevirtual   java/lang/Number.intValue:()I
        //   128: ireturn        
        //    MethodParameters:
        //  Name        Flags  
        //  ----------  -----
        //  experience  
        //    StackMapTable: 00 05 FE 00 2A 07 04 8E 01 07 04 94 FE 00 33 07 00 04 07 00 F9 01 40 01 F8 00 07 FF 00 0A 00 08 07 00 02 03 07 04 8E 01 07 04 94 07 00 04 07 00 F9 01 00 01 07 00 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    @Override
    public Long getClanBankLimit(final double experience) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dload_1         /* experience */
        //     2: invokevirtual   ru/elementcraft/clans/controller/ActualClanController.getClanLevel:(D)I
        //     5: istore_3        /* level */
        //     6: invokestatic    ru/elementcraft/clans/model/ClanFeature.getEntries:()Lkotlin/enums/EnumEntries;
        //     9: checkcast       Ljava/lang/Iterable;
        //    12: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //    15: astore          5
        //    17: nop            
        //    18: iconst_0       
        //    19: istore          $i$f$sortedByDescending
        //    21: aload           $this$sortedByDescending$iv
        //    23: new             Lru/elementcraft/clans/controller/ActualClanController$getClanBankLimit$$inlined$sortedByDescending$1;
        //    26: dup            
        //    27: invokespecial   ru/elementcraft/clans/controller/ActualClanController$getClanBankLimit$$inlined$sortedByDescending$1.<init>:()V
        //    30: checkcast       Ljava/util/Comparator;
        //    33: invokestatic    kotlin/sequences/SequencesKt.sortedWith:(Lkotlin/sequences/Sequence;Ljava/util/Comparator;)Lkotlin/sequences/Sequence;
        //    36: astore          null
        //    38: nop            
        //    39: iconst_0       
        //    40: istore          $i$f$firstOrNull
        //    42: aload           $this$firstOrNull$iv
        //    44: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    49: astore          7
        //    51: aload           7
        //    53: invokeinterface java/util/Iterator.hasNext:()Z
        //    58: ifeq            94
        //    61: aload           7
        //    63: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    68: astore          element$iv
        //    70: aload           element$iv
        //    72: checkcast       Lru/elementcraft/clans/model/ClanFeature;
        //    75: astore          it
        //    77: iconst_0       
        //    78: istore          $i$a$-firstOrNull-ActualClanController$getClanBankLimit$2
        //    80: aload           it
        //    82: iload_3         /* level */
        //    83: invokevirtual   ru/elementcraft/clans/model/ClanFeature.isApplicable:(I)Z
        //    86: ifeq            51
        //    89: aload           element$iv
        //    91: goto            95
        //    94: aconst_null    
        //    95: checkcast       Lru/elementcraft/clans/model/ClanFeature;
        //    98: astore          4
        //   100: aload           4
        //   102: ifnull          113
        //   105: aload           4
        //   107: invokevirtual   ru/elementcraft/clans/model/ClanFeature.getUnlocksBank:()Ljava/lang/Long;
        //   110: goto            114
        //   113: aconst_null    
        //   114: areturn        
        //    MethodParameters:
        //  Name        Flags  
        //  ----------  -----
        //  experience  
        //    StackMapTable: 00 05 FF 00 33 00 07 07 00 02 03 01 00 07 04 8E 01 07 04 94 00 00 2A 40 07 00 04 FF 00 11 00 07 07 00 02 03 01 07 04 B1 07 04 8E 01 07 04 94 00 00 40 07 04 C6
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    @Override
    public Integer getClanChestSlots(final double experience) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dload_1         /* experience */
        //     2: invokevirtual   ru/elementcraft/clans/controller/ActualClanController.getClanLevel:(D)I
        //     5: istore_3        /* level */
        //     6: invokestatic    ru/elementcraft/clans/model/ClanFeature.getEntries:()Lkotlin/enums/EnumEntries;
        //     9: checkcast       Ljava/lang/Iterable;
        //    12: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //    15: astore          5
        //    17: nop            
        //    18: iconst_0       
        //    19: istore          $i$f$sortedByDescending
        //    21: aload           $this$sortedByDescending$iv
        //    23: new             Lru/elementcraft/clans/controller/ActualClanController$getClanChestSlots$$inlined$sortedByDescending$1;
        //    26: dup            
        //    27: invokespecial   ru/elementcraft/clans/controller/ActualClanController$getClanChestSlots$$inlined$sortedByDescending$1.<init>:()V
        //    30: checkcast       Ljava/util/Comparator;
        //    33: invokestatic    kotlin/sequences/SequencesKt.sortedWith:(Lkotlin/sequences/Sequence;Ljava/util/Comparator;)Lkotlin/sequences/Sequence;
        //    36: astore          null
        //    38: nop            
        //    39: iconst_0       
        //    40: istore          $i$f$firstOrNull
        //    42: aload           $this$firstOrNull$iv
        //    44: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    49: astore          7
        //    51: aload           7
        //    53: invokeinterface java/util/Iterator.hasNext:()Z
        //    58: ifeq            94
        //    61: aload           7
        //    63: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    68: astore          element$iv
        //    70: aload           element$iv
        //    72: checkcast       Lru/elementcraft/clans/model/ClanFeature;
        //    75: astore          it
        //    77: iconst_0       
        //    78: istore          $i$a$-firstOrNull-ActualClanController$getClanChestSlots$2
        //    80: aload           it
        //    82: iload_3         /* level */
        //    83: invokevirtual   ru/elementcraft/clans/model/ClanFeature.isApplicable:(I)Z
        //    86: ifeq            51
        //    89: aload           element$iv
        //    91: goto            95
        //    94: aconst_null    
        //    95: checkcast       Lru/elementcraft/clans/model/ClanFeature;
        //    98: astore          4
        //   100: aload           4
        //   102: ifnull          113
        //   105: aload           4
        //   107: invokevirtual   ru/elementcraft/clans/model/ClanFeature.getUnlocksChest:()Ljava/lang/Integer;
        //   110: goto            114
        //   113: aconst_null    
        //   114: areturn        
        //    MethodParameters:
        //  Name        Flags  
        //  ----------  -----
        //  experience  
        //    StackMapTable: 00 05 FF 00 33 00 07 07 00 02 03 01 00 07 04 8E 01 07 04 94 00 00 2A 40 07 00 04 FF 00 11 00 07 07 00 02 03 01 07 04 B1 07 04 8E 01 07 04 94 00 00 40 07 04 D2
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean isClanFeatureAccessible(final double experience, @NotNull final ClanFeature feature) {
        Intrinsics.checkNotNullParameter((Object)feature, "feature");
        return feature.isApplicable(this.getClanLevel(experience));
    }
    
    @NotNull
    @Override
    public ClanBankDepositResult depositToClanBank(@NotNull final Player caller, final long amount) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        ExtensionsKt.asyncOnly();
        final ClanBankDepositResult result = this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ? extends ClanBankDepositResult>)ActualClanController::depositToClanBank$lambda$77);
        final LoggingService loggingService = this.loggingService;
        final Instant now = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
        final String name = caller.getName();
        Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
        loggingService.log(new LoggingService.BankDepositOperation(now, name, result.getClanName(), amount));
        return result;
    }
    
    @NotNull
    @Override
    public ClanBankWithdrawResult withdrawFromClanBank(@NotNull final Player caller, final long amount) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        ExtensionsKt.asyncOnly();
        return this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ? extends ClanBankWithdrawResult>)ActualClanController::withdrawFromClanBank$lambda$78);
    }
    
    @Override
    public void setClanHome(@NotNull final Player caller) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        ExtensionsKt.asyncOnly();
        final Location clone = caller.getLocation().clone();
        Intrinsics.checkNotNullExpressionValue((Object)clone, "clone(...)");
        final Location location = clone;
        if (this.getConfig().getClanHomeForbiddenWorlds().contains(location.getWorld().getName())) {
            throw new ClanHomeForbiddenInThisWorldException();
        }
        this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::setClanHome$lambda$79);
    }
    
    @NotNull
    @Override
    public Promise<Boolean> teleportToClanHome(@NotNull final Player caller) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        ExtensionsKt.asyncOnly();
        if (this.clanWarController.isWarMember(caller)) {
            throw new CallerIsWarMemberException();
        }
        return (Promise<Boolean>)this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends Promise>)ActualClanController::teleportToClanHome$lambda$83);
    }
    
    @NotNull
    @Override
    public ToggleFriendlyFireResult toggleFriendlyFire(@NotNull final Player caller) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        ExtensionsKt.asyncOnly();
        final ToggleFriendlyFireResult result = this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ? extends ToggleFriendlyFireResult>)ActualClanController::toggleFriendlyFire$lambda$84);
        Events.call((Event)new ClanToggleFriendlyFireEvent(result.getClanId(), result.getNewState()));
        return result;
    }
    
    @Override
    public void broadcastClanMessage(@NotNull final Player caller, @NotNull final String text) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        Intrinsics.checkNotNullParameter((Object)text, "text");
        ExtensionsKt.asyncOnly();
        final UUID uniqueId = caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final UUID playerUuid = uniqueId;
        this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::broadcastClanMessage$lambda$86);
    }
    
    @Nullable
    @Override
    public Component fetchBroadcastMessageFor(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends Component>)ActualClanController::fetchBroadcastMessageFor$lambda$88);
    }
    
    @Override
    public void openClanChest(@NotNull final Player player) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        ExtensionsKt.asyncOnly();
        if (!player.hasPermission("elementclans.chest")) {
            return;
        }
        final ChestData result = this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ChestData>)ActualClanController::openClanChest$lambda$89);
        if (result.getWriteAccess()) {
            this.openChestWrite(player, result.getClanId(), result.getContentsJson(), result.getSlots());
        }
        else {
            this.openChestRead(player, result.getClanId(), result.getContentsJson(), result.getSlots());
        }
    }
    
    @Override
    public double getPlayerDeathRating(@NotNull final UUID playerUuid) {
        Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
        ExtensionsKt.asyncOnly();
        final double deaths = this.dataService.getDeaths(playerUuid).size();
        final int daysJoinedServer = this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends Number>)ActualClanController::getPlayerDeathRating$lambda$90).intValue();
        final Double value = deaths / daysJoinedServer;
        final double it = value.doubleValue();
        final int n = 0;
        final Double n2 = Double.isNaN(it) ? null : value;
        return (n2 != null) ? n2 : 1.0;
    }
    
    @Override
    public double getPlayerKillRating(@NotNull final UUID playerUuid) {
        Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
        ExtensionsKt.asyncOnly();
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends Number>)ActualClanController::getPlayerKillRating$lambda$92).doubleValue();
    }
    
    @Override
    public long getPlayerTotalRating(@NotNull final UUID playerUuid) {
        Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
        ExtensionsKt.asyncOnly();
        final Double value = this.getPlayerKillRating(playerUuid) / RangesKt.coerceAtLeast(this.getPlayerDeathRating(playerUuid), 1.0);
        final double it = value.doubleValue();
        final int n = 0;
        final Double n2 = Double.isNaN(it) ? null : value;
        return RangesKt.coerceAtLeast(MathKt.roundToLong((n2 != null) ? ((double)n2) : 0.0), 0L);
    }
    
    @Nullable
    @Override
    public Long getClanTotalRating(final int clanId) {
        ExtensionsKt.asyncOnly();
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends Long>)ActualClanController::getClanTotalRating$lambda$95);
    }
    
    @Override
    public void mute(@NotNull final UUID callerUuid, @NotNull final UUID targetUuid) {
        Intrinsics.checkNotNullParameter((Object)callerUuid, "callerUuid");
        Intrinsics.checkNotNullParameter((Object)targetUuid, "targetUuid");
        ExtensionsKt.asyncOnly();
        if (Intrinsics.areEqual((Object)callerUuid, (Object)targetUuid)) {
            throw new CallerIsTargetHimselfException();
        }
        this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::mute$lambda$96);
    }
    
    @Override
    public void unmute(@NotNull final Player caller, @NotNull final LocalOfflinePlayer target) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        ExtensionsKt.asyncOnly();
        if (Intrinsics.areEqual((Object)caller.getUniqueId(), (Object)target.getUniqueId())) {
            throw new CallerIsTargetHimselfException();
        }
        this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::unmute$lambda$97);
    }
    
    @Nullable
    @Override
    public Integer getClanRatingTopPosition(final int clanId) {
        final Integer value = this.clanRatingTop.indexOf(clanId);
        int it = value.intValue();
        final int n = 0;
        final Integer n2 = (it != -1) ? value : null;
        Integer value2;
        if (n2 != null) {
            it = n2.intValue();
            final int n3 = 0;
            value2 = it + 1;
        }
        else {
            value2 = null;
        }
        return value2;
    }
    
    @NotNull
    @Override
    public List<ClanDataSnapshot> getRatingTop(final int skip, final int limit, @NotNull final ClanDataSnapshot.Parameters... parameters) {
        Intrinsics.checkNotNullParameter((Object)parameters, "parameters");
        final int[] it = new int[limit];
        final int n = 0;
        this.clanRatingTop.getElements(skip, it, 0, limit);
        return SequencesKt.toList(SequencesKt.mapNotNull(ArraysKt.asSequence(it), ActualClanController::getRatingTop$lambda$101));
    }
    
    @NotNull
    @Override
    public ClanDataSnapshot getClanInformation(@NotNull final String clanName, @NotNull final ClanDataSnapshot.Parameters... parameters) {
        Intrinsics.checkNotNullParameter((Object)clanName, "clanName");
        Intrinsics.checkNotNullParameter((Object)parameters, "parameters");
        ExtensionsKt.asyncOnly();
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ClanDataSnapshot>)ActualClanController::getClanInformation$lambda$103);
    }
    
    @Nullable
    @Override
    public ClanDataSnapshot getClanInformation(final int clanId, @NotNull final ClanDataSnapshot.Parameters... parameters) {
        Intrinsics.checkNotNullParameter((Object)parameters, "parameters");
        ExtensionsKt.asyncOnly();
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ClanDataSnapshot>)ActualClanController::getClanInformation$lambda$105);
    }
    
    @NotNull
    @Override
    public PlayerDataSnapshot getPlayerInformation(@NotNull final UUID playerUuid, @NotNull final PlayerDataSnapshot.Parameters... parameters) {
        Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
        Intrinsics.checkNotNullParameter((Object)parameters, "parameters");
        ExtensionsKt.asyncOnly();
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends PlayerDataSnapshot>)ActualClanController::getPlayerInformation$lambda$106);
    }
    
    @Override
    public void setRole(@NotNull final UUID callerUUID, @NotNull final UUID targetUuid, @NotNull final MemberRole role) {
        Intrinsics.checkNotNullParameter((Object)callerUUID, "callerUUID");
        Intrinsics.checkNotNullParameter((Object)targetUuid, "targetUuid");
        Intrinsics.checkNotNullParameter((Object)role, "role");
        ExtensionsKt.asyncOnly();
        if (Intrinsics.areEqual((Object)callerUUID, (Object)targetUuid)) {
            throw new CallerIsTargetHimselfException();
        }
        final MemberPermission requiredPermission = switch (WhenMappings.$EnumSwitchMapping$0[role.ordinal()]) {
            case 1 -> MemberPermission.ASSIGN_DEPUTY;
            case 2 -> MemberPermission.ASSIGN_MODERATOR;
            case 3 -> MemberPermission.ASSIGN_WARRIOR;
            case 4 -> MemberPermission.ASSIGN_PLAYER;
            default -> throw new IllegalStateException(role.name());
        };
        this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::setRole$lambda$107);
    }
    
    @NotNull
    @Override
    public KickResult kick(@NotNull final UUID callerUUID, @NotNull final UUID targetUUID) {
        Intrinsics.checkNotNullParameter((Object)callerUUID, "callerUUID");
        Intrinsics.checkNotNullParameter((Object)targetUUID, "targetUUID");
        ExtensionsKt.asyncOnly();
        if (Intrinsics.areEqual((Object)callerUUID, (Object)targetUUID)) {
            throw new CallerIsTargetHimselfException();
        }
        final LocalOfflinePlayer targetOfflinePlayer = new LocalOfflinePlayer(this.server, targetUUID);
        final int clanId = this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ? extends Number>)ActualClanController::kick$lambda$108).intValue();
        Events.call((Event)new PlayerQuitClanEvent(targetOfflinePlayer, clanId));
        return new KickResult(clanId);
    }
    
    @NotNull
    @Override
    public ClanLeaveResult leaveClan(@NotNull final UUID callerUUID) {
        Intrinsics.checkNotNullParameter((Object)callerUUID, "callerUUID");
        ExtensionsKt.asyncOnly();
        final ClanLeaveResult result = this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ? extends ClanLeaveResult>)ActualClanController::leaveClan$lambda$109);
        Events.call((Event)new PlayerQuitClanEvent(new LocalOfflinePlayer(this.server, callerUUID), result.getClanId()));
        return result;
    }
    
    @Nullable
    @Override
    public Double getExperienceUntilNextLevel(final double experience) {
        final int currentLevel = this.getClanLevel(experience);
        final int nextLevel = currentLevel + 1;
        final Double experienceForLevel = this.getExperienceForLevel(nextLevel);
        if (experienceForLevel != null) {
            final double nextLevelPrice = experienceForLevel;
            return nextLevelPrice - experience;
        }
        return null;
    }
    
    @Nullable
    @Override
    public Double getExperienceForLevel(final int level) {
        final Integer n = this.getConfig().getClanLevelExperience().get(level);
        return (n != null) ? Double.valueOf(n) : null;
    }
    
    @NotNull
    @Override
    public BuyLevelResult buyLevel(@NotNull final UUID callerUuid) {
        Intrinsics.checkNotNullParameter((Object)callerUuid, "callerUuid");
        ExtensionsKt.asyncOnly();
        final BuyLevelResult result = this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ? extends BuyLevelResult>)ActualClanController::buyLevel$lambda$110);
        final String name = this.getName(callerUuid);
        if (name != null) {
            final String callerName = name;
            final int n = 0;
            ExtensionsKt.runSync(ActualClanController::buyLevel$lambda$112$lambda$111);
            final LoggingService loggingService = this.loggingService;
            final Instant now = Instant.now();
            Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
            loggingService.log(new LoggingService.BuyLevelOperation(now, callerName, result.getClanName()));
        }
        return result;
    }
    
    @NotNull
    @Override
    public BuyExperienceBoostResult buyExpBoost(@NotNull final UUID callerUuid, final int amount) {
        Intrinsics.checkNotNullParameter((Object)callerUuid, "callerUuid");
        ExtensionsKt.asyncOnly();
        if (amount <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        final BuyExperienceBoostResult result = this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ? extends BuyExperienceBoostResult>)ActualClanController::buyExpBoost$lambda$113);
        final String name = this.getName(callerUuid);
        if (name != null) {
            final String callerName = name;
            final int n = 0;
            final LoggingService loggingService = this.loggingService;
            final Instant now = Instant.now();
            Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
            loggingService.log(new LoggingService.BuyBoostOperation(now, callerName, result.getClanName(), amount));
        }
        return result;
    }
    
    @NotNull
    @Override
    public ToggleClanEffectsResult toggleClanEffects(@NotNull final Player caller) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        ExtensionsKt.asyncOnly();
        final ToggleClanEffectsResult result = this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ? extends ToggleClanEffectsResult>)ActualClanController::toggleClanEffects$lambda$115);
        Events.call((Event)new PlayerToggleClanEffectsEvent(caller, result.getNewState()));
        return result;
    }
    
    @Nullable
    @Override
    public Integer getCachedFactionLeaderClanId(@NotNull final Faction faction) {
        Intrinsics.checkNotNullParameter((Object)faction, "faction");
        return this.cachedFactionLeaderClansId.get(faction);
    }
    
    @NotNull
    @Override
    public ClanDisbandResult disbandClan(@NotNull final Player caller) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "caller"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.asyncOnly:()V
        //    10: aload_0         /* this */
        //    11: getfield        ru/elementcraft/clans/controller/ActualClanController.dataService:Lru/elementcraft/clans/controller/DataService;
        //    14: aload_1         /* caller */
        //    15: invokedynamic   BootstrapMethod #56, invoke:(Lorg/bukkit/entity/Player;)Lkotlin/jvm/functions/Function1;
        //    20: invokevirtual   ru/elementcraft/clans/controller/DataService.modify:(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
        //    23: checkcast       Lru/elementcraft/clans/model/result/ClanDisbandResult;
        //    26: astore_2        /* result */
        //    27: aload_2         /* result */
        //    28: invokevirtual   ru/elementcraft/clans/model/result/ClanDisbandResult.getOldMembers:()Ljava/util/Collection;
        //    31: checkcast       Ljava/lang/Iterable;
        //    34: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //    37: aload_0         /* this */
        //    38: invokedynamic   BootstrapMethod #57, invoke:(Lru/elementcraft/clans/controller/ActualClanController;)Lkotlin/jvm/functions/Function1;
        //    43: invokestatic    kotlin/sequences/SequencesKt.map:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    46: aload_2         /* result */
        //    47: invokedynamic   BootstrapMethod #58, invoke:(Lru/elementcraft/clans/model/result/ClanDisbandResult;)Lkotlin/jvm/functions/Function1;
        //    52: invokestatic    kotlin/sequences/SequencesKt.map:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    55: astore_3       
        //    56: nop            
        //    57: iconst_0       
        //    58: istore          $i$f$forEach
        //    60: aload_3         /* $this$forEach$iv */
        //    61: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    66: astore          5
        //    68: aload           5
        //    70: invokeinterface java/util/Iterator.hasNext:()Z
        //    75: ifeq            109
        //    78: aload           5
        //    80: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    85: astore          element$iv
        //    87: aload           element$iv
        //    89: checkcast       Lru/elementcraft/clans/model/event/PlayerQuitClanEvent;
        //    92: astore          it
        //    94: iconst_0       
        //    95: istore          $i$a$-forEach-ActualClanController$disbandClan$3
        //    97: aload           it
        //    99: checkcast       Lorg/bukkit/event/Event;
        //   102: invokestatic    me/lucko/helper/Events.call:(Lorg/bukkit/event/Event;)V
        //   105: nop            
        //   106: goto            68
        //   109: nop            
        //   110: aload_0         /* this */
        //   111: getfield        ru/elementcraft/clans/controller/ActualClanController.loggingService:Lru/elementcraft/clans/controller/LoggingService;
        //   114: new             Lru/elementcraft/clans/controller/LoggingService$ClanDisbandOperation;
        //   117: dup            
        //   118: invokestatic    java/time/Instant.now:()Ljava/time/Instant;
        //   121: dup            
        //   122: ldc_w           "now(...)"
        //   125: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   128: aload_1         /* caller */
        //   129: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   134: dup            
        //   135: ldc_w           "getName(...)"
        //   138: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   141: aload_2         /* result */
        //   142: invokevirtual   ru/elementcraft/clans/model/result/ClanDisbandResult.getClanName:()Ljava/lang/String;
        //   145: invokespecial   ru/elementcraft/clans/controller/LoggingService$ClanDisbandOperation.<init>:(Ljava/time/Instant;Ljava/lang/String;Ljava/lang/String;)V
        //   148: checkcast       Lru/elementcraft/clans/model/logging/LogEntry;
        //   151: invokevirtual   ru/elementcraft/clans/controller/LoggingService.log:(Lru/elementcraft/clans/model/logging/LogEntry;)V
        //   154: new             Lru/elementcraft/clans/model/event/ClanDisbandEvent;
        //   157: dup            
        //   158: aload_2         /* result */
        //   159: invokevirtual   ru/elementcraft/clans/model/result/ClanDisbandResult.getClanId:()I
        //   162: invokespecial   ru/elementcraft/clans/model/event/ClanDisbandEvent.<init>:(I)V
        //   165: checkcast       Lorg/bukkit/event/Event;
        //   168: invokestatic    me/lucko/helper/Events.call:(Lorg/bukkit/event/Event;)V
        //   171: aload_2         /* result */
        //   172: areturn        
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  caller  
        //    StackMapTable: 00 02 FF 00 44 00 06 07 00 02 07 03 B3 07 06 C5 07 04 8E 01 07 04 94 00 00 28
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public ClanDisbandResult disbandClan(@NotNull final String clanName) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "clanName"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.asyncOnly:()V
        //    10: aload_0         /* this */
        //    11: getfield        ru/elementcraft/clans/controller/ActualClanController.dataService:Lru/elementcraft/clans/controller/DataService;
        //    14: aload_1         /* clanName */
        //    15: invokedynamic   BootstrapMethod #59, invoke:(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;
        //    20: invokevirtual   ru/elementcraft/clans/controller/DataService.modify:(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
        //    23: checkcast       Lru/elementcraft/clans/model/result/ClanDisbandResult;
        //    26: astore_2        /* result */
        //    27: aload_2         /* result */
        //    28: invokevirtual   ru/elementcraft/clans/model/result/ClanDisbandResult.getOldMembers:()Ljava/util/Collection;
        //    31: checkcast       Ljava/lang/Iterable;
        //    34: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //    37: aload_0         /* this */
        //    38: invokedynamic   BootstrapMethod #60, invoke:(Lru/elementcraft/clans/controller/ActualClanController;)Lkotlin/jvm/functions/Function1;
        //    43: invokestatic    kotlin/sequences/SequencesKt.map:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    46: aload_2         /* result */
        //    47: invokedynamic   BootstrapMethod #61, invoke:(Lru/elementcraft/clans/model/result/ClanDisbandResult;)Lkotlin/jvm/functions/Function1;
        //    52: invokestatic    kotlin/sequences/SequencesKt.map:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    55: astore_3       
        //    56: nop            
        //    57: iconst_0       
        //    58: istore          $i$f$forEach
        //    60: aload_3         /* $this$forEach$iv */
        //    61: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    66: astore          5
        //    68: aload           5
        //    70: invokeinterface java/util/Iterator.hasNext:()Z
        //    75: ifeq            109
        //    78: aload           5
        //    80: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    85: astore          element$iv
        //    87: aload           element$iv
        //    89: checkcast       Lru/elementcraft/clans/model/event/PlayerQuitClanEvent;
        //    92: astore          it
        //    94: iconst_0       
        //    95: istore          $i$a$-forEach-ActualClanController$disbandClan$6
        //    97: aload           it
        //    99: checkcast       Lorg/bukkit/event/Event;
        //   102: invokestatic    me/lucko/helper/Events.call:(Lorg/bukkit/event/Event;)V
        //   105: nop            
        //   106: goto            68
        //   109: nop            
        //   110: aload_0         /* this */
        //   111: getfield        ru/elementcraft/clans/controller/ActualClanController.loggingService:Lru/elementcraft/clans/controller/LoggingService;
        //   114: new             Lru/elementcraft/clans/controller/LoggingService$ClanDisbandOperation;
        //   117: dup            
        //   118: invokestatic    java/time/Instant.now:()Ljava/time/Instant;
        //   121: dup            
        //   122: ldc_w           "now(...)"
        //   125: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   128: ldc_w           "\u0410\u0414\u041c\u0418\u041d"
        //   131: aload_2         /* result */
        //   132: invokevirtual   ru/elementcraft/clans/model/result/ClanDisbandResult.getClanName:()Ljava/lang/String;
        //   135: invokespecial   ru/elementcraft/clans/controller/LoggingService$ClanDisbandOperation.<init>:(Ljava/time/Instant;Ljava/lang/String;Ljava/lang/String;)V
        //   138: checkcast       Lru/elementcraft/clans/model/logging/LogEntry;
        //   141: invokevirtual   ru/elementcraft/clans/controller/LoggingService.log:(Lru/elementcraft/clans/model/logging/LogEntry;)V
        //   144: new             Lru/elementcraft/clans/model/event/ClanDisbandEvent;
        //   147: dup            
        //   148: aload_2         /* result */
        //   149: invokevirtual   ru/elementcraft/clans/model/result/ClanDisbandResult.getClanId:()I
        //   152: invokespecial   ru/elementcraft/clans/model/event/ClanDisbandEvent.<init>:(I)V
        //   155: checkcast       Lorg/bukkit/event/Event;
        //   158: invokestatic    me/lucko/helper/Events.call:(Lorg/bukkit/event/Event;)V
        //   161: aload_2         /* result */
        //   162: areturn        
        //    MethodParameters:
        //  Name      Flags  
        //  --------  -----
        //  clanName  
        //    StackMapTable: 00 02 FF 00 44 00 06 07 00 02 07 03 BA 07 06 C5 07 04 8E 01 07 04 94 00 00 28
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<ClanDataSnapshot> getClanTopByExperience(final int skip, final int limit, @NotNull final ClanDataSnapshot.Parameters... parameters) {
        Intrinsics.checkNotNullParameter((Object)parameters, "parameters");
        ExtensionsKt.asyncOnly();
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends List<ClanDataSnapshot>>)ActualClanController::getClanTopByExperience$lambda$127);
    }
    
    @NotNull
    @Override
    public CompletableFuture<String> inputUniqueClanName(@NotNull final Player player, @Nullable final String currentName) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this.textInputService.requestInput(player, this.getMessages().getClanNameInput().getTemplate(), (Function1<? super String, Boolean>)ActualClanController::inputUniqueClanName$lambda$129);
    }
    
    @NotNull
    @Override
    public RenameClanResult renameClan(@NotNull final Player caller, @NotNull final String rawName) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        Intrinsics.checkNotNullParameter((Object)rawName, "rawName");
        ExtensionsKt.asyncOnly();
        final RenameClanResult result = this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ? extends RenameClanResult>)ActualClanController::renameClan$lambda$131);
        return result;
    }
    
    @NotNull
    @Override
    public RecallResult recall(@NotNull final UUID callerUuid) {
        Intrinsics.checkNotNullParameter((Object)callerUuid, "callerUuid");
        ExtensionsKt.asyncOnly();
        final RecallResult result = this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ? extends RecallResult>)ActualClanController::recall$lambda$133);
        return result;
    }
    
    @Override
    public void recallAccept(@NotNull final Player caller) {
        Intrinsics.checkNotNullParameter((Object)caller, "caller");
        ExtensionsKt.asyncOnly();
        if (this.getDuelsApi().getArenaManager().isInMatch(caller)) {
            throw new CallerInDuelException();
        }
        final int clanId = this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ? extends Number>)ActualClanController::recallAccept$lambda$134).intValue();
        final UUID uuid = this.activeRecalls.get(clanId);
        if (uuid == null) {
            throw new NoRecallPresentException();
        }
        final UUID targetUuid = uuid;
        if (Intrinsics.areEqual((Object)caller.getUniqueId(), (Object)targetUuid)) {
            throw new CallerIsTargetHimselfException();
        }
        final Player player = this.server.getPlayer(targetUuid);
        if (player == null) {
            throw new ClanRecallCallerIsOfflineException();
        }
        final Player targetPlayer = player;
        final Collection collection = this.activeRecallsUsages.get(clanId);
        if (collection != null && collection.contains(caller.getUniqueId())) {
            throw new CallerAlreadyUsedRecallException();
        }
        final RequestManager requestManager2 = this.getDuelsApi().getRequestManager();
        Intrinsics.checkNotNullExpressionValue((Object)requestManager2, "getRequestManager(...)");
        final RequestManager requestManager = requestManager2;
        requestManager.remove(caller);
        requestManager.autoRemoveAutoRequest(caller);
        final Collection collection2 = this.activeRecallsUsages.computeIfAbsent(clanId, ActualClanController::recallAccept$lambda$136);
        final UUID uniqueId = caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        collection2.add(uniqueId);
        ExtensionsKt.runSync(ActualClanController::recallAccept$lambda$137).join();
    }
    
    @Override
    public void transfer(@NotNull final UUID callerUuid, @NotNull final UUID targetUuid) {
        Intrinsics.checkNotNullParameter((Object)callerUuid, "callerUuid");
        Intrinsics.checkNotNullParameter((Object)targetUuid, "targetUuid");
        ExtensionsKt.asyncOnly();
        this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::transfer$lambda$138);
    }
    
    @Override
    public void toggleFactionLeaderPrefix(@NotNull final UUID callerUuid) {
        Intrinsics.checkNotNullParameter((Object)callerUuid, "callerUuid");
        ExtensionsKt.asyncOnly();
        this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::toggleFactionLeaderPrefix$lambda$139);
    }
    
    @Override
    public void handleDeath(@NotNull final UUID playerUuid) {
        Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
        ExtensionsKt.asyncOnly();
        this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::handleDeath$lambda$141);
    }
    
    @Override
    public void handlePlayerKill(@NotNull final PlayerKill playerKill) {
        Intrinsics.checkNotNullParameter((Object)playerKill, "playerKill");
        ExtensionsKt.asyncOnly();
        if (this.dataService.saveKill(playerKill).getVictimHasClan()) {
            this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::handlePlayerKill$lambda$143);
        }
    }
    
    @Override
    public void enableClanChatSpy(@NotNull final UUID playerUuid) {
        Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
        this.clanChatSpies.add(playerUuid);
    }
    
    @Override
    public void disableClanChatSpy(@NotNull final UUID playerUuid) {
        Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
        this.clanChatSpies.remove(playerUuid);
    }
    
    @Override
    public void updateClanRatingTop() {
        ExtensionsKt.asyncOnly();
        synchronized (this.clanRatingTopLock) {
            final int n = 0;
            this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends Boolean>)ActualClanController::updateClanRatingTop$lambda$148$lambda$147).booleanValue();
        }
    }
    
    @Override
    public double getPassiveExpGainPerMinute(final int boostCount) {
        return this.getConfig().getPassiveExpAmountPerMinute() + this.getConfig().getExpBoostValue() * boostCount;
    }
    
    @NotNull
    @Override
    public PlayerData getPlayerData(@NotNull final UUID playerUuid) {
        Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends PlayerData>)ActualClanController::getPlayerData$lambda$149);
    }
    
    private final Pair<String, Component> decomposeToNameAndDisplayName(final String rawName) {
        final String replaceLegacyColorsWithMiniMessage = ExtensionsKt.replaceLegacyColorsWithMiniMessage(ExtensionsKt.translateAlternateColorCodes(rawName, '&'));
        final TagResolver[] array = new TagResolver[0];
        final MiniMessage build = MiniMessage.builder().tags(TagResolver.resolver(new TagResolver[] { StandardTags.color(), StandardTags.decorations() })).build();
        Intrinsics.checkNotNullExpressionValue((Object)build, "build(...)");
        final Component displayName = ExtensionsKt.parseMiniMessage(replaceLegacyColorsWithMiniMessage, array, build);
        final String name = ExtensionsKt.allContent(displayName);
        return (Pair<String, Component>)TuplesKt.to((Object)name, (Object)displayName);
    }
    
    private final void tickPassiveExperienceGain() {
        ExtensionsKt.asyncOnly();
        this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::tickPassiveExperienceGain$lambda$151);
    }
    
    private final double calculateKillCost(final PlayerKill kill) {
        ExtensionsKt.asyncOnly();
        final Collection kills = this.dataService.getKills(kill.getKillerUuid());
        final int killValue = kill.getType().getRatingValue();
        final double antiAbuse = 0.5;
        final Iterable $this$count$iv = kills;
        final int $i$f$count = 0;
        int n;
        if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
            n = 0;
        }
        else {
            int count$iv = 0;
            for (final Object element$iv : $this$count$iv) {
                final PlayerKill it = (PlayerKill)element$iv;
                final int n2 = 0;
                if (Intrinsics.areEqual((Object)it.getVictimUuid(), (Object)kill.getVictimUuid()) && ++count$iv < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            n = count$iv;
        }
        final int samePlayerKills = n - 1;
        return killValue * Math.pow(antiAbuse, samePlayerKills);
    }
    
    private final long getClanTotalRating(final ClanData clanData) {
        final Double value = SequencesKt.averageOfLong(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence((Iterable)clanData.getPlayers()), ActualClanController::getClanTotalRating$lambda$153), ActualClanController::getClanTotalRating$lambda$154));
        final double it = value.doubleValue();
        final int n = 0;
        final Double n2 = Double.isNaN(it) ? null : value;
        return MathKt.roundToLong((n2 != null) ? ((double)n2) : 0.0);
    }
    
    private final void openChestRead(final Player player, final int clanId, final String contentsJson, final int slots) {
        final Lock loadedChestLock = this.getLoadedChestLock(clanId);
        Intrinsics.checkNotNullExpressionValue((Object)loadedChestLock, "getLoadedChestLock(...)");
        final Lock lock = loadedChestLock;
        lock.lock();
        try {
            final int n = 0;
            final Map loadedContents = (Map)ExtensionsKt.runSync(ActualClanController::openChestRead$lambda$159$lambda$157).join();
            ExtensionsKt.runSync(ActualClanController::openChestRead$lambda$159$lambda$158).join();
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
    }
    
    private final void openChestWrite(final Player player, final int clanId, final String contentsJson, final int slots) {
        final Lock loadedChestLock = this.getLoadedChestLock(clanId);
        Intrinsics.checkNotNullExpressionValue((Object)loadedChestLock, "getLoadedChestLock(...)");
        final Lock lock = loadedChestLock;
        lock.lock();
        try {
            final int n = 0;
            if (ExtensionsKt.runSync(ActualClanController::openChestWrite$lambda$164$lambda$161).join()) {
                return;
            }
            final Inventory inventory2 = this.server.createInventory((InventoryHolder)new ClanChestInventoryHolder(clanId), slots, AdventureExtensionsKt.legacy((ComponentLike)this.getMenus().getClanChestTitleWrite()));
            Intrinsics.checkNotNullExpressionValue((Object)inventory2, "createInventory(...)");
            final Inventory inventory = inventory2;
            ((Map)this.loadedChests).put(clanId, inventory);
            if (contentsJson != null) {
                final Map deserializeItems = ExtensionsKt.deserializeItems(contentsJson);
                if (deserializeItems != null) {
                    final Map $this$forEach$iv = deserializeItems;
                    final int $i$f$forEach = 0;
                    for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
                        final Map.Entry element$iv = entry;
                        final int n2 = 0;
                        final int slot = ((Number)entry.getKey()).intValue();
                        final ItemStack item = (ItemStack)entry.getValue();
                        inventory.setItem(slot, item);
                    }
                }
            }
            final InventoryView inventoryView = (InventoryView)ExtensionsKt.runSync(ActualClanController::openChestWrite$lambda$164$lambda$163).join();
        }
        finally {
            lock.unlock();
        }
    }
    
    private final void forEachOnlineMember(final ClanData clanData, final Function2<? super PlayerData, ? super Player, Unit> action) {
        ExtensionsKt.asyncOnly();
        final Iterable $this$forEach$iv = clanData.getPlayers();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final PlayerData data = (PlayerData)element$iv;
            final int n = 0;
            final Server server = this.server;
            final UUID uuid = data.getUuid();
            Intrinsics.checkNotNull((Object)uuid);
            final Player player2 = server.getPlayer(uuid);
            if (player2 != null) {
                final Player player = player2;
                final int n2 = 0;
                action.invoke((Object)data, (Object)player);
            }
        }
    }
    
    private final Component formatBroadcastMessage(final String text) {
        return ExtensionsKt.parseMiniMessage$default(this.getConfig().getClanBroadcastFormat(), new TagResolver[] { (TagResolver)Placeholder.component("text", (ComponentLike)this.miniMessageWithDecorationsOnly.deserialize((Object)text)) }, (MiniMessage)null, 2, (Object)null);
    }
    
    private final void updateFactionLeaders() {
        this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ?>)ActualClanController::updateFactionLeaders$lambda$175);
    }
    
    private final void tickChests() {
        final Map $this$forEach$iv = (Map)this.loadedChests;
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n = 0;
            final Integer clanId = (Integer)entry.getKey();
            final Inventory inventory = (Inventory)entry.getValue();
            Intrinsics.checkNotNull((Object)clanId);
            final Lock loadedChestLock = this.getLoadedChestLock(clanId);
            Intrinsics.checkNotNullExpressionValue((Object)loadedChestLock, "getLoadedChestLock(...)");
            final Lock lock = loadedChestLock;
            lock.lock();
            try {
                final int n2 = 0;
                final String contentsJson = (String)ExtensionsKt.runSync(ActualClanController::tickChests$lambda$181$lambda$180$lambda$177).join();
                this.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::tickChests$lambda$181$lambda$180$lambda$179);
                final Unit instance = Unit.INSTANCE;
            }
            finally {
                lock.unlock();
            }
        }
    }
    
    private final Player extractDamagerPlayer(final EntityDamageByEntityEvent event) {
        final Entity damager = event.getDamager();
        Intrinsics.checkNotNullExpressionValue((Object)damager, "getDamager(...)");
        final Entity entity = damager;
        if (entity instanceof final Player player) {
            return player;
        }
        if (entity instanceof final Projectile projectile) {
            final ProjectileSource shooter = projectile.getShooter();
            if (shooter instanceof final Player player2) {
                return player2;
            }
        }
        return null;
    }
    
    private final String getName(final UUID uuid) {
        return new LocalOfflinePlayer(this.server, uuid).getName();
    }
    
    private final Lock getLoadedChestLock(final int clanId) {
        return (Lock)this.loadedChestsLocks.computeIfAbsent(clanId, (IntFunction)ActualClanController::getLoadedChestLock$lambda$182);
    }
    
    private static final char[] clanNamePatternSupportedChars_delegate$lambda$0(final ActualClanController this$0) {
        return ru.elementcraft.commons.universal.ExtensionsKt.getSupportedChars(this$0.clanNamePattern);
    }
    
    private static final Duels duelsApi_delegate$lambda$1(final ActualClanController this$0) {
        final Plugin plugin = this$0.server.getPluginManager().getPlugin("Duels");
        Intrinsics.checkNotNull((Object)plugin, "null cannot be cast to non-null type me.realized.duels.api.Duels");
        return (Duels)plugin;
    }
    
    private static final boolean setup$lambda$9$lambda$8$lambda$7$lambda$2(final ClanData it) {
        return !it.getFriendlyFireEnabled();
    }
    
    private static final boolean setup$lambda$9$lambda$8$lambda$7$lambda$3(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$9$lambda$8$lambda$7$lambda$5(final ActualClanController this$0, final ClanData clan) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/clans/controller/ActualClanController.friendlyFireProtectedClans:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/ints/Int2ObjectMap;
        //     4: checkcast       Ljava/util/Map;
        //     7: astore_2       
        //     8: aload_1         /* clan */
        //     9: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getId:()Ljava/lang/Integer;
        //    12: dup            
        //    13: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    16: astore_3       
        //    17: getstatic       ru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/set/FastSet.objects:Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/set/factory/ObjectSetFactory;
        //    20: aload_1         /* clan */
        //    21: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getPlayers:()Ljava/util/Set;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore          4
        //    29: astore          13
        //    31: iconst_0       
        //    32: istore          $i$f$map
        //    34: aload           $this$map$iv
        //    36: astore          6
        //    38: new             Ljava/util/ArrayList;
        //    41: dup            
        //    42: aload           $this$map$iv
        //    44: bipush          10
        //    46: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    49: invokespecial   java/util/ArrayList.<init>:(I)V
        //    52: checkcast       Ljava/util/Collection;
        //    55: astore          destination$iv$iv
        //    57: iconst_0       
        //    58: istore          $i$f$mapTo
        //    60: aload           $this$mapTo$iv$iv
        //    62: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    67: astore          9
        //    69: aload           9
        //    71: invokeinterface java/util/Iterator.hasNext:()Z
        //    76: ifeq            119
        //    79: aload           9
        //    81: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    86: astore          item$iv$iv
        //    88: aload           destination$iv$iv
        //    90: aload           item$iv$iv
        //    92: checkcast       Lru/elementcraft/clans/model/entity/PlayerData;
        //    95: astore          11
        //    97: astore          14
        //    99: iconst_0       
        //   100: istore          $i$a$-map-ActualClanController$setup$1$1$1$2$1
        //   102: aload           it
        //   104: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getUuid:()Ljava/util/UUID;
        //   107: aload           14
        //   109: swap           
        //   110: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   115: pop            
        //   116: goto            69
        //   119: aload           destination$iv$iv
        //   121: checkcast       Ljava/util/List;
        //   124: nop            
        //   125: aload           13
        //   127: swap           
        //   128: checkcast       Ljava/util/Collection;
        //   131: invokevirtual   ru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/set/factory/ObjectSetFactory.of:(Ljava/util/Collection;)Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;
        //   134: astore          4
        //   136: aload_2        
        //   137: aload_3        
        //   138: aload           4
        //   140: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   145: pop            
        //   146: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   149: areturn        
        //    MethodParameters:
        //  Name    Flags      
        //  ------  ---------
        //  this$0  SYNTHETIC
        //  clan    
        //    StackMapTable: 00 02 FF 00 45 00 0E 07 00 02 07 08 2A 07 00 FB 07 04 D2 07 04 B4 01 07 04 B4 07 05 83 01 07 04 94 00 00 00 07 09 42 00 00 31
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final void setup$lambda$9$lambda$8$lambda$7$lambda$6(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$9(final ActualClanController this$0, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        synchronized (this$0.friendlyFireProtectedClansLock) {
            final int n = 0;
            final AutoCloseable autoCloseable = $this$read.clans();
            Throwable t = null;
            try {
                final Stream stream = (Stream)autoCloseable;
                final int n2 = 0;
                stream.filter(ActualClanController::setup$lambda$9$lambda$8$lambda$7$lambda$3).forEach(ActualClanController::setup$lambda$9$lambda$8$lambda$7$lambda$6);
                final Unit instance = Unit.INSTANCE;
            }
            catch (final Throwable t2) {
                t = t2;
                throw t2;
            }
            finally {
                AutoCloseableKt.closeFinally(autoCloseable, t);
            }
            final Unit instance2 = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
    
    private static final Unit setup$lambda$13$lambda$12$lambda$11$lambda$10(final PlayerData it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        it.setDaysJoinedServer(it.getDaysJoinedServer() + 1);
        return Unit.INSTANCE;
    }
    
    private static final PlayerData setup$lambda$13$lambda$12$lambda$11(final Player $player, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        return $this$modify.player(uniqueId, (Function1<? super PlayerData, Unit>)ActualClanController::setup$lambda$13$lambda$12$lambda$11$lambda$10);
    }
    
    private static final PlayerData setup$lambda$13$lambda$12(final ActualClanController this$0, final Player $player) {
        return this$0.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ? extends PlayerData>)ActualClanController::setup$lambda$13$lambda$12$lambda$11);
    }
    
    private static final Unit setup$lambda$13(final ActualClanController this$0, final PlayerJoinEvent event) {
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        final LocalDate lastPlayedDate = ExtensionsKt.getLastPlayedDate(player, this$0.getConfig().getTimeZone());
        final LocalDate now = LocalDate.now(this$0.getConfig().getTimeZone());
        if (lastPlayedDate.getDayOfYear() != now.getDayOfYear()) {
            ExtensionsKt.runAsync(ActualClanController::setup$lambda$13$lambda$12);
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$14(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$15(final ActualClanController this$0, final PlayerQuitEvent it) {
        this$0.activeInvites.remove(it.getPlayer().getUniqueId());
        this$0.invitesUnlockDates.remove(it.getPlayer().getUniqueId());
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$16(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$18(final ActualClanController this$0, final PlayerJoinClanEvent event) {
        this$0.activeInvites.remove(event.getPlayer().getUniqueId());
        this$0.invitesUnlockDates.remove(event.getPlayer().getUniqueId());
        synchronized (this$0.friendlyFireProtectedClansLock) {
            final int n = 0;
            final Set set = (Set)this$0.friendlyFireProtectedClans.get(event.getClanId());
            if (set != null) {
                final UUID uniqueId = event.getPlayer().getUniqueId();
                Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
                set.add(uniqueId);
            }
            final Unit instance = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$19(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$21(final ActualClanController this$0, final PlayerQuitClanEvent event) {
        synchronized (this$0.friendlyFireProtectedClansLock) {
            final int n = 0;
            final Set set = (Set)this$0.friendlyFireProtectedClans.get(event.getClanId());
            if (set != null) {
                set.remove(event.getPlayer().getUniqueId());
            }
            final Unit instance = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$22(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$26(final ActualClanController this$0, final EntityDamageByEntityEvent event) {
        final Entity entity = event.getEntity();
        final Player player = (entity instanceof Player) ? entity : null;
        if (player == null) {
            return Unit.INSTANCE;
        }
        final Player victim = player;
        Intrinsics.checkNotNull((Object)event);
        final Player damagerPlayer = this$0.extractDamagerPlayer(event);
        if (damagerPlayer == null) {
            return Unit.INSTANCE;
        }
        final Player damager = damagerPlayer;
        if (Intrinsics.areEqual((Object)victim, (Object)damager)) {
            return Unit.INSTANCE;
        }
        final Object[] $this$any$iv = { damager, victim };
        final int $i$f$any = 0;
        int i = 0;
        while (true) {
            while (i < $this$any$iv.length) {
                final Player it;
                final Object element$iv = it = (Player)$this$any$iv[i];
                final int n = 0;
                if (this$0.getDuelsApi().getArenaManager().isInMatch(it)) {
                    final boolean b = true;
                    if (b) {
                        return Unit.INSTANCE;
                    }
                    final ObjectList build = FastList.objects.builder((Class)UUID.class).content((Object[])new UUID[] { damager.getUniqueId(), victim.getUniqueId() }).unmodifiable().build();
                    Intrinsics.checkNotNullExpressionValue((Object)build, "build(...)");
                    final ObjectList bothPlayerUuids = build;
                    synchronized (this$0.friendlyFireProtectedClansLock) {
                        final int n2 = 0;
                        final Collection values = this$0.friendlyFireProtectedClans.values();
                        Intrinsics.checkNotNullExpressionValue((Object)values, "<get-values>(...)");
                        final Iterable $this$any$iv2 = values;
                        final int $i$f$any2 = 0;
                        boolean b2 = false;
                        Label_0328: {
                            if ($this$any$iv2 instanceof Collection && ((Collection)$this$any$iv2).isEmpty()) {
                                b2 = false;
                            }
                            else {
                                for (final Object element$iv2 : $this$any$iv2) {
                                    final Set it2 = (Set)element$iv2;
                                    final int n3 = 0;
                                    if (it2.containsAll((Collection)bothPlayerUuids)) {
                                        b2 = true;
                                        break Label_0328;
                                    }
                                }
                                b2 = false;
                            }
                        }
                        final boolean result = b2;
                        final PlayerFriendlyFireDamageEvent playerFriendlyFireDamageEvent = new PlayerFriendlyFireDamageEvent(victim, damager, result);
                        this$0.server.getPluginManager().callEvent((Event)playerFriendlyFireDamageEvent);
                        if (playerFriendlyFireDamageEvent.isCancelled()) {
                            return Unit.INSTANCE;
                        }
                        if (result) {
                            event.setCancelled(true);
                            damager.sendMessage((ComponentLike)this$0.getMessages().getFriendlyFireProtection());
                        }
                        final Unit instance = Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
                else {
                    ++i;
                }
            }
            final boolean b = false;
            continue;
        }
    }
    
    private static final void setup$lambda$27(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final List setup$lambda$33$lambda$29(final ClanToggleFriendlyFireEvent $event, final DataService.ReadSession $this$read) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$read"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* $this$read */
        //     8: aload_0         /* $event */
        //     9: invokevirtual   ru/elementcraft/clans/model/event/ClanToggleFriendlyFireEvent.getClanId:()I
        //    12: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.clanById:(I)Lru/elementcraft/clans/model/entity/ClanData;
        //    15: dup            
        //    16: ifnull          128
        //    19: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getPlayers:()Ljava/util/Set;
        //    22: dup            
        //    23: ifnull          128
        //    26: checkcast       Ljava/lang/Iterable;
        //    29: astore_2        /* $this$map$iv */
        //    30: iconst_0       
        //    31: istore_3        /* $i$f$map */
        //    32: aload_2         /* $this$map$iv */
        //    33: astore          4
        //    35: new             Ljava/util/ArrayList;
        //    38: dup            
        //    39: aload_2         /* $this$map$iv */
        //    40: bipush          10
        //    42: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    45: invokespecial   java/util/ArrayList.<init>:(I)V
        //    48: checkcast       Ljava/util/Collection;
        //    51: astore          destination$iv$iv
        //    53: iconst_0       
        //    54: istore          $i$f$mapTo
        //    56: aload           $this$mapTo$iv$iv
        //    58: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    63: astore          7
        //    65: aload           7
        //    67: invokeinterface java/util/Iterator.hasNext:()Z
        //    72: ifeq            119
        //    75: aload           7
        //    77: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    82: astore          item$iv$iv
        //    84: aload           destination$iv$iv
        //    86: aload           item$iv$iv
        //    88: checkcast       Lru/elementcraft/clans/model/entity/PlayerData;
        //    91: astore          9
        //    93: astore          11
        //    95: iconst_0       
        //    96: istore          $i$a$-map-ActualClanController$setup$7$1$1
        //    98: aload           it
        //   100: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getUuid:()Ljava/util/UUID;
        //   103: dup            
        //   104: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   107: aload           11
        //   109: swap           
        //   110: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   115: pop            
        //   116: goto            65
        //   119: aload           destination$iv$iv
        //   121: checkcast       Ljava/util/List;
        //   124: nop            
        //   125: goto            130
        //   128: pop            
        //   129: aconst_null    
        //   130: areturn        
        //    MethodParameters:
        //  Name        Flags      
        //  ----------  ---------
        //  $event      SYNTHETIC
        //  $this$read  
        //    StackMapTable: 00 04 FF 00 41 00 08 07 02 FC 07 01 43 07 04 B4 01 07 04 B4 07 05 83 01 07 04 94 00 00 35 FF 00 08 00 02 07 02 FC 07 01 43 00 01 07 00 04 41 07 07 0A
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
    
    private static final Unit setup$lambda$33(final ActualClanController this$0, final ClanToggleFriendlyFireEvent event) {
        if (!event.getNewState()) {
            final List list = this$0.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends List>)ActualClanController::setup$lambda$33$lambda$29);
            if (list != null) {
                final List it = list;
                final int n = 0;
                synchronized (this$0.friendlyFireProtectedClansLock) {
                    final int n2 = 0;
                    ((Map)this$0.friendlyFireProtectedClans).put(event.getClanId(), FastSet.objects.of((Collection)it));
                    final Unit instance = Unit.INSTANCE;
                }
            }
        }
        else {
            synchronized (this$0.friendlyFireProtectedClansLock) {
                final int n3 = 0;
                this$0.friendlyFireProtectedClans.remove(event.getClanId());
                final Unit instance2 = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$34(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setup$lambda$39$lambda$38$lambda$37$lambda$36$lambda$35(final Component $message, final PlayerData <unused var>, final Player player) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        player.sendMessage($message);
        return Unit.INSTANCE;
    }
    
    private static final Unit setup$lambda$39$lambda$38$lambda$37(final Player $player, final ActualClanController this$0, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData playerData = $this$modify.player(uniqueId);
        final ClanData clan2 = playerData.getClan();
        if (clan2 == null) {
            return Unit.INSTANCE;
        }
        final ClanData clan = clan2;
        $this$modify.earnExperienceForClan(playerData, clan, this$0.getConfig().getCometDestroyExperience());
        final Component message = ExtensionsKt.parseMiniMessage$default(this$0.getMessages().getClanMemberBrokeComet(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()) }, (MiniMessage)null, 2, (Object)null);
        final int n = 0;
        this$0.forEachOnlineMember(clan, (Function2<? super PlayerData, ? super Player, Unit>)ActualClanController::setup$lambda$39$lambda$38$lambda$37$lambda$36$lambda$35);
        return Unit.INSTANCE;
    }
    
    private static final Unit setup$lambda$39(final ActualClanController this$0, final CometDestroyEvent event) {
        final Player lastDamager = event.getLastDamager();
        if (lastDamager != null) {
            final Player player = lastDamager;
            final int n = 0;
            this$0.dataService.modify((kotlin.jvm.functions.Function1<? super DataService.ModifySession, ?>)ActualClanController::setup$lambda$39$lambda$38$lambda$37);
            final LoggingService loggingService = this$0.loggingService;
            final Instant now = Instant.now();
            Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
            final String name = player.getName();
            Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
            loggingService.log(new LoggingService.ExperienceEarnActive(now, name, this$0.getConfig().getCometDestroyExperience()));
        }
        return Unit.INSTANCE;
    }
    
    private static final void setup$lambda$40(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final void setup$lambda$41(final ActualClanController this$0) {
        this$0.tickChests();
    }
    
    private static final void setup$lambda$42(final ActualClanController this$0) {
        this$0.updateClanRatingTop();
    }
    
    private static final void setup$lambda$43(final ActualClanController this$0) {
        this$0.updateFactionLeaders();
    }
    
    private static final void setup$lambda$44(final ActualClanController this$0) {
        this$0.tickPassiveExperienceGain();
    }
    
    private static final Unit createClan$lambda$46(final Player $caller, final ActualClanController this$0, final Ref.ObjectRef $name, final Ref.ObjectRef $displayName, final Faction $faction, final Ref.ObjectRef $clanId, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData playerData = $this$modify.player(uniqueId);
        if (playerData.getClan() != null) {
            throw new CallerInClanException();
        }
        final double price = this$0.getConfig().getClanCreationPrice();
        if (!((Economy)this$0.economy.get()).withdrawPlayer((OfflinePlayer)$caller, price).transactionSuccess()) {
            throw new CallerNotEnoughVaultBalanceException(price, ((Economy)this$0.economy.get()).getBalance((OfflinePlayer)$caller));
        }
        final ClanData clan = $this$modify.createClan((String)$name.element, (Component)$displayName.element, $faction);
        $this$modify.joinClan(playerData, clan);
        playerData.setRole(MemberRole.LEADER);
        $clanId.element = clan.getId();
        return Unit.INSTANCE;
    }
    
    private static final ClanDataSnapshot createRandomClan$lambda$49(final RandomStringGenerator $generator, final ActualClanController this$0, final DataService.ModifySession $this$modify) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$modify"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aconst_null    
        //     8: astore_3        /* rawName */
        //     9: nop            
        //    10: aload_0         /* $generator */
        //    11: aload_1         /* this$0 */
        //    12: invokespecial   ru/elementcraft/clans/controller/ActualClanController.getConfig:()Lru/elementcraft/clans/configuration/Configuration;
        //    15: invokevirtual   ru/elementcraft/clans/configuration/Configuration.getClanNameLengthMin:()I
        //    18: aload_1         /* this$0 */
        //    19: invokespecial   ru/elementcraft/clans/controller/ActualClanController.getConfig:()Lru/elementcraft/clans/configuration/Configuration;
        //    22: invokevirtual   ru/elementcraft/clans/configuration/Configuration.getClanNameLengthMax:()I
        //    25: invokevirtual   ru/elementcraft/commons/__libraries__/org/apache/commons/text/RandomStringGenerator.generate:(II)Ljava/lang/String;
        //    28: dup            
        //    29: ldc_w           "generate(...)"
        //    32: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    35: astore_3        /* rawName */
        //    36: aload_2         /* $this$modify */
        //    37: aload_3         /* rawName */
        //    38: invokevirtual   ru/elementcraft/clans/controller/DataService$ModifySession.clanByName:(Ljava/lang/String;)Lru/elementcraft/clans/model/entity/ClanData;
        //    41: ifnonnull       9
        //    44: getstatic       ru/elementcraft/clans/controller/ActualClanController$EntriesMappings.entries$0:Lkotlin/enums/EnumEntries;
        //    47: checkcast       Ljava/lang/Iterable;
        //    50: astore          $this$filter$iv
        //    52: iconst_0       
        //    53: istore          $i$f$filter
        //    55: aload           $this$filter$iv
        //    57: astore          6
        //    59: new             Ljava/util/ArrayList;
        //    62: dup            
        //    63: invokespecial   java/util/ArrayList.<init>:()V
        //    66: checkcast       Ljava/util/Collection;
        //    69: astore          destination$iv$iv
        //    71: iconst_0       
        //    72: istore          $i$f$filterTo
        //    74: aload           $this$filterTo$iv$iv
        //    76: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    81: astore          9
        //    83: aload           9
        //    85: invokeinterface java/util/Iterator.hasNext:()Z
        //    90: ifeq            133
        //    93: aload           9
        //    95: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   100: astore          element$iv$iv
        //   102: aload           element$iv$iv
        //   104: checkcast       Lorg/bukkit/ChatColor;
        //   107: astore          it
        //   109: iconst_0       
        //   110: istore          $i$a$-filter-ActualClanController$createRandomClan$1$1
        //   112: aload           it
        //   114: invokevirtual   org/bukkit/ChatColor.isColor:()Z
        //   117: ifeq            83
        //   120: aload           destination$iv$iv
        //   122: aload           element$iv$iv
        //   124: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   129: pop            
        //   130: goto            83
        //   133: aload           destination$iv$iv
        //   135: checkcast       Ljava/util/List;
        //   138: nop            
        //   139: checkcast       Ljava/util/Collection;
        //   142: getstatic       kotlin/random/Random.Default:Lkotlin/random/Random$Default;
        //   145: checkcast       Lkotlin/random/Random;
        //   148: invokestatic    kotlin/collections/CollectionsKt.random:(Ljava/util/Collection;Lkotlin/random/Random;)Ljava/lang/Object;
        //   151: aload_3         /* rawName */
        //   152: invokedynamic   BootstrapMethod #97, makeConcatWithConstants:(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;
        //   157: astore_3        /* rawName */
        //   158: nop            
        //   159: aconst_null    
        //   160: astore          name
        //   162: aconst_null    
        //   163: astore          displayName
        //   165: aload_1         /* this$0 */
        //   166: aload_3         /* rawName */
        //   167: invokespecial   ru/elementcraft/clans/controller/ActualClanController.decomposeToNameAndDisplayName:(Ljava/lang/String;)Lkotlin/Pair;
        //   170: astore          6
        //   172: aload           6
        //   174: astore          it
        //   176: iconst_0       
        //   177: istore          $i$a$-also-ActualClanController$createRandomClan$1$2
        //   179: aload           it
        //   181: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   184: astore          name
        //   186: aload           it
        //   188: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   191: astore          displayName
        //   193: nop            
        //   194: nop            
        //   195: aload_2         /* $this$modify */
        //   196: aload_2         /* $this$modify */
        //   197: aload           name
        //   199: checkcast       Ljava/lang/String;
        //   202: aload           displayName
        //   204: checkcast       Lnet/kyori/adventure/text/Component;
        //   207: invokestatic    ru/elementcraft/clans/model/Faction.getEntries:()Lkotlin/enums/EnumEntries;
        //   210: checkcast       Ljava/util/Collection;
        //   213: getstatic       kotlin/random/Random.Default:Lkotlin/random/Random$Default;
        //   216: checkcast       Lkotlin/random/Random;
        //   219: invokestatic    kotlin/collections/CollectionsKt.random:(Ljava/util/Collection;Lkotlin/random/Random;)Ljava/lang/Object;
        //   222: checkcast       Lru/elementcraft/clans/model/Faction;
        //   225: invokevirtual   ru/elementcraft/clans/controller/DataService$ModifySession.createClan:(Ljava/lang/String;Lnet/kyori/adventure/text/Component;Lru/elementcraft/clans/model/Faction;)Lru/elementcraft/clans/model/entity/ClanData;
        //   228: iconst_0       
        //   229: anewarray       Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //   232: invokevirtual   ru/elementcraft/clans/controller/DataService$ModifySession.createSnapshot:(Lru/elementcraft/clans/model/entity/ClanData;[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Lru/elementcraft/clans/model/ClanDataSnapshot;
        //   235: areturn        
        //    MethodParameters:
        //  Name          Flags      
        //  ------------  ---------
        //  $generator    SYNTHETIC
        //  this$0        SYNTHETIC
        //  $this$modify  
        //    StackMapTable: 00 03 FC 00 09 07 03 BA FF 00 49 00 0A 07 01 25 07 00 02 07 01 3E 07 03 BA 07 04 B4 01 07 04 B4 07 05 83 01 07 04 94 00 00 31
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
    
    private static final Collection invite$lambda$53$lambda$51(final ClanData $clan, final UUID <unused var>, final Collection clans) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Collection collection2;
        if (clans != null) {
            final Collection it = clans;
            final int n = 0;
            final Collection collection = it;
            final Integer id = $clan.getId();
            Intrinsics.checkNotNull((Object)id);
            collection.add(id);
            collection2 = clans;
        }
        else {
            final IntSetFactory ints = FastSet.ints;
            final int[] array = { 0 };
            final int n2 = 0;
            final Integer id2 = $clan.getId();
            Intrinsics.checkNotNull((Object)id2);
            array[n2] = id2;
            final IntSet of = ints.of(array);
            Intrinsics.checkNotNullExpressionValue((Object)of, "of(...)");
            collection2 = (Collection)of;
        }
        return collection2;
    }
    
    private static final Collection invite$lambda$53$lambda$52(final Function2 $tmp0, final Object p0, final Object p1) {
        return (Collection)$tmp0.invoke(p0, p1);
    }
    
    private static final InvitationSendResult invite$lambda$53(final Player $target, final Player $caller, final ActualClanController this$0, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $target.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData targetData = $this$read.player(uniqueId);
        if (targetData.getClan() != null) {
            throw new TargetInClanException($target);
        }
        final UUID uniqueId2 = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
        final PlayerData callerData = $this$read.player(uniqueId2);
        final ClanData clan2 = callerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberRole role = callerData.getRole();
        if (role == null || !role.hasPermission(MemberPermission.INVITE)) {
            throw new NoPermissionException(MemberPermission.INVITE);
        }
        this$0.activeInvites.compute($target.getUniqueId(), ActualClanController::invite$lambda$53$lambda$52);
        this$0.invitesUnlockDates.put($target.getUniqueId(), Instant.now().plus((TemporalAmount)this$0.getConfig().getInviteReceiveCooldown()));
        final String name = clan.getName();
        Intrinsics.checkNotNull((Object)name);
        final Component displayName = clan.getDisplayName();
        Intrinsics.checkNotNull((Object)displayName);
        return new InvitationSendResult(name, displayName);
    }
    
    private static final InvitationAcceptResult acceptInvitation$lambda$54(final Player $caller, final String $clanName, final ActualClanController this$0, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData playerData = $this$modify.player(uniqueId);
        if (playerData.getClan() != null) {
            throw new CallerInClanException();
        }
        final ClanData clanByName = $this$modify.clanByName($clanName);
        if (clanByName == null) {
            throw new NoSuchClanException($clanName);
        }
        final ClanData clan = clanByName;
        final Collection collection = this$0.activeInvites.get($caller.getUniqueId());
        boolean b;
        if (collection != null) {
            final Integer id = clan.getId();
            Intrinsics.checkNotNull((Object)id);
            b = collection.contains(id);
        }
        else {
            b = false;
        }
        if (!b) {
            final String name = clan.getName();
            Intrinsics.checkNotNull((Object)name);
            throw new NoSuchInviteException(name);
        }
        $this$modify.joinClan(playerData, clan);
        final Integer id2 = clan.getId();
        Intrinsics.checkNotNull((Object)id2);
        final int intValue = id2;
        final Component displayName = clan.getDisplayName();
        Intrinsics.checkNotNull((Object)displayName);
        return new InvitationAcceptResult(intValue, displayName);
    }
    
    private static final Collection rejectInvitation$lambda$58$lambda$56(final ClanData $clan, final UUID <unused var>, final Collection clans) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Collection collection;
        if (clans != null) {
            final Collection $this$rejectInvitation_u24lambda_u2458_u24lambda_u2456_u24lambda_u2455 = clans;
            final int n = 0;
            TypeIntrinsics.asMutableCollection((Object)$this$rejectInvitation_u24lambda_u2458_u24lambda_u2456_u24lambda_u2455).remove($clan.getId());
            collection = clans;
        }
        else {
            collection = null;
        }
        return collection;
    }
    
    private static final Collection rejectInvitation$lambda$58$lambda$57(final Function2 $tmp0, final Object p0, final Object p1) {
        return (Collection)$tmp0.invoke(p0, p1);
    }
    
    private static final InvitationRejectResult rejectInvitation$lambda$58(final String $clanName, final ActualClanController this$0, final Player $caller, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final ClanData clanByName = $this$read.clanByName($clanName);
        if (clanByName == null) {
            throw new NoSuchClanException($clanName);
        }
        final ClanData clan = clanByName;
        final Collection collection = this$0.activeInvites.get($caller.getUniqueId());
        boolean b;
        if (collection != null) {
            final Integer id = clan.getId();
            Intrinsics.checkNotNull((Object)id);
            b = collection.contains(id);
        }
        else {
            b = false;
        }
        if (!b) {
            final String name = clan.getName();
            Intrinsics.checkNotNull((Object)name);
            throw new NoSuchInviteException(name);
        }
        this$0.activeInvites.compute($caller.getUniqueId(), ActualClanController::rejectInvitation$lambda$58$lambda$57);
        final Component displayName = clan.getDisplayName();
        Intrinsics.checkNotNull((Object)displayName);
        return new InvitationRejectResult(displayName);
    }
    
    private static final ClanData forEachOnlineMember$lambda$60(final String $clanName, final ActualClanController this$0, final Function2 $action, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final ClanData clanByName = $this$read.clanByName($clanName);
        ClanData clanData;
        if (clanByName != null) {
            final ClanData it = clanByName;
            final int n = 0;
            this$0.forEachOnlineMember(it, (Function2<? super PlayerData, ? super Player, Unit>)$action);
            clanData = it;
        }
        else {
            clanData = null;
        }
        return clanData;
    }
    
    private static final ClanData forEachOnlineMember$lambda$62(final int $clanId, final ActualClanController this$0, final Function2 $action, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final ClanData clanById = $this$read.clanById($clanId);
        ClanData clanData;
        if (clanById != null) {
            final ClanData it = clanById;
            final int n = 0;
            this$0.forEachOnlineMember(it, (Function2<? super PlayerData, ? super Player, Unit>)$action);
            clanData = it;
        }
        else {
            clanData = null;
        }
        return clanData;
    }
    
    private static final boolean sendClanChatMessage$lambda$68$lambda$63(final PlayerData it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        final MemberRole role = it.getRole();
        return role != null && role.hasPermission(MemberPermission.CHAT_READ);
    }
    
    private static final Player sendClanChatMessage$lambda$68$lambda$64(final ActualClanController this$0, final PlayerData it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        final Server server = this$0.server;
        final UUID uuid = it.getUuid();
        Intrinsics.checkNotNull((Object)uuid);
        return server.getPlayer(uuid);
    }
    
    private static final Player sendClanChatMessage$lambda$68$lambda$66(final ActualClanController this$0, final UUID it) {
        return this$0.server.getPlayer(it);
    }
    
    private static final Unit sendClanChatMessage$lambda$68(final UUID $senderUuid, final ActualClanController this$0, final Player $sender, final String $content, final DataService.ReadSession $this$read) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: ldc_w           "$this$read"
        //     5: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     8: aload           $this$read
        //    10: aload_0         /* $senderUuid */
        //    11: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.player:(Ljava/util/UUID;)Lru/elementcraft/clans/model/entity/PlayerData;
        //    14: astore          callerData
        //    16: aload           callerData
        //    18: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getClan:()Lru/elementcraft/clans/model/entity/ClanData;
        //    21: dup            
        //    22: ifnonnull       34
        //    25: pop            
        //    26: new             Lru/elementcraft/clans/model/exception/CallerNotInClanException;
        //    29: dup            
        //    30: invokespecial   ru/elementcraft/clans/model/exception/CallerNotInClanException.<init>:()V
        //    33: athrow         
        //    34: astore          clan
        //    36: aload           callerData
        //    38: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getRole:()Lru/elementcraft/clans/model/MemberRole;
        //    41: dup            
        //    42: ifnull          63
        //    45: getstatic       ru/elementcraft/clans/model/MemberPermission.CHAT_WRITE:Lru/elementcraft/clans/model/MemberPermission;
        //    48: invokevirtual   ru/elementcraft/clans/model/MemberRole.hasPermission:(Lru/elementcraft/clans/model/MemberPermission;)Z
        //    51: iconst_1       
        //    52: if_icmpne       59
        //    55: iconst_1       
        //    56: goto            65
        //    59: iconst_0       
        //    60: goto            65
        //    63: pop            
        //    64: iconst_0       
        //    65: ifne            79
        //    68: new             Lru/elementcraft/clans/model/exception/NoPermissionException;
        //    71: dup            
        //    72: getstatic       ru/elementcraft/clans/model/MemberPermission.CHAT_WRITE:Lru/elementcraft/clans/model/MemberPermission;
        //    75: invokespecial   ru/elementcraft/clans/model/exception/NoPermissionException.<init>:(Lru/elementcraft/clans/model/MemberPermission;)V
        //    78: athrow         
        //    79: aload           callerData
        //    81: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getMuted:()Z
        //    84: ifeq            95
        //    87: new             Lru/elementcraft/clans/model/exception/CallerIsMutedException;
        //    90: dup            
        //    91: invokespecial   ru/elementcraft/clans/model/exception/CallerIsMutedException.<init>:()V
        //    94: athrow         
        //    95: aload_1         /* this$0 */
        //    96: aload           clan
        //    98: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getExperience:()D
        //   101: getstatic       ru/elementcraft/clans/model/ClanFeature.CHAT:Lru/elementcraft/clans/model/ClanFeature;
        //   104: invokevirtual   ru/elementcraft/clans/controller/ActualClanController.isClanFeatureAccessible:(DLru/elementcraft/clans/model/ClanFeature;)Z
        //   107: ifne            121
        //   110: new             Lru/elementcraft/clans/model/exception/NoClanFeatureException;
        //   113: dup            
        //   114: getstatic       ru/elementcraft/clans/model/ClanFeature.CHAT:Lru/elementcraft/clans/model/ClanFeature;
        //   117: invokespecial   ru/elementcraft/clans/model/exception/NoClanFeatureException.<init>:(Lru/elementcraft/clans/model/ClanFeature;)V
        //   120: athrow         
        //   121: aload_2         /* $sender */
        //   122: ldc_w           "elementclans.chat.cooldown.bypass"
        //   125: invokeinterface org/bukkit/entity/Player.hasPermission:(Ljava/lang/String;)Z
        //   130: ifne            215
        //   133: aload_1         /* this$0 */
        //   134: getfield        ru/elementcraft/clans/controller/ActualClanController.clanChatUnlockDates:Ljava/util/concurrent/ConcurrentHashMap;
        //   137: aload_0         /* $senderUuid */
        //   138: invokevirtual   java/util/concurrent/ConcurrentHashMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   141: checkcast       Ljava/time/Instant;
        //   144: astore          clanChatUnlockDate
        //   146: aload           clanChatUnlockDate
        //   148: dup            
        //   149: ifnull          170
        //   152: invokestatic    java/time/Instant.now:()Ljava/time/Instant;
        //   155: invokevirtual   java/time/Instant.isAfter:(Ljava/time/Instant;)Z
        //   158: iconst_1       
        //   159: if_icmpne       166
        //   162: iconst_1       
        //   163: goto            172
        //   166: iconst_0       
        //   167: goto            172
        //   170: pop            
        //   171: iconst_0       
        //   172: ifeq            185
        //   175: new             Lru/elementcraft/clans/model/exception/ClanChatCooldownException;
        //   178: dup            
        //   179: aload           clanChatUnlockDate
        //   181: invokespecial   ru/elementcraft/clans/model/exception/ClanChatCooldownException.<init>:(Ljava/time/Instant;)V
        //   184: athrow         
        //   185: aload_1         /* this$0 */
        //   186: getfield        ru/elementcraft/clans/controller/ActualClanController.clanChatUnlockDates:Ljava/util/concurrent/ConcurrentHashMap;
        //   189: checkcast       Ljava/util/Map;
        //   192: aload_0         /* $senderUuid */
        //   193: invokestatic    java/time/Instant.now:()Ljava/time/Instant;
        //   196: aload_1         /* this$0 */
        //   197: invokespecial   ru/elementcraft/clans/controller/ActualClanController.getConfig:()Lru/elementcraft/clans/configuration/Configuration;
        //   200: invokevirtual   ru/elementcraft/clans/configuration/Configuration.getClanChatCooldown:()Ljava/time/Duration;
        //   203: checkcast       Ljava/time/temporal/TemporalAmount;
        //   206: invokevirtual   java/time/Instant.plus:(Ljava/time/temporal/TemporalAmount;)Ljava/time/Instant;
        //   209: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   214: pop            
        //   215: aload_1         /* this$0 */
        //   216: invokespecial   ru/elementcraft/clans/controller/ActualClanController.getConfig:()Lru/elementcraft/clans/configuration/Configuration;
        //   219: invokevirtual   ru/elementcraft/clans/configuration/Configuration.getClanChatFormat:()Ljava/lang/String;
        //   222: iconst_3       
        //   223: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   226: astore          8
        //   228: aload           8
        //   230: iconst_0       
        //   231: ldc_w           "sender"
        //   234: aload_2         /* $sender */
        //   235: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   240: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   243: aastore        
        //   244: aload           8
        //   246: iconst_1       
        //   247: ldc_w           "role"
        //   250: aload           callerData
        //   252: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getRole:()Lru/elementcraft/clans/model/MemberRole;
        //   255: dup            
        //   256: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   259: aload_1         /* this$0 */
        //   260: invokespecial   ru/elementcraft/clans/controller/ActualClanController.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   263: invokevirtual   ru/elementcraft/clans/model/MemberRole.translate:(Lru/elementcraft/clans/configuration/MessagesConfiguration;)Lnet/kyori/adventure/text/ComponentLike;
        //   266: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   269: aastore        
        //   270: aload           8
        //   272: iconst_2       
        //   273: ldc_w           "text"
        //   276: aload_3         /* $content */
        //   277: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   280: aastore        
        //   281: aload           8
        //   283: aconst_null    
        //   284: iconst_2       
        //   285: aconst_null    
        //   286: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   289: astore          message
        //   291: aload           clan
        //   293: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getPlayers:()Ljava/util/Set;
        //   296: checkcast       Ljava/lang/Iterable;
        //   299: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   302: invokedynamic   BootstrapMethod #102, invoke:()Lkotlin/jvm/functions/Function1;
        //   307: invokestatic    kotlin/sequences/SequencesKt.filter:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   310: aload_1         /* this$0 */
        //   311: invokedynamic   BootstrapMethod #103, invoke:(Lru/elementcraft/clans/controller/ActualClanController;)Lkotlin/jvm/functions/Function1;
        //   316: invokestatic    kotlin/sequences/SequencesKt.mapNotNull:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   319: astore          8
        //   321: nop            
        //   322: iconst_0       
        //   323: istore          $i$f$forEach
        //   325: aload           $this$forEach$iv
        //   327: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //   332: astore          10
        //   334: aload           10
        //   336: invokeinterface java/util/Iterator.hasNext:()Z
        //   341: ifeq            376
        //   344: aload           10
        //   346: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   351: astore          element$iv
        //   353: aload           element$iv
        //   355: checkcast       Lorg/bukkit/entity/Player;
        //   358: astore          it
        //   360: iconst_0       
        //   361: istore          $i$a$-forEach-ActualClanController$sendClanChatMessage$1$3
        //   363: aload           it
        //   365: aload           message
        //   367: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   372: nop            
        //   373: goto            334
        //   376: nop            
        //   377: aload_1         /* this$0 */
        //   378: invokespecial   ru/elementcraft/clans/controller/ActualClanController.getConfig:()Lru/elementcraft/clans/configuration/Configuration;
        //   381: invokevirtual   ru/elementcraft/clans/configuration/Configuration.getClanChatSpyFormat:()Ljava/lang/String;
        //   384: iconst_4       
        //   385: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   388: astore          9
        //   390: aload           9
        //   392: iconst_0       
        //   393: ldc_w           "sender"
        //   396: aload_2         /* $sender */
        //   397: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   402: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   405: aastore        
        //   406: aload           9
        //   408: iconst_1       
        //   409: ldc_w           "role"
        //   412: aload           callerData
        //   414: invokevirtual   ru/elementcraft/clans/model/entity/PlayerData.getRole:()Lru/elementcraft/clans/model/MemberRole;
        //   417: dup            
        //   418: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   421: aload_1         /* this$0 */
        //   422: invokespecial   ru/elementcraft/clans/controller/ActualClanController.getMessages:()Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //   425: invokevirtual   ru/elementcraft/clans/model/MemberRole.translate:(Lru/elementcraft/clans/configuration/MessagesConfiguration;)Lnet/kyori/adventure/text/ComponentLike;
        //   428: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   431: aastore        
        //   432: aload           9
        //   434: iconst_2       
        //   435: ldc_w           "text"
        //   438: aload_3         /* $content */
        //   439: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   442: aastore        
        //   443: aload           9
        //   445: iconst_3       
        //   446: ldc_w           "clan_name"
        //   449: aload           clan
        //   451: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.getDisplayName:()Lnet/kyori/adventure/text/Component;
        //   454: dup            
        //   455: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   458: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   461: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   464: aastore        
        //   465: aload           9
        //   467: aconst_null    
        //   468: iconst_2       
        //   469: aconst_null    
        //   470: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   473: astore          spyMessage
        //   475: aload_1         /* this$0 */
        //   476: getfield        ru/elementcraft/clans/controller/ActualClanController.clanChatSpies:Ljava/util/Set;
        //   479: dup            
        //   480: ldc_w           "clanChatSpies"
        //   483: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   486: checkcast       Ljava/lang/Iterable;
        //   489: invokestatic    kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
        //   492: aload_1         /* this$0 */
        //   493: invokedynamic   BootstrapMethod #104, invoke:(Lru/elementcraft/clans/controller/ActualClanController;)Lkotlin/jvm/functions/Function1;
        //   498: invokestatic    kotlin/sequences/SequencesKt.mapNotNull:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //   501: astore          9
        //   503: nop            
        //   504: iconst_0       
        //   505: istore          $i$f$forEach
        //   507: aload           $this$forEach$iv
        //   509: invokeinterface kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //   514: astore          11
        //   516: aload           11
        //   518: invokeinterface java/util/Iterator.hasNext:()Z
        //   523: ifeq            558
        //   526: aload           11
        //   528: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   533: astore          element$iv
        //   535: aload           element$iv
        //   537: checkcast       Lorg/bukkit/entity/Player;
        //   540: astore          it
        //   542: iconst_0       
        //   543: istore          $i$a$-forEach-ActualClanController$sendClanChatMessage$1$5
        //   545: aload           it
        //   547: aload           spyMessage
        //   549: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   554: nop            
        //   555: goto            516
        //   558: nop            
        //   559: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   562: areturn        
        //    MethodParameters:
        //  Name         Flags      
        //  -----------  ---------
        //  $senderUuid  SYNTHETIC
        //  this$0       SYNTHETIC
        //  $sender      SYNTHETIC
        //  $content     SYNTHETIC
        //  $this$read   
        //    StackMapTable: 00 10 FF 00 22 00 06 07 05 9D 07 00 02 07 03 B3 07 03 BA 07 01 43 07 07 E1 00 01 07 08 2A FC 00 18 07 08 2A 43 07 06 2C 41 01 0D 0F 19 FC 00 2C 07 03 AB 43 07 03 AB 41 01 0C FA 00 1D FF 00 76 00 0B 07 05 9D 07 00 02 07 03 B3 07 03 BA 07 01 43 07 07 E1 07 08 2A 07 03 C7 07 04 8E 01 07 04 94 00 00 29 FF 00 8B 00 0C 07 05 9D 07 00 02 07 03 B3 07 03 BA 07 01 43 07 07 E1 07 08 2A 07 03 C7 07 03 C7 07 04 8E 01 07 04 94 00 00 29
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
    
    private static final Unit changeFaction$lambda$69(final String $clanName, final Faction $faction, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final ClanData clanByName = $this$modify.clanByName($clanName);
        if (clanByName == null) {
            throw new NoSuchClanException($clanName);
        }
        final ClanData clan = clanByName;
        clan.setFaction($faction);
        return Unit.INSTANCE;
    }
    
    private static final Unit setExperience$lambda$70(final String $clanName, final double $experience, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final ClanData clanByName = $this$modify.clanByName($clanName);
        if (clanByName == null) {
            throw new NoSuchClanException($clanName);
        }
        final ClanData clan = clanByName;
        clan.setExperience($experience);
        return Unit.INSTANCE;
    }
    
    private static final ClanBankDepositResult depositToClanBank$lambda$77(final Player $caller, final ActualClanController this$0, final long $amount, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData player = $this$modify.player(uniqueId);
        final ClanData clan2 = player.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberRole role = player.getRole();
        if (role == null || !role.hasPermission(MemberPermission.BANK_DEPOSIT)) {
            throw new NoPermissionException(MemberPermission.BANK_DEPOSIT);
        }
        final Long clanBankLimit = this$0.getClanBankLimit(clan.getExperience());
        if (clanBankLimit == null) {
            throw new NoClanFeatureException(ClanFeature.BANK);
        }
        final long bankLimit = clanBankLimit;
        final long freeLimitSpace = bankLimit - clan.getBalance();
        if ($amount > freeLimitSpace) {
            throw new ClanBankLimitExceeded(freeLimitSpace);
        }
        if (!((Economy)this$0.economy.get()).withdrawPlayer((OfflinePlayer)$caller, (double)$amount).transactionSuccess()) {
            throw new CallerNotEnoughVaultBalanceException((double)$amount, ((Economy)this$0.economy.get()).getBalance((OfflinePlayer)$caller));
        }
        clan.setBalance(clan.getBalance() + $amount);
        final DataService dataService = this$0.dataService;
        final Integer id = clan.getId();
        Intrinsics.checkNotNull((Object)id);
        final int intValue = id;
        final MemberRole role2 = player.getRole();
        Intrinsics.checkNotNull((Object)role2);
        final String name = $caller.getName();
        Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
        final UUID uniqueId2 = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
        final Instant now = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
        dataService.saveBankTransaction(intValue, new BankTransaction(role2, name, uniqueId2, $amount, now));
        final long balance = clan.getBalance();
        final String name2 = clan.getName();
        Intrinsics.checkNotNull((Object)name2);
        return new ClanBankDepositResult(balance, name2);
    }
    
    private static final ClanBankWithdrawResult withdrawFromClanBank$lambda$78(final Player $caller, final long $amount, final ActualClanController this$0, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData player = $this$modify.player(uniqueId);
        final ClanData clan2 = player.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberRole role = player.getRole();
        if (role == null || !role.hasPermission(MemberPermission.BANK_WITHDRAW)) {
            throw new NoPermissionException(MemberPermission.BANK_WITHDRAW);
        }
        if (clan.getBalance() < $amount) {
            throw new NotEnoughBankClanBalanceException($amount, clan.getBalance());
        }
        if (!((Economy)this$0.economy.get()).depositPlayer((OfflinePlayer)$caller, (double)$amount).transactionSuccess()) {
            throw new VaultTransactionException();
        }
        clan.setBalance(clan.getBalance() - $amount);
        final DataService dataService = this$0.dataService;
        final Integer id = clan.getId();
        Intrinsics.checkNotNull((Object)id);
        final int intValue = id;
        final MemberRole role2 = player.getRole();
        Intrinsics.checkNotNull((Object)role2);
        final String name = $caller.getName();
        Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
        final UUID uniqueId2 = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId2, "getUniqueId(...)");
        final long amountDelta = -$amount;
        final Instant now = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
        dataService.saveBankTransaction(intValue, new BankTransaction(role2, name, uniqueId2, amountDelta, now));
        return new ClanBankWithdrawResult(clan.getBalance());
    }
    
    private static final Unit setClanHome$lambda$79(final Player $caller, final ActualClanController this$0, final Location $location, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData player = $this$modify.player(uniqueId);
        final ClanData clan2 = player.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberRole role = player.getRole();
        if (role == null || !role.hasPermission(MemberPermission.HOME_SET)) {
            throw new NoPermissionException(MemberPermission.HOME_SET);
        }
        if (!this$0.isClanFeatureAccessible(clan.getExperience(), ClanFeature.HOME)) {
            throw new NoClanFeatureException(ClanFeature.HOME);
        }
        clan.setHomeLocation(LocationSerializer.Companion.toString($location));
        return Unit.INSTANCE;
    }
    
    private static final Location teleportToClanHome$lambda$83$lambda$81$lambda$80(final ActualClanController this$0, final String $it) {
        return LocationSerializer.Companion.fromString(this$0.server, $it).clone();
    }
    
    private static final boolean teleportToClanHome$lambda$83$lambda$82(final Player $caller, final Location $location) {
        return $caller.teleport($location);
    }
    
    private static final Promise teleportToClanHome$lambda$83(final Player $caller, final ActualClanController this$0, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData player = $this$read.player(uniqueId);
        final ClanData clan2 = player.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberRole role = player.getRole();
        if (role == null || !role.hasPermission(MemberPermission.HOME_USE)) {
            throw new NoPermissionException(MemberPermission.HOME_USE);
        }
        if (!this$0.isClanFeatureAccessible(clan.getExperience(), ClanFeature.HOME)) {
            throw new NoClanFeatureException(ClanFeature.HOME);
        }
        final String homeLocation = clan.getHomeLocation();
        if (homeLocation != null) {
            final String it = homeLocation;
            final int n = 0;
            final Location location2 = (Location)ExtensionsKt.runSync(ActualClanController::teleportToClanHome$lambda$83$lambda$81$lambda$80).join();
            if (location2 != null) {
                final Location location = location2;
                return ExtensionsKt.runSync(ActualClanController::teleportToClanHome$lambda$83$lambda$82);
            }
        }
        throw new NoClanHomeException();
    }
    
    private static final ToggleFriendlyFireResult toggleFriendlyFire$lambda$84(final Player $caller, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData player = $this$modify.player(uniqueId);
        final ClanData clan2 = player.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberRole role = player.getRole();
        if (role == null || !role.hasPermission(MemberPermission.TOGGLE_FRIENDLY_FIRE)) {
            throw new NoPermissionException(MemberPermission.TOGGLE_FRIENDLY_FIRE);
        }
        clan.setFriendlyFireEnabled(!clan.getFriendlyFireEnabled());
        final boolean friendlyFireEnabled = clan.getFriendlyFireEnabled();
        final Integer id = clan.getId();
        Intrinsics.checkNotNull((Object)id);
        return new ToggleFriendlyFireResult(friendlyFireEnabled, id);
    }
    
    private static final Unit broadcastClanMessage$lambda$86$lambda$85(final Component $message, final PlayerData <unused var>, final Player player) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        player.sendMessage($message);
        return Unit.INSTANCE;
    }
    
    private static final Unit broadcastClanMessage$lambda$86(final UUID $playerUuid, final ActualClanController this$0, final String $text, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final PlayerData playerData = $this$modify.player($playerUuid);
        final ClanData clan = playerData.getClan();
        if (clan == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clanData = clan;
        if (!this$0.isClanFeatureAccessible(clanData.getExperience(), ClanFeature.BROADCAST)) {
            throw new NoClanFeatureException(ClanFeature.BROADCAST);
        }
        final MemberRole role = playerData.getRole();
        if (role == null || !role.hasPermission(MemberPermission.BROADCAST)) {
            throw new NoPermissionException(MemberPermission.BROADCAST);
        }
        final Instant instant;
        final Instant unlockDate = instant = this$0.broadcastUnlockDates.get($playerUuid);
        if (instant != null && instant.isAfter(Instant.now())) {
            throw new BroadcastCooldownException(unlockDate);
        }
        this$0.broadcastUnlockDates.put($playerUuid, Instant.now().plus((TemporalAmount)this$0.getConfig().getBroadcastCooldown()));
        clanData.setBroadcastMessage($text);
        final Component message = this$0.formatBroadcastMessage($text);
        this$0.forEachOnlineMember(clanData, (Function2<? super PlayerData, ? super Player, Unit>)ActualClanController::broadcastClanMessage$lambda$86$lambda$85);
        return Unit.INSTANCE;
    }
    
    private static final Component fetchBroadcastMessageFor$lambda$88(final Player $player, final ActualClanController this$0, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan = $this$read.player(uniqueId).getClan();
        if (clan != null) {
            final String broadcastMessage = clan.getBroadcastMessage();
            if (broadcastMessage != null) {
                final String it = broadcastMessage;
                final int n = 0;
                return this$0.formatBroadcastMessage(it);
            }
        }
        return null;
    }
    
    private static final ChestData openClanChest$lambda$89(final Player $player, final ActualClanController this$0, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData playerData = $this$read.player(uniqueId);
        final ClanData clan = playerData.getClan();
        if (clan == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clanData = clan;
        final Integer clanChestSlots = this$0.getClanChestSlots(clanData.getExperience());
        if (clanChestSlots == null) {
            throw new NoClanFeatureException(ClanFeature.CHEST);
        }
        final int slots = clanChestSlots;
        final MemberRole role = playerData.getRole();
        if (role == null || !role.hasPermission(MemberPermission.CHEST_READ)) {
            throw new NoPermissionException(MemberPermission.CHEST_READ);
        }
        final MemberRole role2 = playerData.getRole();
        final boolean writeAccess = role2 != null && role2.hasPermission(MemberPermission.CHEST_WRITE);
        final Integer id = clanData.getId();
        Intrinsics.checkNotNull((Object)id);
        return new ChestData(writeAccess, id, clanData.getChestContentsJson(), slots);
    }
    
    private static final int getPlayerDeathRating$lambda$90(final UUID $playerUuid, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        return $this$read.player($playerUuid).getDaysJoinedServer();
    }
    
    private static final double getPlayerKillRating$lambda$92(final UUID $playerUuid, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final Double killRating = $this$read.player($playerUuid).getKillRating();
        return (killRating != null) ? killRating : 0.0;
    }
    
    private static final Long getClanTotalRating$lambda$95(final int $clanId, final ActualClanController this$0, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final ClanData clanById = $this$read.clanById($clanId);
        Long value;
        if (clanById != null) {
            final ClanData it = clanById;
            final int n = 0;
            value = this$0.getClanTotalRating(it);
        }
        else {
            value = null;
        }
        return value;
    }
    
    private static final Unit mute$lambda$96(final UUID $callerUuid, final UUID $targetUuid, final ActualClanController this$0, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final PlayerData callerData = $this$modify.player($callerUuid);
        final ClanData clan2 = callerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberRole role = callerData.getRole();
        if (role == null || !role.hasPermission(MemberPermission.MUTE)) {
            throw new NoPermissionException(MemberPermission.MUTE);
        }
        final PlayerData targetData = $this$modify.player($targetUuid);
        if (!Intrinsics.areEqual((Object)clan, (Object)targetData.getClan())) {
            throw new TargetNotInCallerClanException(new LocalOfflinePlayer(this$0.server, $targetUuid));
        }
        final MemberRole role2 = callerData.getRole();
        Intrinsics.checkNotNull((Object)role2);
        final int weight = role2.getWeight();
        final MemberRole role3 = targetData.getRole();
        Intrinsics.checkNotNull((Object)role3);
        if (weight < role3.getWeight()) {
            throw new TargetRoleIsTooHighException(new LocalOfflinePlayer(this$0.server, $targetUuid));
        }
        if (targetData.getMuted()) {
            throw new TargetAlreadyMutedException(new LocalOfflinePlayer(this$0.server, $targetUuid));
        }
        targetData.setMuted(true);
        return Unit.INSTANCE;
    }
    
    private static final Unit unmute$lambda$97(final Player $caller, final LocalOfflinePlayer $target, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData callerData = $this$modify.player(uniqueId);
        final ClanData clan2 = callerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberRole role = callerData.getRole();
        if (role == null || !role.hasPermission(MemberPermission.MUTE)) {
            throw new NoPermissionException(MemberPermission.MUTE);
        }
        final PlayerData targetData = $this$modify.player($target.getUniqueId());
        if (!Intrinsics.areEqual((Object)clan, (Object)targetData.getClan())) {
            throw new TargetNotInCallerClanException($target);
        }
        final MemberRole role2 = callerData.getRole();
        Intrinsics.checkNotNull((Object)role2);
        final int weight = role2.getWeight();
        final MemberRole role3 = targetData.getRole();
        Intrinsics.checkNotNull((Object)role3);
        if (weight < role3.getWeight()) {
            throw new TargetRoleIsTooHighException($target);
        }
        if (!targetData.getMuted()) {
            throw new TargetNotMutedException($target);
        }
        targetData.setMuted(false);
        return Unit.INSTANCE;
    }
    
    private static final ClanDataSnapshot getRatingTop$lambda$101(final ActualClanController this$0, final ClanDataSnapshot.Parameters[] $parameters, final int it) {
        return this$0.getClanInformation(it, (ClanDataSnapshot.Parameters[])Arrays.copyOf($parameters, $parameters.length));
    }
    
    private static final ClanDataSnapshot getClanInformation$lambda$103(final String $clanName, final ClanDataSnapshot.Parameters[] $parameters, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final ClanData clanByName = $this$read.clanByName($clanName);
        if (clanByName != null) {
            final ClanData it = clanByName;
            final int n = 0;
            final ClanDataSnapshot snapshot = $this$read.createSnapshot(it, (ClanDataSnapshot.Parameters[])Arrays.copyOf($parameters, $parameters.length));
            if (snapshot != null) {
                return snapshot;
            }
        }
        throw new NoSuchClanException($clanName);
    }
    
    private static final ClanDataSnapshot getClanInformation$lambda$105(final int $clanId, final ClanDataSnapshot.Parameters[] $parameters, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final ClanData clanById = $this$read.clanById($clanId);
        ClanDataSnapshot snapshot;
        if (clanById != null) {
            final ClanData it = clanById;
            final int n = 0;
            snapshot = $this$read.createSnapshot(it, (ClanDataSnapshot.Parameters[])Arrays.copyOf($parameters, $parameters.length));
        }
        else {
            snapshot = null;
        }
        return snapshot;
    }
    
    private static final PlayerDataSnapshot getPlayerInformation$lambda$106(final UUID $playerUuid, final PlayerDataSnapshot.Parameters[] $parameters, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        return $this$read.createSnapshot($this$read.player($playerUuid), (PlayerDataSnapshot.Parameters[])Arrays.copyOf($parameters, $parameters.length));
    }
    
    private static final Unit setRole$lambda$107(final UUID $callerUUID, final ActualClanController this$0, final MemberPermission $requiredPermission, final UUID $targetUuid, final MemberRole $role, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final PlayerData callerData = $this$modify.player($callerUUID);
        final ClanData clan2 = callerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        if (!this$0.isClanFeatureAccessible(clan.getExperience(), ClanFeature.ROLES)) {
            throw new NoClanFeatureException(ClanFeature.ROLES);
        }
        final MemberRole role = callerData.getRole();
        if (role == null || !role.hasPermission($requiredPermission)) {
            throw new NoPermissionException($requiredPermission);
        }
        final PlayerData targetData = $this$modify.player($targetUuid);
        if (!Intrinsics.areEqual((Object)targetData.getClan(), (Object)clan)) {
            throw new TargetNotInCallerClanException(new LocalOfflinePlayer(this$0.server, $targetUuid));
        }
        final MemberRole role2 = callerData.getRole();
        Intrinsics.checkNotNull((Object)role2);
        final int weight = role2.getWeight();
        final MemberRole role3 = targetData.getRole();
        Intrinsics.checkNotNull((Object)role3);
        if (weight < role3.getWeight()) {
            throw new TargetRoleIsTooHighException(new LocalOfflinePlayer(this$0.server, $targetUuid));
        }
        targetData.setRole($role);
        return Unit.INSTANCE;
    }
    
    private static final int kick$lambda$108(final UUID $callerUUID, final UUID $targetUUID, final LocalOfflinePlayer $targetOfflinePlayer, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final PlayerData callerData = $this$modify.player($callerUUID);
        final ClanData clan2 = callerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberRole role = callerData.getRole();
        if (role == null || !role.hasPermission(MemberPermission.KICK)) {
            throw new NoPermissionException(MemberPermission.KICK);
        }
        final PlayerData targetData = $this$modify.player($targetUUID);
        if (!Intrinsics.areEqual((Object)targetData.getClan(), (Object)clan)) {
            throw new TargetNotInCallerClanException($targetOfflinePlayer);
        }
        final MemberRole role2 = callerData.getRole();
        Intrinsics.checkNotNull((Object)role2);
        final int weight = role2.getWeight();
        final MemberRole role3 = targetData.getRole();
        Intrinsics.checkNotNull((Object)role3);
        if (weight < role3.getWeight()) {
            throw new TargetRoleIsTooHighException($targetOfflinePlayer);
        }
        $this$modify.quitClan(targetData);
        final Integer id = clan.getId();
        Intrinsics.checkNotNull((Object)id);
        return id;
    }
    
    private static final ClanLeaveResult leaveClan$lambda$109(final UUID $callerUUID, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final PlayerData callerData = $this$modify.player($callerUUID);
        final ClanData clan2 = callerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        if (callerData.getRole() == MemberRole.LEADER) {
            throw new LeaderCannotLeaveClanException();
        }
        $this$modify.quitClan(callerData);
        final Integer id = clan.getId();
        Intrinsics.checkNotNull((Object)id);
        return new ClanLeaveResult(id);
    }
    
    private static final BuyLevelResult buyLevel$lambda$110(final UUID $callerUuid, final ActualClanController this$0, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final PlayerData callerData = $this$modify.player($callerUuid);
        final ClanData clan2 = callerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final double currentExperience = clan.getExperience();
        final int nextLevel = this$0.getClanLevel(currentExperience) + 1;
        final Double experienceForLevel = this$0.getExperienceForLevel(nextLevel);
        if (experienceForLevel == null) {
            throw new CallerClanIsOnMaxLevelException();
        }
        final double nextLevelExperience = experienceForLevel;
        final PlayerPointsAPI playerPointsAPI = PlayerPoints.getInstance().getAPI();
        if (!playerPointsAPI.take($callerUuid, this$0.getConfig().getLevelPrice())) {
            throw new CallerNotEnoughPlayerPointsBalanceException(this$0.getConfig().getLevelPrice(), playerPointsAPI.look($callerUuid));
        }
        clan.setExperience(nextLevelExperience);
        final PlayerData playerData = callerData;
        final Integer levelsBought = callerData.getLevelsBought();
        playerData.setLevelsBought(((levelsBought != null) ? levelsBought : 0) + 1);
        final Integer id = clan.getId();
        Intrinsics.checkNotNull((Object)id);
        final int intValue = id;
        final int newLevel = nextLevel;
        final double experience = clan.getExperience();
        final String name = clan.getName();
        Intrinsics.checkNotNull((Object)name);
        return new BuyLevelResult(intValue, newLevel, experience, name);
    }
    
    private static final boolean buyLevel$lambda$112$lambda$111(final ActualClanController this$0, final String $callerName) {
        return this$0.server.dispatchCommand((CommandSender)this$0.server.getConsoleSender(), "ep add " + $callerName + " \u041f\u043e\u043a\u0443\u043f\u043a\u0430_\u041a\u043b\u0430\u043d\u0423\u0440\u043e\u0432\u043d\u044f");
    }
    
    private static final BuyExperienceBoostResult buyExpBoost$lambda$113(final UUID $callerUuid, final int $amount, final ActualClanController this$0, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final PlayerData callerData = $this$modify.player($callerUuid);
        final ClanData clan2 = callerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final int price = $amount * this$0.getConfig().getExpBoostPrice();
        final PlayerPointsAPI playerPointsAPI = PlayerPoints.getInstance().getAPI();
        if (!playerPointsAPI.take($callerUuid, price)) {
            throw new CallerNotEnoughPlayerPointsBalanceException(price, playerPointsAPI.look($callerUuid));
        }
        clan.setExperienceBoostCount(clan.getExperienceBoostCount() + $amount);
        final PlayerData playerData = callerData;
        final Integer boostsBought = callerData.getBoostsBought();
        playerData.setBoostsBought(((boostsBought != null) ? boostsBought : 0) + $amount);
        final Integer id = clan.getId();
        Intrinsics.checkNotNull((Object)id);
        final int intValue = id;
        final String name = clan.getName();
        Intrinsics.checkNotNull((Object)name);
        return new BuyExperienceBoostResult(intValue, name, clan.getExperienceBoostCount());
    }
    
    private static final ToggleClanEffectsResult toggleClanEffects$lambda$115(final Player $caller, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData callerData = $this$modify.player(uniqueId);
        if (callerData.getClan() == null) {
            throw new CallerNotInClanException();
        }
        callerData.setClanEffectsEnabled(!callerData.getClanEffectsEnabled());
        return new ToggleClanEffectsResult(callerData.getClanEffectsEnabled());
    }
    
    private static final UUID disbandClan$lambda$117$lambda$116(final PlayerData it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        final UUID uuid = it.getUuid();
        Intrinsics.checkNotNull((Object)uuid);
        return uuid;
    }
    
    private static final ClanDisbandResult disbandClan$lambda$117(final Player $caller, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData callerData = $this$modify.player(uniqueId);
        final ClanData clan2 = callerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberRole role = callerData.getRole();
        if (role == null || !role.hasPermission(MemberPermission.DISBAND_CLAN)) {
            throw new NoPermissionException(MemberPermission.DISBAND_CLAN);
        }
        final Integer id = clan.getId();
        Intrinsics.checkNotNull((Object)id);
        final int clanId = id;
        final String name = clan.getName();
        Intrinsics.checkNotNull((Object)name);
        final String clanName = name;
        final HashSet membersUuids = SequencesKt.toHashSet(SequencesKt.map(CollectionsKt.asSequence((Iterable)clan.getPlayers()), ActualClanController::disbandClan$lambda$117$lambda$116));
        $this$modify.removeClan(clan);
        return new ClanDisbandResult(clanId, clanName, membersUuids);
    }
    
    private static final LocalOfflinePlayer disbandClan$lambda$118(final ActualClanController this$0, final UUID it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return new LocalOfflinePlayer(this$0.server, it);
    }
    
    private static final PlayerQuitClanEvent disbandClan$lambda$119(final ClanDisbandResult $result, final LocalOfflinePlayer it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return new PlayerQuitClanEvent(it, $result.getClanId());
    }
    
    private static final UUID disbandClan$lambda$122$lambda$121(final PlayerData it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        final UUID uuid = it.getUuid();
        Intrinsics.checkNotNull((Object)uuid);
        return uuid;
    }
    
    private static final ClanDisbandResult disbandClan$lambda$122(final String $clanName, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final ClanData clanByName = $this$modify.clanByName($clanName);
        if (clanByName == null) {
            throw new NoSuchClanException($clanName);
        }
        final ClanData clan = clanByName;
        final Integer id = clan.getId();
        Intrinsics.checkNotNull((Object)id);
        final int clanId = id;
        final HashSet membersUuids = SequencesKt.toHashSet(SequencesKt.map(CollectionsKt.asSequence((Iterable)clan.getPlayers()), ActualClanController::disbandClan$lambda$122$lambda$121));
        $this$modify.removeClan(clan);
        return new ClanDisbandResult(clanId, $clanName, membersUuids);
    }
    
    private static final LocalOfflinePlayer disbandClan$lambda$123(final ActualClanController this$0, final UUID it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return new LocalOfflinePlayer(this$0.server, it);
    }
    
    private static final PlayerQuitClanEvent disbandClan$lambda$124(final ClanDisbandResult $result, final LocalOfflinePlayer it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return new PlayerQuitClanEvent(it, $result.getClanId());
    }
    
    private static final List getClanTopByExperience$lambda$127(final int $skip, final int $limit, final ClanDataSnapshot.Parameters[] $parameters, final DataService.ReadSession $this$read) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$read"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_3         /* $this$read */
        //     8: iload_0         /* $skip */
        //     9: iload_1         /* $limit */
        //    10: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.getClansTopByExperience:(II)Ljava/util/List;
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore          $this$map$iv
        //    18: iconst_0       
        //    19: istore          $i$f$map
        //    21: aload           $this$map$iv
        //    23: astore          6
        //    25: new             Ljava/util/ArrayList;
        //    28: dup            
        //    29: aload           $this$map$iv
        //    31: bipush          10
        //    33: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    36: invokespecial   java/util/ArrayList.<init>:(I)V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$mapTo
        //    47: aload           $this$mapTo$iv$iv
        //    49: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    54: astore          9
        //    56: aload           9
        //    58: invokeinterface java/util/Iterator.hasNext:()Z
        //    63: ifeq            116
        //    66: aload           9
        //    68: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    73: astore          item$iv$iv
        //    75: aload           destination$iv$iv
        //    77: aload           item$iv$iv
        //    79: checkcast       Lru/elementcraft/clans/model/entity/ClanData;
        //    82: astore          11
        //    84: astore          13
        //    86: iconst_0       
        //    87: istore          $i$a$-map-ActualClanController$getClanTopByExperience$1$1
        //    89: aload_3         /* $this$read */
        //    90: aload           it
        //    92: aload_2         /* $parameters */
        //    93: aload_2         /* $parameters */
        //    94: arraylength    
        //    95: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //    98: checkcast       [Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;
        //   101: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.createSnapshot:(Lru/elementcraft/clans/model/entity/ClanData;[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Lru/elementcraft/clans/model/ClanDataSnapshot;
        //   104: aload           13
        //   106: swap           
        //   107: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   112: pop            
        //   113: goto            56
        //   116: aload           destination$iv$iv
        //   118: checkcast       Ljava/util/List;
        //   121: nop            
        //   122: areturn        
        //    MethodParameters:
        //  Name         Flags      
        //  -----------  ---------
        //  $skip        SYNTHETIC
        //  $limit       SYNTHETIC
        //  $parameters  SYNTHETIC
        //  $this$read   
        //    StackMapTable: 00 02 FF 00 38 00 0A 01 01 07 0C 60 07 01 43 07 04 B4 01 07 04 B4 07 05 83 01 07 04 94 00 00 3B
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
    
    private static final boolean inputUniqueClanName$lambda$129$lambda$128(final String $clanName, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        return $this$read.clanByName($clanName) != null;
    }
    
    private static final boolean inputUniqueClanName$lambda$129(final Player $player, final ActualClanController this$0, final String $currentName, final String text) {
        Intrinsics.checkNotNullParameter((Object)text, "text");
        if (StringsKt.contains$default((CharSequence)text, (CharSequence)"&k", false, 2, (Object)null)) {
            AdventureExtensionsKt.sendChatMiniMessage((CommandSender)$player, this$0.getMessages().getClanNameInput().getErrorPattern());
            return false;
        }
        final String clanName = ExtensionsKt.stripMiniMessageTags(ExtensionsKt.stripLegacyColors(ExtensionsKt.translateAlternateColorCodes(text, '&')));
        if (!new IntRange(this$0.getConfig().getClanNameLengthMin(), this$0.getConfig().getClanNameLengthMax()).contains(clanName.length())) {
            AdventureExtensionsKt.sendChatMiniMessage((CommandSender)$player, this$0.getMessages().getClanNameInput().getErrorLength());
            return false;
        }
        if (!this$0.clanNamePattern.matches((CharSequence)clanName)) {
            AdventureExtensionsKt.sendChatMiniMessage((CommandSender)$player, this$0.getMessages().getClanNameInput().getErrorPattern());
            return false;
        }
        if (!Intrinsics.areEqual((Object)clanName, (Object)$currentName) && this$0.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends Boolean>)ActualClanController::inputUniqueClanName$lambda$129$lambda$128)) {
            AdventureExtensionsKt.sendChatMiniMessage((CommandSender)$player, this$0.getMessages().getClanNameInput().getErrorUniqueness());
            return false;
        }
        return true;
    }
    
    private static final RenameClanResult renameClan$lambda$131(final Player $caller, final ActualClanController this$0, final String $rawName, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData callerData = $this$modify.player(uniqueId);
        final ClanData clan2 = callerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberRole role = callerData.getRole();
        if (role == null || !role.hasPermission(MemberPermission.RENAME_CLAN)) {
            throw new NoPermissionException(MemberPermission.RENAME_CLAN);
        }
        Object newName = null;
        Object newDisplayName = null;
        final Pair it = this$0.decomposeToNameAndDisplayName($rawName);
        final int n = 0;
        newName = it.getFirst();
        newDisplayName = it.getSecond();
        clan.setName((String)newName);
        clan.setDisplayName((Component)newDisplayName);
        return new RenameClanResult((Component)newDisplayName);
    }
    
    private static final void recall$lambda$133$lambda$132(final ActualClanController this$0, final ClanData $clan) {
        final ConcurrentHashMap<Integer, UUID> activeRecalls = this$0.activeRecalls;
        final Integer id = $clan.getId();
        Intrinsics.checkNotNull((Object)id);
        activeRecalls.remove(id);
        final ConcurrentHashMap<Integer, Collection<UUID>> activeRecallsUsages = this$0.activeRecallsUsages;
        final Integer id2 = $clan.getId();
        Intrinsics.checkNotNull((Object)id2);
        activeRecallsUsages.remove(id2);
    }
    
    private static final RecallResult recall$lambda$133(final UUID $callerUuid, final ActualClanController this$0, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final PlayerData callerData = $this$modify.player($callerUuid);
        final ClanData clan2 = callerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final ClanFeature feature = ClanFeature.RECALL;
        if (!this$0.isClanFeatureAccessible(clan.getExperience(), feature)) {
            throw new NoClanFeatureException(feature);
        }
        final MemberRole role = callerData.getRole();
        if (role == null || !role.hasPermission(MemberPermission.RECALL)) {
            throw new NoPermissionException(MemberPermission.RECALL);
        }
        final ConcurrentHashMap<Integer, Instant> recallUnlockDates = this$0.recallUnlockDates;
        final Integer id = clan.getId();
        Intrinsics.checkNotNull((Object)id);
        final Instant instant;
        final Instant unlockDate = instant = recallUnlockDates.get(id);
        if (instant != null && instant.isAfter(Instant.now())) {
            throw new ClanRecallCooldownException(unlockDate);
        }
        final Map map = this$0.recallUnlockDates;
        final Integer id2 = clan.getId();
        Intrinsics.checkNotNull((Object)id2);
        map.put(id2, Instant.now().plus((TemporalAmount)this$0.getConfig().getRecallCooldown()));
        final Map map2 = this$0.activeRecalls;
        final Integer id3 = clan.getId();
        Intrinsics.checkNotNull((Object)id3);
        map2.put(id3, $callerUuid);
        final ConcurrentHashMap<Integer, Collection<UUID>> activeRecallsUsages = this$0.activeRecallsUsages;
        final Integer id4 = clan.getId();
        Intrinsics.checkNotNull((Object)id4);
        activeRecallsUsages.remove(id4);
        Schedulers.builder().async().after(ExtensionsKt.toTicks(this$0.getConfig().getRecallLiveTime())).run(ActualClanController::recall$lambda$133$lambda$132);
        final Integer id5 = clan.getId();
        Intrinsics.checkNotNull((Object)id5);
        return new RecallResult(id5);
    }
    
    private static final int recallAccept$lambda$134(final Player $caller, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final UUID uniqueId = $caller.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final PlayerData callerData = $this$modify.player(uniqueId);
        final ClanData clan2 = callerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final Integer id = clan.getId();
        Intrinsics.checkNotNull((Object)id);
        return id;
    }
    
    private static final Collection recallAccept$lambda$135(final Integer <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        return new LinkedHashSet();
    }
    
    private static final Collection recallAccept$lambda$136(final Function1 $tmp0, final Object p0) {
        return (Collection)$tmp0.invoke(p0);
    }
    
    private static final boolean recallAccept$lambda$137(final Player $caller, final Player $targetPlayer) {
        return $caller.teleport((Entity)$targetPlayer);
    }
    
    private static final Unit transfer$lambda$138(final UUID $callerUuid, final UUID $targetUuid, final ActualClanController this$0, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final PlayerData callerData = $this$modify.player($callerUuid);
        final ClanData clan2 = callerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberRole role = callerData.getRole();
        if (role == null || !role.hasPermission(MemberPermission.TRANSFER_OWNERSHIP)) {
            throw new NoPermissionException(MemberPermission.TRANSFER_OWNERSHIP);
        }
        final PlayerData targetData = $this$modify.player($targetUuid);
        if (!Intrinsics.areEqual((Object)targetData.getClan(), (Object)clan)) {
            throw new TargetNotInCallerClanException(new LocalOfflinePlayer(this$0.server, $targetUuid));
        }
        callerData.setRole(MemberRole.PLAYER);
        targetData.setRole(MemberRole.LEADER);
        return Unit.INSTANCE;
    }
    
    private static final Unit toggleFactionLeaderPrefix$lambda$139(final UUID $callerUuid, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final PlayerData callerData = $this$modify.player($callerUuid);
        final ClanData clan2 = callerData.getClan();
        if (clan2 == null) {
            throw new CallerNotInClanException();
        }
        final ClanData clan = clan2;
        final MemberRole role = callerData.getRole();
        if (role == null || !role.hasPermission(MemberPermission.TOGGLE_PREFIX)) {
            throw new NoPermissionException(MemberPermission.TOGGLE_PREFIX);
        }
        final ClanData clanData = clan;
        final Boolean factionLeaderPrefixEnabled = clan.isFactionLeaderPrefixEnabled();
        clanData.setFactionLeaderPrefixEnabled(factionLeaderPrefixEnabled != null && !factionLeaderPrefixEnabled);
        return Unit.INSTANCE;
    }
    
    private static final Unit handleDeath$lambda$141$lambda$140(final PlayerData it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        it.setTotalDeaths(it.getTotalDeaths() + 1);
        return Unit.INSTANCE;
    }
    
    private static final PlayerData handleDeath$lambda$141(final UUID $playerUuid, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        return $this$modify.player($playerUuid, (Function1<? super PlayerData, Unit>)ActualClanController::handleDeath$lambda$141$lambda$140);
    }
    
    private static final Unit handlePlayerKill$lambda$143$lambda$142(final ActualClanController this$0, final PlayerKill $playerKill, final PlayerData it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        final Double killRating = it.getKillRating();
        it.setKillRating(((killRating != null) ? killRating : 0.0) + this$0.calculateKillCost($playerKill));
        return Unit.INSTANCE;
    }
    
    private static final PlayerData handlePlayerKill$lambda$143(final PlayerKill $playerKill, final ActualClanController this$0, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        return $this$modify.player($playerKill.getKillerUuid(), (Function1<? super PlayerData, Unit>)ActualClanController::handlePlayerKill$lambda$143$lambda$142);
    }
    
    private static final int updateClanRatingTop$lambda$148$lambda$147$lambda$146$lambda$145(final ClanData it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        final Integer id = it.getId();
        Intrinsics.checkNotNull((Object)id);
        return id;
    }
    
    private static final boolean updateClanRatingTop$lambda$148$lambda$147(final ActualClanController this$0, final DataService.ReadSession $this$read) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$read"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* $this$read */
        //     8: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.clans:()Ljava/util/stream/Stream;
        //    11: checkcast       Ljava/lang/AutoCloseable;
        //    14: astore_2       
        //    15: aconst_null    
        //    16: astore_3       
        //    17: nop            
        //    18: aload_2        
        //    19: checkcast       Ljava/util/stream/Stream;
        //    22: astore          stream
        //    24: iconst_0       
        //    25: istore          $i$a$-use-ActualClanController$updateClanRatingTop$1$1$1
        //    27: aload           stream
        //    29: invokestatic    kotlin/streams/jdk8/StreamsKt.asSequence:(Ljava/util/stream/Stream;)Lkotlin/sequences/Sequence;
        //    32: astore          6
        //    34: nop            
        //    35: iconst_0       
        //    36: istore          $i$f$sortedByDescending
        //    38: aload           $this$sortedByDescending$iv
        //    40: new             Lru/elementcraft/clans/controller/ActualClanController$updateClanRatingTop$lambda$148$lambda$147$lambda$146$$inlined$sortedByDescending$1;
        //    43: dup            
        //    44: aload_0         /* this$0 */
        //    45: invokespecial   ru/elementcraft/clans/controller/ActualClanController$updateClanRatingTop$lambda$148$lambda$147$lambda$146$$inlined$sortedByDescending$1.<init>:(Lru/elementcraft/clans/controller/ActualClanController;)V
        //    48: checkcast       Ljava/util/Comparator;
        //    51: invokestatic    kotlin/sequences/SequencesKt.sortedWith:(Lkotlin/sequences/Sequence;Ljava/util/Comparator;)Lkotlin/sequences/Sequence;
        //    54: invokedynamic   BootstrapMethod #115, invoke:()Lkotlin/jvm/functions/Function1;
        //    59: invokestatic    kotlin/sequences/SequencesKt.map:(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
        //    62: invokestatic    kotlin/sequences/SequencesKt.toList:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //    65: astore          result
        //    67: aload_0         /* this$0 */
        //    68: getfield        ru/elementcraft/clans/controller/ActualClanController.clanRatingTop:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/ints/IntList;
        //    71: invokeinterface ru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/ints/IntList.clear:()V
        //    76: aload_0         /* this$0 */
        //    77: getfield        ru/elementcraft/clans/controller/ActualClanController.clanRatingTop:Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/ints/IntList;
        //    80: aload           result
        //    82: checkcast       Ljava/util/Collection;
        //    85: invokeinterface ru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/ints/IntList.addAll:(Ljava/util/Collection;)Z
        //    90: istore          null
        //    92: aload_2        
        //    93: aload_3        
        //    94: invokestatic    kotlin/jdk7/AutoCloseableKt.closeFinally:(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
        //    97: iload           4
        //    99: goto            120
        //   102: astore          5
        //   104: aload           5
        //   106: astore_3       
        //   107: aload           5
        //   109: athrow         
        //   110: astore          5
        //   112: aload_2        
        //   113: aload_3        
        //   114: invokestatic    kotlin/jdk7/AutoCloseableKt.closeFinally:(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
        //   117: aload           5
        //   119: athrow         
        //   120: ireturn        
        //    MethodParameters:
        //  Name        Flags      
        //  ----------  ---------
        //  this$0      SYNTHETIC
        //  $this$read  
        //    StackMapTable: 00 03 FF 00 66 00 04 07 00 02 07 01 43 07 09 56 05 00 01 07 07 CE FF 00 07 00 04 07 00 02 07 01 43 07 09 56 07 07 CE 00 01 07 07 CE FF 00 09 00 09 07 00 02 07 01 43 07 09 56 05 01 01 07 04 8E 01 07 07 0A 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  17     92     102    110    Ljava/lang/Throwable;
        //  17     92     110    120    Any
        //  102    110    110    120    Any
        //  110    112    110    120    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:581)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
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
    
    private static final PlayerData getPlayerData$lambda$149(final UUID $playerUuid, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        return $this$read.player($playerUuid);
    }
    
    private static final Unit tickPassiveExperienceGain$lambda$151(final ActualClanController this$0, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        final Collection onlinePlayers = this$0.server.getOnlinePlayers();
        Intrinsics.checkNotNullExpressionValue((Object)onlinePlayers, "getOnlinePlayers(...)");
        final Iterable $this$forEach$iv = onlinePlayers;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Player player = (Player)element$iv;
            final int n = 0;
            if (!player.isDead() && !this$0.getConfig().getPassiveExperienceDisabledWorlds().contains(player.getWorld().getName())) {
                final UUID uniqueId = player.getUniqueId();
                Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
                final PlayerData playerData = $this$modify.player(uniqueId);
                final ClanData clan2 = playerData.getClan();
                if (clan2 == null) {
                    continue;
                }
                final ClanData clan = clan2;
                final Location location2 = player.getLocation();
                Intrinsics.checkNotNullExpressionValue((Object)location2, "getLocation(...)");
                final Location location = location2;
                final boolean hasEarthReward = clan.getFaction() == Faction.EARTH && location.getWorld().getEnvironment() != World.Environment.NETHER && location.getY() < 64.0;
                final boolean hasAirReward = clan.getFaction() == Faction.AIR && location.getY() > 96.0;
                final boolean hasFireReward = clan.getFaction() == Faction.FIRE && location.getWorld().getEnvironment() == World.Environment.NETHER;
                final boolean hasWaterReward = clan.getFaction() == Faction.WATER && this$0.getConfig().getWaterBiomes().contains(location.getWorld().getBiome(location.getBlockX(), location.getBlockZ()));
                if (!hasAirReward && !hasFireReward && !hasWaterReward && !hasEarthReward) {
                    continue;
                }
                final double experienceToEarn = this$0.getPassiveExpGainPerMinute(clan.getExperienceBoostCount()) / 60.0 * this$0.getConfig().getPassiveExpTickRate().getSeconds();
                $this$modify.earnExperienceForClan(playerData, clan, experienceToEarn);
                final LoggingService loggingService = this$0.loggingService;
                final Instant now = Instant.now();
                Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
                final String name = player.getName();
                Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
                loggingService.log(new LoggingService.ExperienceEarnPassive(now, name, experienceToEarn));
            }
        }
        return Unit.INSTANCE;
    }
    
    private static final boolean getClanTotalRating$lambda$153(final PlayerData it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        final MemberRole role = it.getRole();
        return role != null && role.hasPermission(MemberPermission.RATING);
    }
    
    private static final long getClanTotalRating$lambda$154(final ActualClanController this$0, final PlayerData it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        final UUID uuid = it.getUuid();
        Intrinsics.checkNotNull((Object)uuid);
        return this$0.getPlayerTotalRating(uuid);
    }
    
    private static final ItemStack openChestRead$lambda$159$lambda$157$lambda$156(final int <unused var>, final ItemStack item) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        return item.clone();
    }
    
    private static final Map openChestRead$lambda$159$lambda$157(final ActualClanController this$0, final int $clanId) {
        final Inventory inventory = (Inventory)this$0.loadedChests.get($clanId);
        if (inventory != null) {
            final Map contentsToMap = ExtensionsKt.contentsToMap(inventory);
            if (contentsToMap != null) {
                return ru.elementcraft.commons.universal.ExtensionsKt.mapNotNullValues(contentsToMap, ActualClanController::openChestRead$lambda$159$lambda$157$lambda$156);
            }
        }
        return null;
    }
    
    private static final Unit openChestRead$lambda$159$lambda$158(final ActualClanController this$0, final Player $player, final int $slots, final Map $loadedContents, final String $contentsJson) {
        final ClanChestViewMenu clanChestViewMenu = this$0.clanChestViewMenu;
        Map emptyMap = $loadedContents;
        if ($loadedContents == null) {
            emptyMap = (($contentsJson != null) ? ExtensionsKt.deserializeItems($contentsJson) : null);
            if (emptyMap == null) {
                emptyMap = MapsKt.emptyMap();
            }
        }
        clanChestViewMenu.open($player, $slots, emptyMap);
        return Unit.INSTANCE;
    }
    
    private static final boolean openChestWrite$lambda$164$lambda$161(final ActualClanController this$0, final int $clanId, final Player $player) {
        final Inventory inventory = (Inventory)this$0.loadedChests.get($clanId);
        if (inventory != null) {
            final Inventory it = inventory;
            final int n = 0;
            $player.openInventory(it);
            return true;
        }
        return false;
    }
    
    private static final InventoryView openChestWrite$lambda$164$lambda$163(final Player $player, final Inventory $inventory) {
        return $player.openInventory($inventory);
    }
    
    private static final UUID updateFactionLeaders$lambda$175$lambda$170(final Faction <unused var>, final ClanData clan) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)clan, "clan");
        while (true) {
            for (final Object next : clan.getPlayers()) {
                final PlayerData it = (PlayerData)next;
                final int n = 0;
                if (it.getRole() == MemberRole.LEADER) {
                    final PlayerData playerData = (PlayerData)next;
                    final PlayerData playerData2 = playerData;
                    return (playerData2 != null) ? playerData2.getUuid() : null;
                }
            }
            final PlayerData playerData = null;
            continue;
        }
    }
    
    private static final Unit updateFactionLeaders$lambda$175$lambda$173$lambda$171(final ActualClanController this$0, final Faction $faction, final User it) {
        final NodeMap data = it.data();
        final InheritanceNode.Builder builder = InheritanceNode.builder(this$0.getConfig().getFactionLeaders().byFaction($faction));
        final Instant now = Instant.now();
        final Duration.Companion companion = Duration.Companion;
        final long duration = DurationKt.toDuration(15, DurationUnit.SECONDS);
        final java.time.Duration ofSeconds = java.time.Duration.ofSeconds(Duration.getInWholeSeconds-impl(duration), Duration.getNanosecondsComponent-impl(duration));
        Intrinsics.checkNotNullExpressionValue((Object)ofSeconds, "toComponents-impl(...)");
        data.add((Node)((InheritanceNode.Builder)builder.expiry((TemporalAccessor)now.plus((TemporalAmount)ofSeconds))).build(), TemporaryNodeMergeStrategy.REPLACE_EXISTING_IF_DURATION_LONGER);
        return Unit.INSTANCE;
    }
    
    private static final void updateFactionLeaders$lambda$175$lambda$173$lambda$172(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final int updateFactionLeaders$lambda$175$lambda$174(final Faction <unused var>, final ClanData clanData) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)clanData, "clanData");
        final Integer id = clanData.getId();
        Intrinsics.checkNotNull((Object)id);
        return id;
    }
    
    private static final Unit updateFactionLeaders$lambda$175(final ActualClanController this$0, final DataService.ReadSession $this$read) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$read"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: invokestatic    ru/elementcraft/clans/model/Faction.getEntries:()Lkotlin/enums/EnumEntries;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore_3        /* $this$associateWith$iv */
        //    14: iconst_0       
        //    15: istore          $i$f$associateWith
        //    17: new             Ljava/util/LinkedHashMap;
        //    20: dup            
        //    21: aload_3         /* $this$associateWith$iv */
        //    22: bipush          10
        //    24: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    27: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //    30: bipush          16
        //    32: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //    35: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    38: astore          result$iv
        //    40: aload_3         /* $this$associateWith$iv */
        //    41: astore          $this$associateWithTo$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$associateWithTo
        //    46: aload           $this$associateWithTo$iv$iv
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          8
        //    55: aload           8
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            118
        //    65: aload           8
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv
        //    74: aload           result$iv
        //    76: checkcast       Ljava/util/Map;
        //    79: aload           element$iv$iv
        //    81: aload           element$iv$iv
        //    83: checkcast       Lru/elementcraft/clans/model/Faction;
        //    86: astore          10
        //    88: astore          13
        //    90: astore          12
        //    92: iconst_0       
        //    93: istore          $i$a$-associateWith-ActualClanController$updateFactionLeaders$1$leaderClans$1
        //    95: aload_1         /* $this$read */
        //    96: aload           it
        //    98: invokevirtual   ru/elementcraft/clans/controller/DataService$ReadSession.getFactionLeaderClan:(Lru/elementcraft/clans/model/Faction;)Lru/elementcraft/clans/model/entity/ClanData;
        //   101: astore          14
        //   103: aload           12
        //   105: aload           13
        //   107: aload           14
        //   109: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   114: pop            
        //   115: goto            55
        //   118: aload           result$iv
        //   120: checkcast       Ljava/util/Map;
        //   123: nop            
        //   124: astore_2        /* leaderClans */
        //   125: aload_2         /* leaderClans */
        //   126: astore          4
        //   128: nop            
        //   129: iconst_0       
        //   130: istore          $i$f$filterValues
        //   132: new             Ljava/util/LinkedHashMap;
        //   135: dup            
        //   136: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   139: astore          result$iv
        //   141: aload           $this$filterValues$iv
        //   143: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   148: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   153: astore          7
        //   155: aload           7
        //   157: invokeinterface java/util/Iterator.hasNext:()Z
        //   162: ifeq            239
        //   165: aload           7
        //   167: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   172: checkcast       Ljava/util/Map$Entry;
        //   175: astore          entry$iv
        //   177: aload           entry$iv
        //   179: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   184: checkcast       Lru/elementcraft/clans/model/entity/ClanData;
        //   187: astore          it
        //   189: iconst_0       
        //   190: istore          $i$a$-filterValues-ActualClanController$updateFactionLeaders$1$leaderPlayers$1
        //   192: aload           it
        //   194: dup            
        //   195: ifnull          211
        //   198: invokevirtual   ru/elementcraft/clans/model/entity/ClanData.isFactionLeaderPrefixEnabled:()Ljava/lang/Boolean;
        //   201: dup            
        //   202: ifnull          211
        //   205: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   208: goto            213
        //   211: pop            
        //   212: iconst_1       
        //   213: ifeq            155
        //   216: aload           result$iv
        //   218: aload           entry$iv
        //   220: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   225: aload           entry$iv
        //   227: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   232: invokevirtual   java/util/LinkedHashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   235: pop            
        //   236: goto            155
        //   239: aload           result$iv
        //   241: checkcast       Ljava/util/Map;
        //   244: invokedynamic   BootstrapMethod #117, invoke:()Lkotlin/jvm/functions/Function2;
        //   249: invokestatic    ru/elementcraft/commons/universal/ExtensionsKt.mapNotNullValues:(Ljava/util/Map;Lkotlin/jvm/functions/Function2;)Ljava/util/Map;
        //   252: astore_3        /* leaderPlayers */
        //   253: aload_3         /* leaderPlayers */
        //   254: astore          $this$forEach$iv
        //   256: iconst_0       
        //   257: istore          $i$f$forEach
        //   259: aload           $this$forEach$iv
        //   261: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   266: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   271: astore          6
        //   273: aload           6
        //   275: invokeinterface java/util/Iterator.hasNext:()Z
        //   280: ifeq            365
        //   283: aload           6
        //   285: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   290: checkcast       Ljava/util/Map$Entry;
        //   293: astore          element$iv
        //   295: aload           element$iv
        //   297: astore          8
        //   299: iconst_0       
        //   300: istore          $i$a$-forEach-ActualClanController$updateFactionLeaders$1$1
        //   302: aload           8
        //   304: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   309: checkcast       Lru/elementcraft/clans/model/Faction;
        //   312: astore          faction
        //   314: aload           8
        //   316: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   321: checkcast       Ljava/util/UUID;
        //   324: astore          playerUuid
        //   326: aload           playerUuid
        //   328: ifnull          361
        //   331: invokestatic    net/luckperms/api/LuckPermsProvider.get:()Lnet/luckperms/api/LuckPerms;
        //   334: invokeinterface net/luckperms/api/LuckPerms.getUserManager:()Lnet/luckperms/api/model/user/UserManager;
        //   339: aload           playerUuid
        //   341: aload_0         /* this$0 */
        //   342: aload           faction
        //   344: invokedynamic   BootstrapMethod #118, invoke:(Lru/elementcraft/clans/controller/ActualClanController;Lru/elementcraft/clans/model/Faction;)Lkotlin/jvm/functions/Function1;
        //   349: invokedynamic   BootstrapMethod #119, accept:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Consumer;
        //   354: invokeinterface net/luckperms/api/model/user/UserManager.modifyUser:(Ljava/util/UUID;Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;
        //   359: pop            
        //   360: nop            
        //   361: nop            
        //   362: goto            273
        //   365: nop            
        //   366: aload_0         /* this$0 */
        //   367: getfield        ru/elementcraft/clans/controller/ActualClanController.cachedFactionLeaderClansId:Ljava/util/HashMap;
        //   370: invokevirtual   java/util/HashMap.clear:()V
        //   373: aload_0         /* this$0 */
        //   374: getfield        ru/elementcraft/clans/controller/ActualClanController.cachedFactionLeaderClansId:Ljava/util/HashMap;
        //   377: aload_2         /* leaderClans */
        //   378: invokedynamic   BootstrapMethod #120, invoke:()Lkotlin/jvm/functions/Function2;
        //   383: invokestatic    ru/elementcraft/commons/universal/ExtensionsKt.mapNotNullValues:(Ljava/util/Map;Lkotlin/jvm/functions/Function2;)Ljava/util/Map;
        //   386: invokevirtual   java/util/HashMap.putAll:(Ljava/util/Map;)V
        //   389: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   392: areturn        
        //    MethodParameters:
        //  Name        Flags      
        //  ----------  ---------
        //  this$0      SYNTHETIC
        //  $this$read  
        //    StackMapTable: 00 09 FF 00 37 00 09 07 00 02 07 01 43 00 07 04 B4 01 07 0E 55 07 04 B4 01 07 04 94 00 00 3E FF 00 24 00 09 07 00 02 07 01 43 07 00 FB 07 04 B4 07 00 FB 01 07 0E 55 07 04 94 07 00 04 00 00 FF 00 37 00 0B 07 00 02 07 01 43 07 00 FB 07 04 B4 07 00 FB 01 07 0E 55 07 04 94 07 00 F9 07 08 2A 01 00 01 07 00 04 41 01 FF 00 19 00 09 07 00 02 07 01 43 07 00 FB 07 04 B4 07 00 FB 01 07 0E 55 07 04 94 07 00 04 00 00 FF 00 21 00 09 07 00 02 07 01 43 07 00 FB 07 00 FB 07 00 FB 01 07 04 94 07 00 04 07 00 04 00 00 FF 00 57 00 0C 07 00 02 07 01 43 07 00 FB 07 00 FB 07 00 FB 01 07 04 94 07 00 F9 07 00 F9 01 07 02 08 07 05 9D 00 00 FF 00 03 00 09 07 00 02 07 01 43 07 00 FB 07 00 FB 07 00 FB 01 07 04 94 07 00 04 07 00 04 00 00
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
    
    private static final ItemStack tickChests$lambda$181$lambda$180$lambda$177$lambda$176(final int <unused var>, final ItemStack item) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        return item.clone();
    }
    
    private static final String tickChests$lambda$181$lambda$180$lambda$177(final Inventory $inventory) {
        Intrinsics.checkNotNull((Object)$inventory);
        return ExtensionsKt.serializeToNBT(ru.elementcraft.commons.universal.ExtensionsKt.mapNotNullValues(ExtensionsKt.contentsToMap($inventory), ActualClanController::tickChests$lambda$181$lambda$180$lambda$177$lambda$176));
    }
    
    private static final Unit tickChests$lambda$181$lambda$180$lambda$179(final Integer $clanId, final String $contentsJson, final DataService.ModifySession $this$modify) {
        Intrinsics.checkNotNullParameter((Object)$this$modify, "$this$modify");
        Intrinsics.checkNotNull((Object)$clanId);
        final ClanData clanById = $this$modify.clanById($clanId);
        if (clanById != null) {
            final ClanData it = clanById;
            final int n = 0;
            it.setChestContentsJson($contentsJson);
        }
        return Unit.INSTANCE;
    }
    
    private static final ReentrantLock getLoadedChestLock$lambda$182(final int it) {
        return new ReentrantLock();
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u001e
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\u000b
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0014\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b	\u0010
                                                       J	\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J	\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052
                                                       \b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0019\u001a\u00020\u0005H\u00d6\u0001J	\u0010\u001a\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001b""" }, d2 = { "Lru/elementcraft/clans/controller/ActualClanController$ChestData;", "", "writeAccess", "", "clanId", "", "contentsJson", "", "slots", "<init>", "(ZILjava/lang/String;I)V", "getWriteAccess", "()Z", "getClanId", "()I", "getContentsJson", "()Ljava/lang/String;", "getSlots", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "element-clans" })
    private static final class ChestData
    {
        private final boolean writeAccess;
        private final int clanId;
        @Nullable
        private final String contentsJson;
        private final int slots;
        
        public ChestData(final boolean writeAccess, final int clanId, @Nullable final String contentsJson, final int slots) {
            this.writeAccess = writeAccess;
            this.clanId = clanId;
            this.contentsJson = contentsJson;
            this.slots = slots;
        }
        
        public final boolean getWriteAccess() {
            return this.writeAccess;
        }
        
        public final int getClanId() {
            return this.clanId;
        }
        
        @Nullable
        public final String getContentsJson() {
            return this.contentsJson;
        }
        
        public final int getSlots() {
            return this.slots;
        }
        
        public final boolean component1() {
            return this.writeAccess;
        }
        
        public final int component2() {
            return this.clanId;
        }
        
        @Nullable
        public final String component3() {
            return this.contentsJson;
        }
        
        public final int component4() {
            return this.slots;
        }
        
        @NotNull
        public final ChestData copy(final boolean writeAccess, final int clanId, @Nullable final String contentsJson, final int slots) {
            return new ChestData(writeAccess, clanId, contentsJson, slots);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ChestData(writeAccess=" + this.writeAccess + ", clanId=" + this.clanId + ", contentsJson=" + this.contentsJson + ", slots=" + this.slots;
        }
        
        @Override
        public int hashCode() {
            int result = Boolean.hashCode(this.writeAccess);
            result = result * 31 + Integer.hashCode(this.clanId);
            result = result * 31 + ((this.contentsJson == null) ? 0 : this.contentsJson.hashCode());
            result = result * 31 + Integer.hashCode(this.slots);
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChestData)) {
                return false;
            }
            final ChestData chestData = (ChestData)other;
            return this.writeAccess == chestData.writeAccess && this.clanId == chestData.clanId && Intrinsics.areEqual((Object)this.contentsJson, (Object)chestData.contentsJson) && this.slots == chestData.slots;
        }
    }
}
