// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.paper;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import java.util.function.Function;
import java.util.function.Consumer;
import org.bukkit.entity.Player;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import com.mojang.brigadier.tree.RootCommandNode;
import com.mojang.brigadier.CommandDispatcher;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.permission.BrigadierPermissionChecker;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.CloudBrigadierCommand;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitHelper;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.util.Collections;
import io.papermc.paper.command.brigadier.CommandRegistrationFlag;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode;
import io.papermc.paper.plugin.lifecycle.event.registrar.ReloadableRegistrarEvent;
import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEventType;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.Plugin;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitBrigadierMapper;
import java.util.logging.Logger;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitBackwardsBrigadierSenderMapper;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.PluginHolder;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import io.papermc.paper.command.brigadier.Commands;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import java.util.Set;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.CloudBrigadierManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.BrigadierManagerHolder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandRegistrationHandler;

final class ModernPaperBrigadier<C, B> implements CommandRegistrationHandler<C>, BrigadierManagerHolder<C, CommandSourceStack>
{
    private final CommandManager<C> manager;
    private final Runnable lockRegistration;
    private final PluginMetaHolder metaHolder;
    private final CloudBrigadierManager<C, CommandSourceStack> brigadierManager;
    private final Map<String, Set<String>> aliases;
    private final Set<Command<C>> registeredCommands;
    private volatile Commands commands;
    private static Method commandnodeRemoveMethod;
    private static Field commandsInvalidField;
    
    ModernPaperBrigadier(final Class<B> baseType, final CommandManager<C> manager, final SenderMapper<B, C> senderMapper, final Runnable lockRegistration) {
        this.aliases = new ConcurrentHashMap<String, Set<String>>();
        this.registeredCommands = new HashSet<Command<C>>();
        this.manager = manager;
        this.lockRegistration = lockRegistration;
        if (manager instanceof PluginMetaHolder) {
            this.metaHolder = (PluginMetaHolder)manager;
        }
        else {
            if (!(manager instanceof PluginHolder)) {
                throw new IllegalArgumentException(manager.toString());
            }
            this.metaHolder = PluginMetaHolder.fromPluginHolder((PluginHolder)manager);
        }
        this.brigadierManager = new CloudBrigadierManager<C, CommandSourceStack>(this.manager, SenderMapper.create(source -> {
            if (baseType.equals(CommandSender.class)) {
                return senderMapper.map(source.getSender());
            }
            else {
                return senderMapper.map(source);
            }
        }, sender -> {
            if (baseType.equals(CommandSender.class)) {
                return (CommandSourceStack)new BukkitBackwardsBrigadierSenderMapper<Object, CommandSourceStack>(senderMapper).apply(sender);
            }
            else {
                return (CommandSourceStack)senderMapper.reverse(sender);
            }
        }));
        final BukkitBrigadierMapper<C> mapper = new BukkitBrigadierMapper<C>(Logger.getLogger(this.metaHolder.owningPluginMeta().getName()), this.brigadierManager);
        mapper.registerBuiltInMappings();
        PaperBrigadierMappings.register(mapper);
    }
    
    void registerPlugin(final Plugin plugin) {
        plugin.getLifecycleManager().registerEventHandler((LifecycleEventType)LifecycleEvents.COMMANDS, this::register);
    }
    
    void registerBootstrap(final BootstrapContext context) {
        context.getLifecycleManager().registerEventHandler((LifecycleEventType)LifecycleEvents.COMMANDS, this::register);
    }
    
    private void register(final ReloadableRegistrarEvent<Commands> event) {
        this.lockRegistration.run();
        final Commands commands = (Commands)event.registrar();
        this.commands = commands;
        this.aliases.clear();
        for (final CommandNode<C> rootNode : this.manager.commandTree().rootNodes()) {
            this.registerCommand(commands, rootNode);
        }
    }
    
    private void registerCommand(final Commands commands, final CommandNode<C> rootNode) {
        final Set<String> registered = commands.registerWithFlags(this.metaHolder.owningPluginMeta(), (LiteralCommandNode)this.createRootNode(rootNode, rootNode.component().name()), this.findBukkitDescription(rootNode), (Collection)new ArrayList(rootNode.component().alternativeAliases()), (Set)new HashSet(Collections.singletonList(CommandRegistrationFlag.FLATTEN_ALIASES)));
        this.aliases.put(rootNode.component().name(), registered);
    }
    
    private LiteralCommandNode<CommandSourceStack> createRootNode(final CommandNode<C> rootNode, final String label) {
        final BrigadierPermissionChecker<C> permissionChecker = (sender, permission) -> this.manager.commandTree().getNamedNode(rootNode.component().name()) != null && this.manager.testPermission((C)sender, permission).allowed();
        return this.brigadierManager.literalBrigadierNodeFactory().createNode(label, rootNode, (com.mojang.brigadier.Command<CommandSourceStack>)new CloudBrigadierCommand((CommandManager<Object>)this.manager, (CloudBrigadierManager<Object, Object>)this.brigadierManager, command -> BukkitHelper.stripNamespace(this.metaHolder.owningPluginMeta().getName(), command)), permissionChecker);
    }
    
