// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

public interface DefaultPooledObjectInfoMBean
{
    long getBorrowedCount();
    
    long getCreateTime();
    
    String getCreateTimeFormatted();
    
    long getLastBorrowTime();
    
    String getLastBorrowTimeFormatted();
    
    String getLastBorrowTrace();
    
    long getLastReturnTime();
    
    String getLastReturnTimeFormatted();
    
    String getPooledObjectToString();
    
    String getPooledObjectType();
}
