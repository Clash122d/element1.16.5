// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import java.io.StringReader;
import java.io.IOException;

public class RFC2253Parser
{
    public static String rfc2253toXMLdsig(final String dn) {
        final String normalized = normalize(dn, true);
        return rfctoXML(normalized);
    }
    
    public static String xmldsigtoRFC2253(final String dn) {
        final String normalized = normalize(dn, false);
        return xmltoRFC(normalized);
    }
    
    public static String normalize(final String dn) {
        return normalize(dn, true);
    }
    
    public static String normalize(final String dn, final boolean toXml) {
        if (dn == null || dn.isEmpty()) {
            return "";
        }
        try {
            final String DN = semicolonToComma(dn);
            final StringBuilder sb = new StringBuilder();
            int i = 0;
            int l = 0;
            int k;
            for (int j = 0; (k = DN.indexOf(44, j)) >= 0; j = k + 1) {
                l += countQuotes(DN, j, k);
                if (k > 0 && DN.charAt(k - 1) != '\\' && l % 2 == 0) {
                    sb.append(parseRDN(DN.substring(i, k).trim(), toXml)).append(',');
                    i = k + 1;
                    l = 0;
                }
            }
            sb.append(parseRDN(trim(DN.substring(i)), toXml));
            return sb.toString();
        }
        catch (final IOException ex) {
            return dn;
        }
    }
    
    static String parseRDN(final String str, final boolean toXml) throws IOException {
        final StringBuilder sb = new StringBuilder();
        int i = 0;
        int l = 0;
        int k;
        for (int j = 0; (k = str.indexOf(43, j)) >= 0; j = k + 1) {
            l += countQuotes(str, j, k);
            if (k > 0 && str.charAt(k - 1) != '\\' && l % 2 == 0) {
                sb.append(parseATAV(trim(str.substring(i, k)), toXml)).append('+');
                i = k + 1;
                l = 0;
            }
        }
        sb.append(parseATAV(trim(str.substring(i)), toXml));
        return sb.toString();
    }
    
    static String parseATAV(final String str, final boolean toXml) throws IOException {
        final int i = str.indexOf(61);
        if (i == -1 || (i > 0 && str.charAt(i - 1) == '\\')) {
            return str;
        }
        final String attrType = normalizeAT(str.substring(0, i));
        String attrValue = null;
        if (attrType.charAt(0) >= '0' && attrType.charAt(0) <= '9') {
            attrValue = str.substring(i + 1);
        }
        else {
            attrValue = normalizeV(str.substring(i + 1), toXml);
        }
        return attrType + "=" + attrValue;
    }
    
    static String normalizeAT(final String str) {
        String at = str.toUpperCase().trim();
        if (at.startsWith("OID")) {
            at = at.substring(3);
        }
        return at;
    }
    
    static String normalizeV(final String str, final boolean toXml) throws IOException {
        String value = trim(str);
        if (value.startsWith("\"")) {
            final StringBuilder sb = new StringBuilder();
            final StringReader sr = new StringReader(value.substring(1, value.length() - 1));
            int i = 0;
            while ((i = sr.read()) > -1) {
                final char c = (char)i;
                if (c == ',' || c == '=' || c == '+' || c == '<' || c == '>' || c == '#' || c == ';') {
                    sb.append('\\');
                }
                sb.append(c);
            }
            value = trim(sb.toString());
        }
        if (toXml) {
            if (value.length() > 0 && value.charAt(0) == '#') {
                value = '\\' + value;
            }
        }
        else if (value.startsWith("\\#")) {
            value = value.substring(1);
        }
        return value;
    }
    
    static String rfctoXML(final String string) {
        try {
            final String s = changeLess32toXML(string);
            return changeWStoXML(s);
        }
        catch (final Exception e) {
            return string;
        }
    }
    
    static String xmltoRFC(final String string) {
        try {
            final String s = changeLess32toRFC(string);
            return changeWStoRFC(s);
        }
        catch (final Exception e) {
            return string;
        }
    }
    
