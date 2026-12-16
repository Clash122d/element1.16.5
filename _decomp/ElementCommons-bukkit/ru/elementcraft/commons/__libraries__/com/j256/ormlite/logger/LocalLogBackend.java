// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger;

import java.util.concurrent.atomic.AtomicReference;
import java.util.Date;
import java.text.DateFormat;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.FileNotFoundException;
import java.io.File;
import java.util.Iterator;
import java.util.Locale;
import java.util.List;
import java.io.PrintStream;
import java.text.SimpleDateFormat;

public class LocalLogBackend implements LogBackend
{
    public static final String LOCAL_LOG_LEVEL_PROPERTY = "com.j256.simplelogging.level";
    public static final String LOCAL_LOG_FILE_PROPERTY = "com.j256.simplelogging.file";
    public static final String LOCAL_LOG_PROPERTIES_FILE = "/ormliteLocalLog.properties";
    private static final Level DEFAULT_LEVEL;
    private static final SimpleDateFormat DATE_FORMAT;
    private static PrintStream printStream;
    private static final List<PatternLevel> classLevels;
    private final String className;
    private final Level level;
    
    public LocalLogBackend(final String className) {
        this.className = LoggerFactory.getSimpleClassName(className);
        Level level = null;
        if (LocalLogBackend.classLevels != null) {
            for (final PatternLevel patternLevel : LocalLogBackend.classLevels) {
                if (patternLevel.pattern.matcher(className).matches() && (level == null || patternLevel.level.ordinal() < level.ordinal())) {
                    level = patternLevel.level;
                }
            }
        }
        if (level == null) {
            final String levelName = System.getProperty("com.j256.simplelogging.level");
            if (levelName == null) {
                level = LocalLogBackend.DEFAULT_LEVEL;
            }
            else {
                Level matchedLevel;
                try {
                    matchedLevel = Level.valueOf(levelName.toUpperCase());
                }
                catch (final IllegalArgumentException e1) {
                    try {
                        matchedLevel = Level.valueOf(levelName.toUpperCase(Locale.ENGLISH));
                    }
                    catch (final IllegalArgumentException e2) {
                        throw new IllegalArgumentException("Level '" + levelName + "' was not found", e2);
                    }
                }
                level = matchedLevel;
            }
        }
        this.level = level;
    }
    
    public static void openLogFile(final String logPath) {
        if (logPath == null) {
            LocalLogBackend.printStream = System.out;
        }
        else {
            try {
                LocalLogBackend.printStream = new PrintStream(new File(logPath));
            }
            catch (final FileNotFoundException e) {
                throw new IllegalArgumentException("Log file " + logPath + " was not found", e);
            }
        }
    }
    
    @Override
    public boolean isLevelEnabled(final Level level) {
        return this.level.isEnabled(level);
    }
    
    @Override
    public void log(final Level level, final String msg) {
        this.printMessage(level, msg, null);
    }
    
    @Override
    public void log(final Level level, final String msg, final Throwable throwable) {
        this.printMessage(level, msg, throwable);
    }
    
    void flush() {
        LocalLogBackend.printStream.flush();
    }
    
    static List<PatternLevel> readLevelResourceFile(final InputStream stream) {
        List<PatternLevel> levels = null;
        if (stream != null) {
            try {
                levels = configureClassLevels(stream);
            }
            catch (final IOException e) {
                System.err.println("IO exception reading the log properties file '/ormliteLocalLog.properties': " + e);
            }
            finally {
                if (stream != null) {
                    try {
                        stream.close();
                    }
                    catch (final IOException ex) {}
                }
            }
        }
        return levels;
    }
    
    private static List<PatternLevel> configureClassLevels(final InputStream stream) throws IOException {
        final BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        final List<PatternLevel> list = new ArrayList<PatternLevel>();
        while (true) {
            final String line = reader.readLine();
            if (line == null) {
                break;
            }
            if (line.length() == 0) {
                continue;
            }
            if (line.charAt(0) == '#') {
                continue;
            }
            final String[] parts = line.split("=");
            if (parts.length != 2) {
                System.err.println("Line is not in the format of 'pattern = level': " + line);
            }
            else {
                final Pattern pattern = Pattern.compile(parts[0].trim());
                Level level;
                try {
                    level = Level.valueOf(parts[1].trim());
                }
                catch (final IllegalArgumentException e) {
                    System.err.println("Level '" + parts[1] + "' was not found");
                    continue;
                }
                list.add(new PatternLevel(pattern, level));
            }
        }
        return list;
    }
    
    private void printMessage(final Level level, final String message, final Throwable throwable) {
        if (!this.isLevelEnabled(level)) {
            return;
        }
        final StringBuilder sb = new StringBuilder(128);
        final DateFormat dateFormat = (DateFormat)LocalLogBackend.DATE_FORMAT.clone();
        sb.append(dateFormat.format(new Date()));
        sb.append(" [").append(level.name()).append("] ");
        sb.append(this.className).append(' ');
        sb.append(message);
        LocalLogBackend.printStream.println(sb.toString());
        if (throwable != null) {
            throwable.printStackTrace(LocalLogBackend.printStream);
        }
    }
    
    static {
        DEFAULT_LEVEL = Level.DEBUG;
        DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss,SSS");
        final InputStream stream = LocalLogBackend.class.getResourceAsStream("/ormliteLocalLog.properties");
        final List<PatternLevel> levels = classLevels = readLevelResourceFile(stream);
        final String logPath = System.getProperty("com.j256.simplelogging.file");
        openLogFile(logPath);
    }
    
    public static class LocalLogBackendFactory implements LogBackendFactory
    {
        private final AtomicReference<String> queuedWarning;
        
        public LocalLogBackendFactory() {
            this.queuedWarning = new AtomicReference<String>();
        }
        
        public LocalLogBackendFactory(final String queuedWarning) {
            (this.queuedWarning = new AtomicReference<String>()).set(queuedWarning);
        }
        
        @Override
        public LogBackend createLogBackend(final String classLabel) {
            final LocalLogBackend backend = new LocalLogBackend(classLabel);
            final String queuedWarning = this.queuedWarning.getAndSet(null);
            if (queuedWarning != null) {
                backend.log(Level.WARNING, queuedWarning);
            }
            return backend;
        }
    }
    
    private static class PatternLevel
    {
        Pattern pattern;
        Level level;
        
        public PatternLevel(final Pattern pattern, final Level level) {
            this.pattern = pattern;
            this.level = level;
        }
    }
}
