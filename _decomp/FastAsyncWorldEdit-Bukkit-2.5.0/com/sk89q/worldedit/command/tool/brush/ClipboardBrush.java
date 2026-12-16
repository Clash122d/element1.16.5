// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.session.ClipboardHolder;

public class ClipboardBrush implements Brush
{
    private final ClipboardHolder holder;
    private final boolean ignoreAirBlocks;
    private final boolean usingOrigin;
    private final boolean pasteEntities;
    private final boolean pasteBiomes;
    private final Mask sourceMask;
    
    public ClipboardBrush(final ClipboardHolder holder, final boolean ignoreAirBlocks, final boolean usingOrigin) {
        this.holder = holder;
        this.ignoreAirBlocks = ignoreAirBlocks;
        this.usingOrigin = usingOrigin;
        this.pasteBiomes = false;
        this.pasteEntities = false;
        this.sourceMask = null;
    }
    
    public ClipboardBrush(final ClipboardHolder holder, final boolean ignoreAirBlocks, final boolean usingOrigin, final boolean pasteEntities, final boolean pasteBiomes, final Mask sourceMask) {
        this.holder = holder;
        this.ignoreAirBlocks = ignoreAirBlocks;
        this.usingOrigin = usingOrigin;
        this.pasteEntities = pasteEntities;
        this.pasteBiomes = pasteBiomes;
        this.sourceMask = sourceMask;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final Clipboard clipboard = this.holder.getClipboard();
        final Region region = clipboard.getRegion();
        final BlockVector3 centerOffset = region.getCenter().toBlockPoint().subtract(clipboard.getOrigin());
        final Operation operation = this.holder.createPaste(editSession).to(this.usingOrigin ? position : position.subtract(centerOffset)).ignoreAirBlocks(this.ignoreAirBlocks).copyEntities(this.pasteEntities).copyBiomes(this.pasteBiomes).maskSource(this.sourceMask).build();
        Operations.completeLegacy(operation);
    }
}
