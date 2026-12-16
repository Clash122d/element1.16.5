// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.framework;

import java.util.Collection;
import java.util.function.Function;
import com.google.common.collect.Iterables;
import java.util.Collections;
import java.util.Arrays;
import com.google.common.collect.MultimapBuilder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import com.google.common.collect.ListMultimap;
import java.util.List;
import java.util.Map;
import org.bukkit.command.CommandSender;

public class CommandContext
{
    private final CommandSender sender;
    private final String commandLabel;
    private final String[] rawArguments;
    private final Map<Argument.CommandArgument<?>, Object> parametersByArgument;
    private final List<Argument.CommandArgument<?>> usedParameters;
    private final ListMultimap<Class<?>, Object> parametersByType;
    private final Map<String, Object> parametersByName;
    private final List<Argument> argumentsPath;
    private final Map<Argument, String[]> rawArgumentsPath;
    
    public CommandContext(final CommandSender sender, final String commandLabel, final String[] rawArguments) {
        this.sender = sender;
        this.commandLabel = commandLabel;
        this.rawArguments = rawArguments;
        this.parametersByArgument = new LinkedHashMap<Argument.CommandArgument<?>, Object>();
        this.usedParameters = new ArrayList<Argument.CommandArgument<?>>();
        this.parametersByType = (ListMultimap<Class<?>, Object>)MultimapBuilder.hashKeys().arrayListValues().build();
        this.parametersByName = new LinkedHashMap<String, Object>();
        this.argumentsPath = new ArrayList<Argument>();
        this.rawArgumentsPath = new LinkedHashMap<Argument, String[]>();
    }
    
    public CommandSender getSender() {
        return this.sender;
    }
    
    public String getCommandLabel() {
        return this.commandLabel;
    }
    
    public String[] getRawArguments() {
        return Arrays.copyOf(this.rawArguments, this.rawArguments.length);
    }
    
    public String[] getRawArguments(final Argument argument) {
        return this.rawArgumentsPath.getOrDefault(argument, new String[0]);
    }
    
    protected <T> void put(final Argument argument, final T value, final List<String> input) {
        this.argumentsPath.add(argument);
        this.rawArgumentsPath.put(argument, input.toArray(new String[0]));
        if (argument instanceof Argument.CommandArgument) {
            final Argument.CommandArgument<?> commandArgument = (Argument.CommandArgument<?>)argument;
            if (!argument.optional() || value != null) {
                this.usedParameters.add(commandArgument);
            }
            this.parametersByArgument.put(commandArgument, value);
            this.parametersByType.put((Object)commandArgument.handler().getHandledType(), (Object)value);
            this.parametersByName.put(commandArgument.name(), value);
        }
    }
    
    protected void put(final Argument argument) {
        this.put(argument, (Object)null, Collections.emptyList());
    }
    
    public <T> T get(final Class<T> clazz) {
        return this.get(0, clazz);
    }
    
    public <T> T get(final int index, final Class<T> clazz) {
        final List<Object> values = this.parametersByType.get((Object)clazz);
        if (values.size() <= index) {
            return null;
        }
        return this.parametersByType.get((Object)clazz).get(index);
    }
    
    public <T> T get(final String name) {
        return (T)this.parametersByName.get(name);
    }
    
    public <T> T get(final int index) {
        return (T)Iterables.get((Iterable)this.parametersByArgument.values(), index, (Object)null);
    }
    
    protected Class<?>[] getUsedArgumentTypes() {
        return this.usedParameters.stream().map((Function<? super Object, ?>)Argument.CommandArgument::handler).map((Function<? super Object, ?>)ArgumentHandler::getHandledType).toArray(Class[]::new);
    }
    
    protected List<Argument> getArgumentsPath() {
        return new ArrayList<Argument>(this.argumentsPath);
    }
}
