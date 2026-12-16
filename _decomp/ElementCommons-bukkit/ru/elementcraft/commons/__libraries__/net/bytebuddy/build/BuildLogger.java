// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.build;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.io.PrintStream;

public interface BuildLogger
{
    boolean isDebugEnabled();
    
    void debug(final String p0);
    
    void debug(final String p0, final Throwable p1);
    
    boolean isInfoEnabled();
    
    void info(final String p0);
    
    void info(final String p0, final Throwable p1);
    
    boolean isWarnEnabled();
    
    void warn(final String p0);
    
    void warn(final String p0, final Throwable p1);
    
    boolean isErrorEnabled();
    
    void error(final String p0);
    
    void error(final String p0, final Throwable p1);
    
    public enum NoOp implements BuildLogger
    {
        INSTANCE;
        
        public boolean isDebugEnabled() {
            return false;
        }
        
        public void debug(final String message) {
        }
        
        public void debug(final String message, final Throwable throwable) {
        }
        
        public boolean isInfoEnabled() {
            return false;
        }
        
        public void info(final String message) {
        }
        
        public void info(final String message, final Throwable throwable) {
        }
        
        public boolean isWarnEnabled() {
            return false;
        }
        
        public void warn(final String message) {
        }
        
        public void warn(final String message, final Throwable throwable) {
        }
        
        public boolean isErrorEnabled() {
            return false;
        }
        
        public void error(final String message) {
        }
        
        public void error(final String message, final Throwable throwable) {
        }
    }
    
    public abstract static class Adapter implements BuildLogger
    {
        public boolean isDebugEnabled() {
            return false;
        }
        
        public void debug(final String message) {
        }
        
        public void debug(final String message, final Throwable throwable) {
        }
        
        public boolean isInfoEnabled() {
            return false;
        }
        
        public void info(final String message) {
        }
        
        public void info(final String message, final Throwable throwable) {
        }
        
        public boolean isWarnEnabled() {
            return false;
        }
        
        public void warn(final String message) {
        }
        
        public void warn(final String message, final Throwable throwable) {
        }
        
        public boolean isErrorEnabled() {
            return false;
        }
        
        public void error(final String message) {
        }
        
        public void error(final String message, final Throwable throwable) {
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class StreamWriting implements BuildLogger
    {
        private final PrintStream printStream;
        
        public StreamWriting(final PrintStream printStream) {
            this.printStream = printStream;
        }
        
        public static BuildLogger toSystemOut() {
            return new StreamWriting(System.out);
        }
        
        public static BuildLogger toSystemError() {
            return new StreamWriting(System.err);
        }
        
        public boolean isDebugEnabled() {
            return true;
        }
        
        public void debug(final String message) {
            this.printStream.print(message);
        }
        
        public void debug(final String message, final Throwable throwable) {
            synchronized (this.printStream) {
                this.printStream.print(message);
                throwable.printStackTrace(this.printStream);
            }
        }
        
        public boolean isInfoEnabled() {
            return true;
        }
        
        public void info(final String message) {
            this.printStream.print(message);
        }
        
        public void info(final String message, final Throwable throwable) {
            synchronized (this.printStream) {
                this.printStream.print(message);
                throwable.printStackTrace(this.printStream);
            }
        }
        
        public boolean isWarnEnabled() {
            return true;
        }
        
        public void warn(final String message) {
            this.printStream.print(message);
        }
        
        public void warn(final String message, final Throwable throwable) {
            synchronized (this.printStream) {
                this.printStream.print(message);
                throwable.printStackTrace(this.printStream);
            }
        }
        
        public boolean isErrorEnabled() {
            return true;
        }
        
        public void error(final String message) {
            this.printStream.print(message);
        }
        
        public void error(final String message, final Throwable throwable) {
            synchronized (this.printStream) {
                this.printStream.print(message);
                throwable.printStackTrace(this.printStream);
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.printStream.equals(((StreamWriting)o).printStream));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.printStream.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Compound implements BuildLogger
    {
        private final List<BuildLogger> buildLoggers;
        
        public Compound(final BuildLogger... buildLogger) {
            this(Arrays.asList(buildLogger));
        }
        
        public Compound(final List<? extends BuildLogger> buildLoggers) {
            this.buildLoggers = new ArrayList<BuildLogger>();
            for (final BuildLogger buildLogger : buildLoggers) {
                if (buildLogger instanceof Compound) {
                    this.buildLoggers.addAll(((Compound)buildLogger).buildLoggers);
                }
                else {
                    if (buildLogger instanceof NoOp) {
                        continue;
                    }
                    this.buildLoggers.add(buildLogger);
                }
            }
        }
        
        public boolean isDebugEnabled() {
            for (final BuildLogger buildLogger : this.buildLoggers) {
                if (buildLogger.isDebugEnabled()) {
                    return true;
                }
            }
            return false;
        }
        
        public void debug(final String message) {
            for (final BuildLogger buildLogger : this.buildLoggers) {
                if (buildLogger.isDebugEnabled()) {
                    buildLogger.debug(message);
                }
            }
        }
        
        public void debug(final String message, final Throwable throwable) {
            for (final BuildLogger buildLogger : this.buildLoggers) {
                if (buildLogger.isDebugEnabled()) {
                    buildLogger.debug(message, throwable);
                }
            }
        }
        
        public boolean isInfoEnabled() {
            for (final BuildLogger buildLogger : this.buildLoggers) {
                if (buildLogger.isInfoEnabled()) {
                    return true;
                }
            }
            return false;
        }
        
        public void info(final String message) {
            for (final BuildLogger buildLogger : this.buildLoggers) {
                if (buildLogger.isInfoEnabled()) {
                    buildLogger.info(message);
                }
            }
        }
        
        public void info(final String message, final Throwable throwable) {
            for (final BuildLogger buildLogger : this.buildLoggers) {
                if (buildLogger.isInfoEnabled()) {
                    buildLogger.info(message, throwable);
                }
            }
        }
        
        public boolean isWarnEnabled() {
            for (final BuildLogger buildLogger : this.buildLoggers) {
                if (buildLogger.isWarnEnabled()) {
                    return true;
                }
            }
            return false;
        }
        
        public void warn(final String message) {
            for (final BuildLogger buildLogger : this.buildLoggers) {
                if (buildLogger.isWarnEnabled()) {
                    buildLogger.warn(message);
                }
            }
        }
        
        public void warn(final String message, final Throwable throwable) {
            for (final BuildLogger buildLogger : this.buildLoggers) {
                if (buildLogger.isWarnEnabled()) {
                    buildLogger.warn(message, throwable);
                }
            }
        }
        
        public boolean isErrorEnabled() {
            for (final BuildLogger buildLogger : this.buildLoggers) {
                if (buildLogger.isErrorEnabled()) {
                    return true;
                }
            }
            return false;
        }
        
        public void error(final String message) {
            for (final BuildLogger buildLogger : this.buildLoggers) {
                if (buildLogger.isErrorEnabled()) {
                    buildLogger.error(message);
                }
            }
        }
        
        public void error(final String message, final Throwable throwable) {
            for (final BuildLogger buildLogger : this.buildLoggers) {
                if (buildLogger.isErrorEnabled()) {
                    buildLogger.error(message, throwable);
                }
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.buildLoggers.equals(((Compound)o).buildLoggers));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.buildLoggers.hashCode();
        }
    }
}
