// 
// Decompiled by Procyon v0.6.0
// 

package com.mojang.serialization;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import java.util.Map;

public abstract class CompressorHolder implements Compressable
{
    private final Map<DynamicOps<?>, KeyCompressor<?>> compressors;
    
    public CompressorHolder() {
        this.compressors = new Object2ObjectArrayMap<DynamicOps<?>, KeyCompressor<?>>();
    }
    
    @Override
    public <T> KeyCompressor<T> compressor(final DynamicOps<T> ops) {
        return (KeyCompressor)this.compressors.computeIfAbsent(ops, k -> new KeyCompressor(ops, this.keys((DynamicOps<Object>)ops)));
    }
}
