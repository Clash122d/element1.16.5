// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.signature.storage;

import com.viaversion.viaversion.api.minecraft.signature.util.DataConsumer;
import java.security.SignatureException;
import com.viaversion.viaversion.api.minecraft.signature.model.chain.v1_19_1.MessageBody;
import com.viaversion.viaversion.api.minecraft.signature.model.chain.v1_19_1.MessageHeader;
import com.viaversion.viaversion.api.minecraft.PlayerMessageSignature;
import com.viaversion.viaversion.api.minecraft.signature.model.DecoratableMessage;
import com.viaversion.viaversion.api.minecraft.signature.model.MessageMetadata;
import com.viaversion.viaversion.api.minecraft.ProfileKey;
import java.security.PrivateKey;
import java.util.UUID;

public class ChatSession1_19_1 extends ChatSession
{
    private byte[] precedingSignature;
    
    public ChatSession1_19_1(final UUID uuid, final PrivateKey privateKey, final ProfileKey profileKey) {
        super(uuid, privateKey, profileKey);
    }
    
    public byte[] signChatMessage(final MessageMetadata metadata, final DecoratableMessage content, final PlayerMessageSignature[] lastSeenMessages) throws SignatureException {
        final byte[] signature = this.sign(signer -> {
            final MessageHeader messageHeader = new MessageHeader(this.precedingSignature, metadata.sender());
            final MessageBody messageBody = new MessageBody(content, metadata.timestamp(), metadata.salt(), lastSeenMessages);
            messageHeader.update(signer);
            messageBody.update(signer);
            return;
        });
        return this.precedingSignature = signature;
    }
}
