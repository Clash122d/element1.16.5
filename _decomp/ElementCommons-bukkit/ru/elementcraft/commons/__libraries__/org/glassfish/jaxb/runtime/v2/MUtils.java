// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2;

import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBException;
import java.text.MessageFormat;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.ClassFactory;
import java.util.logging.Logger;

final class MUtils
{
    private static final Logger LOGGER;
    
    static void open(final Class[] classes) throws JAXBException {
        final Module coreModule = ClassFactory.class.getModule();
        final Module rtModule = JAXBContextFactory.class.getModule();
        if (rtModule == coreModule || !rtModule.isNamed()) {
            return;
        }
        for (final Class<?> cls : classes) {
            final Class<?> jaxbClass = cls.isArray() ? cls.getComponentType() : cls;
            final Module classModule = jaxbClass.getModule();
            if (classModule.isNamed()) {
                if (!"java.base".equals(classModule.getName())) {
                    final String packageName = jaxbClass.getPackageName();
                    if (!classModule.isOpen(packageName, rtModule)) {
                        throw new JAXBException(MessageFormat.format("Package {0} with class {1} defined in a module {2} must be open to at least {3} module.", packageName, jaxbClass.getName(), classModule.getName(), rtModule.getName()));
                    }
                    classModule.addOpens(packageName, coreModule);
                    if (MUtils.LOGGER.isLoggable(Level.FINE)) {
                        MUtils.LOGGER.log(Level.FINE, "Openning package {0} in {1} to {2}.", new String[] { packageName, classModule.getName(), coreModule.getName() });
                    }
                }
            }
        }
    }
    
    static {
        LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime");
    }
}
