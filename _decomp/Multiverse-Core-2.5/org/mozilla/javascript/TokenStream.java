// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.io.IOException;
import java.io.Reader;

class TokenStream
{
    private static final int EOF_CHAR = -1;
    private static final char BYTE_ORDER_MARK = '\ufeff';
    private boolean dirtyLine;
    String regExpFlags;
    private String string;
    private double number;
    private boolean isBinary;
    private boolean isOldOctal;
    private boolean isOctal;
    private boolean isHex;
    private int quoteChar;
    private char[] stringBuffer;
    private int stringBufferTop;
    private ObjToIntMap allStrings;
    private final int[] ungetBuffer;
    private int ungetCursor;
    private boolean hitEOF;
    private int lineStart;
    private int lineEndChar;
    int lineno;
    private String sourceString;
    private Reader sourceReader;
    private char[] sourceBuffer;
    private int sourceEnd;
    int sourceCursor;
    int cursor;
    int tokenBeg;
    int tokenEnd;
    Token.CommentType commentType;
    private boolean xmlIsAttribute;
    private boolean xmlIsTagContent;
    private int xmlOpenTagsCount;
    private Parser parser;
    private String commentPrefix;
    private int commentCursor;
    
    TokenStream(final Parser parser, final Reader sourceReader, final String sourceString, final int lineno) {
        this.string = "";
        this.stringBuffer = new char[128];
        this.allStrings = new ObjToIntMap(50);
        this.ungetBuffer = new int[3];
        this.hitEOF = false;
        this.lineStart = 0;
        this.lineEndChar = -1;
        this.commentPrefix = "";
        this.commentCursor = -1;
        this.parser = parser;
        this.lineno = lineno;
        if (sourceReader != null) {
            if (sourceString != null) {
                Kit.codeBug();
            }
            this.sourceReader = sourceReader;
            this.sourceBuffer = new char[512];
            this.sourceEnd = 0;
        }
        else {
            if (sourceString == null) {
                Kit.codeBug();
            }
            this.sourceString = sourceString;
            this.sourceEnd = sourceString.length();
        }
        final int n = 0;
        this.cursor = n;
        this.sourceCursor = n;
    }
    
    String tokenToString(final int token) {
        return "";
    }
    
    static boolean isKeyword(final String s, final int version, final boolean isStrict) {
        return stringToKeyword(s, version, isStrict) != 0;
    }
    
    private static int stringToKeyword(final String name, final int version, final boolean isStrict) {
        if (version < 200) {
            return stringToKeywordForJS(name);
        }
        return stringToKeywordForES(name, isStrict);
    }
    
