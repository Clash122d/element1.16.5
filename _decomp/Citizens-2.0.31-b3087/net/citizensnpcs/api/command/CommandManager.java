// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.command;

import java.util.Optional;
import com.google.common.collect.Collections2;
import java.util.HashSet;
import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.util.Paginator;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;
import java.lang.reflect.Parameter;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Set;
import java.util.Collections;
import java.util.ArrayList;
import com.google.common.collect.Sets;
import com.google.common.collect.Lists;
import java.util.List;
import com.google.common.base.Joiner;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.util.Messaging;
import java.util.Iterator;
import java.lang.reflect.InvocationTargetException;
import net.citizensnpcs.api.command.exception.WrappedCommandException;
import java.util.logging.Level;
import java.time.Duration;
import java.util.UUID;
import org.bukkit.Location;
import net.citizensnpcs.api.util.SpigotUtil;
import org.bukkit.Material;
import net.citizensnpcs.api.npc.NPC;
import java.util.Arrays;
import net.citizensnpcs.api.command.exception.CommandUsageException;
import net.citizensnpcs.api.command.exception.NoPermissionsException;
import net.citizensnpcs.api.command.exception.ServerCommandException;
import org.bukkit.command.ConsoleCommandSender;
import net.citizensnpcs.api.command.exception.UnhandledCommandException;
import net.citizensnpcs.api.command.exception.CommandException;
import org.bukkit.command.CommandSender;
import org.bukkit.command.Command;
import com.google.common.collect.Maps;
import java.util.logging.Logger;
import java.lang.annotation.Annotation;
import java.util.Map;
import org.bukkit.command.TabCompleter;

public class CommandManager implements TabCompleter
{
    private final Map<Class<? extends Annotation>, CommandAnnotationProcessor> annotationProcessors;
    private final Map<String, CommandInfo> commands;
    private Injector injector;
    private static final String COMMAND_FORMAT = "<green>/{{%s%s <green>- [[%s";
    private static final Logger logger;
    
    public CommandManager() {
        this.annotationProcessors = Maps.newHashMap();
        this.commands = Maps.newHashMap();
        this.registerAnnotationProcessor(new RequirementsProcessor());
    }
    
    public void execute(final Command command, final String[] args, final CommandSender sender, final Object... methodArgs) throws CommandException {
        final String[] newArgs = new String[args.length + 1];
        System.arraycopy(args, 0, newArgs, 1, args.length);
        newArgs[0] = command.getName().toLowerCase();
        final Object[] newMethodArgs = new Object[methodArgs.length + 1];
        System.arraycopy(methodArgs, 0, newMethodArgs, 1, methodArgs.length);
        this.executeCommand(newArgs, sender, newMethodArgs);
    }
    
