// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.CommandAcceptanceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ExceptionHandler;

public class ExceptionHandlerHaltImpl implements ExceptionHandler
{
    public static final ExceptionHandlerHaltImpl INSTANCE;
    
    @Override
    public void handleException(final CommandAcceptanceException exception) {
        throw new SchemaManagementException(String.format(Locale.ROOT, "Halting on error : %s", exception.getMessage()), exception);
    }
    
    static {
        INSTANCE = new ExceptionHandlerHaltImpl();
    }
}
