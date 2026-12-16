// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http.content;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ContentType
{
    private static final String ASCII_ENCODING = "US-ASCII";
    private static final String MULTIPART_FORM_DATA_HEADER = "multipart/form-data";
    private static final String CONTENT_REGEX = "[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)";
    private static final Pattern MIME_PATTERN;
    private static final String CHARSET_REGEX = "[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?";
    private static final Pattern CHARSET_PATTERN;
    private static final String BOUNDARY_REGEX = "[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?";
    private static final Pattern BOUNDARY_PATTERN;
    private final String contentTypeHeader;
    private final String contentType;
    private final String encoding;
    private final String boundary;
    
    public ContentType(final String contentTypeHeader) {
        this.contentTypeHeader = contentTypeHeader;
        if (contentTypeHeader != null) {
            this.contentType = this.getDetailFromContentHeader(contentTypeHeader, ContentType.MIME_PATTERN, "", 1);
            this.encoding = this.getDetailFromContentHeader(contentTypeHeader, ContentType.CHARSET_PATTERN, null, 2);
        }
        else {
            this.contentType = "";
            this.encoding = "UTF-8";
        }
        if ("multipart/form-data".equalsIgnoreCase(this.contentType)) {
            this.boundary = this.getDetailFromContentHeader(contentTypeHeader, ContentType.BOUNDARY_PATTERN, null, 2);
        }
        else {
            this.boundary = null;
        }
    }
    
    private String getDetailFromContentHeader(final String contentTypeHeader, final Pattern pattern, final String defaultValue, final int group) {
        final Matcher matcher = pattern.matcher(contentTypeHeader);
        return matcher.find() ? matcher.group(group) : defaultValue;
    }
    
    public String getContentTypeHeader() {
        return this.contentTypeHeader;
    }
    
    public String getContentType() {
        return this.contentType;
    }
    
    public String getEncoding() {
        return (this.encoding == null) ? "US-ASCII" : this.encoding;
    }
    
    public String getBoundary() {
        return this.boundary;
    }
    
    public boolean isMultipart() {
        return "multipart/form-data".equalsIgnoreCase(this.contentType);
    }
    
    public ContentType tryUTF8() {
        if (this.encoding == null) {
            return new ContentType(this.contentTypeHeader + "; charset=UTF-8");
        }
        return this;
    }
    
    static {
        MIME_PATTERN = Pattern.compile("[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)", 2);
        CHARSET_PATTERN = Pattern.compile("[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);
        BOUNDARY_PATTERN = Pattern.compile("[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);
    }
}
