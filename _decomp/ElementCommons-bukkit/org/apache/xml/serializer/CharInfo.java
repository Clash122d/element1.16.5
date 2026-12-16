// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.serializer;

import javax.xml.transform.TransformerException;
import org.apache.xml.serializer.utils.WrappedRuntimeException;
import org.apache.xml.serializer.utils.SystemIDResolver;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.io.InputStream;
import java.util.Enumeration;
import java.io.UnsupportedEncodingException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.apache.xml.serializer.utils.Utils;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Hashtable;
import java.util.HashMap;

final class CharInfo
{
    private HashMap m_charToString;
    public static final String HTML_ENTITIES_RESOURCE;
    public static final String XML_ENTITIES_RESOURCE;
    static final char S_HORIZONAL_TAB = '\t';
    static final char S_LINEFEED = '\n';
    static final char S_CARRIAGERETURN = '\r';
    static final char S_SPACE = ' ';
    static final char S_QUOTE = '\"';
    static final char S_LT = '<';
    static final char S_GT = '>';
    static final char S_NEL = '\u0085';
    static final char S_LINE_SEPARATOR = '\u2028';
    boolean onlyQuotAmpLtGt;
    static final int ASCII_MAX = 128;
    private final boolean[] shouldMapAttrChar_ASCII;
    private final boolean[] shouldMapTextChar_ASCII;
    private final int[] array_of_bits;
    private static final int SHIFT_PER_WORD = 5;
    private static final int LOW_ORDER_BITMASK = 31;
    private int firstWordNotUsed;
    private final CharKey m_charKey;
    private static Hashtable m_getCharInfoCache;
    
    private CharInfo() {
        this.array_of_bits = this.createEmptySetOfIntegers(65535);
        this.firstWordNotUsed = 0;
        this.shouldMapAttrChar_ASCII = new boolean[128];
        this.shouldMapTextChar_ASCII = new boolean[128];
        this.m_charKey = new CharKey();
        this.onlyQuotAmpLtGt = true;
    }
    
    private CharInfo(final String entitiesResource, final String method, final boolean internal) {
        this();
        this.m_charToString = new HashMap();
        ResourceBundle entities = null;
        boolean noExtraEntities = true;
        if (internal) {
            try {
                entities = ResourceBundle.getBundle(entitiesResource);
            }
            catch (final Exception ex) {}
        }
        if (entities != null) {
            final Enumeration keys = entities.getKeys();
            while (keys.hasMoreElements()) {
                final String name = keys.nextElement();
                final String value = entities.getString(name);
                final int code = Integer.parseInt(value);
                final boolean extra = this.defineEntity(name, (char)code);
                if (extra) {
                    noExtraEntities = false;
                }
            }
        }
        else {
            InputStream is = null;
            try {
                if (internal) {
                    is = CharInfo.class.getResourceAsStream(entitiesResource);
                }
                else {
                    final ClassLoader cl = ObjectFactory.findClassLoader();
                    if (cl == null) {
                        is = ClassLoader.getSystemResourceAsStream(entitiesResource);
                    }
                    else {
                        is = cl.getResourceAsStream(entitiesResource);
                    }
                    if (is == null) {
                        try {
                            final URL url = new URL(entitiesResource);
                            is = url.openStream();
                        }
                        catch (final Exception ex2) {}
                    }
                }
                if (is == null) {
                    throw new RuntimeException(Utils.messages.createMessage("ER_RESOURCE_COULD_NOT_FIND", new Object[] { entitiesResource, entitiesResource }));
                }
                BufferedReader reader;
                try {
                    reader = new BufferedReader(new InputStreamReader(is, "UTF-8"));
                }
                catch (final UnsupportedEncodingException e) {
                    reader = new BufferedReader(new InputStreamReader(is));
                }
                for (String line = reader.readLine(); line != null; line = reader.readLine()) {
                    if (line.length() != 0 && line.charAt(0) != '#') {
                        int index = line.indexOf(32);
                        if (index > 1) {
                            final String name2 = line.substring(0, index);
                            if (++index < line.length()) {
                                String value2 = line.substring(index);
                                index = value2.indexOf(32);
                                if (index > 0) {
                                    value2 = value2.substring(0, index);
                                }
                                final int code2 = Integer.parseInt(value2);
                                final boolean extra2 = this.defineEntity(name2, (char)code2);
                                if (extra2) {
                                    noExtraEntities = false;
                                }
                            }
                        }
                    }
                }
                is.close();
            }
            catch (final Exception e2) {
                throw new RuntimeException(Utils.messages.createMessage("ER_RESOURCE_COULD_NOT_LOAD", new Object[] { entitiesResource, e2.toString(), entitiesResource, e2.toString() }));
            }
            finally {
                if (is != null) {
                    try {
                        is.close();
                    }
                    catch (final Exception ex3) {}
                }
            }
        }
        this.onlyQuotAmpLtGt = noExtraEntities;
        if ("xml".equals(method)) {
            this.shouldMapTextChar_ASCII[34] = false;
        }
        if ("html".equals(method)) {
            this.shouldMapAttrChar_ASCII[60] = false;
            this.shouldMapTextChar_ASCII[34] = false;
        }
    }
    
