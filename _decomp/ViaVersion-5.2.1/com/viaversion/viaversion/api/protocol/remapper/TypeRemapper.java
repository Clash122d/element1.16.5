// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol.remapper;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;

record TypeRemapper<T>(Type<T> type) implements ValueReader<T>, ValueWriter<T> {
    @Override
    public T read(final PacketWrapper wrapper) throws InformativeException {
        return wrapper.read(this.type);
    }
    
    @Override
    public void write(final PacketWrapper output, final T inputValue) throws InformativeException {
        output.write(this.type, inputValue);
    }
}
