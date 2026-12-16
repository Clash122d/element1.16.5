// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.serializer;

import java.util.Enumeration;
import java.util.List;
import java.io.InputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import org.apache.xml.serializer.utils.WrappedRuntimeException;
import java.util.StringTokenizer;
import java.util.ArrayList;
import java.util.Properties;
import java.io.UnsupportedEncodingException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.io.OutputStream;
import java.util.Hashtable;

public final class Encodings
{
    private static final String ENCODINGS_FILE;
    static final String DEFAULT_MIME_ENCODING = "UTF-8";
    private static final Hashtable _encodingTableKeyJava;
    private static final Hashtable _encodingTableKeyMime;
    private static final EncodingInfo[] _encodings;
    
    static Writer getWriter(final OutputStream output, final String encoding) throws UnsupportedEncodingException {
        for (int i = 0; i < Encodings._encodings.length; ++i) {
            if (Encodings._encodings[i].name.equalsIgnoreCase(encoding)) {
                try {
                    final String javaName = Encodings._encodings[i].javaName;
                    final OutputStreamWriter osw = new OutputStreamWriter(output, javaName);
                    return osw;
                }
                catch (final IllegalArgumentException iae) {}
                catch (final UnsupportedEncodingException ex) {}
            }
        }
        try {
            return new OutputStreamWriter(output, encoding);
        }
        catch (final IllegalArgumentException iae2) {
            throw new UnsupportedEncodingException(encoding);
        }
    }
    
    static EncodingInfo getEncodingInfo(final String encoding) {
        final String normalizedEncoding = toUpperCaseFast(encoding);
        EncodingInfo ei = Encodings._encodingTableKeyJava.get(normalizedEncoding);
        if (ei == null) {
            ei = Encodings._encodingTableKeyMime.get(normalizedEncoding);
        }
        if (ei == null) {
            ei = new EncodingInfo(null, null, '\0');
        }
        return ei;
    }
    
    public static boolean isRecognizedEncoding(final String encoding) {
        final String normalizedEncoding = encoding.toUpperCase();
        EncodingInfo ei = Encodings._encodingTableKeyJava.get(normalizedEncoding);
        if (ei == null) {
            ei = Encodings._encodingTableKeyMime.get(normalizedEncoding);
        }
        return ei != null;
    }
    
    private static String toUpperCaseFast(final String s) {
        boolean different = false;
        final int mx = s.length();
        final char[] chars = new char[mx];
        for (int i = 0; i < mx; ++i) {
            char ch = s.charAt(i);
            if ('a' <= ch && ch <= 'z') {
                ch -= 32;
                different = true;
            }
            chars[i] = ch;
        }
        String upper;
        if (different) {
            upper = String.valueOf(chars);
        }
        else {
            upper = s;
        }
        return upper;
    }
    
    static String getMimeEncoding(String encoding) {
        if (null == encoding) {
            try {
                encoding = System.getProperty("file.encoding", "UTF8");
                if (null != encoding) {
                    final String jencoding = (encoding.equalsIgnoreCase("Cp1252") || encoding.equalsIgnoreCase("ISO8859_1") || encoding.equalsIgnoreCase("8859_1") || encoding.equalsIgnoreCase("UTF8")) ? "UTF-8" : convertJava2MimeEncoding(encoding);
                    encoding = ((null != jencoding) ? jencoding : "UTF-8");
                }
                else {
                    encoding = "UTF-8";
                }
            }
            catch (final SecurityException se) {
                encoding = "UTF-8";
            }
        }
        else {
            encoding = convertJava2MimeEncoding(encoding);
        }
        return encoding;
    }
    
    private static String convertJava2MimeEncoding(final String encoding) {
        final EncodingInfo enc = Encodings._encodingTableKeyJava.get(toUpperCaseFast(encoding));
        if (null != enc) {
            return enc.name;
        }
        return encoding;
    }
    
