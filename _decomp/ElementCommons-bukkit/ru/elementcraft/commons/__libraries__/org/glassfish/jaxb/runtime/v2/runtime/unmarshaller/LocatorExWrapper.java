// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.helpers.ValidationEventLocatorImpl;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventLocator;
import org.xml.sax.Locator;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.runtime.unmarshaller.LocatorEx;

class LocatorExWrapper implements LocatorEx
{
    private final Locator locator;
    
    public LocatorExWrapper(final Locator locator) {
        this.locator = locator;
    }
    
    @Override
    public ValidationEventLocator getLocation() {
        return new ValidationEventLocatorImpl(this.locator);
    }
    
    @Override
    public String getPublicId() {
        return this.locator.getPublicId();
    }
    
    @Override
    public String getSystemId() {
        return this.locator.getSystemId();
    }
    
    @Override
    public int getLineNumber() {
        return this.locator.getLineNumber();
    }
    
    @Override
    public int getColumnNumber() {
        return this.locator.getColumnNumber();
    }
}