    private static int stringToKeywordForJS(final String name) {
        final int Id_break = 121;
        final int Id_case = 116;
        final int Id_continue = 122;
        final int Id_default = 117;
        final int Id_delete = 31;
        final int Id_do = 119;
        final int Id_else = 114;
        final int Id_export = 128;
        final int Id_false = 44;
        final int Id_for = 120;
        final int Id_function = 110;
        final int Id_if = 113;
        final int Id_in = 52;
        final int Id_let = 154;
        final int Id_new = 30;
        final int Id_null = 42;
        final int Id_return = 4;
        final int Id_switch = 115;
        final int Id_this = 43;
        final int Id_true = 45;
        final int Id_typeof = 32;
        final int Id_var = 123;
        final int Id_void = 127;
        final int Id_while = 118;
        final int Id_with = 124;
        final int Id_yield = 73;
        final int Id_abstract = 128;
        final int Id_boolean = 128;
        final int Id_byte = 128;
        final int Id_catch = 125;
        final int Id_char = 128;
        final int Id_class = 128;
        final int Id_const = 155;
        final int Id_debugger = 161;
        final int Id_double = 128;
        final int Id_enum = 128;
        final int Id_extends = 128;
        final int Id_final = 128;
        final int Id_finally = 126;
        final int Id_float = 128;
        final int Id_goto = 128;
        final int Id_implements = 128;
        final int Id_import = 128;
        final int Id_instanceof = 53;
        final int Id_int = 128;
        final int Id_interface = 128;
        final int Id_long = 128;
        final int Id_native = 128;
        final int Id_package = 128;
        final int Id_private = 128;
        final int Id_protected = 128;
        final int Id_public = 128;
        final int Id_short = 128;
        final int Id_static = 128;
        final int Id_super = 128;
        final int Id_synchronized = 128;
        final int Id_throw = 50;
        final int Id_throws = 128;
        final int Id_transient = 128;
        final int Id_try = 82;
        final int Id_volatile = 128;
        final String s = name;
        int id = 0;
        String X = null;
        Label_2073: {
            Label_2048: {
                switch (s.length()) {
                    case 2: {
                        final int c = s.charAt(1);
                        if (c == 102) {
                            if (s.charAt(0) == 'i') {
                                id = 113;
                                break Label_2073;
                            }
                            break;
                        }
                        else if (c == 110) {
                            if (s.charAt(0) == 'i') {
                                id = 52;
                                break Label_2073;
                            }
                            break;
                        }
                        else {
                            if (c == 111 && s.charAt(0) == 'd') {
                                id = 119;
                                break Label_2073;
                            }
                            break;
                        }
                        break;
                    }
                    case 3: {
                        switch (s.charAt(0)) {
                            case 'f': {
                                if (s.charAt(2) == 'r' && s.charAt(1) == 'o') {
                                    id = 120;
                                    break Label_2073;
                                }
                                break Label_2048;
                            }
                            case 'i': {
                                if (s.charAt(2) == 't' && s.charAt(1) == 'n') {
                                    id = 128;
                                    break Label_2073;
                                }
                                break Label_2048;
                            }
                            case 'l': {
                                if (s.charAt(2) == 't' && s.charAt(1) == 'e') {
                                    id = 154;
                                    break Label_2073;
                                }
                                break Label_2048;
                            }
                            case 'n': {
                                if (s.charAt(2) == 'w' && s.charAt(1) == 'e') {
                                    id = 30;
                                    break Label_2073;
                                }
                                break Label_2048;
                            }
                            case 't': {
                                if (s.charAt(2) == 'y' && s.charAt(1) == 'r') {
                                    id = 82;
                                    break Label_2073;
                                }
                                break Label_2048;
                            }
                            case 'v': {
                                if (s.charAt(2) == 'r' && s.charAt(1) == 'a') {
                                    id = 123;
                                    break Label_2073;
                                }
                                break Label_2048;
                            }
                            default: {
                                break Label_2048;
                            }
                        }
                        break;
                    }
                    case 4: {
                        switch (s.charAt(0)) {
                            case 'b': {
                                X = "byte";
                                id = 128;
                                break Label_2048;
                            }
                            case 'c': {
                                final int c = s.charAt(3);
                                if (c == 101) {
                                    if (s.charAt(2) == 's' && s.charAt(1) == 'a') {
                                        id = 116;
                                        break Label_2073;
                                    }
                                    break Label_2048;
                                }
                                else {
                                    if (c == 114 && s.charAt(2) == 'a' && s.charAt(1) == 'h') {
                                        id = 128;
                                        break Label_2073;
                                    }
                                    break Label_2048;
                                }
                                break;
                            }
                            case 'e': {
                                final int c = s.charAt(3);
                                if (c == 101) {
                                    if (s.charAt(2) == 's' && s.charAt(1) == 'l') {
                                        id = 114;
                                        break Label_2073;
                                    }
                                    break Label_2048;
                                }
                                else {
                                    if (c == 109 && s.charAt(2) == 'u' && s.charAt(1) == 'n') {
                                        id = 128;
                                        break Label_2073;
                                    }
                                    break Label_2048;
                                }
                                break;
                            }
                            case 'g': {
                                X = "goto";
                                id = 128;
                                break Label_2048;
                            }
                            case 'l': {
                                X = "long";
                                id = 128;
                                break Label_2048;
                            }
                            case 'n': {
                                X = "null";
                                id = 42;
                                break Label_2048;
                            }
                            case 't': {
                                final int c = s.charAt(3);
                                if (c == 101) {
                                    if (s.charAt(2) == 'u' && s.charAt(1) == 'r') {
                                        id = 45;
                                        break Label_2073;
                                    }
                                    break Label_2048;
                                }
                                else {
                                    if (c == 115 && s.charAt(2) == 'i' && s.charAt(1) == 'h') {
                                        id = 43;
                                        break Label_2073;
                                    }
                                    break Label_2048;
                                }
                                break;
                            }
                            case 'v': {
                                X = "void";
                                id = 127;
                                break Label_2048;
                            }
                            case 'w': {
                                X = "with";
                                id = 124;
                                break Label_2048;
                            }
                            default: {
                                break Label_2048;
                            }
                        }
                        break;
                    }
                    case 5: {
                        switch (s.charAt(2)) {
                            case 'a': {
                                X = "class";
                                id = 128;
                                break Label_2048;
                            }
                            case 'e': {
                                final int c = s.charAt(0);
                                if (c == 98) {
                                    X = "break";
                                    id = 121;
                                    break Label_2048;
                                }
                                if (c == 121) {
                                    X = "yield";
                                    id = 73;
                                    break Label_2048;
                                }
                                break Label_2048;
                            }
                            case 'i': {
                                X = "while";
                                id = 118;
                                break Label_2048;
                            }
                            case 'l': {
                                X = "false";
                                id = 44;
                                break Label_2048;
                            }
                            case 'n': {
                                final int c = s.charAt(0);
                                if (c == 99) {
                                    X = "const";
                                    id = 155;
                                    break Label_2048;
                                }
                                if (c == 102) {
                                    X = "final";
                                    id = 128;
                                    break Label_2048;
                                }
                                break Label_2048;
                            }
                            case 'o': {
                                final int c = s.charAt(0);
                                if (c == 102) {
                                    X = "float";
                                    id = 128;
                                    break Label_2048;
                                }
                                if (c == 115) {
                                    X = "short";
                                    id = 128;
                                    break Label_2048;
                                }
                                break Label_2048;
                            }
                            case 'p': {
                                X = "super";
                                id = 128;
                                break Label_2048;
                            }
                            case 'r': {
                                X = "throw";
                                id = 50;
                                break Label_2048;
                            }
                            case 't': {
                                X = "catch";
                                id = 125;
                                break Label_2048;
                            }
                            default: {
                                break Label_2048;
                            }
                        }
                        break;
                    }
                    case 6: {
                        switch (s.charAt(1)) {
                            case 'a': {
                                X = "native";
                                id = 128;
                                break Label_2048;
                            }
                            case 'e': {
                                final int c = s.charAt(0);
                                if (c == 100) {
                                    X = "delete";
                                    id = 31;
                                    break Label_2048;
                                }
                                if (c == 114) {
                                    X = "return";
                                    id = 4;
                                    break Label_2048;
                                }
                                break Label_2048;
                            }
                            case 'h': {
                                X = "throws";
                                id = 128;
                                break Label_2048;
                            }
                            case 'm': {
                                X = "import";
                                id = 128;
                                break Label_2048;
                            }
                            case 'o': {
                                X = "double";
                                id = 128;
                                break Label_2048;
                            }
                            case 't': {
                                X = "static";
                                id = 128;
                                break Label_2048;
                            }
                            case 'u': {
                                X = "public";
                                id = 128;
                                break Label_2048;
                            }
                            case 'w': {
                                X = "switch";
                                id = 115;
                                break Label_2048;
                            }
                            case 'x': {
                                X = "export";
                                id = 128;
                                break Label_2048;
                            }
                            case 'y': {
                                X = "typeof";
                                id = 32;
                                break Label_2048;
                            }
                            default: {
                                break Label_2048;
                            }
                        }
                        break;
                    }
                    case 7: {
                        switch (s.charAt(1)) {
                            case 'a': {
                                X = "package";
                                id = 128;
                                break Label_2048;
                            }
                            case 'e': {
                                X = "default";
                                id = 117;
                                break Label_2048;
                            }
                            case 'i': {
                                X = "finally";
                                id = 126;
                                break Label_2048;
                            }
                            case 'o': {
                                X = "boolean";
                                id = 128;
                                break Label_2048;
                            }
                            case 'r': {
                                X = "private";
                                id = 128;
                                break Label_2048;
                            }
                            case 'x': {
                                X = "extends";
                                id = 128;
                                break Label_2048;
                            }
                            default: {
                                break Label_2048;
                            }
                        }
                        break;
                    }
                    case 8: {
                        switch (s.charAt(0)) {
                            case 'a': {
                                X = "abstract";
                                id = 128;
                                break Label_2048;
                            }
                            case 'c': {
                                X = "continue";
                                id = 122;
                                break Label_2048;
                            }
                            case 'd': {
                                X = "debugger";
                                id = 161;
                                break Label_2048;
                            }
                            case 'f': {
                                X = "function";
                                id = 110;
                                break Label_2048;
                            }
                            case 'v': {
                                X = "volatile";
                                id = 128;
                                break Label_2048;
                            }
                            default: {
                                break Label_2048;
                            }
                        }
                        break;
                    }
                    case 9: {
                        final int c = s.charAt(0);
                        if (c == 105) {
                            X = "interface";
                            id = 128;
                            break;
                        }
                        if (c == 112) {
                            X = "protected";
                            id = 128;
                            break;
                        }
                        if (c == 116) {
                            X = "transient";
                            id = 128;
                            break;
                        }
                        break;
                    }
                    case 10: {
                        final int c = s.charAt(1);
                        if (c == 109) {
                            X = "implements";
                            id = 128;
                            break;
                        }
                        if (c == 110) {
                            X = "instanceof";
                            id = 53;
                            break;
                        }
                        break;
                    }
                    case 12: {
                        X = "synchronized";
                        id = 128;
                        break;
                    }
                }
            }
            if (X != null && X != s && !X.equals(s)) {
                id = 0;
            }
        }
        if (id == 0) {
            return 0;
        }
        return id & 0xFF;
    }
    