    private void executeCommand(final String[] args, final CommandSender sender, Object[] methodArgs) throws CommandException {
        final String cmdName = args[0].toLowerCase();
        final String modifier = (args.length > 1) ? args[1] : "";
        final boolean help = modifier.toLowerCase().equals("help");
        CommandInfo info = this.getCommand(cmdName, modifier);
        if (info == null || info.method == null) {
            if (help) {
                this.executeHelp(args, sender);
                return;
            }
            info = this.commands.get(cmdName + " *");
        }
        if (info == null && args.length > 2) {
            info = this.getCommand(cmdName, args[1], args[2]);
        }
        if (info == null) {
            throw new UnhandledCommandException();
        }
        if (!info.serverCommand && sender instanceof ConsoleCommandSender) {
            throw new ServerCommandException();
        }
        if (!this.hasPermission(info, sender)) {
            throw new NoPermissionsException();
        }
        final net.citizensnpcs.api.command.Command cmd = info.commandAnnotation;
        final CommandContext context = new CommandContext(sender, args);
        if (cmd.requiresFlags() && !context.hasAnyFlags()) {
            throw new CommandUsageException("", this.getUsage(args, cmd));
        }
        if (context.argsLength() < cmd.min()) {
            throw new CommandUsageException("citizens.commands.requirements.too-few-arguments", this.getUsage(args, cmd));
        }
        if (cmd.max() != -1 && context.argsLength() > cmd.max()) {
            throw new CommandUsageException("citizens.commands.requirements.too-many-arguments", this.getUsage(args, cmd));
        }
        if (!cmd.flags().contains("*")) {
            for (final char flag : context.getFlags()) {
                if (cmd.flags().indexOf(String.valueOf(flag)) == -1) {
                    throw new CommandUsageException("Unknown flag: " + flag, this.getUsage(args, cmd));
                }
            }
        }
        methodArgs[0] = context;
        for (final Annotation annotation : info.annotations) {
            final CommandAnnotationProcessor processor = this.annotationProcessors.get(annotation.annotationType());
            processor.process(sender, context, annotation, methodArgs);
        }
        if (info.methodArguments.size() > 0) {
            methodArgs = Arrays.copyOf(methodArgs, methodArgs.length + info.methodArguments.size());
            for (final Map.Entry<Integer, InjectedCommandArgument> entry : info.methodArguments.entrySet()) {
                final Class<?> desiredType = entry.getValue().paramType;
                Object val = entry.getValue().getInput(context);
                if (val != null) {
                    if (entry.getValue().validator != null) {
                        val = entry.getValue().validator.validate(context, sender, (methodArgs.length > 2 && methodArgs[2] instanceof NPC) ? ((NPC)methodArgs[2]) : null, val.toString());
                    }
                    else if (desiredType == Material.class) {
                        val = (SpigotUtil.isUsing1_13API() ? Material.matchMaterial(val.toString(), false) : Material.matchMaterial(val.toString()));
                    }
                    else if (Enum.class.isAssignableFrom(desiredType)) {
                        val = matchEnum((Object[])desiredType.getEnumConstants(), val.toString().toUpperCase());
                    }
                    else if (desiredType == Double.TYPE || desiredType == Double.class) {
                        val = Double.parseDouble(val.toString());
                    }
                    else if (desiredType == Integer.TYPE || desiredType == Integer.class) {
                        val = Integer.parseInt(val.toString());
                    }
                    else if (desiredType == Boolean.TYPE || desiredType == Boolean.class) {
                        val = Boolean.parseBoolean(val.toString());
                    }
                    else if (desiredType == Float.TYPE || desiredType == Float.class) {
                        val = Float.parseFloat(val.toString());
                    }
                    else if (desiredType == Location.class) {
                        val = CommandContext.parseLocation(context.getSenderLocation(), val.toString());
                    }
                    else if (desiredType == UUID.class) {
                        val = UUID.fromString(val.toString());
                    }
                    else if (desiredType == Duration.class) {
                        val = SpigotUtil.parseDuration(val.toString());
                    }
                }
                methodArgs[entry.getKey()] = val;
            }
        }
        try {
            info.method.invoke(info.instance, methodArgs);
        }
        catch (final IllegalArgumentException e) {
            CommandManager.logger.log(Level.SEVERE, "Failed to execute command", e);
        }
        catch (final IllegalAccessException e2) {
            CommandManager.logger.log(Level.SEVERE, "Failed to execute command", e2);
        }
        catch (final InvocationTargetException e3) {
            if (e3.getCause() instanceof CommandException) {
                if (e3.getCause() instanceof CommandUsageException && ((CommandUsageException)e3.getCause()).getUsage() == null) {
                    ((CommandUsageException)e3.getCause()).setUsage(this.getUsage(args, cmd));
                }
                throw (CommandException)e3.getCause();
            }
            throw new WrappedCommandException(e3.getCause());
        }
    }
    
    private void executeHelp(final String[] args, final CommandSender sender) throws CommandException {
        if (!sender.hasPermission("citizens." + args[0] + ".help")) {
            throw new NoPermissionsException();
        }
        int page = 1;
        try {
            page = ((args.length == 3) ? Integer.parseInt(args[2]) : page);
        }
        catch (final NumberFormatException e) {
            this.sendSpecificHelp(sender, args[0], args[2]);
            return;
        }
        this.sendHelp(sender, args[0], page);
    }
    
