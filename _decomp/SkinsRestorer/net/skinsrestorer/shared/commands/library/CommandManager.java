// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

import net.skinsrestorer.shadow.brigadier.context.CommandContext;
import net.skinsrestorer.shadow.brigadier.RedirectModifier;
import java.util.Locale;
import net.skinsrestorer.shadow.kyori.adventure.text.ComponentLike;
import java.util.function.Consumer;
import java.util.Objects;
import net.skinsrestorer.shared.subjects.SRForeign;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.skinsrestorer.shared.utils.ComponentHelper;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import net.skinsrestorer.shared.utils.ComponentString;
import java.lang.annotation.Annotation;
import java.lang.reflect.Parameter;
import net.skinsrestorer.shadow.brigadier.Command;
import net.skinsrestorer.shadow.brigadier.builder.RequiredArgumentBuilder;
import net.skinsrestorer.shared.commands.library.types.SRPlayerArgumentType;
import net.skinsrestorer.shared.commands.library.types.EnumArgumentType;
import net.skinsrestorer.shadow.brigadier.arguments.IntegerArgumentType;
import net.skinsrestorer.shadow.brigadier.exceptions.CommandSyntaxException;
import net.skinsrestorer.shared.utils.FluentList;
import net.skinsrestorer.shadow.brigadier.StringReader;
import net.skinsrestorer.shadow.brigadier.arguments.ArgumentType;
import net.skinsrestorer.shared.commands.library.annotations.Description;
import net.skinsrestorer.shared.commands.library.annotations.Private;
import java.util.Optional;
import java.lang.invoke.MethodHandle;
import net.skinsrestorer.shared.commands.library.annotations.Subcommand;
import net.skinsrestorer.shared.commands.library.annotations.RootCommand;
import java.lang.invoke.MethodHandles;
import java.util.Collections;
import java.util.Comparator;
import java.lang.reflect.Method;
import net.skinsrestorer.shadow.brigadier.tree.LiteralCommandNode;
import net.skinsrestorer.shared.commands.library.annotations.CommandConditions;
import net.skinsrestorer.shared.commands.library.annotations.CommandPermission;
import net.skinsrestorer.shared.subjects.permissions.PermissionRegistry;
import java.lang.reflect.AnnotatedElement;
import net.skinsrestorer.shared.commands.library.annotations.CommandNames;
import java.util.Iterator;
import java.util.ArrayList;
import net.skinsrestorer.shadow.brigadier.builder.ArgumentBuilder;
import net.skinsrestorer.shadow.brigadier.builder.LiteralArgumentBuilder;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.skinsrestorer.shadow.brigadier.tree.CommandNode;
import java.util.function.Function;
import net.skinsrestorer.shadow.brigadier.context.ParsedCommandNode;
import java.util.List;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.subjects.messages.Message;
import net.skinsrestorer.shared.subjects.SRPlayer;
import java.util.HashMap;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.subjects.messages.SkinsRestorerLocale;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import java.util.function.Predicate;
import java.util.Map;
import net.skinsrestorer.shadow.brigadier.CommandDispatcher;

public class CommandManager<T>
{
    public static final String ARGUMENT_SEPARATOR = " ";
    final CommandDispatcher<T> dispatcher;
    final Map<String, Predicate<SRCommandSender>> conditions;
    final CommandPlatform<T> platform;
    final SRLogger logger;
    final SkinsRestorerLocale locale;
    final SettingsManager settingsManager;
    
    public CommandManager(final CommandPlatform<T> platform, final SRLogger logger, final SkinsRestorerLocale locale, final SettingsManager settingsManager) {
        this.dispatcher = new CommandDispatcher<T>();
        this.conditions = new HashMap<String, Predicate<SRCommandSender>>();
        this.platform = platform;
        this.logger = logger;
        this.locale = locale;
        this.settingsManager = settingsManager;
        this.registerCondition("player-only", sender -> {
            if (sender instanceof SRPlayer) {
                return true;
            }
            else {
                sender.sendMessage(Message.ONLY_ALLOWED_ON_PLAYER, new TagResolver[0]);
                return false;
            }
        });
        this.registerCondition("console-only", sender -> {
            if (sender instanceof SRPlayer) {
                sender.sendMessage(Message.ONLY_ALLOWED_ON_CONSOLE, new TagResolver[0]);
                return false;
            }
            else {
                return true;
            }
        });
    }
    
