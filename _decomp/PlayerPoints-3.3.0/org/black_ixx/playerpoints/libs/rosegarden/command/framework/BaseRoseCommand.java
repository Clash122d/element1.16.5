// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.framework;

import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Optional;
import org.bukkit.command.CommandException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.lang.reflect.Method;
import java.util.function.Function;
import java.util.Comparator;
import java.util.List;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;

public abstract class BaseRoseCommand implements RoseCommand
{
    protected final RosePlugin rosePlugin;
    private String activeName;
    private List<String> activeAliases;
    private CommandInfo commandInfo;
    
    public BaseRoseCommand(final RosePlugin rosePlugin) {
        this.rosePlugin = rosePlugin;
    }
    
    protected abstract CommandInfo createCommandInfo();
    
    protected final void setNameAndAliases(final String name, final List<String> aliases) {
        this.activeName = name;
        this.activeAliases = aliases;
    }
    
    protected final CommandInfo getCommandInfo() {
        if (this.commandInfo == null) {
            this.commandInfo = this.createCommandInfo();
        }
        return this.commandInfo;
    }
    
    @Override
    public final String getName() {
        if (this.activeName == null) {
            this.activeName = this.getCommandInfo().name();
        }
        return this.activeName;
    }
    
    @Override
    public final List<String> getAliases() {
        if (this.activeAliases == null) {
            this.activeAliases = this.getCommandInfo().aliases();
        }
        return this.activeAliases;
    }
    
    @Override
    public final String getPermission() {
        return this.getCommandInfo().permission();
    }
    
    @Override
    public final boolean isPlayerOnly() {
        return this.getCommandInfo().playerOnly();
    }
    
    @Override
    public final String getDescriptionKey() {
        return this.getCommandInfo().descriptionKey();
    }
    
    @Override
    public final ArgumentsDefinition getCommandArguments() {
        return this.commandInfo.arguments();
    }
    
    protected boolean hasPriority() {
        return false;
    }
    
    @Override
    public void invoke(final CommandContext context) {
        final List<Method> methods = this.getExecuteMethods();
        if (!this.verifyMethods(methods)) {
            return;
        }
        final Optional<Method> method = methods.stream().map(x -> new MethodScore(this.getParameterMatchScore(x.getParameterTypes(), context.getUsedArgumentTypes()), x)).sorted(Comparator.comparingInt(MethodScore::score).reversed()).map((Function<? super Object, ? extends Method>)MethodScore::method).findFirst();
        if (!method.isPresent()) {
            final String arguments = Arrays.stream(context.getUsedArgumentTypes()).map((Function<? super Class<?>, ?>)Class::getName).collect((Collector<? super Object, ?, String>)Collectors.joining(", "));
            this.rosePlugin.getLogger().warning("No matching @RoseExecutable method found for command " + this.getCommandInfo().name() + ". Expected arguments (or similar matching optional arguments): [" + arguments + "]");
            return;
        }
        try {
            final Method executeMethod = method.get();
            final Object[] parameters = this.buildMethodParameters(context, executeMethod);
            executeMethod.setAccessible(true);
            executeMethod.invoke(this, parameters);
        }
        catch (final ReflectiveOperationException e) {
            throw new CommandException("An error occurred while executing the command", (Throwable)e);
        }
    }
    
    private boolean verifyMethods(final List<Method> methods) {
        if (methods.isEmpty()) {
            this.rosePlugin.getLogger().warning("No @RoseExecutable methods found for command " + this.getCommandInfo().name());
            return false;
        }
        for (final Method method : methods) {
            final Class<?>[] parameters = method.getParameterTypes();
            if (parameters.length == 0 || parameters[0] != CommandContext.class) {
                this.rosePlugin.getLogger().warning("Invalid @RoseExecutable method for command " + this.getCommandInfo().name() + ". Must have a first parameter of type CommandContext.");
                return false;
            }
        }
        return true;
    }
    
    private int getParameterMatchScore(final Class<?>[] methodTypes, final Class<?>[] argumentTypes) {
        int score = 0;
        for (int maxItems = Math.max(methodTypes.length - 1, argumentTypes.length), i = 0; i < maxItems; ++i) {
            final Class<?> methodType = this.arrayGetOrNull(methodTypes, i + 1);
            final Class<?> argumentType = this.arrayGetOrNull(argumentTypes, i);
            if (methodType == null) {
                return Integer.MIN_VALUE;
            }
            if (argumentType == null) {
                if (methodType.isPrimitive()) {
                    return Integer.MIN_VALUE;
                }
                --score;
            }
            else {
                if (!methodType.isAssignableFrom(argumentType)) {
                    return Integer.MIN_VALUE;
                }
                ++score;
            }
        }
        return score;
    }
    
    private <T> T arrayGetOrNull(final T[] array, final int index) {
        return (index >= 0 && index < array.length) ? array[index] : null;
    }
    
    protected Object[] buildMethodParameters(final CommandContext context, final Method method) {
        final Object[] parameters = new Object[method.getParameterCount()];
        parameters[0] = context;
        final Class<?>[] parameterTypes = method.getParameterTypes();
        final Map<Class<?>, Integer> parameterCounts = new HashMap<Class<?>, Integer>();
        for (int i = 1; i < parameters.length; ++i) {
            final Class<?> parameterType = parameterTypes[i];
            int index;
            if (parameterCounts.containsKey(parameterType)) {
                index = parameterCounts.get(parameterType) + 1;
                parameterCounts.put(parameterType, index);
            }
            else {
                index = 0;
                parameterCounts.put(parameterType, index);
            }
            parameters[i] = context.get(index, parameterType);
        }
        return parameters;
    }
    
    private static class MethodScore implements Comparable<MethodScore>
    {
        private final int score;
        private final Method method;
        
        private MethodScore(final int score, final Method method) {
            this.score = score;
            this.method = method;
        }
        
        public int score() {
            return this.score;
        }
        
        public Method method() {
            return this.method;
        }
        
        @Override
        public int compareTo(final MethodScore o) {
            return Double.compare(this.score, o.score);
        }
    }
}
