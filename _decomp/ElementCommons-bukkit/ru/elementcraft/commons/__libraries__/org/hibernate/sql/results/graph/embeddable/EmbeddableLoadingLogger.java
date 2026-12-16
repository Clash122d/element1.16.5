// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.LoadingLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.loading.embeddable", description = "Logging related to embeddable loading")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 90005301, max = 90005400)
public interface EmbeddableLoadingLogger extends BasicLogger
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.loading.embeddable";
    public static final Logger EMBEDDED_LOAD_LOGGER = LoadingLogger.subLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.results.loading.embeddable");
}
