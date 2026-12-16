// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Message;

interface ErrorHandler
{
    void handle(final Object source, final Errors errors);
    
    void handle(final Message message);
}
