// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.misc;

import java.util.UUID;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.GameProfile;
import com.viaversion.viaversion.api.type.Type;

public final class GameProfileType extends Type<GameProfile>
{
    public GameProfileType() {
        super(GameProfile.class);
    }
    
    @Override
    public GameProfile read(final ByteBuf buffer) {
        final String name = Types.OPTIONAL_STRING.read(buffer);
        final UUID id = Types.OPTIONAL_UUID.read(buffer);
        final int propertyCount = Types.VAR_INT.readPrimitive(buffer);
        final GameProfile.Property[] properties = new GameProfile.Property[propertyCount];
        for (int i = 0; i < propertyCount; ++i) {
            final String propertyName = Types.STRING.read(buffer);
            final String propertyValue = Types.STRING.read(buffer);
            final String propertySignature = Types.OPTIONAL_STRING.read(buffer);
            properties[i] = new GameProfile.Property(propertyName, propertyValue, propertySignature);
        }
        return new GameProfile(name, id, properties);
    }
    
    @Override
    public void write(final ByteBuf buffer, final GameProfile value) {
        Types.OPTIONAL_STRING.write(buffer, value.name());
        Types.OPTIONAL_UUID.write(buffer, value.id());
        Types.VAR_INT.writePrimitive(buffer, value.properties().length);
        for (final GameProfile.Property property : value.properties()) {
            Types.STRING.write(buffer, property.name());
            Types.STRING.write(buffer, property.value());
            Types.OPTIONAL_STRING.write(buffer, property.signature());
        }
    }
}
