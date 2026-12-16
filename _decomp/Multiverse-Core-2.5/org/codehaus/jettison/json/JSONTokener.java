// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.jettison.json;

public class JSONTokener
{
    private int myIndex;
    private String mySource;
    private int threshold;
    
    public JSONTokener(final String s) {
        this.threshold = -1;
        this.myIndex = 0;
        this.mySource = s.trim();
    }
    
    public JSONTokener(final String s, final int threshold) {
        this.threshold = -1;
        this.myIndex = 0;
        this.mySource = s.trim();
        this.threshold = threshold;
    }
    
    public int getThreshold() {
        return this.threshold;
    }
    
    public void back() {
        if (this.myIndex > 0) {
            --this.myIndex;
        }
    }
    
    public static int dehexchar(final char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'A' && c <= 'F') {
            return c - '7';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        return -1;
    }
    
    public boolean more() {
        return this.myIndex < this.mySource.length();
    }
    
    public char next() {
        if (this.more()) {
            final char c = this.mySource.charAt(this.myIndex);
            ++this.myIndex;
            return c;
        }
        return '\0';
    }
    
    public char next(final char c) throws JSONException {
        final char n = this.next();
        if (n != c) {
            throw this.syntaxError("Expected '" + c + "' and instead saw '" + n + "'.");
        }
        return n;
    }
    
    public String next(final int n) throws JSONException {
        final int i = this.myIndex;
        final int j = i + n;
        if (j >= this.mySource.length()) {
            throw this.syntaxError("Substring bounds error");
        }
        this.myIndex += n;
        return this.mySource.substring(i, j);
    }
    
    public char nextClean() throws JSONException {
    Label_0000:
        while (true) {
            while (true) {
                char c = this.next();
                if (c == '/') {
                    switch (this.next()) {
                        case '/': {
                            do {
                                c = this.next();
                                if (c != '\n' && c != '\r') {
                                    continue;
                                }
                                break;
                            } while (c != '\0');
                            continue;
                        }
                        case '*': {
                            while (true) {
                                c = this.next();
                                if (c == '\0') {
                                    throw this.syntaxError("Unclosed comment.");
                                }
                                if (c != '*') {
                                    continue;
                                }
                                if (this.next() == '/') {
                                    continue Label_0000;
                                }
                                this.back();
                            }
                            break;
                        }
                        default: {
                            this.back();
                            return '/';
                        }
                    }
                }
                else if (c == '#') {
                    do {
                        c = this.next();
                        if (c != '\n' && c != '\r') {
                            continue;
                        }
                        break;
                    } while (c != '\0');
                }
                else {
                    if (c == '\0' || c > ' ') {
                        return c;
                    }
                    continue;
                }
            }
            break;
        }
    }
    
    public String nextString(final char quote) throws JSONException {
        final StringBuilder sb = new StringBuilder();
        while (true) {
            char c = this.next();
            switch (c) {
                case '\0':
                case '\n':
                case '\r': {
                    throw this.syntaxError("Unterminated string");
                }
                case '\\': {
                    c = this.next();
                    switch (c) {
                        case 'b': {
                            sb.append('\b');
                            continue;
                        }
                        case 't': {
                            sb.append('\t');
                            continue;
                        }
                        case 'n': {
                            sb.append('\n');
                            continue;
                        }
                        case 'f': {
                            sb.append('\f');
                            continue;
                        }
                        case 'r': {
                            sb.append('\r');
                            continue;
                        }
                        case 'u': {
                            sb.append((char)Integer.parseInt(this.next(4), 16));
                            continue;
                        }
                        case 'x': {
                            sb.append((char)Integer.parseInt(this.next(2), 16));
                            continue;
                        }
                        default: {
                            sb.append(c);
                            continue;
                        }
                    }
                    break;
                }
                default: {
                    if (c == quote) {
                        return sb.toString();
                    }
                    sb.append(c);
                    continue;
                }
            }
        }
    }
    
    public String nextTo(final char d) {
        final StringBuilder sb = new StringBuilder();
        char c;
        while (true) {
            c = this.next();
            if (c == d || c == '\0' || c == '\n' || c == '\r') {
                break;
            }
            sb.append(c);
        }
        if (c != '\0') {
            this.back();
        }
        return sb.toString().trim();
    }
    
    public String nextTo(final String delimiters) {
        final StringBuilder sb = new StringBuilder();
        char c;
        while (true) {
            c = this.next();
            if (delimiters.indexOf(c) >= 0 || c == '\0' || c == '\n' || c == '\r') {
                break;
            }
            sb.append(c);
        }
        if (c != '\0') {
            this.back();
        }
        return sb.toString().trim();
    }
    
    public Object nextValue() throws JSONException {
        char c = this.nextClean();
        switch (c) {
            case '\"':
            case '\'': {
                return this.nextString(c);
            }
            case '{': {
                this.back();
                return this.newJSONObject();
            }
            case '[': {
                this.back();
                return this.newJSONArray();
            }
            default: {
                final StringBuilder sb = new StringBuilder();
                final char b = c;
                while (c >= ' ' && ",:]}/\\\"[{;=#".indexOf(c) < 0) {
                    sb.append(c);
                    c = this.next();
                }
                this.back();
                final String s = sb.toString().trim();
                if (s.equals("")) {
                    throw this.syntaxError("Missing value.");
                }
                if (s.equalsIgnoreCase("true")) {
                    return Boolean.TRUE;
                }
                if (s.equalsIgnoreCase("false")) {
                    return Boolean.FALSE;
                }
                if (s.equalsIgnoreCase("null")) {
                    return JSONObject.EXPLICIT_NULL;
                }
                if ((b >= '0' && b <= '9') || b == '.' || b == '-' || b == '+') {
                    Label_0280: {
                        if (b == '0') {
                            Label_0268: {
                                if (s.length() > 2) {
                                    if (s.charAt(1) != 'x') {
                                        if (s.charAt(1) != 'X') {
                                            break Label_0268;
                                        }
                                    }
                                    try {
                                        return Integer.parseInt(s.substring(2), 16);
                                    }
                                    catch (final Exception ex) {
                                        break Label_0280;
                                    }
                                }
                                try {
                                    return Integer.parseInt(s, 8);
                                }
                                catch (final Exception ex2) {}
                            }
                        }
                        try {
                            return new Integer(s);
                        }
                        catch (final Exception e) {
                            try {
                                return new Long(s);
                            }
                            catch (final Exception f) {
                                try {
                                    return new Double(s);
                                }
                                catch (final Exception g) {
                                    return s;
                                }
                            }
                        }
                    }
                }
                return s;
            }
        }
    }
    
    protected JSONObject newJSONObject() throws JSONException {
        return new JSONObject(this);
    }
    
    protected JSONArray newJSONArray() throws JSONException {
        return new JSONArray(this);
    }
    
    public char skipTo(final char to) {
        final int index = this.myIndex;
        char c;
        do {
            c = this.next();
            if (c == '\0') {
                this.myIndex = index;
                return c;
            }
        } while (c != to);
        this.back();
        return c;
    }
    
    public void skipPast(final String to) {
        this.myIndex = this.mySource.indexOf(to, this.myIndex);
        if (this.myIndex < 0) {
            this.myIndex = this.mySource.length();
        }
        else {
            this.myIndex += to.length();
        }
    }
    
    public JSONException syntaxError(final String message) {
        return new JSONException(String.valueOf(message) + this.toString(), 0, this.myIndex);
    }
    
    @Override
    public String toString() {
        return " at character " + this.myIndex + " of " + this.mySource;
    }
}
