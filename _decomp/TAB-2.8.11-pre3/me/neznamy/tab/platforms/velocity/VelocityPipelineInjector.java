// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.velocity;

import java.util.Iterator;
import java.util.Collection;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.cpu.TabFeature;
import com.google.common.collect.Lists;
import io.netty.channel.ChannelHandler;
import com.velocitypowered.proxy.protocol.packet.ScoreboardObjective;
import com.velocitypowered.proxy.protocol.packet.ScoreboardDisplay;
import com.velocitypowered.proxy.protocol.packet.Team;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelDuplexHandler;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.PipelineInjector;

public class VelocityPipelineInjector extends PipelineInjector
{
    private final String INJECT_POSITION = "handler";
    
    public VelocityPipelineInjector(final TAB tab) {
        super(tab);
    }
    
    @Override
    public void inject(final TabPlayer player) {
        if (player.getVersion().getMinorVersion() < 8) {
            return;
        }
        this.uninject(player);
        player.getChannel().pipeline().addBefore("handler", "TAB", (ChannelHandler)new ChannelDuplexHandler() {
            public void write(final ChannelHandlerContext context, final Object packet, final ChannelPromise channelPromise) throws Exception {
                try {
                    if (packet.getClass().getSimpleName().equals("PlayerListItem")) {
                        super.write(context, VelocityPipelineInjector.this.tab.getFeatureManager().onPacketPlayOutPlayerInfo(player, packet), channelPromise);
                        return;
                    }
                    if (packet instanceof Team && VelocityPipelineInjector.this.tab.getFeatureManager().isFeatureEnabled("nametag16")) {
                        VelocityPipelineInjector.this.modifyPlayers((Team)packet);
                        super.write(context, packet, channelPromise);
                        return;
                    }
                    if (packet.getClass().getSimpleName().equals("JoinGame")) {
                        super.write(context, packet, channelPromise);
                        VelocityPipelineInjector.this.tab.getFeatureManager().onLoginPacket(player);
                        return;
                    }
                    if (packet instanceof ScoreboardDisplay && VelocityPipelineInjector.this.tab.getFeatureManager().onDisplayObjective(player, packet)) {
                        return;
                    }
                    if (packet instanceof ScoreboardObjective) {
                        VelocityPipelineInjector.this.tab.getFeatureManager().onObjective(player, packet);
                    }
                    if (packet.getClass().getSimpleName().equals("HeaderAndFooter") && VelocityPipelineInjector.this.tab.getFeatureManager().onHeaderFooter(player, packet)) {
                        return;
                    }
                }
                catch (final Throwable e) {
                    VelocityPipelineInjector.this.tab.getErrorManager().printError("An error occurred when analyzing packets for player " + player.getName() + " with client version " + player.getVersion().getFriendlyName(), e);
                }
                super.write(context, packet, channelPromise);
            }
        });
    }
    
    @Override
    public void uninject(final TabPlayer player) {
        if (player.getVersion().getMinorVersion() < 8) {
            return;
        }
        if (player.getChannel().pipeline().names().contains("TAB")) {
            player.getChannel().pipeline().remove("TAB");
        }
    }
    
    private void modifyPlayers(final Team packet) {
        final long time = System.nanoTime();
        if (packet.players == null) {
            return;
        }
        if (packet.getFriendlyFire() != 69) {
            final Collection<String> col = Lists.newArrayList((Object[])packet.getPlayers());
            for (final TabPlayer p : this.tab.getPlayers()) {
                if (col.contains(p.getName()) && !this.tab.getFeatureManager().getNameTagFeature().isDisabledWorld(p.getWorldName())) {
                    this.logTeamOverride(packet.name, p.getName());
                    col.remove(p.getName());
                }
            }
            packet.players = col.toArray(new String[0]);
        }
        this.tab.getCPUManager().addTime(TabFeature.NAMETAGS, UsageType.ANTI_OVERRIDE, System.nanoTime() - time);
    }
}
