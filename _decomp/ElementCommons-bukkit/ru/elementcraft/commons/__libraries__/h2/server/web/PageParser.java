// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.server.web;

import java.util.List;
import java.util.HashMap;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.ArrayList;
import java.text.ParseException;
import java.util.Map;

public class PageParser
{
    private static final int TAB_WIDTH = 4;
    private final String page;
    private int pos;
    private final Map<String, Object> settings;
    private final int len;
    private StringBuilder result;
    
    private PageParser(final String page, final Map<String, Object> settings, final int pos) {
        this.page = page;
        this.pos = pos;
        this.len = page.length();
        this.settings = settings;
        this.result = new StringBuilder(this.len);
    }
    
    public static String parse(final String s, final Map<String, Object> map) {
        return new PageParser(s, map, 0).replaceTags();
    }
    
    private void setError(final int n) {
        (this.result = new StringBuilder()).append(escapeHtml(this.page.substring(0, n) + "####BUG####" + this.page.substring(n)));
    }
    
    private String parseBlockUntil(final String s) throws ParseException {
        final PageParser pageParser = new PageParser(this.page, this.settings, this.pos);
        pageParser.parseAll();
        if (!pageParser.readIf(s)) {
            throw new ParseException(this.page, pageParser.pos);
        }
        this.pos = pageParser.pos;
        return pageParser.result.toString();
    }
    
    private String replaceTags() {
        try {
            this.parseAll();
            if (this.pos != this.len) {
                this.setError(this.pos);
            }
        }
        catch (final ParseException ex) {
            this.setError(this.pos);
        }
        return this.result.toString();
    }
    
    private void parseAll() throws ParseException {
        final StringBuilder result = this.result;
        final String page = this.page;
        int i;
        for (i = this.pos; i < this.len; ++i) {
            final char char1 = page.charAt(i);
            switch (char1) {
                case 60: {
                    if (page.charAt(i + 3) == ':' && page.charAt(i + 1) == '/') {
                        this.pos = i;
                        return;
                    }
                    if (page.charAt(i + 2) == ':') {
                        this.pos = i;
                        if (this.readIf("<c:forEach")) {
                            final String param = this.readParam("var");
                            final String param2 = this.readParam("items");
                            this.read(">");
                            final int pos = this.pos;
                            Object o = this.get(param2);
                            if (o == null) {
                                this.result.append("?items?");
                                o = new ArrayList();
                            }
                            if (((List)o).isEmpty()) {
                                this.parseBlockUntil("</c:forEach>");
                            }
                            final Iterator iterator = ((List)o).iterator();
                            while (iterator.hasNext()) {
                                this.settings.put(param, iterator.next());
                                this.pos = pos;
                                this.result.append(this.parseBlockUntil("</c:forEach>"));
                            }
                        }
                        else {
                            if (!this.readIf("<c:if")) {
                                this.setError(i);
                                return;
                            }
                            final String param3 = this.readParam("test");
                            final int index = param3.indexOf("=='");
                            if (index < 0) {
                                this.setError(i);
                                return;
                            }
                            final String substring = param3.substring(index + 3, param3.length() - 1);
                            final String s = (String)this.get(param3.substring(0, index));
                            this.read(">");
                            final String blockUntil = this.parseBlockUntil("</c:if>");
                            --this.pos;
                            if (s.equals(substring)) {
                                this.result.append(blockUntil);
                            }
                        }
                        i = this.pos;
                        break;
                    }
                    result.append(char1);
                    break;
                }
                case 36: {
                    if (page.length() <= i + 1 || page.charAt(i + 1) != '{') {
                        result.append(char1);
                        break;
                    }
                    i += 2;
                    final int index2 = page.indexOf(125, i);
                    if (index2 < 0) {
                        this.setError(i);
                        return;
                    }
                    final String trimSubstring = StringUtils.trimSubstring(page, i, index2);
                    i = index2;
                    this.replaceTags((String)this.get(trimSubstring));
                    break;
                }
                default: {
                    result.append(char1);
                    break;
                }
            }
        }
        this.pos = i;
    }
    
