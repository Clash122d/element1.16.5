// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.bean.exception;

import ru.elementcraft.commons.__libraries__.jodd.bean.BeanProperty;
import ru.elementcraft.commons.__libraries__.jodd.bean.BeanException;

public class PropertyNotFoundBeanException extends BeanException
{
    public PropertyNotFoundBeanException(final String message, final BeanProperty bp) {
        super(message + " Property: " + bp.toString());
    }
}
