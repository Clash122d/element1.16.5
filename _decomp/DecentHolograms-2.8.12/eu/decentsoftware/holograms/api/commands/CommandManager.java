// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.commands;

import eu.decentsoftware.holograms.api.utils.reflect.ReflectionUtil;
import java.util.Iterator;
import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import org.bukkit.command.SimpleCommandMap;
import java.util.Collection;
import java.util.Set;
import java.util.function.Consumer;
import java.util.HashMap;
import org.bukkit.command.Command;
import eu.decentsoftware.holograms.api.utils.reflect.ReflectField;
import eu.decentsoftware.holograms.api.utils.reflect.ReflectMethod;
import java.util.Map;

public class CommandManager
{
    private final Map<String, DecentCommand> commands;
    private DecentCommand mainCommand;
    private static final Class<?> CRAFT_SERVER_CLASS;
    private static final ReflectMethod GET_COMMAND_MAP_METHOD;
    private static final ReflectField<Map<String, Command>> COMMAND_MAP_KNOWN_COMMANDS_FIELD;
    
    public CommandManager() {
        this.commands = new HashMap<String, DecentCommand>();
    }
    
    public void destroy() {
        if (!this.commands.isEmpty()) {
            this.commands.values().forEach(CommandManager::unregister);
            this.commands.clear();
        }
    }
    
    public void registerCommand(final DecentCommand decentCommand) {
        if (this.commands.containsKey(decentCommand.getName())) {
            return;
        }
        this.commands.put(decentCommand.getName(), decentCommand);
        register(decentCommand);
    }
    
    public void unregisterCommand(final String name) {
        if (!this.commands.containsKey(name)) {
            return;
        }
        final DecentCommand decentCommand = this.commands.remove(name);
        unregister(decentCommand);
    }
    
    public void setMainCommand(final DecentCommand decentCommand) {
        this.mainCommand = decentCommand;
    }
    
    public DecentCommand getMainCommand() {
        return this.mainCommand;
    }
    
    public Set<String> getCommandNames() {
        return this.commands.keySet();
    }
    
    public Collection<DecentCommand> getCommands() {
        return this.commands.values();
    }
    
    public static void register(final Command command) {
        if (command == null) {
            return;
        }
        final SimpleCommandMap commandMap = CommandManager.GET_COMMAND_MAP_METHOD.invoke(DecentHologramsAPI.get().getPlugin().getServer(), new Object[0]);
        unregister(command);
        commandMap.register("DecentHolograms", command);
    }
    
    public static void unregister(final Command command) {
        if (command == null) {
            return;
        }
        final SimpleCommandMap commandMap = CommandManager.GET_COMMAND_MAP_METHOD.invoke(DecentHologramsAPI.get().getPlugin().getServer(), new Object[0]);
        final Map<String, Command> cmdMap = CommandManager.COMMAND_MAP_KNOWN_COMMANDS_FIELD.getValue(commandMap);
        if (cmdMap != null && !cmdMap.isEmpty()) {
            cmdMap.remove(command.getLabel());
            for (final String alias : command.getAliases()) {
                cmdMap.remove(alias);
            }
        }
    }
    
    static {
        CRAFT_SERVER_CLASS = ReflectionUtil.getObcClass("CraftServer");
        GET_COMMAND_MAP_METHOD = new ReflectMethod(CommandManager.CRAFT_SERVER_CLASS, "getCommandMap", (Class<?>[])new Class[0]);
        COMMAND_MAP_KNOWN_COMMANDS_FIELD = new ReflectField<Map<String, Command>>(SimpleCommandMap.class, "knownCommands");
    }
}
