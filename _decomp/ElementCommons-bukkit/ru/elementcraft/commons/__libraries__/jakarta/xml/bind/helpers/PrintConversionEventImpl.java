// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.xml.bind.helpers;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventLocator;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.PrintConversionEvent;

public class PrintConversionEventImpl extends ValidationEventImpl implements PrintConversionEvent
{
    public PrintConversionEventImpl(final int _severity, final String _message, final ValidationEventLocator _locator) {
        super(_severity, _message, _locator);
    }
    
    public PrintConversionEventImpl(final int _severity, final String _message, final ValidationEventLocator _locator, final Throwable _linkedException) {
        super(_severity, _message, _locator, _linkedException);
    }
}
