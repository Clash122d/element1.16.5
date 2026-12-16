// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.model.mapping.creation", description = "Logging related to building of Hibernate's runtime metamodel descriptors of the domain model")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 90005701, max = 90005800)
public interface MappingModelCreationLogging extends BasicLogger
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.model.mapping.creation";
    public static final Logger MAPPING_MODEL_CREATION_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.model.mapping.creation");
    public static final MappingModelCreationLogging MAPPING_MODEL_CREATION_MESSAGE_LOGGER = Logger.getMessageLogger(MappingModelCreationLogging.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.model.mapping.creation");
}
