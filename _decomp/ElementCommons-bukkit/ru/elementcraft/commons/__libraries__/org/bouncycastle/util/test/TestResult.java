// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.util.test;

public interface TestResult
{
    boolean isSuccessful();
    
    Throwable getException();
    
    String toString();
}
