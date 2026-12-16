// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.Binding;

public interface ConvertedConstantBinding<T> extends Binding<T>, HasDependencies
{
    T getValue();
    
    TypeConverterBinding getTypeConverterBinding();
    
    Key<String> getSourceKey();
    
    Set<Dependency<?>> getDependencies();
}
