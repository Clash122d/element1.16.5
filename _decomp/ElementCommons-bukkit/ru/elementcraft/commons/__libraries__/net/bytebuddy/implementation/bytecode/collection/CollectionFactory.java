// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public interface CollectionFactory
{
    TypeDescription.Generic getComponentType();
    
    StackManipulation withValues(final List<? extends StackManipulation> p0);
}
