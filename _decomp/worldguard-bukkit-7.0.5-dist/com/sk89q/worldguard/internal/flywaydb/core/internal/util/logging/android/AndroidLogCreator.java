// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.android;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.Log;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.LogCreator;

public class AndroidLogCreator implements LogCreator
{
    @Override
    public Log createLogger(final Class<?> clazz) {
        return new AndroidLog();
    }
}
