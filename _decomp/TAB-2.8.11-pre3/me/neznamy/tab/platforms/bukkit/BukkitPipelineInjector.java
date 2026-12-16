// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit;

import java.util.Iterator;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.ArrayList;
import java.util.Collection;
import java.util.NoSuchElementException;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelDuplexHandler;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.platforms.bukkit.nms.NMSStorage;
import me.neznamy.tab.shared.features.PipelineInjector;

public class BukkitPipelineInjector extends PipelineInjector
{
    private final String INJECT_POSITION = "packet_handler";
    private NMSStorage nms;
    
    public BukkitPipelineInjector(final TAB tab, final NMSStorage nms) throws ClassNotFoundException {
        super(tab);
        this.nms = nms;
    }
    
    @Override
    public void inject(final TabPlayer player) {
        if (!player.getChannel().pipeline().names().contains("packet_handler")) {
            return;
        }
        this.uninject(player);
        try {
            player.getChannel().pipeline().addBefore("packet_handler", "TAB", (ChannelHandler)new ChannelDuplexHandler() {
                public void channelRead(final ChannelHandlerContext context, final Object packet) throws Exception {
                    try {
                        final Object modifiedPacket = BukkitPipelineInjector.this.tab.getFeatureManager().onPacketReceive(player, packet);
                        if (modifiedPacket != null) {
                            super.channelRead(context, modifiedPacket);
                        }
                    }
                    catch (final Throwable e) {
                        BukkitPipelineInjector.this.tab.getErrorManager().printError("An error occurred when reading packets", e);
                    }
                }
                
                public void write(final ChannelHandlerContext context, final Object packet, final ChannelPromise channelPromise) throws Exception {
                    try {
                        if (BukkitPipelineInjector.this.nms.PacketPlayOutPlayerInfo.isInstance(packet)) {
                            super.write(context, BukkitPipelineInjector.this.tab.getFeatureManager().onPacketPlayOutPlayerInfo(player, packet), channelPromise);
                            return;
                        }
                        if (BukkitPipelineInjector.this.tab.getFeatureManager().getNameTagFeature() != null && BukkitPipelineInjector.this.nms.PacketPlayOutScoreboardTeam.isInstance(packet)) {
                            BukkitPipelineInjector.this.modifyPlayers(packet);
                            super.write(context, packet, channelPromise);
                            return;
                        }
                        if (BukkitPipelineInjector.this.nms.PacketPlayOutScoreboardDisplayObjective.isInstance(packet) && BukkitPipelineInjector.this.tab.getFeatureManager().onDisplayObjective(player, packet)) {
                            return;
                        }
                        if (BukkitPipelineInjector.this.nms.PacketPlayOutScoreboardObjective.isInstance(packet)) {
                            BukkitPipelineInjector.this.tab.getFeatureManager().onObjective(player, packet);
                        }
                        if (BukkitPipelineInjector.this.nms.PacketPlayOutPlayerListHeaderFooter.isInstance(packet) && BukkitPipelineInjector.this.tab.getFeatureManager().onHeaderFooter(player, packet)) {
                            return;
                        }
                        BukkitPipelineInjector.this.tab.getFeatureManager().onPacketSend(player, packet);
                    }
                    catch (final Throwable e) {
                        BukkitPipelineInjector.this.tab.getErrorManager().printError("An error occurred when reading packets", e);
                    }
                    super.write(context, packet, channelPromise);
                }
            });
        }
        catch (final NoSuchElementException | IllegalArgumentException ex) {}
    }
    
    @Override
    public void uninject(final TabPlayer player) {
        try {
            if (player.getChannel().pipeline().names().contains("TAB")) {
                player.getChannel().pipeline().remove("TAB");
            }
        }
        catch (final NoSuchElementException ex) {}
    }
    
    private void modifyPlayers(final Object packetPlayOutScoreboardTeam) throws Exception {
        final long time = System.nanoTime();
        if (this.nms.PacketPlayOutScoreboardTeam_SIGNATURE.getInt(packetPlayOutScoreboardTeam) != 69) {
            final Collection<String> players = (Collection<String>)this.nms.PacketPlayOutScoreboardTeam_PLAYERS.get(packetPlayOutScoreboardTeam);
            final Collection<String> newList = new ArrayList<String>();
            for (final String entry : players) {
                final TabPlayer p = this.tab.getPlayer(entry);
                if (p == null) {
                    newList.add(entry);
                }
                else if (this.tab.getFeatureManager().getNameTagFeature().isDisabledWorld(p.getWorldName())) {
                    newList.add(entry);
                }
                else {
                    this.logTeamOverride((String)this.nms.PacketPlayOutScoreboardTeam_NAME.get(packetPlayOutScoreboardTeam), entry);
                }
            }
            this.nms.PacketPlayOutScoreboardTeam_PLAYERS.set(packetPlayOutScoreboardTeam, newList);
        }
        this.tab.getCPUManager().addTime(TabFeature.NAMETAGS, UsageType.ANTI_OVERRIDE, System.nanoTime() - time);
    }
}
