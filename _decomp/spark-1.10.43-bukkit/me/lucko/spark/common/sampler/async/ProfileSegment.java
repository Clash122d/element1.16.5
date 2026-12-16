// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.async;

import java.nio.charset.StandardCharsets;
import me.lucko.spark.common.sampler.async.jfr.JfrReader;

public class ProfileSegment
{
    private final int nativeThreadId;
    private final String threadName;
    private final AsyncStackTraceElement[] stackTrace;
    private final long value;
    
    public ProfileSegment(final int nativeThreadId, final String threadName, final AsyncStackTraceElement[] stackTrace, final long value) {
        this.nativeThreadId = nativeThreadId;
        this.threadName = threadName;
        this.stackTrace = stackTrace;
        this.value = value;
    }
    
    public int getNativeThreadId() {
        return this.nativeThreadId;
    }
    
    public String getThreadName() {
        return this.threadName;
    }
    
    public AsyncStackTraceElement[] getStackTrace() {
        return this.stackTrace;
    }
    
    public long getValue() {
        return this.value;
    }
    
    public static ProfileSegment parseSegment(final JfrReader reader, final JfrReader.Event sample, final String threadName, final long value) {
        final JfrReader.StackTrace stackTrace = reader.stackTraces.get(sample.stackTraceId);
        final int len = stackTrace.methods.length;
        final AsyncStackTraceElement[] stack = new AsyncStackTraceElement[len];
        for (int i = 0; i < len; ++i) {
            stack[i] = parseStackFrame(reader, stackTrace.methods[i]);
        }
        return new ProfileSegment(sample.tid, threadName, stack, value);
    }
    
    private static AsyncStackTraceElement parseStackFrame(final JfrReader reader, final long methodId) {
        AsyncStackTraceElement result = reader.stackFrames.get(methodId);
        if (result != null) {
            return result;
        }
        final JfrReader.MethodRef methodRef = reader.methods.get(methodId);
        final JfrReader.ClassRef classRef = reader.classes.get(methodRef.cls);
        final byte[] className = reader.symbols.get(classRef.name);
        final byte[] methodName = reader.symbols.get(methodRef.name);
        if (className == null || className.length == 0) {
            result = new AsyncStackTraceElement("native", new String(methodName, StandardCharsets.UTF_8), null);
        }
        else {
            final byte[] methodDesc = reader.symbols.get(methodRef.sig);
            result = new AsyncStackTraceElement(new String(className, StandardCharsets.UTF_8).replace('/', '.'), new String(methodName, StandardCharsets.UTF_8), new String(methodDesc, StandardCharsets.UTF_8));
        }
        reader.stackFrames.put(methodId, result);
        return result;
    }
}
