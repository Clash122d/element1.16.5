// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util;

public final class Security
{
    public static String parseSessionVariables(final String sessionVariable) {
        final StringBuilder out = new StringBuilder();
        StringBuilder sb = new StringBuilder();
        Parse state = Parse.Normal;
        boolean iskey = true;
        boolean singleQuotes = true;
        boolean first = true;
        String key = null;
        final char[] charArray;
        final char[] chars = charArray = sessionVariable.toCharArray();
        for (final char car : charArray) {
            Label_0357: {
                if (state == Parse.Escape) {
                    sb.append(car);
                    state = Parse.String;
                }
                else {
                    switch (car) {
                        case '\"': {
                            if (state == Parse.Normal) {
                                state = Parse.String;
                                singleQuotes = false;
                                break;
                            }
                            if (!singleQuotes) {
                                state = Parse.Normal;
                                break;
                            }
                            break;
                        }
                        case '\'': {
                            if (state == Parse.Normal) {
                                state = Parse.String;
                                singleQuotes = true;
                                break;
                            }
                            if (singleQuotes) {
                                state = Parse.Normal;
                                break;
                            }
                            break;
                        }
                        case '\\': {
                            if (state == Parse.String) {
                                state = Parse.Escape;
                                break;
                            }
                            break;
                        }
                        case ',':
                        case ';': {
                            if (state == Parse.Normal) {
                                if (!iskey) {
                                    if (!first) {
                                        out.append(",");
                                    }
                                    out.append(key);
                                    out.append((CharSequence)sb);
                                    first = false;
                                }
                                else {
                                    key = sb.toString().trim();
                                    if (!key.isEmpty()) {
                                        if (!first) {
                                            out.append(",");
                                        }
                                        out.append(key);
                                        first = false;
                                    }
                                }
                                iskey = true;
                                key = null;
                                sb = new StringBuilder();
                                break Label_0357;
                            }
                            break;
                        }
                        case '=': {
                            if (state == Parse.Normal && iskey) {
                                key = sb.toString().trim();
                                iskey = false;
                                sb = new StringBuilder();
                                break;
                            }
                            break;
                        }
                    }
                    sb.append(car);
                }
            }
        }
        if (!iskey) {
            if (!first) {
                out.append(",");
            }
            out.append(key);
            out.append((CharSequence)sb);
        }
        else {
            final String tmpkey = sb.toString().trim();
            if (!tmpkey.isEmpty() && !first) {
                out.append(",");
            }
            out.append(tmpkey);
        }
        return out.toString();
    }
    
    private enum Parse
    {
        Normal, 
        String, 
        Escape;
    }
}
