// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.node;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import java.util.function.Function;
import com.mojang.brigadier.arguments.StringArgumentType;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument.ArgumentTypeFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument.BrigadierMapping;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.MappedArgumentParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.BrigadierSetting;
import java.util.ArrayList;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion.CloudDelegatingSuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion.SuggestionsType;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate.AggregateParser;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.permission.BrigadierPermissionPredicate;
import java.util.Iterator;
import com.mojang.brigadier.builder.ArgumentBuilder;
import java.util.function.Predicate;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.permission.BrigadierPermissionChecker;
import com.mojang.brigadier.Command;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion.TooltipSuggestion;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion.BrigadierSuggestionFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.CloudBrigadierManager;
import org.apiguardian.api.API;
import com.mojang.brigadier.tree.LiteralCommandNode;

@API(status = API.Status.STABLE, since = "2.0.0")
public final class LiteralBrigadierNodeFactory<C, S> implements BrigadierNodeFactory<C, S, LiteralCommandNode<S>>
{
    private final CloudBrigadierManager<C, S> cloudBrigadierManager;
    private final CommandManager<C> commandManager;
    private final BrigadierSuggestionFactory<C, S> brigadierSuggestionFactory;
    
    public LiteralBrigadierNodeFactory(final CloudBrigadierManager<C, S> cloudBrigadierManager, final CommandManager<C> commandManager, final SuggestionFactory<C, ? extends TooltipSuggestion> suggestionFactory) {
        this.cloudBrigadierManager = cloudBrigadierManager;
        this.commandManager = commandManager;
        this.brigadierSuggestionFactory = new BrigadierSuggestionFactory<C, S>(cloudBrigadierManager, commandManager, suggestionFactory);
    }
    
    @Override
    public LiteralCommandNode<S> createNode(final String label, final CommandNode<C> cloudCommand, final Command<S> executor, final BrigadierPermissionChecker<C> permissionChecker) {
        final LiteralArgumentBuilder<S> literalArgumentBuilder = (LiteralArgumentBuilder<S>)LiteralArgumentBuilder.literal(label).requires((Predicate)this.requirement(cloudCommand, permissionChecker));
        this.updateExecutes((ArgumentBuilder<S, ?>)literalArgumentBuilder, cloudCommand, executor);
        final LiteralCommandNode<S> constructedRoot = (LiteralCommandNode<S>)literalArgumentBuilder.build();
        for (final CommandNode<C> child : cloudCommand.children()) {
            constructedRoot.addChild(this.constructCommandNode(child, permissionChecker, executor).build());
        }
        return constructedRoot;
    }
    
    private BrigadierPermissionPredicate<C, S> requirement(final CommandNode<C> cloudCommand, final BrigadierPermissionChecker<C> permissionChecker) {
        return new BrigadierPermissionPredicate<C, S>(this.cloudBrigadierManager.senderMapper(), permissionChecker, cloudCommand);
    }
    
    @Override
    public LiteralCommandNode<S> createNode(final String label, final xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command<C> cloudCommand, final Command<S> executor, final BrigadierPermissionChecker<C> permissionChecker) {
        final CommandNode<C> node = this.commandManager.commandTree().getNamedNode(cloudCommand.rootComponent().name());
        Objects.requireNonNull(node, "node");
        return this.createNode(label, node, executor, permissionChecker);
    }
    
    @Override
    public LiteralCommandNode<S> createNode(final String label, final xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command<C> cloudCommand, final Command<S> executor) {
        return this.createNode(label, cloudCommand, executor, (sender, permission) -> this.commandManager.testPermission((C)sender, permission).allowed());
    }
    
    private ArgumentBuilder<S, ?> constructCommandNode(final CommandNode<C> root, final BrigadierPermissionChecker<C> permissionChecker, final Command<S> executor) {
        if (root.component().parser() instanceof AggregateParser) {
            final AggregateParser<C, ?> aggregateParser = (AggregateParser)root.component().parser();
            return this.constructAggregateNode(aggregateParser, root, permissionChecker, executor);
        }
        ArgumentBuilder<S, ?> argumentBuilder;
        if (root.component().type() == CommandComponent.ComponentType.LITERAL) {
            argumentBuilder = this.createLiteralArgumentBuilder(root.component(), root, permissionChecker);
        }
        else {
            argumentBuilder = this.createVariableArgumentBuilder(root.component(), root, permissionChecker);
        }
        this.updateExecutes(argumentBuilder, root, executor);
        for (final CommandNode<C> node : root.children()) {
            argumentBuilder.then((ArgumentBuilder)this.constructCommandNode(node, permissionChecker, executor));
        }
        return argumentBuilder;
    }
    
    private ArgumentBuilder<S, ?> createLiteralArgumentBuilder(final CommandComponent<C> component, final CommandNode<C> root, final BrigadierPermissionChecker<C> permissionChecker) {
        return (ArgumentBuilder<S, ?>)LiteralArgumentBuilder.literal(component.name()).requires((Predicate)this.requirement(root, permissionChecker));
    }
    