    public boolean executeSafe(final Command command, final String[] args, final CommandSender sender, final Object... methodArgs) {
        try {
            try {
                this.execute(command, args, sender, methodArgs);
            }
            catch (final ServerCommandException ex) {
                Messaging.sendTr(sender, "citizens.commands.requirements.must-be-ingame", new Object[0]);
            }
            catch (final CommandUsageException ex2) {
                if (ex2.getMessage() != null && !ex2.getMessage().isEmpty()) {
                    Messaging.sendError(sender, ex2.getMessage());
                }
                Messaging.sendError(sender, ex2.getUsage());
            }
            catch (final UnhandledCommandException ex3) {
                Messaging.sendErrorTr(sender, "citizens.commands.unknown-command", new Object[0]);
                return false;
            }
            catch (final WrappedCommandException ex4) {
                if (!(ex4.getCause() instanceof NumberFormatException)) {
                    throw ex4.getCause();
                }
                if (Messaging.isDebugging()) {
                    ex4.printStackTrace();
                }
                Messaging.sendErrorTr(sender, "citizens.commands.invalid-number", new Object[0]);
            }
            catch (final CommandException ex5) {
                Messaging.sendError(sender, ex5.getMessage());
            }
        }
        catch (final Throwable ex6) {
            ex6.printStackTrace();
            if (sender instanceof Player) {
                Messaging.sendErrorTr(sender, "citizens.commands.console-error", new Object[0]);
                Messaging.sendError(sender, ex6.getClass().getName() + ": " + ex6.getMessage());
            }
        }
        return true;
    }
    
    public String getClosestCommandModifier(String command, final String modifier) {
        int minDist = Integer.MAX_VALUE;
        command = command.toLowerCase();
        String closest = "";
        for (final String cmd : this.commands.keySet()) {
            final String[] split = cmd.split(" ");
            if (split.length > 1) {
                if (!split[0].equals(command)) {
                    continue;
                }
                final int distance = getLevenshteinDistance(modifier, split[1]);
                if (minDist <= distance) {
                    continue;
                }
                minDist = distance;
                closest = split[1];
            }
        }
        return closest;
    }
    
    public CommandInfo getCommand(final String... commandParts) {
        return this.commands.get(Joiner.on(' ').join((Object[])commandParts).toLowerCase());
    }
    
    public List<CommandInfo> getCommands(String topLevelCommand) {
        topLevelCommand = topLevelCommand.toLowerCase();
        final List<CommandInfo> cmds = Lists.newArrayList();
        for (final Map.Entry<String, CommandInfo> entry : this.commands.entrySet()) {
            if (entry.getKey().startsWith(topLevelCommand)) {
                if (entry.getValue() == null) {
                    continue;
                }
                cmds.add(entry.getValue());
            }
        }
        return cmds;
    }
    
    private List<String> getLines(final CommandSender sender, final String baseCommand) {
        final Set<CommandInfo> processed = Sets.newHashSet();
        final List<String> lines = new ArrayList<String>();
        for (final CommandInfo info : this.getCommands(baseCommand)) {
            final net.citizensnpcs.api.command.Command command = info.getCommandAnnotation();
            if (!processed.contains(info)) {
                if (!sender.hasPermission("citizens.admin") && !sender.hasPermission(command.permission())) {
                    continue;
                }
                lines.add(format(command, baseCommand));
                if (command.modifiers().length <= 0) {
                    continue;
                }
                processed.add(info);
            }
        }
        Collections.sort(lines);
        return lines;
    }
    
    private String getUsage(final String[] args, final net.citizensnpcs.api.command.Command cmd) {
        return "/" + (args[0] + " ") + cmd.usage();
    }
    
    public boolean hasCommand(final Command cmd, final String... modifier) {
        final String cmdName = cmd.getName().toLowerCase();
        final String[] parts = new String[modifier.length + 1];
        System.arraycopy(modifier, 0, parts, 1, modifier.length);
        parts[0] = cmdName;
        return this.hasCommand(parts);
    }
    
    public boolean hasCommand(final String... parts) {
        if (parts == null || parts.length == 0) {
            throw new IllegalArgumentException("parts must not be empty");
        }
        return this.commands.containsKey(Joiner.on(' ').join((Object[])parts)) || this.commands.containsKey(parts[0] + " *");
    }
    
