// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import kotlin.TuplesKt;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.minecraft.server.v1_16_R3.TileEntity;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.TileEntityEnderChest;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import me.lucko.helper.scheduler.builder.ContextualTaskBuilder;
import me.lucko.helper.scheduler.builder.TaskBuilder;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.ChatColor;
import org.bukkit.inventory.Inventory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.type.TypeReference;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper;
import java.util.concurrent.Callable;
import me.lucko.helper.Schedulers;
import me.lucko.helper.promise.Promise;
import me.lucko.helper.scheduler.Task;
import me.lucko.helper.scheduler.Scheduler;
import kotlin.ranges.IntRange;
import me.lucko.helper.serialize.BlockPosition;
import kotlin.coroutines.Continuation;
import kotlin.sequences.SequenceScope;
import kotlin.jvm.functions.Function2;
import me.lucko.helper.serialize.ChunkPosition;
import me.lucko.helper.serialize.BlockRegion;
import me.lucko.helper.terminable.Terminable;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.scheduler.BukkitScheduler;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.title.Title;
import ru.elementcraft.commons.paper.adventure.SharedAdventure;
import ru.elementcraft.commons.paper.configuration.configurate.type.LegacyTitleConfiguration;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.luckperms.api.LuckPermsProvider;
import kotlin.jvm.optionals.OptionalsKt;
import java.util.Optional;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.model.group.GroupManager;
import net.luckperms.api.model.user.User;
import java.util.UUID;
import net.luckperms.api.model.user.UserManager;
import java.util.List;
import kotlin.Pair;
import net.kyori.adventure.text.ComponentLike;
import kotlin.sequences.Sequence;
import org.bukkit.craftbukkit.v1_16_R3.CraftServer;
import org.bukkit.Server;
import org.bukkit.scheduler.BukkitRunnable;
import kotlin.time.Duration;
import org.bukkit.Material;
import org.jetbrains.annotations.Nullable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import org.bukkit.entity.Entity;
import org.bukkit.World;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.entity.Item;
import org.bukkit.entity.EntityType;
import java.util.Arrays;
import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import org.bukkit.entity.Player;
import java.util.Iterator;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.item.ItemBuilder;
import org.bukkit.block.Biome;
import org.bukkit.Location;
import me.lucko.helper.event.filter.EventHandlers;
import me.lucko.helper.event.SingleSubscription;
import me.lucko.helper.event.filter.EventFilters;
import org.bukkit.event.Cancellable;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.jvm.functions.Function0;
import me.lucko.helper.Events;
import me.lucko.helper.event.functional.single.SingleSubscriptionBuilder;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.EventExecutor;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.event.Listener;
import org.bukkit.event.Event;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bukkit.event.EventPriority;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import kotlin.Lazy;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { """
                                                   \u0000\u0092\u0003
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0011
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0003
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0010	
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\u0004
                                                   \u0000
                                                   \u0002\u0010 
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0006
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\b
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\f
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b	\u001a<\u0010\u0000\u001a\u00020\u0001"
                                                   \b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0014\b\u0004\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020	0\bH\u0086\b\u00f8\u0001\u0000\u001a%\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u000b0
                                                   "
                                                   \b\u0000\u0010\u000b\u0018\u0001*\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0086\b\u001a\u001c\u0010\f\u001a\u00020	2\u000e\b\u0004\u0010\r\u001a\b\u0012\u0004\u0012\u00020	0\u000eH\u0086\b\u00f8\u0001\u0000\u001aS\u0010\u000f\u001a\u00020	*\b\u0012\u0004\u0012\u00020	0\u000e2"\u0010\u0010\u001a\u0012\u0012\u000e\b\u0001\u0012
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00130\u00120\u0011"
                                                   \u0012\u0006\b\u0001\u0012\u00020\u00130\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020	0\bH\u0086\b\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0015\u001a$\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00020
                                                   "\f\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0017*\b\u0012\u0004\u0012\u0002H\u00020
                                                   \u001a$\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0019"\f\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0017*\b\u0012\u0004\u0012\u0002H\u00020
                                                   \u001a\u001e\u0010\u001f\u001a\u00020 *\u00020 2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020"\u0012\u0004\u0012\u00020#0!\u001a\u0018\u0010$\u001a\u00020	*\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'\u001a\u001a\u0010)\u001a
                                                    +*\u0004\u0018\u00010*0**\u00020%2\u0006\u0010,\u001a\u00020-\u001a\f\u0010.\u001a\u00020/*\u0004\u0018\u00010(\u001a\f\u00100\u001a\u00020/*\u0004\u0018\u00010(\u001a\u000e\u00101\u001a\u0004\u0018\u00010(*\u0004\u0018\u00010(\u001a\u0011\u00102\u001a\u000203*\u000204¢\u0006\u0004\b5\u00106\u001a(\u00107\u001a\u00020	2\u0006\u00108\u001a\u00020\u00042\b\b\u0002\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020=\u001a
                                                   \u0010>\u001a\u00020/*\u00020?\u001a
                                                   \u00102\u001a\u000203*\u00020:\u001a&\u0010@\u001a\b\u0012\u0004\u0012\u00020B0A*\b\u0012\u0004\u0012\u00020B0A2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020D\u001a&\u0010@\u001a\b\u0012\u0004\u0012\u00020B0A*\b\u0012\u0004\u0012\u00020B0A2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F\u001aG\u0010G\u001a\b\u0012\u0004\u0012\u00020B0H*\b\u0012\u0004\u0012\u00020B0'2*\u0010I\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0J0\u0011"\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0J¢\u0006\u0002\u0010K\u001a\u0012\u0010L\u001a\u00020M*\u00020M2\u0006\u0010N\u001a\u00020M\u001a\u0012\u0010O\u001a\u00020P*\u00020Q2\u0006\u0010R\u001a\u00020S\u001a\u0014\u0010T\u001a\u0004\u0018\u00010U*\u00020V2\u0006\u0010W\u001a\u00020D\u001a\u0012\u0010\\u001a\u00020M*\u00020M2\u0006\u0010N\u001a\u00020M\u001a&\u0010@\u001a\b\u0012\u0004\u0012\u00020B0A*\b\u0012\u0004\u0012\u00020B0A2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020B\u001aG\u0010]\u001a\b\u0012\u0004\u0012\u00020B0H*\b\u0012\u0004\u0012\u00020B0'2*\u0010I\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020B0J0\u0011"\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020B0J¢\u0006\u0002\u0010K\u001a\u0016\u0010^\u001a\b\u0012\u0004\u0012\u00020_0H*\b\u0012\u0004\u0012\u00020B0'\u001a\u0016\u0010^\u001a\b\u0012\u0004\u0012\u00020_0H*\b\u0012\u0004\u0012\u00020B0A\u001a\u0012\u0010`\u001a\u00020	*\u00020%2\u0006\u0010a\u001a\u00020b\u001a\u0006\u0010c\u001a\u00020	\u001a\u0006\u0010d\u001a\u00020	\u001a\u0012\u0010e\u001a\u00020	*\u00020f2\u0006\u0010g\u001a\u00020D\u001a-\u0010h\u001a\u00020i*\u00020D2\u0012\u0010j\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020k0\u0011"\u00020k2\b\b\u0002\u0010l\u001a\u00020m¢\u0006\u0002\u0010n\u001a
                                                   \u0010o\u001a\u00020D*\u00020i\u001a/\u0010p\u001a\u00020q*\u00020r2\u0006\u00108\u001a\u00020\u00042\u0006\u0010s\u001a\u0002042\f\u0010<\u001a\b\u0012\u0004\u0012\u00020	0\u000e¢\u0006\u0004\bt\u0010u\u001aM\u0010v\u001a\u00020w"\b\b\u0000\u0010\u0002*\u00020x*\u0002H\u00022\u0017\u0010y\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020	0\b¢\u0006\u0002\bz2\u0019\b\u0002\u0010{\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020/0\b¢\u0006\u0002\bz¢\u0006\u0002\u0010|\u001aQ\u0010v\u001a\u00020w"\f\b\u0000\u0010\u0002*\u00060}j\u0002`~*\u0002H\u00022\u0019\b\u0002\u0010y\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020	0\b¢\u0006\u0002\bz2\u0017\u0010{\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020/0\b¢\u0006\u0002\bz¢\u0006\u0002\u0010\u007f\u001a\u0013\u0010\u0080\u0001\u001a	\u0012\u0005\u0012\u00030\u0081\u00010A*\u00030\u0082\u0001\u001a\u0016\u0010\u0083\u0001\u001a\u00030\u0082\u0001*\u00030\u0082\u00012\u0007\u0010\u0084\u0001\u001a\u00020D\u001a\u0013\u0010\u0085\u0001\u001a	\u0012\u0005\u0012\u00030\u0086\u00010A*\u00030\u0082\u0001\u001a\f\u0010\u0087\u0001\u001a\u00020#*\u00030\u0082\u0001\u001a=\u0010\u0088\u0001\u001a\u00030\u0089\u0001*\u00030\u008a\u00012\b\b\u0002\u00109\u001a\u0002042\u0006\u0010;\u001a\u0002042\u0013\u0010\r\u001a\u000f\u0012\u0005\u0012\u00030\u0089\u0001\u0012\u0004\u0012\u00020	0\b¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a5\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0019"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020
                                                   2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020	0\b\u001a\u0016\u0010\u0083\u0001\u001a\u00030\u0086\u0001*\u00030\u0086\u00012\u0007\u0010\u0084\u0001\u001a\u00020D\u001a#\u0010\u008e\u0001\u001a	\u0012\u0004\u0012\u0002H\u00020\u008f\u0001"\u0004\b\u0000\u0010\u00022\r\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00020\u000e\u001a#\u0010\u0091\u0001\u001a	\u0012\u0004\u0012\u0002H\u00020\u008f\u0001"\u0004\b\u0000\u0010\u00022\r\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00020\u000e\u001a\u0017\u0010\u0092\u0001\u001a\u00020D*\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020(0!\u001a\u0017\u0010\u0093\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020(0!*\u00020D\u001a\u001a\u0010\u0094\u0001\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010(0!*\u00030\u0095\u0001\u001a\u0015\u0010\u0096\u0001\u001a\u00020D*\u00020D2\b\u0010\u0097\u0001\u001a\u00030\u0098\u0001\u001a\u000b\u0010\u0099\u0001\u001a\u00020D*\u00020D\u001a\u000b\u0010\u009a\u0001\u001a\u00020D*\u00020D\u001a\u000b\u0010\u009b\u0001\u001a\u00020i*\u00020D\u001a\u000b\u0010\u009c\u0001\u001a\u00020D*\u00020D\u001a\u0015\u0010\u009d\u0001\u001a\u00030\u009e\u0001*\u00030\u009f\u00012\u0006\u0010s\u001a\u00020:\u001a\u0019\u0010¥\u0001\u001a\u00020	2\u0007\u0010¦\u0001\u001a\u00020\u001c2\u0007\u0010§\u0001\u001a\u00020/"\u0015\u0010\u001a\u001a\u00020\u001b*\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e"\u0017\u0010X\u001a\u0004\u0018\u00010D*\u00020P8F¢\u0006\u0006\u001a\u0004\bY\u0010Z"\u0017\u0010X\u001a\u0004\u0018\u00010D*\u00020U8F¢\u0006\u0006\u001a\u0004\bY\u0010[",\u0010 \u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0!8FX\u0086\u0084\u0002¢\u0006\u0010
                                                   \u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\u0082\u0002\u0007
                                                   \u0005\b\u009920\u0001¨\u0006¨\u0001""" }, d2 = { "eventListener", "Lorg/bukkit/event/Listener;", "T", "Lorg/bukkit/event/Event;", "Lorg/bukkit/plugin/Plugin;", "priority", "Lorg/bukkit/event/EventPriority;", "block", "Lkotlin/Function1;", "", "Lme/lucko/helper/event/functional/single/SingleSubscriptionBuilder;", "E", "ignoreMissingClasses", "action", "Lkotlin/Function0;", "catch", "exceptions", "", "Lkotlin/reflect/KClass;", "", "catchBlock", "(Lkotlin/jvm/functions/Function0;[Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "ignoreCancelled", "Lorg/bukkit/event/Cancellable;", "cancel", "Lme/lucko/helper/event/SingleSubscription;", "biome", "Lorg/bukkit/block/Biome;", "Lorg/bukkit/Location;", "getBiome", "(Lorg/bukkit/Location;)Lorg/bukkit/block/Biome;", "enchantments", "Lru/elementcraft/commons/__libraries__/com/samjakob/spigui/item/ItemBuilder;", "", "Lorg/bukkit/enchantments/Enchantment;", "", "addOrDropItems", "Lorg/bukkit/entity/Player;", "items", "", "Lorg/bukkit/inventory/ItemStack;", "getLastPlayedDate", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "zoneId", "Ljava/time/ZoneId;", "isInvalid", "", "isValid", "validate", "toTicks", "", "Lkotlin/time/Duration;", "toTicks-LRDsOJo", "(J)J", "runTaskTimer", "plugin", "delay", "Ljava/time/Duration;", "period", "runnable", "Lorg/bukkit/scheduler/BukkitRunnable;", "isStopping", "Lorg/bukkit/Server;", "replace", "Lkotlin/sequences/Sequence;", "Lnet/kyori/adventure/text/ComponentLike;", "key", "", "value", "", "replacePlain", "", "replacements", "Lkotlin/Pair;", "(Ljava/util/Collection;[Lkotlin/Pair;)Ljava/util/List;", "addPercent", "", "percent", "getOrLoadUser", "Lnet/luckperms/api/model/user/User;", "Lnet/luckperms/api/model/user/UserManager;", "uuid", "Ljava/util/UUID;", "getOrLoadGroup", "Lnet/luckperms/api/model/group/Group;", "Lnet/luckperms/api/model/group/GroupManager;", "name", "prefix", "getPrefix", "(Lnet/luckperms/api/model/user/User;)Ljava/lang/String;", "(Lnet/luckperms/api/model/group/Group;)Ljava/lang/String;", "removePercent", "replaceComponent", "wrap", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "sendTitle", "title", "Lru/elementcraft/commons/paper/configuration/configurate/type/LegacyTitleConfiguration;", "syncOnly", "asyncOnly", "dispatchCommand", "Lorg/bukkit/command/CommandSender;", "command", "parseMiniMessage", "Lnet/kyori/adventure/text/Component;", "tagResolvers", "Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;", "miniMessage", "Lnet/kyori/adventure/text/minimessage/MiniMessage;", "(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;)Lnet/kyori/adventure/text/Component;", "allContent", "runTaskLater", "Lorg/bukkit/scheduler/BukkitTask;", "Lorg/bukkit/scheduler/BukkitScheduler;", "duration", "runTaskLater-exY8QGI", "(Lorg/bukkit/scheduler/BukkitScheduler;Lorg/bukkit/plugin/Plugin;JLkotlin/jvm/functions/Function0;)Lorg/bukkit/scheduler/BukkitTask;", "toTerminable", "Lme/lucko/helper/terminable/Terminable;", "", "closeFunction", "Lkotlin/ExtensionFunctionType;", "isClosedFunction", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lme/lucko/helper/terminable/Terminable;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "(Ljava/lang/AutoCloseable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lme/lucko/helper/terminable/Terminable;", "chunks", "Lme/lucko/helper/serialize/ChunkPosition;", "Lme/lucko/helper/serialize/BlockRegion;", "withWorld", "world", "blocks", "Lme/lucko/helper/serialize/BlockPosition;", "size", "runRepeating", "Lme/lucko/helper/scheduler/Task;", "Lme/lucko/helper/scheduler/Scheduler;", "runRepeating-vLdBGDU", "(Lme/lucko/helper/scheduler/Scheduler;JJLkotlin/jvm/functions/Function1;)Lme/lucko/helper/scheduler/Task;", "handlerAsync", "runAsync", "Lme/lucko/helper/promise/Promise;", "task", "runSync", "serializeToNBT", "deserializeItems", "contentsToMap", "Lorg/bukkit/inventory/Inventory;", "translateAlternateColorCodes", "char", "", "stripLegacyColors", "stripMiniMessageTags", "fromLegacyString", "replaceLegacyColorsWithMiniMessage", "every", "Lme/lucko/helper/scheduler/builder/ContextualTaskBuilder;", "Lme/lucko/helper/scheduler/builder/TaskBuilder$ThreadContextual;", "legacyColorsToMiniMessage", "getLegacyColorsToMiniMessage", "()Ljava/util/Map;", "legacyColorsToMiniMessage$delegate", "Lkotlin/Lazy;", "changeChestState", "location", "open", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        Extensions.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 Extensions.kt
                        ru/elementcraft/commons/paper/ExtensionsKt
                        + 2 _Maps.kt
                        kotlin/collections/MapsKt___MapsKt
                        + 3 ArraysJVM.kt
                        kotlin/collections/ArraysKt__ArraysJVMKt
                        + 4 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 5 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 6 _Arrays.kt
                        kotlin/collections/ArraysKt___ArraysKt
                        + 7 Maps.kt
                        kotlin/collections/MapsKt__MapsKt
                        *L
                        1#1,432:1
                        98#1,6:433
                        216#2,2:439
                        216#2,2:470
                        37#3:441
                        36#3,3:442
                        1863#4,2:445
                        1557#4:448
                        1628#4,2:449
                        1630#4:453
                        1557#4:454
                        1628#4,2:455
                        1630#4:459
                        1557#4:460
                        1628#4,3:461
                        1246#4,4:466
                        1279#4,2:472
                        1293#4,4:474
                        1246#4,4:480
                        1246#4,4:486
                        1#5:447
                        13402#6,2:451
                        13402#6,2:457
                        462#7:464
                        412#7:465
                        477#7:478
                        423#7:479
                        462#7:484
                        412#7:485
                        *S KotlinDebug
                        *F
                        + 1 Extensions.kt
                        ru/elementcraft/commons/paper/ExtensionsKt
                        *L
                        94#1:433,6
                        116#1:439,2
                        380#1:470,2
                        121#1:441
                        121#1:442,3
                        121#1:445,2
                        172#1:448
                        172#1:449,2
                        172#1:453
                        208#1:454
                        208#1:455,2
                        208#1:459
                        215#1:460
                        215#1:461,3
                        347#1:466,4
                        391#1:472,2
                        391#1:474,4
                        417#1:480,4
                        418#1:486,4
                        174#1:451,2
                        210#1:457,2
                        347#1:464
                        347#1:465
                        417#1:478
                        417#1:479
                        418#1:484
                        418#1:485
                        *E
                        """ })
public final class ExtensionsKt
{
    @NotNull
    private static final Lazy legacyColorsToMiniMessage$delegate;
    
    public static final void ignoreMissingClasses(@NotNull final Function0<Unit> action) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "action"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: iconst_0       
        //     8: istore_1        /* $i$f$ignoreMissingClasses */
        //     9: new             Lru/elementcraft/commons/paper/ExtensionsKt$ignoreMissingClasses$1;
        //    12: dup            
        //    13: aload_0         /* action */
        //    14: invokespecial   ru/elementcraft/commons/paper/ExtensionsKt$ignoreMissingClasses$1.<init>:(Lkotlin/jvm/functions/Function0;)V
        //    17: checkcast       Lkotlin/jvm/functions/Function0;
        //    20: astore_2       
        //    21: iconst_2       
        //    22: anewarray       Lkotlin/reflect/KClass;
        //    25: astore_3       
        //    26: aload_3        
        //    27: iconst_0       
        //    28: ldc_w           Ljava/lang/NoClassDefFoundError;.class
        //    31: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    34: aastore        
        //    35: aload_3        
        //    36: iconst_1       
        //    37: ldc_w           Ljava/lang/ClassNotFoundException;.class
        //    40: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    43: aastore        
        //    44: aload_3        
        //    45: astore_3        /* exceptions$iv */
        //    46: iconst_0       
        //    47: istore          $i$f$catch
        //    49: nop            
        //    50: aload_2         /* $this$catch$iv */
        //    51: invokeinterface kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    56: pop            
        //    57: goto            91
        //    60: astore          e$iv
        //    62: aload_3         /* exceptions$iv */
        //    63: aload           e$iv
        //    65: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    68: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    71: invokestatic    kotlin/collections/ArraysKt.contains:([Ljava/lang/Object;Ljava/lang/Object;)Z
        //    74: ifeq            88
        //    77: aload           e$iv
        //    79: astore          it
        //    81: iconst_0       
        //    82: istore          $i$a$-catch-ExtensionsKt$ignoreMissingClasses$2
        //    84: nop            
        //    85: goto            91
        //    88: aload           e$iv
        //    90: athrow         
        //    91: nop            
        //    92: return         
        //    Signature:
        //  (Lkotlin/jvm/functions/Function0<Lkotlin/Unit;>;)V
        //    MethodParameters:
        //  Name    Flags  
        //  ------  -----
        //  action  
        //    StackMapTable: 00 03 FF 00 3C 00 05 07 01 41 01 07 01 41 07 01 53 01 00 01 07 01 3C FC 00 1B 07 01 3C FA 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  49     57     60     91     Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final void catch(@NotNull final Function0<Unit> $this$catch, @NotNull final KClass<? extends Throwable>[] exceptions, @NotNull final Function1<? super Throwable, Unit> catchBlock) {
        Intrinsics.checkNotNullParameter($this$catch, "<this>");
        Intrinsics.checkNotNullParameter(exceptions, "exceptions");
        Intrinsics.checkNotNullParameter(catchBlock, "catchBlock");
        final int $i$f$catch = 0;
        try {
            $this$catch.invoke();
        }
        catch (final Throwable e) {
            if (!ArraysKt___ArraysKt.contains(exceptions, Reflection.getOrCreateKotlinClass(e.getClass()))) {
                throw e;
            }
            catchBlock.invoke(e);
        }
    }
    
    @NotNull
    public static final <T extends Event & Cancellable> SingleSubscriptionBuilder<T> ignoreCancelled(@NotNull final SingleSubscriptionBuilder<T> $this$ignoreCancelled) {
        Intrinsics.checkNotNullParameter($this$ignoreCancelled, "<this>");
        final SingleSubscriptionBuilder filter = $this$ignoreCancelled.filter(EventFilters.ignoreCancelled());
        Intrinsics.checkNotNullExpressionValue(filter, "filter(...)");
        return (SingleSubscriptionBuilder<T>)filter;
    }
    
    @NotNull
    public static final <T extends Event & Cancellable> SingleSubscription<T> cancel(@NotNull final SingleSubscriptionBuilder<T> $this$cancel) {
        Intrinsics.checkNotNullParameter($this$cancel, "<this>");
        final SingleSubscription handler = $this$cancel.handler(EventHandlers.cancel());
        Intrinsics.checkNotNullExpressionValue(handler, "handler(...)");
        return (SingleSubscription<T>)handler;
    }
    
    @NotNull
    public static final Biome getBiome(@NotNull final Location $this$biome) {
        Intrinsics.checkNotNullParameter($this$biome, "<this>");
        final Biome biome = $this$biome.getWorld().getBiome($this$biome.getBlockX(), $this$biome.getBlockZ());
        Intrinsics.checkNotNullExpressionValue(biome, "getBiome(...)");
        return biome;
    }
    
    @NotNull
    public static final ItemBuilder enchantments(@NotNull final ItemBuilder $this$enchantments, @NotNull final Map<Enchantment, Integer> enchantments) {
        Intrinsics.checkNotNullParameter($this$enchantments, "<this>");
        Intrinsics.checkNotNullParameter(enchantments, "enchantments");
        final Map $this$forEach$iv = enchantments;
        final int $i$f$forEach = 0;
        for (final Map.Entry it : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = it;
            final int n = 0;
            $this$enchantments.enchant(it.getKey(), it.getValue().intValue());
        }
        return $this$enchantments;
    }
    
    public static final void addOrDropItems(@NotNull final Player $this$addOrDropItems, @NotNull final Collection<? extends ItemStack> items) {
        Intrinsics.checkNotNullParameter($this$addOrDropItems, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        final PlayerInventory inventory = $this$addOrDropItems.getInventory();
        final Collection $this$toTypedArray$iv = items;
        final int $i$f$toTypedArray = 0;
        final Collection thisCollection$iv = $this$toTypedArray$iv;
        final ItemStack[] original = thisCollection$iv.toArray(new ItemStack[0]);
        final Collection values = inventory.addItem((ItemStack[])Arrays.copyOf(original, original.length)).values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        final Iterable $this$forEach$iv = values;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final ItemStack it = (ItemStack)element$iv;
            final int n = 0;
            final Player player = $this$addOrDropItems.getPlayer();
            Entity spawnEntity = null;
            Entity entity2 = null;
            Label_0158: {
                if (player != null) {
                    final World world = player.getWorld();
                    if (world != null) {
                        final Player player2 = $this$addOrDropItems.getPlayer();
                        Intrinsics.checkNotNull(player2);
                        entity2 = (spawnEntity = world.spawnEntity(player2.getLocation(), EntityType.DROPPED_ITEM));
                        break Label_0158;
                    }
                }
                entity2 = (spawnEntity = null);
            }
            Intrinsics.checkNotNull(spawnEntity, "null cannot be cast to non-null type org.bukkit.entity.Item");
            final Item entity = (Item)entity2;
            entity.setItemStack(it);
            entity.setPickupDelay(0);
            entity.setCanMobPickup(false);
        }
    }
    
    public static final LocalDate getLastPlayedDate(@NotNull final Player $this$getLastPlayedDate, @NotNull final ZoneId zoneId) {
        Intrinsics.checkNotNullParameter($this$getLastPlayedDate, "<this>");
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        return LocalDate.ofInstant(Instant.ofEpochMilli($this$getLastPlayedDate.getLastPlayed()), zoneId);
    }
    
    public static final boolean isInvalid(@Nullable final ItemStack $this$isInvalid) {
        return $this$isInvalid == null || $this$isInvalid.getType() == Material.AIR;
    }
    
    public static final boolean isValid(@Nullable final ItemStack $this$isValid) {
        return !isInvalid($this$isValid);
    }
    
    @Nullable
    public static final ItemStack validate(@Nullable final ItemStack $this$validate) {
        final ItemStack it = $this$validate;
        final int n = 0;
        return isValid(it) ? $this$validate : null;
    }
    
    public static final long toTicks-LRDsOJo(final long $this$toTicks) {
        return Duration.getInWholeMilliseconds-impl($this$toTicks) / 50L;
    }
    
    public static final void runTaskTimer(@NotNull final Plugin plugin, @NotNull final java.time.Duration delay, @NotNull final java.time.Duration period, @NotNull final BukkitRunnable runnable) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(delay, "delay");
        Intrinsics.checkNotNullParameter(period, "period");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        runnable.runTaskTimer(plugin, toTicks(delay), toTicks(period));
    }
    
    public static final boolean isStopping(@NotNull final Server $this$isStopping) {
        Intrinsics.checkNotNullParameter($this$isStopping, "<this>");
        return !((CraftServer)$this$isStopping).getServer().isRunning();
    }
    
    public static final long toTicks(@NotNull final java.time.Duration $this$toTicks) {
        Intrinsics.checkNotNullParameter($this$toTicks, "<this>");
        return $this$toTicks.toMillis() / 50L;
    }
    
    @NotNull
    public static final Sequence<ComponentLike> replace(@NotNull final Sequence<? extends ComponentLike> $this$replace, @NotNull final String key, @NotNull final String value) {
        Intrinsics.checkNotNullParameter($this$replace, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return SequencesKt___SequencesKt.map((Sequence<?>)$this$replace, (Function1<? super Object, ? extends ComponentLike>)ExtensionsKt::replace$lambda$4);
    }
    
    @NotNull
    public static final Sequence<ComponentLike> replace(@NotNull final Sequence<? extends ComponentLike> $this$replace, @NotNull final String key, @NotNull final Number value) {
        Intrinsics.checkNotNullParameter($this$replace, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return SequencesKt___SequencesKt.map((Sequence<?>)$this$replace, (Function1<? super Object, ? extends ComponentLike>)ExtensionsKt::replace$lambda$5);
    }
    
    @NotNull
    public static final List<ComponentLike> replacePlain(@NotNull final Collection<? extends ComponentLike> $this$replacePlain, @NotNull final Pair<String, String>... replacements) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* replacements */
        //     7: ldc_w           "replacements"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_0         /* $this$replacePlain */
        //    14: checkcast       Ljava/lang/Iterable;
        //    17: astore_2        /* $this$map$iv */
        //    18: iconst_0       
        //    19: istore_3        /* $i$f$map */
        //    20: aload_2         /* $this$map$iv */
        //    21: astore          4
        //    23: new             Ljava/util/ArrayList;
        //    26: dup            
        //    27: aload_2         /* $this$map$iv */
        //    28: bipush          10
        //    30: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    33: invokespecial   java/util/ArrayList.<init>:(I)V
        //    36: checkcast       Ljava/util/Collection;
        //    39: astore          destination$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$mapTo
        //    44: aload           $this$mapTo$iv$iv
        //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    51: astore          7
        //    53: aload           7
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            179
        //    63: aload           7
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: astore          item$iv$iv
        //    72: aload           destination$iv$iv
        //    74: aload           item$iv$iv
        //    76: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //    79: astore          9
        //    81: astore          19
        //    83: iconst_0       
        //    84: istore          $i$a$-map-ExtensionsKt$replacePlain$1
        //    86: aconst_null    
        //    87: astore          result
        //    89: aload           it
        //    91: astore          result
        //    93: aload_1         /* replacements */
        //    94: astore          $this$forEach$iv
        //    96: iconst_0       
        //    97: istore          $i$f$forEach
        //    99: iconst_0       
        //   100: istore          14
        //   102: aload           $this$forEach$iv
        //   104: arraylength    
        //   105: istore          15
        //   107: iload           14
        //   109: iload           15
        //   111: if_icmpge       161
        //   114: aload           $this$forEach$iv
        //   116: iload           14
        //   118: aaload         
        //   119: astore          element$iv
        //   121: aload           element$iv
        //   123: astore          replacement
        //   125: iconst_0       
        //   126: istore          $i$a$-forEach-ExtensionsKt$replacePlain$1$1
        //   128: aload           result
        //   130: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   133: aload           replacement
        //   135: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   138: checkcast       Ljava/lang/String;
        //   141: aload           replacement
        //   143: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   146: checkcast       Ljava/lang/String;
        //   149: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   152: astore          result
        //   154: nop            
        //   155: iinc            14, 1
        //   158: goto            107
        //   161: nop            
        //   162: aload           result
        //   164: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   167: aload           19
        //   169: swap           
        //   170: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   175: pop            
        //   176: goto            53
        //   179: aload           destination$iv$iv
        //   181: checkcast       Ljava/util/List;
        //   184: nop            
        //   185: areturn        
        //    Signature:
        //  (Ljava/util/Collection<+Lnet/kyori/adventure/text/ComponentLike;>;[Lkotlin/Pair<Ljava/lang/String;Ljava/lang/String;>;)Ljava/util/List<Lnet/kyori/adventure/text/ComponentLike;>;
        //    MethodParameters:
        //  Name                Flags  
        //  ------------------  -----
        //  $this$replacePlain  
        //  replacements        
        //    StackMapTable: 00 04 FF 00 35 00 08 07 01 DF 07 02 BD 07 01 FB 01 07 01 FB 07 01 DF 01 07 01 B1 00 00 FF 00 35 00 14 07 01 DF 07 02 BD 07 01 FB 01 07 01 FB 07 01 DF 01 07 01 B1 07 00 04 07 02 BF 01 07 00 04 07 02 BD 01 01 01 00 00 00 07 01 DF 00 00 35 FF 00 11 00 08 07 01 DF 07 02 BD 07 01 FB 01 07 01 FB 07 01 DF 01 07 01 B1 00 00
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
    
    public static final double addPercent(final double $this$addPercent, final double percent) {
        return $this$addPercent + $this$addPercent * (percent / 100.0);
    }
    
    @NotNull
    public static final User getOrLoadUser(@NotNull final UserManager $this$getOrLoadUser, @NotNull final UUID uuid) {
        Intrinsics.checkNotNullParameter($this$getOrLoadUser, "<this>");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        asyncOnly();
        User user;
        if ((user = $this$getOrLoadUser.getUser(uuid)) == null) {
            final User join = $this$getOrLoadUser.loadUser(uuid).join();
            Intrinsics.checkNotNullExpressionValue(join, "join(...)");
            user = join;
        }
        return user;
    }
    
    @Nullable
    public static final Group getOrLoadGroup(@NotNull final GroupManager $this$getOrLoadGroup, @NotNull final String name) {
        Intrinsics.checkNotNullParameter($this$getOrLoadGroup, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        asyncOnly();
        Group group;
        if ((group = $this$getOrLoadGroup.getGroup(name)) == null) {
            final Optional<Group> join = $this$getOrLoadGroup.loadGroup(name).join();
            Intrinsics.checkNotNullExpressionValue(join, "join(...)");
            group = OptionalsKt.getOrNull(join);
        }
        return group;
    }
    
    @Nullable
    public static final String getPrefix(@NotNull final User $this$prefix) {
        Intrinsics.checkNotNullParameter($this$prefix, "<this>");
        final GroupManager groupManager = LuckPermsProvider.get().getGroupManager();
        Intrinsics.checkNotNullExpressionValue(groupManager, "getGroupManager(...)");
        final String primaryGroup = $this$prefix.getPrimaryGroup();
        Intrinsics.checkNotNullExpressionValue(primaryGroup, "getPrimaryGroup(...)");
        final Group orLoadGroup = getOrLoadGroup(groupManager, primaryGroup);
        return (orLoadGroup != null) ? getPrefix(orLoadGroup) : null;
    }
    
    @Nullable
    public static final String getPrefix(@NotNull final Group $this$prefix) {
        Intrinsics.checkNotNullParameter($this$prefix, "<this>");
        return $this$prefix.getCachedData().getMetaData().getPrefix();
    }
    
    public static final double removePercent(final double $this$removePercent, final double percent) {
        return $this$removePercent - $this$removePercent * (percent / 100.0);
    }
    
    @NotNull
    public static final Sequence<ComponentLike> replace(@NotNull final Sequence<? extends ComponentLike> $this$replace, @NotNull final String key, @NotNull final ComponentLike value) {
        Intrinsics.checkNotNullParameter($this$replace, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return SequencesKt___SequencesKt.map((Sequence<?>)$this$replace, (Function1<? super Object, ? extends ComponentLike>)ExtensionsKt::replace$lambda$8);
    }
    
    @NotNull
    public static final List<ComponentLike> replaceComponent(@NotNull final Collection<? extends ComponentLike> $this$replaceComponent, @NotNull final Pair<String, ? extends ComponentLike>... replacements) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* replacements */
        //     7: ldc_w           "replacements"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_0         /* $this$replaceComponent */
        //    14: checkcast       Ljava/lang/Iterable;
        //    17: astore_2        /* $this$map$iv */
        //    18: iconst_0       
        //    19: istore_3        /* $i$f$map */
        //    20: aload_2         /* $this$map$iv */
        //    21: astore          4
        //    23: new             Ljava/util/ArrayList;
        //    26: dup            
        //    27: aload_2         /* $this$map$iv */
        //    28: bipush          10
        //    30: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    33: invokespecial   java/util/ArrayList.<init>:(I)V
        //    36: checkcast       Ljava/util/Collection;
        //    39: astore          destination$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$mapTo
        //    44: aload           $this$mapTo$iv$iv
        //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    51: astore          7
        //    53: aload           7
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            173
        //    63: aload           7
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: astore          item$iv$iv
        //    72: aload           destination$iv$iv
        //    74: aload           item$iv$iv
        //    76: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //    79: astore          9
        //    81: astore          19
        //    83: iconst_0       
        //    84: istore          $i$a$-map-ExtensionsKt$replaceComponent$1
        //    86: aconst_null    
        //    87: astore          result
        //    89: aload           it
        //    91: astore          result
        //    93: aload_1         /* replacements */
        //    94: astore          $this$forEach$iv
        //    96: iconst_0       
        //    97: istore          $i$f$forEach
        //    99: iconst_0       
        //   100: istore          14
        //   102: aload           $this$forEach$iv
        //   104: arraylength    
        //   105: istore          15
        //   107: iload           14
        //   109: iload           15
        //   111: if_icmpge       158
        //   114: aload           $this$forEach$iv
        //   116: iload           14
        //   118: aaload         
        //   119: astore          element$iv
        //   121: aload           element$iv
        //   123: astore          replacement
        //   125: iconst_0       
        //   126: istore          $i$a$-forEach-ExtensionsKt$replaceComponent$1$1
        //   128: aload           it
        //   130: aload           replacement
        //   132: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   135: checkcast       Ljava/lang/String;
        //   138: aload           replacement
        //   140: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   143: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   146: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/ComponentLike;
        //   149: astore          result
        //   151: nop            
        //   152: iinc            14, 1
        //   155: goto            107
        //   158: nop            
        //   159: aload           result
        //   161: aload           19
        //   163: swap           
        //   164: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   169: pop            
        //   170: goto            53
        //   173: aload           destination$iv$iv
        //   175: checkcast       Ljava/util/List;
        //   178: nop            
        //   179: areturn        
        //    Signature:
        //  (Ljava/util/Collection<+Lnet/kyori/adventure/text/ComponentLike;>;[Lkotlin/Pair<Ljava/lang/String;+Lnet/kyori/adventure/text/ComponentLike;>;)Ljava/util/List<Lnet/kyori/adventure/text/ComponentLike;>;
        //    MethodParameters:
        //  Name                    Flags  
        //  ----------------------  -----
        //  $this$replaceComponent  
        //  replacements            
        //    StackMapTable: 00 04 FF 00 35 00 08 07 01 DF 07 02 BD 07 01 FB 01 07 01 FB 07 01 DF 01 07 01 B1 00 00 FF 00 35 00 14 07 01 DF 07 02 BD 07 01 FB 01 07 01 FB 07 01 DF 01 07 01 B1 07 00 04 07 02 BF 01 07 02 BF 07 02 BD 01 01 01 00 00 00 07 01 DF 00 00 32 FF 00 0E 00 08 07 01 DF 07 02 BD 07 01 FB 01 07 01 FB 07 01 DF 01 07 01 B1 00 00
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
    public static final List<ComponentWrapper> wrap(@NotNull final Collection<? extends ComponentLike> $this$wrap) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$wrap */
        //     7: checkcast       Ljava/lang/Iterable;
        //    10: astore_1        /* $this$map$iv */
        //    11: iconst_0       
        //    12: istore_2        /* $i$f$map */
        //    13: aload_1         /* $this$map$iv */
        //    14: astore_3       
        //    15: new             Ljava/util/ArrayList;
        //    18: dup            
        //    19: aload_1         /* $this$map$iv */
        //    20: bipush          10
        //    22: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    25: invokespecial   java/util/ArrayList.<init>:(I)V
        //    28: checkcast       Ljava/util/Collection;
        //    31: astore          destination$iv$iv
        //    33: iconst_0       
        //    34: istore          $i$f$mapTo
        //    36: aload_3         /* $this$mapTo$iv$iv */
        //    37: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    42: astore          6
        //    44: aload           6
        //    46: invokeinterface java/util/Iterator.hasNext:()Z
        //    51: ifeq            94
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    61: astore          item$iv$iv
        //    63: aload           destination$iv$iv
        //    65: aload           item$iv$iv
        //    67: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //    70: astore          8
        //    72: astore          10
        //    74: iconst_0       
        //    75: istore          $i$a$-map-ExtensionsKt$wrap$1
        //    77: aload           it
        //    79: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //    82: aload           10
        //    84: swap           
        //    85: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    90: pop            
        //    91: goto            44
        //    94: aload           destination$iv$iv
        //    96: checkcast       Ljava/util/List;
        //    99: nop            
        //   100: areturn        
        //    Signature:
        //  (Ljava/util/Collection<+Lnet/kyori/adventure/text/ComponentLike;>;)Ljava/util/List<Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;>;
        //    MethodParameters:
        //  Name        Flags  
        //  ----------  -----
        //  $this$wrap  
        //    StackMapTable: 00 02 FF 00 2C 00 07 07 01 DF 07 01 FB 01 07 01 FB 07 01 DF 01 07 01 B1 00 00 31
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
    public static final List<ComponentWrapper> wrap(@NotNull final Sequence<? extends ComponentLike> $this$wrap) {
        Intrinsics.checkNotNullParameter($this$wrap, "<this>");
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map((Sequence<?>)$this$wrap, (Function1<? super Object, ? extends ComponentWrapper>)ExtensionsKt::wrap$lambda$12));
    }
    
    public static final void sendTitle(@NotNull final Player $this$sendTitle, @NotNull final LegacyTitleConfiguration title) {
        Intrinsics.checkNotNullParameter($this$sendTitle, "<this>");
        Intrinsics.checkNotNullParameter(title, "title");
        if (!Intrinsics.areEqual(title.getEnabled(), false)) {
            final Audience player = SharedAdventure.Companion.getAudiences().player($this$sendTitle);
            final ComponentWrapper title2 = title.getTitle();
            Intrinsics.checkNotNull(title2);
            final Component component = title2.getComponent();
            final ComponentWrapper subtitle = title.getSubtitle();
            Intrinsics.checkNotNull(subtitle);
            final Component component2 = subtitle.getComponent();
            final LegacyTitleConfiguration.Times times = title.getTimes();
            Intrinsics.checkNotNull(times);
            final java.time.Duration fadeIn = times.getFadeIn();
            Intrinsics.checkNotNull(fadeIn);
            final java.time.Duration stay = title.getTimes().getStay();
            Intrinsics.checkNotNull(stay);
            final java.time.Duration fadeOut = title.getTimes().getFadeOut();
            Intrinsics.checkNotNull(fadeOut);
            player.showTitle(Title.title(component, component2, Title.Times.times(fadeIn, stay, fadeOut)));
        }
    }
    
    public static final void syncOnly() {
        if (!Bukkit.isPrimaryThread()) {
            final int n = 0;
            throw new IllegalArgumentException("This block of code must be only executed synchronously".toString());
        }
    }
    
    public static final void asyncOnly() {
        if (Bukkit.isPrimaryThread()) {
            final int n = 0;
            throw new IllegalArgumentException("This block of code must be only executed asynchronously".toString());
        }
    }
    
    public static final void dispatchCommand(@NotNull final CommandSender $this$dispatchCommand, @NotNull final String command) {
        Intrinsics.checkNotNullParameter($this$dispatchCommand, "<this>");
        Intrinsics.checkNotNullParameter(command, "command");
        $this$dispatchCommand.getServer().dispatchCommand($this$dispatchCommand, command);
    }
    
    @NotNull
    public static final Component parseMiniMessage(@NotNull final String $this$parseMiniMessage, @NotNull final TagResolver[] tagResolvers, @NotNull final MiniMessage miniMessage) {
        Intrinsics.checkNotNullParameter($this$parseMiniMessage, "<this>");
        Intrinsics.checkNotNullParameter(tagResolvers, "tagResolvers");
        Intrinsics.checkNotNullParameter(miniMessage, "miniMessage");
        final Component deserialize = miniMessage.deserialize($this$parseMiniMessage, (TagResolver[])Arrays.copyOf(tagResolvers, tagResolvers.length));
        Intrinsics.checkNotNullExpressionValue(deserialize, "deserialize(...)");
        return deserialize;
    }
    
    @NotNull
    public static final String allContent(@NotNull final Component $this$allContent) {
        Intrinsics.checkNotNullParameter($this$allContent, "<this>");
        return stripLegacyColors(AdventureExtensionsKt.legacy($this$allContent));
    }
    
    @NotNull
    public static final BukkitTask runTaskLater-exY8QGI(@NotNull final BukkitScheduler $this$runTaskLater, @NotNull final Plugin plugin, final long duration, @NotNull final Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter($this$runTaskLater, "$this$runTaskLater");
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        final Runnable runnable2 = ExtensionsKt::runTaskLater_exY8QGI$lambda$15;
        final java.time.Duration ofSeconds = java.time.Duration.ofSeconds(Duration.getInWholeSeconds-impl(duration), Duration.getNanosecondsComponent-impl(duration));
        Intrinsics.checkNotNullExpressionValue(ofSeconds, "toComponents-impl(...)");
        final BukkitTask runTaskLater = $this$runTaskLater.runTaskLater(plugin, runnable2, toTicks(ofSeconds));
        Intrinsics.checkNotNullExpressionValue(runTaskLater, "runTaskLater(...)");
        return runTaskLater;
    }
    
    @NotNull
    public static final <T> Terminable toTerminable(@NotNull final T $this$toTerminable, @NotNull final Function1<? super T, Unit> closeFunction, @NotNull final Function1<? super T, Boolean> isClosedFunction) {
        Intrinsics.checkNotNullParameter($this$toTerminable, "<this>");
        Intrinsics.checkNotNullParameter(closeFunction, "closeFunction");
        Intrinsics.checkNotNullParameter(isClosedFunction, "isClosedFunction");
        return (Terminable)new ExtensionsKt$toTerminable.ExtensionsKt$toTerminable$2((Function1)closeFunction, (Object)$this$toTerminable, (Function1)isClosedFunction);
    }
    
    @NotNull
    public static final <T extends AutoCloseable> Terminable toTerminable(@NotNull final T $this$toTerminable, @NotNull final Function1<? super T, Unit> closeFunction, @NotNull final Function1<? super T, Boolean> isClosedFunction) {
        Intrinsics.checkNotNullParameter($this$toTerminable, "<this>");
        Intrinsics.checkNotNullParameter(closeFunction, "closeFunction");
        Intrinsics.checkNotNullParameter(isClosedFunction, "isClosedFunction");
        return (Terminable)new ExtensionsKt$toTerminable.ExtensionsKt$toTerminable$4((Function1)closeFunction, (AutoCloseable)$this$toTerminable, (Function1)isClosedFunction);
    }
    
    @NotNull
    public static final Sequence<ChunkPosition> chunks(@NotNull final BlockRegion $this$chunks) {
        Intrinsics.checkNotNullParameter($this$chunks, "<this>");
        final String world = $this$chunks.getMin().getWorld();
        final ChunkPosition minChunk = $this$chunks.getMin().toChunk();
        final ChunkPosition maxChunk = $this$chunks.getMax().toChunk();
        return SequencesKt__SequenceBuilderKt.sequence((Function2<? super SequenceScope<? super ChunkPosition>, ? super Continuation<? super Unit>, ?>)new ExtensionsKt$chunks.ExtensionsKt$chunks$1(minChunk, maxChunk, world, (Continuation)null));
    }
    
    @NotNull
    public static final BlockRegion withWorld(@NotNull final BlockRegion $this$withWorld, @NotNull final String world) {
        Intrinsics.checkNotNullParameter($this$withWorld, "<this>");
        Intrinsics.checkNotNullParameter(world, "world");
        final BlockPosition min = $this$withWorld.getMin();
        Intrinsics.checkNotNullExpressionValue(min, "getMin(...)");
        final BlockPosition withWorld = withWorld(min, world);
        final BlockPosition max = $this$withWorld.getMax();
        Intrinsics.checkNotNullExpressionValue(max, "getMax(...)");
        final BlockRegion of = BlockRegion.of(withWorld, withWorld(max, world));
        Intrinsics.checkNotNullExpressionValue(of, "of(...)");
        return of;
    }
    
    @NotNull
    public static final Sequence<BlockPosition> blocks(@NotNull final BlockRegion $this$blocks) {
        Intrinsics.checkNotNullParameter($this$blocks, "<this>");
        return SequencesKt___SequencesKt.flatMap(SequencesKt___SequencesKt.flatMap(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)new IntRange($this$blocks.getMin().getX(), $this$blocks.getMax().getX())), (Function1<? super Object, ?>)ExtensionsKt::blocks$lambda$20), (Function1<? super Object, ? extends Sequence<?>>)ExtensionsKt::blocks$lambda$21), (Function1<? super Object, ? extends Sequence<? extends BlockPosition>>)ExtensionsKt::blocks$lambda$22);
    }
    
    public static final int size(@NotNull final BlockRegion $this$size) {
        Intrinsics.checkNotNullParameter($this$size, "<this>");
        return $this$size.getWidth() * $this$size.getDepth() * $this$size.getHeight();
    }
    
    @NotNull
    public static final Task runRepeating-vLdBGDU(@NotNull final Scheduler $this$runRepeating, final long delay, final long period, @NotNull final Function1<? super Task, Unit> action) {
        Intrinsics.checkNotNullParameter($this$runRepeating, "$this$runRepeating");
        Intrinsics.checkNotNullParameter(action, "action");
        final Task runRepeating = $this$runRepeating.runRepeating(ExtensionsKt::runRepeating_vLdBGDU$lambda$23, toTicks-LRDsOJo(delay), toTicks-LRDsOJo(period));
        Intrinsics.checkNotNullExpressionValue(runRepeating, "runRepeating(...)");
        return runRepeating;
    }
    
    @NotNull
    public static final <T extends Event> SingleSubscription<T> handlerAsync(@NotNull final SingleSubscriptionBuilder<T> $this$handlerAsync, @NotNull final Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter($this$handlerAsync, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        final SingleSubscription handler = $this$handlerAsync.handler(ExtensionsKt::handlerAsync$lambda$26);
        Intrinsics.checkNotNullExpressionValue(handler, "handler(...)");
        return (SingleSubscription<T>)handler;
    }
    
    @NotNull
    public static final BlockPosition withWorld(@NotNull final BlockPosition $this$withWorld, @NotNull final String world) {
        Intrinsics.checkNotNullParameter($this$withWorld, "<this>");
        Intrinsics.checkNotNullParameter(world, "world");
        if (Intrinsics.areEqual($this$withWorld.getWorld(), world)) {
            return $this$withWorld;
        }
        final BlockPosition of = BlockPosition.of($this$withWorld.getX(), $this$withWorld.getY(), $this$withWorld.getZ(), world);
        Intrinsics.checkNotNullExpressionValue(of, "of(...)");
        return of;
    }
    
    @NotNull
    public static final <T> Promise<T> runAsync(@NotNull final Function0<? extends T> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (Bukkit.isPrimaryThread()) {
            final Promise call = Schedulers.async().call((Callable)ExtensionsKt::runAsync$lambda$27);
            Intrinsics.checkNotNullExpressionValue(call, "call(...)");
            return (Promise<T>)call;
        }
        final Promise completed = Promise.completed((Object)task.invoke());
        Intrinsics.checkNotNullExpressionValue(completed, "completed(...)");
        return (Promise<T>)completed;
    }
    
    @NotNull
    public static final <T> Promise<T> runSync(@NotNull final Function0<? extends T> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (Bukkit.isPrimaryThread()) {
            final Promise completed = Promise.completed((Object)task.invoke());
            Intrinsics.checkNotNullExpressionValue(completed, "completed(...)");
            return (Promise<T>)completed;
        }
        final Promise call = Schedulers.sync().call((Callable)ExtensionsKt::runSync$lambda$28);
        Intrinsics.checkNotNullExpressionValue(call, "call(...)");
        return (Promise<T>)call;
    }
    
    @NotNull
    public static final String serializeToNBT(@NotNull final Map<Integer, ? extends ItemStack> $this$serializeToNBT) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: new             Lru/elementcraft/commons/__libraries__/com/fasterxml/jackson/databind/ObjectMapper;
        //     9: dup            
        //    10: invokespecial   ru/elementcraft/commons/__libraries__/com/fasterxml/jackson/databind/ObjectMapper.<init>:()V
        //    13: aload_0         /* $this$serializeToNBT */
        //    14: astore_1       
        //    15: astore          15
        //    17: iconst_0       
        //    18: istore_2        /* $i$f$mapValues */
        //    19: aload_1         /* $this$mapValues$iv */
        //    20: astore_3       
        //    21: new             Ljava/util/LinkedHashMap;
        //    24: dup            
        //    25: aload_1         /* $this$mapValues$iv */
        //    26: invokeinterface java/util/Map.size:()I
        //    31: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //    34: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    37: checkcast       Ljava/util/Map;
        //    40: astore          destination$iv$iv
        //    42: iconst_0       
        //    43: istore          $i$f$mapValuesTo
        //    45: aload_3         /* $this$mapValuesTo$iv$iv */
        //    46: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    51: checkcast       Ljava/lang/Iterable;
        //    54: astore          $this$associateByTo$iv$iv$iv
        //    56: iconst_0       
        //    57: istore          $i$f$associateByTo
        //    59: aload           $this$associateByTo$iv$iv$iv
        //    61: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    66: astore          8
        //    68: aload           8
        //    70: invokeinterface java/util/Iterator.hasNext:()Z
        //    75: ifeq            158
        //    78: aload           8
        //    80: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    85: astore          element$iv$iv$iv
        //    87: aload           destination$iv$iv
        //    89: aload           element$iv$iv$iv
        //    91: checkcast       Ljava/util/Map$Entry;
        //    94: astore          10
        //    96: astore          11
        //    98: iconst_0       
        //    99: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv
        //   101: aload           it$iv$iv
        //   103: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   108: aload           11
        //   110: swap           
        //   111: aload           element$iv$iv$iv
        //   113: checkcast       Ljava/util/Map$Entry;
        //   116: astore          13
        //   118: astore          17
        //   120: astore          16
        //   122: iconst_0       
        //   123: istore          $i$a$-mapValues-ExtensionsKt$serializeToNBT$1
        //   125: aload           entry
        //   127: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   132: checkcast       Lorg/bukkit/inventory/ItemStack;
        //   135: invokestatic    ru/elementcraft/commons/__libraries__/nbtapi/NBT.itemStackToNBT:(Lorg/bukkit/inventory/ItemStack;)Lru/elementcraft/commons/__libraries__/nbtapi/iface/ReadWriteNBT;
        //   138: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   141: astore          18
        //   143: aload           16
        //   145: aload           17
        //   147: aload           18
        //   149: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   154: pop            
        //   155: goto            68
        //   158: aload           destination$iv$iv
        //   160: nop            
        //   161: nop            
        //   162: aload           15
        //   164: swap           
        //   165: invokevirtual   ru/elementcraft/commons/__libraries__/com/fasterxml/jackson/databind/ObjectMapper.writeValueAsString:(Ljava/lang/Object;)Ljava/lang/String;
        //   168: dup            
        //   169: ldc_w           "writeValueAsString(...)"
        //   172: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   175: areturn        
        //    Signature:
        //  (Ljava/util/Map<Ljava/lang/Integer;+Lorg/bukkit/inventory/ItemStack;>;)Ljava/lang/String;
        //    MethodParameters:
        //  Name                  Flags  
        //  --------------------  -----
        //  $this$serializeToNBT  
        //    StackMapTable: 00 02 FF 00 44 00 10 07 00 B2 07 00 B2 01 07 00 B2 07 00 B2 01 07 01 FB 01 07 01 B1 00 00 00 00 00 00 07 04 F3 00 00 FB 00 59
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
    public static final Map<Integer, ItemStack> deserializeItems(@NotNull final String $this$deserializeItems) {
        Intrinsics.checkNotNullParameter($this$deserializeItems, "<this>");
        final ExtensionsKt$deserializeItems$type.ExtensionsKt$deserializeItems$type$1 type = new ExtensionsKt$deserializeItems$type.ExtensionsKt$deserializeItems$type$1();
        final Map<? extends K, ? extends V> valueAs = new ObjectMapper().createParser($this$deserializeItems).readValueAs((TypeReference<?>)type);
        Intrinsics.checkNotNullExpressionValue(valueAs, "readValueAs(...)");
        return (Map<Integer, ItemStack>)MapsKt__MapsKt.toMap((Sequence<? extends Pair<?, ?>>)SequencesKt___SequencesKt.mapNotNull((Sequence<?>)MapsKt___MapsKt.asSequence((Map<?, ?>)valueAs), (Function1<? super Object, ?>)ExtensionsKt::deserializeItems$lambda$31));
    }
    
    @NotNull
    public static final Map<Integer, ItemStack> contentsToMap(@NotNull final Inventory $this$contentsToMap) {
        Intrinsics.checkNotNullParameter($this$contentsToMap, "<this>");
        final ItemStack[] contents = $this$contentsToMap.getContents();
        Intrinsics.checkNotNullExpressionValue(contents, "getContents(...)");
        return (Map<Integer, ItemStack>)MapsKt__MapsKt.toMap((Sequence<? extends Pair<?, ?>>)SequencesKt___SequencesKt.mapIndexed((Sequence<?>)ArraysKt___ArraysKt.asSequence((? extends T[])contents), (Function2<? super Integer, ? super Object, ?>)ExtensionsKt::contentsToMap$lambda$32));
    }
    
    @NotNull
    public static final String translateAlternateColorCodes(@NotNull final String $this$translateAlternateColorCodes, final char char) {
        Intrinsics.checkNotNullParameter($this$translateAlternateColorCodes, "<this>");
        final String translateAlternateColorCodes = ChatColor.translateAlternateColorCodes(char, $this$translateAlternateColorCodes);
        Intrinsics.checkNotNullExpressionValue(translateAlternateColorCodes, "translateAlternateColorCodes(...)");
        return translateAlternateColorCodes;
    }
    
    @NotNull
    public static final String stripLegacyColors(@NotNull final String $this$stripLegacyColors) {
        Intrinsics.checkNotNullParameter($this$stripLegacyColors, "<this>");
        final String stripColor = ChatColor.stripColor($this$stripLegacyColors);
        Intrinsics.checkNotNull(stripColor);
        return stripColor;
    }
    
    @NotNull
    public static final String stripMiniMessageTags(@NotNull final String $this$stripMiniMessageTags) {
        Intrinsics.checkNotNullParameter($this$stripMiniMessageTags, "<this>");
        final String stripTags = MiniMessage.miniMessage().stripTags($this$stripMiniMessageTags);
        Intrinsics.checkNotNullExpressionValue(stripTags, "stripTags(...)");
        return stripTags;
    }
    
    @NotNull
    public static final Component fromLegacyString(@NotNull final String $this$fromLegacyString) {
        Intrinsics.checkNotNullParameter($this$fromLegacyString, "<this>");
        final TextComponent deserialize = LegacyComponentSerializer.legacySection().deserialize($this$fromLegacyString);
        Intrinsics.checkNotNullExpressionValue(deserialize, "deserialize(...)");
        return deserialize;
    }
    
    @NotNull
    public static final String replaceLegacyColorsWithMiniMessage(@NotNull final String $this$replaceLegacyColorsWithMiniMessage) {
        Intrinsics.checkNotNullParameter($this$replaceLegacyColorsWithMiniMessage, "<this>");
        Object result = null;
        result = $this$replaceLegacyColorsWithMiniMessage;
        final Map $this$forEach$iv = getLegacyColorsToMiniMessage();
        final int $i$f$forEach = 0;
        for (final Map.Entry it : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = it;
            final int n = 0;
            result = StringsKt__StringsJVMKt.replace$default((String)result, it.getKey(), it.getValue(), false, 4, null);
        }
        return (String)result;
    }
    
    @NotNull
    public static final ContextualTaskBuilder every(@NotNull final TaskBuilder.ThreadContextual $this$every, @NotNull final java.time.Duration duration) {
        Intrinsics.checkNotNullParameter($this$every, "<this>");
        Intrinsics.checkNotNullParameter(duration, "duration");
        final ContextualTaskBuilder every = $this$every.every(toTicks(duration));
        Intrinsics.checkNotNullExpressionValue(every, "every(...)");
        return every;
    }
    
    @NotNull
    public static final Map<String, String> getLegacyColorsToMiniMessage() {
        final Map<String, String> value = ExtensionsKt.legacyColorsToMiniMessage$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }
    
    public static final void changeChestState(@NotNull final Location location, final boolean open) {
        Intrinsics.checkNotNullParameter(location, "location");
        final World world = location.getWorld();
        Intrinsics.checkNotNull(world, "null cannot be cast to non-null type org.bukkit.craftbukkit.v1_16_R3.CraftWorld");
        final WorldServer nmsWorld = ((CraftWorld)world).getHandle();
        final net.minecraft.server.v1_16_R3.BlockPosition position = new net.minecraft.server.v1_16_R3.BlockPosition(location.getX(), location.getY(), location.getZ());
        final TileEntity tileEntity = nmsWorld.getTileEntity(position);
        Intrinsics.checkNotNull(tileEntity, "null cannot be cast to non-null type net.minecraft.server.v1_16_R3.TileEntityEnderChest");
        final TileEntityEnderChest tileChest = (TileEntityEnderChest)tileEntity;
        nmsWorld.playBlockAction(position, tileChest.getBlock().getBlock(), 1, (int)(open ? 1 : 0));
    }
    
    private static final Component replace$lambda$4(final String $key, final String $value, final ComponentLike it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AdventureExtensionsKt.replace(it, $key, $value);
    }
    
    private static final Component replace$lambda$5(final String $key, final Number $value, final ComponentLike it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AdventureExtensionsKt.replace(it, $key, ru.elementcraft.commons.universal.ExtensionsKt.format($value));
    }
    
    private static final ComponentLike replace$lambda$8(final String $key, final ComponentLike $value, final ComponentLike it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AdventureExtensionsKt.replace(it, $key, $value);
    }
    
    private static final ComponentWrapper wrap$lambda$12(final ComponentLike it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ComponentWrapperKt.wrap(it);
    }
    
    private static final void runTaskLater_exY8QGI$lambda$15(final Function0 $runnable) {
        $runnable.invoke();
    }
    
    private static final boolean toTerminable$lambda$16(final Object <this>) {
        Intrinsics.checkNotNullParameter(<this>, "<this>");
        return false;
    }
    
    private static final Unit toTerminable$lambda$17(final AutoCloseable <this>) {
        Intrinsics.checkNotNullParameter(<this>, "<this>");
        <this>.close();
        return Unit.INSTANCE;
    }
    
    private static final BlockPosition blocks$lambda$20$lambda$19$lambda$18(final int $x, final int $z, final BlockRegion $this_blocks, final int y) {
        return BlockPosition.of($x, y, $z, $this_blocks.getMin().getWorld());
    }
    
    private static final Sequence blocks$lambda$20$lambda$19(final BlockRegion $this_blocks, final int $x, final int z) {
        return SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)new IntRange($this_blocks.getMin().getY(), $this_blocks.getMax().getY())), (Function1<? super Object, ?>)ExtensionsKt::blocks$lambda$20$lambda$19$lambda$18);
    }
    
    private static final Sequence blocks$lambda$20(final BlockRegion $this_blocks, final int x) {
        return SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)new IntRange($this_blocks.getMin().getZ(), $this_blocks.getMax().getZ())), (Function1<? super Object, ?>)ExtensionsKt::blocks$lambda$20$lambda$19);
    }
    
    private static final Sequence blocks$lambda$21(final Sequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }
    
    private static final Sequence blocks$lambda$22(final Sequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }
    
    private static final void runRepeating_vLdBGDU$lambda$23(final Function1 $action, final Task task) {
        Intrinsics.checkNotNull(task);
        $action.invoke(task);
    }
    
    private static final void handlerAsync$lambda$25$lambda$24(final Function1 $action, final Event $it) {
        Intrinsics.checkNotNull($it);
        $action.invoke($it);
    }
    
    private static final Unit handlerAsync$lambda$25(final Function1 $action, final Event it) {
        Schedulers.async().run(ExtensionsKt::handlerAsync$lambda$25$lambda$24);
        return Unit.INSTANCE;
    }
    
    private static final void handlerAsync$lambda$26(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Object runAsync$lambda$27(final Function0 $tmp0) {
        return $tmp0.invoke();
    }
    
    private static final Object runSync$lambda$28(final Function0 $tmp0) {
        return $tmp0.invoke();
    }
    
    private static final Pair deserializeItems$lambda$31(final Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final ItemStack itemStackFromNBT = NBT.itemStackFromNBT(NBT.parseNBT(it.getValue()));
        Pair<Object, ItemStack> to;
        if (itemStackFromNBT != null) {
            final ItemStack item = itemStackFromNBT;
            final int n = 0;
            to = TuplesKt.to(it.getKey(), item);
        }
        else {
            to = null;
        }
        return to;
    }
    
    private static final Pair contentsToMap$lambda$32(final int slot, final ItemStack item) {
        return TuplesKt.to(slot, item);
    }
    
    private static final Object2ObjectMap legacyColorsToMiniMessage_delegate$lambda$37() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: checkcast       Ljava/lang/Iterable;
        //     6: astore_0        /* $this$associateWith$iv */
        //     7: iconst_0       
        //     8: istore_1        /* $i$f$associateWith */
        //     9: new             Ljava/util/LinkedHashMap;
        //    12: dup            
        //    13: aload_0         /* $this$associateWith$iv */
        //    14: bipush          10
        //    16: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    19: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //    22: bipush          16
        //    24: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //    27: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    30: astore_2        /* result$iv */
        //    31: aload_0         /* $this$associateWith$iv */
        //    32: astore_3        /* $this$associateWithTo$iv$iv */
        //    33: iconst_0       
        //    34: istore          $i$f$associateWithTo
        //    36: aload_3         /* $this$associateWithTo$iv$iv */
        //    37: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    42: astore          5
        //    44: aload           5
        //    46: invokeinterface java/util/Iterator.hasNext:()Z
        //    51: ifeq            354
        //    54: aload           5
        //    56: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    61: astore          element$iv$iv
        //    63: aload_2         /* result$iv */
        //    64: checkcast       Ljava/util/Map;
        //    67: aload           element$iv$iv
        //    69: aload           element$iv$iv
        //    71: checkcast       Lorg/bukkit/ChatColor;
        //    74: astore          7
        //    76: astore          16
        //    78: astore          15
        //    80: iconst_0       
        //    81: istore          $i$a$-associateWith-ExtensionsKt$legacyColorsToMiniMessage$2$1
        //    83: aload           it
        //    85: getstatic       ru/elementcraft/commons/paper/ExtensionsKt$WhenMappings.$EnumSwitchMapping$0:[I
        //    88: swap           
        //    89: invokevirtual   org/bukkit/ChatColor.ordinal:()I
        //    92: iaload         
        //    93: tableswitch {
        //                2: 196
        //                3: 202
        //                4: 208
        //                5: 214
        //                6: 220
        //                7: 226
        //                8: 232
        //                9: 238
        //               10: 244
        //               11: 250
        //               12: 256
        //               13: 262
        //               14: 268
        //               15: 274
        //               16: 280
        //               17: 286
        //               18: 292
        //               19: 298
        //               20: 304
        //               21: 310
        //               22: 316
        //               23: 322
        //          default: 328
        //        }
        //   196: ldc_w           "black"
        //   199: goto            336
        //   202: ldc_w           "dark_blue"
        //   205: goto            336
        //   208: ldc_w           "dark_green"
        //   211: goto            336
        //   214: ldc_w           "dark_aqua"
        //   217: goto            336
        //   220: ldc_w           "dark_red"
        //   223: goto            336
        //   226: ldc_w           "dark_purple"
        //   229: goto            336
        //   232: ldc_w           "gold"
        //   235: goto            336
        //   238: ldc_w           "gray"
        //   241: goto            336
        //   244: ldc_w           "dark_gray"
        //   247: goto            336
        //   250: ldc_w           "blue"
        //   253: goto            336
        //   256: ldc_w           "green"
        //   259: goto            336
        //   262: ldc_w           "aqua"
        //   265: goto            336
        //   268: ldc_w           "red"
        //   271: goto            336
        //   274: ldc_w           "light_purple"
        //   277: goto            336
        //   280: ldc_w           "yellow"
        //   283: goto            336
        //   286: ldc_w           "white"
        //   289: goto            336
        //   292: ldc_w           "obfuscated"
        //   295: goto            336
        //   298: ldc_w           "bold"
        //   301: goto            336
        //   304: ldc_w           "strikethrough"
        //   307: goto            336
        //   310: ldc_w           "underlined"
        //   313: goto            336
        //   316: ldc_w           "italic"
        //   319: goto            336
        //   322: ldc_w           "reset"
        //   325: goto            336
        //   328: new             Lkotlin/NoWhenBranchMatchedException;
        //   331: dup            
        //   332: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   335: athrow         
        //   336: nop            
        //   337: astore          17
        //   339: aload           15
        //   341: aload           16
        //   343: aload           17
        //   345: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   350: pop            
        //   351: goto            44
        //   354: aload_2         /* result$iv */
        //   355: checkcast       Ljava/util/Map;
        //   358: nop            
        //   359: astore_0        /* $this$associateWith$iv */
        //   360: nop            
        //   361: iconst_0       
        //   362: istore_1        /* $i$f$mapKeys */
        //   363: aload_0         /* $this$mapKeys$iv */
        //   364: astore_2       
        //   365: new             Ljava/util/LinkedHashMap;
        //   368: dup            
        //   369: aload_0         /* $this$mapKeys$iv */
        //   370: invokeinterface java/util/Map.size:()I
        //   375: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //   378: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   381: checkcast       Ljava/util/Map;
        //   384: astore_3        /* destination$iv$iv */
        //   385: iconst_0       
        //   386: istore          $i$f$mapKeysTo
        //   388: aload_2         /* $this$mapKeysTo$iv$iv */
        //   389: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   394: checkcast       Ljava/lang/Iterable;
        //   397: astore          $this$associateByTo$iv$iv$iv
        //   399: iconst_0       
        //   400: istore          $i$f$associateByTo
        //   402: aload           $this$associateByTo$iv$iv$iv
        //   404: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   409: astore          7
        //   411: aload           7
        //   413: invokeinterface java/util/Iterator.hasNext:()Z
        //   418: ifeq            502
        //   421: aload           7
        //   423: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   428: astore          element$iv$iv$iv
        //   430: aload_3         /* destination$iv$iv */
        //   431: aload           element$iv$iv$iv
        //   433: checkcast       Ljava/util/Map$Entry;
        //   436: astore          9
        //   438: astore          15
        //   440: iconst_0       
        //   441: istore          $i$a$-mapKeys-ExtensionsKt$legacyColorsToMiniMessage$2$2
        //   443: aload           it
        //   445: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   450: checkcast       Lorg/bukkit/ChatColor;
        //   453: invokevirtual   org/bukkit/ChatColor.getChar:()C
        //   456: invokedynamic   BootstrapMethod #20, makeConcatWithConstants:(C)Ljava/lang/String;
        //   461: aload           15
        //   463: swap           
        //   464: aload           element$iv$iv$iv
        //   466: checkcast       Ljava/util/Map$Entry;
        //   469: astore          11
        //   471: astore          12
        //   473: astore          13
        //   475: iconst_0       
        //   476: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapKeysTo$1$iv$iv
        //   478: aload           it$iv$iv
        //   480: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   485: astore          9
        //   487: aload           13
        //   489: aload           12
        //   491: aload           9
        //   493: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   498: pop            
        //   499: goto            411
        //   502: aload_3         /* destination$iv$iv */
        //   503: nop            
        //   504: nop            
        //   505: astore_0        /* $this$mapKeys$iv */
        //   506: nop            
        //   507: iconst_0       
        //   508: istore_1        /* $i$f$mapValues */
        //   509: aload_0         /* $this$mapValues$iv */
        //   510: astore_2       
        //   511: new             Ljava/util/LinkedHashMap;
        //   514: dup            
        //   515: aload_0         /* $this$mapValues$iv */
        //   516: invokeinterface java/util/Map.size:()I
        //   521: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //   524: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   527: checkcast       Ljava/util/Map;
        //   530: astore_3        /* destination$iv$iv */
        //   531: iconst_0       
        //   532: istore          $i$f$mapValuesTo
        //   534: aload_2         /* $this$mapValuesTo$iv$iv */
        //   535: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   540: checkcast       Ljava/lang/Iterable;
        //   543: astore          $this$associateByTo$iv$iv$iv
        //   545: iconst_0       
        //   546: istore          $i$f$associateByTo
        //   548: aload           $this$associateByTo$iv$iv$iv
        //   550: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   555: astore          7
        //   557: aload           7
        //   559: invokeinterface java/util/Iterator.hasNext:()Z
        //   564: ifeq            642
        //   567: aload           7
        //   569: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   574: astore          element$iv$iv$iv
        //   576: aload_3         /* destination$iv$iv */
        //   577: aload           element$iv$iv$iv
        //   579: checkcast       Ljava/util/Map$Entry;
        //   582: astore          9
        //   584: astore          10
        //   586: iconst_0       
        //   587: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv
        //   589: aload           it$iv$iv
        //   591: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   596: aload           10
        //   598: swap           
        //   599: aload           element$iv$iv$iv
        //   601: checkcast       Ljava/util/Map$Entry;
        //   604: astore          12
        //   606: astore          16
        //   608: astore          15
        //   610: iconst_0       
        //   611: istore          $i$a$-mapValues-ExtensionsKt$legacyColorsToMiniMessage$2$3
        //   613: aload           it
        //   615: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   620: invokedynamic   BootstrapMethod #21, makeConcatWithConstants:(Ljava/lang/Object;)Ljava/lang/String;
        //   625: astore          17
        //   627: aload           15
        //   629: aload           16
        //   631: aload           17
        //   633: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   638: pop            
        //   639: goto            557
        //   642: aload_3         /* destination$iv$iv */
        //   643: nop            
        //   644: nop            
        //   645: invokestatic    ru/elementcraft/commons/__libraries__/io/github/blackbaroness/fastutilextender/common/map/FastMap.newMap:()Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2ObjectMap;
        //   648: dup            
        //   649: ldc_w           "newMap(...)"
        //   652: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   655: checkcast       Ljava/util/Map;
        //   658: invokestatic    kotlin/collections/MapsKt.toMap:(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;
        //   661: checkcast       Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2ObjectMap;
        //   664: areturn        
        //    StackMapTable: 00 1E FF 00 2C 00 06 07 01 FB 01 07 04 F6 07 01 FB 01 07 01 B1 00 00 FF 00 97 00 11 07 01 FB 01 07 04 F6 07 01 FB 01 07 01 B1 07 00 04 07 05 61 01 00 00 00 00 00 00 07 00 B2 07 00 04 00 00 05 05 05 05 05 05 05 05 05 05 05 05 05 05 05 05 05 05 05 05 05 05 47 07 02 C6 FF 00 11 00 06 07 01 FB 01 07 04 F6 07 01 FB 01 07 01 B1 00 00 FF 00 38 00 08 07 00 B2 01 07 00 B2 07 00 B2 01 07 01 FB 01 07 01 B1 00 00 FB 00 5A 36 FB 00 54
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
    
    static {
        legacyColorsToMiniMessage$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)ExtensionsKt::legacyColorsToMiniMessage_delegate$lambda$37);
    }
}