    private ArgumentBuilder<S, ?> createVariableArgumentBuilder(final CommandComponent<C> component, final CommandNode<C> root, final BrigadierPermissionChecker<C> permissionChecker) {
        final ArgumentMapping<S> argumentMapping = this.getArgument(component.valueType(), component.parser());
        SuggestionProvider<S> provider;
        if (argumentMapping.suggestionsType() == SuggestionsType.CLOUD_SUGGESTIONS) {
            provider = (SuggestionProvider<S>)new CloudDelegatingSuggestionProvider((BrigadierSuggestionFactory<Object, Object>)this.brigadierSuggestionFactory, (CommandNode<Object>)root);
        }
        else {
            provider = argumentMapping.suggestionProvider();
        }
        return (ArgumentBuilder<S, ?>)RequiredArgumentBuilder.argument(component.name(), (ArgumentType)argumentMapping.argumentType()).suggests((SuggestionProvider)provider).requires((Predicate)this.requirement(root, permissionChecker));
    }
    
    private ArgumentBuilder<S, ?> constructAggregateNode(final AggregateParser<C, ?> aggregateParser, final CommandNode<C> root, final BrigadierPermissionChecker<C> permissionChecker, final Command<S> executor) {
        final Iterator<CommandComponent<C>> components = aggregateParser.components().iterator();
        final List<ArgumentBuilder<S, ?>> argumentBuilders = new ArrayList<ArgumentBuilder<S, ?>>();
        while (components.hasNext()) {
            final CommandComponent<C> component = components.next();
            final ArgumentBuilder<S, ?> fragmentBuilder = this.createVariableArgumentBuilder(component, root, permissionChecker);
            if (this.cloudBrigadierManager.settings().get(BrigadierSetting.FORCE_EXECUTABLE)) {
                fragmentBuilder.executes((Command)executor);
            }
            argumentBuilders.add(fragmentBuilder);
        }
        final ArgumentBuilder<S, ?> tail = argumentBuilders.get(argumentBuilders.size() - 1);
        for (final CommandNode<C> node : root.children()) {
            tail.then((ArgumentBuilder)this.constructCommandNode(node, permissionChecker, executor));
        }
        this.updateExecutes(tail, root, executor);
        for (int i = argumentBuilders.size() - 1; i > 0; --i) {
            argumentBuilders.get(i - 1).then((ArgumentBuilder)argumentBuilders.get(i));
        }
        return argumentBuilders.get(0);
    }
    
    private <K extends ArgumentParser<C, ?>> ArgumentMapping<S> getArgument(final TypeToken<?> valueType, final K argumentParser) {
        if (argumentParser instanceof MappedArgumentParser) {
            return this.getArgument(valueType, ((MappedArgumentParser)argumentParser).baseParser());
        }
        final BrigadierMapping<C, K, S> mapping = this.cloudBrigadierManager.mappings().mapping(argumentParser.getClass());
        if (mapping == null || mapping.mapper() == null) {
            return this.getDefaultMapping(valueType);
        }
        final SuggestionProvider<S> suggestionProvider = mapping.makeSuggestionProvider(argumentParser);
        if (suggestionProvider == BrigadierMapping.delegateSuggestions()) {
            return (ArgumentMapping<S>)ImmutableArgumentMapping.builder().argumentType((ArgumentType<?>)mapping.mapper().apply(argumentParser)).suggestionsType(SuggestionsType.CLOUD_SUGGESTIONS).build();
        }
        return ImmutableArgumentMapping.builder().argumentType((ArgumentType<?>)mapping.mapper().apply(argumentParser)).suggestionProvider(suggestionProvider).build();
    }
    
    private ArgumentMapping<S> getDefaultMapping(final TypeToken<?> type) {
        final ArgumentTypeFactory<?> argumentTypeSupplier = this.cloudBrigadierManager.defaultArgumentTypeFactories().get(GenericTypeReflector.erase(type.getType()));
        if (argumentTypeSupplier != null) {
            final ArgumentType<?> argumentType = argumentTypeSupplier.create();
            if (argumentType != null) {
                return (ArgumentMapping<S>)ImmutableArgumentMapping.builder().argumentType(argumentType).build();
            }
        }
        return (ArgumentMapping<S>)ImmutableArgumentMapping.builder().argumentType((ArgumentType<?>)StringArgumentType.word()).suggestionsType(SuggestionsType.CLOUD_SUGGESTIONS).build();
    }
    
    private void updateExecutes(final ArgumentBuilder<S, ?> builder, final CommandNode<C> node, final Command<S> executor) {
        if (this.cloudBrigadierManager.settings().get(BrigadierSetting.FORCE_EXECUTABLE) || node.isLeaf() || node.component().optional() || node.command() != null || node.children().stream().map((Function<? super Object, ?>)CommandNode::component).filter(Objects::nonNull).anyMatch(CommandComponent::optional)) {
            builder.executes((Command)executor);
        }
    }
}
