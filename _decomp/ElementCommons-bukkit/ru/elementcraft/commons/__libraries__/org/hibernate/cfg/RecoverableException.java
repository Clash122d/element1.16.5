// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.cfg;

import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;

@Deprecated
public class RecoverableException extends AnnotationException
{
    public RecoverableException(final String msg, final Throwable cause) {
        super(msg, cause);
    }
    
    public RecoverableException(final String msg) {
        super(msg);
    }
}
