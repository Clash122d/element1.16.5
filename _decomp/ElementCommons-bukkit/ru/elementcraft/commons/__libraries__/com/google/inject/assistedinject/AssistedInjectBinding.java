// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;

public interface AssistedInjectBinding<T>
{
    Key<T> getKey();
    
    Collection<AssistedMethod> getAssistedMethods();
}
