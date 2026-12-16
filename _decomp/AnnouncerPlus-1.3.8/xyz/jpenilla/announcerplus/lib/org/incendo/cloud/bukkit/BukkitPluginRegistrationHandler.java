// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit;

import java.util.Collections;
import org.bukkit.command.PluginIdentifiableCommand;
import org.bukkit.entity.Player;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CloudCapability;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.HashSet;
import java.util.function.Consumer;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.setting.ManagerSetting;
import java.util.Collection;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitHelper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.bukkit.command.SimpleCommandMap;
import org.bukkit.Bukkit;
import java.util.Comparator;
import java.util.TreeSet;
import java.util.HashMap;
import org.bukkit.command.CommandMap;
import org.bukkit.command.Command;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.Map;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandRegistrationHandler;

@API(status = API.Status.INTERNAL)
public class BukkitPluginRegistrationHandler<C> implements CommandRegistrationHandler<C>
{
    private final Map<CommandComponent<C>, RegisteredCommandData<C>> registeredCommands;
    private final Set<String> recognizedAliases;
    private Map<String, Command> bukkitCommands;
    private BukkitCommandManager<C> bukkitCommandManager;
    private CommandMap commandMap;
    
    protected BukkitPluginRegistrationHandler() {
        this.registeredCommands = new HashMap<CommandComponent<C>, RegisteredCommandData<C>>();
        this.recognizedAliases = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
    }
    
    final void initialize(final BukkitCommandManager<C> bukkitCommandManager) throws ReflectiveOperationException {
        final Method getCommandMap = Bukkit.getServer().getClass().getDeclaredMethod("getCommandMap", (Class[])new Class[0]);
        getCommandMap.setAccessible(true);
        this.commandMap = (CommandMap)getCommandMap.invoke(Bukkit.getServer(), new Object[0]);
        final Field knownCommands = SimpleCommandMap.class.getDeclaredField("knownCommands");
        knownCommands.setAccessible(true);
        final Map<String, Command> bukkitCommands = (Map<String, Command>)knownCommands.get(this.commandMap);
        this.bukkitCommands = bukkitCommands;
        this.bukkitCommandManager = bukkitCommandManager;
    }
    
    @Override
    public final boolean registerCommand(final xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command<C> command) {
        final CommandComponent<C> component = command.rootComponent();
        if (!(this.bukkitCommandManager.commandRegistrationHandler() instanceof CloudCommodoreManager) && this.registeredCommands.containsKey(component)) {
            return false;
        }
        final String label = component.name();
        final String namespacedLabel = BukkitHelper.namespacedLabel(this.bukkitCommandManager, label);
        final List<String> aliases = new ArrayList<String>(component.alternativeAliases());
        final BukkitCommand<C> bukkitCommand = new BukkitCommand<C>(label, aliases, command, component, this.bukkitCommandManager);
        if (this.bukkitCommandManager.settings().get(ManagerSetting.OVERRIDE_EXISTING_COMMANDS)) {
            this.bukkitCommands.remove(label);
            final List<String> list = aliases;
            final Map<String, Command> bukkitCommands = this.bukkitCommands;
            Objects.requireNonNull(bukkitCommands);
            list.forEach(bukkitCommands::remove);
        }
        final Set<String> newAliases = new HashSet<String>();
        final Iterator<String> iterator = aliases.iterator();
        String alias = null;
        while (iterator.hasNext()) {
            alias = iterator.next();
            final String namespacedAlias = BukkitHelper.namespacedLabel(this.bukkitCommandManager, alias);
            newAliases.add(namespacedAlias);
            if (!this.bukkitCommandOrAliasExists(alias)) {
                newAliases.add(alias);
            }
        }
        if (!this.bukkitCommandExists(label)) {
            newAliases.add(label);
        }
        newAliases.add(namespacedLabel);
        this.commandMap.register(label, this.bukkitCommandManager.owningPlugin().getName().toLowerCase(Locale.ROOT), (Command)bukkitCommand);
        this.recognizedAliases.addAll(newAliases);
        if (this.bukkitCommandManager.splitAliases()) {
            newAliases.forEach(alias -> this.registerExternal(alias, command, bukkitCommand));
        }
        this.registeredCommands.put(component, new RegisteredCommandData<C>((BukkitCommand)bukkitCommand, (Set)newAliases));
        return true;
    }
    
    @Override
    public final void unregisterRootCommand(final CommandComponent<C> component) {
        final RegisteredCommandData<C> registeredCommand = this.registeredCommands.get(component);
        if (registeredCommand == null) {
            return;
        }
        ((RegisteredCommandData<Object>)registeredCommand).bukkit.disable();
        final Set<String> registeredAliases = ((RegisteredCommandData<Object>)registeredCommand).recognizedAliases;
        for (final String alias : registeredAliases) {
            this.bukkitCommands.remove(alias);
        }
        this.recognizedAliases.removeAll(registeredAliases);
        if (this.bukkitCommandManager.splitAliases()) {
            registeredAliases.forEach(this::unregisterExternal);
        }
        this.registeredCommands.remove(component);
        if (this.bukkitCommandManager.hasCapability(CloudBukkitCapabilities.BRIGADIER)) {
            Bukkit.getOnlinePlayers().forEach(Player::updateCommands);
        }
    }
    
    public boolean isRecognized(final String alias) {
        return this.recognizedAliases.contains(alias);
    }
    
    protected void registerExternal(final String label, final xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command<?> command, final BukkitCommand<C> bukkitCommand) {
    }
    
    @API(status = API.Status.STABLE, since = "1.7.0")
    protected void unregisterExternal(final String label) {
    }
    
    private boolean bukkitCommandExists(final String commandLabel) {
        final Command existingCommand = this.bukkitCommands.get(commandLabel);
        if (existingCommand == null) {
            return false;
        }
        if (existingCommand instanceof PluginIdentifiableCommand) {
            return existingCommand.getLabel().equals(commandLabel) && !((PluginIdentifiableCommand)existingCommand).getPlugin().getName().equalsIgnoreCase(this.bukkitCommandManager.owningPlugin().getName());
        }
        return existingCommand.getLabel().equals(commandLabel);
    }
    
    private boolean bukkitCommandOrAliasExists(final String commandLabel) {
        final Command command = this.bukkitCommands.get(commandLabel);
        if (command instanceof PluginIdentifiableCommand) {
            return !((PluginIdentifiableCommand)command).getPlugin().getName().equalsIgnoreCase(this.bukkitCommandManager.owningPlugin().getName());
        }
        return command != null;
    }
    
    private static final class RegisteredCommandData<C>
    {
        private final BukkitCommand<C> bukkit;
        private final Set<String> recognizedAliases;
        
        private RegisteredCommandData(final BukkitCommand<C> bukkit, final Set<String> recognizedAliases) {
            this.bukkit = bukkit;
            final Set<String> treeSet = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
            treeSet.addAll(recognizedAliases);
            this.recognizedAliases = Collections.unmodifiableSet((Set<? extends String>)treeSet);
        }
    }
}
