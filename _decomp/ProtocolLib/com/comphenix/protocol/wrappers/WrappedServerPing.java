// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.google.common.base.Splitter;
import io.netty.buffer.ByteBuf;
import java.nio.charset.StandardCharsets;
import io.netty.handler.codec.base64.Base64;
import io.netty.buffer.Unpooled;
import java.io.ByteArrayInputStream;
import java.awt.image.BufferedImage;
import java.io.OutputStream;
import javax.imageio.ImageIO;
import java.io.ByteArrayOutputStream;
import java.awt.image.RenderedImage;
import java.io.IOException;
import com.google.common.io.ByteStreams;
import java.io.InputStream;
import com.google.common.base.Preconditions;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.utility.MinecraftReflection;
import java.util.Iterator;
import java.util.List;
import com.comphenix.protocol.injector.BukkitUnwrapper;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import com.google.common.collect.ImmutableList;
import com.comphenix.protocol.wrappers.ping.LegacyServerPing;
import com.comphenix.protocol.wrappers.ping.ServerPingRecord;
import com.comphenix.protocol.utility.MinecraftVersion;
import com.comphenix.protocol.wrappers.ping.ServerPingImpl;
import com.comphenix.protocol.reflect.accessors.FieldAccessor;

public class WrappedServerPing implements ClonableWrapper
{
    private static final Class<?> GAME_PROFILE;
    private static final FieldAccessor ENTITY_HUMAN_PROFILE;
    private final ServerPingImpl impl;
    
    public WrappedServerPing() {
        this.impl = newImpl();
    }
    
    private WrappedServerPing(final Object handle) {
        this.impl = newImpl(handle);
    }
    
    private static ServerPingImpl newImpl() {
        if (MinecraftVersion.FEATURE_PREVIEW_2.atOrAbove()) {
            return new ServerPingRecord();
        }
        return new LegacyServerPing();
    }
    
    private static ServerPingImpl newImpl(final Object handle) {
        if (MinecraftVersion.FEATURE_PREVIEW_2.atOrAbove()) {
            return new ServerPingRecord(handle);
        }
        return new LegacyServerPing(handle);
    }
    
    private void resetPlayers() {
        this.impl.resetPlayers();
    }
    
    private void resetVersion() {
        this.impl.resetVersion();
    }
    
    public static WrappedServerPing fromHandle(final Object handle) {
        return new WrappedServerPing(handle);
    }
    
    public static WrappedServerPing fromJson(final String json) {
        if (MinecraftVersion.FEATURE_PREVIEW_2.atOrAbove()) {
            return new WrappedServerPing(ServerPingRecord.fromJson(json).getHandle());
        }
        return new WrappedServerPing(LegacyServerPing.fromJson(json));
    }
    
    public WrappedChatComponent getMotD() {
        return this.impl.getMotD();
    }
    
    public void setMotD(final WrappedChatComponent description) {
        this.impl.setMotD(description);
    }
    
    public void setMotD(final String message) {
        this.setMotD(WrappedChatComponent.fromLegacyText(message));
    }
    
    public CompressedImage getFavicon() {
        return this.impl.getFavicon();
    }
    
    public void setFavicon(final CompressedImage image) {
        this.impl.setFavicon(image);
    }
    
    @Deprecated
    public boolean isChatPreviewEnabled() {
        return this.impl.isChatPreviewEnabled();
    }
    
    @Deprecated
    public void setChatPreviewEnabled(final boolean chatPreviewEnabled) {
        this.impl.setChatPreviewEnabled(chatPreviewEnabled);
    }
    
    public boolean isEnforceSecureChat() {
        return this.impl.isEnforceSecureChat();
    }
    
    public void setEnforceSecureChat(final boolean enforceSecureChat) {
        this.impl.setEnforceSecureChat(enforceSecureChat);
    }
    
    public int getPlayersOnline() {
        return this.impl.getPlayersOnline();
    }
    
    public void setPlayersOnline(final int online) {
        this.impl.setPlayersOnline(online);
    }
    
    public int getPlayersMaximum() {
        return this.impl.getPlayersMaximum();
    }
    
    public void setPlayersMaximum(final int maximum) {
        this.impl.setPlayersMaximum(maximum);
    }
    
    public void setPlayersVisible(final boolean visible) {
        if (this.isPlayersVisible() != visible) {
            this.impl.setPlayersVisible(visible);
        }
    }
    
    public boolean isPlayersVisible() {
        return this.impl.arePlayersVisible();
    }
    
    public ImmutableList<WrappedGameProfile> getPlayers() {
        return this.impl.getPlayers();
    }
    
    public void setPlayers(final Iterable<? extends WrappedGameProfile> profile) {
        if (!this.isPlayersVisible()) {
            this.resetPlayers();
        }
        this.impl.setPlayers(profile);
    }
    
    public void setBukkitPlayers(final Iterable<? extends Player> players) {
        final List<WrappedGameProfile> profiles = new ArrayList<WrappedGameProfile>();
        for (final Player player : players) {
            final Object profile = WrappedServerPing.ENTITY_HUMAN_PROFILE.get(BukkitUnwrapper.getInstance().unwrapItem(player));
            profiles.add(WrappedGameProfile.fromHandle(profile));
        }
        this.setPlayers(profiles);
    }
    
