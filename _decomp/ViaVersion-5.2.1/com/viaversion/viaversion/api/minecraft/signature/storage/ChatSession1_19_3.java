// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.signature.storage;

import com.viaversion.viaversion.api.minecraft.signature.util.DataConsumer;
import java.security.SignatureException;
import com.google.common.primitives.Ints;
import com.viaversion.viaversion.api.minecraft.signature.model.chain.v1_19_3.MessageBody;
import com.viaversion.viaversion.api.minecraft.PlayerMessageSignature;
import com.viaversion.viaversion.api.minecraft.signature.model.MessageMetadata;
import com.viaversion.viaversion.api.minecraft.ProfileKey;
import java.security.PrivateKey;
import com.viaversion.viaversion.api.minecraft.signature.model.chain.v1_19_3.MessageLink;
import java.util.UUID;

public class ChatSession1_19_3 extends ChatSession
{
    private final UUID sessionId;
    private MessageLink link;
    
    public ChatSession1_19_3(final UUID uuid, final PrivateKey privateKey, final ProfileKey profileKey) {
        super(uuid, privateKey, profileKey);
        this.sessionId = UUID.randomUUID();
        this.link = new MessageLink(uuid, this.sessionId);
    }
    
    public byte[] signChatMessage(final MessageMetadata metadata, final String content, final PlayerMessageSignature[] lastSeenMessages) throws SignatureException {
        return this.sign(signer -> {
            final MessageLink messageLink = this.nextLink();
            final MessageBody messageBody = new MessageBody(content, metadata.timestamp(), metadata.salt(), lastSeenMessages);
            signer.accept(Ints.toByteArray(1));
            messageLink.update(signer);
            messageBody.update(signer);
        });
    }
    
    private MessageLink nextLink() {
        final MessageLink messageLink = this.link;
        if (messageLink != null) {
            this.link = messageLink.next();
        }
        return messageLink;
    }
    
    public UUID getSessionId() {
        return this.sessionId;
    }
}