    private static int stringToKeywordForES(final String name, final boolean isStrict) {
        final int Id_break = 121;
        final int Id_case = 116;
        final int Id_catch = 125;
        final int Id_class = 128;
        final int Id_const = 155;
        final int Id_continue = 122;
        final int Id_debugger = 161;
        final int Id_default = 117;
        final int Id_delete = 31;
        final int Id_do = 119;
        final int Id_else = 114;
        final int Id_export = 128;
        final int Id_extends = 128;
        final int Id_finally = 126;
        final int Id_for = 120;
        final int Id_function = 110;
        final int Id_if = 113;
        final int Id_import = 128;
        final int Id_in = 52;
        final int Id_instanceof = 53;
        final int Id_new = 30;
        final int Id_return = 4;
        final int Id_super = 128;
        final int Id_switch = 115;
        final int Id_this = 43;
        final int Id_throw = 50;
        final int Id_try = 82;
        final int Id_typeof = 32;
        final int Id_var = 123;
        final int Id_void = 127;
        final int Id_while = 118;
        final int Id_with = 124;
        final int Id_yield = 73;
        final int Id_await = 128;
        final int Id_enum = 128;
        final int Id_implements = 128;
        final int Id_interface = 128;
        final int Id_package = 128;
        final int Id_private = 128;
        final int Id_protected = 128;
        final int Id_public = 128;
        final int Id_false = 44;
        final int Id_null = 42;
        final int Id_true = 45;
        final int Id_let = 154;
        final int Id_static = 128;
        final String s = name;
        int id = 0;
        String X = null;
        Label_1638: {
            Label_1613: {
                switch (s.length()) {
                    case 2: {
                        final int c = s.charAt(1);
                        if (c == 102) {
                            if (s.charAt(0) == 'i') {
                                id = 113;
                                break Label_1638;
                            }
                            break;
                        }
                        else if (c == 110) {
                            if (s.charAt(0) == 'i') {
                                id = 52;
                                break Label_1638;
                            }
                            break;
                        }
                        else {
                            if (c == 111 && s.charAt(0) == 'd') {
                                id = 119;
                                break Label_1638;
                            }
                            break;
                        }
                        break;
                    }
                    case 3: {
                        switch (s.charAt(0)) {
                            case 'f': {
                                if (s.charAt(2) == 'r' && s.charAt(1) == 'o') {
                                    id = 120;
                                    break Label_1638;
                                }
                                break Label_1613;
                            }
                            case 'l': {
                                if (s.charAt(2) == 't' && s.charAt(1) == 'e') {
                                    id = 154;
                                    break Label_1638;
                                }
                                break Label_1613;
                            }
                            case 'n': {
                                if (s.charAt(2) == 'w' && s.charAt(1) == 'e') {
                                    id = 30;
                                    break Label_1638;
                                }
                                break Label_1613;
                            }
                            case 't': {
                                if (s.charAt(2) == 'y' && s.charAt(1) == 'r') {
                                    id = 82;
                                    break Label_1638;
                                }
                                break Label_1613;
                            }
                            case 'v': {
                                if (s.charAt(2) == 'r' && s.charAt(1) == 'a') {
                                    id = 123;
                                    break Label_1638;
                                }
                                break Label_1613;
                            }
                            default: {
                                break Label_1613;
                            }
                        }
                        break;
                    }
                    case 4: {
                        switch (s.charAt(0)) {
                            case 'c': {
                                final int c = s.charAt(3);
                                if (c == 101 && s.charAt(2) == 's' && s.charAt(1) == 'a') {
                                    id = 116;
                                    break Label_1638;
                                }
                                break Label_1613;
                            }
                            case 'e': {
                                final int c = s.charAt(3);
                                if (c == 101) {
                                    if (s.charAt(2) == 's' && s.charAt(1) == 'l') {
                                        id = 114;
                                        break Label_1638;
                                    }
                                    break Label_1613;
                                }
                                else {
                                    if (c == 109 && s.charAt(2) == 'u' && s.charAt(1) == 'n') {
                                        id = 128;
                                        break Label_1638;
                                    }
                                    break Label_1613;
                                }
                                break;
                            }
                            case 'n': {
                                X = "null";
                                id = 42;
                                break Label_1613;
                            }
                            case 't': {
                                final int c = s.charAt(3);
                                if (c == 101) {
                                    if (s.charAt(2) == 'u' && s.charAt(1) == 'r') {
                                        id = 45;
                                        break Label_1638;
                                    }
                                    break Label_1613;
                                }
                                else {
                                    if (c == 115 && s.charAt(2) == 'i' && s.charAt(1) == 'h') {
                                        id = 43;
                                        break Label_1638;
                                    }
                                    break Label_1613;
                                }
                                break;
                            }
                            case 'v': {
                                X = "void";
                                id = 127;
                                break Label_1613;
                            }
                            case 'w': {
                                X = "with";
                                id = 124;
                                break Label_1613;
                            }
                            default: {
                                break Label_1613;
                            }
                        }
                        break;
                    }
                    case 5: {
                        switch (s.charAt(2)) {
                            case 'a': {
                                final int c = s.charAt(0);
                                if (c == 99) {
                                    X = "class";
                                    id = 128;
                                    break Label_1613;
                                }
                                if (c == 97) {
                                    X = "await";
                                    id = 128;
                                    break Label_1613;
                                }
                                break Label_1613;
                            }
                            case 'e': {
                                final int c = s.charAt(0);
                                if (c == 98) {
                                    X = "break";
                                    id = 121;
                                    break Label_1613;
                                }
                                if (c == 121) {
                                    X = "yield";
                                    id = 73;
                                    break Label_1613;
                                }
                                break Label_1613;
                            }
                            case 'i': {
                                X = "while";
                                id = 118;
                                break Label_1613;
                            }
                            case 'l': {
                                X = "false";
                                id = 44;
                                break Label_1613;
                            }
                            case 'n': {
                                X = "const";
                                id = 155;
                                break Label_1613;
                            }
                            case 'p': {
                                X = "super";
                                id = 128;
                                break Label_1613;
                            }
                            case 'r': {
                                X = "throw";
                                id = 50;
                                break Label_1613;
                            }
                            case 't': {
                                X = "catch";
                                id = 125;
                                break Label_1613;
                            }
                            default: {
                                break Label_1613;
                            }
                        }
                        break;
                    }
                    case 6: {
                        switch (s.charAt(1)) {
                            case 'e': {
                                final int c = s.charAt(0);
                                if (c == 100) {
                                    X = "delete";
                                    id = 31;
                                    break Label_1613;
                                }
                                if (c == 114) {
                                    X = "return";
                                    id = 4;
                                    break Label_1613;
                                }
                                break Label_1613;
                            }
                            case 'm': {
                                X = "import";
                                id = 128;
                                break Label_1613;
                            }
                            case 't': {
                                if (isStrict) {
                                    X = "static";
                                    id = 128;
                                    break Label_1613;
                                }
                            }
                            case 'u': {
                                if (isStrict) {
                                    X = "public";
                                    id = 128;
                                    break Label_1613;
                                }
                            }
                            case 'w': {
                                X = "switch";
                                id = 115;
                                break Label_1613;
                            }
                            case 'x': {
                                X = "export";
                                id = 128;
                                break Label_1613;
                            }
                            case 'y': {
                                X = "typeof";
                                id = 32;
                                break Label_1613;
                            }
                            default: {
                                break Label_1613;
                            }
                        }
                        break;
                    }
                    case 7: {
                        switch (s.charAt(1)) {
                            case 'a': {
                                if (isStrict) {
                                    X = "package";
                                    id = 128;
                                    break Label_1613;
                                }
                            }
                            case 'e': {
                                X = "default";
                                id = 117;
                                break Label_1613;
                            }
                            case 'i': {
                                X = "finally";
                                id = 126;
                                break Label_1613;
                            }
                            case 'r': {
                                if (isStrict) {
                                    X = "private";
                                    id = 128;
                                    break Label_1613;
                                }
                            }
                            case 'x': {
                                X = "extends";
                                id = 128;
                                break Label_1613;
                            }
                            default: {
                                break Label_1613;
                            }
                        }
                        break;
                    }
                    case 8: {
                        switch (s.charAt(0)) {
                            case 'c': {
                                X = "continue";
                                id = 122;
                                break Label_1613;
                            }
                            case 'd': {
                                X = "debugger";
                                id = 161;
                                break Label_1613;
                            }
                            case 'f': {
                                X = "function";
                                id = 110;
                                break Label_1613;
                            }
                            default: {
                                break Label_1613;
                            }
                        }
                        break;
                    }
                    case 9: {
                        final int c = s.charAt(0);
                        if (c == 105 && isStrict) {
                            X = "interface";
                            id = 128;
                            break;
                        }
                        if (c == 112 && isStrict) {
                            X = "protected";
                            id = 128;
                            break;
                        }
                        break;
                    }
                    case 10: {
                        final int c = s.charAt(1);
                        if (c == 109 && isStrict) {
                            X = "implements";
                            id = 128;
                            break;
                        }
                        if (c == 110) {
                            X = "instanceof";
                            id = 53;
                            break;
                        }
                        break;
                    }
                }
            }
            if (X != null && X != s && !X.equals(s)) {
                id = 0;
            }
        }
        if (id == 0) {
            return 0;
        }
        return id & 0xFF;
    }
    