    private Object get(String substring) {
        final int index = substring.indexOf(46);
        if (index < 0) {
            return this.settings.get(substring);
        }
        final String substring2 = substring.substring(index + 1);
        substring = substring.substring(0, index);
        final HashMap hashMap = this.settings.get(substring);
        if (hashMap == null) {
            return "?" + substring + "?";
        }
        return hashMap.get(substring2);
    }
    
    private void replaceTags(final String s) {
        if (s != null) {
            this.result.append(parse(s, this.settings));
        }
    }
    
    private String readParam(final String s) throws ParseException {
        this.read(s);
        this.read("=");
        this.read("\"");
        final int pos = this.pos;
        while (this.page.charAt(this.pos) != '\"') {
            ++this.pos;
        }
        final int pos2 = this.pos;
        this.read("\"");
        return parse(this.page.substring(pos, pos2), this.settings);
    }
    
    private void skipSpaces() {
        while (this.page.charAt(this.pos) == ' ') {
            ++this.pos;
        }
    }
    
    private void read(final String s) throws ParseException {
        if (!this.readIf(s)) {
            throw new ParseException(s, this.pos);
        }
    }
    
    private boolean readIf(final String other) {
        this.skipSpaces();
        if (this.page.regionMatches(this.pos, other, 0, other.length())) {
            this.pos += other.length();
            this.skipSpaces();
            return true;
        }
        return false;
    }
    
    static String escapeHtmlData(final String s) {
        return escapeHtml(s, false);
    }
    
    public static String escapeHtml(final String s) {
        return escapeHtml(s, true);
    }
    
    private static String escapeHtml(final String s, final boolean b) {
        if (s == null) {
            return null;
        }
        final int length = s.length();
        if (b && length == 0) {
            return "&nbsp;";
        }
        final StringBuilder sb = new StringBuilder(length);
        int n = 1;
        int codePoint;
        for (int i = 0; i < length; i += Character.charCount(codePoint)) {
            codePoint = s.codePointAt(i);
            if (codePoint == 32 || codePoint == 9) {
                for (int j = 0; j < ((codePoint == 32) ? 1 : 4); ++j) {
                    if (n != 0 && b) {
                        sb.append("&nbsp;");
                    }
                    else {
                        sb.append(' ');
                        n = 1;
                    }
                }
            }
            else {
                n = 0;
                switch (codePoint) {
                    case 36: {
                        sb.append("&#36;");
                        break;
                    }
                    case 60: {
                        sb.append("&lt;");
                        break;
                    }
                    case 62: {
                        sb.append("&gt;");
                        break;
                    }
                    case 38: {
                        sb.append("&amp;");
                        break;
                    }
                    case 34: {
                        sb.append("&quot;");
                        break;
                    }
                    case 39: {
                        sb.append("&#39;");
                        break;
                    }
                    case 10: {
                        if (b) {
                            sb.append("<br />");
                            n = 1;
                            break;
                        }
                        sb.append(codePoint);
                        break;
                    }
                    default: {
                        if (codePoint >= 128) {
                            sb.append("&#").append(codePoint).append(';');
                            break;
                        }
                        sb.append((char)codePoint);
                        break;
                    }
                }
            }
        }
        return sb.toString();
    }
    
    static String escapeJavaScript(final String s) {
        if (s == null) {
            return null;
        }
        final int length = s.length();
        if (length == 0) {
            return "";
        }
        final StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; ++i) {
            final char char1 = s.charAt(i);
            switch (char1) {
                case 34: {
                    sb.append("\\\"");
                    break;
                }
                case 39: {
                    sb.append("\\'");
                    break;
                }
                case 92: {
                    sb.append("\\\\");
                    break;
                }
                case 10: {
                    sb.append("\\n");
                    break;
                }
                case 13: {
                    sb.append("\\r");
                    break;
                }
                case 9: {
                    sb.append("\\t");
                    break;
                }
                default: {
                    sb.append(char1);
                    break;
                }
            }
        }
        return sb.toString();
    }
}
