// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io;

import java.util.function.Function;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.OptionalInt;
import java.io.IOException;
import java.util.UUID;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import java.io.Closeable;

public interface ClipboardReader extends Closeable
{
    default Clipboard read() throws IOException {
        return this.read(UUID.randomUUID());
    }
    
    default OptionalInt getDataVersion() {
        return OptionalInt.empty();
    }
    
    default Clipboard read(final UUID uuid) throws IOException {
        return this.read(uuid, dimensions -> Clipboard.create(new CuboidRegion(null, BlockVector3.ZERO, dimensions.subtract(BlockVector3.ONE), false), uuid));
    }
    
    default Clipboard read(final UUID uuid, final Function<BlockVector3, Clipboard> createOutput) throws IOException {
        return this.read();
    }
}
