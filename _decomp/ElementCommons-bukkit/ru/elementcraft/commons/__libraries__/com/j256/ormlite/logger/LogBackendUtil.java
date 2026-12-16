// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger;

import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;

public class LogBackendUtil
{
    public static String throwableToString(final Throwable throwable) {
        final StringWriter writer = new StringWriter();
        throwable.printStackTrace(new PrintWriter(writer));
        return writer.toString();
    }
}
