// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util;

import java.util.WeakHashMap;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Objects;
import java.io.PrintStream;
import java.util.regex.Matcher;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.logging.Level;
import org.slf4j.LoggerFactory;
import java.util.function.Function;

public abstract class Loggers
{
    public static final String FALLBACK_PROPERTY = "ru.elementcraft.commons.__libraries__.reactor.logging.fallback";
    private static Function<String, ? extends Logger> LOGGER_FACTORY;
    
    public static void resetLoggerFactory() {
        try {
            useSl4jLoggers();
        }
        catch (final Throwable t) {
            if (isFallbackToJdk()) {
                useJdkLoggers();
            }
            else {
                useConsoleLoggers();
            }
        }
    }
    
    static boolean isFallbackToJdk() {
        return "JDK".equalsIgnoreCase(System.getProperty("ru.elementcraft.commons.__libraries__.reactor.logging.fallback"));
    }
    
    public static void useConsoleLoggers() {
        final String name = Loggers.class.getName();
        final Function<String, Logger> loggerFactory = (Function<String, Logger>)(Loggers.LOGGER_FACTORY = new ConsoleLoggerFactory(false));
        loggerFactory.apply(name).debug("Using Console logging");
    }
    
    public static void useVerboseConsoleLoggers() {
        final String name = Loggers.class.getName();
        final Function<String, Logger> loggerFactory = (Function<String, Logger>)(Loggers.LOGGER_FACTORY = new ConsoleLoggerFactory(true));
        loggerFactory.apply(name).debug("Using Verbose Console logging");
    }
    
    public static void useCustomLoggers(final Function<String, ? extends Logger> loggerFactory) {
        final String name = Loggers.class.getName();
        Loggers.LOGGER_FACTORY = loggerFactory;
        ((Logger)loggerFactory.apply(name)).debug("Using custom logging");
    }
    
    public static void useJdkLoggers() {
        final String name = Loggers.class.getName();
        final Function<String, Logger> loggerFactory = (Function<String, Logger>)(Loggers.LOGGER_FACTORY = new JdkLoggerFactory());
        loggerFactory.apply(name).debug("Using JDK logging framework");
    }
    
    public static void useSl4jLoggers() {
        final String name = Loggers.class.getName();
        final Function<String, Logger> loggerFactory = (Function<String, Logger>)(Loggers.LOGGER_FACTORY = new Slf4JLoggerFactory());
        loggerFactory.apply(name).debug("Using Slf4j logging framework");
    }
    
    public static Logger getLogger(final String name) {
        return (Logger)Loggers.LOGGER_FACTORY.apply(name);
    }
    
    public static Logger getLogger(final Class<?> cls) {
        return (Logger)Loggers.LOGGER_FACTORY.apply(cls.getName());
    }
    
    Loggers() {
    }
    
    static {
        resetLoggerFactory();
    }
    
    private static class Slf4JLoggerFactory implements Function<String, Logger>
    {
        @Override
        public Logger apply(final String name) {
            return new Slf4JLogger(LoggerFactory.getLogger(name));
        }
    }
    
    private static class Slf4JLogger implements Logger
    {
        private final org.slf4j.Logger logger;
        
        public Slf4JLogger(final org.slf4j.Logger logger) {
            this.logger = logger;
        }
        
        @Override
        public String getName() {
            return this.logger.getName();
        }
        
        @Override
        public boolean isTraceEnabled() {
            return this.logger.isTraceEnabled();
        }
        
        @Override
        public void trace(final String msg) {
            this.logger.trace(msg);
        }
        
        @Override
        public void trace(final String format, final Object... arguments) {
            this.logger.trace(format, arguments);
        }
        
        @Override
        public void trace(final String msg, final Throwable t) {
            this.logger.trace(msg, t);
        }
        
        @Override
        public boolean isDebugEnabled() {
            return this.logger.isDebugEnabled();
        }
        
        @Override
        public void debug(final String msg) {
            this.logger.debug(msg);
        }
        
        @Override
        public void debug(final String format, final Object... arguments) {
            this.logger.debug(format, arguments);
        }
        
        @Override
        public void debug(final String msg, final Throwable t) {
            this.logger.debug(msg, t);
        }
        
        @Override
        public boolean isInfoEnabled() {
            return this.logger.isInfoEnabled();
        }
        
        @Override
        public void info(final String msg) {
            this.logger.info(msg);
        }
        
        @Override
        public void info(final String format, final Object... arguments) {
            this.logger.info(format, arguments);
        }
        
        @Override
        public void info(final String msg, final Throwable t) {
            this.logger.info(msg, t);
        }
        
        @Override
        public boolean isWarnEnabled() {
            return this.logger.isWarnEnabled();
        }
        
        @Override
        public void warn(final String msg) {
            this.logger.warn(msg);
        }
        
        @Override
        public void warn(final String format, final Object... arguments) {
            this.logger.warn(format, arguments);
        }
        
        @Override
        public void warn(final String msg, final Throwable t) {
            this.logger.warn(msg, t);
        }
        
        @Override
        public boolean isErrorEnabled() {
            return this.logger.isErrorEnabled();
        }
        
