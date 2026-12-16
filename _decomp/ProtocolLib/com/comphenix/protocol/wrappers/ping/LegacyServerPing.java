// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers.ping;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.wrappers.BukkitConverters;
import com.google.common.collect.ImmutableList;
import org.bukkit.Server;
import org.bukkit.Bukkit;
import com.comphenix.protocol.wrappers.WrappedServerPing;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import com.comphenix.protocol.utility.MinecraftProtocolVersion;
import com.comphenix.protocol.utility.MinecraftVersion;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;
import com.comphenix.protocol.wrappers.WrappedGameProfile;
import com.comphenix.protocol.reflect.EquivalentConverter;
import com.comphenix.protocol.wrappers.AbstractWrapper;

public final class LegacyServerPing extends AbstractWrapper implements ServerPingImpl
{
    private static final Class<?> GAME_PROFILE;
    private static final EquivalentConverter<Iterable<? extends WrappedGameProfile>> PROFILE_CONVERT;
    private static final FieldAccessor ENTITY_HUMAN_PROFILE;
    private static final Class<?> GAME_PROFILE_ARRAY;
    private static final Class<?> SERVER_PING;
    private static final ConstructorAccessor SERVER_PING_CONSTRUCTOR;
    private static final FieldAccessor DESCRIPTION;
    private static final FieldAccessor PLAYERS;
    private static final FieldAccessor VERSION;
    private static final FieldAccessor FAVICON;
    private static final FieldAccessor[] BOOLEAN_ACCESSORS;
    private static final Class<?> PLAYERS_CLASS;
    private static final ConstructorAccessor PLAYERS_CONSTRUCTOR;
    private static final FieldAccessor[] PLAYERS_INTS;
    private static final FieldAccessor PLAYERS_PROFILES;
    private static final FieldAccessor PLAYERS_MAXIMUM;
    private static final FieldAccessor PLAYERS_ONLINE;
    private static final Class<?> GSON_CLASS;
    private static final MethodAccessor GSON_TO_JSON;
    private static final MethodAccessor GSON_FROM_JSON;
    private static final FieldAccessor PING_GSON;
    private static final Class<?> VERSION_CLASS;
    private static final ConstructorAccessor VERSION_CONSTRUCTOR;
    private static final FieldAccessor VERSION_NAME;
    private static final FieldAccessor VERSION_PROTOCOL;
    private Object players;
    private Object version;
    
    public LegacyServerPing() {
        super(MinecraftReflection.getServerPingClass());
        this.setHandle(LegacyServerPing.SERVER_PING_CONSTRUCTOR.invoke(new Object[0]));
        this.resetPlayers();
        this.resetVersion();
    }
    
    public LegacyServerPing(final Object handle) {
        super(MinecraftReflection.getServerPingClass());
        this.setHandle(handle);
        this.players = LegacyServerPing.PLAYERS.get(handle);
        this.version = LegacyServerPing.VERSION.get(handle);
    }
    
    @Override
    public void resetPlayers() {
        this.players = LegacyServerPing.PLAYERS_CONSTRUCTOR.invoke(0, 0);
        LegacyServerPing.PLAYERS.set(this.handle, this.players);
    }
    
    @Override
    public void resetVersion() {
        final MinecraftVersion minecraftVersion = MinecraftVersion.getCurrentVersion();
        this.version = LegacyServerPing.VERSION_CONSTRUCTOR.invoke(minecraftVersion.toString(), MinecraftProtocolVersion.getCurrentVersion());
        LegacyServerPing.VERSION.set(this.handle, this.version);
    }
    
    public static LegacyServerPing fromHandle(final Object handle) {
        return new LegacyServerPing(handle);
    }
    
    public static LegacyServerPing fromJson(final String json) {
        return fromHandle(LegacyServerPing.GSON_FROM_JSON.invoke(LegacyServerPing.PING_GSON.get(null), json, LegacyServerPing.SERVER_PING));
    }
    
    @Override
    public WrappedChatComponent getMotD() {
        return WrappedChatComponent.fromHandle(LegacyServerPing.DESCRIPTION.get(this.handle));
    }
    
    @Override
    public void setMotD(final WrappedChatComponent description) {
        LegacyServerPing.DESCRIPTION.set(this.handle, (description != null) ? description.getHandle() : null);
    }
    
    @Override
    public WrappedServerPing.CompressedImage getFavicon() {
        final String favicon = (String)LegacyServerPing.FAVICON.get(this.handle);
        return (favicon != null) ? WrappedServerPing.CompressedImage.fromEncodedText(favicon) : null;
    }
    
