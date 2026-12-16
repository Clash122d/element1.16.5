// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import java.util.Objects;
import com.comphenix.protocol.reflect.StructureModifier;
import java.util.List;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.utility.MinecraftVersion;
import java.util.ArrayList;
import com.comphenix.protocol.reflect.EquivalentConverter;
import javax.annotation.Nullable;
import java.util.UUID;
import java.lang.reflect.Constructor;

public class PlayerInfoData
{
    private static Constructor<?> constructor;
    private final UUID profileId;
    private final int latency;
    private final boolean listed;
    private final EnumWrappers.NativeGameMode gameMode;
    private final WrappedGameProfile profile;
    private final WrappedChatComponent displayName;
    @Nullable
    private final WrappedRemoteChatSessionData remoteChatSessionData;
    @Nullable
    private final WrappedProfilePublicKey.WrappedProfileKeyData profileKeyData;
    
    public PlayerInfoData(final WrappedGameProfile profile, final int latency, final EnumWrappers.NativeGameMode gameMode, final WrappedChatComponent displayName) {
        this(profile, latency, gameMode, displayName, null);
    }
    
    public PlayerInfoData(final WrappedGameProfile profile, final int latency, final EnumWrappers.NativeGameMode gameMode, final WrappedChatComponent displayName, final WrappedProfilePublicKey.WrappedProfileKeyData keyData) {
        this(profile.getUUID(), latency, true, gameMode, profile, displayName, keyData);
    }
    
    public PlayerInfoData(final UUID profileId, final int latency, final boolean listed, final EnumWrappers.NativeGameMode gameMode, final WrappedGameProfile profile, final WrappedChatComponent displayName) {
        this(profileId, latency, listed, gameMode, profile, displayName, (WrappedRemoteChatSessionData)null);
    }
    
    @Deprecated
    public PlayerInfoData(final UUID profileId, final int latency, final boolean listed, final EnumWrappers.NativeGameMode gameMode, final WrappedGameProfile profile, final WrappedChatComponent displayName, @Nullable final WrappedProfilePublicKey.WrappedProfileKeyData profileKeyData) {
        this.profileId = profileId;
        this.latency = latency;
        this.listed = listed;
        this.gameMode = gameMode;
        this.profile = profile;
        this.displayName = displayName;
        this.profileKeyData = profileKeyData;
        this.remoteChatSessionData = null;
    }
    
    public PlayerInfoData(final UUID profileId, final int latency, final boolean listed, final EnumWrappers.NativeGameMode gameMode, final WrappedGameProfile profile, final WrappedChatComponent displayName, @Nullable final WrappedRemoteChatSessionData remoteChatSession) {
        this.profileId = profileId;
        this.latency = latency;
        this.listed = listed;
        this.gameMode = gameMode;
        this.profile = profile;
        this.displayName = displayName;
        this.profileKeyData = null;
        this.remoteChatSessionData = remoteChatSession;
    }
    
    public UUID getProfileId() {
        if (this.profileId == null && this.profile != null) {
            return this.profile.getUUID();
        }
        return this.profileId;
    }
    
    public WrappedGameProfile getProfile() {
        return this.profile;
    }
    
    @Deprecated
    public int getPing() {
        return this.latency;
    }
    
    public int getLatency() {
        return this.latency;
    }
    
    public boolean isListed() {
        return this.listed;
    }
    
    public EnumWrappers.NativeGameMode getGameMode() {
        return this.gameMode;
    }
    
    public WrappedChatComponent getDisplayName() {
        return this.displayName;
    }
    
    @Nullable
    public WrappedProfilePublicKey.WrappedProfileKeyData getProfileKeyData() {
        return (this.profileKeyData != null) ? this.profileKeyData : ((this.remoteChatSessionData != null) ? this.remoteChatSessionData.getProfilePublicKey() : null);
    }
    
    @Nullable
    public WrappedRemoteChatSessionData getRemoteChatSessionData() {
        return this.remoteChatSessionData;
    }
    
