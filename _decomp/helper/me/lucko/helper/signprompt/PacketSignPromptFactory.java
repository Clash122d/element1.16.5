// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.signprompt;

import com.comphenix.protocol.events.PacketEvent;
import me.lucko.helper.event.ProtocolSubscription;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.md_5.bungee.api.chat.BaseComponent;
import java.util.function.Function;
import com.comphenix.protocol.wrappers.ComponentConverter;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import com.comphenix.protocol.wrappers.nbt.NbtCompound;
import org.bukkit.Location;
import me.lucko.helper.Schedulers;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import me.lucko.helper.reflect.MinecraftVersions;
import me.lucko.helper.reflect.MinecraftVersion;
import java.util.concurrent.atomic.AtomicBoolean;
import me.lucko.helper.protocol.Protocol;
import com.comphenix.protocol.wrappers.nbt.NbtFactory;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.wrappers.BlockPosition;
import me.lucko.helper.utils.Players;
import org.bukkit.Material;
import java.util.List;
import javax.annotation.Nonnull;
import org.bukkit.entity.Player;

public class PacketSignPromptFactory implements SignPromptFactory
{
    @Override
    public void openPrompt(@Nonnull final Player player, @Nonnull final List<String> lines, @Nonnull final ResponseHandler responseHandler) {
        final Location location = player.getLocation().clone();
        location.setY(255.0);
        Players.sendBlockChange(player, location, Material.WALL_SIGN);
        final BlockPosition position = new BlockPosition(location.toVector());
        final PacketContainer writeToSign = new PacketContainer(PacketType.Play.Server.TILE_ENTITY_DATA);
        writeToSign.getBlockPositionModifier().write(0, (Object)position);
        writeToSign.getIntegers().write(0, (Object)9);
        final NbtCompound compound = NbtFactory.ofCompound("");
        for (int i = 0; i < 4; ++i) {
            compound.put("Text" + (i + 1), "{\"text\":\"" + ((lines.size() > i) ? lines.get(i) : "") + "\"}");
        }
        compound.put("id", "minecraft:sign");
        compound.put("x", position.getX());
        compound.put("y", position.getY());
        compound.put("z", position.getZ());
        writeToSign.getNbtModifier().write(0, (Object)compound);
        Protocol.sendPacket(player, writeToSign);
        final PacketContainer openSign = new PacketContainer(PacketType.Play.Server.OPEN_SIGN_EDITOR);
        openSign.getBlockPositionModifier().write(0, (Object)position);
        Protocol.sendPacket(player, openSign);
        final AtomicBoolean active = new AtomicBoolean(true);
        Protocol.subscribe(PacketType.Play.Client.UPDATE_SIGN).filter(e -> e.getPlayer().getUniqueId().equals(player.getUniqueId())).biHandler((sub, event) -> {
            if (!(!active.getAndSet(false))) {
                final PacketContainer container = event.getPacket();
                List<String> inputForLegacyVersions = null;
                if (MinecraftVersion.getRuntimeVersion().isAfterOrEq(MinecraftVersions.v1_9)) {
                    new(java.util.ArrayList.class)();
                    new ArrayList(Arrays.asList((String[])container.getStringArrays().read(0)));
                }
                else {
                    inputForLegacyVersions = this.getInputForLegacyVersions(container);
                }
                final List<String> input = inputForLegacyVersions;
                final Response response = responseHandler.handleResponse(input);
                if (response == Response.TRY_AGAIN) {
                    Schedulers.sync().runLater(() -> {
                        if (player.isOnline()) {
                            this.openPrompt(player, lines, responseHandler);
                        }
                        return;
                    }, 1L);
                }
                sub.close();
                Players.sendBlockChange(player, location, Material.AIR);
            }
        });
    }
    
    private List<String> getInputForLegacyVersions(final PacketContainer container) {
        final WrappedChatComponent[] components = (WrappedChatComponent[])container.getChatComponentArrays().read(0);
        return Arrays.stream(components).map((Function<? super WrappedChatComponent, ?>)ComponentConverter::fromWrapper).map((Function<? super Object, ?>)BaseComponent::toPlainText).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
}
