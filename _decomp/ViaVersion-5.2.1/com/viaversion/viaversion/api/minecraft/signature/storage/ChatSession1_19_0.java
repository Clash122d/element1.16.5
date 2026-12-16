// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.signature.storage;

import com.viaversion.viaversion.api.minecraft.signature.util.DataConsumer;
import java.security.SignatureException;
import java.nio.charset.StandardCharsets;
import com.viaversion.viaversion.util.GsonUtil;
import java.nio.ByteOrder;
import java.nio.ByteBuffer;
import com.viaversion.viaversion.api.minecraft.signature.model.DecoratableMessage;
import com.viaversion.viaversion.api.minecraft.signature.model.MessageMetadata;
import com.viaversion.viaversion.api.minecraft.ProfileKey;
import java.security.PrivateKey;
import java.util.UUID;

public class ChatSession1_19_0 extends ChatSession
{
    public ChatSession1_19_0(final UUID uuid, final PrivateKey privateKey, final ProfileKey profileKey) {
        super(uuid, privateKey, profileKey);
    }
    
    public byte[] signChatMessage(final MessageMetadata metadata, final DecoratableMessage content) throws SignatureException {
        return this.sign(signer -> {
            final byte[] data = new byte[32];
            final ByteBuffer buffer = ByteBuffer.wrap(data).order(ByteOrder.BIG_ENDIAN);
            buffer.putLong(metadata.salt());
            buffer.putLong(metadata.sender().getMostSignificantBits()).putLong(metadata.sender().getLeastSignificantBits());
            buffer.putLong(metadata.timestamp().getEpochSecond());
            signer.accept(data);
            signer.accept(GsonUtil.sort(content.decorated()).toString().getBytes(StandardCharsets.UTF_8));
        });
    }
}