    @Override
    public void setFavicon(final WrappedServerPing.CompressedImage image) {
        LegacyServerPing.FAVICON.set(this.handle, (image != null) ? image.toEncodedText() : null);
    }
    
    @Deprecated
    @Override
    public boolean isChatPreviewEnabled() {
        return (boolean)LegacyServerPing.BOOLEAN_ACCESSORS[0].get(this.handle);
    }
    
    @Deprecated
    @Override
    public void setChatPreviewEnabled(final boolean chatPreviewEnabled) {
        LegacyServerPing.BOOLEAN_ACCESSORS[0].set(this.handle, chatPreviewEnabled);
    }
    
    @Override
    public boolean isEnforceSecureChat() {
        final int index = MinecraftVersion.FEATURE_PREVIEW_UPDATE.atOrAbove() ? 0 : 1;
        return (boolean)LegacyServerPing.BOOLEAN_ACCESSORS[index].get(this.handle);
    }
    
    @Override
    public void setEnforceSecureChat(final boolean enforceSecureChat) {
        final int index = MinecraftVersion.FEATURE_PREVIEW_UPDATE.atOrAbove() ? 0 : 1;
        LegacyServerPing.BOOLEAN_ACCESSORS[index].set(this.handle, enforceSecureChat);
    }
    
    @Override
    public int getPlayersOnline() {
        if (this.players == null) {
            throw new IllegalStateException("The player count has been hidden.");
        }
        return (int)LegacyServerPing.PLAYERS_ONLINE.get(this.players);
    }
    
    @Override
    public void setPlayersOnline(final int online) {
        if (this.players == null) {
            this.resetPlayers();
        }
        LegacyServerPing.PLAYERS_ONLINE.set(this.players, online);
    }
    
    @Override
    public int getPlayersMaximum() {
        if (this.players == null) {
            throw new IllegalStateException("The player maximum has been hidden.");
        }
        return (int)LegacyServerPing.PLAYERS_MAXIMUM.get(this.players);
    }
    
    @Override
    public void setPlayersMaximum(final int maximum) {
        if (this.players == null) {
            this.resetPlayers();
        }
        LegacyServerPing.PLAYERS_MAXIMUM.set(this.players, maximum);
    }
    
    @Override
    public void setPlayersVisible(final boolean visible) {
        if (this.arePlayersVisible() != visible) {
            if (visible) {
                final Server server = Bukkit.getServer();
                this.setPlayersMaximum(server.getMaxPlayers());
                this.setPlayersOnline(Bukkit.getOnlinePlayers().size());
            }
            else {
                LegacyServerPing.PLAYERS.set(this.handle, this.players = null);
            }
        }
    }
    
    @Override
    public String getJson() {
        return (String)LegacyServerPing.GSON_TO_JSON.invoke(LegacyServerPing.PING_GSON.get(null), this.getHandle());
    }
    
    @Override
    public boolean arePlayersVisible() {
        return this.players != null;
    }
    
    @Override
    public ImmutableList<WrappedGameProfile> getPlayers() {
        if (this.players == null) {
            return (ImmutableList<WrappedGameProfile>)ImmutableList.of();
        }
        final Object playerProfiles = LegacyServerPing.PLAYERS_PROFILES.get(this.players);
        if (playerProfiles == null) {
            return (ImmutableList<WrappedGameProfile>)ImmutableList.of();
        }
        return (ImmutableList<WrappedGameProfile>)ImmutableList.copyOf((Iterable)LegacyServerPing.PROFILE_CONVERT.getSpecific(playerProfiles));
    }
    
    @Override
    public void setPlayers(final Iterable<? extends WrappedGameProfile> playerSample) {
        if (this.players == null) {
            this.resetPlayers();
        }
        LegacyServerPing.PLAYERS_PROFILES.set(this.players, LegacyServerPing.PROFILE_CONVERT.getGeneric(playerSample));
    }
    
    @Override
    public String getVersionName() {
        return (String)LegacyServerPing.VERSION_NAME.get(this.version);
    }
    
    @Override
    public void setVersionName(final String name) {
        LegacyServerPing.VERSION_NAME.set(this.version, name);
    }
    
    @Override
    public int getVersionProtocol() {
        return (int)LegacyServerPing.VERSION_PROTOCOL.get(this.version);
    }
    
    @Override
    public void setVersionProtocol(final int protocol) {
        LegacyServerPing.VERSION_PROTOCOL.set(this.version, protocol);
    }
    
