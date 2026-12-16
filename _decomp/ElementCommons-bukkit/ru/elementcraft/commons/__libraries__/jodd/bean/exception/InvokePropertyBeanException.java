// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.bean.exception;

import ru.elementcraft.commons.__libraries__.jodd.bean.BeanProperty;
import ru.elementcraft.commons.__libraries__.jodd.bean.BeanException;

public class InvokePropertyBeanException extends BeanException
{
    public InvokePropertyBeanException(final String message, final BeanProperty bp, final Throwable cause) {
        super(message + " Property: " + bp.toString(), cause);
    }
}
