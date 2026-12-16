// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.apachecommons;

import org.apache.commons.logging.LogFactory;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.Log;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.LogCreator;

public class ApacheCommonsLogCreator implements LogCreator
{
    @Override
    public Log createLogger(final Class<?> clazz) {
        return new ApacheCommonsLog(LogFactory.getLog((Class)clazz));
    }
}