        @Override
        public void error(final String msg) {
            this.logger.error(msg);
        }
        
        @Override
        public void error(final String format, final Object... arguments) {
            this.logger.error(format, arguments);
        }
        
        @Override
        public void error(final String msg, final Throwable t) {
            this.logger.error(msg, t);
        }
    }
    
    static final class JdkLogger implements Logger
    {
        private final java.util.logging.Logger logger;
        
        public JdkLogger(final java.util.logging.Logger logger) {
            this.logger = logger;
        }
        
        @Override
        public String getName() {
            return this.logger.getName();
        }
        
        @Override
        public boolean isTraceEnabled() {
            return this.logger.isLoggable(Level.FINEST);
        }
        
        @Override
        public void trace(final String msg) {
            this.logger.log(Level.FINEST, msg);
        }
        
        @Override
        public void trace(final String format, final Object... arguments) {
            this.logger.log(Level.FINEST, this.format(format, arguments));
        }
        
        @Override
        public void trace(final String msg, final Throwable t) {
            this.logger.log(Level.FINEST, msg, t);
        }
        
        @Override
        public boolean isDebugEnabled() {
            return this.logger.isLoggable(Level.FINE);
        }
        
        @Override
        public void debug(final String msg) {
            this.logger.log(Level.FINE, msg);
        }
        
        @Override
        public void debug(final String format, final Object... arguments) {
            this.logger.log(Level.FINE, this.format(format, arguments));
        }
        
        @Override
        public void debug(final String msg, final Throwable t) {
            this.logger.log(Level.FINE, msg, t);
        }
        
        @Override
        public boolean isInfoEnabled() {
            return this.logger.isLoggable(Level.INFO);
        }
        
        @Override
        public void info(final String msg) {
            this.logger.log(Level.INFO, msg);
        }
        
        @Override
        public void info(final String format, final Object... arguments) {
            this.logger.log(Level.INFO, this.format(format, arguments));
        }
        
        @Override
        public void info(final String msg, final Throwable t) {
            this.logger.log(Level.INFO, msg, t);
        }
        
        @Override
        public boolean isWarnEnabled() {
            return this.logger.isLoggable(Level.WARNING);
        }
        
        @Override
        public void warn(final String msg) {
            this.logger.log(Level.WARNING, msg);
        }
        
        @Override
        public void warn(final String format, final Object... arguments) {
            this.logger.log(Level.WARNING, this.format(format, arguments));
        }
        
        @Override
        public void warn(final String msg, final Throwable t) {
            this.logger.log(Level.WARNING, msg, t);
        }
        
        @Override
        public boolean isErrorEnabled() {
            return this.logger.isLoggable(Level.SEVERE);
        }
        
        @Override
        public void error(final String msg) {
            this.logger.log(Level.SEVERE, msg);
        }
        
        @Override
        public void error(final String format, final Object... arguments) {
            this.logger.log(Level.SEVERE, this.format(format, arguments));
        }
        
        @Override
        public void error(final String msg, final Throwable t) {
            this.logger.log(Level.SEVERE, msg, t);
        }
        
        @Nullable
        final String format(@Nullable final String from, @Nullable final Object... arguments) {
            if (from != null) {
                String computed = from;
                if (arguments != null && arguments.length != 0) {
                    for (final Object argument : arguments) {
                        computed = computed.replaceFirst("\\{\\}", Matcher.quoteReplacement(String.valueOf(argument)));
                    }
                }
                return computed;
            }
            return null;
        }
    }
    
    private static class JdkLoggerFactory implements Function<String, Logger>
    {
        @Override
        public Logger apply(final String name) {
            return new JdkLogger(java.util.logging.Logger.getLogger(name));
        }
    }
    
    static final class ConsoleLogger implements Logger
    {
        private final ConsoleLoggerKey identifier;
        private final PrintStream err;
        private final PrintStream log;
        
        ConsoleLogger(final ConsoleLoggerKey identifier, final PrintStream log, final PrintStream err) {
            this.identifier = identifier;
            this.log = log;
            this.err = err;
        }
        
        ConsoleLogger(final String name, final PrintStream log, final PrintStream err, final boolean verbose) {
            this(new ConsoleLoggerKey(name, verbose), log, err);
        }
        
        ConsoleLogger(final ConsoleLoggerKey identifier) {
            this(identifier, System.out, System.err);
        }
        
        @Override
        public String getName() {
            return this.identifier.name;
        }
        
        @Nullable
        final String format(@Nullable final String from, @Nullable final Object... arguments) {
            if (from != null) {
                String computed = from;
                if (arguments != null && arguments.length != 0) {
                    for (final Object argument : arguments) {
                        computed = computed.replaceFirst("\\{\\}", Matcher.quoteReplacement(String.valueOf(argument)));
                    }
                }
                return computed;
            }
            return null;
        }
        
        @Override
        public boolean isTraceEnabled() {
            return this.identifier.verbose;
        }
        
        @Override
        public synchronized void trace(final String msg) {
            if (!this.identifier.verbose) {
                return;
            }
            this.log.format("[TRACE] (%s) %s\n", Thread.currentThread().getName(), msg);
        }
        
