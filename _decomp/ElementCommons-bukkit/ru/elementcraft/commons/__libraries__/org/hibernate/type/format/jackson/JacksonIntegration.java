// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.format.jackson;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.FormatMapper;

public final class JacksonIntegration
{
    private static final boolean JACKSON_XML_AVAILABLE;
    private static final boolean JACKSON_JSON_AVAILABLE;
    private static final JacksonXmlFormatMapper XML_FORMAT_MAPPER;
    private static final JacksonJsonFormatMapper JSON_FORMAT_MAPPER;
    
    private JacksonIntegration() {
    }
    
    private static boolean ableToLoadJacksonJSONMapper() {
        return canLoad("ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper");
    }
    
    private static boolean ableToLoadJacksonXMLMapper() {
        return canLoad("com.fasterxml.jackson.dataformat.xml.XmlMapper");
    }
    
    public static FormatMapper getXMLJacksonFormatMapperOrNull() {
        return JacksonIntegration.XML_FORMAT_MAPPER;
    }
    
    public static FormatMapper getJsonJacksonFormatMapperOrNull() {
        return JacksonIntegration.JSON_FORMAT_MAPPER;
    }
    
    private static boolean canLoad(final String name) {
        try {
            JacksonIntegration.class.getClassLoader().loadClass(name);
            return true;
        }
        catch (final ClassNotFoundException | LinkageError e) {
            return false;
        }
    }
    
    static {
        JACKSON_XML_AVAILABLE = ableToLoadJacksonXMLMapper();
        JACKSON_JSON_AVAILABLE = ableToLoadJacksonJSONMapper();
        XML_FORMAT_MAPPER = (JacksonIntegration.JACKSON_XML_AVAILABLE ? new JacksonXmlFormatMapper() : null);
        JSON_FORMAT_MAPPER = (JacksonIntegration.JACKSON_JSON_AVAILABLE ? new JacksonJsonFormatMapper() : null);
    }
}
