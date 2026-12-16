// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.Marshaller;

public interface CycleRecoverable
{
    Object onCycleDetected(final Context p0);
    
    public interface Context
    {
        Marshaller getMarshaller();
    }
}