    final String getSourceString() {
        return this.sourceString;
    }
    
    final int getLineno() {
        return this.lineno;
    }
    
    final String getString() {
        return this.string;
    }
    
    final char getQuoteChar() {
        return (char)this.quoteChar;
    }
    
    final double getNumber() {
        return this.number;
    }
    
    final boolean isNumberBinary() {
        return this.isBinary;
    }
    
    final boolean isNumberOldOctal() {
        return this.isOldOctal;
    }
    
    final boolean isNumberOctal() {
        return this.isOctal;
    }
    
    final boolean isNumberHex() {
        return this.isHex;
    }
    
    final boolean eof() {
        return this.hitEOF;
    }
    
    final int getToken() throws IOException {
        int c;
        do {
            c = this.getChar();
            if (c == -1) {
                this.tokenBeg = this.cursor - 1;
                this.tokenEnd = this.cursor;
                return 0;
            }
            if (c == 10) {
                this.dirtyLine = false;
                this.tokenBeg = this.cursor - 1;
                this.tokenEnd = this.cursor;
                return 1;
            }
        } while (isJSSpace(c));
        if (c != 45) {
            this.dirtyLine = true;
        }
        this.tokenBeg = this.cursor - 1;
        this.tokenEnd = this.cursor;
        if (c == 64) {
            return 148;
        }
        boolean isUnicodeEscapeStart = false;
        boolean identifierStart;
        if (c == 92) {
            c = this.getChar();
            if (c == 117) {
                identifierStart = true;
                isUnicodeEscapeStart = true;
                this.stringBufferTop = 0;
            }
            else {
                identifierStart = false;
                this.ungetChar(c);
                c = 92;
            }
        }
        else {
            identifierStart = Character.isJavaIdentifierStart((char)c);
            if (identifierStart) {
                this.stringBufferTop = 0;
                this.addToString(c);
            }
        }
        if (identifierStart) {
            boolean containsEscape = isUnicodeEscapeStart;
            while (true) {
                if (isUnicodeEscapeStart) {
                    int escapeVal = 0;
                    for (int i = 0; i != 4; ++i) {
                        c = this.getChar();
                        escapeVal = Kit.xDigitToInt(c, escapeVal);
                        if (escapeVal < 0) {
                            break;
                        }
                    }
                    if (escapeVal < 0) {
                        this.parser.addError("msg.invalid.escape");
                        return -1;
                    }
                    this.addToString(escapeVal);
                    isUnicodeEscapeStart = false;
                }
                else {
                    c = this.getChar();
                    if (c == 92) {
                        c = this.getChar();
                        if (c != 117) {
                            this.parser.addError("msg.illegal.character");
                            return -1;
                        }
                        isUnicodeEscapeStart = true;
                        containsEscape = true;
                    }
                    else {
                        if (c == -1 || c == 65279 || !Character.isJavaIdentifierPart((char)c)) {
                            this.ungetChar(c);
                            String str = this.getStringFromBuffer();
                            if (!containsEscape) {
                                int result = stringToKeyword(str, this.parser.compilerEnv.getLanguageVersion(), this.parser.inUseStrictDirective());
                                if (result != 0) {
                                    if ((result == 154 || result == 73) && this.parser.compilerEnv.getLanguageVersion() < 170) {
                                        this.string = ((result == 154) ? "let" : "yield");
                                        result = 39;
                                    }
                                    this.string = (String)this.allStrings.intern(str);
                                    if (result != 128) {
                                        return result;
                                    }
                                    if (this.parser.compilerEnv.getLanguageVersion() >= 200) {
                                        return result;
                                    }
                                    if (!this.parser.compilerEnv.isReservedKeywordAsIdentifier()) {
                                        return result;
                                    }
                                }
                            }
                            else if (isKeyword(str, this.parser.compilerEnv.getLanguageVersion(), this.parser.inUseStrictDirective())) {
                                str = this.convertLastCharToHex(str);
                            }
                            this.string = (String)this.allStrings.intern(str);
                            return 39;
                        }
                        this.addToString(c);
                    }
                }
            }
        }
        else if (isDigit(c) || (c == 46 && isDigit(this.peekChar()))) {
            this.stringBufferTop = 0;
            int base = 10;
            final boolean b = false;
            this.isBinary = b;
            this.isOctal = b;
            this.isOldOctal = b;
            this.isHex = b;
            final boolean es6 = this.parser.compilerEnv.getLanguageVersion() >= 200;
            if (c == 48) {
                c = this.getChar();
                if (c == 120 || c == 88) {
                    base = 16;
                    this.isHex = true;
                    c = this.getChar();
                }
                else if (es6 && (c == 111 || c == 79)) {
                    base = 8;
                    this.isOctal = true;
                    c = this.getChar();
                }
                else if (es6 && (c == 98 || c == 66)) {
                    base = 2;
                    this.isBinary = true;
                    c = this.getChar();
                }
                else if (isDigit(c)) {
                    base = 8;
                    this.isOldOctal = true;
                }
                else {
                    this.addToString(48);
                }
            }
            boolean isEmpty = true;
            if (base == 16) {
                while (Kit.xDigitToInt(c, 0) >= 0) {
                    this.addToString(c);
                    c = this.getChar();
                    isEmpty = false;
                }
            }
            else {
                while (48 <= c && c <= 57) {
                    if (base == 8 && c >= 56) {
                        if (!this.isOldOctal) {
                            this.parser.addError("msg.caught.nfe");
                            return -1;
                        }
                        this.parser.addWarning("msg.bad.octal.literal", (c == 56) ? "8" : "9");
                        base = 10;
                    }
                    else if (base == 2 && c >= 50) {
                        this.parser.addError("msg.caught.nfe");
                        return -1;
                    }
                    this.addToString(c);
                    c = this.getChar();
                    isEmpty = false;
                }
            }
            if (isEmpty && (this.isBinary || this.isOctal || this.isHex)) {
                this.parser.addError("msg.caught.nfe");
                return -1;
            }
            boolean isInteger = true;
            if (base == 10 && (c == 46 || c == 101 || c == 69)) {
                isInteger = false;
                if (c == 46) {
                    do {
                        this.addToString(c);
                        c = this.getChar();
                    } while (isDigit(c));
                }
                if (c == 101 || c == 69) {
                    this.addToString(c);
                    c = this.getChar();
                    if (c == 43 || c == 45) {
                        this.addToString(c);
                        c = this.getChar();
                    }
                    if (!isDigit(c)) {
                        this.parser.addError("msg.missing.exponent");
                        return -1;
                    }
                    do {
                        this.addToString(c);
                        c = this.getChar();
                    } while (isDigit(c));
                }
            }
            this.ungetChar(c);
            final String numString = this.getStringFromBuffer();
            this.string = numString;
            double dval = 0.0;
            Label_1127: {
                if (base == 10 && !isInteger) {
                    try {
                        dval = Double.parseDouble(numString);
                        break Label_1127;
                    }
                    catch (final NumberFormatException ex) {
                        this.parser.addError("msg.caught.nfe");
                        return -1;
                    }
                }
                dval = ScriptRuntime.stringToNumber(numString, 0, base);
            }
            this.number = dval;
            return 40;
        }
        else {
            if (c == 34 || c == 39) {
                this.quoteChar = c;
                this.stringBufferTop = 0;
                c = this.getChar(false);
            Label_1583:
                while (c != this.quoteChar) {
                    if (c == 10 || c == -1) {
                        this.ungetChar(c);
                        this.tokenEnd = this.cursor;
                        this.parser.addError("msg.unterminated.string.lit");
                        return -1;
                    }
                    if (c == 92) {
                        c = this.getChar();
                        switch (c) {
                            case 98: {
                                c = 8;
                                break;
                            }
                            case 102: {
                                c = 12;
                                break;
                            }
                            case 110: {
                                c = 10;
                                break;
                            }
                            case 114: {
                                c = 13;
                                break;
                            }
                            case 116: {
                                c = 9;
                                break;
                            }
                            case 118: {
                                c = 11;
                                break;
                            }
                            case 117: {
                                final int escapeStart = this.stringBufferTop;
                                this.addToString(117);
                                int escapeVal2 = 0;
                                for (int i = 0; i != 4; ++i) {
                                    c = this.getChar();
                                    escapeVal2 = Kit.xDigitToInt(c, escapeVal2);
                                    if (escapeVal2 < 0) {
                                        continue Label_1583;
                                    }
                                    this.addToString(c);
                                }
                                this.stringBufferTop = escapeStart;
                                c = escapeVal2;
                                break;
                            }
                            case 120: {
                                c = this.getChar();
                                int escapeVal2 = Kit.xDigitToInt(c, 0);
                                if (escapeVal2 < 0) {
                                    this.addToString(120);
                                    continue;
                                }
                                final int c2 = c;
                                c = this.getChar();
                                escapeVal2 = Kit.xDigitToInt(c, escapeVal2);
                                if (escapeVal2 < 0) {
                                    this.addToString(120);
                                    this.addToString(c2);
                                    continue;
                                }
                                c = escapeVal2;
                                break;
                            }
                            case 10: {
                                c = this.getChar();
                                continue;
                            }
                            default: {
                                if (48 <= c && c < 56) {
                                    int val = c - 48;
                                    c = this.getChar();
                                    if (48 <= c && c < 56) {
                                        val = 8 * val + c - 48;
                                        c = this.getChar();
                                        if (48 <= c && c < 56 && val <= 31) {
                                            val = 8 * val + c - 48;
                                            c = this.getChar();
                                        }
                                    }
                                    this.ungetChar(c);
                                    c = val;
                                    break;
                                }
                                break;
                            }
                        }
                    }
                    this.addToString(c);
                    c = this.getChar(false);
                }
                final String str2 = this.getStringFromBuffer();
                this.string = (String)this.allStrings.intern(str2);
                return 41;
            }
            switch (c) {
                case 59: {
                    return 83;
                }
                case 91: {
                    return 84;
                }
                case 93: {
                    return 85;
                }
                case 123: {
                    return 86;
                }
                case 125: {
                    return 87;
                }
                case 40: {
                    return 88;
                }
                case 41: {
                    return 89;
                }
                case 44: {
                    return 90;
                }
                case 63: {
                    return 103;
                }
                case 58: {
                    if (this.matchChar(58)) {
                        return 145;
                    }
                    return 104;
                }
                case 46: {
                    if (this.matchChar(46)) {
                        return 144;
                    }
                    if (this.matchChar(40)) {
                        return 147;
                    }
                    return 109;
                }
                case 124: {
                    if (this.matchChar(124)) {
                        return 105;
                    }
                    if (this.matchChar(61)) {
                        return 92;
                    }
                    return 9;
                }
                case 94: {
                    if (this.matchChar(61)) {
                        return 93;
                    }
                    return 10;
                }
                case 38: {
                    if (this.matchChar(38)) {
                        return 106;
                    }
                    if (this.matchChar(61)) {
                        return 94;
                    }
                    return 11;
                }
                case 61: {
                    if (this.matchChar(61)) {
                        if (this.matchChar(61)) {
                            return 46;
                        }
                        return 12;
                    }
                    else {
                        if (this.matchChar(62)) {
                            return 165;
                        }
                        return 91;
                    }
                    break;
                }
                case 33: {
                    if (!this.matchChar(61)) {
                        return 26;
                    }
                    if (this.matchChar(61)) {
                        return 47;
                    }
                    return 13;
                }
                case 60: {
                    if (this.matchChar(33)) {
                        if (this.matchChar(45)) {
                            if (this.matchChar(45)) {
                                this.tokenBeg = this.cursor - 4;
                                this.skipLine();
                                this.commentType = Token.CommentType.HTML;
                                return 162;
                            }
                            this.ungetCharIgnoreLineEnd(45);
                        }
                        this.ungetCharIgnoreLineEnd(33);
                    }
                    if (this.matchChar(60)) {
                        if (this.matchChar(61)) {
                            return 95;
                        }
                        return 18;
                    }
                    else {
                        if (this.matchChar(61)) {
                            return 15;
                        }
                        return 14;
                    }
                    break;
                }
                case 62: {
                    if (this.matchChar(62)) {
                        if (this.matchChar(62)) {
                            if (this.matchChar(61)) {
                                return 97;
                            }
                            return 20;
                        }
                        else {
                            if (this.matchChar(61)) {
                                return 96;
                            }
                            return 19;
                        }
                    }
                    else {
                        if (this.matchChar(61)) {
                            return 17;
                        }
                        return 16;
                    }
                    break;
                }
                case 42: {
                    if (this.matchChar(61)) {
                        return 100;
                    }
                    return 23;
                }
                case 47: {
                    this.markCommentStart();
                    if (this.matchChar(47)) {
                        this.tokenBeg = this.cursor - 2;
                        this.skipLine();
                        this.commentType = Token.CommentType.LINE;
                        return 162;
                    }
                    if (this.matchChar(42)) {
                        boolean lookForSlash = false;
                        this.tokenBeg = this.cursor - 2;
                        if (this.matchChar(42)) {
                            lookForSlash = true;
                            this.commentType = Token.CommentType.JSDOC;
                        }
                        else {
                            this.commentType = Token.CommentType.BLOCK_COMMENT;
                        }
                        while (true) {
                            c = this.getChar();
                            if (c == -1) {
                                this.tokenEnd = this.cursor - 1;
                                this.parser.addError("msg.unterminated.comment");
                                return 162;
                            }
                            if (c == 42) {
                                lookForSlash = true;
                            }
                            else if (c == 47) {
                                if (lookForSlash) {
                                    this.tokenEnd = this.cursor;
                                    return 162;
                                }
                                continue;
                            }
                            else {
                                lookForSlash = false;
                                this.tokenEnd = this.cursor;
                            }
                        }
                    }
                    else {
                        if (this.matchChar(61)) {
                            return 101;
                        }
                        return 24;
                    }
                    break;
                }
                case 37: {
                    if (this.matchChar(61)) {
                        return 102;
                    }
                    return 25;
                }
                case 126: {
                    return 27;
                }
                case 43: {
                    if (this.matchChar(61)) {
                        return 98;
                    }
                    if (this.matchChar(43)) {
                        return 107;
                    }
                    return 21;
                }
                case 45: {
                    if (this.matchChar(61)) {
                        c = 99;
                    }
                    else if (this.matchChar(45)) {
                        if (!this.dirtyLine && this.matchChar(62)) {
                            this.markCommentStart("--");
                            this.skipLine();
                            this.commentType = Token.CommentType.HTML;
                            return 162;
                        }
                        c = 108;
                    }
                    else {
                        c = 22;
                    }
                    this.dirtyLine = true;
                    return c;
                }
                default: {
                    this.parser.addError("msg.illegal.character");
                    return -1;
                }
            }
        }
    }
    
