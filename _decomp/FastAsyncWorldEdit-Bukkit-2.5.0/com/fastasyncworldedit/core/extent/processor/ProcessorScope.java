// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.processor;

public enum ProcessorScope
{
    ADDING_BLOCKS(0), 
    CHANGING_BLOCKS(1), 
    REMOVING_BLOCKS(2), 
    CUSTOM(3), 
    READING_SET_BLOCKS(4);
    
    private final int value;
    
    private ProcessorScope(final int value) {
        this.value = value;
    }
    
    public int intValue() {
        return this.value;
    }
    
    public static ProcessorScope valueOf(final int value) {
        switch (value) {
            case 0: {
                return ProcessorScope.ADDING_BLOCKS;
            }
            case 1: {
                return ProcessorScope.CHANGING_BLOCKS;
            }
            case 2: {
                return ProcessorScope.REMOVING_BLOCKS;
            }
            case 4: {
                return ProcessorScope.READING_SET_BLOCKS;
            }
            default: {
                return ProcessorScope.CUSTOM;
            }
        }
    }
}
