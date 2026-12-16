// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "MutationQueryLogging.MUTATION_QUERY_LOGGER_NAME", description = "Logging for multi-table mutation queries")
@Internal
public interface MutationQueryLogging
{
    public static final String MUTATION_QUERY_LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.query.mutation";
    public static final Logger MUTATION_QUERY_LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.query.mutation");
}