    @SafeVarargs
    static <T> Set<T> copyAndInsert(final Set<T> set, final T... values) {
        final Set<T> copy = new LinkedHashSet<T>((Collection<? extends T>)set);
        copy.addAll((Collection<? extends T>)Arrays.asList(values));
        return copy;
    }
    
    static <T> String mergeToUsageHelp(final List<ParsedCommandNode<T>> list) {
        return list.stream().map((Function<? super Object, ?>)ParsedCommandNode::getNode).map((Function<? super Object, ?>)CommandNode::getUsageText).collect((Collector<? super Object, ?, String>)Collectors.joining(" "));
    }
    
    public void registerCommand(final Object command) {
        final LiteralArgumentBuilder<T> rootBuilder = LiteralArgumentBuilder.literal("root");
        this.addClassCommands((ArgumentBuilder<T, ?>)rootBuilder, new LinkedHashSet<String>(), command, command.getClass());
        final CommandNode<T> rootNode = rootBuilder.build();
        final CommandNode<T> baseNode = rootNode.getChildren().iterator().next();
        final String commandName = baseNode.getName();
        final List<String> aliases = new ArrayList<String>();
        for (final CommandNode<T> node : rootNode.getChildren()) {
            if (node.getName().equals(commandName)) {
                continue;
            }
            aliases.add(node.getName());
        }
        for (final CommandNode<T> node : rootNode.getChildren()) {
            this.dispatcher.getRoot().addChild(node);
        }
        final String[] usage = this.dispatcher.getAllUsage(rootNode, null, false);
        for (int i = 0; i < usage.length; ++i) {
            usage[i] = "/" + (Object)usage[i];
        }
        final SRCommandMeta meta = new SRCommandMeta(commandName, aliases.toArray(new String[0]), c -> baseNode.canUse(this.convertUnsafeCommandSender(c)), ((CommandInjectHelp)baseNode.getCommand()).getHelpData());
        final CommandExecutor<T> executor = new CommandExecutor<T>(this.dispatcher, this, meta, this.logger);
        final SRRegisterPayload<T> payload = new SRRegisterPayload<T>(meta, executor);
        this.platform.registerCommand(payload);
    }
    
    void addClassCommands(final ArgumentBuilder<T, ?> baseNode, final Set<String> conditionTrail, final Object command, final Class<?> commandClass) {
        final CommandNames names = this.getAnnotation(CommandNames.class, commandClass).orElseThrow(() -> new IllegalStateException("Command is missing @CommandNames annotation"));
        final String mainName = names.value()[0];
        String[] aliases;
        if (names.value().length == 1) {
            aliases = new String[0];
        }
        else {
            aliases = Arrays.copyOfRange(names.value(), 1, names.value().length);
        }
        final PermissionRegistry classPermission = this.getAnnotation(CommandPermission.class, commandClass).map((Function<? super CommandPermission, ? extends PermissionRegistry>)CommandPermission::value).orElseThrow(() -> {
            new IllegalStateException(String.format("Command %s is missing @CommandPermission annotation", mainName));
            return;
        });
        final LiteralArgumentBuilder<T> classBuilder = LiteralArgumentBuilder.literal(mainName);
        classBuilder.requires(this.requirePermission(classPermission));
        final Set<String> classConditionTrail = new LinkedHashSet<String>(conditionTrail);
        this.getAnnotation(CommandConditions.class, commandClass).ifPresent(condition -> classConditionTrail.addAll(Arrays.asList(condition.value())));
        final CommandHelpData currentHelpData = this.getHelpData(mainName, commandClass);
        this.addMethodCommands((ArgumentBuilder<T, ?>)classBuilder, classPermission, classConditionTrail, command, commandClass, currentHelpData);
        final LiteralCommandNode<T> classCommandNode = classBuilder.build();
        baseNode.then(classCommandNode);
        for (final String alias : aliases) {
            baseNode.then(this.buildRedirect(alias, classCommandNode));
        }
    }
    
