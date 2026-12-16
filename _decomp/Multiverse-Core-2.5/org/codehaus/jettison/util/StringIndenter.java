// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.jettison.util;

public class StringIndenter
{
    private String json;
    private int startTagIndex;
    private int endTagIndex;
    private int currentNumberOfIndents;
    private StringBuilder result;
    
    public String result() {
        try {
            this.indent();
        }
        catch (final RuntimeException re) {
            throw new RuntimeException("Problem here: " + this, re);
        }
        if (this.json == null) {
            return null;
        }
        final String resultString = this.result.toString();
        return (resultString == null) ? null : resultString.trim();
    }
    
    private void indent() {
        if (this.json == null) {
            return;
        }
        this.result = new StringBuilder();
        this.startTagIndex = -1;
        this.endTagIndex = -1;
        this.currentNumberOfIndents = 0;
        while (true) {
            this.startTagIndex = this.findStartTagIndex();
            if (this.startTagIndex == -1) {
                break;
            }
            if (instantIndent(this.json, this.startTagIndex)) {
                ++this.currentNumberOfIndents;
                this.printNewlineIndent(this.startTagIndex, this.startTagIndex + 1);
                this.endTagIndex = this.startTagIndex;
            }
            else if (instantUnindentTwoChars(this.json, this.startTagIndex)) {
                --this.currentNumberOfIndents;
                this.newlineIndent();
                this.printNewlineIndent(this.startTagIndex, this.startTagIndex + 2);
                this.endTagIndex = this.startTagIndex + 1;
            }
            else if (instantUnindent(this.json, this.startTagIndex)) {
                --this.currentNumberOfIndents;
                if (this.onNewline()) {
                    this.unindent();
                }
                else {
                    this.newlineIndent();
                }
                this.printNewlineIndent(this.startTagIndex, this.startTagIndex + 1);
                this.endTagIndex = this.startTagIndex;
            }
            else if (instantNewline(this.json, this.startTagIndex)) {
                this.printNewlineIndent(this.startTagIndex, this.startTagIndex + 1);
                this.endTagIndex = this.startTagIndex;
            }
            else {
                this.endTagIndex = this.findEndTagIndex();
                this.result.append(this.json, this.startTagIndex, this.endTagIndex + 1);
                if (this.endTagIndex >= this.json.length() - 1) {
                    continue;
                }
                final char nextChar = this.json.charAt(this.endTagIndex + 1);
                if (nextChar != ':') {
                    continue;
                }
                this.result.append(':');
                ++this.endTagIndex;
            }
        }
        if (this.endTagIndex != this.json.length() - 1) {
            this.result.append(this.json, this.endTagIndex + 1, this.json.length());
        }
    }
    
    private boolean onNewline() {
        for (int i = this.result.length() - 1; i >= 0; --i) {
            final char curChar = this.result.charAt();
            if (curChar == '\n') {
                return true;
            }
            if (!Character.isWhitespace(curChar)) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean instantIndent(final String json, final int index) {
        final char curChar = json.charAt(index);
        return curChar == '{' || curChar == '[';
    }
    
    private static boolean instantNewline(final String json, final int index) {
        final char curChar = json.charAt(index);
        return curChar == ',';
    }
    
    private static boolean instantUnindent(final String json, final int index) {
        final char curChar = json.charAt(index);
        return curChar == '}' || curChar == ']';
    }
    
    private static boolean instantUnindentTwoChars(final String json, final int index) {
        final char curChar = json.charAt(index);
        if (index == json.length() - 1) {
            return false;
        }
        final char nextchar = json.charAt(index + 1);
        return curChar == '}' && nextchar == ',';
    }
    
    private void printNewlineIndent(final int start, final int end) {
        this.result.append(this.json, start, end);
        this.newlineIndent();
    }
    
    private void newlineIndent() {
        this.result.append("\n").append(repeat("  ", this.currentNumberOfIndents));
    }
    
    private static String repeat(final String theString, final int times) {
        final StringBuilder result = new StringBuilder();
        for (int i = 0; i < times; ++i) {
            result.append(theString);
        }
        return result.toString();
    }
    
    private void unindent() {
        for (int i = 0; i < 2; ++i) {
            if (this.result.charAt() == ' ') {
                this.result.deleteCharAt(this.result.length() - 1);
            }
        }
    }
    
    private int findStartTagIndex() {
        return findNextStartTagIndex(this.json, this.endTagIndex + 1);
    }
    
    private int findEndTagIndex() {
        return findNextEndTagIndex(this.json, this.startTagIndex + 1);
    }
    
    private static int findNextStartTagIndex(final String json, final int startFrom) {
        for (int length = json.length(), i = startFrom; i < length; ++i) {
            final char curChar = json.charAt(i);
            if (!Character.isWhitespace(curChar)) {
                return i;
            }
        }
        return -1;
    }
    
    private static int findNextEndTagIndex(final String json, final int startFrom) {
        final int length = json.length();
        final boolean quotedString = json.charAt(startFrom - 1) == '\"';
        int ignoreSlashInIndex = -1;
        boolean afterSlash = false;
        for (int i = startFrom; i < length; ++i) {
            afterSlash = (i != ignoreSlashInIndex && i != startFrom && json.charAt(i - 1) == '\\');
            final char curChar = json.charAt(i);
            if (!afterSlash && curChar == '\\') {
                ignoreSlashInIndex = i + 2;
            }
            if (!quotedString) {
                if (curChar == ':' || Character.isWhitespace(curChar) || curChar == ']' || curChar == '}' || curChar == ',') {
                    return i - 1;
                }
            }
            else if (!afterSlash && curChar == '\"') {
                return i;
            }
        }
        return json.length() - 1;
    }
    
    public StringIndenter(final String theJson) {
        this.json = ((theJson == null) ? "" : theJson.trim());
    }
}
