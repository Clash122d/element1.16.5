// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.org.slf4j.helpers;

import me.jet315.antiafkpro.libs.org.slf4j.Logger;
import me.jet315.antiafkpro.libs.org.slf4j.ILoggerFactory;

public class NOPLoggerFactory implements ILoggerFactory
{
    @Override
    public Logger getLogger(final String s) {
        return NOPLogger.NOP_LOGGER;
    }
}
