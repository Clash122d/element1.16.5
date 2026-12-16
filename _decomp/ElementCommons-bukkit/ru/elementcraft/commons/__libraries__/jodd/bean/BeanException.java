// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.bean;

import ru.elementcraft.commons.__libraries__.jodd.exception.UncheckedException;

public class BeanException extends UncheckedException
{
    public BeanException(final String message) {
        super(message);
    }
    
    public BeanException(final String message, final Throwable t) {
        super(message, t);
    }
}
