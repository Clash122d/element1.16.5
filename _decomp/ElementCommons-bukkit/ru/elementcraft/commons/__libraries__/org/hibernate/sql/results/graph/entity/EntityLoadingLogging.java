// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.loading.embeddable", description = "Logging related to entity loading")
public interface EntityLoadingLogging
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.loading.entity";
    public static final Logger ENTITY_LOADING_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.loading.entity");
}
