// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.format.jakartajson;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.FormatMapper;

public final class JakartaJsonIntegration
{
    private static final boolean JAKARTA_JSON_AVAILABLE;
    private static final JsonBJsonFormatMapper JSON_FORMAT_MAPPER;
    
    private JakartaJsonIntegration() {
    }
    
    private static boolean ableToLoadJakartaJsonB() {
        try {
            JakartaJsonIntegration.class.getClassLoader().loadClass("jakarta.json.bind.JsonbBuilder");
            return true;
        }
        catch (final ClassNotFoundException | LinkageError e) {
            return false;
        }
    }
    
    public static FormatMapper getJakartaJsonBFormatMapperOrNull() {
        return JakartaJsonIntegration.JSON_FORMAT_MAPPER;
    }
    
    static {
        JAKARTA_JSON_AVAILABLE = ableToLoadJakartaJsonB();
        JSON_FORMAT_MAPPER = (JakartaJsonIntegration.JAKARTA_JSON_AVAILABLE ? new JsonBJsonFormatMapper() : null);
    }
}
