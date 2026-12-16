// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.util;

public class PlatformFeatureDetector
{
    private Boolean isRunningOnAndroid;
    
    public PlatformFeatureDetector() {
        this.isRunningOnAndroid = null;
    }
    
    public boolean isIntrospectionAvailable() {
        if (this.isRunningOnAndroid()) {
            return false;
        }
        try {
            Class.forName("java.beans.Introspector");
            return true;
        }
        catch (final ClassNotFoundException ex) {
            return false;
        }
    }
    
    public boolean isRunningOnAndroid() {
        if (this.isRunningOnAndroid == null) {
            final String name = System.getProperty("java.runtime.name");
            this.isRunningOnAndroid = (name != null && name.startsWith("Android Runtime"));
        }
        return this.isRunningOnAndroid;
    }
}
