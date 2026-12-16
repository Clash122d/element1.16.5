// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.factory;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.idgen.factory", description = "Logging related to creation of IdentifierGenerator instances")
public interface IdGenFactoryLogging
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.idgen.factory";
    public static final Logger ID_GEN_FAC_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.idgen.factory");
}