    public LegacyServerPing deepClone() {
        final LegacyServerPing copy = new LegacyServerPing();
        final WrappedChatComponent motd = this.getMotD();
        copy.setPlayers((Iterable<? extends WrappedGameProfile>)this.getPlayers());
        copy.setFavicon(this.getFavicon());
        copy.setMotD((motd != null) ? motd : null);
        copy.setVersionName(this.getVersionName());
        copy.setVersionProtocol(this.getVersionProtocol());
        if (this.arePlayersVisible()) {
            copy.setPlayersMaximum(this.getPlayersMaximum());
            copy.setPlayersOnline(this.getPlayersOnline());
        }
        else {
            copy.setPlayersVisible(false);
        }
        return copy;
    }
    
    public String toJson() {
        return (String)LegacyServerPing.GSON_TO_JSON.invoke(LegacyServerPing.PING_GSON.get(null), this.handle);
    }
    
    @Override
    public String toString() {
        return "WrappedServerPing< " + this.toJson() + ">";
    }
    
    static {
        GAME_PROFILE = MinecraftReflection.getGameProfileClass();
        PROFILE_CONVERT = BukkitConverters.getArrayConverter(LegacyServerPing.GAME_PROFILE, BukkitConverters.getWrappedGameProfileConverter());
        ENTITY_HUMAN_PROFILE = Accessors.getFieldAccessor(MinecraftReflection.getEntityPlayerClass().getSuperclass(), LegacyServerPing.GAME_PROFILE, true);
        GAME_PROFILE_ARRAY = MinecraftReflection.getArrayClass(LegacyServerPing.GAME_PROFILE);
        SERVER_PING = MinecraftReflection.getServerPingClass();
        SERVER_PING_CONSTRUCTOR = Accessors.getConstructorAccessor(LegacyServerPing.SERVER_PING, (Class<?>[])new Class[0]);
        DESCRIPTION = Accessors.getFieldAccessor(LegacyServerPing.SERVER_PING, MinecraftReflection.getIChatBaseComponentClass(), true);
        PLAYERS = Accessors.getFieldAccessor(LegacyServerPing.SERVER_PING, MinecraftReflection.getServerPingPlayerSampleClass(), true);
        VERSION = Accessors.getFieldAccessor(LegacyServerPing.SERVER_PING, MinecraftReflection.getServerPingServerDataClass(), true);
        FAVICON = Accessors.getFieldAccessor(LegacyServerPing.SERVER_PING, String.class, true);
        BOOLEAN_ACCESSORS = Accessors.getFieldAccessorArray(LegacyServerPing.SERVER_PING, Boolean.TYPE, true);
        PLAYERS_CLASS = MinecraftReflection.getServerPingPlayerSampleClass();
        PLAYERS_CONSTRUCTOR = Accessors.getConstructorAccessor(LegacyServerPing.PLAYERS_CLASS, Integer.TYPE, Integer.TYPE);
        PLAYERS_INTS = Accessors.getFieldAccessorArray(LegacyServerPing.PLAYERS_CLASS, Integer.TYPE, true);
        PLAYERS_PROFILES = Accessors.getFieldAccessor(LegacyServerPing.PLAYERS_CLASS, LegacyServerPing.GAME_PROFILE_ARRAY, true);
        PLAYERS_MAXIMUM = LegacyServerPing.PLAYERS_INTS[0];
        PLAYERS_ONLINE = LegacyServerPing.PLAYERS_INTS[1];
        GSON_CLASS = MinecraftReflection.getMinecraftGsonClass();
        GSON_TO_JSON = Accessors.getMethodAccessor(LegacyServerPing.GSON_CLASS, "toJson", Object.class);
        GSON_FROM_JSON = Accessors.getMethodAccessor(LegacyServerPing.GSON_CLASS, "fromJson", String.class, Class.class);
        PING_GSON = Accessors.getMemorizing(Accessors.getFieldAccessor(PacketType.Status.Server.SERVER_INFO.getPacketClass(), LegacyServerPing.GSON_CLASS, true));
        VERSION_CLASS = MinecraftReflection.getServerPingServerDataClass();
        VERSION_CONSTRUCTOR = Accessors.getConstructorAccessor(LegacyServerPing.VERSION_CLASS, String.class, Integer.TYPE);
        VERSION_NAME = Accessors.getFieldAccessor(LegacyServerPing.VERSION_CLASS, String.class, true);
        VERSION_PROTOCOL = Accessors.getFieldAccessor(LegacyServerPing.VERSION_CLASS, Integer.TYPE, true);
    }
}