    private boolean hasPermission(final CommandInfo method, final CommandSender sender) {
        final net.citizensnpcs.api.command.Command cmd = method.commandAnnotation;
        return cmd.permission().isEmpty() || this.hasPermission(sender, cmd.permission()) || this.hasPermission(sender, "citizens.admin");
    }
    
    private boolean hasPermission(final CommandSender sender, final String perm) {
        return sender.hasPermission(perm);
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        final List<String> results = new ArrayList<String>();
        if (args.length <= 2 && args[0].equalsIgnoreCase("help")) {
            return this.getCommands(command.getName().toLowerCase()).stream().map(info -> (info.commandAnnotation.modifiers().length > 0) ? info.commandAnnotation.modifiers()[0] : null).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        }
        if (args.length <= 1) {
            final String search = (args.length == 1) ? args[0] : "";
            for (final String base : this.commands.keySet()) {
                final String[] parts = base.split(" ");
                final String cmd = parts[0];
                if (cmd.equalsIgnoreCase(command.getName())) {
                    if (parts.length < 2) {
                        continue;
                    }
                    final String modifier = parts[1];
                    if (!modifier.startsWith(search)) {
                        continue;
                    }
                    results.add(modifier);
                }
            }
            return results;
        }
        CommandInfo cmd2 = this.getCommand(command.getName().toLowerCase(), args[0]);
        if (cmd2 == null && args.length > 1) {
            cmd2 = this.getCommand(command.getName().toLowerCase(), args[0], args[1]);
        }
        if (cmd2 == null) {
            return results;
        }
        final String[] newArgs = new String[args.length + 1];
        System.arraycopy(args, 0, newArgs, 1, args.length);
        newArgs[0] = command.getName().toLowerCase();
        final CommandContext context = new CommandContext(false, sender, newArgs);
        results.addAll(cmd2.getArgTabCompletions(context, sender, args.length - 1));
        String lastArg = ((newArgs.length >= 2) ? newArgs[newArgs.length - 2] : newArgs[newArgs.length - 1]).toLowerCase();
        String hyphenStrippedArg = lastArg.replaceFirst("--", "");
        if (lastArg.startsWith("--") && cmd2.valueFlags().contains(hyphenStrippedArg)) {
            results.addAll(cmd2.getFlagTabCompletions(context, sender, hyphenStrippedArg));
        }
        else {
            lastArg = newArgs[newArgs.length - 1];
            hyphenStrippedArg = lastArg.replaceFirst("--", "");
            final boolean isEmpty = lastArg.isEmpty() || ImmutableSet.of((Object)"-", (Object)"--").contains((Object)lastArg);
            for (final String valueFlag : cmd2.valueFlags()) {
                if (lastArg.startsWith("--") && valueFlag.startsWith(hyphenStrippedArg)) {
                    results.add("--" + valueFlag);
                }
                else {
                    if (!isEmpty || context.hasValueFlag(valueFlag)) {
                        continue;
                    }
                    results.add("--" + valueFlag);
                }
            }
            final String flags = cmd2.commandAnnotation.flags();
            for (int i = 0; i < flags.length(); ++i) {
                final char c = flags.charAt(i);
                if (lastArg.isEmpty() && !context.hasFlag(c)) {
                    results.add("-" + c);
                }
            }
        }
        return results;
    }
    
    public void register(final Class<?> clazz) {
        this.registerMethods(clazz, null);
    }
    
    public void registerAnnotationProcessor(final CommandAnnotationProcessor processor) {
        this.annotationProcessors.put(processor.getAnnotationClass(), processor);
    }
    
    private void registerMethods(final Class<?> clazz, final Method parent) {
        final Object obj = (this.injector != null) ? this.injector.getInstance(clazz) : null;
        this.registerMethods(clazz, parent, obj);
    }
    
