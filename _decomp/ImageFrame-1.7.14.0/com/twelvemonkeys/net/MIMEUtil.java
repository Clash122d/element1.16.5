// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.net;

import java.io.IOException;
import com.twelvemonkeys.lang.SystemUtil;
import java.util.HashMap;
import java.util.Set;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import com.twelvemonkeys.lang.StringUtil;
import java.util.List;
import java.util.Map;

public final class MIMEUtil
{
    private static Map<String, List<String>> sExtToMIME;
    private static Map<String, List<String>> sUnmodifiableExtToMIME;
    private static Map<String, List<String>> sMIMEToExt;
    private static Map<String, List<String>> sUnmodifiableMIMEToExt;
    
    private MIMEUtil() {
    }
    
    public static String getMIMEType(final String s) {
        final List list = MIMEUtil.sExtToMIME.get(StringUtil.toLowerCase(s));
        return (list == null || list.isEmpty()) ? null : ((String)list.get(0));
    }
    
    public static List<String> getMIMETypes(final String s) {
        return maskNull(MIMEUtil.sExtToMIME.get(StringUtil.toLowerCase(s)));
    }
    
    public static Map<String, List<String>> getMIMETypeMappings() {
        return MIMEUtil.sUnmodifiableExtToMIME;
    }
    
    public static String getExtension(final String s) {
        final List list = MIMEUtil.sMIMEToExt.get(bareMIME(StringUtil.toLowerCase(s)));
        return (list == null || list.isEmpty()) ? null : ((String)list.get(0));
    }
    
    public static List<String> getExtensions(final String s) {
        final String bareMIME = bareMIME(StringUtil.toLowerCase(s));
        if (bareMIME.endsWith("/*")) {
            return getExtensionForWildcard(bareMIME);
        }
        return maskNull(MIMEUtil.sMIMEToExt.get(bareMIME));
    }
    
    private static List<String> getExtensionForWildcard(final String s) {
        final String substring = s.substring(0, s.length() - 1);
        final LinkedHashSet c = new LinkedHashSet();
        for (final Map.Entry entry : MIMEUtil.sMIMEToExt.entrySet()) {
            if ("*/".equals(substring) || ((String)entry.getKey()).startsWith(substring)) {
                c.addAll((Collection)entry.getValue());
            }
        }
        return (List<String>)Collections.unmodifiableList((List<?>)new ArrayList<Object>(c));
    }
    
    public static Map<String, List<String>> getExtensionMappings() {
        return MIMEUtil.sUnmodifiableMIMEToExt;
    }
    
    static boolean includes(final String s, final String s2) {
        final String bareMIME = bareMIME(s2);
        return bareMIME.equals(s) || "*/*".equals(s) || (s.endsWith("/*") && s.startsWith(bareMIME.substring(0, bareMIME.indexOf(47))));
    }
    
    public static String bareMIME(final String s) {
        final int index;
        if (s != null && (index = s.indexOf(59)) >= 0) {
            return s.substring(0, index);
        }
        return s;
    }
    
    private static List<String> maskNull(final List<String> list) {
        return (list == null) ? Collections.emptyList() : list;
    }
    
    public static void main(final String[] array) {
        if (array.length > 1) {
            final String str = array[0];
            final String str2 = array[1];
            System.out.println("Mime type family " + str2 + (includes(str2, str) ? " includes " : " does not include ") + "type " + str);
        }
        if (array.length > 0) {
            final String s = array[0];
            if (s.indexOf(47) >= 0) {
                final String extension = getExtension(s);
                System.out.println("Default extension for MIME type '" + s + "' is " + ((extension != null) ? (": '" + extension + "'") : "unknown") + ".");
                System.out.println("All possible: " + getExtensions(s));
            }
            else {
                final String mimeType = getMIMEType(s);
                System.out.println("Default MIME type for extension '" + s + "' is " + ((mimeType != null) ? (": '" + mimeType + "'") : "unknown") + ".");
                System.out.println("All possible: " + getMIMETypes(s));
            }
            return;
        }
        final Set<String> keySet = MIMEUtil.sMIMEToExt.keySet();
        final String[] a = new String[keySet.size()];
        int n = 0;
        final Iterator iterator = keySet.iterator();
        while (iterator.hasNext()) {
            a[n] = (String)iterator.next();
            ++n;
        }
        Arrays.sort(a);
        System.out.println("Known MIME types (" + a.length + "):");
        for (int i = 0; i < a.length; ++i) {
            final String s2 = a[i];
            if (i != 0) {
                System.out.print(", ");
            }
            System.out.print(s2);
        }
        System.out.println("\n");
        final Set<String> keySet2 = MIMEUtil.sExtToMIME.keySet();
        final String[] a2 = new String[keySet2.size()];
        int n2 = 0;
        final Iterator iterator2 = keySet2.iterator();
        while (iterator2.hasNext()) {
            a2[n2] = (String)iterator2.next();
            ++n2;
        }
        Arrays.sort(a2);
        System.out.println("Known file types (" + a2.length + "):");
        for (int j = 0; j < a2.length; ++j) {
            final String s3 = a2[j];
            if (j != 0) {
                System.out.print(", ");
            }
            System.out.print(s3);
        }
        System.out.println();
    }
    
    static {
        MIMEUtil.sExtToMIME = new HashMap<String, List<String>>();
        MIMEUtil.sUnmodifiableExtToMIME = Collections.unmodifiableMap((Map<? extends String, ? extends List<String>>)MIMEUtil.sExtToMIME);
        MIMEUtil.sMIMEToExt = new HashMap<String, List<String>>();
        MIMEUtil.sUnmodifiableMIMEToExt = Collections.unmodifiableMap((Map<? extends String, ? extends List<String>>)MIMEUtil.sMIMEToExt);
        try {
            for (final Map.Entry entry : SystemUtil.loadProperties(MIMEUtil.class).entrySet()) {
                final List<Object> unmodifiableList = (List<Object>)Collections.unmodifiableList((List<? extends String>)Arrays.asList((T[])StringUtil.toStringArray(StringUtil.toLowerCase((String)entry.getKey()), ";, ")));
                final List<Object> unmodifiableList2 = Collections.unmodifiableList((List<?>)Arrays.asList((T[])StringUtil.toStringArray(StringUtil.toLowerCase((String)entry.getValue()), ";, ")));
                final Iterator<String> iterator2 = unmodifiableList.iterator();
                while (iterator2.hasNext()) {
                    MIMEUtil.sExtToMIME.put(iterator2.next(), (List<String>)unmodifiableList2);
                }
                final Iterator<Object> iterator3 = (Iterator<Object>)unmodifiableList2.iterator();
                while (iterator3.hasNext()) {
                    MIMEUtil.sMIMEToExt.put(iterator3.next(), (List<String>)unmodifiableList);
                }
            }
        }
        catch (final IOException ex) {
            System.err.println("Could not read properties for MIMEUtil: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
