// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.net;

import java.util.Enumeration;
import java.io.InputStream;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.jodd.io.IOUtil;
import java.io.IOException;
import java.util.Properties;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.jodd.util.StringPool;
import ru.elementcraft.commons.__libraries__.jodd.util.Wildcard;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jodd.util.StringUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public class MimeTypes
{
    public static final String MIME_APPLICATION_ATOM_XML = "application/atom+xml";
    public static final String MIME_APPLICATION_JAVASCRIPT = "application/javascript";
    public static final String MIME_APPLICATION_JSON = "application/json";
    public static final String MIME_APPLICATION_OCTET_STREAM = "application/octet-stream";
    public static final String MIME_APPLICATION_XML = "application/xml";
    public static final String MIME_TEXT_CSS = "text/css";
    public static final String MIME_TEXT_PLAIN = "text/plain";
    public static final String MIME_TEXT_HTML = "text/html";
    private static final LinkedHashMap<String, String> MIME_TYPE_MAP;
    
    public static void registerMimeType(final String ext, final String mimeType) {
        MimeTypes.MIME_TYPE_MAP.put(ext, mimeType);
    }
    
    public static String getMimeType(final String ext) {
        String mimeType = lookupMimeType(ext);
        if (mimeType == null) {
            mimeType = "application/octet-stream";
        }
        return mimeType;
    }
    
    public static String lookupMimeType(final String ext) {
        return MimeTypes.MIME_TYPE_MAP.get(ext.toLowerCase());
    }
    
    public static String[] findExtensionsByMimeTypes(String mimeType, final boolean useWildcard) {
        final ArrayList<String> extensions = new ArrayList<String>();
        mimeType = mimeType.toLowerCase();
        final String[] mimeTypes = StringUtil.splitc(mimeType, ", ");
        for (final Map.Entry<String, String> entry : MimeTypes.MIME_TYPE_MAP.entrySet()) {
            final String entryExtension = entry.getKey();
            final String entryMimeType = entry.getValue().toLowerCase();
            final int matchResult = useWildcard ? Wildcard.matchOne(entryMimeType, mimeTypes) : StringUtil.equalsOne(entryMimeType, mimeTypes);
            if (matchResult != -1) {
                extensions.add(entryExtension);
            }
        }
        if (extensions.isEmpty()) {
            return StringPool.EMPTY_ARRAY;
        }
        return extensions.toArray(new String[0]);
    }
    
    public static boolean isRegisteredExtension(final String extension) {
        return MimeTypes.MIME_TYPE_MAP.containsKey(extension);
    }
    
    static {
        final Properties mimes = new Properties();
        final InputStream is = MimeTypes.class.getResourceAsStream(MimeTypes.class.getSimpleName() + ".properties");
        if (is == null) {
            throw new IllegalStateException("Mime types file missing");
        }
        try {
            mimes.load(is);
        }
        catch (final IOException ioex) {
            throw new IllegalStateException("Can't load properties", ioex);
        }
        finally {
            IOUtil.close(is);
        }
        MIME_TYPE_MAP = new LinkedHashMap<String, String>(mimes.size() * 2);
        final Enumeration keys = mimes.propertyNames();
        while (keys.hasMoreElements()) {
            String mimeType = keys.nextElement();
            final String extensions = mimes.getProperty(mimeType);
            if (mimeType.startsWith("/")) {
                mimeType = "application" + mimeType;
            }
            else if (mimeType.startsWith("a/")) {
                mimeType = "audio" + mimeType.substring(1);
            }
            else if (mimeType.startsWith("i/")) {
                mimeType = "image" + mimeType.substring(1);
            }
            else if (mimeType.startsWith("t/")) {
                mimeType = "text" + mimeType.substring(1);
            }
            else if (mimeType.startsWith("v/")) {
                mimeType = "video" + mimeType.substring(1);
            }
            final String[] splitc;
            final String[] allExtensions = splitc = StringUtil.splitc(extensions, ' ');
            for (final String extension : splitc) {
                if (MimeTypes.MIME_TYPE_MAP.put(extension, mimeType) != null) {
                    throw new IllegalArgumentException("Duplicated extension: " + extension);
                }
            }
        }
    }
}
