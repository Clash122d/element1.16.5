// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.util.logging.Level;

final class JDKLevel extends Level
{
    private static final long serialVersionUID = 1L;
    public static final JDKLevel FATAL;
    public static final JDKLevel ERROR;
    public static final JDKLevel WARN;
    public static final JDKLevel INFO;
    public static final JDKLevel DEBUG;
    public static final JDKLevel TRACE;
    
    protected JDKLevel(final String name, final int value) {
        super(name, value);
    }
    
    protected JDKLevel(final String name, final int value, final String resourceBundleName) {
        super(name, value, resourceBundleName);
    }
    
    static {
        FATAL = new JDKLevel("FATAL", 1100);
        ERROR = new JDKLevel("ERROR", 1000);
        WARN = new JDKLevel("WARN", 900);
        INFO = new JDKLevel("INFO", 800);
        DEBUG = new JDKLevel("DEBUG", 500);
        TRACE = new JDKLevel("TRACE", 400);
    }
}
