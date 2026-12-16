// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.report;

import com.google.common.base.Preconditions;

public class StackTraceReport implements Report
{
    private final StackTraceElement[] stackTrace;
    
    public StackTraceReport(final StackTraceElement[] stackTrace) {
        Preconditions.checkNotNull((Object)stackTrace, (Object)"stackTrace");
        this.stackTrace = stackTrace;
    }
    
    @Override
    public String getTitle() {
        return "Stack Trace";
    }
    
    @Override
    public String toString() {
        if (this.stackTrace.length > 0) {
            final StringBuilder builder = new StringBuilder();
            boolean first = true;
            for (final StackTraceElement element : this.stackTrace) {
                if (first) {
                    first = false;
                }
                else {
                    builder.append("\n");
                }
                builder.append(element.getClassName()).append(".").append(element.getMethodName()).append("() (").append(element.getFileName()).append(":").append(element.getLineNumber()).append(")");
            }
            return builder.toString();
        }
        return "No stack trace available.";
    }
}
