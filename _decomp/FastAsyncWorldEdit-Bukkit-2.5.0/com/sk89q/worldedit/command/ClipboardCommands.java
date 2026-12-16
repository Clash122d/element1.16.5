// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.fastasyncworldedit.core.extent.clipboard.DiskOptimizedClipboard;
import com.sk89q.worldedit.internal.annotation.Direction;
import com.sk89q.worldedit.math.transform.AffineTransform;
import com.fastasyncworldedit.core.event.extent.PasteEvent;
import com.sk89q.worldedit.math.Vector3;
import java.util.List;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.Collection;
import com.google.common.collect.Lists;
import com.sk89q.worldedit.internal.annotation.ClipboardMask;
import com.sk89q.worldedit.regions.RegionSelector;
import com.sk89q.worldedit.regions.selector.CuboidRegionSelector;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardWriter;
import com.sk89q.worldedit.math.transform.Transform;
import java.net.URL;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormat;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.fastasyncworldedit.core.FaweAPI;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.util.ImgurUtility;
import com.fastasyncworldedit.core.internal.io.FastByteArrayOutputStream;
import com.sk89q.worldedit.extent.clipboard.io.BuiltInClipboardFormat;
import java.util.UUID;
import java.util.Iterator;
import java.io.IOException;
import java.nio.file.Files;
import java.util.zip.ZipEntry;
import com.fastasyncworldedit.core.util.MainUtil;
import java.util.zip.ZipOutputStream;
import java.util.Set;
import java.io.OutputStream;
import com.fastasyncworldedit.core.util.task.RunnableVal;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.extent.clipboard.URIClipboardHolder;
import java.net.URI;
import java.io.File;
import java.util.HashSet;
import com.fastasyncworldedit.core.extent.clipboard.MultiClipboardHolder;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormats;
import com.sk89q.worldedit.command.util.Logging;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.block.BlockReplace;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.configuration.Caption;
import com.fastasyncworldedit.core.extent.clipboard.ReadOnlyClipboard;
import com.sk89q.worldedit.command.util.annotation.Confirm;
import com.sk89q.worldedit.command.util.annotation.Preload;
import com.sk89q.worldedit.command.util.CommandPermissions;
import org.enginehub.piston.annotation.Command;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.function.Consumer;
import java.util.Objects;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.fastasyncworldedit.core.util.MaskTraverser;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.function.mask.MaskIntersection;
import com.sk89q.worldedit.function.mask.RegionMask;
import com.sk89q.worldedit.regions.RegionIntersection;
import com.sk89q.worldedit.regions.NullRegion;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.operation.ForwardExtentCopy;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.fastasyncworldedit.core.FaweCache;
import org.enginehub.piston.annotation.param.ArgFlag;
import com.sk89q.worldedit.function.mask.Mask;
import org.enginehub.piston.annotation.param.Switch;
import com.sk89q.worldedit.internal.annotation.Selection;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class ClipboardCommands
{
    private void checkRegionBounds(final Region region, final LocalSession session) throws MaxChangedBlocksException {
        final int limit = session.getBlockChangeLimit();
        if (region.getBoundingBox().getVolume() > limit) {
            throw new MaxChangedBlocksException(limit);
        }
    }
    
    @Command(name = "/copy", aliases = { "/cp" }, desc = "Copy the selection to the clipboard")
    @CommandPermissions({ "worldedit.clipboard.copy" })
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public void copy(final Actor actor, final LocalSession session, final EditSession editSession, @Selection final Region region, @Switch(name = 'e', desc = "Also copy entities") final boolean copyEntities, @Switch(name = 'b', desc = "Also copy biomes") final boolean copyBiomes, @Switch(name = 'c', desc = "Set the origin of the clipboard to the center of the region, at the region's lowest y-level.") final boolean centerClipboard, @ArgFlag(name = 'm', desc = "Set the include mask, non-matching blocks become air", def = { "" }) final Mask mask) throws WorldEditException {
        final BlockVector3 min = region.getMinimumPoint();
        final BlockVector3 max = region.getMaximumPoint();
        final long volume = (max.getX() - (long)min.getX() + 1L) * (max.getY() - (long)min.getY() + 1L) * (max.getZ() - (long)min.getZ() + 1L);
        final FaweLimit limit = actor.getLimit();
        if (volume >= limit.MAX_CHECKS) {
            throw FaweCache.MAX_CHECKS;
        }
        session.setClipboard(null);
        final Clipboard clipboard = new BlockArrayClipboard(region, actor.getUniqueId());
        clipboard.setOrigin(centerClipboard ? region.getCenter().toBlockPoint().withY(region.getMinimumY()) : session.getPlacementPosition(actor));
        final ForwardExtentCopy copy = new ForwardExtentCopy(editSession, region, clipboard, region.getMinimumPoint());
        copy.setCopyingEntities(copyEntities);
        copy.setCopyingBiomes(copyBiomes);
        final Mask sourceMask = editSession.getSourceMask();
        final Region[] regions = editSession.getAllowedRegions();
        Region allowedRegion;
        if (regions == null || regions.length == 0) {
            allowedRegion = new NullRegion();
        }
        else {
            allowedRegion = new RegionIntersection(regions);
        }
        final Mask firstSourceMask = (mask != null) ? mask : sourceMask;
        final Mask finalMask = MaskIntersection.of(firstSourceMask, new RegionMask(allowedRegion)).optimize();
        if (finalMask != Masks.alwaysTrue()) {
            copy.setSourceMask(finalMask);
        }
        if (sourceMask != null) {
            editSession.setSourceMask(null);
            new MaskTraverser(sourceMask).reset(editSession);
            editSession.setSourceMask(null);
        }
        try {
            Operations.completeLegacy(copy);
        }
        catch (final Throwable e) {
            throw e;
        }
        finally {
            clipboard.flush();
        }
        session.setClipboard(new ClipboardHolder(clipboard));
        final Iterable<Component> statusMessages = copy.getStatusMessages();
        Objects.requireNonNull(actor);
        statusMessages.forEach(actor::print);
    }
    
    @Command(name = "/lazycopy", desc = "Lazily copy the selection to the clipboard")
    @CommandPermissions({ "worldedit.clipboard.lazycopy" })
    public void lazyCopy(final Actor actor, final LocalSession session, final EditSession editSession, @Selection final Region region, @Switch(name = 'e', desc = "Skip copy entities") final boolean skipEntities, @Switch(name = 'b', desc = "Also copy biomes") final boolean copyBiomes) throws WorldEditException {
        final BlockVector3 min = region.getMinimumPoint();
        final BlockVector3 max = region.getMaximumPoint();
        final long volume = (max.getX() - (long)min.getX() + 1L) * (max.getY() - (long)min.getY() + 1L) * (max.getZ() - (long)min.getZ() + 1L);
        final FaweLimit limit = actor.getLimit();
        if (volume >= limit.MAX_CHECKS) {
            throw FaweCache.MAX_CHECKS;
        }
        session.setClipboard(null);
        final ReadOnlyClipboard lazyClipboard = ReadOnlyClipboard.of(region, !skipEntities, copyBiomes);
        lazyClipboard.setOrigin(session.getPlacementPosition(actor));
        session.setClipboard(new ClipboardHolder(lazyClipboard));
        actor.print(Caption.of("fawe.worldedit.copy.command.copy", region.getVolume()));
    }
    
    @Command(name = "/cut", desc = "Cut the selection to the clipboard", descFooter = "WARNING: Cutting and pasting entities cannot be undone!")
    @CommandPermissions({ "worldedit.clipboard.cut" })
    @Logging(Logging.LogMode.REGION)
    @Preload(Preload.PreloadCheck.PRELOAD)
    @Confirm(Confirm.Processor.REGION)
    public void cut(final Actor actor, final LocalSession session, final EditSession editSession, @Selection final Region region, @Arg(desc = "Pattern to leave in place of the selection", def = { "air" }) final Pattern leavePattern, @Switch(name = 'e', desc = "Also cut entities") final boolean copyEntities, @Switch(name = 'b', desc = "Also copy biomes, source biomes are unaffected") final boolean copyBiomes, @ArgFlag(name = 'm', desc = "Set the exclude mask, non-matching blocks become air") final Mask mask) throws WorldEditException {
        final BlockVector3 min = region.getMinimumPoint();
        final BlockVector3 max = region.getMaximumPoint();
        final long volume = (max.getX() - (long)min.getX() + 1L) * (max.getY() - (long)min.getY() + 1L) * (max.getZ() - (long)min.getZ() + 1L);
        final FaweLimit limit = actor.getLimit();
        if (volume >= limit.MAX_CHECKS) {
            throw FaweCache.MAX_CHECKS;
        }
        if (volume >= limit.MAX_CHANGES) {
            throw FaweCache.MAX_CHANGES;
        }
        session.setClipboard(null);
        final BlockArrayClipboard clipboard = new BlockArrayClipboard(region, actor.getUniqueId());
        clipboard.setOrigin(session.getPlacementPosition(actor));
        final ForwardExtentCopy copy = new ForwardExtentCopy(editSession, region, clipboard, region.getMinimumPoint());
        copy.setSourceFunction(new BlockReplace(editSession, leavePattern));
        copy.setCopyingEntities(copyEntities);
        copy.setRemovingEntities(true);
        copy.setCopyingBiomes(copyBiomes);
        final Mask sourceMask = editSession.getSourceMask();
        final Region[] regions = editSession.getAllowedRegions();
        Region allowedRegion;
        if (regions == null || regions.length == 0) {
            allowedRegion = new NullRegion();
        }
        else {
            allowedRegion = new RegionIntersection(regions);
        }
        final Mask firstSourceMask = (mask != null) ? mask : sourceMask;
        final Mask finalMask = MaskIntersection.of(firstSourceMask, new RegionMask(allowedRegion)).optimize();
        if (finalMask != Masks.alwaysTrue()) {
            copy.setSourceMask(finalMask);
        }
        if (sourceMask != null) {
            editSession.setSourceMask(null);
            new MaskTraverser(sourceMask).reset(editSession);
            editSession.setSourceMask(null);
        }
        try {
            Operations.completeLegacy(copy);
        }
        catch (final Throwable e) {
            throw e;
        }
        finally {
            clipboard.flush();
        }
        session.setClipboard(new ClipboardHolder(clipboard));
        if (!actor.hasPermission("fawe.tips")) {
            actor.print(Caption.of("fawe.tips.tip.lazycut", new Object[0]));
        }
        final Iterable<Component> statusMessages = copy.getStatusMessages();
        Objects.requireNonNull(actor);
        statusMessages.forEach(actor::print);
    }
    
    @Command(name = "download", aliases = { "/download" }, desc = "Downloads your clipboard through the configured web interface")
    @Deprecated
    @CommandPermissions({ "worldedit.clipboard.download" })
    public void download(final Actor actor, final LocalSession session, @Arg(name = "format", desc = "String", def = { "fast" }) final String formatName) throws WorldEditException {
        final ClipboardFormat format = ClipboardFormats.findByAlias(formatName);
        if (format == null) {
            actor.print(Caption.of("fawe.worldedit.clipboard.clipboard.invalid.format", formatName));
            return;
        }
        actor.print(Caption.of("fawe.web.generating.link", formatName));
        final ClipboardHolder holder = session.getClipboard();
        URL url;
        if (holder instanceof final MultiClipboardHolder multi) {
            final Set<File> files = new HashSet<File>();
            final Set<URI> invalid = new HashSet<URI>();
            for (final ClipboardHolder cur : multi.getHolders()) {
                if (cur instanceof final URIClipboardHolder uriHolder) {
                    final URI uri = uriHolder.getUri();
                    final File file = new File(uri.getPath());
                    if (file.exists() && file.isFile()) {
                        files.add(file.getAbsoluteFile());
                    }
                    else {
                        if (uri.getPath().isEmpty()) {
                            continue;
                        }
                        invalid.add(uri);
                    }
                }
            }
            final LocalConfiguration config = WorldEdit.getInstance().getConfiguration();
            final File working = WorldEdit.getInstance().getWorkingDirectoryFile(config.saveDir).getAbsoluteFile();
            url = MainUtil.upload(null, null, "zip", new RunnableVal<OutputStream>() {
                @Override
                public void run(final OutputStream out) {
                    try (final ZipOutputStream zos = new ZipOutputStream(out)) {
                        for (final File file : files) {
                            String fileName = file.getName();
                            if (MainUtil.isInSubDirectory(working, file)) {
                                fileName = working.toURI().relativize(file.toURI()).getPath();
                            }
                            final ZipEntry ze = new ZipEntry(fileName);
                            zos.putNextEntry(ze);
                            Files.copy(file.toPath(), zos);
                            zos.closeEntry();
                        }
                    }
                    catch (final IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        }
        else {
            final Clipboard clipboard = holder.getClipboard();
            final Transform transform = holder.getTransform();
            Clipboard target;
            if (!transform.isIdentity()) {
                final FlattenedClipboardTransform result = FlattenedClipboardTransform.transform(clipboard, transform);
                target = new BlockArrayClipboard(result.getTransformedRegion(), actor.getUniqueId());
                target.setOrigin(clipboard.getOrigin());
                Operations.completeLegacy(result.copyTo(target));
            }
            else {
                target = clipboard;
            }
            if (format == BuiltInClipboardFormat.PNG) {
                try {
                    final FastByteArrayOutputStream baos = new FastByteArrayOutputStream(32767);
                    final ClipboardWriter writer = format.getWriter(baos);
                    writer.write(target);
                    baos.flush();
                    url = ImgurUtility.uploadImage(baos.toByteArray());
                }
                catch (final IOException e) {
                    e.printStackTrace();
                    url = null;
                }
            }
            else {
                if (Settings.settings().WEB.URL.isEmpty()) {
                    actor.print(Caption.of("fawe.error.setting.disable", "web.url"));
                    return;
                }
                url = FaweAPI.upload(target, format);
            }
        }
        if (url == null) {
            actor.print(Caption.of("fawe.web.generating.link.failed", new Object[0]));
        }
        else {
            final String urlText = url.toString();
            actor.print(Caption.of("fawe.web.download.link", urlText).clickEvent(ClickEvent.openUrl(urlText)));
        }
    }
    
    @Command(name = "/place", desc = "Place the clipboard's contents without applying transformations (e.g. rotate)")
    @CommandPermissions({ "worldedit.clipboard.place" })
    @Logging(Logging.LogMode.PLACEMENT)
    public void place(final Actor actor, final World world, final LocalSession session, final EditSession editSession, @Switch(name = 'a', desc = "Skip air blocks") final boolean ignoreAirBlocks, @Switch(name = 'o', desc = "Paste at the original position") final boolean atOrigin, @Switch(name = 's', desc = "Select the region after pasting") final boolean selectPasted, @Switch(name = 'e', desc = "Paste entities if available") final boolean pasteEntities, @Switch(name = 'b', desc = "Paste biomes if available") final boolean pasteBiomes) throws WorldEditException {
        final ClipboardHolder holder = session.getClipboard();
        final Clipboard clipboard = holder.getClipboard();
        final BlockVector3 origin = clipboard.getOrigin();
        final BlockVector3 to = atOrigin ? origin : session.getPlacementPosition(actor);
        this.checkPaste(actor, editSession, to, holder, clipboard);
        clipboard.paste(editSession, to, !ignoreAirBlocks, pasteEntities, pasteBiomes);
        final Region region = clipboard.getRegion().clone();
        if (selectPasted) {
            final BlockVector3 clipboardOffset = clipboard.getRegion().getMinimumPoint().subtract(clipboard.getOrigin());
            final BlockVector3 realTo = to.add(holder.getTransform().apply(clipboardOffset.toVector3()).toBlockPoint());
            final BlockVector3 max = realTo.add(holder.getTransform().apply(region.getMaximumPoint().subtract(region.getMinimumPoint()).toVector3()).toBlockPoint());
            final RegionSelector selector = new CuboidRegionSelector(world, realTo, max);
            session.setRegionSelector(world, selector);
            selector.learnChanges();
            selector.explainRegionAdjust(actor, session);
        }
        actor.print(Caption.of("fawe.worldedit.paste.command.paste", to));
        if (!actor.hasPermission("fawe.tips")) {
            actor.print(Caption.of("fawe.tips.tip.copypaste", new Object[0]));
        }
    }
    
    @Command(name = "/paste", aliases = { "/p", "/pa" }, desc = "Paste the clipboard's contents")
    @CommandPermissions({ "worldedit.clipboard.paste" })
    @Logging(Logging.LogMode.PLACEMENT)
    public void paste(final Actor actor, final World world, final LocalSession session, final EditSession editSession, @Switch(name = 'a', desc = "Skip air blocks") final boolean ignoreAirBlocks, @Switch(name = 'o', desc = "Paste at the original position") final boolean atOrigin, @Switch(name = 's', desc = "Select the region after pasting") final boolean selectPasted, @Switch(name = 'n', desc = "No paste, select only. (Implies -s)") final boolean onlySelect, @Switch(name = 'e', desc = "Paste entities if available") final boolean pasteEntities, @Switch(name = 'b', desc = "Paste biomes if available") final boolean pasteBiomes, @ClipboardMask @ArgFlag(name = 'm', desc = "Only paste blocks matching this mask") final Mask sourceMask) throws WorldEditException {
        final ClipboardHolder holder = session.getClipboard();
        if (holder.getTransform().isIdentity() && sourceMask == null) {
            this.place(actor, world, session, editSession, ignoreAirBlocks, atOrigin, selectPasted, pasteEntities, pasteBiomes);
            return;
        }
        final Clipboard clipboard = holder.getClipboard();
        final Region region = clipboard.getRegion();
        final List<Component> messages = Lists.newArrayList();
        final BlockVector3 to = atOrigin ? clipboard.getOrigin() : session.getPlacementPosition(actor);
        this.checkPaste(actor, editSession, to, holder, clipboard);
        if (!onlySelect) {
            final Operation operation = holder.createPaste(editSession).to(to).ignoreAirBlocks(ignoreAirBlocks).copyBiomes(pasteBiomes).copyEntities(pasteEntities).maskSource(sourceMask).build();
            Operations.completeLegacy(operation);
            messages.addAll(Lists.newArrayList((Iterable)operation.getStatusMessages()));
        }
        if (selectPasted || onlySelect) {
            final BlockVector3 clipboardOffset = clipboard.getRegion().getMinimumPoint().subtract(clipboard.getOrigin());
            final Vector3 realTo = to.toVector3().add(holder.getTransform().apply(clipboardOffset.toVector3()));
            final Vector3 max = realTo.add(holder.getTransform().apply(region.getMaximumPoint().subtract(region.getMinimumPoint()).toVector3()));
            final RegionSelector selector = new CuboidRegionSelector(world, realTo.toBlockPoint(), max.toBlockPoint());
            session.setRegionSelector(world, selector);
            selector.learnChanges();
            selector.explainRegionAdjust(actor, session);
        }
        if (onlySelect) {
            actor.print(Caption.of("worldedit.paste.selected", new Object[0]));
        }
        else {
            actor.print(Caption.of("worldedit.paste.pasted", TextComponent.of(to.toString())));
        }
        final List<Component> list = messages;
        Objects.requireNonNull(actor);
        list.forEach(actor::print);
    }
    
    private void checkPaste(final Actor player, final EditSession editSession, final BlockVector3 to, final ClipboardHolder holder, final Clipboard clipboard) {
        URI uri = null;
        if (holder instanceof final URIClipboardHolder uriClipboardHolder) {
            uri = uriClipboardHolder.getURI(clipboard);
        }
        final PasteEvent event = new PasteEvent(player, clipboard, uri, editSession, to);
        WorldEdit.getInstance().getEventBus().post(event);
        if (event.isCancelled()) {
            throw FaweCache.MANUAL;
        }
    }
    
    @Command(name = "/rotate", desc = "Rotate the contents of the clipboard", descFooter = """
                                                                                           Non-destructively rotate the contents of the clipboard.
                                                                                           Angles are provided in degrees and a positive angle will result in a clockwise rotation. Multiple rotations can be stacked. Interpolation is not performed so angles should be a multiple of 90 degrees.
                                                                                           """)
    @CommandPermissions({ "worldedit.clipboard.rotate" })
    public void rotate(final Actor actor, final LocalSession session, @Arg(desc = "Amount to rotate on the y-axis") final double rotateY, @Arg(desc = "Amount to rotate on the x-axis", def = { "0" }) final double rotateX, @Arg(desc = "Amount to rotate on the z-axis", def = { "0" }) final double rotateZ) throws WorldEditException {
        final ClipboardHolder holder = session.getClipboard();
        AffineTransform transform = new AffineTransform();
        transform = transform.rotateY(-rotateY);
        transform = transform.rotateX(-rotateX);
        transform = transform.rotateZ(-rotateZ);
        holder.setTransform(transform.combine(holder.getTransform()));
        actor.print(Caption.of("worldedit.rotate.rotated", new Object[0]));
    }
    
    @Command(name = "/flip", desc = "Flip the contents of the clipboard across the origin")
    @CommandPermissions({ "worldedit.clipboard.flip" })
    public void flip(final Actor actor, final LocalSession session, @Direction @Arg(desc = "The direction to flip, defaults to look direction.", def = { "me" }) final BlockVector3 direction) throws WorldEditException {
        final ClipboardHolder holder = session.getClipboard();
        AffineTransform transform = new AffineTransform();
        transform = transform.scale(direction.abs().multiply(-2).add(1, 1, 1).toVector3());
        holder.setTransform(transform.combine(holder.getTransform()));
        actor.print(Caption.of("worldedit.flip.flipped", new Object[0]));
    }
    
    @Command(name = "clearclipboard", aliases = { "/clearclipboard", "/cc", "/clearclip" }, desc = "Clear your clipboard")
    @CommandPermissions({ "worldedit.clipboard.clear" })
    public void clearClipboard(final Actor actor, final LocalSession session) throws WorldEditException {
        final ClipboardHolder holder = session.getExistingClipboard();
        if (holder == null) {
            return;
        }
        for (final Clipboard clipboard : holder.getClipboards()) {
            DiskOptimizedClipboard doc;
            if (clipboard instanceof final DiskOptimizedClipboard diskOptimizedClipboard) {
                doc = diskOptimizedClipboard;
            }
            else {
                if (!(clipboard instanceof BlockArrayClipboard) || !(((BlockArrayClipboard)clipboard).getParent() instanceof DiskOptimizedClipboard)) {
                    continue;
                }
                doc = (DiskOptimizedClipboard)((BlockArrayClipboard)clipboard).getParent();
            }
            doc.close();
            doc.getFile().delete();
        }
        session.setClipboard(null);
        actor.print(Caption.of("worldedit.clearclipboard.cleared", new Object[0]));
    }
}
