// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventLocator;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEvent;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventHandler;

public class ContextProvidingValidationEventHandler implements ValidationEventHandler
{
    private int lineNumber;
    private int columnNumber;
    private String message;
    
    @Override
    public boolean handleEvent(final ValidationEvent validationEvent) {
        final ValidationEventLocator locator = validationEvent.getLocator();
        this.lineNumber = locator.getLineNumber();
        this.columnNumber = locator.getColumnNumber();
        this.message = validationEvent.getMessage();
        return false;
    }
    
    public int getLineNumber() {
        return this.lineNumber;
    }
    
    public int getColumnNumber() {
        return this.columnNumber;
    }
    
    public String getMessage() {
        return this.message;
    }
}
