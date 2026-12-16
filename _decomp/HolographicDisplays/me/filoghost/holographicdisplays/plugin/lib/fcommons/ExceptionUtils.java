// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons;

import java.util.Arrays;
import java.util.List;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;

public class ExceptionUtils
{
    public static String getStackTraceOutput(final Throwable throwable) {
        final StringWriter stringWriter = new StringWriter();
        throwable.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
    
    public static List<String> getStackTraceOutputLines(final Throwable throwable) {
        final String stackTraceOutput = getStackTraceOutput(throwable);
        return Arrays.asList(stackTraceOutput.split("\\r?\\n", 0));
    }
}
