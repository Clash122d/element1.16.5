// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression;

public interface ExpressionEnvironment
{
    int getBlockType(final double x, final double y, final double z);
    
    int getBlockData(final double x, final double y, final double z);
    
    int getBlockTypeAbs(final double x, final double y, final double z);
    
    int getBlockDataAbs(final double x, final double y, final double z);
    
    int getBlockTypeRel(final double x, final double y, final double z);
    
    int getBlockDataRel(final double x, final double y, final double z);
}
