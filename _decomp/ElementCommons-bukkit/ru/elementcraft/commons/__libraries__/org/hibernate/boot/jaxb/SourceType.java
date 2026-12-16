// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb;

public enum SourceType
{
    RESOURCE("resource"), 
    FILE("file"), 
    INPUT_STREAM("input stream"), 
    URL("URL"), 
    STRING("string"), 
    DOM("xml"), 
    JAR("jar"), 
    ANNOTATION("annotation"), 
    OTHER("other");
    
    private final String legacyTypeText;
    
    private SourceType(final String legacyTypeText) {
        this.legacyTypeText = legacyTypeText;
    }
    
    public String getLegacyTypeText() {
        return this.legacyTypeText;
    }
}
