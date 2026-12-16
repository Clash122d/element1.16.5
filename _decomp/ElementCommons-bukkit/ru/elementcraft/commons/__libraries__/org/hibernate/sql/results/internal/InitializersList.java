// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.EntityInitializerImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;

public final class InitializersList
{
    private final Initializer<?>[] initializers;
    private final Initializer<?>[] sortedForResolveInstance;
    private final boolean hasCollectionInitializers;
    
    private InitializersList(final Initializer<?>[] initializers, final Initializer<?>[] sortedForResolveInstance, final boolean hasCollectionInitializers) {
        this.initializers = initializers;
        this.sortedForResolveInstance = sortedForResolveInstance;
        this.hasCollectionInitializers = hasCollectionInitializers;
    }
    
    public Initializer<?>[] getInitializers() {
        return this.initializers;
    }
    
    public Initializer<?>[] getSortedForResolveInstance() {
        return this.sortedForResolveInstance;
    }
    
    @Deprecated
    public List<Initializer<?>> asList() {
        return Arrays.asList(this.initializers);
    }
    
    public int size() {
        return this.initializers.length;
    }
    
    public static class Builder
    {
        private final ArrayList<Initializer<?>> initializers;
        int nonCollectionInitializersNum;
        int resolveFirstNum;
        
        public Builder() {
            this.nonCollectionInitializersNum = 0;
            this.resolveFirstNum = 0;
            this.initializers = new ArrayList<Initializer<?>>();
        }
        
        public Builder(final int size) {
            this.nonCollectionInitializersNum = 0;
            this.resolveFirstNum = 0;
            this.initializers = new ArrayList<Initializer<?>>(size);
        }
        
        public void addInitializer(final Initializer<?> initializer) {
            this.initializers.add(initializer);
            if (!initializer.isCollectionInitializer()) {
                ++this.nonCollectionInitializersNum;
            }
            if (initializeFirst(initializer)) {
                ++this.resolveFirstNum;
            }
        }
        
        private static boolean initializeFirst(final Initializer<?> initializer) {
            return initializer instanceof EntityInitializerImpl;
        }
        
        public InitializersList build() {
            final int size = this.initializers.size();
            final Initializer<?>[] sortedForResolveInstance = new Initializer[size];
            int resolveFirstIdx = 0;
            int resolveLaterIdx = this.resolveFirstNum;
            final Initializer<?>[] array;
            final Initializer<?>[] originalSortInitializers = array = this.toArray(this.initializers);
            for (final Initializer<?> initializer : array) {
                if (initializeFirst(initializer)) {
                    sortedForResolveInstance[resolveFirstIdx++] = initializer;
                }
                else {
                    sortedForResolveInstance[resolveLaterIdx++] = initializer;
                }
            }
            final boolean hasCollectionInitializers = this.nonCollectionInitializersNum != this.initializers.size();
            return new InitializersList(originalSortInitializers, sortedForResolveInstance, hasCollectionInitializers);
        }
        
        private Initializer<?>[] toArray(final ArrayList<Initializer<?>> initializers) {
            return initializers.toArray(new Initializer[initializers.size()]);
        }
    }
}
