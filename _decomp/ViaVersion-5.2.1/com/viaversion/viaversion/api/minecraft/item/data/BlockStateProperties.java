// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import java.util.Iterator;
import com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;
import java.util.Map;

record BlockStateProperties(Map<String, String> properties) {
    public static final Type<BlockStateProperties> TYPE;
    
    static {
        TYPE = new Type<BlockStateProperties>() {
            @Override
            public BlockStateProperties read(final ByteBuf buffer) {
                final int size = Types.VAR_INT.readPrimitive(buffer);
                final Map<String, String> properties = new Object2ObjectOpenHashMap<String, String>(size);
                for (int i = 0; i < size; ++i) {
                    properties.put(Types.STRING.read(buffer), Types.STRING.read(buffer));
                }
                return new BlockStateProperties(properties);
            }
            
            @Override
            public void write(final ByteBuf buffer, final BlockStateProperties value) {
                Types.VAR_INT.writePrimitive(buffer, value.properties.size());
                for (final Map.Entry<String, String> entry : value.properties.entrySet()) {
                    Types.STRING.write(buffer, entry.getKey());
                    Types.STRING.write(buffer, entry.getValue());
                }
            }
        };
    }
}
