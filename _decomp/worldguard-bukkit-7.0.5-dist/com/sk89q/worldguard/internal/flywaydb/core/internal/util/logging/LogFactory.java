// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.javautil.JavaUtilLogCreator;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.apachecommons.ApacheCommonsLogCreator;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.android.AndroidLogCreator;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.FeatureDetector;

public class LogFactory
{
    private static LogCreator logCreator;
    
    private LogFactory() {
    }
    
    public static void setLogCreator(final LogCreator logCreator) {
        LogFactory.logCreator = logCreator;
    }
    
    public static Log getLog(final Class<?> clazz) {
        if (LogFactory.logCreator == null) {
            final FeatureDetector featureDetector = new FeatureDetector(Thread.currentThread().getContextClassLoader());
            if (featureDetector.isAndroidAvailable()) {
                LogFactory.logCreator = new AndroidLogCreator();
            }
            else if (featureDetector.isApacheCommonsLoggingAvailable()) {
                LogFactory.logCreator = new ApacheCommonsLogCreator();
            }
            else {
                LogFactory.logCreator = new JavaUtilLogCreator();
            }
        }
        return LogFactory.logCreator.createLogger(clazz);
    }
}
