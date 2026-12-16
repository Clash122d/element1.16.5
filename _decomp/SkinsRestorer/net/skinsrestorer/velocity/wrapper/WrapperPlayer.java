// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.velocity.wrapper;

import net.skinsrestorer.shared.subjects.AbstractSRCommandSender;
import com.velocitypowered.api.proxy.ServerConnection;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shared.subjects.SRPlayer;
import java.util.UUID;
import com.velocitypowered.api.proxy.messages.ChannelIdentifier;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import java.util.Optional;
import java.util.Locale;
import lombok.NonNull;
import com.velocitypowered.api.proxy.Player;
import net.skinsrestorer.shared.subjects.SRProxyPlayer;

public class WrapperPlayer extends WrapperCommandSender implements SRProxyPlayer
{
    @NonNull
    final Player player;
    
    @Override
    public Locale getLocale() {
        final Locale playerLocale = this.player.getEffectiveLocale();
        if (playerLocale == null) {
            return super.getLocale();
        }
        return playerLocale;
    }
    
    @Override
    public String getName() {
        return this.player.getUsername();
    }
    
    @Override
    public <P> P getAs(final Class<P> playerClass) {
        return playerClass.cast(this.player);
    }
    
    @Override
    public Optional<String> getCurrentServer() {
        return this.player.getCurrentServer().map(server -> server.getServerInfo().getName());
    }
    
    @Override
    public void sendToMessageChannel(final byte[] data) {
        this.player.getCurrentServer().map(server -> server.sendPluginMessage((ChannelIdentifier)MinecraftChannelIdentifier.from("sr:messagechannel"), data));
    }
    
    @Override
    public UUID getUniqueId() {
        return this.player.getUniqueId();
    }
    
    @Override
    public boolean canSee(final SRPlayer player) {
        return true;
    }
    
    protected WrapperPlayer(final WrapperPlayerBuilder<?, ?> b) {
        super(b);
        this.player = b.player;
        if (this.player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
    }
    
    @NotNull
    public static WrapperPlayerBuilder<?, ?> builder() {
        return new WrapperPlayerBuilderImpl();
    }
    
    public abstract static class WrapperPlayerBuilder<C extends WrapperPlayer, B extends WrapperPlayerBuilder<C, B>> extends WrapperCommandSenderBuilder<C, B>
    {
        Player player;
        
        @NotNull
        public B player(@NonNull final Player player) {
            if (player == null) {
                throw new NullPointerException("player is marked non-null but is null");
            }
            this.player = player;
            return this.self();
        }
        
        @Override
        protected abstract B self();
        
        @Override
        public abstract C build();
        
        @NotNull
        @Override
        public String toString() {
            return "WrapperPlayer.WrapperPlayerBuilder(super=" + (Object)super.toString() + ", player=" + this.player + ")";
        }
    }
    
    private static final class WrapperPlayerBuilderImpl extends WrapperPlayerBuilder<WrapperPlayer, WrapperPlayerBuilderImpl>
    {
        WrapperPlayerBuilderImpl() {
        }
        
        @Override
        protected WrapperPlayerBuilderImpl self() {
            return this;
        }
        
        @NotNull
        @Override
        public WrapperPlayer build() {
            return new WrapperPlayer(this);
        }
    }
}