    void addMethodCommands(final ArgumentBuilder<T, ?> node, final PermissionRegistry rootPermission, final Set<String> conditionTrail, final Object command, final Class<?> commandClass, final CommandHelpData currentHelpData) {
        final List<Method> sortedMethods = new ArrayList<Method>();
        final Method[] declaredMethods = commandClass.getDeclaredMethods();
        Method method = null;
        for (int length = declaredMethods.length, i = 0; i < length; ++i) {
            method = declaredMethods[i];
            method.setAccessible(true);
            sortedMethods.add(method);
        }
        sortedMethods.sort(Comparator.comparingInt(Method::getParameterCount));
        Collections.reverse(sortedMethods);
        for (final Method method2 : sortedMethods) {
            MethodHandle methodHandle;
            try {
                methodHandle = MethodHandles.lookup().unreflect(method2);
            }
            catch (final IllegalAccessException e) {
                throw new IllegalStateException("Error while registering command " + (Object)method2.getName(), e);
            }
            final Optional<RootCommand> def = this.getAnnotation(RootCommand.class, method2);
            final Optional<Subcommand> names = this.getAnnotation(Subcommand.class, method2);
            if ((def.isPresent() ^ true) && (names.isPresent() ^ true)) {
                continue;
            }
            this.validateMethod(method2);
            final Set<String> commandConditions = this.insertPlayerCondition(this.insertAnnotationConditions(conditionTrail, method2), method2);
            if (def.isPresent()) {
                this.registerParameters(node, rootPermission, commandConditions, command, method2, methodHandle, currentHelpData);
            }
            else {
                final String[] namesArray = names.get().value();
                if (namesArray.length == 0) {
                    throw new IllegalStateException("Subcommand annotation must have at least one name");
                }
                final String name = namesArray[0];
                final String[] aliases = Arrays.copyOfRange(namesArray, 1, namesArray.length);
                final LiteralArgumentBuilder<T> childNode = LiteralArgumentBuilder.literal(name);
                final PermissionRegistry subPermission = this.getAnnotation(CommandPermission.class, method2).map((Function<? super CommandPermission, ? extends PermissionRegistry>)CommandPermission::value).orElseThrow(() -> {
                    new IllegalStateException(String.format("Command %s is missing @CommandPermission annotation", method.getName()));
                    return;
                });
                childNode.requires(this.requirePermission(subPermission));
                final CommandHelpData commandHelpData = this.getHelpData(name, method2);
                this.registerParameters((ArgumentBuilder<T, ?>)childNode, subPermission, commandConditions, command, method2, methodHandle, commandHelpData);
                final LiteralCommandNode<T> registeredNode = childNode.build();
                RecursiveCustomMerger.mergeThen(node, registeredNode);
                for (final String alias : aliases) {
                    node.then(this.buildRedirect(alias, registeredNode));
                }
            }
        }
    }
    
    CommandHelpData getHelpData(final String nodeName, final AnnotatedElement element) {
        final Optional<Private> privateAnnotation = this.getAnnotation(Private.class, element);
        if (privateAnnotation.isPresent()) {
            return new CommandHelpData(true, null);
        }
        final Message description = this.getAnnotation(Description.class, element).orElseThrow(() -> {
            new IllegalStateException(String.format("Command %s is missing @Description annotation", nodeName));
            return;
        }).value();
        return new CommandHelpData(false, description);
    }
    
    void registerParameters(final ArgumentBuilder<T, ?> node, final PermissionRegistry subPermission, final Set<String> conditionTrail, final Object command, final Method method, final MethodHandle methodHandle, final CommandHelpData currentHelpData) {
        final List<ArgumentBuilder<T, ?>> nodes = new ArrayList<ArgumentBuilder<T, ?>>();
        nodes.add(node);
        int i = 0;
        for (final Parameter parameter : method.getParameters()) {
            if (i == 0) {
                ++i;
            }
            else {
                ArgumentType<?> argumentType;
                if (parameter.getType() == String.class) {
                    argumentType = new ArgumentType<String>() {
                        @Override
                        public String parse(final StringReader reader) {
                            final int start = reader.getCursor();
                            final String string = reader.getString();
                            while (reader.canRead() && reader.peek() != ' ') {
                                reader.skip();
                            }
                            return string.substring(start, reader.getCursor());
                        }
                        
                        @Override
                        public Collection<String> getExamples() {
                            return FluentList.of("example", "example2");
                        }
                    };
                }
                else if (parameter.getType() == Integer.TYPE) {
                    argumentType = IntegerArgumentType.integer();
                }
                else if (Enum.class.isAssignableFrom(parameter.getType())) {
                    argumentType = new EnumArgumentType(parameter.getType());
                }
                else {
                    if (!parameter.getType().isAssignableFrom(SRPlayer.class)) {
                        throw new IllegalStateException("Unsupported parameter type: " + (Object)parameter.getType().getName());
                    }
                    argumentType = new SRPlayerArgumentType(this.platform);
                }
                final RequiredArgumentBuilder<T, ?> argumentBuilder = RequiredArgumentBuilder.argument(parameter.getName(), argumentType);
                argumentBuilder.requires(this.requirePermission(subPermission));
                nodes.add(argumentBuilder);
                ++i;
            }
        }
        final ArgumentBuilder<T, ?> lastNode = nodes.get(nodes.size() - 1);
        lastNode.executes(new CommandInjectHelp<T>(currentHelpData, this.convertUnsafeCommand(new ConditionCommand(this.getConditionRegistrations(conditionTrail), new BrigadierCommand(method, methodHandle, this.logger, command, this.platform, this.settingsManager)))));
        if (nodes.size() > 1) {
            for (int i2 = nodes.size() - 1; i2 > 0; --i2) {
                nodes.get(i2 - 1).then(nodes.get(i2));
            }
        }
    }
    
