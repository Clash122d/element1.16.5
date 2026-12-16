// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.serialization;

import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import java.util.stream.Stream;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;

public final class KeyCompressor<T>
{
    private final Int2ObjectMap<T> decompress;
    private final Object2IntMap<T> compress;
    private final Object2IntMap<String> compressString;
    private final int size;
    private final DynamicOps<T> ops;
    
    public KeyCompressor(final DynamicOps<T> ops, final Stream<T> keyStream) {
        this.decompress = (Int2ObjectMap<T>)new Int2ObjectArrayMap();
        this.compress = (Object2IntMap<T>)new Object2IntArrayMap();
        this.compressString = (Object2IntMap<String>)new Object2IntArrayMap();
        this.ops = ops;
        this.compressString.defaultReturnValue(-1);
        keyStream.forEach(key -> {
            if (this.compress.containsKey(key)) {
                return;
            }
            else {
                final int next = this.compress.size();
                this.compress.put(key, next);
                ops.getStringValue(key).result().ifPresent(k -> this.compressString.put((Object)k, next));
                this.decompress.put(next, key);
                return;
            }
        });
        this.size = this.compress.size();
    }
    
    public T decompress(final int key) {
        return (T)this.decompress.get(key);
    }
    
    public int compress(final String key) {
        final int id = this.compressString.getInt((Object)key);
        return (id == -1) ? this.compress(this.ops.createString(key)) : id;
    }
    
    public int compress(final T key) {
        return this.compress.getInt((Object)key);
    }
    
    public int size() {
        return this.size;
    }
}
