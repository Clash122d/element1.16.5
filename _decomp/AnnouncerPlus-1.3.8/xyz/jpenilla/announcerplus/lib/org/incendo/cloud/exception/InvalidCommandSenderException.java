// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.TypeUtils;
import java.util.Collection;
import java.util.HashSet;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import java.lang.reflect.Type;
import java.util.Set;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class InvalidCommandSenderException extends CommandParseException
{
    private final Set<Type> requiredSenderTypes;
    private final Command<?> command;
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public InvalidCommandSenderException(final Object commandSender, final Type requiredSenderTypes, final List<CommandComponent<?>> currentChain, final Command<?> command) {
        this(commandSender, new HashSet<Type>(Collections.singletonList(requiredSenderTypes)), currentChain, command);
    }
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public InvalidCommandSenderException(final Object commandSender, final Set<Type> requiredSenderTypes, final List<CommandComponent<?>> currentChain, final Command<?> command) {
        super(commandSender, currentChain);
        this.requiredSenderTypes = Collections.unmodifiableSet((Set<? extends Type>)requiredSenderTypes);
        this.command = command;
    }
    
    public Set<Type> requiredSenderTypes() {
        return this.requiredSenderTypes;
    }
    
    @Override
    public String getMessage() {
        if (this.requiredSenderTypes.size() == 1) {
            return String.format("%s is not allowed to execute that command. Must be of type %s", this.commandSender().getClass().getSimpleName(), TypeUtils.simpleName(this.requiredSenderTypes.iterator().next()));
        }
        return String.format("%s is not allowed to execute that command. Must be one of %s", this.commandSender().getClass().getSimpleName(), this.requiredSenderTypes.stream().map((Function<? super Object, ?>)TypeUtils::simpleName).collect((Collector<? super Object, ?, String>)Collectors.joining(", ")));
    }
    
    @API(status = API.Status.STABLE)
    public Command<?> command() {
        return this.command;
    }
}
