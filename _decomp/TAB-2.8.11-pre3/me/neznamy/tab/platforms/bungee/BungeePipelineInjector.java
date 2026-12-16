// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bungee;

import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.Lists;
import java.util.NoSuchElementException;
import io.netty.channel.ChannelHandler;
import net.md_5.bungee.protocol.packet.Login;
import net.md_5.bungee.protocol.packet.PlayerListHeaderFooter;
import net.md_5.bungee.protocol.packet.ScoreboardObjective;
import net.md_5.bungee.protocol.packet.ScoreboardDisplay;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.cpu.TabFeature;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.protocol.DefinedPacket;
import io.netty.buffer.ByteBuf;
import net.md_5.bungee.protocol.packet.Team;
import net.md_5.bungee.protocol.packet.PlayerListItem;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelDuplexHandler;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.PipelineInjector;

public class BungeePipelineInjector extends PipelineInjector
{
    private final String INJECT_POSITION = "inbound-boss";
    
    public BungeePipelineInjector(final TAB tab) {
        super(tab);
    }
    
    @Override
    public void inject(final TabPlayer player) {
        if (player.getVersion().getMinorVersion() < 8) {
            return;
        }
        this.uninject(player);
        try {
            player.getChannel().pipeline().addBefore("inbound-boss", "TAB", (ChannelHandler)new ChannelDuplexHandler() {
                public void write(final ChannelHandlerContext context, final Object packet, final ChannelPromise channelPromise) throws Exception {
                    try {
                        if (packet instanceof PlayerListItem) {
                            super.write(context, BungeePipelineInjector.this.tab.getFeatureManager().onPacketPlayOutPlayerInfo(player, packet), channelPromise);
                            return;
                        }
                        if (BungeePipelineInjector.this.tab.getFeatureManager().isFeatureEnabled("nametag16")) {
                            if (packet instanceof Team) {
                                BungeePipelineInjector.this.modifyPlayers((Team)packet);
                                super.write(context, packet, channelPromise);
                                return;
                            }
                            if (packet instanceof ByteBuf) {
                                final long time = System.nanoTime();
                                final ByteBuf buf = (ByteBuf)packet;
                                final int marker = buf.readerIndex();
                                final int packetId = buf.readByte();
                                if (packetId == ((BungeeTabPlayer)player).getPacketId((Class<? extends DefinedPacket>)Team.class)) {
                                    final Team team = new Team();
                                    team.read(buf, (ProtocolConstants.Direction)null, ((ProxiedPlayer)player.getPlayer()).getPendingConnection().getVersion());
                                    buf.release();
                                    BungeePipelineInjector.this.tab.getCPUManager().addTime(TabFeature.NAMETAGS, UsageType.ANTI_OVERRIDE, System.nanoTime() - time);
                                    BungeePipelineInjector.this.modifyPlayers(team);
                                    super.write(context, (Object)team, channelPromise);
                                    return;
                                }
                                if (packetId + 128 == ((BungeeTabPlayer)player).getPacketId((Class<? extends DefinedPacket>)Team.class)) {
                                    buf.release();
                                    return;
                                }
                                buf.readerIndex(marker);
                            }
                        }
                        if (packet instanceof ScoreboardDisplay && BungeePipelineInjector.this.tab.getFeatureManager().onDisplayObjective(player, packet)) {
                            return;
                        }
                        if (packet instanceof ScoreboardObjective) {
                            BungeePipelineInjector.this.tab.getFeatureManager().onObjective(player, packet);
                        }
                        if (packet instanceof PlayerListHeaderFooter && BungeePipelineInjector.this.tab.getFeatureManager().onHeaderFooter(player, packet)) {
                            return;
                        }
                        if (packet instanceof Login) {
                            super.write(context, packet, channelPromise);
                            BungeePipelineInjector.this.tab.getFeatureManager().onLoginPacket(player);
                            return;
                        }
                    }
                    catch (final Throwable e) {
                        BungeePipelineInjector.this.tab.getErrorManager().printError("An error occurred when analyzing packets for player " + player.getName() + " with client version " + player.getVersion().getFriendlyName(), e);
                    }
                    super.write(context, packet, channelPromise);
                }
            });
        }
        catch (final NoSuchElementException | IllegalArgumentException ex) {}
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
        if (packet.getPlayers() == null) {
            return;
        }
        if (packet.getFriendlyFire() != 69) {
            final Collection<String> col = Lists.newArrayList((Object[])packet.getPlayers());
            for (final TabPlayer p : this.tab.getPlayers()) {
                if (col.contains(p.getName()) && !this.tab.getFeatureManager().getNameTagFeature().isDisabledWorld(p.getWorldName())) {
                    this.logTeamOverride(packet.getName(), p.getName());
                    col.remove(p.getName());
                }
            }
            packet.setPlayers((String[])col.toArray(new String[0]));
        }
        this.tab.getCPUManager().addTime(TabFeature.NAMETAGS, UsageType.ANTI_OVERRIDE, System.nanoTime() - time);
    }
}
