// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.loader.multi", description = "Logging related to multi-key loading of entity and collection references")
public interface MultiKeyLoadLogging
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.loader.multi";
    public static final Logger MULTI_KEY_LOAD_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.loader.multi");
}
