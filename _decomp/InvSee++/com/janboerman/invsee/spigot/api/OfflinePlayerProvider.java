// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api;

import java.util.Collections;
import java.util.Objects;
import java.util.Comparator;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.Set;
import java.util.function.Consumer;

public interface OfflinePlayerProvider
{
    void getAll(final Consumer<String> consumer);
    
    @Deprecated
    default Set<String> getAll() {
        final ConcurrentSkipListSet obj;
        final Set<String> result = obj = new ConcurrentSkipListSet(String.CASE_INSENSITIVE_ORDER);
        Objects.requireNonNull(obj);
        this.getAll((Consumer<String>)obj::add);
        return result;
    }
    
    void getWithPrefix(final String prefix, final Consumer<String> consumer);
    
    @Deprecated
    default Set<String> getWithPrefix(final String prefix) {
        final ConcurrentSkipListSet obj;
        final Set<String> result = obj = new ConcurrentSkipListSet(String.CASE_INSENSITIVE_ORDER);
        Objects.requireNonNull(obj);
        this.getWithPrefix(prefix, (Consumer<String>)obj::add);
        return result;
    }
    
    public static class Dummy implements OfflinePlayerProvider
    {
        public static final Dummy INSTANCE;
        
        private Dummy() {
        }
        
        @Override
        public void getAll(final Consumer<String> consumer) {
        }
        
        @Override
        public void getWithPrefix(final String prefix, final Consumer<String> consumer) {
        }
        
        @Override
        public Set<String> getAll() {
            return Collections.emptySet();
        }
        
        @Override
        public Set<String> getWithPrefix(final String prefix) {
            return Collections.emptySet();
        }
        
        static {
            INSTANCE = new Dummy();
        }
    }
}
