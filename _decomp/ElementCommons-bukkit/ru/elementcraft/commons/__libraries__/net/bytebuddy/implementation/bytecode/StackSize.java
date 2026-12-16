// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode;

import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;

public enum StackSize
{
    ZERO(0), 
    SINGLE(1), 
    DOUBLE(2);
    
    private final int size;
    
    private StackSize(final int size) {
        this.size = size;
    }
    
    public static StackSize of(final Class<?> type) {
        if (type == Void.TYPE) {
            return StackSize.ZERO;
        }
        if (type == Double.TYPE || type == Long.TYPE) {
            return StackSize.DOUBLE;
        }
        return StackSize.SINGLE;
    }
    
    public static StackSize of(final int size) {
        switch (size) {
            case 0: {
                return StackSize.ZERO;
            }
            case 1: {
                return StackSize.SINGLE;
            }
            case 2: {
                return StackSize.DOUBLE;
            }
            default: {
                throw new IllegalArgumentException("Unexpected stack size value: " + size);
            }
        }
    }
    
    public static int of(final TypeDefinition... typeDefinition) {
        return of(Arrays.asList(typeDefinition));
    }
    
    public static int of(final Collection<? extends TypeDefinition> typeDefinitions) {
        int size = 0;
        for (final TypeDefinition typeDefinition : typeDefinitions) {
            size += typeDefinition.getStackSize().getSize();
        }
        return size;
    }
    
    public int getSize() {
        return this.size;
    }
    
    public StackManipulation.Size toIncreasingSize() {
        return new StackManipulation.Size(this.getSize(), this.getSize());
    }
    
    public StackManipulation.Size toDecreasingSize() {
        return new StackManipulation.Size(-1 * this.getSize(), 0);
    }
    
    public StackSize maximum(final StackSize stackSize) {
        switch (this) {
            case ZERO: {
                return stackSize;
            }
            case SINGLE: {
                switch (stackSize) {
                    case DOUBLE: {
                        return stackSize;
                    }
                    case SINGLE:
                    case ZERO: {
                        return this;
                    }
                    default: {
                        throw new AssertionError();
                    }
                }
                break;
            }
            case DOUBLE: {
                return this;
            }
            default: {
                throw new AssertionError();
            }
        }
    }
}