    public String getVersionName() {
        return this.impl.getVersionName();
    }
    
    public void setVersionName(final String name) {
        this.impl.setVersionName(name);
    }
    
    public int getVersionProtocol() {
        return this.impl.getVersionProtocol();
    }
    
    public void setVersionProtocol(final int protocol) {
        this.impl.setVersionProtocol(protocol);
    }
    
    @Override
    public Object getHandle() {
        return this.impl.getHandle();
    }
    
    @Override
    public WrappedServerPing deepClone() {
        final WrappedServerPing copy = new WrappedServerPing();
        final WrappedChatComponent motd = this.getMotD();
        copy.setPlayers((Iterable<? extends WrappedGameProfile>)this.getPlayers());
        copy.setFavicon(this.getFavicon());
        copy.setMotD((motd != null) ? motd.deepClone() : null);
        copy.setVersionName(this.getVersionName());
        copy.setVersionProtocol(this.getVersionProtocol());
        if (this.isPlayersVisible()) {
            copy.setPlayersMaximum(this.getPlayersMaximum());
            copy.setPlayersOnline(this.getPlayersOnline());
        }
        else {
            copy.setPlayersVisible(false);
        }
        return copy;
    }
    
    public String toJson() {
        return this.impl.getJson();
    }
    
    @Override
    public String toString() {
        return "WrappedServerPing< " + this.toJson() + ">";
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof WrappedServerPing && this.getHandle().equals(((WrappedServerPing)obj).getHandle());
    }
    
    @Override
    public int hashCode() {
        return this.getHandle().hashCode();
    }
    
    static {
        GAME_PROFILE = MinecraftReflection.getGameProfileClass();
        ENTITY_HUMAN_PROFILE = Accessors.getFieldAccessor(MinecraftReflection.getEntityPlayerClass().getSuperclass(), WrappedServerPing.GAME_PROFILE, true);
    }
    
    public static class CompressedImage
    {
        protected volatile String mime;
        protected volatile byte[] data;
        protected volatile String encoded;
        
        protected CompressedImage() {
        }
        
        public CompressedImage(final String mime, final byte[] data) {
            this.mime = (String)Preconditions.checkNotNull((Object)mime, (Object)"mime cannot be NULL");
            this.data = (byte[])Preconditions.checkNotNull((Object)data, (Object)"data cannot be NULL");
        }
        
        public static CompressedImage fromPng(final InputStream input) throws IOException {
            return new CompressedImage("image/png", ByteStreams.toByteArray(input));
        }
        
        public static CompressedImage fromPng(final byte[] data) {
            return new CompressedImage("image/png", data);
        }
        
        public static CompressedImage fromBase64Png(final String base64) {
            try {
                return new EncodedCompressedImage("data:image/png;base64," + base64);
            }
            catch (final IllegalArgumentException e) {
                throw new IllegalArgumentException("Must be a pure base64 encoded string. Cannot be an encoded text.", e);
            }
        }
        
        public static CompressedImage fromPng(final RenderedImage image) throws IOException {
            final ByteArrayOutputStream output = new ByteArrayOutputStream();
            ImageIO.write(image, "png", output);
            return new CompressedImage("image/png", output.toByteArray());
        }
        
        public static CompressedImage fromEncodedText(final String text) {
            return new EncodedCompressedImage(text);
        }
        
        public String getMime() {
            return this.mime;
        }
        
        public byte[] getDataCopy() {
            return this.getData().clone();
        }
        
        protected byte[] getData() {
            return this.data;
        }
        
        public BufferedImage getImage() throws IOException {
            return ImageIO.read(new ByteArrayInputStream(this.getData()));
        }
        
        public String toEncodedText() {
            if (this.encoded == null) {
                final ByteBuf buffer = Unpooled.wrappedBuffer(this.getDataCopy());
                this.encoded = "data:" + this.getMime() + ";base64," + Base64.encode(buffer).toString(StandardCharsets.UTF_8);
            }
            return this.encoded;
        }
    }
    
    private static class EncodedCompressedImage extends CompressedImage
    {
        public EncodedCompressedImage(final String encoded) {
            this.encoded = (String)Preconditions.checkNotNull((Object)encoded, (Object)"encoded favicon cannot be NULL");
        }
        
        protected void initialize() {
            if (this.mime == null || this.data == null) {
                this.decode();
            }
        }
        
        protected void decode() {
            for (final String segment : Splitter.on(";").split((CharSequence)this.encoded)) {
                if (segment.startsWith("data:")) {
                    this.mime = segment.substring(5);
                }
                else {
                    if (!segment.startsWith("base64,")) {
                        continue;
                    }
                    final byte[] encoded = segment.substring(7).getBytes(StandardCharsets.UTF_8);
                    final ByteBuf decoded = Base64.decode(Unpooled.wrappedBuffer(encoded));
                    final byte[] data = new byte[decoded.readableBytes()];
                    decoded.readBytes(data);
                    this.data = data;
                }
            }
        }
        
        @Override
        protected byte[] getData() {
            this.initialize();
            return super.getData();
        }
        
        @Override
        public String getMime() {
            this.initialize();
            return super.getMime();
        }
        
        @Override
        public String toEncodedText() {
            return this.encoded;
        }
    }
}
