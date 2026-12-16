// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.async;

public interface NonBlockingInputFeeder
{
    boolean needMoreInput();
    
    void endOfInput();
}
