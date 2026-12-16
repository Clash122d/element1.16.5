// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import org.bukkit.inventory.InventoryView;
import net.glowstone.entity.GlowPlayer;
import com.flowpowered.network.Message;
import com.flowpowered.network.session.Session;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import com.janboerman.invsee.spigot.api.SpectatorInventoryView;
import java.util.Objects;
import net.glowstone.net.handler.play.inv.WindowClickHandler;
import net.glowstone.net.message.play.inv.WindowClickMessage;
import net.glowstone.net.GlowSession;
import com.flowpowered.network.MessageHandler;

public class DecoratedWindowClickHandler implements MessageHandler<GlowSession, WindowClickMessage>
{
    private final MessageHandler<GlowSession, WindowClickMessage> delegate;
    
    public DecoratedWindowClickHandler() {
        this((MessageHandler<GlowSession, WindowClickMessage>)new WindowClickHandler());
    }
    
    DecoratedWindowClickHandler(final MessageHandler<GlowSession, WindowClickMessage> delegate) {
        this.delegate = Objects.requireNonNull(delegate);
    }
    
    public void handle(final GlowSession glowSession, final WindowClickMessage windowClickMessage) {
        final GlowPlayer player = glowSession.getPlayer();
        final InventoryView openInventory = player.getOpenInventory();
        SpectatorInventoryView view = null;
        List<ItemStack> before = null;
        List<ItemStack> after = null;
        if (openInventory instanceof SpectatorInventoryView) {
            view = (SpectatorInventoryView)openInventory;
            before = Arrays.stream(view.getTopInventory().getContents()).map((Function<? super ItemStack, ?>)DecoratedWindowClickHandler::cloneItemStack).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
        }
        this.delegate.handle((Session)glowSession, (Message)windowClickMessage);
        if (openInventory instanceof SpectatorInventoryView) {
            after = Arrays.stream(view.getTopInventory().getContents()).map((Function<? super ItemStack, ?>)DecoratedWindowClickHandler::cloneItemStack).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
        }
        if (view instanceof MainInventoryView) {
            ((MainInventoryView)view).onClick(before, after);
        }
        else if (view instanceof EnderInventoryView) {
            ((EnderInventoryView)view).onClick(before, after);
        }
    }
    
    private static ItemStack cloneItemStack(final ItemStack stack) {
        return (stack == null) ? InvseeImpl.EMPTY_STACK : stack.clone();
    }
}