    private static boolean isAlpha(final int c) {
        if (c <= 90) {
            return 65 <= c;
        }
        return 97 <= c && c <= 122;
    }
    
    static boolean isDigit(final int c) {
        return 48 <= c && c <= 57;
    }
    
    static boolean isJSSpace(final int c) {
        if (c <= 127) {
            return c == 32 || c == 9 || c == 12 || c == 11;
        }
        return c == 160 || c == 65279 || Character.getType((char)c) == 12;
    }
    
    private static boolean isJSFormatChar(final int c) {
        return c > 127 && Character.getType((char)c) == 16;
    }
    
    void readRegExp(final int startToken) throws IOException {
        final int start = this.tokenBeg;
        this.stringBufferTop = 0;
        if (startToken == 101) {
            this.addToString(61);
        }
        else if (startToken != 24) {
            Kit.codeBug();
        }
        boolean inCharSet = false;
        int c;
        while ((c = this.getChar()) != 47 || inCharSet) {
            if (c == 10 || c == -1) {
                this.ungetChar(c);
                this.tokenEnd = this.cursor - 1;
                this.string = new String(this.stringBuffer, 0, this.stringBufferTop);
                this.parser.reportError("msg.unterminated.re.lit");
                return;
            }
            if (c == 92) {
                this.addToString(c);
                c = this.getChar();
            }
            else if (c == 91) {
                inCharSet = true;
            }
            else if (c == 93) {
                inCharSet = false;
            }
            this.addToString(c);
        }
        final int reEnd = this.stringBufferTop;
        while (true) {
            if (this.matchChar(103)) {
                this.addToString(103);
            }
            else if (this.matchChar(105)) {
                this.addToString(105);
            }
            else if (this.matchChar(109)) {
                this.addToString(109);
            }
            else {
                if (!this.matchChar(121)) {
                    break;
                }
                this.addToString(121);
            }
        }
        this.tokenEnd = start + this.stringBufferTop + 2;
        if (isAlpha(this.peekChar())) {
            this.parser.reportError("msg.invalid.re.flag");
        }
        this.string = new String(this.stringBuffer, 0, reEnd);
        this.regExpFlags = new String(this.stringBuffer, reEnd, this.stringBufferTop - reEnd);
    }
    