    static String changeLess32toRFC(final String string) throws IOException {
        final StringBuilder sb = new StringBuilder();
        final StringReader sr = new StringReader(string);
        int i = 0;
        while ((i = sr.read()) > -1) {
            final char c = (char)i;
            if (c == '\\') {
                sb.append(c);
                final char c2 = (char)sr.read();
                final char c3 = (char)sr.read();
                Label_0200: {
                    if ((c2 >= '0' && c2 <= '9') || (c2 >= 'A' && c2 <= 'F') || (c2 >= 'a' && c2 <= 'f')) {
                        if ((c3 < '0' || c3 > '9') && (c3 < 'A' || c3 > 'F')) {
                            if (c3 < 'a' || c3 > 'f') {
                                break Label_0200;
                            }
                        }
                        try {
                            final char ch = (char)Byte.parseByte("" + c2 + c3, 16);
                            sb.append(ch);
                            continue;
                        }
                        catch (final NumberFormatException ex) {
                            throw new IOException(ex);
                        }
                    }
                }
                sb.append(c2);
                sb.append(c3);
            }
            else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
    
    static String changeLess32toXML(final String string) throws IOException {
        final StringBuilder sb = new StringBuilder();
        final StringReader sr = new StringReader(string);
        int i = 0;
        while ((i = sr.read()) > -1) {
            if (i < 32) {
                sb.append('\\');
                sb.append(Integer.toHexString(i));
            }
            else {
                sb.append((char)i);
            }
        }
        return sb.toString();
    }
    
    static String changeWStoXML(final String string) throws IOException {
        final StringBuilder sb = new StringBuilder();
        final StringReader sr = new StringReader(string);
        int i = 0;
        while ((i = sr.read()) > -1) {
            final char c = (char)i;
            if (c == '\\') {
                final char c2 = (char)sr.read();
                if (c2 == ' ') {
                    sb.append('\\');
                    final String s = "20";
                    sb.append(s);
                }
                else {
                    sb.append('\\');
                    sb.append(c2);
                }
            }
            else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
    
    static String changeWStoRFC(final String string) {
        final StringBuilder sb = new StringBuilder();
        int i = 0;
        int k;
        for (int j = 0; (k = string.indexOf("\\20", j)) >= 0; j = k + 3) {
            sb.append(trim(string.substring(i, k))).append("\\ ");
            i = k + 3;
        }
        sb.append(string.substring(i));
        return sb.toString();
    }
    
    static String semicolonToComma(final String str) {
        return removeWSandReplace(str, ";", ",");
    }
    
    static String removeWhiteSpace(final String str, final String symbol) {
        return removeWSandReplace(str, symbol, symbol);
    }
    
    static String removeWSandReplace(final String str, final String symbol, final String replace) {
        final StringBuilder sb = new StringBuilder();
        int i = 0;
        int l = 0;
        int k;
        for (int j = 0; (k = str.indexOf(symbol, j)) >= 0; j = k + 1) {
            l += countQuotes(str, j, k);
            if (k > 0 && str.charAt(k - 1) != '\\' && l % 2 == 0) {
                sb.append(trim(str.substring(i, k))).append(replace);
                i = k + 1;
                l = 0;
            }
        }
        sb.append(trim(str.substring(i)));
        return sb.toString();
    }
    
    private static int countQuotes(final String s, final int i, final int j) {
        int k = 0;
        for (int l = i; l < j; ++l) {
            if (s.charAt(l) == '\"') {
                ++k;
            }
        }
        return k;
    }
    
    static String trim(final String str) {
        String trimed = str.trim();
        final int i = str.indexOf(trimed) + trimed.length();
        if (str.length() > i && trimed.endsWith("\\") && !trimed.endsWith("\\\\") && str.charAt(i) == ' ') {
            trimed += " ";
        }
        return trimed;
    }
}
