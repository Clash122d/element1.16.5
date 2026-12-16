// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.util;

@FunctionalInterface
public interface Result
{
    public static final Result GENERIC_SUCCESS = () -> true;
    public static final Result GENERIC_FAILURE = () -> false;
    
    boolean wasSuccessful();
}
