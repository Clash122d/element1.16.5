// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.async;

public interface NonBlockingInputFeeder
{
    boolean needMoreInput();
    
    void endOfInput();
}
