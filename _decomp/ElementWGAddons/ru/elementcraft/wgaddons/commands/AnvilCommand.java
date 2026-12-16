// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.commands;

import org.jetbrains.annotations.Nullable;
import net.minecraft.server.v1_16_R3.ContainerAccess;
import net.minecraft.server.v1_16_R3.BlockPosition;
import net.minecraft.server.v1_16_R3.ContainerAnvil;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import org.bukkit.inventory.Inventory;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import net.minecraft.server.v1_16_R3.ICrafting;
import net.minecraft.server.v1_16_R3.PacketPlayOutOpenWindow;
import net.minecraft.server.v1_16_R3.ChatMessage;
import net.minecraft.server.v1_16_R3.Blocks;
import net.minecraft.server.v1_16_R3.IChatBaseComponent;
import net.minecraft.server.v1_16_R3.Containers;
import net.minecraft.server.v1_16_R3.Packet;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import net.minecraft.server.v1_16_R3.Container;
import org.bukkit.craftbukkit.v1_16_R3.event.CraftEventFactory;
import net.minecraft.server.v1_16_R3.EntityHuman;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;

@Route(name = "anvil")
@Permission({ "anvil.command" })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001a
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB	\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006	""" }, d2 = { "Lru/elementcraft/wgaddons/commands/AnvilCommand;", "", "<init>", "()V", "anvil", "", "sender", "Lorg/bukkit/command/CommandSender;", "CustomContainerAnvil", "element-wg-addons" })
public final class AnvilCommand
{
    @Inject
    public AnvilCommand() {
    }
    
    @Execute
    public final void anvil(@NotNull final CommandSender sender) {
        Intrinsics.checkNotNullParameter((Object)sender, "sender");
        if (!(sender instanceof Player)) {
            return;
        }
        final EntityPlayer entityPlayer = ((CraftPlayer)sender).getHandle();
        CraftEventFactory.handleInventoryCloseEvent((EntityHuman)entityPlayer);
        entityPlayer.activeContainer = (Container)entityPlayer.defaultContainer;
        final int containerId = entityPlayer.nextContainerCounter();
        Intrinsics.checkNotNull((Object)entityPlayer);
        final CustomContainerAnvil container = new CustomContainerAnvil((EntityHuman)entityPlayer, containerId);
        final Inventory topInventory = container.getBukkitView().getTopInventory();
        Intrinsics.checkNotNullExpressionValue((Object)topInventory, "getTopInventory(...)");
        final Inventory inventory = topInventory;
        inventory.setItem(0, new ItemStack(Material.AIR, 1));
        inventory.setItem(1, new ItemStack(Material.AIR, 1));
        entityPlayer.playerConnection.sendPacket((Packet)new PacketPlayOutOpenWindow(containerId, Containers.ANVIL, (IChatBaseComponent)new ChatMessage(Blocks.ANVIL.i() + ".name")));
        entityPlayer.activeContainer = (Container)container;
        container.addSlotListener((ICrafting)entityPlayer);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000 
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00020	2\b\u0010
                                                       \u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u000b""" }, d2 = { "Lru/elementcraft/wgaddons/commands/AnvilCommand$CustomContainerAnvil;", "Lnet/minecraft/server/v1_16_R3/ContainerAnvil;", "entityHuman", "Lnet/minecraft/server/v1_16_R3/EntityHuman;", "containerId", "", "<init>", "(Lnet/minecraft/server/v1_16_R3/EntityHuman;I)V", "canUse", "", "human", "element-wg-addons" })
    public static final class CustomContainerAnvil extends ContainerAnvil
    {
        @NotNull
        private final EntityHuman entityHuman;
        
        public CustomContainerAnvil(@NotNull final EntityHuman entityHuman, final int containerId) {
            Intrinsics.checkNotNullParameter((Object)entityHuman, "entityHuman");
            super(containerId, entityHuman.inventory, ContainerAccess.at(entityHuman.getWorld(), new BlockPosition(0, 0, 0)));
            this.entityHuman = entityHuman;
        }
        
        public boolean canUse(@Nullable final EntityHuman human) {
            boolean equals;
            if (human != null) {
                final EntityHuman it = human;
                final int n = 0;
                equals = human.getName().equals(this.entityHuman.getName());
            }
            else {
                equals = false;
            }
            return equals;
        }
    }
}
