// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.dataformat.yaml;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParseException;

public class JacksonYAMLParseException extends JsonParseException
{
    private static final long serialVersionUID = 1L;
    
    public JacksonYAMLParseException(final JsonParser p, final String msg, final Exception e) {
        super(p, msg, e);
    }
}
