// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.mutation", description = "Logging related to entity and collection mutations stemming from persistence-context events")
public final class ModelMutationLogging
{
    public static final String NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.mutation";
    public static final Logger MODEL_MUTATION_LOGGER;
    
    static {
        MODEL_MUTATION_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.jdbc.mutation");
    }
}
