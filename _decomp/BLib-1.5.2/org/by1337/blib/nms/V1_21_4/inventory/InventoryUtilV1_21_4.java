// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.V1_21_4.inventory;

import java.lang.reflect.Field;
import org.by1337.blib.util.invoke.LambdaMetafactoryUtil;
import org.bukkit.entity.Player;
import java.util.Iterator;
import java.util.List;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import io.papermc.paper.adventure.PaperAdventure;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import java.util.Collection;
import org.bukkit.entity.HumanEntity;
import java.util.ArrayList;
import net.kyori.adventure.text.Component;
import org.bukkit.inventory.Inventory;
import net.minecraft.server.level.ServerPlayer;
import java.util.function.BiConsumer;
import org.by1337.blib.inventory.InventoryUtil;

public class InventoryUtilV1_21_4 implements InventoryUtil
{
    private static final BiConsumer<ServerPlayer, Integer> CONTAINER_UPDATE_DELAY;
    
    @Override
    public void sendFakeTitle(final Inventory inventory, final Component newTitle) {
        final List<HumanEntity> list = new ArrayList<HumanEntity>(inventory.getViewers());
        for (final HumanEntity humanEntity : list) {
            if (humanEntity instanceof final CraftPlayer craftPlayer) {
                final ServerPlayer serverPlayer = craftPlayer.getHandle();
                final ClientboundOpenScreenPacket packet = new ClientboundOpenScreenPacket(serverPlayer.containerMenu.containerId, serverPlayer.containerMenu.getType(), PaperAdventure.asVanilla(newTitle));
                serverPlayer.connection.send((Packet)packet);
                craftPlayer.updateInventory();
            }
        }
    }
    
    @Override
    public void flushInv(final Player player) {
        ((CraftPlayer)player).getHandle().containerMenu.broadcastChanges();
    }
    
    @Override
    public void disableAutoFlush(final Player player) {
        InventoryUtilV1_21_4.CONTAINER_UPDATE_DELAY.accept(((CraftPlayer)player).getHandle(), Integer.MAX_VALUE);
    }
    
    @Override
    public void enableAutoFlush(final Player player) {
        final CraftPlayer craftPlayer = (CraftPlayer)player;
        InventoryUtilV1_21_4.CONTAINER_UPDATE_DELAY.accept(craftPlayer.getHandle(), craftPlayer.getHandle().level().paperConfig().tickRates.containerUpdate);
    }
    
    static {
        try {
            final Field field = ServerPlayer.class.getDeclaredField("containerUpdateDelay");
            field.setAccessible(true);
            CONTAINER_UPDATE_DELAY = LambdaMetafactoryUtil.setterOf(field);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
}
