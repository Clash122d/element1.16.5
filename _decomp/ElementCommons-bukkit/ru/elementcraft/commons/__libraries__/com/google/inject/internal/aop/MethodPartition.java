// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal.aop;

import java.lang.reflect.Member;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import java.util.ArrayList;
import java.lang.reflect.Method;
import java.util.List;

final class MethodPartition
{
    private final List<Method> candidates;
    
    public MethodPartition(final Method first, final Method second) {
        (this.candidates = new ArrayList<Method>()).add(first);
        this.candidates.add(second);
    }
    
    public MethodPartition addCandidate(final Method method) {
        this.candidates.add(method);
        return this;
    }
    
    public void collectEnhanceableMethods(final TypeLiteral<?> hostType, final Consumer<Method> methodVisitor, final Map<Method, Method> bridgeDelegates) {
        final Map<String, Method> leafMethods = new HashMap<String, Method>();
        final Map<String, Method> bridgeTargets = new HashMap<String, Method>();
        for (final Method candidate : this.candidates) {
            final String parametersKey = parametersKey(candidate.getParameterTypes());
            final Method existingLeafMethod = leafMethods.putIfAbsent(parametersKey, candidate);
            if (existingLeafMethod == null) {
                if (!candidate.isBridge()) {
                    continue;
                }
                bridgeTargets.put(parametersKey, null);
            }
            else {
                if (!existingLeafMethod.isBridge()) {
                    continue;
                }
                if (existingLeafMethod.getDeclaringClass() == candidate.getDeclaringClass()) {
                    if (!candidate.isBridge()) {
                        leafMethods.put(parametersKey, candidate);
                        bridgeTargets.remove(parametersKey);
                    }
                    else {
                        if (!existingLeafMethod.getReturnType().isAssignableFrom(candidate.getReturnType())) {
                            continue;
                        }
                        leafMethods.put(parametersKey, candidate);
                    }
                }
                else {
                    if (candidate.isBridge()) {
                        continue;
                    }
                    bridgeTargets.putIfAbsent(parametersKey, candidate);
                }
            }
        }
        for (final Map.Entry<String, Method> methodEntry : leafMethods.entrySet()) {
            final Method method = methodEntry.getValue();
            if ((method.getModifiers() & 0x10) != 0x0) {
                bridgeTargets.remove(methodEntry.getKey());
            }
            else {
                if (method.isBridge()) {
                    continue;
                }
                methodVisitor.accept(method);
            }
        }
        for (final Map.Entry<String, Method> targetEntry : bridgeTargets.entrySet()) {
            final Method originalBridge = leafMethods.get(targetEntry.getKey());
            final Method superTarget = targetEntry.getValue();
            Method enhanceableMethod = originalBridge;
            for (final Method candidate2 : this.candidates) {
                if (!candidate2.isBridge()) {
                    final boolean sameMethod = candidate2 == superTarget;
                    if (sameMethod) {
                        if (originalBridge.getReturnType() == superTarget.getReturnType() && !superTarget.getDeclaringClass().isInterface()) {
                            enhanceableMethod = superTarget;
                            break;
                        }
                        break;
                    }
                    else {
                        if (resolvedParametersMatch(originalBridge, hostType, candidate2) || (superTarget != null && resolvedParametersMatch(candidate2, hostType, superTarget))) {
                            bridgeDelegates.put(originalBridge, candidate2);
                            break;
                        }
                        continue;
                    }
                }
            }
            if ((enhanceableMethod.getModifiers() & 0x10) == 0x0) {
                methodVisitor.accept(enhanceableMethod);
            }
        }
    }
    
    private static String parametersKey(final Class<?>[] parameterTypes) {
        final StringBuilder key = new StringBuilder();
        for (int i = 0, len = parameterTypes.length; i < len; ++i) {
            if (i > 0) {
                key.append(',');
            }
            key.append(parameterTypes[i].getName());
        }
        return key.toString();
    }
    
    private static boolean resolvedParametersMatch(final Method subMethod, final TypeLiteral<?> host, final Method superMethod) {
        final Class<?>[] parameterTypes = subMethod.getParameterTypes();
        final List<TypeLiteral<?>> resolvedTypes = host.getParameterTypes(superMethod);
        for (int i = 0, len = parameterTypes.length; i < len; ++i) {
            if (parameterTypes[i] != resolvedTypes.get(i).getRawType()) {
                return false;
            }
        }
        return true;
    }
}