    void validateMethod(final Method method) {
        if (method.getParameterTypes().length < 1 || !SRCommandSender.class.isAssignableFrom(method.getParameterTypes()[0])) {
            throw new IllegalStateException(String.format("Method %s must have at least a single parameter of type SRCommandSender", method.getName()));
        }
    }
    
     <A extends Annotation> Optional<A> getAnnotation(final Class<A> annotationClass, final AnnotatedElement objectClass) {
        final A annotation = objectClass.getAnnotation(annotationClass);
        if (annotation == null) {
            return Optional.empty();
        }
        return Optional.of(annotation);
    }
    
    Predicate<T> requirePermission(final PermissionRegistry permission) {
        return new PermissionPredicate<T>(this.platform, permission);
    }
    
    Set<String> insertAnnotationConditions(final Set<String> conditionTrail, final AnnotatedElement element) {
        final Set<String> copy = copyAndInsert(conditionTrail, new String[0]);
        this.getAnnotation(CommandConditions.class, element).ifPresent(condition -> copy.addAll(Arrays.asList(condition.value())));
        return copy;
    }
    
    Set<String> insertPlayerCondition(final Set<String> conditionTrail, final Method method) {
        if (method.getParameterTypes()[0] == SRPlayer.class) {
            return copyAndInsert(conditionTrail, "player-only");
        }
        return copyAndInsert(conditionTrail, new String[0]);
    }
    
    public void registerCondition(final String name, final Predicate<SRCommandSender> condition) {
        this.conditions.put(name, condition);
    }
    
    List<ConditionRegistration> getConditionRegistrations(final Set<String> conditionTrail) {
        final List<ConditionRegistration> result = new ArrayList<ConditionRegistration>();
        for (final String condition : conditionTrail) {
            if (!this.conditions.containsKey(condition)) {
                throw new IllegalStateException("Unknown condition: " + (Object)condition);
            }
            result.add(new ConditionRegistration(condition, this.conditions.get(condition)));
        }
        return result;
    }
    
    public List<ComponentString> getHelpMessage(final String command, final SRCommandSender source) {
        return this.getHelpMessageNodeStart(this.dispatcher.getRoot().getChild(command), Component.text("/" + (Object)command), source).stream().map((Function<? super Object, ?>)ComponentHelper::convertToJsonString).collect((Collector<? super Object, ?, List<ComponentString>>)Collectors.toList());
    }
    
    protected List<Component> getHelpMessageNodeStart(final CommandNode<T> node, final Component commandPrefix, final SRCommandSender source) {
        final List<Component> result = new ArrayList<Component>();
        final Optional<Object> map = this.locale.getMessageOptional(source, Message.COMMAND_HELP_HEADER, Placeholder.unparsed("command", ComponentHelper.convertToPlain(commandPrefix))).map((Function<? super ComponentString, ?>)ComponentHelper::convertJsonToComponent);
        final List<Component> obj = result;
        Objects.requireNonNull((ArrayList)obj);
        map.ifPresent(obj::add);
        this.getAllUsage(node, source, result, commandPrefix, true);
        return result;
    }
    