    private boolean defineEntity(final String name, final char value) {
        final StringBuffer sb = new StringBuffer("&");
        sb.append(name);
        sb.append(';');
        final String entityString = sb.toString();
        final boolean extra = this.defineChar2StringMapping(entityString, value);
        return extra;
    }
    
    String getOutputStringForChar(final char value) {
        this.m_charKey.setChar(value);
        return this.m_charToString.get(this.m_charKey);
    }
    
    final boolean shouldMapAttrChar(final int value) {
        if (value < 128) {
            return this.shouldMapAttrChar_ASCII[value];
        }
        return this.get(value);
    }
    
    final boolean shouldMapTextChar(final int value) {
        if (value < 128) {
            return this.shouldMapTextChar_ASCII[value];
        }
        return this.get(value);
    }
    
    private static CharInfo getCharInfoBasedOnPrivilege(final String entitiesFileName, final String method, final boolean internal) {
        return AccessController.doPrivileged((PrivilegedAction<CharInfo>)new PrivilegedAction() {
            public Object run() {
                return new CharInfo(entitiesFileName, method, internal, null);
            }
        });
    }
    
    static CharInfo getCharInfo(final String entitiesFileName, final String method) {
        CharInfo charInfo = CharInfo.m_getCharInfoCache.get(entitiesFileName);
        if (charInfo != null) {
            return mutableCopyOf(charInfo);
        }
        try {
            charInfo = getCharInfoBasedOnPrivilege(entitiesFileName, method, true);
            CharInfo.m_getCharInfoCache.put(entitiesFileName, charInfo);
            return mutableCopyOf(charInfo);
        }
        catch (final Exception e) {
            try {
                return getCharInfoBasedOnPrivilege(entitiesFileName, method, false);
            }
            catch (final Exception e) {
                if (entitiesFileName.indexOf(58) < 0) {
                    final String absoluteEntitiesFileName = SystemIDResolver.getAbsoluteURIFromRelative(entitiesFileName);
                }
                else {
                    try {
                        final String absoluteEntitiesFileName = SystemIDResolver.getAbsoluteURI(entitiesFileName, null);
                    }
                    catch (final TransformerException te) {
                        throw new WrappedRuntimeException(te);
                    }
                }
                return getCharInfoBasedOnPrivilege(entitiesFileName, method, false);
            }
        }
    }
    
