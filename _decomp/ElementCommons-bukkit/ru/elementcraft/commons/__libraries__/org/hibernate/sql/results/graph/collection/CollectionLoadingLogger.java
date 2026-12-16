// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.LoadingLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.loading.collection", description = "Logging related to collection loading")
public interface CollectionLoadingLogger extends BasicLogger
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.loading.collection";
    public static final Logger COLL_LOAD_LOGGER = LoadingLogger.subLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.loading.collection");
}
