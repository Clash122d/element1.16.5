// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.wrapper;

import net.skinsrestorer.shared.subjects.AbstractSRCommandSender;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import org.bukkit.plugin.Plugin;
import net.skinsrestorer.shared.subjects.SRPlayer;
import java.util.UUID;
import net.skinsrestorer.shared.utils.LocaleParser;
import java.util.Locale;
import lombok.NonNull;
import org.bukkit.entity.Player;
import net.skinsrestorer.shared.subjects.SRServerPlayer;

public class WrapperPlayer extends WrapperCommandSender implements SRServerPlayer
{
    @NonNull
    final Player player;
    
    @Override
    public Locale getLocale() {
        try {
            return LocaleParser.parseLocale(this.player.getLocale()).orElseGet(() -> super.getLocale());
        }
        catch (final NoSuchMethodError ignored) {
            return super.getLocale();
        }
    }
    
    @Override
    public <P> P getAs(final Class<P> playerClass) {
        return playerClass.cast(this.player);
    }
    
    @Override
    public UUID getUniqueId() {
        return this.player.getUniqueId();
    }
    
    @Override
    public String getName() {
        return this.player.getName();
    }
    
    @Override
    public boolean canSee(final SRPlayer player) {
        return this.player.canSee((Player)player.getAs(Player.class));
    }
    
    @Override
    public void closeInventory() {
        this.player.closeInventory();
    }
    
    @Override
    public void sendToMessageChannel(final byte[] data) {
        this.player.sendPluginMessage((Plugin)this.adapter.getPluginInstance(), "sr:messagechannel", data);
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
