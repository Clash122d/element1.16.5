// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.function.mask.Mask2D;
import com.sk89q.worldedit.math.noise.NoiseGenerator;
import com.sk89q.worldedit.function.mask.NoiseFilter2D;
import com.sk89q.worldedit.math.noise.RandomNoise;
import com.sk89q.worldedit.function.LayerFunction;
import com.sk89q.worldedit.function.visitor.LayerVisitor;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.GroundFunction;
import com.sk89q.worldedit.function.generator.FloraGenerator;
import com.sk89q.worldedit.util.TreeGenerator;
import com.sk89q.worldedit.function.mask.SolidBlockMask;
import com.sk89q.worldedit.internal.expression.ExpressionException;
import com.sk89q.worldedit.math.Vector3;
import java.util.concurrent.ThreadLocalRandom;
import com.sk89q.worldedit.world.RegenOptions;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.internal.annotation.Offset;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.regions.RegionOperationException;
import com.sk89q.worldedit.function.mask.MaskIntersection;
import com.sk89q.worldedit.internal.annotation.Direction;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.math.convolution.SnowHeightMap;
import org.enginehub.piston.annotation.param.ArgFlag;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.sk89q.worldedit.math.convolution.Kernel;
import com.sk89q.worldedit.math.convolution.HeightMapFilter;
import com.sk89q.worldedit.math.convolution.GaussianKernel;
import com.sk89q.worldedit.math.convolution.HeightMap;
import com.fastasyncworldedit.core.FaweCache;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.regions.Regions;
import com.fastasyncworldedit.core.util.MaskTraverser;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.ExistingBlockMask;
import com.sk89q.worldedit.function.mask.Mask;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import com.sk89q.worldedit.regions.ConvexPolyhedralRegion;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.internal.command.CommandUtil;
import com.sk89q.worldedit.regions.CuboidRegion;
import org.enginehub.piston.annotation.param.Switch;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.entity.Player;
import com.fastasyncworldedit.core.queue.IQueueChunk;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.fastasyncworldedit.core.FaweAPI;
import com.fastasyncworldedit.core.extent.processor.lighting.RelightMode;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.command.util.annotation.Preload;
import com.sk89q.worldedit.command.util.annotation.Confirm;
import com.sk89q.worldedit.command.util.Logging;
import com.sk89q.worldedit.command.util.CommandPermissions;
import org.enginehub.piston.annotation.Command;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.internal.annotation.Selection;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class RegionCommands
{
    @Command(name = "/set", desc = "Sets all the blocks in the region")
    @CommandPermissions({ "worldedit.region.set" })
    @Logging(Logging.LogMode.REGION)
    @Confirm(Confirm.Processor.REGION)
    @Preload(Preload.PreloadCheck.PRELOAD)
    public int set(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(desc = "The pattern of blocks to set") final Pattern pattern) {
        final int affected = editSession.setBlocks(region, pattern);
        if (affected != 0) {
            actor.print(Caption.of("worldedit.set.done", TextComponent.of(affected)));
        }
        return affected;
    }
    
    @Command(name = "/air", aliases = { "/0" }, desc = "Sets all the blocks in the region to air")
    @CommandPermissions({ "worldedit.region.set" })
    @Logging(Logging.LogMode.REGION)
    @Preload(Preload.PreloadCheck.PRELOAD)
    public void air(final Actor actor, final EditSession editSession, @Selection final Region region) throws WorldEditException {
        this.set(actor, editSession, region, BlockTypes.AIR);
    }
    
    @Command(name = "/test", desc = "test region")
    @CommandPermissions({ "worldedit.region.test" })
    @Logging(Logging.LogMode.REGION)
    public void test(final Actor actor, final EditSession editSession, @Arg(desc = "test") final double testValue) throws WorldEditException {
        actor.print(TextComponent.of(testValue));
    }
    
    @Command(name = "/fixlighting", desc = "Get the light at a position")
    @CommandPermissions({ "worldedit.light.fix" })
    public void fixLighting(final Actor actor, final LocalSession session, @Selection final Region selection) throws WorldEditException {
        final int count = FaweAPI.fixLighting(session.getSelectionWorld(), selection, null, RelightMode.ALL);
        actor.print(Caption.of("fawe.info.lighting.propagate.selection", count));
    }
    
    @Command(name = "/removelighting", aliases = { "/removelight" }, desc = "Removing lighting in a selection")
    @CommandPermissions({ "worldedit.light.remove" })
    public void removeLighting(final Actor actor, final LocalSession session, @Selection final Region selection) {
        final int count = FaweAPI.fixLighting(session.getSelectionWorld(), selection, null, RelightMode.NONE);
        actor.print(Caption.of("fawe.info.updated.lighting.selection", count));
    }
    
    @Command(name = "/nbtinfo", aliases = { "/nbt" }, desc = "View nbt info for a block")
    @CommandPermissions({ "worldedit.nbtinfo" })
    public void nbtinfo(final Player player, final EditSession editSession) {
        final Location pos = player.getBlockTrace(128);
        if (pos == null) {
            player.print(Caption.of("fawe.navigation.no.block", new Object[0]));
            return;
        }
        final CompoundTag nbt = editSession.getFullBlock(pos.toBlockPoint()).getNbtData();
        if (nbt != null) {
            player.print(TextComponent.of(nbt.getValue().toString()));
        }
        else {
            player.print(Caption.of("fawe.navigation.no.block", new Object[0]));
        }
    }
    
    @Deprecated(since = "2.4.2", forRemoval = true)
    @Command(name = "/setblocklight", aliases = { "/setlight" }, desc = "Set block lighting in a selection")
    @CommandPermissions({ "worldedit.light.set" })
    public void setlighting(final Actor actor, final EditSession editSession, @Selection final Region region) {
        actor.print(Caption.of("fawe.info.light-blocks", new Object[0]));
    }
    
    @Deprecated(since = "2.4.2", forRemoval = true)
    @Command(name = "/setskylight", desc = "Set sky lighting in a selection")
    @CommandPermissions({ "worldedit.light.set" })
    public void setskylighting(final Actor actor, @Selection final Region region) {
        actor.print(Caption.of("fawe.info.light-blocks", new Object[0]));
    }
    
    @Command(name = "/line", desc = "Draws line segments between cuboid selection corners or convex polyhedral selection vertices", descFooter = "Can only be used with a cuboid selection or a convex polyhedral selection")
    @CommandPermissions({ "worldedit.region.line" })
    @Logging(Logging.LogMode.REGION)
    public int line(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(desc = "The pattern of blocks to place") final Pattern pattern, @Arg(desc = "The thickness of the line", def = { "0" }) final int thickness, @Switch(name = 'h', desc = "Generate only a shell") final boolean shell) throws WorldEditException {
        if (!(region instanceof CuboidRegion)) {
            actor.print(Caption.of("worldedit.line.cuboid-only", new Object[0]));
            return 0;
        }
        CommandUtil.checkCommandArgument(thickness >= 0, "Thickness must be >= 0");
        final CuboidRegion cuboidregion = (CuboidRegion)region;
        final BlockVector3 pos1 = cuboidregion.getPos1();
        final BlockVector3 pos2 = cuboidregion.getPos2();
        final int blocksChanged = editSession.drawLine(pattern, pos1, pos2, thickness, !shell);
        actor.print(Caption.of("worldedit.line.changed", TextComponent.of(blocksChanged)));
        return blocksChanged;
    }
    
    @Command(name = "/curve", desc = "Draws a spline through selected points", descFooter = "Can only be used with a convex polyhedral selection")
    @CommandPermissions({ "worldedit.region.curve" })
    @Logging(Logging.LogMode.REGION)
    @Confirm(Confirm.Processor.REGION)
    public int curve(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(desc = "The pattern of blocks to place") final Pattern pattern, @Arg(desc = "The thickness of the curve", def = { "0" }) final int thickness, @Switch(name = 'h', desc = "Generate only a shell") final boolean shell) throws WorldEditException {
        if (!(region instanceof ConvexPolyhedralRegion)) {
            actor.print(Caption.of("worldedit.curve.invalid-type", new Object[0]));
            return 0;
        }
        CommandUtil.checkCommandArgument(thickness >= 0, "Thickness must be >= 0");
        final ConvexPolyhedralRegion cpregion = (ConvexPolyhedralRegion)region;
        final List<BlockVector3> vectors = new ArrayList<BlockVector3>(cpregion.getVertices());
        final int blocksChanged = editSession.drawSpline(pattern, vectors, 0.0, 0.0, 0.0, 10.0, thickness, !shell);
        actor.print(Caption.of("worldedit.curve.changed", TextComponent.of(blocksChanged)));
        return blocksChanged;
    }
    
    @Command(name = "/replace", aliases = { "/re", "/rep" }, desc = "Replace all blocks in the selection with another")
    @CommandPermissions({ "worldedit.region.replace" })
    @Logging(Logging.LogMode.REGION)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public int replace(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(desc = "The mask representing blocks to replace", def = { "" }) Mask from, @Arg(desc = "The pattern of blocks to replace with") final Pattern to) throws WorldEditException {
        if (from == null) {
            from = new ExistingBlockMask(editSession);
        }
        else {
            new MaskTraverser(from).setNewExtent(editSession);
        }
        final int affected = editSession.replaceBlocks(region, from, to);
        actor.print(Caption.of("worldedit.replace.replaced", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/overlay", desc = "Set a block on top of blocks in the region")
    @CommandPermissions({ "worldedit.region.overlay" })
    @Logging(Logging.LogMode.REGION)
    @Confirm(Confirm.Processor.REGION)
    public int overlay(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(desc = "The pattern of blocks to overlay") final Pattern pattern) throws WorldEditException {
        final int affected = editSession.overlayCuboidBlocks(region, pattern);
        actor.print(Caption.of("worldedit.overlay.overlaid", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/lay", desc = "Set the top block in the region")
    @CommandPermissions({ "worldedit.region.overlay" })
    @Logging(Logging.LogMode.REGION)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public void lay(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(name = "pattern", desc = "The pattern of blocks to lay") final Pattern patternArg) throws WorldEditException {
        final int maxY = region.getMaximumY();
        final int minY = region.getMinimumY();
        final Iterable<BlockVector2> flat = Regions.asFlatRegion(region).asFlatRegion();
        final Iterator<BlockVector2> iter = flat.iterator();
        int y = minY;
        int affected = 0;
        while (iter.hasNext()) {
            final BlockVector2 pos = iter.next();
            final int x = pos.getBlockX();
            final int z = pos.getBlockZ();
            y = editSession.getNearestSurfaceTerrainBlock(x, z, y, minY, maxY);
            editSession.setBlock(x, y, z, patternArg);
            ++affected;
        }
        actor.print(Caption.of("fawe.worldedit.visitor.visitor.block", affected));
    }
    
    @Command(name = "/center", aliases = { "/middle" }, desc = "Set the center block(s)")
    @Logging(Logging.LogMode.REGION)
    @CommandPermissions({ "worldedit.region.center" })
    public int center(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(desc = "The pattern of blocks to set") final Pattern pattern) throws WorldEditException {
        final int affected = editSession.center(region, pattern);
        actor.print(Caption.of("worldedit.center.changed", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/naturalize", desc = "3 layers of dirt on top then rock below")
    @CommandPermissions({ "worldedit.region.naturalize" })
    @Logging(Logging.LogMode.REGION)
    @Confirm(Confirm.Processor.REGION)
    public int naturalize(final Actor actor, final EditSession editSession, @Selection final Region region) throws WorldEditException {
        final int affected = editSession.naturalizeCuboidBlocks(region);
        actor.print(Caption.of("worldedit.naturalize.naturalized", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/walls", desc = "Build the four sides of the selection")
    @CommandPermissions({ "worldedit.region.walls" })
    @Logging(Logging.LogMode.REGION)
    @Confirm(Confirm.Processor.REGION)
    public int walls(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(desc = "The pattern of blocks to set") final Pattern pattern) throws WorldEditException {
        final int affected = editSession.makeWalls(region, pattern);
        actor.print(Caption.of("worldedit.walls.changed", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/faces", aliases = { "/outline" }, desc = "Build the walls, ceiling, and floor of a selection")
    @CommandPermissions({ "worldedit.region.faces" })
    @Logging(Logging.LogMode.REGION)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public int faces(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(desc = "The pattern of blocks to set") final Pattern pattern) throws WorldEditException {
        final int affected = editSession.makeFaces(region, pattern);
        actor.print(Caption.of("worldedit.faces.changed", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/smooth", desc = "Smooth the elevation in the selection", descFooter = "Example: '//smooth 1 grass_block,dirt,stone' would only smooth natural surface terrain.")
    @CommandPermissions({ "worldedit.region.smooth" })
    @Logging(Logging.LogMode.REGION)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public int smooth(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(desc = "# of iterations to perform", def = { "1" }) final int iterations, @Arg(desc = "The mask of blocks to use as the height map", def = { "" }) final Mask mask) throws WorldEditException {
        new MaskTraverser(mask).setNewExtent(editSession);
        final BlockVector3 min = region.getMinimumPoint();
        final BlockVector3 max = region.getMaximumPoint();
        final long volume = (max.getX() - (long)min.getX() + 1L) * (max.getY() - (long)min.getY() + 1L) * (max.getZ() - (long)min.getZ() + 1L);
        final FaweLimit limit = actor.getLimit();
        if (volume >= limit.MAX_CHECKS) {
            throw FaweCache.MAX_CHECKS;
        }
        int affected;
        try {
            final HeightMap heightMap = new HeightMap(editSession, region, mask);
            final HeightMapFilter filter = new HeightMapFilter(new GaussianKernel(5, 1.0));
            affected = heightMap.applyFilter(filter, iterations);
            actor.print(Caption.of("worldedit.smooth.changed", TextComponent.of(affected)));
        }
        catch (final Throwable e) {
            throw new RuntimeException(e);
        }
        return affected;
    }
    
    @Command(name = "/wea", aliases = { "wea", "worldeditanywhere", "/worldeditanywhere", "/weanywhere" }, desc = "Bypass region restrictions", descFooter = "Bypass region restrictions")
    @CommandPermissions({ "fawe.admin" })
    public void wea(final Actor actor) throws WorldEditException {
        if (actor.togglePermission("fawe.bypass")) {
            actor.print(Caption.of("fawe.info.worldedit.bypassed", new Object[0]));
        }
        else {
            actor.print(Caption.of("fawe.info.worldedit.restricted", new Object[0]));
        }
    }
    
    @Command(name = "/wer", aliases = { "wer", "worldeditregion", "/worldeditregion", "select", "/select" }, desc = "Select your current allowed region", descFooter = "Select your current allowed region")
    @CommandPermissions({ "fawe.worldeditregion" })
    public void wer(final Player player) throws WorldEditException {
        final Region region = player.getLargestRegion();
        if (region == null) {
            player.print(Caption.of("fawe.error.no.region", new Object[0]));
        }
        else {
            player.setSelection(region);
            player.print(Caption.of("fawe.info.set.region", new Object[0]));
        }
    }
    
    @Command(name = "/snowsmooth", desc = "Smooth the elevation in the selection with snow layers", descFooter = "Example: '//snowsmooth 1 -m snow_block,snow' would only smooth snow terrain.")
    @CommandPermissions({ "worldedit.region.snowsmooth" })
    @Logging(Logging.LogMode.REGION)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public int snowSmooth(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(desc = "# of iterations to perform", def = { "1" }) final int iterations, @ArgFlag(name = 'l', desc = "Set the amount of snow blocks under the snow", def = { "1" }) final int snowBlockCount, @ArgFlag(name = 'm', desc = "The mask of blocks to use as the height map") final Mask mask) throws WorldEditException {
        final SnowHeightMap heightMap = new SnowHeightMap(editSession, region, mask);
        final HeightMapFilter filter = new HeightMapFilter(new GaussianKernel(5, 1.0));
        final float[] changed = heightMap.applyFilter(filter, iterations);
        final int affected = heightMap.applyChanges(changed, snowBlockCount);
        actor.print(Caption.of("worldedit.snowsmooth.changed", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/move", aliases = { "/mv" }, desc = "Move the contents of the selection")
    @CommandPermissions({ "worldedit.region.move" })
    @Logging(Logging.LogMode.ORIENTATION_REGION)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public int move(final Actor actor, final World world, final EditSession editSession, final LocalSession session, @Selection final Region region, @Arg(desc = "# of blocks to move", def = { "1" }) final int count, @Direction(includeDiagonals = true) @Arg(desc = "The direction to move", def = { "me" }) final BlockVector3 direction, @Arg(desc = "The pattern of blocks to leave", def = { "air" }) final Pattern replace, @Switch(name = 's', desc = "Shift the selection to the target location") final boolean moveSelection, @Switch(name = 'a', desc = "Ignore air blocks") final boolean ignoreAirBlocks, @Switch(name = 'e', desc = "Also copy entities") final boolean copyEntities, @Switch(name = 'b', desc = "Also copy biomes") final boolean copyBiomes, @ArgFlag(name = 'm', desc = "Set the include mask, non-matching blocks become air") final Mask mask) throws WorldEditException {
        CommandUtil.checkCommandArgument(count >= 1, "Multiplier must be >= 1");
        new MaskTraverser(mask).setNewExtent(editSession);
        Mask combinedMask;
        if (ignoreAirBlocks) {
            if (mask == null) {
                combinedMask = new ExistingBlockMask(editSession);
            }
            else {
                combinedMask = new MaskIntersection(new Mask[] { mask, new ExistingBlockMask(editSession) });
            }
        }
        else {
            combinedMask = mask;
        }
        final int affected = editSession.moveRegion(region, direction, count, copyEntities, copyBiomes, combinedMask, replace);
        if (moveSelection) {
            try {
                region.shift(direction.multiply(count));
                session.getRegionSelector(world).learnChanges();
                session.getRegionSelector(world).explainRegionAdjust(actor, session);
            }
            catch (final RegionOperationException e) {
                actor.printError(TextComponent.of(e.getMessage()));
            }
        }
        actor.print(Caption.of("worldedit.move.moved", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/fall", desc = "Have the blocks in the selection fall", descFooter = "Make the blocks in the selection fall\n")
    @CommandPermissions({ "worldedit.region.fall" })
    @Logging(Logging.LogMode.ORIENTATION_REGION)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public void fall(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(desc = "BlockStateHolder", def = { "air" }) final BlockStateHolder replace, @Switch(name = 'm', desc = "Only fall within the vertical selection") final boolean notFullHeight) throws WorldEditException {
        final int affected = editSession.fall(region, !notFullHeight, replace);
        actor.print(Caption.of("fawe.worldedit.visitor.visitor.block", affected));
    }
    
    @Command(name = "/stack", desc = "Repeat the contents of the selection")
    @CommandPermissions({ "worldedit.region.stack" })
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Logging(Logging.LogMode.ORIENTATION_REGION)
    public int stack(final Actor actor, final World world, final EditSession editSession, final LocalSession session, @Selection final Region region, @Confirm(Confirm.Processor.REGION) @Arg(desc = "# of copies to stack", def = { "1" }) final int count, @Offset @Arg(desc = "How far to move the contents each stack", def = { "forward" }) final BlockVector3 direction, @Switch(name = 's', desc = "Shift the selection to the last stacked copy") final boolean moveSelection, @Switch(name = 'a', desc = "Ignore air blocks") final boolean ignoreAirBlocks, @Switch(name = 'e', desc = "Also copy entities") final boolean copyEntities, @Switch(name = 'b', desc = "Also copy biomes") final boolean copyBiomes, @ArgFlag(name = 'm', desc = "Set the include mask, non-matching blocks become air") final Mask mask) throws WorldEditException {
        CommandUtil.checkCommandArgument(count >= 1, "Count must be >= 1");
        new MaskTraverser(mask).setNewExtent(editSession);
        Mask combinedMask;
        if (ignoreAirBlocks) {
            if (mask == null) {
                combinedMask = new ExistingBlockMask(editSession);
            }
            else {
                combinedMask = new MaskIntersection(new Mask[] { mask, new ExistingBlockMask(editSession) });
            }
        }
        else {
            combinedMask = mask;
        }
        final int affected = editSession.stackCuboidRegion(region, direction, count, copyEntities, copyBiomes, combinedMask);
        if (moveSelection) {
            try {
                final BlockVector3 size = region.getMaximumPoint().subtract(region.getMinimumPoint()).add(1, 1, 1);
                final BlockVector3 shiftVector = direction.multiply(size).multiply(count);
                region.shift(shiftVector);
                session.getRegionSelector(world).learnChanges();
                session.getRegionSelector(world).explainRegionAdjust(actor, session);
            }
            catch (final RegionOperationException e) {
                actor.printError(TextComponent.of(e.getMessage()));
            }
        }
        actor.print(Caption.of("worldedit.stack.changed", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/regen", desc = "Regenerates the contents of the selection", descFooter = "This command might affect things outside the selection,\nif they are within the same chunk.")
    @CommandPermissions({ "worldedit.regen" })
    @Logging(Logging.LogMode.REGION)
    @Confirm(Confirm.Processor.REGION)
    void regenerate(final Actor actor, final World world, final LocalSession session, final EditSession editSession, @Selection final Region region, @Arg(desc = "The seed to regenerate with, otherwise uses world seed", def = { "" }) final Long seed, @Switch(name = 'b', desc = "Regenerate biomes as well") final boolean regenBiomes, @Switch(name = 'r', desc = "If the seed should be randomized") final boolean randomSeed, @Arg(desc = "Biome to apply for this regeneration (only works in overworld)", def = { "" }) final BiomeType biomeType) throws WorldEditException {
        final Mask mask = session.getMask();
        boolean success;
        try {
            session.setMask(null);
            session.setSourceMask(null);
            actor.print(Caption.of("fawe.regen.time", new Object[0]));
            final RegenOptions options = RegenOptions.builder().seed(randomSeed ? new Long(ThreadLocalRandom.current().nextLong()) : seed).regenBiomes(regenBiomes).biomeType(biomeType).build();
            success = world.regenerate(region, editSession, options);
        }
        finally {
            session.setMask(mask);
            session.setSourceMask(mask);
        }
        if (success) {
            actor.print(Caption.of("worldedit.regen.regenerated", new Object[0]));
        }
        else {
            actor.print(Caption.of("worldedit.regen.failed", new Object[0]));
        }
    }
    
    @Command(name = "/deform", desc = "Deforms a selected region with an expression", descFooter = """
                                                                                                   The expression is executed for each block and is expected
                                                                                                   to modify the variables x, y and z to point to a new block
                                                                                                   to fetch. For details, see https://ehub.to/we/expr""")
    @CommandPermissions({ "worldedit.region.deform" })
    @Logging(Logging.LogMode.ALL)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public int deform(final Actor actor, final LocalSession session, final EditSession editSession, @Selection final Region region, @Arg(desc = "The expression to use", variable = true) final List<String> expression, @Switch(name = 'r', desc = "Use the game's coordinate origin") final boolean useRawCoords, @Switch(name = 'o', desc = "Use the placement's coordinate origin") final boolean offset, @Switch(name = 'c', desc = "Use the selection's center as origin") final boolean offsetCenter) throws WorldEditException {
        Vector3 zero;
        Vector3 unit;
        if (useRawCoords) {
            zero = Vector3.ZERO;
            unit = Vector3.ONE;
        }
        else if (offsetCenter) {
            final Vector3 min = region.getMinimumPoint().toVector3();
            final Vector3 max = region.getMaximumPoint().toVector3();
            zero = max.add(min).multiply(0.5);
            unit = Vector3.ONE;
        }
        else if (offset) {
            zero = session.getPlacementPosition(actor).toVector3();
            unit = Vector3.ONE;
        }
        else {
            final Vector3 min = region.getMinimumPoint().toVector3();
            final Vector3 max = region.getMaximumPoint().toVector3();
            zero = max.add(min).divide(2.0);
            unit = max.subtract(zero);
            if (unit.getX() == 0.0) {
                unit = unit.withX(1.0);
            }
            if (unit.getY() == 0.0) {
                unit = unit.withY(1.0);
            }
            if (unit.getZ() == 0.0) {
                unit = unit.withZ(1.0);
            }
        }
        final Vector3 unit2 = unit;
        try {
            final int affected = editSession.deformRegion(region, zero, unit2, String.join(" ", expression), session.getTimeout());
            if (actor instanceof final Player player) {
                player.findFreePosition();
            }
            actor.print(Caption.of("worldedit.deform.deformed", TextComponent.of(affected)));
            return affected;
        }
        catch (final ExpressionException e) {
            actor.printError(TextComponent.of(e.getMessage()));
            return 0;
        }
    }
    
    @Command(name = "/hollow", desc = "Hollows out the object contained in this selection", descFooter = """
                                                                                                         Hollows out the object contained in this selection.
                                                                                                         Optionally fills the hollowed out part with the given block.
                                                                                                         Thickness is measured in manhattan distance.""")
    @CommandPermissions({ "worldedit.region.hollow" })
    @Logging(Logging.LogMode.REGION)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public int hollow(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(desc = "Thickness of the shell to leave", def = { "0" }) final int thickness, @Arg(desc = "The pattern of blocks to replace the hollowed area with", def = { "air" }) final Pattern pattern, @ArgFlag(name = 'm', desc = "Mask to hollow with") final Mask mask) throws WorldEditException {
        CommandUtil.checkCommandArgument(thickness >= 0, "Thickness must be >= 0");
        Mask finalMask;
        if (mask != null) {
            new MaskTraverser(mask).setNewExtent(editSession);
            finalMask = mask;
        }
        else {
            finalMask = new SolidBlockMask(editSession);
        }
        final int affected = editSession.hollowOutRegion(region, thickness, pattern, finalMask);
        actor.print(Caption.of("worldedit.hollow.changed", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/forest", desc = "Make a forest within the region")
    @CommandPermissions({ "worldedit.region.forest" })
    @Logging(Logging.LogMode.REGION)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public int forest(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(desc = "The type of tree to place", def = { "tree" }) final TreeGenerator.TreeType type, @Arg(desc = "The density of the forest", def = { "5" }) final double density) throws WorldEditException {
        CommandUtil.checkCommandArgument(0.0 <= density && density <= 100.0, "Density must be in [0, 100]");
        final int affected = editSession.makeForest(region, density / 100.0, type);
        actor.print(Caption.of("worldedit.forest.created", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/flora", desc = "Make flora within the region")
    @CommandPermissions({ "worldedit.region.flora" })
    @Logging(Logging.LogMode.REGION)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public int flora(final Actor actor, final EditSession editSession, @Selection final Region region, @Arg(desc = "The density of the forest", def = { "5" }) double density) throws WorldEditException {
        CommandUtil.checkCommandArgument(0.0 <= density && density <= 100.0, "Density must be in [0, 100]");
        density /= 100.0;
        final FloraGenerator generator = new FloraGenerator(editSession);
        final GroundFunction ground = new GroundFunction(new ExistingBlockMask(editSession), generator);
        final LayerVisitor visitor = new LayerVisitor(Regions.asFlatRegion(region), Regions.minimumBlockY(region), Regions.maximumBlockY(region), ground);
        visitor.setMask(new NoiseFilter2D(new RandomNoise(), density));
        Operations.completeLegacy(visitor);
        final int affected = ground.getAffected();
        actor.print(Caption.of("worldedit.flora.created", TextComponent.of(affected)));
        return affected;
    }
}