    private void registerMethods(final Class<?> clazz, final Method parent, final Object obj) {
        for (final Method method : clazz.getMethods()) {
            if (method.isAnnotationPresent(net.citizensnpcs.api.command.Command.class)) {
                if (Modifier.isStatic(method.getModifiers()) || obj != null) {
                    final net.citizensnpcs.api.command.Command cmd = method.getAnnotation(net.citizensnpcs.api.command.Command.class);
                    final CommandInfo info = new CommandInfo(cmd, method);
                    info.instance = obj;
                    final List<Annotation> annotations = Lists.newArrayList();
                    for (final Annotation annotation : method.getDeclaringClass().getAnnotations()) {
                        final Class<? extends Annotation> annotationClass = annotation.annotationType();
                        if (this.annotationProcessors.containsKey(annotationClass)) {
                            annotations.add(annotation);
                        }
                    }
                    for (final Annotation annotation : method.getAnnotations()) {
                        final Class<? extends Annotation> annotationClass = annotation.annotationType();
                        if (this.annotationProcessors.containsKey(annotationClass)) {
                            final Iterator<Annotation> itr = annotations.iterator();
                            while (itr.hasNext()) {
                                final Annotation previous = itr.next();
                                if (previous.annotationType() == annotationClass) {
                                    itr.remove();
                                }
                            }
                            annotations.add(annotation);
                        }
                    }
                    if (annotations.size() > 0) {
                        info.annotations = annotations;
                    }
                    final Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length <= 1 || parameterTypes[1] == CommandSender.class) {
                        info.serverCommand = true;
                    }
                    final Parameter[] parameters = method.getParameters();
                    for (int i = 0; i < parameters.length; ++i) {
                        for (final Annotation ann : parameters[i].getAnnotations()) {
                            if (ann instanceof Flag) {
                                info.addFlagAnnotation(i, parameterTypes[i], (Flag)ann);
                            }
                            else if (ann instanceof Arg) {
                                info.addArgAnnotation(i, parameterTypes[i], (Arg)ann);
                            }
                        }
                    }
                    for (final String alias : cmd.aliases()) {
                        for (final String modifier : cmd.modifiers()) {
                            this.commands.put(alias + " " + modifier, info);
                        }
                        if (!this.commands.containsKey(alias + " help")) {
                            this.commands.put(alias + " help", null);
                        }
                    }
                }
            }
        }
    }
    
    public void registerTabCompletion(final JavaPlugin plugin) {
        for (final String string : this.commands.keySet()) {
            final PluginCommand command = plugin.getCommand(string.split(" ")[0]);
            if (command == null) {
                continue;
            }
            command.setTabCompleter((TabCompleter)this);
        }
    }
    
    private void sendHelp(final CommandSender sender, String name, final int page) throws CommandException {
        if (name.equalsIgnoreCase("npc")) {
            name = "NPC";
        }
        final Paginator paginator = new Paginator().header(capitalize(name) + " " + Messaging.tr("citizens.commands.help.header", new Object[0])).console(sender instanceof ConsoleCommandSender);
        for (final String line : this.getLines(sender, name.toLowerCase())) {
            paginator.addLine(line);
        }
        if (!paginator.sendPage(sender, page)) {
            throw new CommandException("citizens.commands.page-missing", new Object[] { page });
        }
    }
    
    private void sendSpecificHelp(final CommandSender sender, final String rootCommand, final String modifier) throws CommandException {
        final CommandInfo info = this.getCommand(rootCommand, modifier);
        if (info == null) {
            throw new CommandException("citizens.commands.help.command-missing", new Object[] { rootCommand + " " + modifier });
        }
        Messaging.send(sender, format(info.getCommandAnnotation(), rootCommand));
        final String help = Messaging.tryTranslate(info.getCommandAnnotation().help());
        if (help.isEmpty()) {
            return;
        }
        Messaging.send(sender, "<aqua>" + help);
    }
    
    public void setInjector(final Injector injector) {
        this.injector = injector;
    }
    
    private static String capitalize(final Object string) {
        final String capitalize = string.toString();
        return (capitalize.length() == 0) ? "" : (Character.toUpperCase(capitalize.charAt(0)) + capitalize.substring(1, capitalize.length()));
    }
    
    private static String format(final net.citizensnpcs.api.command.Command command, final String alias) {
        return String.format("<green>/{{%s%s <green>- [[%s", alias, command.usage().isEmpty() ? "" : (" " + command.usage()), Messaging.tryTranslate(command.desc()));
    }
    
    private static int getLevenshteinDistance(final String s, final String t) {
        if (s == null || t == null) {
            throw new IllegalArgumentException("Strings must not be null");
        }
        final int n = s.length();
        final int m = t.length();
        if (n == 0) {
            return m;
        }
        if (m == 0) {
            return n;
        }
        int[] p = new int[n + 1];
        int[] d = new int[n + 1];
        for (int i = 0; i <= n; ++i) {
            p[i] = i;
        }
        for (int j = 1; j <= m; ++j) {
            final char t_j = t.charAt(j - 1);
            d[0] = j;
            for (int i = 1; i <= n; ++i) {
                final int cost = (s.charAt(i - 1) != t_j) ? 1 : 0;
                d[i] = Math.min(Math.min(d[i - 1] + 1, p[i] + 1), p[i - 1] + cost);
            }
            final int[] _d = p;
            p = d;
            d = _d;
        }
        return p[n];
    }
    
    private static <T extends Enum<?>> T matchEnum(final T[] values, String toMatch) {
        toMatch = toMatch.toLowerCase().replace('-', '_').replace(' ', '_');
        for (final T check : values) {
            if (toMatch.equals(check.name().toLowerCase()) || (toMatch.equals("item") && check == EntityType.DROPPED_ITEM)) {
                return check;
            }
        }
        for (final T check : values) {
            final String name = check.name().toLowerCase();
            if (name.replace("_", "").equals(toMatch) || name.startsWith(toMatch)) {
                return check;
            }
        }
        return null;
    }
    
    static {
        logger = Logger.getLogger(CommandManager.class.getCanonicalName());
    }
    
    public class CommandInfo
    {
        private List<Annotation> annotations;
        private final net.citizensnpcs.api.command.Command commandAnnotation;
        public Object instance;
        private final Method method;
        private final Map<Integer, InjectedCommandArgument> methodArguments;
        public boolean serverCommand;
        private Collection<String> valueFlags;
        
        public CommandInfo(final net.citizensnpcs.api.command.Command commandAnnotation, final Method method) {
            this.annotations = Lists.newArrayList();
            this.methodArguments = Maps.newHashMap();
            this.commandAnnotation = commandAnnotation;
            this.method = method;
        }
        
        public void addArgAnnotation(final int idx, final Class<?> paramType, final Arg arg) {
            this.methodArguments.put(idx, new InjectedCommandArgument(CommandManager.this.injector, paramType, arg));
        }
        
        public void addFlagAnnotation(final int idx, final Class<?> paramType, final Flag flag) {
            this.methodArguments.put(idx, new InjectedCommandArgument(CommandManager.this.injector, paramType, flag));
        }
        
        private Collection<String> calculateValueFlags() {
            this.valueFlags = new HashSet<String>();
            for (final InjectedCommandArgument instance : this.methodArguments.values()) {
                instance.getValueFlag().ifPresent(flag -> this.valueFlags.add(flag));
            }
            this.valueFlags.addAll(Arrays.asList(this.commandAnnotation.valueFlags()));
            return this.valueFlags;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || this.getClass() != obj.getClass()) {
                return false;
            }
            final CommandInfo other = (CommandInfo)obj;
            if (this.commandAnnotation == null) {
                if (other.commandAnnotation != null) {
                    return false;
                }
            }
            else if (!this.commandAnnotation.equals(other.commandAnnotation)) {
                return false;
            }
            return true;
        }
        
        public Collection<? extends String> getArgTabCompletions(final CommandContext args, final CommandSender sender, final int index) {
            final List<String> completions = Lists.newArrayList();
            for (final InjectedCommandArgument instance : this.methodArguments.values()) {
                if (instance.matches(index)) {
                    final String needle = (index < args.argsLength()) ? args.getString(index) : "";
                    completions.addAll(Collections2.filter(instance.getTabCompletions(args, sender), s -> needle.isEmpty() || s.toLowerCase().startsWith(needle.toLowerCase())));
                }
            }
            return completions;
        }
        
        public net.citizensnpcs.api.command.Command getCommandAnnotation() {
            return this.commandAnnotation;
        }
        
        public Collection<String> getFlagTabCompletions(final CommandContext args, final CommandSender sender, final String flag) {
            final List<String> completions = Lists.newArrayList();
            for (final InjectedCommandArgument instance : this.methodArguments.values()) {
                if (instance.matches(flag)) {
                    final String needle = args.getFlag(flag, "");
                    completions.addAll(Collections2.filter(instance.getTabCompletions(args, sender), s -> needle.isEmpty() || s.toLowerCase().startsWith(needle.toLowerCase())));
                }
            }
            return completions;
        }
        
        @Override
        public int hashCode() {
            return 31 + ((this.commandAnnotation == null) ? 0 : this.commandAnnotation.hashCode());
        }
        
        public Collection<String> valueFlags() {
            return (this.valueFlags == null) ? this.calculateValueFlags() : this.valueFlags;
        }
    }
    
    private static class InjectedCommandArgument
    {
        private final String[] completions;
        private Arg.CompletionsProvider completionsProvider;
        private final String defaultValue;
        private int index;
        private final String[] names;
        private final Class<?> paramType;
        private Arg.FlagValidator<?> validator;
        
        public InjectedCommandArgument(final Injector injector, final Class<?> paramType, final Arg arg) {
            this.index = -1;
            this.paramType = paramType;
            this.names = new String[0];
            this.index = arg.value();
            this.completions = arg.completions();
            this.defaultValue = (arg.defValue().isEmpty() ? null : arg.defValue());
            if (arg.validator() != Arg.FlagValidator.Identity.class) {
                this.validator = (Arg.FlagValidator)injector.getInstance(arg.validator());
            }
            if (arg.completionsProvider() != Arg.CompletionsProvider.Identity.class) {
                this.completionsProvider = (Arg.CompletionsProvider)injector.getInstance(arg.completionsProvider());
            }
        }
        
        public InjectedCommandArgument(final Injector injector, final Class<?> paramType, final Flag flag) {
            this.index = -1;
            this.paramType = paramType;
            this.names = flag.value();
            for (int i = 0; i < this.names.length; ++i) {
                this.names[i] = this.names[i].toLowerCase();
            }
            this.completions = flag.completions();
            this.defaultValue = (flag.defValue().isEmpty() ? null : flag.defValue());
            if (flag.validator() != Arg.FlagValidator.Identity.class) {
                this.validator = (Arg.FlagValidator)injector.getInstance(flag.validator());
            }
            if (flag.completionsProvider() != Arg.CompletionsProvider.Identity.class) {
                this.completionsProvider = (Arg.CompletionsProvider)injector.getInstance(flag.completionsProvider());
            }
        }
        
        public Object getInput(final CommandContext context) {
            if (this.names.length > 0) {
                final String flag = this.names[0];
                Object val = context.getFlag(flag, this.defaultValue);
                if (val == null && this.names.length > 1 && !this.names[1].isEmpty()) {
                    val = context.getFlag(this.names[1], this.defaultValue);
                }
                return val;
            }
            return context.getString(this.index, this.defaultValue);
        }
        
        private Collection<String> getTabCompletions(final CommandContext args, final CommandSender sender) {
            if (this.completionsProvider != null) {
                return this.completionsProvider.getCompletions(args, sender);
            }
            if (this.completions.length > 0) {
                return Arrays.asList(this.completions);
            }
            if (Enum.class.isAssignableFrom(this.paramType)) {
                final Enum[] constants = (Enum[])this.paramType.getEnumConstants();
                return Lists.transform((List)Arrays.asList((Enum[])constants), e -> e.name());
            }
            if (this.paramType == Boolean.TYPE || this.paramType == Boolean.class) {
                return Arrays.asList("true", "false");
            }
            return (Collection<String>)Collections.emptyList();
        }
        
        public Optional<String> getValueFlag() {
            return (this.names.length == 0) ? Optional.empty() : Optional.of(this.names[0]);
        }
        
        public boolean matches(final int index) {
            return this.index == index;
        }
        
        public boolean matches(final String flag) {
            return this.names.length > 0 && (this.names[0].equalsIgnoreCase(flag) || (this.names.length > 1 && this.names[1].equalsIgnoreCase(flag)));
        }
    }
}
