// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart;

import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import java.nio.charset.Charset;

public class StringPart extends PartBase
{
    private static final Charset DEFAULT_CHARSET;
    private final String value;
    
    public StringPart(final String name, final String value) {
        this(name, value, null);
    }
    
    public StringPart(final String name, final String value, final String contentType) {
        this(name, value, contentType, null);
    }
    
    public StringPart(final String name, final String value, final String contentType, final Charset charset) {
        this(name, value, contentType, charset, null);
    }
    
    public StringPart(final String name, final String value, final String contentType, final Charset charset, final String contentId) {
        this(name, value, contentType, charset, contentId, null);
    }
    
    public StringPart(final String name, final String value, final String contentType, final Charset charset, final String contentId, final String transferEncoding) {
        super(name, contentType, charsetOrDefault(charset), contentId, transferEncoding);
        Assertions.assertNotNull(value, "value");
        if (value.indexOf(0) != -1) {
            throw new IllegalArgumentException("NULs may not be present in string parts");
        }
        this.value = value;
    }
    
    private static Charset charsetOrDefault(final Charset charset) {
        return MiscUtils.withDefault(charset, StringPart.DEFAULT_CHARSET);
    }
    
    public String getValue() {
        return this.value;
    }
    
    static {
        DEFAULT_CHARSET = StandardCharsets.UTF_8;
    }
}
