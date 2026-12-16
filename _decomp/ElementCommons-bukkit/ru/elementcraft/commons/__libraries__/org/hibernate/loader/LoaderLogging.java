// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.loader", description = "Logging related to loaders of domain model references (`org.hibernate.loader.ast.spi.Loader`); see also `org.hibernate.orm.results`")
public interface LoaderLogging
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.loader";
    public static final Logger LOADER_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.loader");
}
