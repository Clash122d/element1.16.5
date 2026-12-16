// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.bean.exception;

import ru.elementcraft.commons.__libraries__.jodd.bean.BeanProperty;
import ru.elementcraft.commons.__libraries__.jodd.bean.BeanException;

public class InvalidPropertyBeanException extends BeanException
{
    public InvalidPropertyBeanException(final String message, final BeanProperty bp) {
        super(message + " Property: " + bp.toString());
    }
}
