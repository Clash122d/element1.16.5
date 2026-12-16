// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.interfaces;

import java.util.Objects;
import de.Keyle.MyPet.util.sentry.jvmti.Frame;
import java.util.Map;
import java.io.Serializable;

public class SentryStackTraceElement implements Serializable
{
    private final String module;
    private final String function;
    private final String fileName;
    private final int lineno;
    private final Integer colno;
    private final String absPath;
    private final String platform;
    private final Map<String, Object> locals;
    
    public SentryStackTraceElement(final String module, final String function, final String fileName, final int lineno, final Integer colno, final String absPath, final String platform) {
        this(module, function, fileName, lineno, colno, absPath, platform, null);
    }
    
    public SentryStackTraceElement(final String module, final String function, final String fileName, final int lineno, final Integer colno, final String absPath, final String platform, final Map<String, Object> locals) {
        this.module = module;
        this.function = function;
        this.fileName = fileName;
        this.lineno = lineno;
        this.colno = colno;
        this.absPath = absPath;
        this.platform = platform;
        this.locals = locals;
    }
    
    public String getModule() {
        return this.module;
    }
    
    public String getFunction() {
        return this.function;
    }
    
    public String getFileName() {
        return this.fileName;
    }
    
    public int getLineno() {
        return this.lineno;
    }
    
    public Integer getColno() {
        return this.colno;
    }
    
    public String getAbsPath() {
        return this.absPath;
    }
    
    public String getPlatform() {
        return this.platform;
    }
    
    public Map<String, Object> getLocals() {
        return this.locals;
    }
    
    public static SentryStackTraceElement[] fromStackTraceElements(final StackTraceElement[] stackTraceElements) {
        return fromStackTraceElements(stackTraceElements, null);
    }
    
    public static SentryStackTraceElement[] fromStackTraceElements(final StackTraceElement[] stackTraceElements, final Frame[] cachedFrames) {
        final SentryStackTraceElement[] sentryStackTraceElements = new SentryStackTraceElement[stackTraceElements.length];
        for (int i = 0, j = 0; i < stackTraceElements.length; ++i, ++j) {
            final StackTraceElement stackTraceElement = stackTraceElements[i];
            Map<String, Object> locals = null;
            if (cachedFrames != null) {
                while (j < cachedFrames.length && !stackTraceElement.getMethodName().equals(cachedFrames[j].getMethod().getName())) {
                    ++j;
                }
                if (j < cachedFrames.length) {
                    locals = cachedFrames[j].getLocals();
                }
            }
            sentryStackTraceElements[i] = fromStackTraceElement(stackTraceElement, locals);
        }
        return sentryStackTraceElements;
    }
    
    public static SentryStackTraceElement fromStackTraceElement(final StackTraceElement stackTraceElement) {
        return fromStackTraceElement(stackTraceElement, null);
    }
    
    private static SentryStackTraceElement fromStackTraceElement(final StackTraceElement stackTraceElement, final Map<String, Object> locals) {
        return new SentryStackTraceElement(stackTraceElement.getClassName(), stackTraceElement.getMethodName(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), null, null, null, locals);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SentryStackTraceElement that = (SentryStackTraceElement)o;
        return this.lineno == that.lineno && Objects.equals(this.module, that.module) && Objects.equals(this.function, that.function) && Objects.equals(this.fileName, that.fileName) && Objects.equals(this.colno, that.colno) && Objects.equals(this.absPath, that.absPath) && Objects.equals(this.platform, that.platform) && Objects.equals(this.locals, that.locals);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.module, this.function, this.fileName, this.lineno, this.colno, this.absPath, this.platform, this.locals);
    }
    
    @Override
    public String toString() {
        return "SentryStackTraceElement{module='" + this.module + '\'' + ", function='" + this.function + '\'' + ", fileName='" + this.fileName + '\'' + ", lineno=" + this.lineno + ", colno=" + this.colno + ", absPath='" + this.absPath + '\'' + ", platform='" + this.platform + '\'' + ", locals='" + this.locals + '\'' + '}';
    }
}
