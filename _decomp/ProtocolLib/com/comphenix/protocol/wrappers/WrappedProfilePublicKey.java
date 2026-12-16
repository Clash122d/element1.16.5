// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import java.nio.charset.StandardCharsets;
import java.security.PublicKey;
import java.time.Instant;
import com.comphenix.protocol.reflect.StructureModifier;
import java.util.Base64;
import javax.annotation.Nullable;
import com.comphenix.protocol.injector.BukkitUnwrapper;
import com.comphenix.protocol.utility.MinecraftVersion;
import org.bukkit.entity.Player;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;

public class WrappedProfilePublicKey extends AbstractWrapper
{
    private static ConstructorAccessor CONSTRUCTOR;
    private static FieldAccessor DATA_ACCESSOR;
    private static FieldAccessor PROFILE_KEY_ACCESSOR;
    
    public WrappedProfilePublicKey(final Object handle) {
        super(MinecraftReflection.getProfilePublicKeyClass());
        this.setHandle(handle);
    }
    
    public WrappedProfilePublicKey(final WrappedProfileKeyData keyData) {
        super(MinecraftReflection.getProfilePublicKeyClass());
        if (WrappedProfilePublicKey.CONSTRUCTOR == null) {
            WrappedProfilePublicKey.CONSTRUCTOR = Accessors.getConstructorAccessor(this.getHandleType(), MinecraftReflection.getProfilePublicKeyDataClass());
        }
        this.setHandle(WrappedProfilePublicKey.CONSTRUCTOR.invoke(keyData.getHandle()));
    }
    
    @Nullable
    public static WrappedProfilePublicKey ofPlayer(final Player player) {
        if (MinecraftVersion.FEATURE_PREVIEW_2.atOrAbove()) {
            final WrappedRemoteChatSessionData data = WrappedRemoteChatSessionData.fromPlayer(player);
            return (data == null) ? null : new WrappedProfilePublicKey(data.getProfilePublicKey());
        }
        FieldAccessor accessor = WrappedProfilePublicKey.PROFILE_KEY_ACCESSOR;
        if (accessor == null) {
            accessor = (WrappedProfilePublicKey.PROFILE_KEY_ACCESSOR = Accessors.getFieldAccessor(MinecraftReflection.getEntityHumanClass(), MinecraftReflection.getProfilePublicKeyClass(), true));
        }
        final Object nmsPlayer = BukkitUnwrapper.getInstance().unwrapItem(player);
        return new WrappedProfilePublicKey(accessor.get(nmsPlayer));
    }
    
    public WrappedProfileKeyData getKeyData() {
        if (WrappedProfilePublicKey.DATA_ACCESSOR == null) {
            WrappedProfilePublicKey.DATA_ACCESSOR = Accessors.getFieldAccessor(this.getHandleType(), MinecraftReflection.getProfilePublicKeyDataClass(), true);
        }
        return new WrappedProfileKeyData(WrappedProfilePublicKey.DATA_ACCESSOR.get(this.getHandle()));
    }
    
    public void setKeyData(final WrappedProfileKeyData keyData) {
        if (WrappedProfilePublicKey.DATA_ACCESSOR == null) {
            WrappedProfilePublicKey.DATA_ACCESSOR = Accessors.getFieldAccessor(this.getHandleType(), MinecraftReflection.getProfilePublicKeyDataClass(), true);
        }
        WrappedProfilePublicKey.DATA_ACCESSOR.set(this.getHandle(), keyData.getHandle());
    }
    
    public static class WrappedProfileKeyData extends AbstractWrapper
    {
        private static ConstructorAccessor CONSTRUCTOR;
        private static final Base64.Encoder MIME_ENCODER;
        private final StructureModifier<Object> modifier;
        
        public WrappedProfileKeyData(final Object handle) {
            super(MinecraftReflection.getProfilePublicKeyDataClass());
            this.setHandle(handle);
            this.modifier = new StructureModifier<Object>(MinecraftReflection.getProfilePublicKeyDataClass()).withTarget(handle);
        }
        
        public WrappedProfileKeyData(final Instant expireTime, final PublicKey key, final byte[] signature) {
            super(MinecraftReflection.getProfilePublicKeyDataClass());
            if (WrappedProfileKeyData.CONSTRUCTOR == null) {
                WrappedProfileKeyData.CONSTRUCTOR = Accessors.getConstructorAccessor(this.getHandleType(), Instant.class, PublicKey.class, byte[].class);
            }
            this.setHandle(WrappedProfileKeyData.CONSTRUCTOR.invoke(expireTime, key, signature));
            this.modifier = new StructureModifier<Object>(MinecraftReflection.getProfilePublicKeyDataClass()).withTarget(this.handle);
        }
        
        public Instant getExpireTime() {
            return this.modifier.withType(Instant.class).read(0);
        }
        
        public void setExpireTime(final Instant expireTime) {
            this.modifier.withType(Instant.class).write(0, expireTime);
        }
        
        public boolean isExpired() {
            return this.getExpireTime().isBefore(Instant.now());
        }
        
        public String getSignedPayload() {
            final String rsaString = "-----BEGIN RSA PUBLIC KEY-----\n" + WrappedProfileKeyData.MIME_ENCODER.encodeToString(this.getKey().getEncoded()) + "\n-----END RSA PUBLIC KEY-----\n";
            return this.getExpireTime().toEpochMilli() + rsaString;
        }
        
        public PublicKey getKey() {
            return this.modifier.withType(PublicKey.class).read(0);
        }
        
        public void setKey(final PublicKey key) {
            this.modifier.withType(PublicKey.class).write(0, key);
        }
        
        public byte[] getSignature() {
            return this.modifier.withType(byte[].class).read(0);
        }
        
        public void setSignature(final byte[] signature) {
            this.modifier.withType(byte[].class).write(0, signature);
        }
        
        static {
            MIME_ENCODER = Base64.getMimeEncoder(76, "\n".getBytes(StandardCharsets.UTF_8));
        }
    }
}
