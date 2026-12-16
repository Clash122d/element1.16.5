// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.transform.Transform;
import java.util.concurrent.ThreadLocalRandom;
import com.sk89q.worldedit.math.transform.AffineTransform;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.visitor.RecursiveVisitor;
import com.fastasyncworldedit.core.function.NullRegionFunction;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.function.mask.AbstractDelegateMask;
import com.fastasyncworldedit.core.extent.clipboard.ResizableClipboardBuilder;
import com.sk89q.worldedit.function.mask.Masks;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalSession;
import com.fastasyncworldedit.core.command.tool.ResettableTool;
import com.sk89q.worldedit.command.tool.brush.Brush;

public class CopyPastaBrush implements Brush, ResettableTool
{
    private final LocalSession session;
    private final Player player;
    public boolean autoRotate;
    public boolean randomRotate;
    
    public CopyPastaBrush(final Player player, final LocalSession session, final boolean randomRotate, final boolean autoRotate) {
        session.setClipboard(null);
        this.player = player;
        this.session = session;
        this.randomRotate = randomRotate;
        this.autoRotate = autoRotate;
    }
    
    @Override
    public boolean reset() {
        this.session.setClipboard(null);
        this.player.print(Caption.of("fawe.worldedit.brush.brush.reset", new Object[0]));
        return true;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final Actor actor = editSession.getActor();
        if (!(actor instanceof Player)) {
            throw FaweCache.PLAYER_ONLY;
        }
        final Player player = (Player)actor;
        final ClipboardHolder clipboard = this.session.getExistingClipboard();
        if (clipboard == null) {
            Mask mask = editSession.getMask();
            if (mask == null) {
                mask = Masks.alwaysTrue();
            }
            final ResizableClipboardBuilder builder = new ResizableClipboardBuilder(editSession.getWorld());
            final int minY = position.getBlockY();
            mask = new AbstractDelegateMask(mask) {
                @Override
                public boolean test(final BlockVector3 vector) {
                    if (super.test(vector) && vector.getBlockY() >= minY) {
                        final BaseBlock block = editSession.getFullBlock(vector);
                        if (!block.getBlockType().getMaterial().isAir()) {
                            builder.add(vector, BlockTypes.AIR.getDefaultState().toBaseBlock(), block);
                            return true;
                        }
                    }
                    return false;
                }
            };
            mask.test(position);
            final RecursiveVisitor visitor = new RecursiveVisitor(mask, new NullRegionFunction(), (int)size, editSession.getMinY(), editSession.getMaxY());
            visitor.visit(position);
            Operations.completeBlindly(visitor);
            final Clipboard newClipboard = builder.build();
            newClipboard.setOrigin(position);
            final ClipboardHolder holder = new ClipboardHolder(newClipboard);
            this.session.setClipboard(holder);
            final int blocks = builder.size();
            player.print(Caption.of("fawe.worldedit.copy.command.copy", blocks));
        }
        else {
            AffineTransform transform = null;
            if (this.randomRotate) {
                transform = new AffineTransform();
                final int rotate = 90 * ThreadLocalRandom.current().nextInt(4);
                transform = transform.rotateY(rotate);
            }
            if (this.autoRotate) {
                if (transform == null) {
                    transform = new AffineTransform();
                }
                final Location loc = player.getLocation();
                final float yaw = loc.getYaw();
                final float pitch = loc.getPitch();
                transform = transform.rotateY(-yaw % 360.0f);
                transform = transform.rotateX(pitch - 90.0f);
            }
            if (transform != null && !transform.isIdentity()) {
                clipboard.setTransform(transform);
            }
            final Operation operation = clipboard.createPaste(editSession).to(position.add(0, 1, 0)).ignoreAirBlocks(true).build();
            Operations.completeLegacy(operation);
            editSession.flushQueue();
        }
    }
}
