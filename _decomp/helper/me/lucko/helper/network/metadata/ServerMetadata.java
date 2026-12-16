// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network.metadata;

import me.lucko.helper.gson.GsonProvider;
import com.google.common.reflect.TypeToken;
import java.util.Objects;
import com.google.gson.JsonElement;

public final class ServerMetadata
{
    private final String key;
    private final JsonElement data;
    
    public static ServerMetadata of(final String key, final JsonElement data) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(data, "data");
        return new ServerMetadata(key, data);
    }
    
    public static <T> ServerMetadata of(final String key, final T data, final Class<T> type) {
        Objects.requireNonNull(type, "type");
        return of(key, data, (com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)type));
    }
    
    public static <T> ServerMetadata of(final String key, final T data, final TypeToken<T> type) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(data, "data");
        Objects.requireNonNull(type, "type");
        final JsonElement json = GsonProvider.standard().toJsonTree((Object)data, type.getType());
        return new ServerMetadata(key, json);
    }
    
    private ServerMetadata(final String key, final JsonElement data) {
        this.key = key;
        this.data = data;
    }
    
    public String key() {
        return this.key;
    }
    
    public JsonElement data() {
        return this.data;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ServerMetadata that = (ServerMetadata)o;
        return this.key.equals(that.key) && this.data.equals(that.data);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.key, this.data);
    }
    
    @Override
    public String toString() {
        return "ServerMetadata{key=" + this.key + ", data=" + this.data + '}';
    }
}