        @Override
        public synchronized void trace(final String format, final Object... arguments) {
            if (!this.identifier.verbose) {
                return;
            }
            this.log.format("[TRACE] (%s) %s\n", Thread.currentThread().getName(), this.format(format, arguments));
        }
        
        @Override
        public synchronized void trace(final String msg, final Throwable t) {
            if (!this.identifier.verbose) {
                return;
            }
            this.log.format("[TRACE] (%s) %s - %s\n", Thread.currentThread().getName(), msg, t);
            t.printStackTrace(this.log);
        }
        
        @Override
        public boolean isDebugEnabled() {
            return this.identifier.verbose;
        }
        
        @Override
        public synchronized void debug(final String msg) {
            if (!this.identifier.verbose) {
                return;
            }
            this.log.format("[DEBUG] (%s) %s\n", Thread.currentThread().getName(), msg);
        }
        
        @Override
        public synchronized void debug(final String format, final Object... arguments) {
            if (!this.identifier.verbose) {
                return;
            }
            this.log.format("[DEBUG] (%s) %s\n", Thread.currentThread().getName(), this.format(format, arguments));
        }
        
        @Override
        public synchronized void debug(final String msg, final Throwable t) {
            if (!this.identifier.verbose) {
                return;
            }
            this.log.format("[DEBUG] (%s) %s - %s\n", Thread.currentThread().getName(), msg, t);
            t.printStackTrace(this.log);
        }
        
        @Override
        public boolean isInfoEnabled() {
            return true;
        }
        
        @Override
        public synchronized void info(final String msg) {
            this.log.format("[ INFO] (%s) %s\n", Thread.currentThread().getName(), msg);
        }
        
        @Override
        public synchronized void info(final String format, final Object... arguments) {
            this.log.format("[ INFO] (%s) %s\n", Thread.currentThread().getName(), this.format(format, arguments));
        }
        
        @Override
        public synchronized void info(final String msg, final Throwable t) {
            this.log.format("[ INFO] (%s) %s - %s\n", Thread.currentThread().getName(), msg, t);
            t.printStackTrace(this.log);
        }
        
        @Override
        public boolean isWarnEnabled() {
            return true;
        }
        
        @Override
        public synchronized void warn(final String msg) {
            this.err.format("[ WARN] (%s) %s\n", Thread.currentThread().getName(), msg);
        }
        
        @Override
        public synchronized void warn(final String format, final Object... arguments) {
            this.err.format("[ WARN] (%s) %s\n", Thread.currentThread().getName(), this.format(format, arguments));
        }
        
        @Override
        public synchronized void warn(final String msg, final Throwable t) {
            this.err.format("[ WARN] (%s) %s - %s\n", Thread.currentThread().getName(), msg, t);
            t.printStackTrace(this.err);
        }
        
        @Override
        public boolean isErrorEnabled() {
            return true;
        }
        
        @Override
        public synchronized void error(final String msg) {
            this.err.format("[ERROR] (%s) %s\n", Thread.currentThread().getName(), msg);
        }
        
        @Override
        public synchronized void error(final String format, final Object... arguments) {
            this.err.format("[ERROR] (%s) %s\n", Thread.currentThread().getName(), this.format(format, arguments));
        }
        
        @Override
        public synchronized void error(final String msg, final Throwable t) {
            this.err.format("[ERROR] (%s) %s - %s\n", Thread.currentThread().getName(), msg, t);
            t.printStackTrace(this.err);
        }
        
        @Override
        public String toString() {
            return "ConsoleLogger[name=" + this.getName() + ", verbose=" + this.identifier.verbose + "]";
        }
    }
    
    private static final class ConsoleLoggerKey
    {
        private final String name;
        private final boolean verbose;
        
        private ConsoleLoggerKey(final String name, final boolean verbose) {
            this.name = name;
            this.verbose = verbose;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final ConsoleLoggerKey key = (ConsoleLoggerKey)o;
            return this.verbose == key.verbose && Objects.equals(this.name, key.name);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.name, this.verbose);
        }
    }
    
    static final class ConsoleLoggerFactory implements Function<String, Logger>
    {
        private static final Map<ConsoleLoggerKey, WeakReference<Logger>> consoleLoggers;
        final boolean verbose;
        
        ConsoleLoggerFactory(final boolean verbose) {
            this.verbose = verbose;
        }
        
        @Override
        public Logger apply(final String name) {
            final ConsoleLoggerKey key = new ConsoleLoggerKey(name, this.verbose);
            synchronized (ConsoleLoggerFactory.consoleLoggers) {
                final WeakReference<Logger> ref = ConsoleLoggerFactory.consoleLoggers.get(key);
                Logger cached = (ref == null) ? null : ref.get();
                if (cached == null) {
                    cached = new ConsoleLogger(key);
                    ConsoleLoggerFactory.consoleLoggers.put(key, new WeakReference<Logger>(cached));
                }
                return cached;
            }
        }
        
        static {
            consoleLoggers = new WeakHashMap<ConsoleLoggerKey, WeakReference<Logger>>();
        }
    }
}