    public static EquivalentConverter<PlayerInfoData> getConverter() {
        return new EquivalentConverter<PlayerInfoData>() {
            @Override
            public Object getGeneric(final PlayerInfoData specific) {
                if (PlayerInfoData.constructor == null) {
                    try {
                        final List<Class<?>> args = new ArrayList<Class<?>>();
                        if (!MinecraftVersion.CAVES_CLIFFS_1.atOrAbove()) {
                            args.add(PacketType.Play.Server.PLAYER_INFO.getPacketClass());
                        }
                        if (MinecraftVersion.FEATURE_PREVIEW_UPDATE.atOrAbove()) {
                            args.add(UUID.class);
                        }
                        args.add(MinecraftReflection.getGameProfileClass());
                        if (MinecraftVersion.FEATURE_PREVIEW_UPDATE.atOrAbove()) {
                            args.add(Boolean.TYPE);
                        }
                        args.add(Integer.TYPE);
                        args.add(EnumWrappers.getGameModeClass());
                        args.add(MinecraftReflection.getIChatBaseComponentClass());
                        if (MinecraftVersion.FEATURE_PREVIEW_UPDATE.atOrAbove()) {
                            args.add(MinecraftReflection.getRemoteChatSessionDataClass());
                        }
                        else if (MinecraftVersion.WILD_UPDATE.atOrAbove()) {
                            args.add(MinecraftReflection.getProfilePublicKeyDataClass());
                        }
                        PlayerInfoData.constructor = MinecraftReflection.getPlayerInfoDataClass().getConstructor((Class<?>[])args.toArray(new Class[0]));
                    }
                    catch (final Exception e) {
                        throw new RuntimeException("Cannot find PlayerInfoData constructor.", e);
                    }
                }
                try {
                    final Object gameMode = EnumWrappers.getGameModeConverter().getGeneric(specific.gameMode);
                    final Object displayName = (specific.displayName != null) ? specific.displayName.handle : null;
                    final Object profile = (specific.profile != null) ? specific.profile.handle : null;
                    if (MinecraftVersion.FEATURE_PREVIEW_UPDATE.atOrAbove()) {
                        return PlayerInfoData.constructor.newInstance(specific.profileId, profile, specific.listed, specific.latency, gameMode, displayName, (specific.remoteChatSessionData != null) ? BukkitConverters.getWrappedRemoteChatSessionDataConverter().getGeneric(specific.remoteChatSessionData) : null);
                    }
                    if (MinecraftVersion.WILD_UPDATE.atOrAbove()) {
                        return PlayerInfoData.constructor.newInstance(profile, specific.latency, gameMode, displayName, (specific.profileKeyData == null) ? null : specific.profileKeyData.handle);
                    }
                    if (MinecraftVersion.CAVES_CLIFFS_1.atOrAbove()) {
                        return PlayerInfoData.constructor.newInstance(profile, specific.latency, gameMode, displayName);
                    }
                    return PlayerInfoData.constructor.newInstance(null, profile, specific.latency, gameMode, displayName);
                }
                catch (final Exception e) {
                    throw new RuntimeException("Failed to construct PlayerInfoData.", e);
                }
            }
            
            @Override
            public PlayerInfoData getSpecific(final Object generic) {
                if (!MinecraftReflection.isPlayerInfoData(generic)) {
                    return null;
                }
                final StructureModifier<Object> modifier = new StructureModifier<Object>(generic.getClass(), null, false).withTarget(generic);
                final StructureModifier<WrappedGameProfile> gameProfiles = modifier.withType(MinecraftReflection.getGameProfileClass(), BukkitConverters.getWrappedGameProfileConverter());
                final WrappedGameProfile gameProfile = gameProfiles.read(0);
                final StructureModifier<Integer> ints = modifier.withType(Integer.TYPE);
                final int latency = ints.read(0);
                final StructureModifier<EnumWrappers.NativeGameMode> gameModes = modifier.withType(EnumWrappers.getGameModeClass(), EnumWrappers.getGameModeConverter());
                final EnumWrappers.NativeGameMode gameMode = gameModes.read(0);
                final StructureModifier<WrappedChatComponent> displayNames = modifier.withType(MinecraftReflection.getIChatBaseComponentClass(), BukkitConverters.getWrappedChatComponentConverter());
                final WrappedChatComponent displayName = displayNames.read(0);
                if (MinecraftVersion.FEATURE_PREVIEW_UPDATE.atOrAbove()) {
                    return new PlayerInfoData(modifier.withType(UUID.class).read(0), latency, modifier.withType(Boolean.TYPE).read(0), gameMode, gameProfile, displayName, modifier.withType(MinecraftReflection.getRemoteChatSessionDataClass(), BukkitConverters.getWrappedRemoteChatSessionDataConverter()).read(0));
                }
                WrappedProfilePublicKey.WrappedProfileKeyData key = null;
                if (MinecraftVersion.WILD_UPDATE.atOrAbove()) {
                    final StructureModifier<WrappedProfilePublicKey.WrappedProfileKeyData> keyData = modifier.withType(MinecraftReflection.getProfilePublicKeyDataClass(), BukkitConverters.getWrappedPublicKeyDataConverter());
                    key = keyData.read(0);
                }
                return new PlayerInfoData(gameProfile, latency, gameMode, displayName, key);
            }
            
            @Override
            public Class<PlayerInfoData> getSpecificType() {
                return PlayerInfoData.class;
            }
        };
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (obj instanceof PlayerInfoData) {
            final PlayerInfoData other = (PlayerInfoData)obj;
            return Objects.equals(this.profile, other.profile) && Objects.equals(this.profileId, other.profileId) && this.latency == other.latency && this.gameMode == other.gameMode && Objects.equals(this.displayName, other.displayName) && this.listed == other.listed && Objects.equals(this.remoteChatSessionData, other.remoteChatSessionData) && Objects.equals(this.profileKeyData, other.profileKeyData);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.latency, this.gameMode, this.profile, this.displayName, this.profileKeyData, this.remoteChatSessionData, this.listed);
    }
    
    @Override
    public String toString() {
        if (MinecraftVersion.FEATURE_PREVIEW_UPDATE.atOrAbove()) {
            return String.format("PlayerInfoData[latency=%s, listed=%b, gameMode=%s, profile=%s, displayName=%s, remoteChatSession=%s]", this.latency, this.listed, this.gameMode, this.profile, this.displayName, this.remoteChatSessionData);
        }
        if (MinecraftVersion.WILD_UPDATE.atOrAbove()) {
            return String.format("PlayerInfoData[latency=%s, listed=%b, gameMode=%s, profile=%s, displayName=%s, profilePublicKey=%s]", this.latency, this.listed, this.gameMode, this.profile, this.displayName, this.profileKeyData);
        }
        return String.format("PlayerInfoData[latency=%s, gameMode=%s, profile=%s, displayName=%s]", this.latency, this.gameMode, this.profile, this.displayName);
    }
}
