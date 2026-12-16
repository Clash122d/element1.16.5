// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutorService;
import com.fastasyncworldedit.core.util.TextureUtil;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.function.visitor.RegionVisitor;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.TimeUnit;
import java.awt.image.BufferedImage;
import com.fastasyncworldedit.core.util.image.ImageUtil;
import java.awt.RenderingHints;
import com.fastasyncworldedit.core.util.MainUtil;
import java.util.concurrent.Executors;
import com.fastasyncworldedit.core.configuration.Settings;
import java.io.IOException;
import java.net.URL;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.util.MaskTraverser;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.function.generator.GenBase;
import com.fastasyncworldedit.core.function.generator.CavesGen;
import com.sk89q.worldedit.command.util.annotation.Preload;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.internal.expression.ExpressionException;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.internal.annotation.Selection;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.command.util.annotation.Confirm;
import com.sk89q.worldedit.internal.command.CommandUtil;
import com.sk89q.worldedit.util.TreeGenerator;
import com.sk89q.worldedit.entity.Player;
import org.enginehub.piston.annotation.param.Switch;
import com.sk89q.worldedit.command.util.Logging;
import com.sk89q.worldedit.command.util.CommandPermissions;
import org.enginehub.piston.annotation.Command;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.internal.annotation.Radii;
import java.util.List;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class GenerationCommands
{
    private final WorldEdit worldEdit;
    
    public GenerationCommands(final WorldEdit worldEdit) {
        Preconditions.checkNotNull((Object)worldEdit);
        this.worldEdit = worldEdit;
    }
    
    @Command(name = "/hcyl", desc = "Generates a hollow cylinder.")
    @CommandPermissions({ "worldedit.generation.cylinder" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int hcyl(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The pattern of blocks to generate") final Pattern pattern, @Radii(2) @Arg(desc = "The radii of the cylinder. 1st is N/S, 2nd is E/W") final List<Double> radii, @Arg(desc = "The height of the cylinder", def = { "1" }) final int height, @Arg(desc = "Thickness of the cyclinder. 0 creates a normal //hcyl.", def = { "0" }) final double thickness) throws WorldEditException {
        double radiusX = 0.0;
        double radiusZ = 0.0;
        switch (radii.size()) {
            case 1: {
                radiusZ = (radiusX = Math.max(1.0, radii.get(0)));
                break;
            }
            case 2: {
                radiusX = Math.max(1.0, radii.get(0));
                radiusZ = Math.max(1.0, radii.get(1));
                break;
            }
            default: {
                actor.print(Caption.of("worldedit.cyl.invalid-radius", new Object[0]));
                return 0;
            }
        }
        this.worldEdit.checkMaxRadius(radiusX);
        this.worldEdit.checkMaxRadius(radiusZ);
        this.worldEdit.checkMaxRadius(height);
        if (thickness > radiusX || thickness > radiusZ) {
            actor.print(Caption.of("worldedit.hcyl.thickness-too-large", new Object[0]));
            return 0;
        }
        final BlockVector3 pos = session.getPlacementPosition(actor);
        final int affected = editSession.makeCylinder(pos, pattern, radiusX, radiusZ, height, thickness, false);
        actor.print(Caption.of("worldedit.cyl.created", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/cyl", desc = "Generates a cylinder.")
    @CommandPermissions({ "worldedit.generation.cylinder" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int cyl(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The pattern of blocks to generate") final Pattern pattern, @Radii(2) @Arg(desc = "The radii of the cylinder. 1st is N/S, 2nd is E/W") final List<Double> radii, @Arg(desc = "The height of the cylinder", def = { "1" }) final int height, @Switch(name = 'h', desc = "Make a hollow cylinder") final boolean hollow) throws WorldEditException {
        double radiusX = 0.0;
        double radiusZ = 0.0;
        switch (radii.size()) {
            case 1: {
                radiusZ = (radiusX = Math.max(1.0, radii.get(0)));
                break;
            }
            case 2: {
                radiusX = Math.max(1.0, radii.get(0));
                radiusZ = Math.max(1.0, radii.get(1));
                break;
            }
            default: {
                actor.print(Caption.of("worldedit.cyl.invalid-radius", new Object[0]));
                return 0;
            }
        }
        this.worldEdit.checkMaxRadius(radiusX);
        this.worldEdit.checkMaxRadius(radiusZ);
        this.worldEdit.checkMaxRadius(height);
        final BlockVector3 pos = session.getPlacementPosition(actor);
        final int affected = editSession.makeCylinder(pos, pattern, radiusX, radiusZ, height, !hollow);
        actor.print(Caption.of("worldedit.cyl.created", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/hsphere", desc = "Generates a hollow sphere.")
    @CommandPermissions({ "worldedit.generation.sphere" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int hsphere(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The pattern of blocks to generate") final Pattern pattern, @Radii(3) @Arg(desc = "The radii of the sphere. Order is N/S, U/D, E/W") final List<Double> radii, @Switch(name = 'r', desc = "Raise the bottom of the sphere to the placement position") final boolean raised) throws WorldEditException {
        return this.sphere(actor, session, editSession, pattern, radii, raised, true);
    }
    
    @Command(name = "/sphere", desc = "Generates a filled sphere.")
    @CommandPermissions({ "worldedit.generation.sphere" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int sphere(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The pattern of blocks to generate") final Pattern pattern, @Radii(3) @Arg(desc = "The radii of the sphere. Order is N/S, U/D, E/W") final List<Double> radii, @Switch(name = 'r', desc = "Raise the bottom of the sphere to the placement position") final boolean raised, @Switch(name = 'h', desc = "Make a hollow sphere") final boolean hollow) throws WorldEditException {
        double radiusZ = 0.0;
        double radiusX = 0.0;
        double radiusY = 0.0;
        switch (radii.size()) {
            case 1: {
                radiusY = (radiusX = (radiusZ = Math.max(0.0, radii.get(0))));
                break;
            }
            case 3: {
                radiusX = Math.max(0.0, radii.get(0));
                radiusY = Math.max(0.0, radii.get(1));
                radiusZ = Math.max(0.0, radii.get(2));
                break;
            }
            default: {
                actor.print(Caption.of("worldedit.sphere.invalid-radius", new Object[0]));
                return 0;
            }
        }
        this.worldEdit.checkMaxRadius(radiusX);
        this.worldEdit.checkMaxRadius(radiusY);
        this.worldEdit.checkMaxRadius(radiusZ);
        BlockVector3 pos = session.getPlacementPosition(actor);
        if (raised) {
            pos = pos.add(0, (int)radiusY, 0);
        }
        final int affected = editSession.makeSphere(pos, pattern, radiusX, radiusY, radiusZ, !hollow);
        if (actor instanceof final Player player) {
            player.findFreePosition();
        }
        actor.print(Caption.of("worldedit.sphere.created", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "forestgen", aliases = { "/forestgen" }, desc = "Generate a forest")
    @CommandPermissions({ "worldedit.generation.forest" })
    @Logging(Logging.LogMode.POSITION)
    public int forestGen(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The size of the forest, in blocks", def = { "10" }) final int size, @Arg(desc = "The type of forest", def = { "tree" }) final TreeGenerator.TreeType type, @Arg(desc = "The density of the forest, between 0 and 100", def = { "5" }) double density) throws WorldEditException {
        CommandUtil.checkCommandArgument(0.0 <= density && density <= 100.0, "Density must be between 0 and 100");
        this.worldEdit.checkMaxRadius(size);
        density /= 100.0;
        final int affected = editSession.makeForest(session.getPlacementPosition(actor), size, density, type);
        actor.print(Caption.of("worldedit.forestgen.created", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "pumpkins", aliases = { "/pumpkins" }, desc = "Generate pumpkin patches")
    @CommandPermissions({ "worldedit.generation.pumpkins" })
    @Logging(Logging.LogMode.POSITION)
    public int pumpkins(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The size of the patch", def = { "10" }) final int size, @Arg(desc = "//TODO ", def = { "0.02" }) final double density) throws WorldEditException {
        CommandUtil.checkCommandArgument(0.0 <= density && density <= 100.0, "Density must be between 0 and 100");
        this.worldEdit.checkMaxRadius(size);
        final int affected = editSession.makePumpkinPatches(session.getPlacementPosition(actor), size, density);
        actor.print(Caption.of("worldedit.pumpkins.created", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/hpyramid", desc = "Generate a hollow pyramid")
    @CommandPermissions({ "worldedit.generation.pyramid" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int hollowPyramid(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The pattern of blocks to set") final Pattern pattern, @Confirm(Confirm.Processor.RADIUS) @Arg(desc = "The size of the pyramid") final int size) throws WorldEditException {
        return this.pyramid(actor, session, editSession, pattern, size, true);
    }
    
    @Command(name = "/pyramid", desc = "Generate a filled pyramid")
    @CommandPermissions({ "worldedit.generation.pyramid" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int pyramid(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The pattern of blocks to set") final Pattern pattern, @Confirm(Confirm.Processor.RADIUS) @Arg(desc = "The size of the pyramid") final int size, @Switch(name = 'h', desc = "Make a hollow pyramid") final boolean hollow) throws WorldEditException {
        this.worldEdit.checkMaxRadius(size);
        final BlockVector3 pos = session.getPlacementPosition(actor);
        final int affected = editSession.makePyramid(pos, pattern, size, !hollow);
        if (actor instanceof final Player player) {
            player.findFreePosition();
        }
        actor.print(Caption.of("worldedit.pyramid.created", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/generate", aliases = { "/gen", "/g" }, desc = "Generates a shape according to a formula.", descFooter = "For details, see https://ehub.to/we/expr")
    @CommandPermissions({ "worldedit.generation.shape" })
    @Logging(Logging.LogMode.ALL)
    @Confirm(Confirm.Processor.REGION)
    public int generate(final Actor actor, final LocalSession session, final EditSession editSession, @Selection final Region region, @Arg(desc = "The pattern of blocks to set") final Pattern pattern, @Arg(desc = "Expression to test block placement locations and set block type", variable = true) final List<String> expression, @Switch(name = 'h', desc = "Generate a hollow shape") final boolean hollow, @Switch(name = 'r', desc = "Use the game's coordinate origin") final boolean useRawCoords, @Switch(name = 'o', desc = "Use the placement's coordinate origin") final boolean offset, @Switch(name = 'c', desc = "Use the selection's center as origin") final boolean offsetCenter) throws WorldEditException {
        Vector3 zero;
        Vector3 unit;
        if (useRawCoords) {
            zero = Vector3.ZERO;
            unit = Vector3.ONE;
        }
        else if (offset) {
            zero = session.getPlacementPosition(actor).toVector3();
            unit = Vector3.ONE;
        }
        else if (offsetCenter) {
            final Vector3 min = region.getMinimumPoint().toVector3();
            final Vector3 max = region.getMaximumPoint().toVector3();
            zero = max.add(min).multiply(0.5);
            unit = Vector3.ONE;
        }
        else {
            final Vector3 min = region.getMinimumPoint().toVector3();
            final Vector3 max = region.getMaximumPoint().toVector3();
            zero = max.add(min).multiply(0.5);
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
            final int affected = editSession.makeShape(region, zero, unit2, pattern, String.join(" ", expression), hollow, session.getTimeout());
            if (actor instanceof final Player player) {
                player.findFreePosition();
            }
            actor.print(Caption.of("worldedit.generate.created", TextComponent.of(affected)));
            return affected;
        }
        catch (final ExpressionException e) {
            actor.printError(TextComponent.of(e.getMessage()));
            return 0;
        }
    }
    
    @Command(name = "/generatebiome", aliases = { "/genbiome", "/gb" }, desc = "Sets biome according to a formula.", descFooter = """
                                                                                                                                  Formula must return positive numbers (true) if the point is inside the shape
                                                                                                                                  Sets the biome of blocks in that shape.
                                                                                                                                  For details, see https://ehub.to/we/expr""")
    @CommandPermissions({ "worldedit.generation.shape.biome" })
    @Logging(Logging.LogMode.ALL)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public int generateBiome(final Actor actor, final LocalSession session, final EditSession editSession, @Selection final Region region, @Arg(desc = "The biome type to set") final BiomeType target, @Arg(desc = "Expression to test block placement locations and set biome type. Requires x,y,z variables be present", variable = true) final List<String> expression, @Switch(name = 'h', desc = "Generate a hollow shape") final boolean hollow, @Switch(name = 'r', desc = "Use the game's coordinate origin") final boolean useRawCoords, @Switch(name = 'o', desc = "Use the placement's coordinate origin") final boolean offset, @Switch(name = 'c', desc = "Use the selection's center as origin") final boolean offsetCenter) throws WorldEditException {
        Vector3 zero;
        Vector3 unit;
        if (useRawCoords) {
            zero = Vector3.ZERO;
            unit = Vector3.ONE;
        }
        else if (offset) {
            zero = session.getPlacementPosition(actor).toVector3();
            unit = Vector3.ONE;
        }
        else if (offsetCenter) {
            final Vector3 min = region.getMinimumPoint().toVector3();
            final Vector3 max = region.getMaximumPoint().toVector3();
            zero = max.add(min).multiply(0.5);
            unit = Vector3.ONE;
        }
        else {
            final Vector3 min = region.getMinimumPoint().toVector3();
            final Vector3 max = region.getMaximumPoint().toVector3();
            zero = max.add(min).multiply(0.5);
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
            final int affected = editSession.makeBiomeShape(region, zero, unit2, target, String.join(" ", expression), hollow, session.getTimeout());
            actor.print(Caption.of("worldedit.generatebiome.changed", TextComponent.of(affected)));
            return affected;
        }
        catch (final ExpressionException e) {
            actor.printError(TextComponent.of(e.getMessage()));
            return 0;
        }
    }
    
    @Command(name = "/caves", desc = "Generates a cave network")
    @CommandPermissions({ "worldedit.generation.caves" })
    @Logging(Logging.LogMode.PLACEMENT)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public void caves(final Actor actor, final LocalSession session, final EditSession editSession, @Selection final Region region, @Arg(name = "size", desc = "TODO", def = { "8" }) final int sizeOpt, @Arg(name = "frequency", desc = "TODO", def = { "40" }) final int frequencyOpt, @Arg(name = "rarity", desc = "TODO", def = { "7" }) final int rarityOpt, @Arg(name = "minY", desc = "TODO", def = { "8" }) final int minYOpt, @Arg(name = "maxY", desc = "TODO", def = { "127" }) final int maxYOpt, @Arg(name = "systemFrequency", desc = "TODO", def = { "1" }) final int systemFrequencyOpt, @Arg(name = "individualRarity", desc = "TODO", def = { "25" }) final int individualRarityOpt, @Arg(name = "pocketChance", desc = "TODO", def = { "0" }) final int pocketChanceOpt, @Arg(name = "pocketMin", desc = "TODO", def = { "0" }) final int pocketMinOpt, @Arg(name = "pocketMax", desc = "TODO", def = { "3" }) final int pocketMaxOpt) throws WorldEditException {
        final CavesGen gen = new CavesGen(sizeOpt, frequencyOpt, rarityOpt, minYOpt, maxYOpt, systemFrequencyOpt, individualRarityOpt, pocketChanceOpt, pocketMinOpt, pocketMaxOpt);
        editSession.generate(region, gen);
        actor.print(Caption.of("fawe.worldedit.visitor.visitor.block", editSession.getBlockChangeCount()));
    }
    
    @Command(name = "/ores", desc = "Generates ores")
    @CommandPermissions({ "worldedit.generation.ore" })
    @Logging(Logging.LogMode.PLACEMENT)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public void ores(final Actor actor, final LocalSession session, final EditSession editSession, @Selection final Region region, @Arg(desc = "Mask") final Mask mask) throws WorldEditException {
        new MaskTraverser(mask).setNewExtent(editSession);
        editSession.addOres(region, mask);
        actor.print(Caption.of("fawe.worldedit.visitor.visitor.block", editSession.getBlockChangeCount()));
    }
    
    @Command(name = "/img", aliases = { "/image", "image" }, desc = "Generate an image")
    @CommandPermissions({ "worldedit.generation.image" })
    @Logging(Logging.LogMode.PLACEMENT)
    public void image(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "Image URL (imgur only)") final String imageURL, @Arg(desc = "boolean", def = { "true" }) final boolean randomize, @Arg(desc = "TODO", def = { "100" }) final int threshold, @Arg(desc = "BlockVector2", def = { "" }) final BlockVector2 dimensions) throws WorldEditException, IOException {
        final TextureUtil tu = Fawe.instance().getCachedTextureUtil(randomize, 0, threshold);
        final URL url = new URL(imageURL);
        if (!url.getHost().equalsIgnoreCase("i.imgur.com")) {
            throw new IOException("Only i.imgur.com links are allowed!");
        }
        if (dimensions != null) {
            CommandUtil.checkCommandArgument(dimensions.getX() * (long)dimensions.getZ() <= Settings.settings().WEB.MAX_IMAGE_SIZE, Caption.of("fawe.error.image-dimensions", Settings.settings().WEB.MAX_IMAGE_SIZE));
        }
        final ExecutorService executor = Executors.newSingleThreadExecutor();
        final Future<BufferedImage> future = executor.submit(() -> {
            BufferedImage image2 = MainUtil.readImage(url);
            if (dimensions != null) {
                image2 = ImageUtil.getScaledInstance(image2, dimensions.getBlockX(), dimensions.getBlockZ(), RenderingHints.VALUE_INTERPOLATION_BILINEAR, false);
            }
            return image2;
        });
        BufferedImage image;
        try {
            image = future.get(Settings.settings().WEB.MAX_IMAGE_LOAD_TIME, TimeUnit.SECONDS);
        }
        catch (final InterruptedException | TimeoutException ignored) {
            actor.printError(Caption.of("fawe.web.image.load.timeout", Settings.settings().WEB.MAX_IMAGE_LOAD_TIME));
            return;
        }
        catch (final Throwable t) {
            final Throwable cause = t.getCause();
            if (cause instanceof final FaweException faweException) {
                throw faweException;
            }
            throw new IOException(t.getCause());
        }
        final BlockVector3 pos1 = session.getPlacementPosition(actor);
        final BlockVector3 pos2 = pos1.add(image.getWidth() - 1, 0, image.getHeight() - 1);
        final CuboidRegion region = new CuboidRegion(pos1, pos2);
        final int[] count = { 0 };
        final BufferedImage finalImage = image;
        final RegionVisitor visitor = new RegionVisitor(region, pos -> {
            final int x = pos.getBlockX() - pos1.getBlockX();
            final int z = pos.getBlockZ() - pos1.getBlockZ();
            final int color = finalImage.getRGB(x, z);
            final BlockType block = tu.getNearestBlock(color);
            final int n;
            ++count[n];
            return block != null && editSession.setBlock(pos, block.getDefaultState());
        }, editSession);
        Operations.completeBlindly(visitor);
        actor.print(Caption.of("fawe.worldedit.visitor.visitor.block", editSession.getBlockChangeCount()));
    }
    
    @Command(name = "/ore", desc = "Generates ores")
    @CommandPermissions({ "worldedit.generation.ore" })
    @Logging(Logging.LogMode.PLACEMENT)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public void ore(final Actor actor, final LocalSession session, final EditSession editSession, @Selection final Region region, @Arg(desc = "Mask") final Mask mask, @Arg(desc = "Pattern") final Pattern material, @Arg(desc = "Ore vein size") final int size, @Arg(desc = "Ore vein frequency (number of times to attempt to place ore)", def = { "10" }) final int freq, @Arg(desc = "Ore vein rarity (% chance each attempt is placed)", def = { "100" }) final int rarity, @Arg(desc = "Ore vein min y", def = { "0" }) final int minY, @Arg(desc = "Ore vein max y", def = { "63" }) final int maxY) throws WorldEditException {
        new MaskTraverser(mask).setNewExtent(editSession);
        CommandUtil.checkCommandArgument(minY >= editSession.getMinY(), Caption.of("fawe.error.outside-range-lower", "miny", editSession.getMinY()));
        CommandUtil.checkCommandArgument(maxY <= editSession.getMaxY(), Caption.of("fawe.error.outside-range-upper", "maxy", editSession.getMaxY()));
        CommandUtil.checkCommandArgument(minY < maxY, Caption.of("fawe.error.argument-size-mismatch", "miny", "maxy"));
        editSession.addOre(region, mask, material, size, freq, rarity, minY, maxY);
        actor.print(Caption.of("fawe.worldedit.visitor.visitor.block", editSession.getBlockChangeCount()));
    }
    
    @Command(name = "/blob", aliases = { "/rock" }, desc = "Creates a distorted sphere")
    @Logging(Logging.LogMode.PLACEMENT)
    @CommandPermissions({ "worldedit.generation.blob" })
    public int blobBrush(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "Pattern") final Pattern pattern, @Arg(desc = "size", def = { "5" }) final double size, @Arg(desc = "radius", def = { "5" }) final Vector3 radius, @Arg(name = "roundness", desc = "roundness", def = { "100" }) final double sphericity, @Arg(desc = "double", def = { "30" }) final double frequency, @Arg(desc = "double", def = { "50" }) final double amplitude) throws WorldEditException {
        final double max = MathMan.max(radius.getX(), radius.getY(), radius.getZ());
        this.worldEdit.checkMaxRadius(max);
        final BlockVector3 pos = session.getPlacementPosition(actor);
        final int affected = editSession.makeBlob(pos, pattern, size, frequency / 100.0, amplitude / 100.0, radius.divide(max), sphericity / 100.0);
        if (actor instanceof final Player player) {
            player.findFreePosition();
        }
        actor.print(Caption.of("worldedit.sphere.created", TextComponent.of(affected)));
        return affected;
    }
}
