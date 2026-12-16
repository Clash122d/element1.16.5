// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBException;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBContext;
import java.util.Map;

public class JAXBContextFactory implements ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBContextFactory
{
    @Override
    public JAXBContext createContext(final Class<?>[] classesToBeBound, final Map<String, ?> properties) throws JAXBException {
        return ContextFactory.createContext(classesToBeBound, (Map<String, Object>)properties);
    }
    
    @Override
    public JAXBContext createContext(final String contextPath, final ClassLoader classLoader, final Map<String, ?> properties) throws JAXBException {
        return ContextFactory.createContext(contextPath, classLoader, (Map<String, Object>)properties);
    }
}
