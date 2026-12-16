// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.command.tool.InvalidToolBindException;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.tool.Tool;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.command.argument.Arguments;
import com.sk89q.worldedit.command.tool.brush.ButcherBrush;
import com.sk89q.worldedit.command.util.CreatureButcher;
import com.sk89q.worldedit.command.tool.brush.GravityBrush;
import com.fastasyncworldedit.core.function.mask.SingleBlockTypeMask;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.command.tool.brush.SnowSmoothBrush;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.sk89q.worldedit.command.tool.brush.SmoothBrush;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.command.tool.brush.ClipboardBrush;
import com.sk89q.worldedit.internal.annotation.ClipboardMask;
import com.fastasyncworldedit.core.command.tool.brush.BrushSettings;
import com.sk89q.worldedit.command.tool.brush.CylinderBrush;
import com.sk89q.worldedit.command.tool.brush.HollowCylinderBrush;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.command.tool.brush.SphereBrush;
import com.fastasyncworldedit.core.command.tool.brush.FallingSphere;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.command.tool.brush.HollowSphereBrush;
import com.sk89q.worldedit.function.LayerFunction;
import com.sk89q.worldedit.function.factory.ApplyLayer;
import com.sk89q.worldedit.function.factory.Snow;
import com.sk89q.worldedit.regions.factory.CylinderRegionFactory;
import com.sk89q.worldedit.function.factory.Paint;
import com.sk89q.worldedit.command.factory.TreeGeneratorFactory;
import com.sk89q.worldedit.util.TreeGenerator;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.factory.Apply;
import com.sk89q.worldedit.command.factory.ReplaceFactory;
import com.sk89q.worldedit.function.factory.Deform;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.command.tool.brush.OperationFactoryBrush;
import com.sk89q.worldedit.util.HandSide;
import com.sk89q.worldedit.regions.factory.RegionFactory;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.Contextual;
import com.sk89q.worldedit.command.tool.BrushTool;
import java.io.DataOutputStream;
import java.io.OutputStream;
import com.fastasyncworldedit.core.internal.io.parallelgzip.ParallelGZIPOutputStream;
import java.io.FileOutputStream;
import java.nio.file.FileSystems;
import com.fastasyncworldedit.core.command.tool.brush.CommandBrush;
import com.fastasyncworldedit.core.command.tool.brush.CopyPastaBrush;
import java.net.URI;
import java.io.FileInputStream;
import java.io.File;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.core.command.tool.brush.FlattenBrush;
import com.sk89q.worldedit.command.util.annotation.Step;
import com.fastasyncworldedit.core.math.heightmap.ScalableHeightMap;
import com.fastasyncworldedit.core.command.tool.brush.ScatterCommand;
import java.util.Collection;
import com.fastasyncworldedit.core.util.StringMan;
import com.fastasyncworldedit.core.command.tool.brush.SplatterBrush;
import com.fastasyncworldedit.core.command.tool.brush.LayerBrush;
import com.sk89q.worldedit.command.util.annotation.PatternList;
import com.sk89q.worldedit.session.ClipboardHolder;
import java.util.List;
import com.fastasyncworldedit.core.extent.clipboard.MultiClipboardHolder;
import com.fastasyncworldedit.core.command.tool.brush.PopulateSchem;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormat;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormats;
import com.fastasyncworldedit.core.command.tool.brush.ScatterBrush;
import com.fastasyncworldedit.core.command.tool.brush.ScatterOverlayBrush;
import com.fastasyncworldedit.core.command.tool.brush.SurfaceSphereBrush;
import java.awt.image.BufferedImage;
import com.fastasyncworldedit.core.command.tool.brush.ImageBrush;
import com.fastasyncworldedit.core.util.image.ImageUtil;
import com.fastasyncworldedit.core.util.MainUtil;
import java.io.IOException;
import java.net.URL;
import java.io.FileNotFoundException;
import com.fastasyncworldedit.core.command.tool.brush.HeightBrush;
import java.io.InputStream;
import com.sk89q.worldedit.EmptyClipboardException;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.fastasyncworldedit.core.command.tool.brush.StencilBrush;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.function.mask.ExistingBlockMask;
import com.fastasyncworldedit.core.command.tool.brush.ShatterBrush;
import com.fastasyncworldedit.core.command.tool.brush.BlobBrush;
import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.math.Vector3;
import com.fastasyncworldedit.core.command.tool.brush.SurfaceSpline;
import com.fastasyncworldedit.core.command.tool.brush.CatenaryBrush;
import com.fastasyncworldedit.core.command.tool.sweep.SweepBrush;
import com.fastasyncworldedit.core.command.tool.brush.SplineBrush;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.entity.Player;
import com.fastasyncworldedit.core.command.tool.brush.LineBrush;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.function.mask.IdMask;
import com.fastasyncworldedit.core.command.tool.brush.RecurseBrush;
import com.sk89q.worldedit.EditSession;
import com.fastasyncworldedit.core.command.tool.brush.CircleBrush;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.command.tool.brush.RaiseBrush;
import com.fastasyncworldedit.core.command.tool.brush.ErodeBrush;
import com.sk89q.worldedit.command.util.CommandPermissions;
import org.enginehub.piston.annotation.Command;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.command.tool.brush.Brush;
import com.fastasyncworldedit.core.command.tool.brush.BlendBall;
import com.fastasyncworldedit.core.function.mask.CachedMask;
import com.sk89q.worldedit.internal.command.CommandUtil;
import org.enginehub.piston.annotation.param.ArgFlag;
import com.sk89q.worldedit.function.mask.Mask;
import org.enginehub.piston.annotation.param.Switch;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.internal.expression.Expression;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class BrushCommands
{
    private final WorldEdit worldEdit;
    private static final Component UNBIND_COMMAND_COMPONENT;
    
    public BrushCommands(final WorldEdit worldEdit) {
        Preconditions.checkNotNull((Object)worldEdit);
        this.worldEdit = worldEdit;
    }
    
    @Command(name = "blendball", aliases = { "bb", "blend" }, desc = "Smooths and blends terrain", descFooter = "Smooths and blends terrain\nPic: https://i.imgur.com/cNUQUkj.png \u2192 https://i.imgur.com/hFOFsNf.png")
    @CommandPermissions({ "worldedit.brush.blendball" })
    public void blendBallBrush(final InjectedValueAccess context, @Arg(desc = "The radius to sample for blending", def = { "5" }) final Expression radius, @Arg(desc = "Minimum difference in frequency to change block", def = { "1" }) final int minFreqDiff, @Switch(name = 'a', desc = "Compare only air vs existing blocks") final boolean onlyAir, @ArgFlag(name = 'm', desc = "Mask to limit blocks being considered", def = { "" }) Mask mask) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        CommandUtil.checkCommandArgument(minFreqDiff >= 0 && minFreqDiff <= 26, "minFreqDiff not in range 0 <= value <= 26");
        if (mask != null && !(mask instanceof CachedMask)) {
            mask = new CachedMask(mask, false);
        }
        this.set(context, new BlendBall(minFreqDiff, onlyAir, (CachedMask)mask), "worldedit.brush.blendball").setSize(radius);
    }
    
    @Command(name = "erode", desc = "Erodes terrain")
    @CommandPermissions({ "worldedit.brush.erode" })
    public void erodeBrush(final InjectedValueAccess context, @Arg(desc = "The radius for eroding", def = { "5" }) final Expression radius, @Arg(desc = "erodeFaces", def = { "2" }) final int erodefaces, @Arg(desc = "erodeRec", def = { "1" }) final int erodeRec, @Arg(desc = "fillFaces", def = { "5" }) final int fillFaces, @Arg(desc = "fillRec", def = { "1" }) final int fillRec) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        this.set(context, new ErodeBrush(erodefaces, erodeRec, fillFaces, fillRec), "worldedit.brush.erode").setSize(radius);
    }
    
    @Command(name = "pull", desc = "Pull terrain towards you")
    @CommandPermissions({ "worldedit.brush.pull" })
    public void pullBrush(final InjectedValueAccess context, @Arg(desc = "The radius to sample for blending", def = { "5" }) final Expression radius, @Arg(desc = "erodeFaces", def = { "6" }) final int erodefaces, @Arg(desc = "erodeRec", def = { "0" }) final int erodeRec, @Arg(desc = "fillFaces", def = { "1" }) final int fillFaces, @Arg(desc = "fillRec", def = { "1" }) final int fillRec) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        this.set(context, new RaiseBrush(erodefaces, erodeRec, fillFaces, fillRec), "worldedit.brush.pull").setSize(radius);
    }
    
    @Command(name = "circle", desc = "Creates a circle, which revolves around your facing direction")
    @CommandPermissions({ "worldedit.brush.sphere" })
    public void circleBrush(final InjectedValueAccess context, @Arg(desc = "Pattern") final Pattern fill, @Arg(desc = "The radius to sample for blending", def = { "5" }) final Expression radius, @Arg(name = "filled", desc = "Whether the circle should be filled", def = { "false" }) final boolean filled) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        this.set(context, new CircleBrush(filled), "worldedit.brush.sphere").setSize(radius).setFill(fill);
    }
    
    @Command(name = "recursive", aliases = { "recurse", "r" }, desc = "Set all connected blocks", descFooter = "Set all connected blocks\nNote: Set a mask to recurse along specific blocks")
    @CommandPermissions({ "worldedit.brush.recursive" })
    public void recursiveBrush(final InjectedValueAccess context, final EditSession editSession, @Arg(desc = "Pattern") final Pattern fill, @Arg(desc = "The radius to sample for blending", def = { "5" }) final Expression radius, @Switch(name = 'd', desc = "Apply in depth first order") final boolean depthFirst) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        this.set(context, new RecurseBrush(depthFirst), "worldedit.brush.recursive").setSize(radius).setFill(fill).setMask(new IdMask(editSession));
    }
    
    @Command(name = "line", aliases = { "l" }, desc = "Create lines")
    @CommandPermissions({ "worldedit.brush.line" })
    public void lineBrush(final InjectedValueAccess context, @Arg(desc = "Pattern") final Pattern fill, @Arg(desc = "The radius to sample for blending", def = { "0" }) final Expression radius, @Switch(name = 'h', desc = "Create only a shell") final boolean shell, @Switch(name = 's', desc = "Selects the clicked point after drawing") final boolean select, @Switch(name = 'f', desc = "Create a flat line") final boolean flat) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        this.set(context, new LineBrush(shell, select, flat), "worldedit.brush.line").setSize(radius).setFill(fill);
    }
    
    @Command(name = "spline", aliases = { "spl", "curve" }, desc = "Join multiple objects together in a curve", descFooter = """
                                                                                                                             Click to select some objects,click the same block twice to connect the objects.
                                                                                                                             Insufficient brush radius, or clicking the the wrong spot will result in undesired shapes. The shapes must be simple lines or loops.
                                                                                                                             Pic1: http://i.imgur.com/CeRYAoV.jpg -> http://i.imgur.com/jtM0jA4.png
                                                                                                                             Pic2: http://i.imgur.com/bUeyc72.png -> http://i.imgur.com/tg6MkcF.pngTutorial: https://www.planetminecraft.com/blog/fawe-tutorial/""")
    @CommandPermissions({ "worldedit.brush.spline" })
    public void splineBrush(final Player player, final InjectedValueAccess context, @Arg(desc = "Pattern") final Pattern fill, @Arg(desc = "The radius to sample for blending", def = { "25" }) final Expression radius) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        player.print(Caption.of("fawe.worldedit.brush.brush.spline", radius));
        this.set(context, new SplineBrush(player), "worldedit.brush.spline").setSize(radius).setFill(fill);
    }
    
    @Command(name = "sweep", aliases = { "sw", "vaesweep" }, desc = "Sweep your clipboard content along a curve", descFooter = """
                                                                                                                               Sweeps your clipboard content along a curve.
                                                                                                                               Define a curve by selecting the individual points with a brush
                                                                                                                               Set [copies] to a value > 0 if you want to have your selection pasted a limited amount of times equally spaced on the curve""")
    @CommandPermissions({ "worldedit.brush.sweep" })
    public void sweepBrush(final Player player, final InjectedValueAccess context, @Arg(desc = "int", def = { "-1" }) final int copies) throws WorldEditException {
        player.print(Caption.of("fawe.worldedit.brush.brush.spline", new Object[0]));
        this.set(context, new SweepBrush(copies), "worldedit.brush.sweep");
    }
    
    @Command(name = "catenary", aliases = { "cat", "gravityline", "saggedline" }, desc = "Create a hanging line between two points")
    @CommandPermissions({ "worldedit.brush.spline" })
    public void catenaryBrush(final InjectedValueAccess context, @Arg(desc = "Pattern") final Pattern fill, @Arg(def = { "1.2" }, desc = "Length of wire compared to distance between points") final double lengthFactor, @Arg(desc = "The radius to sample for blending", def = { "0" }) final Expression radius, @Switch(name = 'h', desc = "Create only a shell") final boolean shell, @Switch(name = 's', desc = "Select the clicked point after drawing") final boolean select, @Switch(name = 'd', desc = "sags the catenary toward the facing direction") final boolean facingDirection) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        this.set(context, new CatenaryBrush(shell, select, facingDirection, lengthFactor), "worldedit.brush.spline").setSize(radius).setFill(fill);
    }
    
    @Command(name = "surfacespline", aliases = { "sspline", "sspl" }, desc = "Draws a spline (curved line) on the surface", descFooter = "Create a spline on the surface\nVideo: https://www.youtube.com/watch?v=CukvVOi4jv8")
    @CommandPermissions({ "worldedit.brush.surfacespline" })
    public void surfaceSpline(final Player player, final InjectedValueAccess context, @Arg(desc = "Pattern") final Pattern fill, @Arg(desc = "The radius to sample for blending", def = { "0" }) final Expression radius, @Arg(desc = "double", def = { "0" }) final double tension, @Arg(desc = "double", def = { "0" }) final double bias, @Arg(desc = "double", def = { "0" }) final double continuity, @Arg(desc = "double", def = { "10" }) final double quality) throws WorldEditException {
        player.print(Caption.of("fawe.worldedit.brush.brush.spline", radius));
        this.worldEdit.checkMaxBrushRadius(radius);
        this.set(context, new SurfaceSpline(tension, bias, continuity, quality), "surfacespline").setSize(radius).setFill(fill);
    }
    
    @Command(name = "rock", aliases = { "blob" }, desc = "Creates a distorted sphere")
    @CommandPermissions({ "worldedit.brush.rock" })
    public void blobBrush(final InjectedValueAccess context, @Arg(desc = "Pattern") final Pattern fill, @Arg(desc = "radii to multiply x,y,z by", def = { "10" }) final Vector3 radius, @Arg(name = "roundness", desc = "roundness", def = { "100" }) final double sphericity, @Arg(desc = "double", def = { "30" }) final double frequency, @Arg(desc = "double", def = { "50" }) final double amplitude) throws WorldEditException {
        final double max = MathMan.max(radius.getX(), radius.getY(), radius.getZ());
        this.worldEdit.checkMaxBrushRadius(max);
        final Brush brush = new BlobBrush(radius.divide(max), frequency / 100.0, amplitude / 100.0, sphericity / 100.0);
        this.set(context, brush, "worldedit.brush.rock").setSize(max).setFill(fill);
    }
    
    @Command(name = "shatter", aliases = { "partition", "split" }, desc = "Creates random lines to break the terrain into pieces", descFooter = "Creates uneven lines separating terrain into multiple pieces\nPic: https://i.imgur.com/2xKsZf2.png")
    @CommandPermissions({ "worldedit.brush.shatter" })
    public void shatterBrush(final EditSession editSession, final InjectedValueAccess context, @Arg(desc = "Pattern") final Pattern fill, @Arg(desc = "The radius to sample for blending", def = { "10" }) final Expression radius, @Arg(desc = "Lines", def = { "10" }) final int count) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        this.set(context, new ShatterBrush(count), "worldedit.brush.shatter").setSize(radius).setFill(fill).setMask(new ExistingBlockMask(editSession));
    }
    
    @Command(name = "stencil", desc = "Use a height map to paint a surface", descFooter = "Use a height map to paint any surface.")
    @CommandPermissions({ "worldedit.brush.stencil" })
    public void stencilBrush(final Player player, final LocalSession session, final InjectedValueAccess context, @Arg(desc = "Pattern") final Pattern fill, @Arg(desc = "Expression", def = { "5" }) final Expression radius, @Arg(desc = "String", def = { "" }) final String image, @Arg(def = { "0" }, desc = "rotation") final int rotation, @Arg(desc = "double", def = { "1" }) final double yscale, @Switch(name = 'w', desc = "Apply at maximum saturation") final boolean onlyWhite, @Switch(name = 'r', desc = "Apply random rotation") final boolean randomRotate) throws WorldEditException, FileNotFoundException {
        this.worldEdit.checkMaxBrushRadius(radius);
        final InputStream stream = this.getHeightmapStream(image);
        final int minY = player.getWorld().getMinY();
        final int maxY = player.getWorld().getMaxY();
        HeightBrush brush;
        try {
            brush = new StencilBrush(stream, rotation, yscale, onlyWhite, "#clipboard".equalsIgnoreCase(image) ? session.getClipboard().getClipboard() : null, minY, maxY);
        }
        catch (final EmptyClipboardException ignored) {
            brush = new StencilBrush(stream, rotation, yscale, onlyWhite, null, minY, maxY);
        }
        if (randomRotate) {
            brush.setRandomRotate(true);
        }
        this.set(context, brush, "worldedit.brush.stencil").setSize(radius).setFill(fill);
    }
    
    @Command(name = "image", desc = "Use a height map to paint a surface", descFooter = "Use a height map to paint any surface.\n")
    @CommandPermissions({ "worldedit.brush.image" })
    public void imageBrush(final LocalSession session, final InjectedValueAccess context, @Arg(desc = "Image URL (imgur only)") final String imageURL, @Arg(desc = "The size of the brush", def = { "5" }) final Expression radius, @Arg(def = { "1" }, desc = "scale height") final double yscale, @Switch(name = 'a', desc = "Use image Alpha") boolean alpha, @Switch(name = 'f', desc = "Blend the image with existing terrain") final boolean fadeOut) throws WorldEditException, IOException {
        final URL url = new URL(imageURL);
        if (!url.getHost().equalsIgnoreCase("i.imgur.com")) {
            throw new IOException("Only i.imgur.com links are allowed!");
        }
        final BufferedImage image = MainUtil.readImage(url);
        this.worldEdit.checkMaxBrushRadius(radius);
        if (yscale != 1.0) {
            ImageUtil.scaleAlpha(image, yscale);
            alpha = true;
        }
        if (fadeOut) {
            ImageUtil.fadeAlpha(image);
            alpha = true;
        }
        final ImageBrush brush = new ImageBrush(image, session, alpha);
        this.set(context, brush, "worldedit.brush.image").setSize(radius);
    }
    
    @Command(name = "surface", aliases = { "surf" }, desc = "Use a height map to paint a surface", descFooter = "Use a height map to paint any surface.")
    @CommandPermissions({ "worldedit.brush.surface" })
    public void surfaceBrush(final InjectedValueAccess context, @Arg(desc = "Pattern") final Pattern fill, @Arg(desc = "Expression", def = { "5" }) final Expression radius) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        this.set(context, new SurfaceSphereBrush(), "worldedit.brush.surface").setFill(fill).setSize(radius);
    }
    
    @Command(name = "scatter", desc = "Scatter a pattern on a surface", descFooter = "Set a number of blocks randomly on a surface each a certain distance apart.\nVideo: https://youtu.be/RPZIaTbqoZw?t=34s")
    @CommandPermissions({ "worldedit.brush.scatter" })
    public void scatterBrush(final InjectedValueAccess context, @Arg(desc = "Pattern") final Pattern fill, @Arg(desc = "radius", def = { "5" }) final Expression radius, @Arg(desc = "points", def = { "5" }) final double points, @Arg(desc = "distance", def = { "1" }) final double distance, @Switch(name = 'o', desc = "Overlay the block") final boolean overlay) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        Brush brush;
        if (overlay) {
            brush = new ScatterOverlayBrush((int)points, (int)distance);
        }
        else {
            brush = new ScatterBrush((int)points, (int)distance);
        }
        this.set(context, brush, "worldedit.brush.scatter").setSize(radius).setFill(fill);
    }
    
    @Command(name = "populateschematic", aliases = { "populateschem", "popschem", "pschem", "ps" }, desc = "Scatter a schematic on a surface")
    @CommandPermissions({ "worldedit.brush.populateschematic" })
    public void scatterSchemBrush(final Player player, final InjectedValueAccess context, @Arg(desc = "Mask") final Mask mask, @Arg(name = "clipboard", desc = "Clipboard uri") final String clipboardStr, @Arg(desc = "Expression", def = { "30" }) final Expression radius, @Arg(desc = "double", def = { "50" }) final double density, @Switch(name = 'r', desc = "Apply random rotation") final boolean rotate) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        try {
            final MultiClipboardHolder clipboards = ClipboardFormats.loadAllFromInput(player, clipboardStr, null, true);
            if (clipboards == null) {
                player.print(Caption.of("fawe.error.schematic.not.found", clipboardStr));
                return;
            }
            final List<ClipboardHolder> holders = clipboards.getHolders();
            if (holders == null) {
                player.print(Caption.of("fawe.error.schematic.not.found", clipboardStr));
                return;
            }
            this.set(context, new PopulateSchem(mask, holders, (int)density, rotate), "worldedit.brush.populateschematic").setSize(radius);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Command(name = "layer", desc = "Replaces terrain with a layer.", descFooter = """
                                                                                   Replaces terrain with a layer.
                                                                                   Example: /br layer 5 oak_planks,orange_stained_glass,magenta_stained_glass,black_wool - Places several layers on a surface
                                                                                   Pic: https://i.imgur.com/XV0vYoX.png""")
    @CommandPermissions({ "worldedit.brush.layer" })
    public void surfaceLayer(final InjectedValueAccess context, @Arg(desc = "Expression") final Expression radius, @PatternList @Arg(desc = "List of comma-separated patterns") final List<Pattern> patternLayers) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        this.set(context, new LayerBrush(patternLayers.toArray(new Pattern[0])), "worldedit.brush.layer").setSize(radius);
    }
    
    @Command(name = "splatter", desc = "Splatter a pattern on a surface", descFooter = """
                                                                                       Sets a bunch of blocks randomly on a surface.
                                                                                       Pic: https://i.imgur.com/hMD29oO.png
                                                                                       Example: /br splatter stone,dirt 30 15
                                                                                       Note: The seeds define how many splotches there are, recursion defines how large, solid defines whether the pattern is applied per seed, else per block.""")
    @CommandPermissions({ "worldedit.brush.splatter" })
    public void splatterBrush(final InjectedValueAccess context, @Arg(desc = "Pattern") final Pattern fill, @Arg(desc = "Expression", def = { "5" }) final Expression radius, @Arg(desc = "double", def = { "1" }) final double points, @Arg(desc = "double", def = { "5" }) final double recursion, @Arg(desc = "boolean", def = { "true" }) final boolean solid) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        this.set(context, new SplatterBrush((int)points, (int)recursion, solid), "worldedit.brush.splatter").setSize(radius).setFill(fill);
    }
    
    @Command(name = "scattercommand", aliases = { "scattercmd", "scmd", "scommand" }, desc = "Run commands at random points on a surface", descFooter = """
                                                                                                                                                        Run commands at random points on a surface
                                                                                                                                                         - Your selection will be expanded to the specified size around each point
                                                                                                                                                         - Placeholders: {x}, {y}, {z}, {world}, {size}""")
    @CommandPermissions({ "worldedit.brush.scattercommand" })
    public void scatterCommandBrush(final Player player, final InjectedValueAccess context, @Arg(desc = "The minimum distance between each point") final Expression radius, @Arg(desc = "double", def = { "1" }) final double points, @Arg(desc = "double", def = { "1" }) final double distance, @Arg(desc = "List of comma-separated commands") final List<String> commandStr, @Switch(name = 'p', desc = "Show any printed output") final boolean print) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        this.set(context, new ScatterCommand((int)points, (int)distance, StringMan.join(commandStr, " "), print), "worldedit.brush.scattercommand").setSize(radius);
    }
    
    @Command(name = "height", aliases = { "heightmap" }, desc = "Raise or lower terrain using a heightmap", descFooter = """
                                                                                                                         This brush raises and lowers land.
                                                                                                                         Note: Use a negative yscale to reduce height
                                                                                                                         Snow Pic: https://i.imgur.com/Hrzn0I4.png""")
    @CommandPermissions({ "worldedit.brush.height" })
    public void heightBrush(final Player player, final LocalSession session, @Arg(desc = "Expression", def = { "5" }) final Expression radius, @Arg(desc = "double", def = { "1" }) final double yscale, @Arg(desc = "String", def = { "" }) final String image, @Arg(def = { "0" }, desc = "rotation") final int rotation, @Switch(name = 'r', desc = "Random off-axis rotation") final boolean randomRotate, @Switch(name = 'l', desc = "Work on snow layers") final boolean layers, @Switch(name = 's', desc = "Disable smoothing") final boolean dontSmooth, final InjectedValueAccess context) throws WorldEditException, FileNotFoundException {
        this.terrainBrush(player, session, radius, image, rotation, yscale, false, randomRotate, layers, !dontSmooth, ScalableHeightMap.Shape.CONE, context);
    }
    
    @Command(name = "cliff", aliases = { "flatcylinder" }, desc = "Cliff brush", descFooter = "This brush flattens terrain and creates cliffs.")
    @CommandPermissions({ "worldedit.brush.height" })
    public void cliffBrush(final Player player, final LocalSession session, @Arg(desc = "Expression", def = { "5" }) final Expression radius, @Arg(desc = "String", def = { "" }) final String image, @Step(90.0) @Arg(def = { "0" }, desc = "rotation") final int rotation, @Arg(desc = "double", def = { "1" }) final double yscale, @Switch(name = 'r', desc = "Enables random off-axis rotation") final boolean randomRotate, @Switch(name = 'l', desc = "Will work on snow layers") final boolean layers, @Switch(name = 's', desc = "Disables smoothing") final boolean dontSmooth, final InjectedValueAccess context) throws WorldEditException, FileNotFoundException {
        this.terrainBrush(player, session, radius, image, rotation, yscale, true, randomRotate, layers, !dontSmooth, ScalableHeightMap.Shape.CYLINDER, context);
    }
    
    @Command(name = "flatten", aliases = { "flatmap", "flat" }, desc = "This brush raises or lowers land towards the clicked point")
    @CommandPermissions({ "worldedit.brush.height" })
    public void flattenBrush(final Player player, final LocalSession session, @Arg(desc = "Expression", def = { "5" }) final Expression radius, @Arg(desc = "String", def = { "" }) final String image, @Step(90.0) @Arg(def = { "0" }, desc = "rotation") final int rotation, @Arg(desc = "double", def = { "1" }) final double yscale, @Switch(name = 'r', desc = "Enables random off-axis rotation") final boolean randomRotate, @Switch(name = 'l', desc = "Will work on snow layers") final boolean layers, @Switch(name = 's', desc = "Disables smoothing") final boolean dontSmooth, final InjectedValueAccess context) throws WorldEditException, FileNotFoundException {
        this.terrainBrush(player, session, radius, image, rotation, yscale, true, randomRotate, layers, !dontSmooth, ScalableHeightMap.Shape.CONE, context);
    }
    
    private void terrainBrush(final Player player, final LocalSession session, final Expression radius, final String image, final int rotation, final double yscale, final boolean flat, final boolean randomRotate, final boolean layers, final boolean smooth, final ScalableHeightMap.Shape shape, final InjectedValueAccess context) throws WorldEditException, FileNotFoundException {
        this.worldEdit.checkMaxBrushRadius(radius);
        final InputStream stream = this.getHeightmapStream(image);
        final int minY = player.getWorld().getMinY();
        final int maxY = player.getWorld().getMaxY();
        HeightBrush brush;
        if (flat) {
            try {
                brush = new FlattenBrush(stream, rotation, yscale, layers, smooth, "#clipboard".equalsIgnoreCase(image) ? session.getClipboard().getClipboard() : null, shape, minY, maxY);
            }
            catch (final EmptyClipboardException ignored) {
                brush = new FlattenBrush(stream, rotation, yscale, layers, smooth, null, shape, minY, maxY);
            }
        }
        else {
            try {
                brush = new HeightBrush(stream, rotation, yscale, layers, smooth, "#clipboard".equalsIgnoreCase(image) ? session.getClipboard().getClipboard() : null, minY, maxY);
            }
            catch (final EmptyClipboardException ignored) {
                brush = new HeightBrush(stream, rotation, yscale, layers, smooth, null, minY, maxY);
            }
        }
        if (randomRotate) {
            brush.setRandomRotate(true);
        }
        this.set(context, brush, "worldedit.brush.height").setSize(radius);
    }
    
    private InputStream getHeightmapStream(final String filename) throws FileNotFoundException {
        if (filename == null || "none".equalsIgnoreCase(filename)) {
            return null;
        }
        final String filenamePng = filename.endsWith(".png") ? filename : (filename + ".png");
        final File file = new File(Fawe.platform().getDirectory(), Settings.settings().PATHS.HEIGHTMAP + File.separator + filenamePng);
        if (file.exists()) {
            return new FileInputStream(file);
        }
        final URI uri = ImageUtil.getImageURI(filename);
        return ImageUtil.getInputStream(uri);
    }
    
    @Command(name = "copypaste", aliases = { "cp", "copypasta" }, desc = "Copy Paste brush", descFooter = """
                                                                                                          Left click the base of an object to copy.
                                                                                                          Right click to paste
                                                                                                          Note: Works well with the clipboard scroll action
                                                                                                          Video: https://www.youtube.com/watch?v=RPZIaTbqoZw""")
    @CommandPermissions({ "worldedit.brush.copy" })
    public void copy(final Player player, final LocalSession session, final InjectedValueAccess context, @Arg(desc = "Expression", def = { "5" }) final Expression radius, @Switch(name = 'r', desc = "Apply random rotation on paste") final boolean randomRotate, @Switch(name = 'a', desc = "Apply auto view based rotation on paste") final boolean autoRotate) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        player.print(Caption.of("fawe.worldedit.brush.brush.copy", radius));
        this.set(context, new CopyPastaBrush(player, session, randomRotate, autoRotate), "worldedit.brush.copy").setSize(radius);
    }
    
    @Command(name = "command", aliases = { "cmd" }, desc = "Command brush", descFooter = """
                                                                                         Run the commands at the clicked position.
                                                                                          - Your selection will be expanded to the specified size around each point
                                                                                          - Placeholders: {x}, {y}, {z}, {world}, {size}""")
    @CommandPermissions({ "worldedit.brush.command" })
    public void command(final InjectedValueAccess context, @Arg(desc = "Expression") final Expression radius, @Arg(desc = "Command to run") final List<String> input) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        final String cmd = StringMan.join(input, " ");
        this.set(context, new CommandBrush(cmd), "worldedit.brush.command").setSize(radius);
    }
    
    @Command(name = "savebrush", aliases = { "save" }, desc = "Save your current brush")
    @CommandPermissions({ "worldedit.brush.save" })
    public void saveBrush(final Player player, final LocalSession session, @Arg(desc = "String name") String name, @Switch(name = 'g', desc = "Save the brush globally") boolean root) throws WorldEditException, IOException {
        final BrushTool tool = session.getBrushTool(player);
        if (tool != null) {
            root |= name.startsWith("../");
            name = FileSystems.getDefault().getPath(name, new String[0]).getFileName().toString();
            final File folder = MainUtil.getFile(Fawe.platform().getDirectory(), "brushes");
            name = (name.endsWith(".jsgz") ? name : (name + ".jsgz"));
            File file;
            if (root && player.hasPermission("worldedit.brush.save.other")) {
                file = new File(folder, name);
            }
            else {
                file = new File(folder, player.getUniqueId() + File.separator + name);
            }
            final File parent = file.getParentFile();
            if (!parent.exists()) {
                parent.mkdirs();
            }
            file.createNewFile();
            try (final DataOutputStream out = new DataOutputStream(new ParallelGZIPOutputStream(new FileOutputStream(file)))) {
                out.writeUTF(tool.toString());
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            player.print(Caption.of("fawe.worldedit.schematic.schematic.saved", name));
        }
        else {
            player.print(Caption.of("fawe.worldedit.brush.brush.none", new Object[0]));
        }
    }
    
    @Command(name = "/listbrush", desc = "List saved brushes", descFooter = "List all brushes in the brush directory")
    @CommandPermissions({ "worldedit.brush.list" })
    public void list(final Actor actor, final InjectedValueAccess args, @ArgFlag(name = 'p', desc = "Prints the requested page", def = { "0" }) final int page) throws WorldEditException {
        final String baseCmd = "/brush loadbrush";
        final File dir = MainUtil.getFile(Fawe.platform().getDirectory(), "brushes");
    }
    
    static void setOperationBasedBrush(final Player player, final LocalSession session, final Expression radius, final Contextual<? extends Operation> factory, final RegionFactory shape, final String permission) throws WorldEditException {
        WorldEdit.getInstance().checkMaxBrushRadius(radius);
        final BrushTool tool = session.getBrushTool(player.getItemInHand(HandSide.MAIN_HAND).getType());
        tool.setSize(radius);
        tool.setFill(null);
        tool.setBrush(new OperationFactoryBrush(factory, shape, session), permission);
        player.print(Caption.of("worldedit.brush.operation.equip", TextComponent.of(factory.toString())));
        ToolCommands.sendUnbindInstruction(player, BrushCommands.UNBIND_COMMAND_COMPONENT);
    }
    
    @Command(name = "deform", desc = "Deform brush, applies an expression to an area")
    @CommandPermissions({ "worldedit.brush.deform" })
    public void deform(final Player player, final LocalSession localSession, @Arg(desc = "The shape of the region") final RegionFactory shape, @Arg(desc = "The size of the brush", def = { "5" }) final double radius, @Arg(desc = "Expression to apply", def = { "y-=0.2" }) final String expression, @Switch(name = 'r', desc = "Use the game's coordinate origin") final boolean useRawCoords, @Switch(name = 'o', desc = "Use the placement position as the origin") final boolean usePlacement) throws WorldEditException {
        final Deform deform = new Deform(expression);
        if (useRawCoords) {
            deform.setMode(Deform.Mode.RAW_COORD);
        }
        else if (usePlacement) {
            deform.setMode(Deform.Mode.OFFSET);
            deform.setOffset(localSession.getPlacementPosition(player).toVector3());
        }
        setOperationBasedBrush(player, localSession, radius, deform, shape, "worldedit.brush.deform");
    }
    
    @Command(name = "set", desc = "Set brush, sets all blocks in the area")
    @CommandPermissions({ "worldedit.brush.set" })
    public void set(final Player player, final LocalSession localSession, @Arg(desc = "The shape of the region") final RegionFactory shape, @Arg(desc = "The size of the brush", def = { "5" }) final Expression radius, @Arg(desc = "The pattern of blocks to set") final Pattern pattern) throws WorldEditException {
        setOperationBasedBrush(player, localSession, radius, new Apply(new ReplaceFactory(pattern)), shape, "worldedit.brush.set");
    }
    
    @Command(name = "forest", desc = "Forest brush, creates a forest in the area")
    @CommandPermissions({ "worldedit.brush.forest" })
    public void forest(final Player player, final LocalSession localSession, @Arg(desc = "The shape of the region") final RegionFactory shape, @Arg(desc = "The size of the brush", def = { "5" }) final Expression radius, @Arg(desc = "The density of the brush", def = { "20" }) final double density, @Arg(desc = "The type of tree to use") final TreeGenerator.TreeType type) throws WorldEditException {
        setOperationBasedBrush(player, localSession, radius, new Paint(new TreeGeneratorFactory(type), density / 100.0), shape, "worldedit.brush.forest");
    }
    
    @Command(name = "raise", desc = "Raise brush, raise all blocks by one")
    @CommandPermissions({ "worldedit.brush.raise" })
    public void raise(final Player player, final LocalSession localSession, @Arg(desc = "The shape of the region") final RegionFactory shape, @Arg(desc = "The size of the brush", def = { "5" }) final Expression radius) throws WorldEditException {
        setOperationBasedBrush(player, localSession, radius, new Deform("y-=1", Deform.Mode.RAW_COORD), shape, "worldedit.brush.raise");
    }
    
    @Command(name = "lower", desc = "Lower brush, lower all blocks by one")
    @CommandPermissions({ "worldedit.brush.lower" })
    public void lower(final Player player, final LocalSession localSession, @Arg(desc = "The shape of the region") final RegionFactory shape, @Arg(desc = "The size of the brush", def = { "5" }) final Expression radius) throws WorldEditException {
        setOperationBasedBrush(player, localSession, radius, new Deform("y+=1", Deform.Mode.RAW_COORD), shape, "worldedit.brush.lower");
    }
    
    @Command(name = "snow", desc = "Snow brush, sets snow in the area")
    @CommandPermissions({ "worldedit.brush.snow" })
    public void snow(final Player player, final LocalSession localSession, @Arg(desc = "The shape of the region") RegionFactory shape, @Arg(desc = "The size of the brush", def = { "5" }) final double radius, @Switch(name = 's', desc = "Whether to stack snow") final boolean stack) throws WorldEditException {
        if (shape instanceof CylinderRegionFactory) {
            shape = new CylinderRegionFactory(radius);
        }
        setOperationBasedBrush(player, localSession, radius, new ApplyLayer(new Snow(stack)), shape, "worldedit.brush.snow");
    }
    
    @Command(name = "sphere", aliases = { "s" }, desc = "Choose the sphere brush")
    @CommandPermissions({ "worldedit.brush.sphere" })
    public void sphereBrush(final Player player, final InjectedValueAccess context, @Arg(desc = "The pattern of blocks to set") final Pattern pattern, @Arg(desc = "The radius of the sphere", def = { "2" }) final Expression radius, @Switch(name = 'h', desc = "Create hollow spheres instead") final boolean hollow, @Switch(name = 'f', desc = "Create falling spheres instead") boolean falling) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        Brush brush;
        if (hollow) {
            brush = new HollowSphereBrush();
        }
        else {
            if (pattern instanceof final BlockStateHolder blockStateHolder) {
                final BlockType type = blockStateHolder.getBlockType();
                final String id = type.getId();
                switch (id) {
                    case "minecraft:sand":
                    case "minecraft:gravel": {
                        player.print(Caption.of("fawe.worldedit.brush.brush.try.other", new Object[0]));
                        falling = true;
                        break;
                    }
                }
            }
            if (falling) {
                brush = new FallingSphere();
            }
            else {
                brush = new SphereBrush();
            }
        }
        this.set(context, brush, "worldedit.brush.sphere").setSize(radius).setFill(pattern);
    }
    
    @Command(name = "cylinder", aliases = { "cyl", "c" }, desc = "Choose the cylinder brush")
    @CommandPermissions({ "worldedit.brush.cylinder" })
    public void cylinderBrush(final InjectedValueAccess context, @Arg(desc = "The pattern of blocks to set") final Pattern pattern, @Arg(desc = "The radius of the cylinder", def = { "2" }) final Expression radius, @Arg(desc = "The height of the cylinder", def = { "1" }) final int height, @Arg(desc = "The thickness of the cylinder. Requires -h switch be given. 0 creates a standard hollow cylinder.", def = { "0" }) final double thickness, @Switch(name = 'h', desc = "Create hollow cylinders instead") final boolean hollow) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        this.worldEdit.checkMaxBrushRadius(height);
        BrushSettings settings;
        if (hollow) {
            settings = this.set(context, new HollowCylinderBrush(height, thickness), "worldedit.brush.cylinder");
        }
        else {
            settings = this.set(context, new CylinderBrush(height), "worldedit.brush.cylinder");
        }
        settings.setSize(radius).setFill(pattern);
    }
    
    @Command(name = "clipboard", desc = "@Deprecated use instead: `/br copypaste`)", descFooter = "Choose the clipboard brush.\nWithout the -o flag, the paste will appear centered at the target location. With the flag, then the paste will appear relative to where you had stood relative to the copied area when you copied it.")
    @Deprecated
    @CommandPermissions({ "worldedit.brush.clipboard" })
    public void clipboardBrush(final Player player, final LocalSession session, @Switch(name = 'a', desc = "Don't paste air from the clipboard") final boolean ignoreAir, @Switch(name = 'o', desc = "Paste starting at the target location, instead of centering on it") final boolean usingOrigin, @Switch(name = 'e', desc = "Paste entities if available") final boolean pasteEntities, @Switch(name = 'b', desc = "Paste biomes if available") final boolean pasteBiomes, @ClipboardMask @ArgFlag(name = 'm', desc = "Skip blocks matching this mask in the clipboard") final Mask sourceMask, final InjectedValueAccess context) throws WorldEditException {
        final ClipboardHolder holder = session.getClipboard();
        final Clipboard clipboard = holder.getClipboard();
        final ClipboardHolder newHolder = new ClipboardHolder(clipboard);
        newHolder.setTransform(holder.getTransform());
        final BlockVector3 size = clipboard.getDimensions();
        this.worldEdit.checkMaxBrushRadius(size.getBlockX() / 2.0 - 1.0);
        this.worldEdit.checkMaxBrushRadius(size.getBlockY() / 2.0 - 1.0);
        this.worldEdit.checkMaxBrushRadius(size.getBlockZ() / 2.0 - 1.0);
        this.set(context, new ClipboardBrush(newHolder, ignoreAir, usingOrigin, pasteEntities, pasteBiomes, sourceMask), "worldedit.brush.clipboard");
    }
    
    @Command(name = "smooth", desc = "Choose the terrain softener brush", descFooter = "Example: '/brush smooth 2 4 grass_block,dirt,stone'")
    @CommandPermissions({ "worldedit.brush.smooth" })
    public void smoothBrush(final Player player, final LocalSession session, @Arg(desc = "The radius to sample for softening", def = { "2" }) final Expression radius, @Arg(desc = "The number of iterations to perform", def = { "4" }) int iterations, @Arg(desc = "The mask of blocks to use for the heightmap", def = { "" }) final Mask mask, final InjectedValueAccess context) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        final FaweLimit limit = Settings.settings().getLimit(player);
        iterations = Math.min(limit.MAX_ITERATIONS, iterations);
        this.set(context, new SmoothBrush(iterations, mask), "worldedit.brush.smooth").setSize(radius);
        player.print(Caption.of("worldedit.brush.smooth.equip", radius, iterations, Caption.of("worldedit.brush.smooth." + ((mask == null) ? "no" : "") + "filter", new Object[0])));
    }
    
    @Command(name = "snowsmooth", desc = "Choose the snow terrain softener brush", descFooter = "Example: '/brush snowsmooth 5 1 -l 3'")
    @CommandPermissions({ "worldedit.brush.snowsmooth" })
    public void snowSmoothBrush(final Player player, final LocalSession session, @Arg(desc = "The radius to sample for softening", def = { "2" }) final Expression radius, @Arg(desc = "The number of iterations to perform", def = { "1" }) int iterations, @ArgFlag(name = 'l', desc = "The number of snow blocks under snow", def = { "1" }) final int snowBlockCount, @ArgFlag(name = 'm', desc = "The mask of blocks to use for the heightmap") final Mask mask, final InjectedValueAccess context) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        final FaweLimit limit = Settings.settings().getLimit(player);
        iterations = Math.min(limit.MAX_ITERATIONS, iterations);
        this.set(context, new SnowSmoothBrush(iterations, mask), "worldedit.brush.snowsmooth").setSize(radius);
        player.print(Caption.of("worldedit.brush.smooth.equip", radius, iterations, Caption.of("worldedit.brush.smooth." + ((mask == null) ? "no" : "") + "filter", new Object[0])));
    }
    
    @Command(name = "extinguish", aliases = { "ex" }, desc = "Shortcut fire extinguisher brush")
    @CommandPermissions({ "worldedit.brush.ex" })
    public void extinguishBrush(final InjectedValueAccess context, final EditSession editSession, @Arg(desc = "The radius to extinguish", def = { "5" }) final Expression radius) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        this.set(context, new SphereBrush(), "worldedit.brush.ex").setSize(radius).setFill(BlockTypes.AIR.getDefaultState()).setMask(new SingleBlockTypeMask(editSession, BlockTypes.FIRE));
    }
    
    @Command(name = "gravity", aliases = { "grav" }, desc = "Gravity brush, simulates the effect of gravity")
    @CommandPermissions({ "worldedit.brush.gravity" })
    public void gravityBrush(final InjectedValueAccess context, @Arg(desc = "The radius to apply gravity in", def = { "5" }) final Expression radius, @Switch(name = 'h', desc = "Affect blocks starting at max Y, rather than the target location Y + radius") final boolean fromMaxY) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        this.set(context, new GravityBrush(fromMaxY), "worldedit.brush.gravity").setSize(radius);
    }
    
    @Command(name = "butcher", aliases = { "kill" }, desc = "Butcher brush, kills mobs within a radius")
    @CommandPermissions({ "worldedit.brush.butcher" })
    public void butcherBrush(final Player player, final LocalSession session, @Arg(desc = "Radius to kill mobs in", def = { "5" }) final Expression radius, @Switch(name = 'p', desc = "Also kill pets") final boolean killPets, @Switch(name = 'n', desc = "Also kill NPCs") final boolean killNpcs, @Switch(name = 'g', desc = "Also kill golems") final boolean killGolems, @Switch(name = 'a', desc = "Also kill animals") final boolean killAnimals, @Switch(name = 'b', desc = "Also kill ambient mobs") final boolean killAmbient, @Switch(name = 't', desc = "Also kill mobs with name tags") final boolean killWithName, @Switch(name = 'f', desc = "Also kill all friendly mobs (Applies the flags `-abgnpt`)") final boolean killFriendly, @Switch(name = 'r', desc = "Also destroy armor stands") final boolean killArmorStands, @Switch(name = 'w', desc = "Also kill water mobs") final boolean killWater, final InjectedValueAccess context) throws WorldEditException {
        this.worldEdit.checkMaxBrushRadius(radius);
        final CreatureButcher flags = new CreatureButcher(player);
        flags.or(191, killFriendly);
        flags.or(1, killPets, "worldedit.butcher.pets");
        flags.or(2, killNpcs, "worldedit.butcher.npcs");
        flags.or(8, killGolems, "worldedit.butcher.golems");
        flags.or(4, killAnimals, "worldedit.butcher.animals");
        flags.or(16, killAmbient, "worldedit.butcher.ambient");
        flags.or(32, killWithName, "worldedit.butcher.tagged");
        flags.or(64, killArmorStands, "worldedit.butcher.armorstands");
        flags.or(128, killWater, "worldedit.butcher.water");
        this.set(context, new ButcherBrush(flags), "worldedit.brush.butcher").setSize(radius);
    }
    
    public BrushSettings process(final Player player, final Arguments arguments, final BrushSettings settings) throws WorldEditException {
        final LocalSession session = this.worldEdit.getSessionManager().get(player);
        session.setTool(player, null);
        final BrushTool tool = session.getBrushTool(player);
        if (tool != null) {
            tool.setPrimary(settings);
            tool.setSecondary(settings);
            player.print(Caption.of("fawe.worldedit.brush.brush.equipped", arguments.get().split(" ")[1]));
            ToolCommands.sendUnbindInstruction(player, BrushCommands.UNBIND_COMMAND_COMPONENT);
        }
        return settings;
    }
    
    public BrushSettings set(final InjectedValueAccess context, final Brush brush, final String permission) throws InvalidToolBindException {
        final Player player = context.injectedValue((Key<Player>)Key.of((Class<T>)Player.class)).orElseThrow(() -> new IllegalStateException("No player"));
        final LocalSession session = player.getSession();
        BrushSettings bs = new BrushSettings();
        final BrushTool tool = session.getBrushTool(player, false);
        if (tool != null) {
            final BrushSettings currentContext = tool.getContext();
            if (currentContext != null) {
                final Brush currentBrush = currentContext.getBrush();
                if (currentBrush != null && currentBrush.getClass() == brush.getClass()) {
                    bs = currentContext;
                }
            }
        }
        final Arguments arguments = context.injectedValue((Key<Arguments>)Key.of((Class<T>)Arguments.class)).orElse(null);
        if (arguments != null) {
            final String args = arguments.get();
            bs.addSetting(BrushSettings.SettingType.BRUSH, args.substring(args.indexOf(32) + 1));
        }
        bs.addPermission(permission);
        bs.setBrush(brush);
        return this.process(player, arguments, bs);
    }
    
    static void setOperationBasedBrush(final Player player, final LocalSession session, final double radius, final Contextual<? extends Operation> factory, final RegionFactory shape, final String permission) throws WorldEditException {
        WorldEdit.getInstance().checkMaxBrushRadius(radius);
        final BrushTool tool = session.getBrushTool(player.getItemInHand(HandSide.MAIN_HAND).getType());
        tool.setSize(radius);
        tool.setFill(null);
        tool.setBrush(new OperationFactoryBrush(factory, shape, session), permission);
        player.print(Caption.of("worldedit.brush.operation.equip", TextComponent.of(factory.toString())));
        ToolCommands.sendUnbindInstruction(player, BrushCommands.UNBIND_COMMAND_COMPONENT);
    }
    
    static {
        UNBIND_COMMAND_COMPONENT = ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder("/brush unbind")).clickEvent(ClickEvent.suggestCommand("/brush unbind"))).build();
    }
}
