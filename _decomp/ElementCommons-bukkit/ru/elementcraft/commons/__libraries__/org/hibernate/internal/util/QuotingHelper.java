// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

public final class QuotingHelper
{
    private QuotingHelper() {
    }
    
    public static String unquoteIdentifier(final String text) {
        final int end = text.length() - 1;
        assert text.charAt(0) == '`' && text.charAt(end) == '`';
        final StringBuilder sb = new StringBuilder(text.length() - 2);
        for (int i = 1; i < end; ++i) {
            char c = text.charAt(i);
            switch (c) {
                case '\\': {
                    if (i + 1 < end) {
                        final char nextChar = text.charAt(++i);
                        switch (nextChar) {
                            case 'b': {
                                c = '\b';
                                break;
                            }
                            case 't': {
                                c = '\t';
                                break;
                            }
                            case 'n': {
                                c = '\n';
                                break;
                            }
                            case 'f': {
                                c = '\f';
                                break;
                            }
                            case 'r': {
                                c = '\r';
                                break;
                            }
                            case '\\': {
                                c = '\\';
                                break;
                            }
                            case '\'': {
                                c = '\'';
                                break;
                            }
                            case '\"': {
                                c = '\"';
                                break;
                            }
                            case '`': {
                                c = '`';
                                break;
                            }
                            case 'u': {
                                c = (char)Integer.parseInt(text.substring(i + 1, i + 5), 16);
                                i += 4;
                                break;
                            }
                            default: {
                                sb.append('\\');
                                c = nextChar;
                                break;
                            }
                        }
                        break;
                    }
                    break;
                }
            }
            sb.append(c);
        }
        return sb.toString();
    }
    
    public static String unquoteStringLiteral(final String text) {
        assert text.length() > 1;
        final int end = text.length() - 1;
        final char delimiter = text.charAt(0);
        assert delimiter == text.charAt(end);
        final StringBuilder sb = new StringBuilder(text.length() - 2);
        for (int i = 1; i < end; ++i) {
            final char c = text.charAt(i);
            switch (c) {
                case '\'': {
                    if (delimiter == '\'') {
                        ++i;
                        break;
                    }
                    break;
                }
                case '\"': {
                    if (delimiter == '\"') {
                        ++i;
                        break;
                    }
                    break;
                }
            }
            sb.append(c);
        }
        return sb.toString();
    }
    
    public static String unquoteJavaStringLiteral(final String text) {
        assert text.length() > 1;
        final char firstChar = text.charAt(0);
        final int start = (firstChar == 'j' || firstChar == 'J') ? 1 : 0;
        final int end = text.length() - 1;
        final char delimiter = text.charAt(start);
        assert delimiter == text.charAt(end);
        final StringBuilder sb = new StringBuilder(text.length() - (start + 2));
        for (int i = start + 1; i < end; ++i) {
            char c = text.charAt(i);
            if (c == '\\' && i + 1 < end) {
                final char nextChar = text.charAt(++i);
                switch (nextChar) {
                    case 'b': {
                        c = '\b';
                        break;
                    }
                    case 't': {
                        c = '\t';
                        break;
                    }
                    case 'n': {
                        c = '\n';
                        break;
                    }
                    case 'f': {
                        c = '\f';
                        break;
                    }
                    case 'r': {
                        c = '\r';
                        break;
                    }
                    case '\\': {
                        c = '\\';
                        break;
                    }
                    case '\'': {
                        c = '\'';
                        break;
                    }
                    case '\"': {
                        c = '\"';
                        break;
                    }
                    case '`': {
                        c = '`';
                        break;
                    }
                    case 'u': {
                        c = (char)Integer.parseInt(text.substring(i + 1, i + 5), 16);
                        i += 4;
                        break;
                    }
                    default: {
                        sb.append('\\');
                        c = nextChar;
                        break;
                    }
                }
            }
            sb.append(c);
        }
        return sb.toString();
    }
}
