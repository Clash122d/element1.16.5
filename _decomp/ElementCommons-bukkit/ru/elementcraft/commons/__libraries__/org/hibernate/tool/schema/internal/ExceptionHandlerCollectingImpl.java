// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.CommandAcceptanceException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ExceptionHandler;

public class ExceptionHandlerCollectingImpl implements ExceptionHandler
{
    private final List<CommandAcceptanceException> exceptions;
    
    public ExceptionHandlerCollectingImpl() {
        this.exceptions = new ArrayList<CommandAcceptanceException>();
    }
    
    @Override
    public void handleException(final CommandAcceptanceException exception) {
        this.exceptions.add(exception);
    }
    
    public List<CommandAcceptanceException> getExceptions() {
        return this.exceptions;
    }
}
