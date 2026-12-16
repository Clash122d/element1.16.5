// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.nms;

import java.util.Iterator;
import org.bukkit.Bukkit;
import java.util.Collections;
import java.util.List;
import io.netty.channel.EventLoop;
import eu.decentsoftware.holograms.api.utils.Log;
import io.netty.channel.ChannelPipeline;
import java.util.function.Consumer;
import io.netty.channel.ChannelHandler;
import org.bukkit.entity.Player;

public class PacketListener
{
    private static final String IDENTIFIER = "DecentHolograms";
    private final NMS nms;
    
    public PacketListener() {
        this.nms = NMS.getInstance();
        this.hookAll();
    }
    
    public void destroy() {
        this.unhookAll();
    }
    
    public void hook(final Player player) {
        this.executeOnPipeline(player, pipeline -> {
            if (pipeline.get("DecentHolograms") != null) {
                pipeline.remove("DecentHolograms");
            }
            pipeline.addBefore("packet_handler", "DecentHolograms", (ChannelHandler)new PacketHandlerCustom(player));
        });
    }
    
    public void unhook(final Player player) {
        this.executeOnPipeline(player, pipeline -> {
            if (pipeline.get("DecentHolograms") != null) {
                pipeline.remove("DecentHolograms");
            }
        });
    }
    
    private void executeOnPipeline(final Player player, final Consumer<ChannelPipeline> consumer) {
        try {
            if (!player.isOnline()) {
                return;
            }
            final ChannelPipeline pipeline = this.nms.getPipeline(player);
            final EventLoop eventLoop = pipeline.channel().eventLoop();
            if (eventLoop.inEventLoop()) {
                consumer.accept(pipeline);
            }
            else {
                eventLoop.execute(() -> this.executeOnPipeline(player, consumer));
            }
        }
        catch (final Exception e) {
            final List<String> availableElements = this.getAvailableElements(player);
            Log.warn("Failed to modify player's pipeline. player: %s, availableElements: %s", e, player.getName(), availableElements);
        }
    }
    
    private List<String> getAvailableElements(final Player player) {
        try {
            final ChannelPipeline pipeline = this.nms.getPipeline(player);
            return pipeline.names();
        }
        catch (final Exception e) {
            Log.warn("Failed to get available elements in player's pipeline.", e);
            return Collections.emptyList();
        }
    }
    
    public void hookAll() {
        for (final Player player : Bukkit.getOnlinePlayers()) {
            this.hook(player);
        }
    }
    
    public void unhookAll() {
        for (final Player player : Bukkit.getOnlinePlayers()) {
            this.unhook(player);
        }
    }
}
