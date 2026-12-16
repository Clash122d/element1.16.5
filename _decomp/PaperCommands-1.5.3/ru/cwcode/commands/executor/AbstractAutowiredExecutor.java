// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.executor;

import java.util.Iterator;
import revxrsal.asm.MethodCaller;
import java.util.HashMap;
import java.util.Map;
import revxrsal.asm.BoundMethodCaller;
import ru.cwcode.commands.Argument;
import ru.cwcode.cwutils.messages.MessageReturn;
import ru.cwcode.cwutils.collections.CollectionUtils;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Arrays;
import java.util.List;
import ru.cwcode.commands.api.CommandsAPI;
import ru.cwcode.commands.arguments.ExactStringArg;
import java.lang.reflect.Method;

public abstract class AbstractAutowiredExecutor extends AbstractExecutor
{
    private final MethodTypeNode rootNode;
    
    public AbstractAutowiredExecutor() {
        this.rootNode = new MethodTypeNode();
        for (final Method declaredMethod : this.getClass().getDeclaredMethods()) {
            if (!declaredMethod.isSynthetic()) {
                this.rootNode.register(declaredMethod, this);
            }
        }
    }
    
    @Override
    public void executeForPlayer() {
        final Argument[] args = this.parser.args;
        final int argsLength = args.length;
        final Object[] mapped = new Object[argsLength];
        final Class<?>[] mappedTypes = new Class[argsLength];
        int mappedParametersCount = 0;
        for (final Argument arg : args) {
            if (!(arg instanceof ExactStringArg)) {
                final Object map = arg.map();
                mapped[mappedParametersCount] = map;
                mappedTypes[mappedParametersCount] = map.getClass();
                ++mappedParametersCount;
            }
        }
        final BoundMethodCaller foundedMethod = this.rootNode.find(mappedTypes, mappedParametersCount);
        if (foundedMethod == null) {
            throw new MessageReturn(CommandsAPI.l10n.get("error.noSuchMethod", CollectionUtils.toString((List<Object>)Arrays.stream(mappedTypes).filter(Objects::nonNull).map((Function<? super Class<?>, ?>)Class::getSimpleName).collect((Collector<? super Object, ?, List<T>>)Collectors.toList()))));
        }
        try {
            foundedMethod.call(Arrays.copyOf(mapped, mappedParametersCount));
        }
        catch (final Exception e) {
            final Throwable cause = e.getCause();
            if (cause instanceof Exception) {
                this.handleError((Exception)cause);
                return;
            }
            this.handleError(e);
        }
    }
    
    private static class MethodTypeNode
    {
        private BoundMethodCaller method;
        private final Map<Class<?>, MethodTypeNode> children;
        
        private MethodTypeNode() {
            this.children = new HashMap<Class<?>, MethodTypeNode>();
        }
        
        public void register(final Method method, final Object bindTo) {
            this.register(method.getParameterTypes(), MethodCaller.wrap(method).bindTo(bindTo), 0);
        }
        
        private void register(final Class<?>[] parameterTypes, final BoundMethodCaller method, final int level) {
            if (level == parameterTypes.length) {
                this.method = method;
                return;
            }
            this.children.computeIfAbsent(parameterTypes[level], __ -> new MethodTypeNode()).register(parameterTypes, method, level + 1);
        }
        
        public BoundMethodCaller find(final Class<?>[] parameterTypes, final int depth) {
            return this.find(parameterTypes, 0, depth);
        }
        
        private BoundMethodCaller find(final Class<?>[] parameterTypes, final int level, final int depth) {
            if (level == depth) {
                return this.method;
            }
            for (final Map.Entry<Class<?>, MethodTypeNode> entry : this.children.entrySet()) {
                if (entry.getKey().isAssignableFrom(parameterTypes[level])) {
                    final BoundMethodCaller result = entry.getValue().find(parameterTypes, level + 1, depth);
                    if (result != null) {
                        return result;
                    }
                    continue;
                }
            }
            return null;
        }
    }
}
