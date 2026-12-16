// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class AssertionFailure extends RuntimeException
{
    private static final long serialVersionUID = 1L;
    private static final CoreMessageLogger LOG;
    
    public AssertionFailure(final String message) {
        super(message);
        AssertionFailure.LOG.failed(this);
    }
    
    public AssertionFailure(final String message, final Throwable cause) {
        super(message, cause);
        AssertionFailure.LOG.failed(cause);
    }
    
    static {
        LOG = CoreLogging.messageLogger(AssertionFailure.class);
    }
}
