// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.extension.platform.Actor;
import java.util.UUID;
import java.util.Iterator;
import com.fastasyncworldedit.core.database.RollbackDatabase;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.math.BlockVector3;
import java.io.IOException;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.util.MainUtil;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.core.history.change.MutableFullBlockChange;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.fastasyncworldedit.core.history.RollbackOptimizedHistory;
import java.util.function.Supplier;
import com.fastasyncworldedit.core.database.DBHandler;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extension.platform.Platform;
import com.sk89q.worldedit.command.tool.BrushTool;

public class InspectBrush extends BrushTool
{
    public InspectBrush() {
        super("worldedit.tool.inspect");
    }
    
    @Override
    public boolean actSecondary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session) {
        return this.perform(player, session, false);
    }
    
    @Override
    public boolean actPrimary(final Platform server, final LocalConfiguration config, final Player player, final LocalSession session) {
        return this.perform(player, session, true);
    }
    
    public Vector3 getTarget(final Player player, final boolean adjacent) {
        final int range = (this.range > -1) ? this.getRange() : InspectBrush.DEFAULT_RANGE;
        if (adjacent) {
            final Location face = player.getBlockTraceFace(range, true);
            return face.add(face.getDirection());
        }
        return player.getBlockTrace(this.getRange(), true);
    }
    
    public boolean perform(final Player player, final LocalSession session, final boolean rightClick) {
        if (!player.hasPermission("worldedit.tool.inspect")) {
            player.print(Caption.of("fawe.error.no-perm", "worldedit.tool.inspect"));
            return false;
        }
        if (!Settings.settings().HISTORY.USE_DATABASE) {
            player.print(Caption.of("fawe.error.setting.disable", "history.use-database (Import with /history import )"));
            return false;
        }
        try {
            final BlockVector3 target = this.getTarget(player, rightClick).toBlockPoint();
            final int x = target.getBlockX();
            final int y = target.getBlockY();
            final int z = target.getBlockZ();
            final World world = player.getWorld();
            final RollbackDatabase db = DBHandler.dbHandler().getDatabase(world);
            int count = 0;
            for (Supplier<RollbackOptimizedHistory> supplier : db.getEdits(target, false)) {
                ++count;
                final RollbackOptimizedHistory edit = supplier.get();
                final Iterator<MutableFullBlockChange> iter = edit.getFullBlockIterator(null, 0, false);
                while (iter.hasNext()) {
                    final MutableFullBlockChange change = iter.next();
                    if (change.x == x && change.y == y) {
                        if (change.z != z) {
                            continue;
                        }
                        final int from = change.from;
                        final int to = change.to;
                        final UUID uuid = edit.getUUID();
                        final String name = Fawe.platform().getName(uuid);
                        final int index = edit.getIndex();
                        final long age = System.currentTimeMillis() - edit.getBDFile().lastModified();
                        final String ageFormatted = MainUtil.secToTime(age / 1000L);
                        final BlockState blockFrom = BlockState.getFromOrdinal(from);
                        final BlockState blockTo = BlockState.getFromOrdinal(to);
                        TranslatableComponent msg = Caption.of("fawe.worldedit.tool.tool.inspect.info", name, blockFrom, blockTo, ageFormatted);
                        final TextComponent hover = TextComponent.of("/tool inspect", TextColor.GOLD);
                        final String infoCmd = "//history summary " + uuid + " " + index;
                        msg = (TranslatableComponent)msg.hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, hover));
                        msg = (TranslatableComponent)msg.clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, infoCmd));
                        player.print(msg);
                    }
                }
            }
            player.print(Caption.of("fawe.worldedit.tool.tool.inspect.info.footer", count));
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        return true;
    }
    
    @Override
    public boolean canUse(final Actor actor) {
        return actor.hasPermission("worldedit.tool.inspect");
    }
}
