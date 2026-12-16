// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.flags.handler;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bukkit.Server;
import kotlin.text.StringsKt;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.ArrayList;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.wgaddons.flags.Flags;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldedit.util.Location;
import org.jetbrains.annotations.Nullable;
import com.sk89q.worldguard.LocalPlayer;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectList;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.FastList;
import com.sk89q.worldguard.session.Session;
import java.util.Set;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import com.sk89q.worldguard.session.handler.Handler;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000J
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u001f
                                                   \u0002\u0010"
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J^\u0010
                                                   \u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\b2\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u001a\u0010\u0006\u001a\u000e\u0012
                                                   \u0012\b\u0012\u0004\u0012\u00020	0\b0\u0007X\u0082\u000e¢\u0006\u0002
                                                   \u0000¨\u0006\u0019""" }, d2 = { "Lru/elementcraft/wgaddons/flags/handler/ConsoleCommandOnEntryFlagHandler;", "Lcom/sk89q/worldguard/session/handler/Handler;", "session", "Lcom/sk89q/worldguard/session/Session;", "<init>", "(Lcom/sk89q/worldguard/session/Session;)V", "lastCommands", "", "", "", "onCrossBoundary", "", "player", "Lcom/sk89q/worldguard/LocalPlayer;", "from", "Lcom/sk89q/worldedit/util/Location;", "to", "toSet", "Lcom/sk89q/worldguard/protection/ApplicableRegionSet;", "entered", "Lcom/sk89q/worldguard/protection/regions/ProtectedRegion;", "exited", "moveType", "Lcom/sk89q/worldguard/session/MoveType;", "Companion", "element-wg-addons" })
public final class ConsoleCommandOnEntryFlagHandler extends Handler
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private Collection<Set<String>> lastCommands;
    
    private ConsoleCommandOnEntryFlagHandler(final Session session) {
        super(session);
        final ObjectList create = FastList.objects.create();
        Intrinsics.checkNotNullExpressionValue((Object)create, "create(...)");
        this.lastCommands = (Collection<Set<String>>)create;
    }
    
    public boolean onCrossBoundary(@Nullable final LocalPlayer player, @Nullable final Location from, @Nullable final Location to, @Nullable final ApplicableRegionSet toSet, @Nullable final Set<? extends ProtectedRegion> entered, @Nullable final Set<? extends ProtectedRegion> exited, @Nullable final MoveType moveType) {
        if (toSet == null) {
            return true;
        }
        final WorldGuardPlugin plugin = WorldGuardPlugin.inst();
        final Collection commands = toSet.queryAllValues((RegionAssociable)player, (Flag)Flags.Companion.getCONSOLE_COMMAND_ON_ENTRY());
        for (final Set commands_ : commands) {
            if (!this.lastCommands.contains(commands_)) {
                plugin.getServer().getScheduler().runTaskLater((Plugin)plugin, ConsoleCommandOnEntryFlagHandler::onCrossBoundary$lambda$0, 4L);
                break;
            }
        }
        this.lastCommands = new ArrayList<Set<String>>(commands);
        if (!this.lastCommands.isEmpty()) {
            for (final ProtectedRegion region : toSet) {
                final Set commands_2 = (Set)region.getFlag((Flag)Flags.Companion.getCONSOLE_COMMAND_ON_ENTRY());
                if (commands_2 != null) {
                    this.lastCommands.add(commands_2);
                }
            }
        }
        return true;
    }
    
    private static final void onCrossBoundary$lambda$0(final Set $commands_, final WorldGuardPlugin $plugin, final LocalPlayer $player) {
        for (final String command : $commands_) {
            final Server server = $plugin.getServer();
            final CommandSender commandSender = (CommandSender)$plugin.getServer().getConsoleSender();
            Intrinsics.checkNotNull((Object)command);
            final String substring = command.substring(1);
            Intrinsics.checkNotNullExpressionValue((Object)substring, "substring(...)");
            final String s = "%username%";
            String name;
            if ($player == null || (name = $player.getName()) == null) {
                name = "";
            }
            server.dispatchCommand(commandSender, StringsKt.replace$default(substring, s, name, false, 4, (Object)null));
        }
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0016
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/wgaddons/flags/handler/ConsoleCommandOnEntryFlagHandler$Companion;", "", "<init>", "()V", "factory", "Lcom/sk89q/worldguard/session/handler/Handler$Factory;", "Lru/elementcraft/wgaddons/flags/handler/ConsoleCommandOnEntryFlagHandler;", "element-wg-addons" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final Handler.Factory<ConsoleCommandOnEntryFlagHandler> factory() {
            return (Handler.Factory<ConsoleCommandOnEntryFlagHandler>)new ConsoleCommandOnEntryFlagHandler$Companion$factory.ConsoleCommandOnEntryFlagHandler$Companion$factory$1();
        }
    }
}