    public static String convertMime2JavaEncoding(final String encoding) {
        for (int i = 0; i < Encodings._encodings.length; ++i) {
            if (Encodings._encodings[i].name.equalsIgnoreCase(encoding)) {
                return Encodings._encodings[i].javaName;
            }
        }
        return encoding;
    }
    
    private static EncodingInfo[] loadEncodingInfo() {
        try {
            final InputStream is = SecuritySupport.getResourceAsStream(ObjectFactory.findClassLoader(), Encodings.ENCODINGS_FILE);
            final Properties props = new Properties();
            if (is != null) {
                props.load(is);
                is.close();
            }
            final int totalEntries = props.size();
            final List encodingInfo_list = new ArrayList();
            final Enumeration keys = props.keys();
            for (int i = 0; i < totalEntries; ++i) {
                final String javaName = keys.nextElement();
                final String val = props.getProperty(javaName);
                final int len = lengthOfMimeNames(val);
                if (len == 0) {
                    final String mimeName = javaName;
                    final char highChar = '\0';
                }
                else {
                    char highChar;
                    try {
                        final String highVal = val.substring(len).trim();
                        highChar = (char)(int)Integer.decode(highVal);
                    }
                    catch (final NumberFormatException e) {
                        highChar = '\0';
                    }
                    final String mimeNames = val.substring(0, len);
                    final StringTokenizer st = new StringTokenizer(mimeNames, ",");
                    boolean first = true;
                    while (st.hasMoreTokens()) {
                        final String mimeName = st.nextToken();
                        final EncodingInfo ei = new EncodingInfo(mimeName, javaName, highChar);
                        encodingInfo_list.add(ei);
                        Encodings._encodingTableKeyMime.put(mimeName.toUpperCase(), ei);
                        if (first) {
                            Encodings._encodingTableKeyJava.put(javaName.toUpperCase(), ei);
                        }
                        first = false;
                    }
                }
            }
            final EncodingInfo[] ret_ei = new EncodingInfo[encodingInfo_list.size()];
            encodingInfo_list.toArray(ret_ei);
            return ret_ei;
        }
        catch (final MalformedURLException mue) {
            throw new WrappedRuntimeException(mue);
        }
        catch (final IOException ioe) {
            throw new WrappedRuntimeException(ioe);
        }
    }
    
    private static int lengthOfMimeNames(final String val) {
        int len = val.indexOf(32);
        if (len < 0) {
            len = val.length();
        }
        return len;
    }
    
    static boolean isHighUTF16Surrogate(final char ch) {
        return '\ud800' <= ch && ch <= '\udbff';
    }
    
    static boolean isLowUTF16Surrogate(final char ch) {
        return '\udc00' <= ch && ch <= '\udfff';
    }
    
    static int toCodePoint(final char highSurrogate, final char lowSurrogate) {
        final int codePoint = (highSurrogate - '\ud800' << 10) + (lowSurrogate - '\udc00') + 65536;
        return codePoint;
    }
    
    static int toCodePoint(final char ch) {
        final int codePoint = ch;
        return codePoint;
    }
    
    public static char getHighChar(final String encoding) {
        final String normalizedEncoding = toUpperCaseFast(encoding);
        EncodingInfo ei = Encodings._encodingTableKeyJava.get(normalizedEncoding);
        if (ei == null) {
            ei = Encodings._encodingTableKeyMime.get(normalizedEncoding);
        }
        char highCodePoint;
        if (ei != null) {
            highCodePoint = ei.getHighChar();
        }
        else {
            highCodePoint = '\0';
        }
        return highCodePoint;
    }
    
    static {
        ENCODINGS_FILE = SerializerBase.PKG_PATH + "/Encodings.properties";
        _encodingTableKeyJava = new Hashtable();
        _encodingTableKeyMime = new Hashtable();
        _encodings = loadEncodingInfo();
    }
}
