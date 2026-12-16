// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston;

import javax.annotation.Nullable;
import org.enginehub.piston.inject.Key;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

public interface CommandValue
{
    ImmutableList<String> asStrings();
    
    default String asString() {
        final ImmutableList<String> values = this.asStrings();
        Preconditions.checkState(values.size() > 0, (Object)"No value present");
        Preconditions.checkState(values.size() == 1, (Object)"Too many values present");
        return (String)values.get(0);
    }
    
    default <T> ImmutableList<T> asMultiple(final Class<T> key) {
        return this.asMultiple((Key<T>)Key.of((Class<T>)key));
    }
    
     <T> ImmutableList<T> asMultiple(final Key<T> p0);
    
    @Nullable
    default <T> T asSingle(final Class<T> key) {
        return this.asSingle((Key<T>)Key.of((Class<T>)key));
    }
    
    @Nullable
    default <T> T asSingle(final Key<T> key) {
        final ImmutableList<T> values = this.asMultiple(key);
        if (values.size() == 0 && this.asStrings().size() > 0) {
            return null;
        }
        Preconditions.checkState(values.size() > 0, (Object)"No value present");
        Preconditions.checkState(values.size() == 1, (Object)"Too many values present");
        return (T)values.get(0);
    }
}
