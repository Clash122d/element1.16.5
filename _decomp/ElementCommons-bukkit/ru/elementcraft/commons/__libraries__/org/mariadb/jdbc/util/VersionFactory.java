// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util;

import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public final class VersionFactory
{
    private static volatile Version instance;
    
    public static Version getInstance() {
        if (VersionFactory.instance == null) {
            synchronized (VersionFactory.class) {
                if (VersionFactory.instance == null) {
                    String tmpVersion = "5.5.0";
                    try (final InputStream inputStream = Version.class.getClassLoader().getResourceAsStream("mariadb.properties")) {
                        if (inputStream == null) {
                            System.out.println("property file 'mariadb.properties' not found in the classpath");
                        }
                        else {
                            final Properties prop = new Properties();
                            prop.load(inputStream);
                            tmpVersion = prop.getProperty("version");
                        }
                    }
                    catch (final IOException e) {
                        e.printStackTrace();
                    }
                    VersionFactory.instance = new Version(tmpVersion);
                }
            }
        }
        return VersionFactory.instance;
    }
    
    static {
        VersionFactory.instance = null;
    }
}
