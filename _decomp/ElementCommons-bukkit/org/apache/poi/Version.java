// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi;

public class Version
{
    private static final String VERSION_STRING = "5.0.0";
    private static final String RELEASE_DATE = "20210120";
    
    public static String getVersion() {
        return "5.0.0";
    }
    
    public static String getReleaseDate() {
        return "20210120";
    }
    
    public static String getProduct() {
        return "POI";
    }
    
    public static String getImplementationLanguage() {
        return "Java";
    }
    
    public static void main(final String[] args) {
        System.out.println("Apache " + getProduct() + " " + getVersion() + " (" + getReleaseDate() + ")");
    }
}
