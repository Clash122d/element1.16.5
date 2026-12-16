// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.adapter;

import java.io.IOException;
import org.xerial.snappy.Snappy;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public class SnappyGsonAdapter extends GsonAdapter
{
    public SnappyGsonAdapter(@NotNull final HuskSync plugin) {
        super(plugin);
    }
    
    @NotNull
    @Override
    public <A extends Adaptable> byte[] toBytes(@NotNull final A data) throws DataAdapter.AdaptionException {
        try {
            return Snappy.compress(super.toBytes(data));
        }
        catch (final IOException e) {
            throw new DataAdapter.AdaptionException("Failed to compress data through Snappy", e);
        }
    }
    
    @NotNull
    @Override
    public <A extends Adaptable> A fromBytes(@NotNull final byte[] data, @NotNull final Class<A> type) throws DataAdapter.AdaptionException {
        try {
            return super.fromBytes(this.decompressBytes(data), type);
        }
        catch (final IOException e) {
            throw new DataAdapter.AdaptionException("Failed to decompress data through Snappy", e);
        }
    }
    
    @NotNull
    @Override
    public String bytesToString(final byte[] bytes) {
        try {
            return super.bytesToString(this.decompressBytes(bytes));
        }
        catch (final IOException e) {
            throw new DataAdapter.AdaptionException("Failed to decompress data through Snappy", e);
        }
    }
    
    private byte[] decompressBytes(final byte[] bytes) throws IOException {
        return Snappy.uncompress(bytes);
    }
}
