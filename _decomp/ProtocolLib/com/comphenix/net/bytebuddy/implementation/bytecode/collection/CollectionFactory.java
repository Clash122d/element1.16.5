// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.bytecode.collection;

import com.comphenix.net.bytebuddy.implementation.bytecode.StackManipulation;
import java.util.List;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;

public interface CollectionFactory
{
    TypeDescription.Generic getComponentType();
    
    StackManipulation withValues(final List<? extends StackManipulation> p0);
}
