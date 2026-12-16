// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.dataformat.yaml.util;

import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.util.Set;
import java.io.Serializable;

public abstract class StringQuotingChecker implements Serializable
{
    private static final long serialVersionUID = 1L;
    private static final Set<String> RESERVED_KEYWORDS;
    
    public abstract boolean needToQuoteName(final String p0);
    
    public abstract boolean needToQuoteValue(final String p0);
    
    protected boolean isReservedKeyword(final String value) {
        return value.length() == 0 || this._isReservedKeyword(value.charAt(0), value);
    }
    
    protected boolean _isReservedKeyword(final int firstChar, final String name) {
        switch (firstChar) {
            case 70:
            case 78:
            case 79:
            case 84:
            case 89:
            case 102:
            case 110:
            case 111:
            case 116:
            case 121: {
                return StringQuotingChecker.RESERVED_KEYWORDS.contains(name);
            }
            case 126: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    protected boolean looksLikeYAMLNumber(final String name) {
        return name.length() > 0 && this._looksLikeYAMLNumber(name.charAt(0), name);
    }
    
    protected boolean _looksLikeYAMLNumber(final int firstChar, final String name) {
        switch (firstChar) {
            case 43:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    protected boolean valueHasQuotableChar(final String inputStr) {
        for (int end = inputStr.length(), i = 0; i < end; ++i) {
            switch (inputStr.charAt(i)) {
                case ',':
                case '[':
                case ']':
                case '{':
                case '}': {
                    return true;
                }
                case '#': {
                    if (this.precededOnlyByBlank(inputStr, i)) {
                        return true;
                    }
                    break;
                }
                case ':': {
                    if (this.followedOnlyByBlank(inputStr, i)) {
                        return true;
                    }
                    break;
                }
            }
        }
        return false;
    }
    
    protected boolean precededOnlyByBlank(final String inputStr, final int offset) {
        return offset == 0 || this.isBlank(inputStr.charAt(offset - 1));
    }
    
    protected boolean followedOnlyByBlank(final String inputStr, final int offset) {
        return offset == inputStr.length() - 1 || this.isBlank(inputStr.charAt(offset + 1));
    }
    
    protected boolean isBlank(final char value) {
        return ' ' == value || '\t' == value;
    }
    
    protected boolean nameHasQuotableChar(final String inputStr) {
        for (int end = inputStr.length(), i = 0; i < end; ++i) {
            final int ch = inputStr.charAt(i);
            if (ch < 32) {
                return true;
            }
        }
        return false;
    }
    
    static {
        RESERVED_KEYWORDS = new HashSet<String>(Arrays.asList("false", "False", "FALSE", "n", "N", "no", "No", "NO", "null", "Null", "NULL", "on", "On", "ON", "off", "Off", "OFF", "true", "True", "TRUE", "y", "Y", "yes", "Yes", "YES"));
    }
    
    public static class Default extends StringQuotingChecker implements Serializable
    {
        private static final long serialVersionUID = 1L;
        private static final Default INSTANCE;
        
        public static Default instance() {
            return Default.INSTANCE;
        }
        
        @Override
        public boolean needToQuoteName(final String name) {
            return this.isReservedKeyword(name) || this.looksLikeYAMLNumber(name) || this.nameHasQuotableChar(name);
        }
        
        @Override
        public boolean needToQuoteValue(final String value) {
            return this.isReservedKeyword(value) || this.valueHasQuotableChar(value);
        }
        
        static {
            INSTANCE = new Default();
        }
    }
}
