// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.handlers.dependency;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.skinsrestorer.shadow.javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Set;
import java.lang.reflect.Type;
import java.util.HashSet;
import net.skinsrestorer.shadow.injector.context.ObjectIdentifier;
import net.skinsrestorer.shadow.injector.exceptions.InjectorException;
import net.skinsrestorer.shadow.injector.handlers.instantiation.Resolution;
import net.skinsrestorer.shadow.injector.context.ResolutionContext;
import net.skinsrestorer.shadow.injector.handlers.Handler;

public class CyclicDependenciesDetector implements Handler
{
    @Override
    public Resolution<?> resolve(final ResolutionContext context) {
        final ObjectIdentifier duplicateIdentifier = findRepeatedIdentifier(context);
        if (duplicateIdentifier != null) {
            final String traversalList = buildParentsList(context);
            throw new InjectorException("Found cyclic dependency' - already traversed '" + duplicateIdentifier + "' (full traversal list: " + traversalList + " -> " + context.getIdentifier() + ")");
        }
        return null;
    }
    
    @Nullable
    private static ObjectIdentifier findRepeatedIdentifier(final ResolutionContext context) {
        final Set<Type> types = new HashSet<Type>();
        types.add(context.getIdentifier().getType());
        for (final ResolutionContext parent : context.getParents()) {
            if (!types.add(parent.getIdentifier().getType())) {
                return parent.getIdentifier();
            }
        }
        return null;
    }
    
    private static String buildParentsList(final ResolutionContext context) {
        return context.getParents().stream().map(ctx -> ctx.getIdentifier().getType().getTypeName()).collect((Collector<? super Object, ?, String>)Collectors.joining(" -> "));
    }
}
