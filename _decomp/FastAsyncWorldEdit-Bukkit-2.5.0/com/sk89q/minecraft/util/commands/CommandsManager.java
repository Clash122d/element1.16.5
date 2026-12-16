// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.minecraft.util.commands;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import com.sk89q.util.StringUtil;
import java.util.HashSet;
import java.util.Locale;
import java.lang.reflect.Modifier;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.HashMap;
import java.lang.reflect.Method;
import java.util.Map;
import org.apache.logging.log4j.Logger;

@Deprecated
public abstract class CommandsManager<T>
{
    private static final Logger LOGGER;
    protected Map<Method, Map<String, Method>> commands;
    protected Map<Method, Object> instances;
    protected Map<String, String> descs;
    protected Injector injector;
    protected Map<String, String> helpMessages;
    
    public CommandsManager() {
        this.commands = new HashMap<Method, Map<String, Method>>();
        this.instances = new HashMap<Method, Object>();
        this.descs = new HashMap<String, String>();
        this.helpMessages = new HashMap<String, String>();
    }
    
    public void register(final Class<?> cls) {
        this.registerMethods(cls, null);
    }
    
    public List<Command> registerAndReturn(final Class<?> cls) {
        return this.registerMethods(cls, null);
    }
    
    public List<Command> registerMethods(final Class<?> cls, final Method parent) {
        try {
            if (this.getInjector() == null) {
                return this.registerMethods(cls, parent, null);
            }
            final Object obj = this.getInjector().getInstance(cls);
            return this.registerMethods(cls, parent, obj);
        }
        catch (final InvocationTargetException | InstantiationException | IllegalAccessException e) {
            CommandsManager.LOGGER.error("Failed to register commands", (Throwable)e);
            return null;
        }
    }
    
    private List<Command> registerMethods(final Class<?> cls, final Method parent, final Object obj) {
        final List<Command> registered = new ArrayList<Command>();
        Map<String, Method> map;
        if (this.commands.containsKey(parent)) {
            map = this.commands.get(parent);
        }
        else {
            map = new HashMap<String, Method>();
            this.commands.put(parent, map);
        }
        final Method[] methods = cls.getMethods();
        for (int length = methods.length, i = 0; i < length; ++i) {
            final Method method = methods[i];
            if (method.isAnnotationPresent(Command.class)) {
                final boolean isStatic = Modifier.isStatic(method.getModifiers());
                final Command cmd = method.getAnnotation(Command.class);
                for (final String alias : cmd.aliases()) {
                    map.put(alias, method);
                }
                if (!isStatic) {
                    if (obj == null) {
                        continue;
                    }
                    this.instances.put(method, obj);
                }
                if (parent == null) {
                    final String commandName = cmd.aliases()[0];
                    final String desc = cmd.desc();
                    final String usage = cmd.usage();
                    if (usage.isEmpty()) {
                        this.descs.put(commandName, desc);
                    }
                    else {
                        this.descs.put(commandName, usage + " - " + desc);
                    }
                    String help = cmd.help();
                    if (help.isEmpty()) {
                        help = desc;
                    }
                    final CharSequence arguments = this.getArguments(cmd);
                    final String[] aliases2 = cmd.aliases();
                    for (int length3 = aliases2.length, k = 0; k < length3; ++k) {
                        final String alias2 = aliases2[k];
                        final String helpMessage = "/" + alias2 + " " + arguments + "\n\n" + help;
                        final String key = alias2.replaceAll("/", "");
                        final String previous = this.helpMessages.put(key, helpMessage);
                        if (previous != null && !previous.replaceAll("^/[^ ]+ ", "").equals(helpMessage.replaceAll("^/[^ ]+ ", ""))) {
                            this.helpMessages.put(key, previous + "\n\n" + helpMessage);
                        }
                    }
                }
                registered.add(cmd);
                if (method.isAnnotationPresent(NestedCommand.class)) {
                    final NestedCommand nestedCmd = method.getAnnotation(NestedCommand.class);
                    for (final Class<?> nestedCls : nestedCmd.value()) {
                        this.registerMethods(nestedCls, method);
                    }
                }
            }
        }
        if (cls.getSuperclass() != null) {
            this.registerMethods(cls.getSuperclass(), parent, obj);
        }
        return registered;
    }
    
    public boolean hasCommand(final String command) {
        return this.commands.get(null).containsKey(command.toLowerCase(Locale.ROOT));
    }
    
    public Map<String, String> getCommands() {
        return this.descs;
    }
    
    public Map<Method, Map<String, Method>> getMethods() {
        return this.commands;
    }
    
    public Map<String, String> getHelpMessages() {
        return this.helpMessages;
    }
    
    protected String getUsage(final String[] args, final int level, final Command cmd) {
        final StringBuilder command = new StringBuilder();
        command.append('/');
        for (int i = 0; i <= level; ++i) {
            command.append(args[i]);
            command.append(' ');
        }
        command.append(this.getArguments(cmd));
        final String help = cmd.help();
        if (!help.isEmpty()) {
            command.append("\n\n");
            command.append(help);
        }
        return command.toString();
    }
    
    protected CharSequence getArguments(final Command cmd) {
        final String flags = cmd.flags();
        final StringBuilder command2 = new StringBuilder();
        if (!flags.isEmpty()) {
            final String flagString = flags.replaceAll(".:", "");
            if (!flagString.isEmpty()) {
                command2.append("[-");
                for (int i = 0; i < flagString.length(); ++i) {
                    command2.append(flagString.charAt(i));
                }
                command2.append("] ");
            }
        }
        command2.append(cmd.usage());
        return command2;
    }
    
