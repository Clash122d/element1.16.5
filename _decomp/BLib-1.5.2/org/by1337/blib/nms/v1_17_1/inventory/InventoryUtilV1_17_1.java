// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_17_1.inventory;

import java.lang.reflect.Field;
import org.by1337.blib.util.invoke.LambdaMetafactoryUtil;
import org.bukkit.entity.Player;
import java.util.Iterator;
import java.util.List;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutOpenWindow;
import io.papermc.paper.adventure.PaperAdventure;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import java.util.Collection;
import org.bukkit.entity.HumanEntity;
import java.util.ArrayList;
import net.kyori.adventure.text.Component;
import org.bukkit.inventory.Inventory;
import net.minecraft.server.level.EntityPlayer;
import java.util.function.BiConsumer;
import org.by1337.blib.inventory.InventoryUtil;

public class InventoryUtilV1_17_1 implements InventoryUtil
{
    private static final BiConsumer<EntityPlayer, Integer> CONTAINER_UPDATE_DELAY;
    
    @Override
    public void sendFakeTitle(final Inventory inventory, final Component newTitle) {
        final List<HumanEntity> list = new ArrayList<HumanEntity>(inventory.getViewers());
        for (final HumanEntity humanEntity : list) {
            if (humanEntity instanceof final CraftPlayer craftPlayer) {
                final EntityPlayer serverPlayer = craftPlayer.getHandle();
                final PacketPlayOutOpenWindow packet = new PacketPlayOutOpenWindow(serverPlayer.bV.j, serverPlayer.bV.getType(), PaperAdventure.asVanilla(newTitle));
                serverPlayer.b.sendPacket((Packet)packet);
                craftPlayer.updateInventory();
            }
        }
    }
    
    @Override
    public void flushInv(final Player player) {
        ((CraftPlayer)player).getHandle().bV.d();
    }
    
    @Override
    public void disableAutoFlush(final Player player) {
        InventoryUtilV1_17_1.CONTAINER_UPDATE_DELAY.accept(((CraftPlayer)player).getHandle(), Integer.MAX_VALUE);
    }
    
    @Override
    public void enableAutoFlush(final Player player) {
        final CraftPlayer craftPlayer = (CraftPlayer)player;
        InventoryUtilV1_17_1.CONTAINER_UPDATE_DELAY.accept(craftPlayer.getHandle(), craftPlayer.getHandle().t.paperConfig.containerUpdateTickRate);
    }
    
    static {
        try {
            final Field field = EntityPlayer.class.getDeclaredField("containerUpdateDelay");
            field.setAccessible(true);
            CONTAINER_UPDATE_DELAY = LambdaMetafactoryUtil.setterOf(field);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
}