    void getAllUsage(final CommandNode<T> node, final SRCommandSender source, final List<Component> result, final Component prefix, final boolean first) {
        if (!node.canUse(this.convertUnsafeCommandSender(source))) {
            return;
        }
        if (node.getCommand() != null && ((CommandInjectHelp)node.getCommand()).getHelpData().privateCommand()) {
            return;
        }
        final String plainPrefix = ComponentHelper.convertToPlain(prefix);
        final boolean prefixEmpty = plainPrefix.isEmpty();
        final boolean printEvenIfFirst = node.getChildren().isEmpty();
        if (node.getCommand() != null && !prefixEmpty && (!first || printEvenIfFirst)) {
            final int firstRequiredArgument = plainPrefix.indexOf(60);
            String completedPrefix;
            if (firstRequiredArgument == -1) {
                completedPrefix = plainPrefix;
            }
            else {
                completedPrefix = plainPrefix.substring(0, firstRequiredArgument);
            }
            final CommandHelpData helpData = ((CommandInjectHelp)node.getCommand()).getHelpData();
            if (!helpData.privateCommand()) {
                final Optional<Object> map = this.locale.getMessageOptional(source, Message.COMMAND_HELP_FORMAT, TagResolver.resolver(Placeholder.component("command_click_to_suggest", ComponentHelper.convertJsonToComponent(this.locale.getMessageRequired(source, Message.COMMAND_CLICK_TO_SUGGEST, new TagResolver[0]))), Placeholder.parsed("suggestion", completedPrefix), Placeholder.component("command", prefix), Placeholder.component("description", ComponentHelper.convertJsonToComponent(this.locale.getMessageRequired(source, helpData.commandDescription(), new TagResolver[0]))))).map((Function<? super ComponentString, ?>)ComponentHelper::convertJsonToComponent);
                Objects.requireNonNull(result);
                map.ifPresent(result::add);
            }
        }
        if (node.getRedirect() != null) {
            final String redirect = (node.getRedirect() == this.dispatcher.getRoot()) ? "..." : ("-> " + (Object)node.getRedirect().getUsageText());
            result.add(Component.text(prefixEmpty ? ((Object)node.getUsageText() + " " + (Object)redirect) : (prefix + " " + (Object)redirect)));
        }
        else if (!node.getChildren().isEmpty()) {
            for (final CommandNode<T> child : node.getChildren()) {
                final Component resultPrefix = prefixEmpty ? prefix : prefix.append(Component.text(" "));
                this.getAllUsage(child, source, result, resultPrefix.append(Component.text(child.getUsageText())), false);
            }
        }
    }
    
    public void executeCommand(final SRCommandSender executor, final String input) {
        this.logger.debug(String.format("Executing command: '%s' for '%s'", input, executor));
        try {
            this.dispatcher.execute(input, this.convertUnsafeCommandSender(executor));
        }
        catch (final CommandSyntaxException e) {
            final String rawMessage = e.getRawMessage().getString();
            if (rawMessage.equals(CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownCommand().toString()) || rawMessage.equals(CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownArgument().toString())) {
                final List<ParsedCommandNode<T>> parsedNodes = this.dispatcher.parse(input, this.convertUnsafeCommandSender(executor)).getContext().getNodes();
                if (parsedNodes.isEmpty()) {
                    return;
                }
                final ParsedCommandNode<T> topNode = parsedNodes.get(parsedNodes.size() - 1);
                for (final Component component : this.getHelpMessageNodeStart(topNode.getNode(), Component.text("/" + (Object)mergeToUsageHelp(parsedNodes)), executor)) {
                    executor.sendMessage(ComponentHelper.convertToJsonString(component));
                }
            }
            else {
                executor.sendMessage(ComponentHelper.parseMiniMessageToJsonString(e.getMessage()));
            }
        }
    }
    
    LiteralCommandNode<T> buildRedirect(final String alias, final LiteralCommandNode<T> destination) {
        final LiteralArgumentBuilder<T> builder = (LiteralArgumentBuilder<T>)LiteralArgumentBuilder.literal(alias.toLowerCase(Locale.ROOT)).requires(destination.getRequirement()).forward(destination.getRedirect(), destination.getRedirectModifier(), destination.isFork()).executes(destination.getCommand());
        for (final CommandNode<T> child : destination.getChildren()) {
            builder.then((CommandNode<S>)child);
        }
        return builder.build();
    }
    
    protected T convertUnsafeCommandSender(final SRCommandSender sender) {
        return (T)sender;
    }
    
    Command<T> convertUnsafeCommand(final CommandWrapper command) {
        return context -> command.run(new ContextWrapper(this.platform.detectAndConvertSender(context.getSource())) {
            final /* synthetic */ CommandContext val$context;
            
            @Override
            public <A> A getArgument(final String name, final Class<A> clazz) {
                return this.val$context.getArgument(name, clazz);
            }
        });
    }
}