    String readAndClearRegExpFlags() {
        final String flags = this.regExpFlags;
        this.regExpFlags = null;
        return flags;
    }
    
    boolean isXMLAttribute() {
        return this.xmlIsAttribute;
    }
    
    int getFirstXMLToken() throws IOException {
        this.xmlOpenTagsCount = 0;
        this.xmlIsAttribute = false;
        this.xmlIsTagContent = false;
        if (!this.canUngetChar()) {
            return -1;
        }
        this.ungetChar(60);
        return this.getNextXMLToken();
    }
    
    int getNextXMLToken() throws IOException {
        this.tokenBeg = this.cursor;
        this.stringBufferTop = 0;
        for (int c = this.getChar(); c != -1; c = this.getChar()) {
            if (this.xmlIsTagContent) {
                switch (c) {
                    case 62: {
                        this.addToString(c);
                        this.xmlIsTagContent = false;
                        this.xmlIsAttribute = false;
                        break;
                    }
                    case 47: {
                        this.addToString(c);
                        if (this.peekChar() == 62) {
                            c = this.getChar();
                            this.addToString(c);
                            this.xmlIsTagContent = false;
                            --this.xmlOpenTagsCount;
                            break;
                        }
                        break;
                    }
                    case 123: {
                        this.ungetChar(c);
                        this.string = this.getStringFromBuffer();
                        return 146;
                    }
                    case 34:
                    case 39: {
                        this.addToString(c);
                        if (!this.readQuotedString(c)) {
                            return -1;
                        }
                        break;
                    }
                    case 61: {
                        this.addToString(c);
                        this.xmlIsAttribute = true;
                        break;
                    }
                    case 9:
                    case 10:
                    case 13:
                    case 32: {
                        this.addToString(c);
                        break;
                    }
                    default: {
                        this.addToString(c);
                        this.xmlIsAttribute = false;
                        break;
                    }
                }
                if (!this.xmlIsTagContent && this.xmlOpenTagsCount == 0) {
                    this.string = this.getStringFromBuffer();
                    return 149;
                }
            }
            else {
                switch (c) {
                    case 60: {
                        this.addToString(c);
                        c = this.peekChar();
                        switch (c) {
                            case 33: {
                                c = this.getChar();
                                this.addToString(c);
                                c = this.peekChar();
                                switch (c) {
                                    case 45: {
                                        c = this.getChar();
                                        this.addToString(c);
                                        c = this.getChar();
                                        if (c != 45) {
                                            this.stringBufferTop = 0;
                                            this.string = null;
                                            this.parser.addError("msg.XML.bad.form");
                                            return -1;
                                        }
                                        this.addToString(c);
                                        if (!this.readXmlComment()) {
                                            return -1;
                                        }
                                        continue;
                                    }
                                    case 91: {
                                        c = this.getChar();
                                        this.addToString(c);
                                        if (this.getChar() != 67 || this.getChar() != 68 || this.getChar() != 65 || this.getChar() != 84 || this.getChar() != 65 || this.getChar() != 91) {
                                            this.stringBufferTop = 0;
                                            this.string = null;
                                            this.parser.addError("msg.XML.bad.form");
                                            return -1;
                                        }
                                        this.addToString(67);
                                        this.addToString(68);
                                        this.addToString(65);
                                        this.addToString(84);
                                        this.addToString(65);
                                        this.addToString(91);
                                        if (!this.readCDATA()) {
                                            return -1;
                                        }
                                        continue;
                                    }
                                    default: {
                                        if (!this.readEntity()) {
                                            return -1;
                                        }
                                        continue;
                                    }
                                }
                                break;
                            }
                            case 63: {
                                c = this.getChar();
                                this.addToString(c);
                                if (!this.readPI()) {
                                    return -1;
                                }
                                continue;
                            }
                            case 47: {
                                c = this.getChar();
                                this.addToString(c);
                                if (this.xmlOpenTagsCount == 0) {
                                    this.stringBufferTop = 0;
                                    this.string = null;
                                    this.parser.addError("msg.XML.bad.form");
                                    return -1;
                                }
                                this.xmlIsTagContent = true;
                                --this.xmlOpenTagsCount;
                                continue;
                            }
                            default: {
                                this.xmlIsTagContent = true;
                                ++this.xmlOpenTagsCount;
                                continue;
                            }
                        }
                        break;
                    }
                    case 123: {
                        this.ungetChar(c);
                        this.string = this.getStringFromBuffer();
                        return 146;
                    }
                    default: {
                        this.addToString(c);
                        break;
                    }
                }
            }
        }
        this.tokenEnd = this.cursor;
        this.stringBufferTop = 0;
        this.string = null;
        this.parser.addError("msg.XML.bad.form");
        return -1;
    }
    
