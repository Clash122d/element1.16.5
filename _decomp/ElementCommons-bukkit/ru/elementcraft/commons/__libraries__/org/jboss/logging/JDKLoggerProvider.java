// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.util.Map;

public final class JDKLoggerProvider extends AbstractMdcLoggerProvider implements LoggerProvider
{
    @Override
    public Logger getLogger(final String name) {
        return new JDKLogger(name);
    }
}