    protected String getNestedUsage(final String[] args, final int level, final Method method, final T player) throws CommandException {
        final StringBuilder command = new StringBuilder();
        command.append("/");
        for (int i = 0; i <= level; ++i) {
            command.append(args[i]).append(" ");
        }
        final Map<String, Method> map = this.commands.get(method);
        boolean found = false;
        command.append("<");
        final Set<String> allowedCommands = new HashSet<String>();
        for (final Map.Entry<String, Method> entry : map.entrySet()) {
            final Method childMethod = entry.getValue();
            found = true;
            if (this.hasPermission(childMethod, player)) {
                final Command childCmd = childMethod.getAnnotation(Command.class);
                allowedCommands.add(childCmd.aliases()[0]);
            }
        }
        if (!allowedCommands.isEmpty()) {
            command.append(StringUtil.joinString(allowedCommands, "|", 0));
        }
        else {
            if (found) {
                throw new CommandPermissionsException();
            }
            command.append("?");
        }
        command.append(">");
        return command.toString();
    }
    
    public void execute(final String cmd, final String[] args, final T player, final Object... methodArgs) throws CommandException {
        final String[] newArgs = new String[args.length + 1];
        System.arraycopy(args, 0, newArgs, 1, args.length);
        newArgs[0] = cmd;
        final Object[] newMethodArgs = new Object[methodArgs.length + 1];
        System.arraycopy(methodArgs, 0, newMethodArgs, 1, methodArgs.length);
        this.executeMethod(null, newArgs, player, newMethodArgs, 0);
    }
    
    public void execute(final String[] args, final T player, final Object... methodArgs) throws CommandException {
        final Object[] newMethodArgs = new Object[methodArgs.length + 1];
        System.arraycopy(methodArgs, 0, newMethodArgs, 1, methodArgs.length);
        this.executeMethod(null, args, player, newMethodArgs, 0);
    }
    
    public void executeMethod(final Method parent, final String[] args, final T player, final Object[] methodArgs, final int level) throws CommandException {
        final String cmdName = args[level];
        final Map<String, Method> map = this.commands.get(parent);
        final Method method = map.get(cmdName.toLowerCase(Locale.ROOT));
        if (method != null) {
            this.checkPermission(player, method);
            final int argsCount = args.length - 1 - level;
            final boolean executeNested = method.isAnnotationPresent(NestedCommand.class) && (argsCount > 0 || !method.getAnnotation(NestedCommand.class).executeBody());
            if (executeNested) {
                if (argsCount == 0) {
                    throw new MissingNestedCommandException("Sub-command required.", this.getNestedUsage(args, level, method, player));
                }
                this.executeMethod(method, args, player, methodArgs, level + 1);
            }
            else if (method.isAnnotationPresent(CommandAlias.class)) {
                final CommandAlias aCmd = method.getAnnotation(CommandAlias.class);
                this.executeMethod(parent, aCmd.value(), player, methodArgs, level);
            }
            else {
                final Command cmd = method.getAnnotation(Command.class);
                final String[] newArgs = new String[args.length - level];
                System.arraycopy(args, level, newArgs, 0, args.length - level);
                final Set<Character> valueFlags = new HashSet<Character>();
                final char[] flags = cmd.flags().toCharArray();
                final Set<Character> newFlags = new HashSet<Character>();
                for (int i = 0; i < flags.length; ++i) {
                    if (flags.length > i + 1 && flags[i + 1] == ':') {
                        valueFlags.add(flags[i]);
                        ++i;
                    }
                    newFlags.add(flags[i]);
                }
                final CommandContext context = new CommandContext(newArgs, valueFlags);
                if (context.argsLength() < cmd.min()) {
                    throw new CommandUsageException("Too few arguments.", this.getUsage(args, level, cmd));
                }
                if (cmd.max() != -1 && context.argsLength() > cmd.max()) {
                    throw new CommandUsageException("Too many arguments.", this.getUsage(args, level, cmd));
                }
                if (!cmd.anyFlags()) {
                    for (final char flag : context.getFlags()) {
                        if (!newFlags.contains(flag)) {
                            throw new CommandUsageException("Unknown flag: " + flag, this.getUsage(args, level, cmd));
                        }
                    }
                }
                methodArgs[0] = context;
                final Object instance = this.instances.get(method);
                this.invokeMethod(parent, args, player, method, instance, methodArgs, argsCount);
            }
            return;
        }
        if (parent == null) {
            throw new UnhandledCommandException();
        }
        throw new MissingNestedCommandException("Unknown command: " + cmdName, this.getNestedUsage(args, level - 1, parent, player));
    }
    
    protected void checkPermission(final T player, final Method method) throws CommandException {
        if (!this.hasPermission(method, player)) {
            throw new CommandPermissionsException();
        }
    }
    
    public void invokeMethod(final Method parent, final String[] args, final T player, final Method method, final Object instance, final Object[] methodArgs, final int level) throws CommandException {
        try {
            method.invoke(instance, methodArgs);
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            CommandsManager.LOGGER.error("Failed to execute command", (Throwable)e);
        }
        catch (final InvocationTargetException e2) {
            if (e2.getCause() instanceof final CommandException ex) {
                throw ex;
            }
            throw new WrappedCommandException(e2.getCause());
        }
    }
    
    protected boolean hasPermission(final Method method, final T player) {
        final CommandPermissions perms = method.getAnnotation(CommandPermissions.class);
        if (perms == null) {
            return true;
        }
        for (final String perm : perms.value()) {
            if (this.hasPermission(player, perm)) {
                return true;
            }
        }
        return false;
    }
    
    public abstract boolean hasPermission(final T player, final String permission);
    
    public Injector getInjector() {
        return this.injector;
    }
    
    public void setInjector(final Injector injector) {
        this.injector = injector;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
