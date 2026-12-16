// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.util.formatting.component.InvalidComponentException;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.google.common.base.Strings;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.component.PaginationBox;
import com.sk89q.worldedit.util.formatting.component.TextComponentProducer;
import java.util.Optional;
import com.sk89q.worldedit.regions.selector.RegionSelectorType;
import com.sk89q.worldedit.util.formatting.component.SubtleFormat;
import com.sk89q.worldedit.util.formatting.component.CommandListBox;
import com.fastasyncworldedit.core.regions.selector.FuzzyRegionSelector;
import com.fastasyncworldedit.core.function.mask.IdMask;
import com.fastasyncworldedit.core.regions.selector.PolyhedralRegionSelector;
import com.sk89q.worldedit.regions.selector.ConvexPolyhedralRegionSelector;
import com.sk89q.worldedit.regions.selector.CylinderRegionSelector;
import com.sk89q.worldedit.regions.selector.SphereRegionSelector;
import com.sk89q.worldedit.regions.selector.EllipsoidRegionSelector;
import com.sk89q.worldedit.regions.selector.Polygonal2DRegionSelector;
import com.sk89q.worldedit.command.argument.SelectorChoice;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.util.Countable;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.visitor.RegionVisitor;
import com.sk89q.worldedit.function.block.BlockDistributionCounter;
import org.enginehub.piston.annotation.param.ArgFlag;
import com.fastasyncworldedit.core.util.MaskTraverser;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.EditSession;
import java.net.URI;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import java.io.File;
import com.fastasyncworldedit.core.extent.clipboard.URIClipboardHolder;
import com.sk89q.worldedit.session.ClipboardHolder;
import java.util.stream.Stream;
import java.util.Iterator;
import com.sk89q.worldedit.regions.RegionOperationException;
import com.sk89q.worldedit.internal.annotation.MultiDirection;
import java.util.List;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.command.tool.SelectionWand;
import com.sk89q.worldedit.command.tool.Tool;
import com.sk89q.worldedit.command.tool.NavigationWand;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.world.item.ItemTypes;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.regions.RegionSelector;
import com.sk89q.worldedit.regions.selector.CuboidRegionSelector;
import com.sk89q.worldedit.regions.selector.ExtendingCuboidRegionSelector;
import org.enginehub.piston.exception.StopExecutionException;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.world.storage.ChunkStore;
import org.enginehub.piston.annotation.param.Switch;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.command.util.CommandPermissions;
import com.sk89q.worldedit.command.util.Logging;
import org.enginehub.piston.annotation.Command;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.regions.selector.limit.SelectorLimits;
import com.sk89q.worldedit.extension.platform.permission.ActorSelectorLimits;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.extension.platform.Locatable;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.util.Location;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class SelectionCommands
{
    private final WorldEdit we;
    
    public SelectionCommands(final WorldEdit we) {
        this.we = we;
    }
    
    @Command(name = "/pos1", aliases = { "/1" }, desc = "Set position 1")
    @Logging(Logging.LogMode.POSITION)
    @CommandPermissions({ "worldedit.selection.pos" })
    public void pos1(final Actor actor, final World world, final LocalSession session, @Arg(desc = "Coordinates to set position 1 to", def = { "" }) final BlockVector3 coordinates) throws WorldEditException {
        Location pos;
        if (coordinates != null) {
            pos = new Location(world, coordinates.toVector3().clampY(world.getMinY(), world.getMaxY()));
        }
        else {
            if (!(actor instanceof Locatable)) {
                actor.print(Caption.of("worldedit.pos.console-require-coords", new Object[0]));
                return;
            }
            pos = ((Locatable)actor).getBlockLocation().clampY(world.getMinY(), world.getMaxY());
        }
        if (!session.getRegionSelector(world).selectPrimary(pos.toVector().toBlockPoint(), ActorSelectorLimits.forActor(actor))) {
            actor.print(Caption.of("worldedit.pos.already-set", new Object[0]));
            return;
        }
        session.getRegionSelector(world).explainPrimarySelection(actor, session, pos.toVector().toBlockPoint());
    }
    
    @Command(name = "/pos2", aliases = { "/2" }, desc = "Set position 2")
    @Logging(Logging.LogMode.POSITION)
    @CommandPermissions({ "worldedit.selection.pos" })
    public void pos2(final Actor actor, final World world, final LocalSession session, @Arg(desc = "Coordinates to set position 2 to", def = { "" }) final BlockVector3 coordinates) throws WorldEditException {
        Location pos;
        if (coordinates != null) {
            pos = new Location(world, coordinates.toVector3().clampY(world.getMinY(), world.getMaxY()));
        }
        else {
            if (!(actor instanceof Locatable)) {
                actor.print(Caption.of("worldedit.pos.console-require-coords", new Object[0]));
                return;
            }
            pos = ((Locatable)actor).getBlockLocation().clampY(world.getMinY(), world.getMaxY());
        }
        if (!session.getRegionSelector(world).selectSecondary(pos.toVector().toBlockPoint(), ActorSelectorLimits.forActor(actor))) {
            actor.print(Caption.of("worldedit.pos.already-set", new Object[0]));
            return;
        }
        session.getRegionSelector(world).explainSecondarySelection(actor, session, pos.toVector().toBlockPoint());
    }
    
    @Command(name = "/hpos1", desc = "Set position 1 to targeted block")
    @CommandPermissions({ "worldedit.selection.hpos" })
    public void hpos1(final Player player, final LocalSession session) throws WorldEditException {
        final Location pos = player.getBlockTrace(300);
        if (pos != null) {
            if (!session.getRegionSelector(player.getWorld()).selectPrimary(pos.toVector().toBlockPoint(), ActorSelectorLimits.forActor(player))) {
                player.print(Caption.of("worldedit.hpos.already-set", new Object[0]));
                return;
            }
            session.getRegionSelector(player.getWorld()).explainPrimarySelection(player, session, pos.toBlockPoint());
        }
        else {
            player.print(Caption.of("worldedit.hpos.no-block", new Object[0]));
        }
    }
    
    @Command(name = "/hpos2", desc = "Set position 2 to targeted block")
    @CommandPermissions({ "worldedit.selection.hpos" })
    public void hpos2(final Player player, final LocalSession session) throws WorldEditException {
        final Location pos = player.getBlockTrace(300);
        if (pos != null) {
            if (!session.getRegionSelector(player.getWorld()).selectSecondary(pos.toVector().toBlockPoint(), ActorSelectorLimits.forActor(player))) {
                player.print(Caption.of("worldedit.hpos.already-set", new Object[0]));
                return;
            }
            session.getRegionSelector(player.getWorld()).explainSecondarySelection(player, session, pos.toBlockPoint());
        }
        else {
            player.print(Caption.of("worldedit.hpos.no-block", new Object[0]));
        }
    }
    
    @Command(name = "/chunk", desc = "Set the selection to your current chunk.", descFooter = """
                                                                                              This command selects 256-block-tall areas,
                                                                                              which can be specified by the y-coordinate.
                                                                                              E.g. -c x,1,z will select from y=256 to y=511.""")
    @Logging(Logging.LogMode.POSITION)
    @CommandPermissions({ "worldedit.selection.chunk" })
    public void chunk(final Actor actor, final World world, final LocalSession session, @Arg(desc = "The chunk to select", def = { "" }) final BlockVector3 coordinates, @Switch(name = 's', desc = "Expand your selection to encompass all chunks that are part of it") final boolean expandSelection, @Switch(name = 'c', desc = "Use chunk coordinates instead of block coordinates") final boolean useChunkCoordinates) throws WorldEditException {
        BlockVector3 min;
        BlockVector3 max;
        if (expandSelection) {
            final Region region = session.getSelection(world);
            final int minChunkY = world.getMinY() >> 8;
            final int maxChunkY = world.getMaxY() >> 8;
            final BlockVector3 minChunk = ChunkStore.toChunk3d(region.getMinimumPoint()).clampY(minChunkY, maxChunkY);
            final BlockVector3 maxChunk = ChunkStore.toChunk3d(region.getMaximumPoint()).clampY(minChunkY, maxChunkY);
            min = minChunk.shl(4, 8, 4);
            max = maxChunk.shl(4, 8, 4).add(15, 255, 15);
            actor.print(Caption.of("worldedit.chunk.selected-multiple", TextComponent.of(minChunk.getBlockX()), TextComponent.of(minChunk.getBlockY()), TextComponent.of(minChunk.getBlockZ()), TextComponent.of(maxChunk.getBlockX()), TextComponent.of(maxChunk.getBlockY()), TextComponent.of(maxChunk.getBlockZ())));
        }
        else {
            BlockVector3 minChunk2;
            if (coordinates != null) {
                minChunk2 = (useChunkCoordinates ? coordinates : ChunkStore.toChunk3d(coordinates));
            }
            else {
                if (!(actor instanceof Locatable)) {
                    throw new StopExecutionException(TextComponent.of("A player or coordinates are required."));
                }
                minChunk2 = ChunkStore.toChunk3d(((Locatable)actor).getBlockLocation().toVector().toBlockPoint());
            }
            min = minChunk2.shl(4, 8, 4);
            max = min.add(15, 255, 15);
            actor.print(Caption.of("worldedit.chunk.selected", TextComponent.of(minChunk2.getBlockX()), TextComponent.of(minChunk2.getBlockY()), TextComponent.of(minChunk2.getBlockZ())));
        }
        CuboidRegionSelector selector;
        if (session.getRegionSelector(world) instanceof ExtendingCuboidRegionSelector) {
            selector = new ExtendingCuboidRegionSelector(world);
        }
        else {
            selector = new CuboidRegionSelector(world);
        }
        selector.selectPrimary(min, ActorSelectorLimits.forActor(actor));
        selector.selectSecondary(max, ActorSelectorLimits.forActor(actor));
        session.setRegionSelector(world, selector);
        session.dispatchCUISelection(actor);
    }
    
    @Command(name = "/wand", desc = "Get the wand object")
    @CommandPermissions({ "worldedit.wand" })
    public void wand(final Player player, final LocalSession session, @Switch(name = 'n', desc = "Get a navigation wand") final boolean navWand) throws WorldEditException {
        session.loadDefaults(player, true);
        String wandId = navWand ? session.getNavWandItem() : session.getWandItem();
        if (wandId == null) {
            wandId = (navWand ? this.we.getConfiguration().navigationWand : this.we.getConfiguration().wandItem);
        }
        final ItemType itemType = ItemTypes.parse(wandId);
        if (itemType == null) {
            player.print(Caption.of("worldedit.wand.invalid", new Object[0]));
            return;
        }
        player.giveItem(new BaseItemStack(itemType, 1));
        if (navWand) {
            session.setTool(itemType, NavigationWand.INSTANCE);
            player.print(Caption.of("worldedit.wand.navwand.info", new Object[0]));
        }
        else {
            session.setTool(itemType, SelectionWand.INSTANCE);
            player.print(Caption.of("worldedit.wand.selwand.info", new Object[0]));
        }
    }
    
    @Command(name = "toggleeditwand", aliases = { "/toggleeditwand" }, desc = "Remind the user that the wand is now a tool and can be unbound with /tool none.")
    @CommandPermissions({ "worldedit.wand.toggle" })
    public void toggleWand(final Player player) {
        player.print(Caption.of("worldedit.wand.selwand.now.tool", TextComponent.of("/tool none").clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, "/tool none")), TextComponent.of("/tool selwand").clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, "/tool selwand")), TextComponent.of("//wand").clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, "//wand"))));
    }
    
    @Command(name = "/contract", desc = "Contract the selection area")
    @Logging(Logging.LogMode.REGION)
    @CommandPermissions({ "worldedit.selection.contract" })
    public void contract(final Actor actor, final World world, final LocalSession session, @Arg(desc = "Amount to contract the selection by") final int amount, @Arg(desc = "Amount to contract the selection by in the other direction", def = { "0" }) final int reverseAmount, @MultiDirection @Arg(desc = "Direction to contract", def = { "me" }) final List<BlockVector3> direction) throws WorldEditException {
        try {
            final Region region = session.getSelection(world);
            final long oldSize = region.getVolume();
            if (reverseAmount == 0) {
                for (final BlockVector3 dir : direction) {
                    region.contract(dir.multiply(amount));
                }
            }
            else {
                for (final BlockVector3 dir : direction) {
                    region.contract(dir.multiply(amount), dir.multiply(-reverseAmount));
                }
            }
            session.getRegionSelector(world).learnChanges();
            final long newSize = region.getVolume();
            session.getRegionSelector(world).explainRegionAdjust(actor, session);
            actor.print(Caption.of("worldedit.contract.contracted", TextComponent.of(oldSize - newSize)));
        }
        catch (final RegionOperationException e) {
            actor.printError(TextComponent.of(e.getMessage()));
        }
    }
    
    @Command(name = "/shift", desc = "Shift the selection area")
    @Logging(Logging.LogMode.REGION)
    @CommandPermissions({ "worldedit.selection.shift" })
    public void shift(final Actor actor, final World world, final LocalSession session, @Arg(desc = "Amount to shift the selection by") final int amount, @MultiDirection @Arg(desc = "Direction to contract", def = { "me" }) final List<BlockVector3> direction) throws WorldEditException {
        try {
            final Region region = session.getSelection(world);
            for (final BlockVector3 dir : direction) {
                region.shift(dir.multiply(amount));
            }
            session.getRegionSelector(world).learnChanges();
            session.getRegionSelector(world).explainRegionAdjust(actor, session);
            actor.print(Caption.of("worldedit.shift.shifted", new Object[0]));
        }
        catch (final RegionOperationException e) {
            actor.printError(TextComponent.of(e.getMessage()));
        }
    }
    
    @Command(name = "/outset", desc = "Outset the selection area")
    @Logging(Logging.LogMode.REGION)
    @CommandPermissions({ "worldedit.selection.outset" })
    public void outset(final Actor actor, final World world, final LocalSession session, @Arg(desc = "Amount to expand the selection by in all directions") final int amount, @Switch(name = 'h', desc = "Only expand horizontally") final boolean onlyHorizontal, @Switch(name = 'v', desc = "Only expand vertically") final boolean onlyVertical) throws WorldEditException {
        final Region region = session.getSelection(world);
        region.expand(this.getChangesForEachDir(amount, onlyHorizontal, onlyVertical));
        session.getRegionSelector(world).learnChanges();
        session.getRegionSelector(world).explainRegionAdjust(actor, session);
        actor.print(Caption.of("worldedit.outset.outset", new Object[0]));
    }
    
    @Command(name = "/inset", desc = "Inset the selection area")
    @Logging(Logging.LogMode.REGION)
    @CommandPermissions({ "worldedit.selection.inset" })
    public void inset(final Actor actor, final World world, final LocalSession session, @Arg(desc = "Amount to contract the selection by in all directions") final int amount, @Switch(name = 'h', desc = "Only contract horizontally") final boolean onlyHorizontal, @Switch(name = 'v', desc = "Only contract vertically") final boolean onlyVertical) throws WorldEditException {
        final Region region = session.getSelection(world);
        region.contract(this.getChangesForEachDir(amount, onlyHorizontal, onlyVertical));
        session.getRegionSelector(world).learnChanges();
        session.getRegionSelector(world).explainRegionAdjust(actor, session);
        actor.print(Caption.of("worldedit.inset.inset", new Object[0]));
    }
    
    private BlockVector3[] getChangesForEachDir(final int amount, final boolean onlyHorizontal, final boolean onlyVertical) {
        final Stream.Builder<BlockVector3> changes = Stream.builder();
        if (!onlyHorizontal) {
            changes.add(BlockVector3.UNIT_Y);
            changes.add(BlockVector3.UNIT_MINUS_Y);
        }
        if (!onlyVertical) {
            changes.add(BlockVector3.UNIT_X);
            changes.add(BlockVector3.UNIT_MINUS_X);
            changes.add(BlockVector3.UNIT_Z);
            changes.add(BlockVector3.UNIT_MINUS_Z);
        }
        return changes.build().map(v -> v.multiply(amount)).toArray(BlockVector3[]::new);
    }
    
    @Command(name = "/size", desc = "Get information about the selection")
    @CommandPermissions({ "worldedit.selection.size" })
    public void size(final Actor actor, final World world, final LocalSession session, @Switch(name = 'c', desc = "Get clipboard info instead") final boolean clipboardInfo) throws WorldEditException {
        if (clipboardInfo) {
            final ClipboardHolder root = session.getClipboard();
            int index = 0;
            for (ClipboardHolder holder : root.getHolders()) {
                final Clipboard clipboard = holder.getClipboard();
                String name;
                if (holder instanceof final URIClipboardHolder uriClipboardHolder) {
                    final URI uri = uriClipboardHolder.getUri();
                    if (uri.toString().startsWith("file:/")) {
                        name = new File(uri.getPath()).getName();
                    }
                    else {
                        name = uri.getFragment();
                    }
                }
                else {
                    name = Integer.toString(index);
                }
                final Region region = clipboard.getRegion();
                final BlockVector3 size = region.getMaximumPoint().subtract(region.getMinimumPoint()).add(1, 1, 1);
                final BlockVector3 origin = clipboard.getOrigin();
                final String sizeStr = size.getBlockX() + "*" + size.getBlockY() + "*" + size.getBlockZ();
                final String originStr = origin.getBlockX() + "," + origin.getBlockY() + "," + origin.getBlockZ();
                final long numBlocks = size.getBlockX() * (long)size.getBlockY() * size.getBlockZ();
                actor.print(Caption.of("worldedit.size.offset", TextComponent.of(name), TextComponent.of(sizeStr), TextComponent.of(originStr), TextComponent.of(numBlocks)));
                ++index;
            }
            return;
        }
        final Region region = session.getSelection(world);
        actor.print(Caption.of("worldedit.size.type", TextComponent.of(session.getRegionSelector(world).getTypeName())));
        for (final Component line : session.getRegionSelector(world).getSelectionInfoLines()) {
            actor.printInfo(line);
        }
        final BlockVector3 size2 = region.getMaximumPoint().subtract(region.getMinimumPoint()).add(1, 1, 1);
        actor.print(Caption.of("worldedit.size.size", TextComponent.of(size2.toString())));
        actor.print(Caption.of("worldedit.size.distance", TextComponent.of(region.getMaximumPoint().distance(region.getMinimumPoint()))));
        actor.print(Caption.of("worldedit.size.blocks", TextComponent.of(region.getVolume())));
    }
    
    @Command(name = "/count", desc = "Counts the number of blocks matching a mask")
    @CommandPermissions({ "worldedit.analysis.count" })
    public int count(final Actor actor, final World world, final LocalSession session, final EditSession editSession, @Arg(desc = "The mask of blocks to match") final Mask mask) throws WorldEditException {
        new MaskTraverser(mask).setNewExtent(editSession);
        final int count = editSession.countBlocks(session.getSelection(world), mask);
        actor.print(Caption.of("worldedit.count.counted", TextComponent.of(count)));
        return count;
    }
    
    @Command(name = "/distr", desc = "Get the distribution of blocks in the selection")
    @CommandPermissions({ "worldedit.analysis.distr" })
    public void distr(final Actor actor, final World world, final LocalSession session, final EditSession editSession, @Switch(name = 'c', desc = "Get the distribution of the clipboard instead") final boolean clipboardDistr, @Switch(name = 'd', desc = "Separate blocks by state") final boolean separateStates, @ArgFlag(name = 'p', desc = "Gets page from a previous distribution.") Integer page) throws WorldEditException {
        List<Countable<BlockState>> distribution;
        if (page == null) {
            if (clipboardDistr) {
                final Clipboard clipboard = session.getClipboard().getClipboard();
                final BlockDistributionCounter count = new BlockDistributionCounter(clipboard, separateStates);
                final RegionVisitor visitor = new RegionVisitor(clipboard.getRegion(), count, editSession);
                Operations.completeBlindly(visitor);
                distribution = count.getDistribution();
            }
            else {
                distribution = editSession.getBlockDistribution(session.getSelection(world), separateStates);
            }
            session.setLastDistribution(distribution);
            page = 1;
        }
        else {
            distribution = session.getLastDistribution();
            if (distribution == null) {
                actor.print(Caption.of("worldedit.distr.no-previous", new Object[0]));
                return;
            }
        }
        if (distribution.isEmpty()) {
            actor.print(Caption.of("worldedit.distr.no-blocks", new Object[0]));
            return;
        }
        final BlockDistributionResult res = new BlockDistributionResult(distribution, separateStates);
        if (!actor.isPlayer()) {
            res.formatForConsole();
        }
        actor.print(res.create(page));
    }
    
    @Command(name = "/sel", aliases = { ";", "/desel", "/deselect" }, desc = "Choose a region selector")
    @CommandPermissions({ "worldedit.analysis.sel" })
    public void select(final Actor actor, final World world, final LocalSession session, @Arg(desc = "Selector to switch to", def = { "" }) final SelectorChoice selector, @Switch(name = 'd', desc = "Set default selector") final boolean setDefaultSelector) throws WorldEditException {
        if (selector == null) {
            session.getRegionSelector(world).clear();
            session.dispatchCUISelection(actor);
            actor.print(Caption.of("worldedit.select.cleared", new Object[0]));
            return;
        }
        final RegionSelector oldSelector = session.getRegionSelector(world);
        RegionSelector newSelector = null;
        switch (selector) {
            case CUBOID: {
                newSelector = new CuboidRegionSelector(oldSelector);
                actor.print(Caption.of("worldedit.select.cuboid.message", new Object[0]));
                break;
            }
            case EXTEND: {
                newSelector = new ExtendingCuboidRegionSelector(oldSelector);
                actor.print(Caption.of("worldedit.select.extend.message", new Object[0]));
                break;
            }
            case POLY: {
                newSelector = new Polygonal2DRegionSelector(oldSelector);
                actor.print(Caption.of("worldedit.select.poly.message", new Object[0]));
                final Optional<Integer> limit = ActorSelectorLimits.forActor(actor).getPolygonVertexLimit();
                limit.ifPresent(integer -> actor.print(Caption.of("worldedit.select.poly.limit-message", TextComponent.of(integer))));
                break;
            }
            case ELLIPSOID: {
                newSelector = new EllipsoidRegionSelector(oldSelector);
                actor.print(Caption.of("worldedit.select.ellipsoid.message", new Object[0]));
                break;
            }
            case SPHERE: {
                newSelector = new SphereRegionSelector(oldSelector);
                actor.print(Caption.of("worldedit.select.sphere.message", new Object[0]));
                break;
            }
            case CYL: {
                newSelector = new CylinderRegionSelector(oldSelector);
                actor.print(Caption.of("worldedit.select.cyl.message", new Object[0]));
                break;
            }
            case CONVEX:
            case HULL:
            case POLYHEDRON: {
                newSelector = new ConvexPolyhedralRegionSelector(oldSelector);
                actor.print(Caption.of("worldedit.select.convex.message", new Object[0]));
                final Optional<Integer> limit = ActorSelectorLimits.forActor(actor).getPolyhedronVertexLimit();
                limit.ifPresent(integer -> actor.print(Caption.of("worldedit.select.convex.limit-message", TextComponent.of(integer))));
                break;
            }
            case POLYHEDRAL: {
                newSelector = new PolyhedralRegionSelector(world);
                actor.print(Caption.of("fawe.selection.sel.convex.polyhedral", new Object[0]));
                final Optional<Integer> limit = ActorSelectorLimits.forActor(actor).getPolyhedronVertexLimit();
                limit.ifPresent(integer -> actor.print(Caption.of("fawe.selection.sel.max", integer)));
                actor.print(Caption.of("fawe.selection.sel.list", new Object[0]));
                break;
            }
            case FUZZY:
            case MAGIC: {
                final Mask maskOpt = new IdMask(world);
                newSelector = new FuzzyRegionSelector(actor, world, maskOpt);
                actor.print(Caption.of("fawe.selection.sel.fuzzy", new Object[0]));
                actor.print(Caption.of("fawe.selection.sel.list", new Object[0]));
                break;
            }
            default: {
                final CommandListBox box = new CommandListBox("Selection modes", null, (String)null);
                box.setHidingHelp(true);
                final TextComponentProducer contents = box.getContents();
                contents.append(SubtleFormat.wrap("Select one of the modes below:")).newline();
                box.appendCommand("cuboid", Caption.of("worldedit.select.cuboid.description", new Object[0]), "//sel cuboid");
                box.appendCommand("extend", Caption.of("worldedit.select.extend.description", new Object[0]), "//sel extend");
                box.appendCommand("poly", Caption.of("worldedit.select.poly.description", new Object[0]), "//sel poly");
                box.appendCommand("ellipsoid", Caption.of("worldedit.select.ellipsoid.description", new Object[0]), "//sel ellipsoid");
                box.appendCommand("sphere", Caption.of("worldedit.select.sphere.description", new Object[0]), "//sel sphere");
                box.appendCommand("cyl", Caption.of("worldedit.select.cyl.description", new Object[0]), "//sel cyl");
                box.appendCommand("convex", Caption.of("worldedit.select.convex.description", new Object[0]), "//sel convex");
                box.appendCommand("polyhedral", Caption.of("fawe.selection.sel.polyhedral", new Object[0]), "//sel polyhedral");
                box.appendCommand("fuzzy[=<mask>]", Caption.of("fawe.selection.sel.fuzzy-instruction", new Object[0]), "//sel fuzzy[=<mask>]");
                box.setComponentsPerPage(box.getComponentsSize());
                actor.print(box.create(1));
                return;
            }
        }
        if (setDefaultSelector) {
            RegionSelectorType found = null;
            for (final RegionSelectorType type : RegionSelectorType.values()) {
                if (type.getSelectorClass() == newSelector.getClass()) {
                    found = type;
                    break;
                }
            }
            if (found == null) {
                throw new RuntimeException("Something unexpected happened. Please report this.");
            }
            session.setDefaultRegionSelector(found);
            actor.print(Caption.of("worldedit.select.default-set", TextComponent.of(found.name())));
        }
        session.setRegionSelector(world, newSelector);
        session.dispatchCUISelection(actor);
    }
    
    public static class BlockDistributionResult extends PaginationBox
    {
        private final List<Countable<BlockState>> distribution;
        private final int totalBlocks;
        private final boolean separateStates;
        private final int maxDigits;
        private boolean consoleFormat;
        
        public BlockDistributionResult(final List<Countable<BlockState>> distribution, final boolean separateStates) {
            this(distribution, separateStates, "//distr -p %page%" + (separateStates ? " -d" : ""));
        }
        
        public BlockDistributionResult(final List<Countable<BlockState>> distribution, final boolean separateStates, final String pageCommand) {
            super("Block Distribution", pageCommand);
            this.consoleFormat = false;
            this.distribution = distribution;
            this.totalBlocks = distribution.stream().mapToInt(Countable::getAmount).sum();
            this.separateStates = separateStates;
            this.setComponentsPerPage(7);
            this.maxDigits = (int)(Math.log10(distribution.get(0).getAmount()) + 1.0);
        }
        
        @Override
        public Component getComponent(final int number) {
            final Countable<BlockState> c = this.distribution.get(number);
            final TextComponent.Builder line = TextComponent.builder();
            final int count = c.getAmount();
            final double perc = count / (double)this.totalBlocks * 100.0;
            final int curDigits = (int)(Math.log10(count) + 1.0);
            final String space = this.consoleFormat ? " " : "  ";
            line.append(String.format("%s%.3f%%  ", (perc < 10.0) ? space : "", perc), TextColor.GOLD);
            final int diff = this.maxDigits - curDigits;
            int multipler;
            if (this.consoleFormat) {
                multipler = diff + 2;
            }
            else {
                multipler = ((diff == 0) ? 2 : (2 * diff + 1));
            }
            final String pad = Strings.repeat(" ", multipler);
            line.append(String.format("%s%s", count, pad), TextColor.YELLOW);
            final BlockState state = c.getID();
            final BlockType blockType = state.getBlockType();
            Component blockName = this.consoleFormat ? TextComponent.of(blockType.getName()) : blockType.getRichName();
            TextComponent toolTip;
            if (this.separateStates && state != blockType.getDefaultState()) {
                toolTip = TextComponent.of(state.getAsString());
                blockName = blockName.append(TextComponent.of("*"));
            }
            else {
                toolTip = TextComponent.of(blockType.getId());
            }
            blockName = blockName.hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, toolTip));
            line.append(blockName);
            return ((ComponentBuilder<Component, B>)line).build();
        }
        
        @Override
        public int getComponentsSize() {
            return this.distribution.size();
        }
        
        @Override
        public void formatForConsole() {
            this.consoleFormat = true;
            super.formatForConsole();
        }
        
        @Override
        public Component create(final int page) throws InvalidComponentException {
            super.getContents().append(Caption.of("worldedit.distr.total", TextComponent.of(this.totalBlocks))).append(TextComponent.newline());
            return super.create(page);
        }
    }
}
