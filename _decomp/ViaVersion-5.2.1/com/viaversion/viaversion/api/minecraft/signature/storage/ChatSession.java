// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.signature.storage;

import java.security.SignatureException;
import com.viaversion.viaversion.api.minecraft.signature.util.DataConsumer;
import java.util.function.Consumer;
import java.util.Objects;
import java.security.Signature;
import com.viaversion.viaversion.api.minecraft.ProfileKey;
import java.security.PrivateKey;
import java.util.UUID;
import com.viaversion.viaversion.api.connection.StorableObject;

public class ChatSession implements StorableObject
{
    private final UUID uuid;
    private final PrivateKey privateKey;
    private final ProfileKey profileKey;
    private final Signature signer;
    
    public ChatSession(final UUID uuid, final PrivateKey privateKey, final ProfileKey profileKey) {
        Objects.requireNonNull(uuid, "uuid");
        Objects.requireNonNull(privateKey, "privateKey");
        Objects.requireNonNull(profileKey, "profileKey");
        this.uuid = uuid;
        this.privateKey = privateKey;
        this.profileKey = profileKey;
        try {
            (this.signer = Signature.getInstance("SHA256withRSA")).initSign(this.privateKey);
        }
        catch (final Throwable e) {
            throw new RuntimeException("Failed to initialize signature", e);
        }
    }
    
    public UUID getUuid() {
        return this.uuid;
    }
    
    public ProfileKey getProfileKey() {
        return this.profileKey;
    }
    
    public byte[] sign(final Consumer<DataConsumer> dataConsumer) throws SignatureException {
        dataConsumer.accept(bytes -> {
            try {
                this.signer.update(bytes);
            }
            catch (final SignatureException e) {
                throw new RuntimeException(e);
            }
            return;
        });
        return this.signer.sign();
    }
}
