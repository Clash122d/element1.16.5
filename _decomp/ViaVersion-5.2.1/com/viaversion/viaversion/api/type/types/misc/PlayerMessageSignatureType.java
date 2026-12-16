// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.misc;

import com.viaversion.viaversion.api.type.OptionalType;
import com.viaversion.viaversion.api.type.Types;
import java.util.UUID;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.PlayerMessageSignature;
import com.viaversion.viaversion.api.type.Type;

public class PlayerMessageSignatureType extends Type<PlayerMessageSignature>
{
    public PlayerMessageSignatureType() {
        super(PlayerMessageSignature.class);
    }
    
    @Override
    public PlayerMessageSignature read(final ByteBuf buffer) {
        return new PlayerMessageSignature(Types.UUID.read(buffer), Types.BYTE_ARRAY_PRIMITIVE.read(buffer));
    }
    
    @Override
    public void write(final ByteBuf buffer, final PlayerMessageSignature value) {
        Types.UUID.write(buffer, value.uuid());
        Types.BYTE_ARRAY_PRIMITIVE.write(buffer, value.signatureBytes());
    }
    
    public static final class OptionalPlayerMessageSignatureType extends OptionalType<PlayerMessageSignature>
    {
        public OptionalPlayerMessageSignatureType() {
            super(Types.PLAYER_MESSAGE_SIGNATURE);
        }
    }
}
