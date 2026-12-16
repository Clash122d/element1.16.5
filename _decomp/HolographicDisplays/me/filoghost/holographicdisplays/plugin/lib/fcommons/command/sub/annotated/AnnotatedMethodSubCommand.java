// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.annotated;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommand;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.CommandContext;
import java.util.HashMap;
import java.lang.reflect.InvocationTargetException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.validation.CommandException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.command.sub.SubCommandContext;
import org.bukkit.command.CommandSender;
import java.lang.reflect.AnnotatedElement;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.List;
import java.lang.reflect.Method;
import java.util.Map;

public class AnnotatedMethodSubCommand extends AnnotatedSubCommand
{
    private static final Map<Class<?>, MethodParameterProvider> parameterProviders;
    private final Object instance;
    private final Method method;
    private final List<MethodParameterProvider> methodParameterProviders;
    
    protected AnnotatedMethodSubCommand(final Object instance, final Method method) {
        this.instance = instance;
        (this.method = method).setAccessible(true);
        super.readPropertiesFromAnnotations();
        this.methodParameterProviders = Arrays.stream(method.getParameterTypes()).map(paramType -> {
            final MethodParameterProvider parameterProvider = AnnotatedMethodSubCommand.parameterProviders.get(paramType);
            if (parameterProvider == null) {
                new IllegalArgumentException("Method " + method.getName() + " contains unsupported parameter type: " + paramType.getSimpleName());
                throw;
            }
            else {
                return parameterProvider;
            }
        }).collect((Collector<? super Object, ?, List<MethodParameterProvider>>)Collectors.toList());
    }
    
    @Override
    protected AnnotatedElement getAnnotatedElement() {
        return this.method;
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final SubCommandContext context) throws CommandException {
        final Object[] methodParameters = this.methodParameterProviders.stream().map(provider -> provider.get(context)).toArray();
        try {
            this.method.invoke(this.instance, methodParameters);
        }
        catch (final InvocationTargetException e) {
            if (e.getCause() instanceof CommandException) {
                throw (CommandException)e.getCause();
            }
            throw new RuntimeException(e.getCause());
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    static {
        (parameterProviders = new HashMap<Class<?>, MethodParameterProvider>()).put(SubCommandContext.class, context -> context);
        AnnotatedMethodSubCommand.parameterProviders.put(CommandSender.class, CommandContext::getSender);
        AnnotatedMethodSubCommand.parameterProviders.put(SubCommand.class, SubCommandContext::getSubCommand);
        AnnotatedMethodSubCommand.parameterProviders.put(String[].class, CommandContext::getArgs);
    }
    
    private interface MethodParameterProvider
    {
        Object get(final SubCommandContext p0);
    }
}