    private static CharInfo mutableCopyOf(final CharInfo charInfo) {
        final CharInfo copy = new CharInfo();
        int max = charInfo.array_of_bits.length;
        System.arraycopy(charInfo.array_of_bits, 0, copy.array_of_bits, 0, max);
        copy.firstWordNotUsed = charInfo.firstWordNotUsed;
        max = charInfo.shouldMapAttrChar_ASCII.length;
        System.arraycopy(charInfo.shouldMapAttrChar_ASCII, 0, copy.shouldMapAttrChar_ASCII, 0, max);
        max = charInfo.shouldMapTextChar_ASCII.length;
        System.arraycopy(charInfo.shouldMapTextChar_ASCII, 0, copy.shouldMapTextChar_ASCII, 0, max);
        copy.m_charToString = (HashMap)charInfo.m_charToString.clone();
        copy.onlyQuotAmpLtGt = charInfo.onlyQuotAmpLtGt;
        return copy;
    }
    
    private static int arrayIndex(final int i) {
        return i >> 5;
    }
    
    private static int bit(final int i) {
        final int ret = 1 << (i & 0x1F);
        return ret;
    }
    
    private int[] createEmptySetOfIntegers(final int max) {
        this.firstWordNotUsed = 0;
        final int[] arr = new int[arrayIndex(max - 1) + 1];
        return arr;
    }
    
    private final void set(final int i) {
        this.setASCIItextDirty(i);
        this.setASCIIattrDirty(i);
        final int j = i >> 5;
        final int k = j + 1;
        if (this.firstWordNotUsed < k) {
            this.firstWordNotUsed = k;
        }
        final int[] array_of_bits = this.array_of_bits;
        final int n = j;
        array_of_bits[n] |= 1 << (i & 0x1F);
    }
    
    private final boolean get(final int i) {
        boolean in_the_set = false;
        final int j = i >> 5;
        if (j < this.firstWordNotUsed) {
            in_the_set = ((this.array_of_bits[j] & 1 << (i & 0x1F)) != 0x0);
        }
        return in_the_set;
    }
    
    private boolean extraEntity(final String outputString, final int charToMap) {
        boolean extra = false;
        if (charToMap < 128) {
            switch (charToMap) {
                case 34: {
                    if (!outputString.equals("&quot;")) {
                        extra = true;
                        break;
                    }
                    break;
                }
                case 38: {
                    if (!outputString.equals("&amp;")) {
                        extra = true;
                        break;
                    }
                    break;
                }
                case 60: {
                    if (!outputString.equals("&lt;")) {
                        extra = true;
                        break;
                    }
                    break;
                }
                case 62: {
                    if (!outputString.equals("&gt;")) {
                        extra = true;
                        break;
                    }
                    break;
                }
                default: {
                    extra = true;
                    break;
                }
            }
        }
        return extra;
    }
    
    private void setASCIItextDirty(final int j) {
        if (0 <= j && j < 128) {
            this.shouldMapTextChar_ASCII[j] = true;
        }
    }
    
    private void setASCIIattrDirty(final int j) {
        if (0 <= j && j < 128) {
            this.shouldMapAttrChar_ASCII[j] = true;
        }
    }
    
    boolean defineChar2StringMapping(final String outputString, final char inputChar) {
        final CharKey character = new CharKey(inputChar);
        this.m_charToString.put(character, outputString);
        this.set(inputChar);
        final boolean extraMapping = this.extraEntity(outputString, inputChar);
        return extraMapping;
    }
    
    static {
        HTML_ENTITIES_RESOURCE = SerializerBase.PKG_NAME + ".HTMLEntities";
        XML_ENTITIES_RESOURCE = SerializerBase.PKG_NAME + ".XMLEntities";
        CharInfo.m_getCharInfoCache = new Hashtable();
    }
    
    private static class CharKey
    {
        private char m_char;
        
        public CharKey(final char key) {
            this.m_char = key;
        }
        
        public CharKey() {
        }
        
        public final void setChar(final char c) {
            this.m_char = c;
        }
        
        public final int hashCode() {
            return this.m_char;
        }
        
        public final boolean equals(final Object obj) {
            return ((CharKey)obj).m_char == this.m_char;
        }
    }
}
