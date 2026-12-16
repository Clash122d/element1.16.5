// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.slf4j;

import org.apache.commons.logging.LogFactory;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.Log;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.LogCreator;

public class Slf4jLogCreator implements LogCreator
{
    @Override
    public Log createLogger(final Class<?> clazz) {
        return new Slf4jLog(LogFactory.getLog((Class)clazz));
    }
}