    private boolean readQuotedString(final int quote) throws IOException {
        for (int c = this.getChar(); c != -1; c = this.getChar()) {
            this.addToString(c);
            if (c == quote) {
                return true;
            }
        }
        this.stringBufferTop = 0;
        this.string = null;
        this.parser.addError("msg.XML.bad.form");
        return false;
    }
    
    private boolean readXmlComment() throws IOException {
        int c = this.getChar();
        while (c != -1) {
            this.addToString(c);
            if (c == 45 && this.peekChar() == 45) {
                c = this.getChar();
                this.addToString(c);
                if (this.peekChar() == 62) {
                    c = this.getChar();
                    this.addToString(c);
                    return true;
                }
                continue;
            }
            else {
                c = this.getChar();
            }
        }
        this.stringBufferTop = 0;
        this.string = null;
        this.parser.addError("msg.XML.bad.form");
        return false;
    }
    
    private boolean readCDATA() throws IOException {
        int c = this.getChar();
        while (c != -1) {
            this.addToString(c);
            if (c == 93 && this.peekChar() == 93) {
                c = this.getChar();
                this.addToString(c);
                if (this.peekChar() == 62) {
                    c = this.getChar();
                    this.addToString(c);
                    return true;
                }
                continue;
            }
            else {
                c = this.getChar();
            }
        }
        this.stringBufferTop = 0;
        this.string = null;
        this.parser.addError("msg.XML.bad.form");
        return false;
    }
    
    private boolean readEntity() throws IOException {
        int declTags = 1;
        for (int c = this.getChar(); c != -1; c = this.getChar()) {
            this.addToString(c);
            switch (c) {
                case 60: {
                    ++declTags;
                    break;
                }
                case 62: {
                    if (--declTags == 0) {
                        return true;
                    }
                    break;
                }
            }
        }
        this.stringBufferTop = 0;
        this.string = null;
        this.parser.addError("msg.XML.bad.form");
        return false;
    }
    
    private boolean readPI() throws IOException {
        for (int c = this.getChar(); c != -1; c = this.getChar()) {
            this.addToString(c);
            if (c == 63 && this.peekChar() == 62) {
                c = this.getChar();
                this.addToString(c);
                return true;
            }
        }
        this.stringBufferTop = 0;
        this.string = null;
        this.parser.addError("msg.XML.bad.form");
        return false;
    }
    
    private String getStringFromBuffer() {
        this.tokenEnd = this.cursor;
        return new String(this.stringBuffer, 0, this.stringBufferTop);
    }
    
    private void addToString(final int c) {
        final int N = this.stringBufferTop;
        if (N == this.stringBuffer.length) {
            final char[] tmp = new char[this.stringBuffer.length * 2];
            System.arraycopy(this.stringBuffer, 0, tmp, 0, N);
            this.stringBuffer = tmp;
        }
        this.stringBuffer[N] = (char)c;
        this.stringBufferTop = N + 1;
    }
    
    private boolean canUngetChar() {
        return this.ungetCursor == 0 || this.ungetBuffer[this.ungetCursor - 1] != 10;
    }
    
    private void ungetChar(final int c) {
        if (this.ungetCursor != 0 && this.ungetBuffer[this.ungetCursor - 1] == 10) {
            Kit.codeBug();
        }
        this.ungetBuffer[this.ungetCursor++] = c;
        --this.cursor;
    }
    
    private boolean matchChar(final int test) throws IOException {
        final int c = this.getCharIgnoreLineEnd();
        if (c == test) {
            this.tokenEnd = this.cursor;
            return true;
        }
        this.ungetCharIgnoreLineEnd(c);
        return false;
    }
    
    private int peekChar() throws IOException {
        final int c = this.getChar();
        this.ungetChar(c);
        return c;
    }
    
    private int getChar() throws IOException {
        return this.getChar(true);
    }
    
    private int getChar(final boolean skipFormattingChars) throws IOException {
        if (this.ungetCursor != 0) {
            ++this.cursor;
            final int[] ungetBuffer = this.ungetBuffer;
            final int ungetCursor = this.ungetCursor - 1;
            this.ungetCursor = ungetCursor;
            return ungetBuffer[ungetCursor];
        }
        int c;
        while (true) {
            if (this.sourceString != null) {
                if (this.sourceCursor == this.sourceEnd) {
                    this.hitEOF = true;
                    return -1;
                }
                ++this.cursor;
                c = this.sourceString.charAt(this.sourceCursor++);
            }
            else {
                if (this.sourceCursor == this.sourceEnd && !this.fillSourceBuffer()) {
                    this.hitEOF = true;
                    return -1;
                }
                ++this.cursor;
                c = this.sourceBuffer[this.sourceCursor++];
            }
            if (this.lineEndChar >= 0) {
                if (this.lineEndChar == 13 && c == 10) {
                    this.lineEndChar = 10;
                    continue;
                }
                this.lineEndChar = -1;
                this.lineStart = this.sourceCursor - 1;
                ++this.lineno;
            }
            if (c <= 127) {
                if (c == 10 || c == 13) {
                    this.lineEndChar = c;
                    c = 10;
                    break;
                }
                break;
            }
            else {
                if (c == 65279) {
                    return c;
                }
                if (skipFormattingChars && isJSFormatChar(c)) {
                    continue;
                }
                if (ScriptRuntime.isJSLineTerminator(c)) {
                    this.lineEndChar = c;
                    c = 10;
                    break;
                }
                break;
            }
        }
        return c;
    }
    
