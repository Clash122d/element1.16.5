// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import java.util.Objects;
import java.util.Iterator;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import com.mojang.brigadier.CommandDispatcher;
import java.util.List;
import com.mojang.brigadier.tree.RootCommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import java.util.Collection;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitBrigadierMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitBackwardsBrigadierSenderMapper;
import me.lucko.commodore.CommodoreProvider;
import me.lucko.commodore.Commodore;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.CloudBrigadierManager;

class CloudCommodoreManager<C> extends BukkitPluginRegistrationHandler<C>
{
    private final BukkitCommandManager<C> commandManager;
    private final CloudBrigadierManager<C, Object> brigadierManager;
    private final Commodore commodore;
    
    CloudCommodoreManager(final BukkitCommandManager<C> commandManager) {
        if (!CommodoreProvider.isSupported()) {
            throw new IllegalStateException("CommodoreProvider reports isSupported = false");
        }
        this.commandManager = commandManager;
        this.commodore = CommodoreProvider.getCommodore(commandManager.owningPlugin());
        this.brigadierManager = new CloudBrigadierManager<C, Object>(commandManager, SenderMapper.create(sender -> {
            final CommandSender bukkitSender = getBukkitSender(sender);
            return this.commandManager.senderMapper().map(bukkitSender);
        }, new BukkitBackwardsBrigadierSenderMapper<C, Object>(this.commandManager.senderMapper())));
        final BukkitBrigadierMapper<C> mapper = new BukkitBrigadierMapper<C>(this.commandManager.owningPlugin().getLogger(), this.brigadierManager);
        mapper.registerBuiltInMappings();
    }
    
    @Override
    protected void registerExternal(final String label, final Command<?> command, final BukkitCommand<C> bukkitCommand) {
        this.registerWithCommodore(label, command);
    }
    
    @Override
    protected void unregisterExternal(final String label) {
        this.unregisterWithCommodore(label);
    }
    
    protected CloudBrigadierManager<C, Object> brigadierManager() {
        return this.brigadierManager;
    }
    
    private void registerWithCommodore(final String label, final Command<C> command) {
        final LiteralCommandNode<?> literalCommandNode = this.brigadierManager.literalBrigadierNodeFactory().createNode(label, command, (com.mojang.brigadier.Command<Object>)(o -> 1), (sender, commandPermission) -> this.commandManager.commandTree().getNamedNode(label) != null && this.commandManager.testPermission((C)sender, commandPermission).allowed());
        final CommandNode existingNode = this.getDispatcher().findNode((Collection)Collections.singletonList(label));
        if (existingNode != null) {
            this.mergeChildren((CommandNode<?>)existingNode, (CommandNode<?>)literalCommandNode);
        }
        else {
            this.commodore.register((LiteralCommandNode)literalCommandNode);
        }
    }
    
    private void unregisterWithCommodore(final String label) {
        final CommandDispatcher<?> dispatcher = this.getDispatcher();
        final CommandNode node = dispatcher.findNode((Collection)Collections.singletonList(label));
        if (node == null) {
            return;
        }
        try {
            final Class<?> commodoreImpl = this.commodore.getClass();
            Method removeChild;
            try {
                removeChild = commodoreImpl.getDeclaredMethod("removeChild", RootCommandNode.class, String.class);
            }
            catch (final NoSuchMethodException ex) {
                removeChild = commodoreImpl.getSuperclass().getDeclaredMethod("removeChild", RootCommandNode.class, String.class);
            }
            removeChild.setAccessible(true);
            removeChild.invoke(null, dispatcher.getRoot(), node.getName());
            final Field registeredNodesField = commodoreImpl.getDeclaredField("registeredNodes");
            registeredNodesField.setAccessible(true);
            final List<?> registeredNodes = (List<?>)registeredNodesField.get(this.commodore);
            registeredNodes.remove(node);
        }
        catch (final Exception e) {
            throw new RuntimeException(String.format("Failed to unregister command '%s' with commodore", label), e);
        }
    }
    
    private void mergeChildren(final CommandNode<?> existingNode, final CommandNode<?> node) {
        for (final CommandNode child : node.getChildren()) {
            final CommandNode<?> existingChild = (CommandNode<?>)existingNode.getChild(child.getName());
            if (existingChild == null) {
                existingNode.addChild(child);
            }
            else {
                this.mergeChildren(existingChild, (CommandNode<?>)child);
            }
        }
    }
    
    private CommandDispatcher<?> getDispatcher() {
        try {
            final Method getDispatcherMethod = this.commodore.getClass().getDeclaredMethod("getDispatcher", (Class[])new Class[0]);
            getDispatcherMethod.setAccessible(true);
            return (CommandDispatcher<?>)getDispatcherMethod.invoke(this.commodore, new Object[0]);
        }
        catch (final ReflectiveOperationException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    private static CommandSender getBukkitSender(final Object commandSourceStack) {
        Objects.requireNonNull(commandSourceStack, "commandSourceStack");
        try {
            final Method getBukkitSenderMethod = commandSourceStack.getClass().getDeclaredMethod("getBukkitSender", (Class<?>[])new Class[0]);
            getBukkitSenderMethod.setAccessible(true);
            return (CommandSender)getBukkitSenderMethod.invoke(commandSourceStack, new Object[0]);
        }
        catch (final ReflectiveOperationException ex) {
            throw new RuntimeException(ex);
        }
    }
}
