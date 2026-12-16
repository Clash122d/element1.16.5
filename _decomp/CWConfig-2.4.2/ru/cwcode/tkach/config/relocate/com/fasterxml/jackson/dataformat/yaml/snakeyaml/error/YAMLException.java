// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.dataformat.yaml.snakeyaml.error;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.dataformat.yaml.JacksonYAMLParseException;

@Deprecated
public class YAMLException extends JacksonYAMLParseException
{
    private static final long serialVersionUID = 1L;
    
    public YAMLException(final JsonParser p, final ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.error.YAMLException src) {
        super(p, src.getMessage(), src);
    }
    
    public static YAMLException from(final JsonParser p, final ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.error.YAMLException src) {
        return new YAMLException(p, src);
    }
}
