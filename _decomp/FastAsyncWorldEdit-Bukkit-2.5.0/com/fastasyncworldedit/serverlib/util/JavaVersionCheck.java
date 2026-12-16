// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.serverlib.util;

import java.util.regex.Matcher;
import java.util.logging.Level;
import java.util.regex.Pattern;
import java.util.logging.Logger;

public class JavaVersionCheck
{
    private static final Logger logger;
    
    private static int javaVersion() {
        final String javaVersion = System.getProperty("java.version");
        final Matcher matcher = Pattern.compile("(?:1\\.)?(\\d+)").matcher(javaVersion);
        if (!matcher.find()) {
            JavaVersionCheck.logger.log(Level.WARNING, "Failed to determine Java version; Could not parse: {}", javaVersion);
            return -1;
        }
        final String version = matcher.group(1);
        try {
            return Integer.parseInt(version);
        }
        catch (final NumberFormatException e) {
            JavaVersionCheck.logger.log(Level.WARNING, "Failed to determine Java version; Could not parse {} from {}" + version + javaVersion, e);
            return -1;
        }
    }
    
    public static void checkJavaSixteen() {
        if (javaVersion() < 16) {
            JavaVersionCheck.logger.log(Level.INFO, "************************************************************");
            JavaVersionCheck.logger.log(Level.INFO, "* WARNING - YOU ARE RUNNING AN OUTDATED VERSION OF JAVA.");
            JavaVersionCheck.logger.log(Level.INFO, "* MINECRAFT WILL STOP BEING COMPATIBLE WITH THIS VERSION OF");
            JavaVersionCheck.logger.log(Level.INFO, "* JAVA WHEN MINECRAFT 1.17 IS RELEASED.");
            JavaVersionCheck.logger.log(Level.INFO, "*");
            JavaVersionCheck.logger.log(Level.INFO, "* Please update the version of Java you use to run this server");
            JavaVersionCheck.logger.log(Level.INFO, "* to at least Java 16. Minecraft 1.17 requires a minimum Java version of 16.");
            JavaVersionCheck.logger.log(Level.INFO, "*");
            JavaVersionCheck.logger.log(Level.INFO, "* Current Java version: " + System.getProperty("java.runtime.version"));
            JavaVersionCheck.logger.log(Level.INFO, "************************************************************");
        }
    }
    
    public static void checkJavaFifteen() {
        if (javaVersion() >= 15) {
            JavaVersionCheck.logger.log(Level.INFO, "************************************************************");
            JavaVersionCheck.logger.log(Level.INFO, "* Within Java 15 and the removal of the Nashorn scripting engine,");
            JavaVersionCheck.logger.log(Level.INFO, "* this plugin might not work as intended.");
            JavaVersionCheck.logger.log(Level.INFO, "* Until a suitable workaround has been added, stick to Java 11");
            JavaVersionCheck.logger.log(Level.INFO, "* for long term support.");
            JavaVersionCheck.logger.log(Level.INFO, "*");
            JavaVersionCheck.logger.log(Level.INFO, "* Current Java version: " + System.getProperty("java.runtime.version"));
            JavaVersionCheck.logger.log(Level.INFO, "************************************************************");
        }
    }
    
    static {
        logger = Logger.getLogger(JavaVersionCheck.class.getName());
    }
}
