// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.mapping.natural_id", description = "Logging related to handling of natural-id mappings")
public interface NaturalIdLogging
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.mapping.natural_id";
    public static final Logger NATURAL_ID_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.mapping.natural_id");
}
