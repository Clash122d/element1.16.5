// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.graph.parsing", description = "Logging related to Hibernate's `GraphParser` for parsing entity-graphs from String representations")
public interface GraphParserLogging
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.graph.parsing";
    public static final Logger PARSING_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.graph.parsing");
}