    private String findBukkitDescription(final CommandNode<C> node) {
        if (node.command() != null) {
            return BukkitHelper.description(node.command());
        }
        for (final CommandNode<C> child : node.children()) {
            final String result = this.findBukkitDescription(child);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    @Override
    public boolean hasBrigadierManager() {
        return true;
    }
    
    @Override
    public CloudBrigadierManager<C, CommandSourceStack> brigadierManager() {
        return this.brigadierManager;
    }
    
    @Override
    public boolean registerCommand(final Command<C> command) {
        if (!this.registeredCommands.add(command)) {
            return true;
        }
        final Commands commands = this.commands;
        if (commands == null) {
            return true;
        }
        if (this.aliases.containsKey(command.rootComponent().name())) {
            final CommandDispatcher<CommandSourceStack> dispatcher = (CommandDispatcher<CommandSourceStack>)unsafeGet(commands, Commands::getDispatcher);
            final Set<String> registered = this.aliases.get(command.rootComponent().name());
            final LiteralCommandNode<CommandSourceStack> newRoot = this.createRootNode(this.manager.commandTree().getNamedNode(command.rootComponent().name()), command.rootComponent().name());
            for (final String label : registered) {
                final com.mojang.brigadier.tree.CommandNode<CommandSourceStack> node = (com.mojang.brigadier.tree.CommandNode<CommandSourceStack>)dispatcher.getRoot().getChild(label);
                for (final com.mojang.brigadier.tree.CommandNode<CommandSourceStack> newChild : newRoot.getChildren()) {
                    node.addChild((com.mojang.brigadier.tree.CommandNode)newChild);
                }
            }
        }
        else {
            unsafeOperation(commands, cmds -> this.registerCommand(cmds, this.manager.commandTree().getNamedNode(command.rootComponent().name())));
        }
        this.resendCommands();
        final Set<String> registered2 = this.aliases.get(command.rootComponent().name());
        final boolean ret = registered2 != null && !registered2.isEmpty();
        if (!ret) {
            this.registeredCommands.remove(command);
        }
        return ret;
    }
    
    private void unregisterRoot(final Commands commands, final String label) {
        final Set<String> removed = this.aliases.remove(label);
        if (removed == null || removed.isEmpty()) {
            return;
        }
        this.registeredCommands.removeIf(command -> command.rootComponent().name().equals(label));
        try {
            if (ModernPaperBrigadier.commandnodeRemoveMethod == null) {
                (ModernPaperBrigadier.commandnodeRemoveMethod = com.mojang.brigadier.tree.CommandNode.class.getMethod("removeCommand", String.class)).setAccessible(true);
            }
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException("Failed to find removeCommand method", e);
        }
        unsafeOperation(commands, cmds -> {
            final CommandDispatcher<CommandSourceStack> dispatcher = (CommandDispatcher<CommandSourceStack>)cmds.getDispatcher();
            final RootCommandNode<CommandSourceStack> root = (RootCommandNode<CommandSourceStack>)dispatcher.getRoot();
            removed.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final String removedLabel = iterator.next();
                try {
                    ModernPaperBrigadier.commandnodeRemoveMethod.invoke(root, removedLabel);
                }
                catch (final ReflectiveOperationException e2) {
                    new RuntimeException("Failed to delete node " + removedLabel, e2);
                    throw;
                }
            }
        });
    }
    
    @Override
    public void unregisterRootCommand(final CommandComponent<C> rootCommand) {
        final Commands commands = this.commands;
        if (commands == null) {
            return;
        }
        this.unregisterRoot(commands, rootCommand.name());
        this.resendCommands();
    }
    
    private void resendCommands() {
        for (final Player player : this.metaHolder.owningPlugin().getServer().getOnlinePlayers()) {
            player.updateCommands();
        }
    }
    
    private static void unsafeOperation(final Commands commands, final Consumer<Commands> task) {
        unsafeGet(commands, cmds -> {
            task.accept(cmds);
            return null;
        });
    }
    
    private static <T> T unsafeGet(final Commands commands, final Function<Commands, T> task) {
        try {
            if (ModernPaperBrigadier.commandsInvalidField == null) {
                (ModernPaperBrigadier.commandsInvalidField = commands.getClass().getDeclaredField("invalid")).setAccessible(true);
            }
            final boolean prev = ModernPaperBrigadier.commandsInvalidField.getBoolean(commands);
            try {
                ModernPaperBrigadier.commandsInvalidField.setBoolean(commands, false);
                return task.apply(commands);
            }
            finally {
                ModernPaperBrigadier.commandsInvalidField.setBoolean(commands, prev);
            }
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException("Failed to perform unsafe command operation", e);
        }
    }
    
    static {
        ModernPaperBrigadier.commandnodeRemoveMethod = null;
        ModernPaperBrigadier.commandsInvalidField = null;
    }
}
