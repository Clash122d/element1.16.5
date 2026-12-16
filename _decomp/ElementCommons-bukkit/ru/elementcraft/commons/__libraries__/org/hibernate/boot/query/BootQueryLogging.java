// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.query;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.boot.query", description = "Logging related to processing of named-queries")
public interface BootQueryLogging
{
    public static final String NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.boot.query";
    public static final Logger BOOT_QUERY_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.boot.query");
}
