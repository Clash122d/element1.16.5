// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.util.Countable;
import com.sk89q.worldedit.LocalSession;
import java.lang.ref.SoftReference;
import com.google.common.collect.Lists;
import java.lang.ref.Reference;
import java.util.Collection;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import javax.annotation.Nullable;
import com.google.common.base.Function;
import com.sk89q.worldedit.util.formatting.component.PaginationBox;
import com.sk89q.worldedit.history.changeset.ChangeSet;
import java.util.List;
import java.util.concurrent.ExecutionException;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.component.TextComponentProducer;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.fastasyncworldedit.core.util.StringMan;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.math.BlockVector2;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.command.argument.Arguments;
import com.fastasyncworldedit.core.history.changeset.SimpleChangeSetSummary;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.fastasyncworldedit.core.database.DBHandler;
import com.fastasyncworldedit.core.regions.RegionWrapper;
import com.fastasyncworldedit.core.FaweAPI;
import java.util.Objects;
import java.io.File;
import com.fastasyncworldedit.core.util.MainUtil;
import com.fastasyncworldedit.core.Fawe;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.extension.platform.Actor;
import com.fastasyncworldedit.core.history.RollbackOptimizedHistory;
import java.util.function.Supplier;
import com.sk89q.worldedit.util.Identifiable;
import com.sk89q.worldedit.internal.command.CommandUtil;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.fastasyncworldedit.core.configuration.Settings;
import org.enginehub.piston.annotation.param.Switch;
import com.sk89q.worldedit.command.util.annotation.Confirm;
import com.sk89q.worldedit.command.util.CommandPermissions;
import org.enginehub.piston.annotation.Command;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.command.util.annotation.Time;
import org.enginehub.piston.annotation.param.ArgFlag;
import java.util.UUID;
import com.sk89q.worldedit.command.util.annotation.AllowedRegion;
import com.sk89q.worldedit.regions.Region;
import com.fastasyncworldedit.core.database.RollbackDatabase;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class HistorySubCommands
{
    private final HistoryCommands parent;
    
    public HistorySubCommands(final HistoryCommands parent) {
        this.parent = parent;
    }
    
    @Command(name = "restore", aliases = { "rerun" }, desc = "Rerun edits - The time uses s, m, h, d, y.\n - Import from disk: /history import")
    @CommandPermissions({ "worldedit.history.restore" })
    @Confirm
    public synchronized void rerun(final Player player, final World world, final RollbackDatabase database, @AllowedRegion final Region[] allowedRegions, @ArgFlag(name = 'u', desc = "String user", def = { "me" }) final UUID other, @ArgFlag(name = 'r', def = { "0" }, desc = "radius") final int radius, @Time @ArgFlag(name = 't', desc = "Time e.g. 20s", def = { "0" }) final long timeDiff) throws WorldEditException {
        this.rollback(player, world, database, allowedRegions, other, radius, timeDiff, true);
    }
    
    @Command(name = "rollback", desc = "Undo a specific edit.  - The time uses s, m, h, d, y.")
    @CommandPermissions({ "worldedit.history.rollback" })
    @Confirm
    public synchronized void rollback(final Player player, final World world, final RollbackDatabase database, @AllowedRegion final Region[] allowedRegions, @ArgFlag(name = 'u', desc = "String user", def = { "" }) UUID other, @ArgFlag(name = 'r', def = { "0" }, desc = "radius") final int radius, @Time @ArgFlag(name = 't', desc = "Time e.g. 20s", def = { "0" }) final long timeDiff, @Switch(name = 'f', desc = "Restore instead of rollback") final boolean restore) throws WorldEditException {
        if (!Settings.settings().HISTORY.USE_DATABASE) {
            player.print(Caption.of("fawe.error.setting.disable", "history.use-database (Import with /history import )"));
            return;
        }
        CommandUtil.checkCommandArgument(radius > 0, "Radius must be >= 0");
        CommandUtil.checkCommandArgument(timeDiff > 0L, "Time must be >= 0");
        if (other == null) {
            other = player.getUniqueId();
        }
        if (!other.equals(player.getUniqueId())) {
            player.checkPermission("worldedit.history.undo.other");
        }
        if (other == Identifiable.EVERYONE) {
            other = null;
        }
        final Location origin = player.getLocation();
        BlockVector3 bot = origin.toBlockPoint().subtract(radius, radius, radius);
        BlockVector3 top = origin.toBlockPoint().add(radius, radius, radius);
        bot = bot.clampY(world.getMinY(), world.getMaxY());
        top = top.clampY(world.getMinY(), world.getMaxY());
        int count = 0;
        final UUID finalOther = other;
        final long minTime = System.currentTimeMillis() - timeDiff;
        for (Supplier<RollbackOptimizedHistory> supplier : database.getEdits(other, minTime, bot, top, !restore, restore)) {
            ++count;
            final RollbackOptimizedHistory edit = supplier.get();
            if (restore) {
                edit.redo(player, allowedRegions);
            }
            else {
                edit.undo(player, allowedRegions);
            }
            final String path = edit.getWorld().getName() + "/" + finalOther + "-" + edit.getIndex();
            player.print(Caption.of("fawe.worldedit.rollback.rollback.element", path));
        }
        player.print(Caption.of("fawe.worldedit.tool.tool.inspect.info.footer", count));
    }
    
    @Command(name = "import", desc = "Import history into the database - The time uses s, m, h, d, y.\n - Import from disk: /history import")
    @CommandPermissions({ "fawe.rollback.import" })
    @Confirm
    public synchronized void importdb(final Actor actor) throws WorldEditException {
        final File folder = MainUtil.getFile(Fawe.platform().getDirectory(), Settings.settings().PATHS.HISTORY);
        if (folder.exists()) {
            final File[] array = Objects.requireNonNull(folder.listFiles());
            for (int length = array.length, i = 0; i < length; ++i) {
                final File worldFolder = array[i];
                if (worldFolder != null && worldFolder.isDirectory()) {
                    final String worldName = worldFolder.getName();
                    final World world = FaweAPI.getWorld(worldName);
                    if (world != null) {
                        final File[] listFiles = worldFolder.listFiles();
                        for (int length2 = listFiles.length, j = 0; j < length2; ++j) {
                            final File userFolder = listFiles[j];
                            if (userFolder.isDirectory()) {
                                final String userUUID = userFolder.getName();
                                try {
                                    final UUID uuid = UUID.fromString(userUUID);
                                    final File[] listFiles2 = userFolder.listFiles();
                                    for (int length3 = listFiles2.length, k = 0; k < length3; ++k) {
                                        final File historyFile = listFiles2[k];
                                        final String name = historyFile.getName();
                                        if (name.endsWith(".bd")) {
                                            final RollbackOptimizedHistory rollback = new RollbackOptimizedHistory(world, uuid, Integer.parseInt(name.substring(0, name.length() - 3)));
                                            final SimpleChangeSetSummary summary = rollback.summarize(RegionWrapper.GLOBAL(), false);
                                            if (summary != null) {
                                                rollback.setDimensions(BlockVector3.at(summary.minX, world.getMinY(), summary.minZ), BlockVector3.at(summary.maxX, world.getMaxY(), summary.maxZ));
                                                rollback.setTime(historyFile.lastModified());
                                                final RollbackDatabase db = DBHandler.IMP.getDatabase(world);
                                                db.logEdit(rollback);
                                                actor.print(TextComponent.of("Logging: " + historyFile));
                                            }
                                        }
                                    }
                                }
                                catch (final IllegalArgumentException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                }
            }
            actor.print(TextComponent.of("Done import!"));
        }
    }
    
    @Command(name = "info", aliases = { "summary", "summarize" }, desc = "Summarize an edit")
    @CommandPermissions({ "worldedit.history.info" })
    public synchronized void summary(final Player player, final RollbackDatabase database, final Arguments arguments, @Arg(desc = "Player uuid/name") final UUID other, @Arg(desc = "edit index") final Integer index) throws WorldEditException, ExecutionException, InterruptedException {
        final RollbackOptimizedHistory edit = database.getEdit(other, index).get();
        if (edit == null) {
            player.print(Caption.of("fawe.worldedit.schematic.schematic.none", new Object[0]));
            return;
        }
        final Location origin = player.getLocation();
        final String name = Fawe.platform().getName(edit.getUUID());
        final String cmd = edit.getCommand();
        final BlockVector3 pos1 = edit.getMinimumPoint();
        final BlockVector3 pos2 = edit.getMaximumPoint();
        final double distanceX = Math.min(Math.abs(pos1.getX() - origin.getX()), Math.abs(pos2.getX() - origin.getX()));
        final double distanceZ = Math.min(Math.abs(pos1.getZ() - origin.getZ()), Math.abs(pos2.getZ() - origin.getZ()));
        final int distance = (int)Math.sqrt(distanceX * distanceX + distanceZ * distanceZ);
        final BlockVector2 dirVec = BlockVector2.at(edit.getOriginX() - origin.getX(), edit.getOriginZ() - origin.getZ());
        final Direction direction = Direction.findClosest(dirVec.toVector3(), Direction.Flag.ALL);
        final long seconds = (System.currentTimeMillis() - edit.getBDFile().lastModified()) / 1000L;
        final String timeStr = MainUtil.secToTime(seconds);
        final int size = edit.size();
        final boolean biomes = edit.getBioFile().exists();
        final boolean createdEnts = edit.getEnttFile().exists();
        final boolean removedEnts = edit.getEntfFile().exists();
        final boolean createdTiles = edit.getNbttFile().exists();
        final boolean removedTiles = edit.getNbtfFile().exists();
        final TranslatableComponent header = Caption.of("fawe.worldedit.history.find.element", name, timeStr, distance, direction.name(), cmd);
        final String sizeStr = StringMan.humanReadableByteCountBin(edit.getSizeOnDisk());
        String extra = "";
        if (biomes) {
            extra += "biomes, ";
        }
        if (createdEnts) {
            extra += "+entity, ";
        }
        if (removedEnts) {
            extra += "-entity, ";
        }
        if (createdTiles) {
            extra += "+tile, ";
        }
        if (removedTiles) {
            extra += "-tile, ";
        }
        final TranslatableComponent body = Caption.of("fawe.worldedit.history.find.element.more", size, edit.getMinimumPoint(), edit.getMaximumPoint(), extra.trim(), sizeStr);
        final Component distr = TextComponent.of("/history distr").clickEvent(ClickEvent.suggestCommand("//history distr " + other + " " + index));
        final TextComponentProducer content = new TextComponentProducer().append(header).newline().append(body).newline().append(distr);
        player.print(content.create());
    }
    
    private PaginationBox list(final RollbackDatabase database, final String pageCommand, final List<Supplier<? extends ChangeSet>> histories, final BlockVector3 origin) {
        return PaginationBox.fromStrings("Edits:", pageCommand, histories, (com.google.common.base.Function<Supplier<? extends ChangeSet>, Component>)new Function<Supplier<? extends ChangeSet>, Component>() {
            @Nonnull
            public Component apply(@Nullable final Supplier<? extends ChangeSet> input) {
                final ChangeSet edit = (ChangeSet)input.get();
                if (edit instanceof final RollbackOptimizedHistory rollback) {
                    final UUID uuid = rollback.getUUID();
                    final int index = rollback.getIndex();
                    final String name = Fawe.platform().getName(rollback.getUUID());
                    final String cmd = rollback.getCommand();
                    final BlockVector3 pos1 = rollback.getMinimumPoint();
                    final BlockVector3 pos2 = rollback.getMaximumPoint();
                    final double distanceX = Math.min(Math.abs(pos1.getX() - origin.getX()), Math.abs(pos2.getX() - origin.getX()));
                    final double distanceZ = Math.min(Math.abs(pos1.getZ() - origin.getZ()), Math.abs(pos2.getZ() - origin.getZ()));
                    final int distance = (int)Math.sqrt(distanceX * distanceX + distanceZ * distanceZ);
                    final BlockVector2 dirVec = BlockVector2.at(rollback.getOriginX() - origin.getX(), rollback.getOriginZ() - origin.getZ());
                    final Direction direction = Direction.findClosest(dirVec.toVector3(), Direction.Flag.ALL);
                    final long seconds = (System.currentTimeMillis() - rollback.getBDFile().lastModified()) / 1000L;
                    final String timeStr = MainUtil.secToTime(seconds);
                    final int size = edit.size();
                    TranslatableComponent elem = Caption.of("fawe.worldedit.history.find.element", name, timeStr, distance, direction.name(), cmd);
                    final String infoCmd = "//history summary " + uuid + " " + index;
                    final TranslatableComponent hover = Caption.of("fawe.worldedit.history.find.hover", size);
                    elem = (TranslatableComponent)elem.hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, hover));
                    elem = (TranslatableComponent)elem.clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, infoCmd));
                    return elem;
                }
                return TextComponent.empty();
            }
        });
    }
    
    @Command(name = "find", aliases = { "inspect", "search", "near" }, desc = "Find nearby edits")
    @CommandPermissions({ "worldedit.history.find" })
    public synchronized void find(final Player player, final World world, final RollbackDatabase database, final Arguments arguments, @ArgFlag(name = 'u', def = { "" }, desc = "String user") UUID other, @ArgFlag(name = 'r', def = { "0" }, desc = "radius") final Integer radius, @Time @ArgFlag(name = 't', desc = "Time e.g. 20s", def = { "0" }) final Long timeDiff, @ArgFlag(name = 'p', desc = "Page to view.", def = { "" }) Integer page) throws WorldEditException {
        if (!Settings.settings().HISTORY.USE_DATABASE) {
            player.print(Caption.of("fawe.error.setting.disable", "history.use-database (Import with //history import )"));
            return;
        }
        if (other == null && radius == 0 && timeDiff == 0L) {
            throw new InsufficientArgumentsException(Caption.of("fawe.error.invalid-user", new Object[0]));
        }
        CommandUtil.checkCommandArgument(radius > 0, Caption.of("fawe.error.radius-too-small", new Object[0]));
        CommandUtil.checkCommandArgument(timeDiff > 0L, Caption.of("fawe.error.time-too-less", new Object[0]));
        final Location origin = player.getLocation();
        final String pageCommand = "/" + arguments.get().replaceAll("-p [0-9]+", "").trim();
        final Reference<List<Supplier<? extends ChangeSet>>> cached = player.getMeta(pageCommand);
        List<Supplier<? extends ChangeSet>> history = (cached == null) ? null : cached.get();
        if (page == null || history == null) {
            if (other == null) {
                other = player.getUniqueId();
            }
            if (!other.equals(player.getUniqueId())) {
                player.checkPermission("worldedit.history.undo.other");
            }
            if (other == Identifiable.EVERYONE) {
                other = null;
            }
            BlockVector3 bot = origin.toBlockPoint().subtract((int)radius, radius, radius);
            BlockVector3 top = origin.toBlockPoint().add((int)radius, radius, radius);
            bot = bot.clampY(world.getMinY(), world.getMaxY());
            top = top.clampY(world.getMinY(), world.getMaxY());
            final long minTime = System.currentTimeMillis() - timeDiff;
            final Iterable<Supplier<RollbackOptimizedHistory>> edits = database.getEdits(other, minTime, bot, top, false, false);
            history = Lists.newArrayList((Iterable)edits);
            player.setMeta(pageCommand, new SoftReference(history));
            page = 1;
        }
        final PaginationBox box = this.list(database, pageCommand, history, origin.toBlockPoint());
        player.print(box.create(page));
    }
    
    @Command(name = "distr", aliases = { "distribution" }, desc = "View block distribution for an edit")
    @CommandPermissions({ "worldedit.history.distr" })
    public void distr(final Player player, final LocalSession session, final RollbackDatabase database, final Arguments arguments, @Arg(desc = "Player uuid/name") final UUID other, @Arg(desc = "edit index") final Integer index, @ArgFlag(name = 'p', desc = "Page to view.", def = { "" }) Integer page) throws ExecutionException, InterruptedException {
        final String pageCommand = "/" + arguments.get().replaceAll("-p [0-9]+", "").trim();
        final Reference<PaginationBox> cached = player.getMeta(pageCommand);
        PaginationBox pages = (cached == null) ? null : cached.get();
        if (page == null || pages == null) {
            final RollbackOptimizedHistory edit = database.getEdit(other, index).get();
            final SimpleChangeSetSummary summary = edit.summarize(RegionWrapper.GLOBAL(), false);
            if (summary != null) {
                final List<Countable<BlockState>> distr = summary.getBlockDistributionWithData();
                final SelectionCommands.BlockDistributionResult distrPages = new SelectionCommands.BlockDistributionResult(distr, true, pageCommand);
                pages = new PaginationBox.MergedPaginationBox("Block Distribution", pageCommand, new PaginationBox[] { pages, distrPages });
                player.setMeta(pageCommand, new SoftReference(pages));
            }
            page = 1;
        }
        if (pages == null) {
            player.print(Caption.of("fawe.worldedit.history.distr.summary_null", new Object[0]));
        }
        else {
            player.print(pages.create(page));
        }
    }
    
    @Command(name = "list", desc = "List your history")
    @CommandPermissions({ "worldedit.history.list" })
    public void list(final Player player, final LocalSession session, final RollbackDatabase database, final Arguments arguments, @Arg(desc = "Player uuid/name") final UUID other, @ArgFlag(name = 'p', desc = "Page to view.", def = { "" }) Integer page) {
        final int index = session.getHistoryIndex();
        final List<Supplier<? extends ChangeSet>> history = Lists.transform((List)session.getHistory(), input -> () -> input);
        final Location origin = player.getLocation();
        final String pageCommand = "/" + arguments.get().replaceAll("-p [0-9]+", "").trim();
        final Reference<PaginationBox> cached = player.getMeta(pageCommand);
        PaginationBox pages = (cached == null) ? null : cached.get();
        if (page == null || pages == null) {
            pages = this.list(database, pageCommand, history, origin.toBlockPoint());
            page = 1;
        }
        player.print(pages.create(page));
    }
    
    @Command(name = "clear", desc = "Clear your history")
    @CommandPermissions({ "worldedit.history.clear" })
    public void clearHistory(final Actor actor, final LocalSession session) {
        this.parent.clearHistory(actor, session);
    }
}