    private int getCharIgnoreLineEnd() throws IOException {
        if (this.ungetCursor != 0) {
            ++this.cursor;
            final int[] ungetBuffer = this.ungetBuffer;
            final int ungetCursor = this.ungetCursor - 1;
            this.ungetCursor = ungetCursor;
            return ungetBuffer[ungetCursor];
        }
        int c;
        while (true) {
            if (this.sourceString != null) {
                if (this.sourceCursor == this.sourceEnd) {
                    this.hitEOF = true;
                    return -1;
                }
                ++this.cursor;
                c = this.sourceString.charAt(this.sourceCursor++);
            }
            else {
                if (this.sourceCursor == this.sourceEnd && !this.fillSourceBuffer()) {
                    this.hitEOF = true;
                    return -1;
                }
                ++this.cursor;
                c = this.sourceBuffer[this.sourceCursor++];
            }
            if (c <= 127) {
                if (c == 10 || c == 13) {
                    this.lineEndChar = c;
                    c = 10;
                    break;
                }
                break;
            }
            else {
                if (c == 65279) {
                    return c;
                }
                if (isJSFormatChar(c)) {
                    continue;
                }
                if (ScriptRuntime.isJSLineTerminator(c)) {
                    this.lineEndChar = c;
                    c = 10;
                    break;
                }
                break;
            }
        }
        return c;
    }
    
    private void ungetCharIgnoreLineEnd(final int c) {
        this.ungetBuffer[this.ungetCursor++] = c;
        --this.cursor;
    }
    
    private void skipLine() throws IOException {
        int c;
        while ((c = this.getChar()) != -1 && c != 10) {}
        this.ungetChar(c);
        this.tokenEnd = this.cursor;
    }
    
    final int getOffset() {
        int n = this.sourceCursor - this.lineStart;
        if (this.lineEndChar >= 0) {
            --n;
        }
        return n;
    }
    
    private final int charAt(int index) {
        if (index < 0) {
            return -1;
        }
        if (this.sourceString == null) {
            if (index >= this.sourceEnd) {
                final int oldSourceCursor = this.sourceCursor;
                try {
                    if (!this.fillSourceBuffer()) {
                        return -1;
                    }
                }
                catch (final IOException ioe) {
                    return -1;
                }
                index -= oldSourceCursor - this.sourceCursor;
            }
            return this.sourceBuffer[index];
        }
        if (index >= this.sourceEnd) {
            return -1;
        }
        return this.sourceString.charAt(index);
    }
    
    private final String substring(final int beginIndex, final int endIndex) {
        if (this.sourceString != null) {
            return this.sourceString.substring(beginIndex, endIndex);
        }
        final int count = endIndex - beginIndex;
        return new String(this.sourceBuffer, beginIndex, count);
    }
    
    final String getLine() {
        int lineEnd = this.sourceCursor;
        if (this.lineEndChar >= 0) {
            --lineEnd;
            if (this.lineEndChar == 10 && this.charAt(lineEnd - 1) == 13) {
                --lineEnd;
            }
        }
        else {
            int lineLength = lineEnd - this.lineStart;
            while (true) {
                final int c = this.charAt(this.lineStart + lineLength);
                if (c == -1 || ScriptRuntime.isJSLineTerminator(c)) {
                    break;
                }
                ++lineLength;
            }
            lineEnd = this.lineStart + lineLength;
        }
        return this.substring(this.lineStart, lineEnd);
    }
    
    final String getLine(final int position, final int[] linep) {
        assert position >= 0 && position <= this.cursor;
        assert linep.length == 2;
        int delta = this.cursor + this.ungetCursor - position;
        int cur = this.sourceCursor;
        if (delta > cur) {
            return null;
        }
        int end = 0;
        int lines = 0;
        while (delta > 0) {
            assert cur > 0;
            final int c = this.charAt(cur - 1);
            if (ScriptRuntime.isJSLineTerminator(c)) {
                if (c == 10 && this.charAt(cur - 2) == 13) {
                    --delta;
                    --cur;
                }
                ++lines;
                end = cur - 1;
            }
            --delta;
            --cur;
        }
        int start = 0;
        int offset;
        for (offset = 0; cur > 0; --cur, ++offset) {
            final int c2 = this.charAt(cur - 1);
            if (ScriptRuntime.isJSLineTerminator(c2)) {
                start = cur;
                break;
            }
        }
        linep[0] = this.lineno - lines + ((this.lineEndChar >= 0) ? 1 : 0);
        linep[1] = offset;
        if (lines == 0) {
            return this.getLine();
        }
        return this.substring(start, end);
    }
    
    private boolean fillSourceBuffer() throws IOException {
        if (this.sourceString != null) {
            Kit.codeBug();
        }
        if (this.sourceEnd == this.sourceBuffer.length) {
            if (this.lineStart != 0 && !this.isMarkingComment()) {
                System.arraycopy(this.sourceBuffer, this.lineStart, this.sourceBuffer, 0, this.sourceEnd - this.lineStart);
                this.sourceEnd -= this.lineStart;
                this.sourceCursor -= this.lineStart;
                this.lineStart = 0;
            }
            else {
                final char[] tmp = new char[this.sourceBuffer.length * 2];
                System.arraycopy(this.sourceBuffer, 0, tmp, 0, this.sourceEnd);
                this.sourceBuffer = tmp;
            }
        }
        final int n = this.sourceReader.read(this.sourceBuffer, this.sourceEnd, this.sourceBuffer.length - this.sourceEnd);
        if (n < 0) {
            return false;
        }
        this.sourceEnd += n;
        return true;
    }
    
    public int getCursor() {
        return this.cursor;
    }
    
    public int getTokenBeg() {
        return this.tokenBeg;
    }
    
    public int getTokenEnd() {
        return this.tokenEnd;
    }
    
    public int getTokenLength() {
        return this.tokenEnd - this.tokenBeg;
    }
    
    public Token.CommentType getCommentType() {
        return this.commentType;
    }
    
    private void markCommentStart() {
        this.markCommentStart("");
    }
    
    private void markCommentStart(final String prefix) {
        if (this.parser.compilerEnv.isRecordingComments() && this.sourceReader != null) {
            this.commentPrefix = prefix;
            this.commentCursor = this.sourceCursor - 1;
        }
    }
    
    private boolean isMarkingComment() {
        return this.commentCursor != -1;
    }
    
    final String getAndResetCurrentComment() {
        if (this.sourceString != null) {
            if (this.isMarkingComment()) {
                Kit.codeBug();
            }
            return this.sourceString.substring(this.tokenBeg, this.tokenEnd);
        }
        if (!this.isMarkingComment()) {
            Kit.codeBug();
        }
        final StringBuilder comment = new StringBuilder(this.commentPrefix);
        comment.append(this.sourceBuffer, this.commentCursor, this.getTokenLength() - this.commentPrefix.length());
        this.commentCursor = -1;
        return comment.toString();
    }
    
    private String convertLastCharToHex(final String str) {
        final int lastIndex = str.length() - 1;
        final StringBuffer buf = new StringBuffer(str.substring(0, lastIndex));
        buf.append("\\u");
        final String hexCode = Integer.toHexString(str.charAt(lastIndex));
        for (int i = 0; i < 4 - hexCode.length(); ++i) {
            buf.append('0');
        }
        buf.append(hexCode);
        return buf.toString();
    }
}
