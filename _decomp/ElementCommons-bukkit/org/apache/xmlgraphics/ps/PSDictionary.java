// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps;

import java.util.StringTokenizer;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;

public class PSDictionary extends HashMap
{
    private static final long serialVersionUID = 815367222496219197L;
    
    public static PSDictionary valueOf(final String str) throws PSDictionaryFormatException {
        return new Maker().parseDictionary(str);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof PSDictionary)) {
            return false;
        }
        final PSDictionary dictionaryObj = (PSDictionary)obj;
        if (dictionaryObj.size() != this.size()) {
            return false;
        }
        for (final Object e : this.entrySet()) {
            final Map.Entry entry = (Map.Entry)e;
            final String key = entry.getKey();
            if (!dictionaryObj.containsKey(key)) {
                return false;
            }
            if (!dictionaryObj.get(key).equals(entry.getValue())) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        int hashCode = 7;
        for (final Object value : this.values()) {
            hashCode += value.hashCode();
        }
        return hashCode;
    }
    
    @Override
    public String toString() {
        if (this.isEmpty()) {
            return "";
        }
        final StringBuffer sb = new StringBuffer("<<\n");
        for (final Object o : super.keySet()) {
            final String key = (String)o;
            sb.append("  " + key + " ");
            final Object obj = super.get(key);
            if (obj instanceof ArrayList) {
                final List array = (List)obj;
                final StringBuilder str = new StringBuilder("[");
                for (final Object element : array) {
                    str.append(element + " ");
                }
                String str2 = str.toString().trim();
                str2 += "]";
                sb.append(str2 + "\n");
            }
            else {
                sb.append(obj.toString() + "\n");
            }
        }
        sb.append(">>");
        return sb.toString();
    }
    
    private static class Maker
    {
        private static final String[][] BRACES;
        private static final int OPENING = 0;
        private static final int CLOSING = 1;
        private static final int DICTIONARY = 0;
        private static final int ARRAY = 1;
        private static final int PROCEDURE = 2;
        private static final int STRING = 3;
        
        protected Token nextToken(final String str, final int fromIndex) {
            Token t = null;
            for (int i = fromIndex; i < str.length(); ++i) {
                final boolean isWhitespace = Character.isWhitespace(str.charAt(i));
                if (t == null && !isWhitespace) {
                    t = new Token();
                    t.startIndex = i;
                }
                else if (t != null && isWhitespace) {
                    t.endIndex = i;
                    break;
                }
            }
            if (t != null) {
                if (t.endIndex == -1) {
                    t.endIndex = str.length();
                }
                t.value = str.substring(t.startIndex, t.endIndex);
            }
            return t;
        }
        
        private int indexOfMatchingBrace(final String str, final String[] braces, int fromIndex) throws PSDictionaryFormatException {
            final int len = str.length();
            if (braces.length != 2) {
                throw new PSDictionaryFormatException("Wrong number of braces");
            }
            int openCnt = 0;
            int closeCnt = 0;
            while (fromIndex < len) {
                if (str.startsWith(braces[0], fromIndex)) {
                    ++openCnt;
                }
                else if (str.startsWith(braces[1], fromIndex)) {
                    ++closeCnt;
                    if (openCnt > 0 && openCnt == closeCnt) {
                        return fromIndex;
                    }
                }
                ++fromIndex;
            }
            return -1;
        }
        
        private String stripBraces(String str, final String[] braces) throws PSDictionaryFormatException {
            final int firstIndex = str.indexOf(braces[0]);
            if (firstIndex == -1) {
                throw new PSDictionaryFormatException("Failed to find opening parameter '" + braces[0] + "");
            }
            final int lastIndex = this.indexOfMatchingBrace(str, braces, firstIndex);
            if (lastIndex == -1) {
                throw new PSDictionaryFormatException("Failed to find matching closing parameter '" + braces[1] + "'");
            }
            final int braceLen = braces[0].length();
            str = str.substring(firstIndex + braceLen, lastIndex).trim();
            return str;
        }
        
        public PSDictionary parseDictionary(String str) throws PSDictionaryFormatException {
            final PSDictionary dictionary = new PSDictionary();
            str = this.stripBraces(str.trim(), Maker.BRACES[0]);
            Token keyToken;
            Token valueToken;
            for (int len = str.length(), currIndex = 0; (keyToken = this.nextToken(str, currIndex)) != null && currIndex <= len; currIndex = valueToken.endIndex + 1) {
                if (keyToken.value == null) {
                    throw new PSDictionaryFormatException("Failed to parse object key");
                }
                valueToken = this.nextToken(str, keyToken.endIndex + 1);
                String[] braces = null;
                for (final String[] brace : Maker.BRACES) {
                    if (valueToken.value.startsWith(brace[0])) {
                        braces = brace;
                        break;
                    }
                }
                Object obj = null;
                if (braces != null) {
                    valueToken.endIndex = this.indexOfMatchingBrace(str, braces, valueToken.startIndex) + braces[0].length();
                    if (valueToken.endIndex < 0) {
                        throw new PSDictionaryFormatException("Closing value brace '" + braces[1] + "' not found for key '" + keyToken.value + "'");
                    }
                    valueToken.value = str.substring(valueToken.startIndex, valueToken.endIndex);
                }
                if (braces == null || braces == Maker.BRACES[2] || braces == Maker.BRACES[3]) {
                    obj = valueToken.value;
                }
                else if (Maker.BRACES[1] == braces) {
                    final List objList = new ArrayList();
                    final String objString = this.stripBraces(valueToken.value, braces);
                    final StringTokenizer tokenizer = new StringTokenizer(objString, ",");
                    while (tokenizer.hasMoreTokens()) {
                        objList.add(tokenizer.nextToken());
                    }
                    obj = objList;
                }
                else if (Maker.BRACES[0] == braces) {
                    obj = this.parseDictionary(valueToken.value);
                }
                dictionary.put(keyToken.value, obj);
            }
            return dictionary;
        }
        
        static {
            BRACES = new String[][] { { "<<", ">>" }, { "[", "]" }, { "{", "}" }, { "(", ")" } };
        }
        
        private static class Token
        {
            private int startIndex;
            private int endIndex;
            private String value;
            
            private Token() {
                this.startIndex = -1;
                this.endIndex = -1;
            }
        }
    }
}
