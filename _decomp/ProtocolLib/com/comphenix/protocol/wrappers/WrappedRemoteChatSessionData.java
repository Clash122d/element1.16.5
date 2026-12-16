// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import javax.annotation.Nullable;
import com.comphenix.protocol.reflect.FuzzyReflection;
import java.lang.reflect.Method;
import org.bukkit.entity.Player;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.utility.MinecraftReflection;
import java.util.UUID;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import com.comphenix.protocol.reflect.StructureModifier;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;

public class WrappedRemoteChatSessionData extends AbstractWrapper
{
    private static final Class<?> HANDLE_TYPE;
    private static ConstructorAccessor CONSTRUCTOR;
    private StructureModifier<Object> modifier;
    private static MethodAccessor PLAYER_GET_HANDLE;
    private static FieldAccessor REMOTE_CHAT_SESSION_FIELD;
    private static MethodAccessor AS_DATA_METHOD;
    
    public WrappedRemoteChatSessionData(final Object handle) {
        super(WrappedRemoteChatSessionData.HANDLE_TYPE);
        this.setHandle(handle);
    }
    
    public WrappedRemoteChatSessionData(final UUID sessionId, final WrappedProfilePublicKey.WrappedProfileKeyData profilePublicKey) {
        super(WrappedRemoteChatSessionData.HANDLE_TYPE);
        if (WrappedRemoteChatSessionData.CONSTRUCTOR == null) {
            WrappedRemoteChatSessionData.CONSTRUCTOR = Accessors.getConstructorAccessor(this.getHandleType(), UUID.class, MinecraftReflection.getProfilePublicKeyDataClass());
        }
        this.setHandle(WrappedRemoteChatSessionData.CONSTRUCTOR.invoke(sessionId, profilePublicKey.getHandle()));
    }
    
    public UUID getSessionID() {
        return this.modifier.withType(UUID.class).read(0);
    }
    
    public void setSessionID(final UUID sessionId) {
        this.modifier.withType(UUID.class).write(0, sessionId);
    }
    
    public WrappedProfilePublicKey.WrappedProfileKeyData getProfilePublicKey() {
        return this.modifier.withType(MinecraftReflection.getProfilePublicKeyDataClass(), BukkitConverters.getWrappedPublicKeyDataConverter()).read(0);
    }
    
    public void setProfilePublicKey(final WrappedProfilePublicKey.WrappedProfileKeyData data) {
        this.modifier.withType(MinecraftReflection.getProfilePublicKeyDataClass(), BukkitConverters.getWrappedPublicKeyDataConverter()).write(0, data);
    }
    
    @Override
    protected void setHandle(final Object handle) {
        super.setHandle(handle);
        this.modifier = new StructureModifier<Object>(WrappedRemoteChatSessionData.HANDLE_TYPE).withTarget(handle);
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof WrappedRemoteChatSessionData && this.handle.equals(((WrappedRemoteChatSessionData)obj).getHandle());
    }
    
    @Override
    public String toString() {
        return this.handle.toString();
    }
    
    @Override
    public int hashCode() {
        return this.handle.hashCode();
    }
    
    @Nullable
    public static WrappedRemoteChatSessionData fromPlayer(final Player player) {
        if (WrappedRemoteChatSessionData.PLAYER_GET_HANDLE == null) {
            WrappedRemoteChatSessionData.PLAYER_GET_HANDLE = Accessors.getMethodAccessor(MinecraftReflection.getCraftPlayerClass(), "getHandle", (Class<?>[])new Class[0]);
        }
        if (WrappedRemoteChatSessionData.REMOTE_CHAT_SESSION_FIELD == null) {
            WrappedRemoteChatSessionData.REMOTE_CHAT_SESSION_FIELD = Accessors.getFieldAccessor(MinecraftReflection.getEntityPlayerClass(), MinecraftReflection.getRemoteChatSessionClass(), true);
        }
        if (WrappedRemoteChatSessionData.AS_DATA_METHOD == null) {
            WrappedRemoteChatSessionData.AS_DATA_METHOD = Accessors.getMethodAccessor(FuzzyReflection.fromClass(MinecraftReflection.getRemoteChatSessionClass(), true).getMethodListByParameters(WrappedRemoteChatSessionData.HANDLE_TYPE, (Class<?>[])new Class[0]).get(0));
        }
        final Object handle = WrappedRemoteChatSessionData.PLAYER_GET_HANDLE.invoke(player, new Object[0]);
        final Object remoteChatSession = WrappedRemoteChatSessionData.REMOTE_CHAT_SESSION_FIELD.get(handle);
        if (remoteChatSession == null) {
            return null;
        }
        final Object remoteChatSessionData = WrappedRemoteChatSessionData.AS_DATA_METHOD.invoke(remoteChatSession, new Object[0]);
        return (remoteChatSessionData == null) ? null : new WrappedRemoteChatSessionData(remoteChatSessionData);
    }
    
    static {
        HANDLE_TYPE = MinecraftReflection.getRemoteChatSessionDataClass();
    }
}
