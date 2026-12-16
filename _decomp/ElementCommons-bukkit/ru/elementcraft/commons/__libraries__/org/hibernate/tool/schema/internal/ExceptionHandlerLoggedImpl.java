// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.CommandAcceptanceException;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ExceptionHandler;

public class ExceptionHandlerLoggedImpl implements ExceptionHandler
{
    private static final Logger log;
    public static final ExceptionHandlerLoggedImpl INSTANCE;
    
    @Override
    public void handleException(final CommandAcceptanceException exception) {
        ExceptionHandlerLoggedImpl.log.warnf(exception, "GenerationTarget encountered exception accepting command : %s", exception.getMessage());
    }
    
    static {
        log = Logger.getLogger(ExceptionHandlerLoggedImpl.class);
        INSTANCE = new ExceptionHandlerLoggedImpl();
    }
}
