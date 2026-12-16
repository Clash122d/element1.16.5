// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.adapter;

import java.nio.charset.StandardCharsets;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public class GsonAdapter implements DataAdapter
{
    private final HuskSync plugin;
    
    public GsonAdapter(@NotNull final HuskSync plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public <A extends Adaptable> byte[] toBytes(@NotNull final A data) throws AdaptionException {
        return this.toJson(data).getBytes(StandardCharsets.UTF_8);
    }
    
    @NotNull
    @Override
    public <A extends Adaptable> String toJson(@NotNull final A data) throws AdaptionException {
        try {
            return this.plugin.getGson().toJson(data);
        }
        catch (final Throwable e) {
            throw new AdaptionException("Failed to adapt data to JSON via Gson", e);
        }
    }
    
    @NotNull
    @Override
    public <A extends Adaptable> A fromBytes(@NotNull final byte[] data, @NotNull final Class<A> type) throws AdaptionException {
        return this.fromJson(new String(data, StandardCharsets.UTF_8), type);
    }
    
    @NotNull
    @Override
    public String bytesToString(final byte[] bytes) {
        return new String(bytes, StandardCharsets.UTF_8);
    }
    
    @NotNull
    @Override
    public <A extends Adaptable> A fromJson(@NotNull final String data, @NotNull final Class<A> type) throws AdaptionException {
        try {
            return this.plugin.getGson().fromJson(data, type);
        }
        catch (final Throwable e) {
            throw new AdaptionException("Failed to adapt data from JSON via Gson", e);
        }
    }
}
