// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.syntax;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.flag.CommandFlag;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.flag.CommandFlagParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate.AggregateParser;
import java.util.function.Predicate;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import java.lang.reflect.Type;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public class StandardCommandSyntaxFormatter<C> implements CommandSyntaxFormatter<C>
{
    private final CommandManager<C> manager;
    
    public StandardCommandSyntaxFormatter(final CommandManager<C> manager) {
        this.manager = manager;
    }
    
    @Override
    public final String apply(final C sender, final List<CommandComponent<C>> commandComponents, final CommandNode<C> node) {
        return this.apply(commandComponents, node, n -> {
            if (sender == null) {
                return true;
            }
            else {
                final Map<Type, Permission> accessMap = n.nodeMeta().getOrDefault(CommandNode.META_KEY_ACCESS, Collections.emptyMap());
                accessMap.entrySet().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Map.Entry<Type, Permission> entry = iterator.next();
                    if (GenericTypeReflector.isSuperType(entry.getKey(), sender.getClass()) && this.manager.testPermission((C)sender, entry.getValue()).allowed()) {
                        return true;
                    }
                }
                return false;
            }
        });
    }
    
    private String apply(final List<CommandComponent<C>> commandComponents, final CommandNode<C> node, final Predicate<CommandNode<C>> filter) {
        final FormattingInstance formattingInstance = this.createInstance();
        final Iterator<CommandComponent<C>> iterator = commandComponents.iterator();
        while (iterator.hasNext()) {
            final CommandComponent<C> commandComponent = iterator.next();
            if (commandComponent.type() == CommandComponent.ComponentType.LITERAL) {
                formattingInstance.appendLiteral(commandComponent);
            }
            else if (commandComponent.parser() instanceof AggregateParser) {
                final AggregateParser<?, ?> aggregateParser = (AggregateParser)commandComponent.parser();
                formattingInstance.appendAggregate(commandComponent, aggregateParser);
            }
            else if (commandComponent.type() == CommandComponent.ComponentType.FLAG) {
                formattingInstance.appendFlag((CommandFlagParser)commandComponent.parser());
            }
            else if (commandComponent.required()) {
                formattingInstance.appendRequired(commandComponent);
            }
            else {
                formattingInstance.appendOptional(commandComponent);
            }
            if (iterator.hasNext()) {
                formattingInstance.appendBlankSpace();
            }
        }
        for (CommandNode<C> tail = node; tail != null && !tail.isLeaf() && filter.test(tail); tail = tail.children().get(0)) {
            if (tail.children().size() > 1) {
                formattingInstance.appendBlankSpace();
                final Iterator<CommandNode<C>> childIterator = tail.children().stream().filter((Predicate<? super Object>)filter).iterator();
                while (childIterator.hasNext()) {
                    final CommandNode<C> child = childIterator.next();
                    if (child.component() == null) {
                        continue;
                    }
                    switch (child.component().type()) {
                        case LITERAL: {
                            formattingInstance.appendName(child.component().name());
                            break;
                        }
                        case REQUIRED_VARIABLE: {
                            formattingInstance.appendRequired(child.component());
                            break;
                        }
                        case OPTIONAL_VARIABLE: {
                            formattingInstance.appendOptional(child.component());
                            break;
                        }
                    }
                    if (!childIterator.hasNext()) {
                        continue;
                    }
                    formattingInstance.appendPipe();
                }
                break;
            }
            if (!filter.test(tail.children().get(0))) {
                break;
            }
            final CommandComponent<C> component = tail.children().get(0).component();
            if (component.parser() instanceof AggregateParser) {
                final AggregateParser<?, ?> aggregateParser2 = (AggregateParser)component.parser();
                formattingInstance.appendBlankSpace();
                formattingInstance.appendAggregate(component, aggregateParser2);
            }
            else if (component.type() == CommandComponent.ComponentType.FLAG) {
                formattingInstance.appendBlankSpace();
                formattingInstance.appendFlag((CommandFlagParser)component.parser());
            }
            else if (component.type() == CommandComponent.ComponentType.LITERAL) {
                formattingInstance.appendBlankSpace();
                formattingInstance.appendLiteral(component);
            }
            else {
                formattingInstance.appendBlankSpace();
                if (component.required()) {
                    formattingInstance.appendRequired(component);
                }
                else {
                    formattingInstance.appendOptional(component);
                }
            }
        }
        return formattingInstance.toString();
    }
    
    protected FormattingInstance createInstance() {
        return new FormattingInstance();
    }
    
    @API(status = API.Status.STABLE)
    public static class FormattingInstance
    {
        private final StringBuilder builder;
        
        protected FormattingInstance() {
            this.builder = new StringBuilder();
        }
        
        @Override
        public final String toString() {
            return this.builder.toString();
        }
        
        public void appendLiteral(final CommandComponent<?> literal) {
            this.appendName(literal.name());
        }
        
        @API(status = API.Status.STABLE)
        public void appendAggregate(final CommandComponent<?> component, final AggregateParser<?, ?> parser) {
            final String prefix = component.required() ? this.requiredPrefix() : this.optionalPrefix();
            final String suffix = component.required() ? this.requiredSuffix() : this.optionalSuffix();
            this.builder.append(prefix);
            final Iterator<? extends CommandComponent<?>> innerComponents = parser.components().iterator();
            while (innerComponents.hasNext()) {
                final CommandComponent<?> innerComponent = (CommandComponent<?>)innerComponents.next();
                this.builder.append(prefix);
                this.appendName(innerComponent.name());
                this.builder.append(suffix);
                if (innerComponents.hasNext()) {
                    this.builder.append(' ');
                }
            }
            this.builder.append(suffix);
        }
        
        public void appendFlag(final CommandFlagParser<?> flagParser) {
            this.builder.append(this.optionalPrefix());
            final Iterator<CommandFlag<?>> flagIterator = flagParser.flags().iterator();
            while (flagIterator.hasNext()) {
                final CommandFlag<?> flag = flagIterator.next();
                this.appendName(String.format("--%s", flag.name()));
                if (flag.commandComponent() != null) {
                    this.builder.append(' ');
                    this.builder.append(this.optionalPrefix());
                    this.appendName(flag.commandComponent().name());
                    this.builder.append(this.optionalSuffix());
                }
                if (flagIterator.hasNext()) {
                    this.appendBlankSpace();
                    this.appendPipe();
                    this.appendBlankSpace();
                }
            }
            this.builder.append(this.optionalSuffix());
        }
        
        public void appendRequired(final CommandComponent<?> argument) {
            this.builder.append(this.requiredPrefix());
            this.appendName(argument.name());
            this.builder.append(this.requiredSuffix());
        }
        
        public void appendOptional(final CommandComponent<?> argument) {
            this.builder.append(this.optionalPrefix());
            this.appendName(argument.name());
            this.builder.append(this.optionalSuffix());
        }
        
        public void appendPipe() {
            this.builder.append("|");
        }
        
        public void appendName(final String name) {
            this.builder.append(name);
        }
        
        public String requiredPrefix() {
            return "<";
        }
        
        public String requiredSuffix() {
            return ">";
        }
        
        public String optionalPrefix() {
            return "[";
        }
        
        public String optionalSuffix() {
            return "]";
        }
        
        public void appendBlankSpace() {
            this.builder.append(' ');
        }
    }
}
