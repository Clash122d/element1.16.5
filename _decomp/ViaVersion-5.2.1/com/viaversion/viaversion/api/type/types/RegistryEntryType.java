// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types;

import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.RegistryEntry;
import com.viaversion.viaversion.api.type.Type;

public class RegistryEntryType extends Type<RegistryEntry>
{
    public RegistryEntryType() {
        super(RegistryEntry.class);
    }
    
    @Override
    public RegistryEntry read(final ByteBuf buffer) {
        return new RegistryEntry(Types.STRING.read(buffer), Types.OPTIONAL_TAG.read(buffer));
    }
    
    @Override
    public void write(final ByteBuf buffer, final RegistryEntry entry) {
        Types.STRING.write(buffer, entry.key());
        Types.OPTIONAL_TAG.write(buffer, entry.tag());
    }
}
