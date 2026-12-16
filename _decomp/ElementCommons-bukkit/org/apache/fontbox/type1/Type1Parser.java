// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.type1;

import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Map;
import org.apache.fontbox.encoding.BuiltInEncoding;
import java.util.HashMap;
import org.apache.fontbox.encoding.StandardEncoding;
import java.util.List;
import java.io.IOException;

final class Type1Parser
{
    private static final int EEXEC_KEY = 55665;
    private static final int CHARSTRING_KEY = 4330;
    private Type1Lexer lexer;
    private Type1Font font;
    
    public Type1Font parse(final byte[] segment1, final byte[] segment2) throws IOException {
        this.font = new Type1Font(segment1, segment2);
        this.parseASCII(segment1);
        if (segment2.length > 0) {
            this.parseBinary(segment2);
        }
        return this.font;
    }
    
    private void parseASCII(final byte[] bytes) throws IOException {
        if (bytes.length == 0) {
            throw new IllegalArgumentException("byte[] is empty");
        }
        if (bytes.length < 2 || (bytes[0] != 37 && bytes[1] != 33)) {
            throw new IOException("Invalid start of ASCII segment");
        }
        this.lexer = new Type1Lexer(bytes);
        if (this.lexer.peekToken().getText().equals("FontDirectory")) {
            this.read(Token.NAME, "FontDirectory");
            this.read(Token.LITERAL);
            this.read(Token.NAME, "known");
            this.read(Token.START_PROC);
            this.readProc();
            this.read(Token.START_PROC);
            this.readProc();
            this.read(Token.NAME, "ifelse");
        }
        final int length = this.read(Token.INTEGER).intValue();
        this.read(Token.NAME, "dict");
        this.readMaybe(Token.NAME, "dup");
        this.read(Token.NAME, "begin");
        for (int i = 0; i < length; ++i) {
            final Token token = this.lexer.peekToken();
            if (token == null) {
                break;
            }
            if (token.getKind() == Token.NAME) {
                if (token.getText().equals("currentdict")) {
                    break;
                }
                if (token.getText().equals("end")) {
                    break;
                }
            }
            final String key = this.read(Token.LITERAL).getText();
            if (key.equals("FontInfo") || key.equals("Fontinfo")) {
                this.readFontInfo(this.readSimpleDict());
            }
            else if (key.equals("Metrics")) {
                this.readSimpleDict();
            }
            else if (key.equals("Encoding")) {
                this.readEncoding();
            }
            else {
                this.readSimpleValue(key);
            }
        }
        this.readMaybe(Token.NAME, "currentdict");
        this.read(Token.NAME, "end");
        this.read(Token.NAME, "currentfile");
        this.read(Token.NAME, "eexec");
    }
    
    private void readSimpleValue(final String key) throws IOException {
        final List<Token> value = this.readDictValue();
        if (key.equals("FontName")) {
            this.font.fontName = value.get(0).getText();
        }
        else if (key.equals("PaintType")) {
            this.font.paintType = value.get(0).intValue();
        }
        else if (key.equals("FontType")) {
            this.font.fontType = value.get(0).intValue();
        }
        else if (key.equals("FontMatrix")) {
            this.font.fontMatrix = this.arrayToNumbers(value);
        }
        else if (key.equals("FontBBox")) {
            this.font.fontBBox = this.arrayToNumbers(value);
        }
        else if (key.equals("UniqueID")) {
            this.font.uniqueID = value.get(0).intValue();
        }
        else if (key.equals("StrokeWidth")) {
            this.font.strokeWidth = value.get(0).floatValue();
        }
        else if (key.equals("FID")) {
            this.font.fontID = value.get(0).getText();
        }
    }
    
    private void readEncoding() throws IOException {
        if (this.lexer.peekToken().getKind() == Token.NAME) {
            final String name = this.lexer.nextToken().getText();
            if (!name.equals("StandardEncoding")) {
                throw new IOException("Unknown encoding: " + name);
            }
            this.font.encoding = StandardEncoding.INSTANCE;
            this.readMaybe(Token.NAME, "readonly");
            this.read(Token.NAME, "def");
        }
        else {
            this.read(Token.INTEGER).intValue();
            this.readMaybe(Token.NAME, "array");
            while (this.lexer.peekToken().getKind() != Token.NAME || (!this.lexer.peekToken().getText().equals("dup") && !this.lexer.peekToken().getText().equals("readonly") && !this.lexer.peekToken().getText().equals("def"))) {
                this.lexer.nextToken();
            }
            final Map<Integer, String> codeToName = new HashMap<Integer, String>();
            while (this.lexer.peekToken().getKind() == Token.NAME && this.lexer.peekToken().getText().equals("dup")) {
                this.read(Token.NAME, "dup");
                final int code = this.read(Token.INTEGER).intValue();
                final String name2 = this.read(Token.LITERAL).getText();
                this.read(Token.NAME, "put");
                codeToName.put(code, name2);
            }
            this.font.encoding = new BuiltInEncoding(codeToName);
            this.readMaybe(Token.NAME, "readonly");
            this.read(Token.NAME, "def");
        }
    }
    
    private List<Number> arrayToNumbers(final List<Token> value) throws IOException {
        final List<Number> numbers = new ArrayList<Number>();
        for (int i = 1, size = value.size() - 1; i < size; ++i) {
            final Token token = value.get(i);
            if (token.getKind() == Token.REAL) {
                numbers.add(token.floatValue());
            }
            else {
                if (token.getKind() != Token.INTEGER) {
                    throw new IOException("Expected INTEGER or REAL but got " + token.getKind());
                }
                numbers.add(token.intValue());
            }
        }
        return numbers;
    }
    
    private void readFontInfo(final Map<String, List<Token>> fontInfo) {
        for (final Map.Entry<String, List<Token>> entry : fontInfo.entrySet()) {
            final String key = entry.getKey();
            final List<Token> value = entry.getValue();
            if (key.equals("version")) {
                this.font.version = value.get(0).getText();
            }
            else if (key.equals("Notice")) {
                this.font.notice = value.get(0).getText();
            }
            else if (key.equals("FullName")) {
                this.font.fullName = value.get(0).getText();
            }
            else if (key.equals("FamilyName")) {
                this.font.familyName = value.get(0).getText();
            }
            else if (key.equals("Weight")) {
                this.font.weight = value.get(0).getText();
            }
            else if (key.equals("ItalicAngle")) {
                this.font.italicAngle = value.get(0).floatValue();
            }
            else if (key.equals("isFixedPitch")) {
                this.font.isFixedPitch = value.get(0).booleanValue();
            }
            else if (key.equals("UnderlinePosition")) {
                this.font.underlinePosition = value.get(0).floatValue();
            }
            else {
                if (!key.equals("UnderlineThickness")) {
                    continue;
                }
                this.font.underlineThickness = value.get(0).floatValue();
            }
        }
    }
    
    private Map<String, List<Token>> readSimpleDict() throws IOException {
        final Map<String, List<Token>> dict = new HashMap<String, List<Token>>();
        final int length = this.read(Token.INTEGER).intValue();
        this.read(Token.NAME, "dict");
        this.readMaybe(Token.NAME, "dup");
        this.read(Token.NAME, "begin");
        for (int i = 0; i < length; ++i) {
            if (this.lexer.peekToken() == null) {
                break;
            }
            if (this.lexer.peekToken().getKind() == Token.NAME && !this.lexer.peekToken().getText().equals("end")) {
                this.read(Token.NAME);
            }
            if (this.lexer.peekToken() == null) {
                break;
            }
            if (this.lexer.peekToken().getKind() == Token.NAME && this.lexer.peekToken().getText().equals("end")) {
                break;
            }
            final String key = this.read(Token.LITERAL).getText();
            final List<Token> value = this.readDictValue();
            dict.put(key, value);
        }
        this.read(Token.NAME, "end");
        this.readMaybe(Token.NAME, "readonly");
        this.read(Token.NAME, "def");
        return dict;
    }
    
    private List<Token> readDictValue() throws IOException {
        final List<Token> value = this.readValue();
        this.readDef();
        return value;
    }
    
    private List<Token> readValue() throws IOException {
        final List<Token> value = new ArrayList<Token>();
        Token token = this.lexer.nextToken();
        if (this.lexer.peekToken() == null) {
            return value;
        }
        value.add(token);
        Label_0162: {
            if (token.getKind() == Token.START_ARRAY) {
                int openArray = 1;
                while (this.lexer.peekToken() != null) {
                    if (this.lexer.peekToken().getKind() == Token.START_ARRAY) {
                        ++openArray;
                    }
                    token = this.lexer.nextToken();
                    value.add(token);
                    if (token.getKind() == Token.END_ARRAY && --openArray == 0) {
                        break Label_0162;
                    }
                }
                return value;
            }
            if (token.getKind() == Token.START_PROC) {
                value.addAll(this.readProc());
            }
            else if (token.getKind() == Token.START_DICT) {
                this.read(Token.END_DICT);
                return value;
            }
        }
        this.readPostScriptWrapper(value);
        return value;
    }
    
    private void readPostScriptWrapper(final List<Token> value) throws IOException {
        if (this.lexer.peekToken().getText().equals("systemdict")) {
            this.read(Token.NAME, "systemdict");
            this.read(Token.LITERAL, "internaldict");
            this.read(Token.NAME, "known");
            this.read(Token.START_PROC);
            this.readProc();
            this.read(Token.START_PROC);
            this.readProc();
            this.read(Token.NAME, "ifelse");
            this.read(Token.START_PROC);
            this.read(Token.NAME, "pop");
            value.clear();
            value.addAll(this.readValue());
            this.read(Token.END_PROC);
            this.read(Token.NAME, "if");
        }
    }
    
    private List<Token> readProc() throws IOException {
        final List<Token> value = new ArrayList<Token>();
        int openProc = 1;
        Token token;
        do {
            if (this.lexer.peekToken().getKind() == Token.START_PROC) {
                ++openProc;
            }
            token = this.lexer.nextToken();
            value.add(token);
        } while (token.getKind() != Token.END_PROC || --openProc != 0);
        final Token executeonly = this.readMaybe(Token.NAME, "executeonly");
        if (executeonly != null) {
            value.add(executeonly);
        }
        return value;
    }
    
    private void parseBinary(final byte[] bytes) throws IOException {
        byte[] decrypted;
        if (this.isBinary(bytes)) {
            decrypted = this.decrypt(bytes, 55665, 4);
        }
        else {
            decrypted = this.decrypt(this.hexToBinary(bytes), 55665, 4);
        }
        this.lexer = new Type1Lexer(decrypted);
        Token peekToken;
        for (peekToken = this.lexer.peekToken(); peekToken != null && !peekToken.getText().equals("Private"); peekToken = this.lexer.peekToken()) {
            this.lexer.nextToken();
        }
        if (peekToken == null) {
            throw new IOException("/Private token not found");
        }
        this.read(Token.LITERAL, "Private");
        final int length = this.read(Token.INTEGER).intValue();
        this.read(Token.NAME, "dict");
        this.readMaybe(Token.NAME, "dup");
        this.read(Token.NAME, "begin");
        int lenIV = 4;
        for (int i = 0; i < length && this.lexer.peekToken() != null; ++i) {
            if (this.lexer.peekToken().getKind() != Token.LITERAL) {
                break;
            }
            final String key = this.read(Token.LITERAL).getText();
            if ("Subrs".equals(key)) {
                this.readSubrs(lenIV);
            }
            else if ("OtherSubrs".equals(key)) {
                this.readOtherSubrs();
            }
            else if ("lenIV".equals(key)) {
                lenIV = this.readDictValue().get(0).intValue();
            }
            else if ("ND".equals(key)) {
                this.read(Token.START_PROC);
                this.readMaybe(Token.NAME, "noaccess");
                this.read(Token.NAME, "def");
                this.read(Token.END_PROC);
                this.readMaybe(Token.NAME, "executeonly");
                this.read(Token.NAME, "def");
            }
            else if ("NP".equals(key)) {
                this.read(Token.START_PROC);
                this.readMaybe(Token.NAME, "noaccess");
                this.read(Token.NAME);
                this.read(Token.END_PROC);
                this.readMaybe(Token.NAME, "executeonly");
                this.read(Token.NAME, "def");
            }
            else if ("RD".equals(key)) {
                this.read(Token.START_PROC);
                this.readProc();
                this.readMaybe(Token.NAME, "bind");
                this.readMaybe(Token.NAME, "executeonly");
                this.read(Token.NAME, "def");
            }
            else {
                this.readPrivate(key, this.readDictValue());
            }
        }
        while (this.lexer.peekToken().getKind() != Token.LITERAL || !this.lexer.peekToken().getText().equals("CharStrings")) {
            this.lexer.nextToken();
        }
        this.read(Token.LITERAL, "CharStrings");
        this.readCharStrings(lenIV);
    }
    
    private void readPrivate(final String key, final List<Token> value) throws IOException {
        if (key.equals("BlueValues")) {
            this.font.blueValues = this.arrayToNumbers(value);
        }
        else if (key.equals("OtherBlues")) {
            this.font.otherBlues = this.arrayToNumbers(value);
        }
        else if (key.equals("FamilyBlues")) {
            this.font.familyBlues = this.arrayToNumbers(value);
        }
        else if (key.equals("FamilyOtherBlues")) {
            this.font.familyOtherBlues = this.arrayToNumbers(value);
        }
        else if (key.equals("BlueScale")) {
            this.font.blueScale = value.get(0).floatValue();
        }
        else if (key.equals("BlueShift")) {
            this.font.blueShift = value.get(0).intValue();
        }
        else if (key.equals("BlueFuzz")) {
            this.font.blueFuzz = value.get(0).intValue();
        }
        else if (key.equals("StdHW")) {
            this.font.stdHW = this.arrayToNumbers(value);
        }
        else if (key.equals("StdVW")) {
            this.font.stdVW = this.arrayToNumbers(value);
        }
        else if (key.equals("StemSnapH")) {
            this.font.stemSnapH = this.arrayToNumbers(value);
        }
        else if (key.equals("StemSnapV")) {
            this.font.stemSnapV = this.arrayToNumbers(value);
        }
        else if (key.equals("ForceBold")) {
            this.font.forceBold = value.get(0).booleanValue();
        }
        else if (key.equals("LanguageGroup")) {
            this.font.languageGroup = value.get(0).intValue();
        }
    }
    
    private void readSubrs(final int lenIV) throws IOException {
        final int length = this.read(Token.INTEGER).intValue();
        for (int i = 0; i < length; ++i) {
            this.font.subrs.add(null);
        }
        this.read(Token.NAME, "array");
        for (int i = 0; i < length; ++i) {
            if (this.lexer.peekToken() == null) {
                break;
            }
            if (this.lexer.peekToken().getKind() != Token.NAME) {
                break;
            }
            if (!this.lexer.peekToken().getText().equals("dup")) {
                break;
            }
            this.read(Token.NAME, "dup");
            final Token index = this.read(Token.INTEGER);
            this.read(Token.INTEGER);
            final Token charstring = this.read(Token.CHARSTRING);
            this.font.subrs.set(index.intValue(), this.decrypt(charstring.getData(), 4330, lenIV));
            this.readPut();
        }
        this.readDef();
    }
    
    private void readOtherSubrs() throws IOException {
        if (this.lexer.peekToken().getKind() == Token.START_ARRAY) {
            this.readValue();
            this.readDef();
        }
        else {
            final int length = this.read(Token.INTEGER).intValue();
            this.read(Token.NAME, "array");
            for (int i = 0; i < length; ++i) {
                this.read(Token.NAME, "dup");
                this.read(Token.INTEGER);
                this.readValue();
                this.readPut();
            }
            this.readDef();
        }
    }
    
    private void readCharStrings(final int lenIV) throws IOException {
        final int length = this.read(Token.INTEGER).intValue();
        this.read(Token.NAME, "dict");
        this.read(Token.NAME, "dup");
        this.read(Token.NAME, "begin");
        for (int i = 0; i < length; ++i) {
            if (this.lexer.peekToken() == null) {
                break;
            }
            if (this.lexer.peekToken().getKind() == Token.NAME && this.lexer.peekToken().getText().equals("end")) {
                break;
            }
            final String name = this.read(Token.LITERAL).getText();
            this.read(Token.INTEGER);
            final Token charstring = this.read(Token.CHARSTRING);
            this.font.charstrings.put(name, this.decrypt(charstring.getData(), 4330, lenIV));
            this.readDef();
        }
        this.read(Token.NAME, "end");
    }
    
    private void readDef() throws IOException {
        this.readMaybe(Token.NAME, "readonly");
        this.readMaybe(Token.NAME, "noaccess");
        Token token = this.read(Token.NAME);
        if (token.getText().equals("ND") || token.getText().equals("|-")) {
            return;
        }
        if (token.getText().equals("noaccess")) {
            token = this.read(Token.NAME);
        }
        if (token.getText().equals("def")) {
            return;
        }
        throw new IOException("Found " + token + " but expected ND");
    }
    
    private void readPut() throws IOException {
        this.readMaybe(Token.NAME, "readonly");
        Token token = this.read(Token.NAME);
        if (token.getText().equals("NP") || token.getText().equals("|")) {
            return;
        }
        if (token.getText().equals("noaccess")) {
            token = this.read(Token.NAME);
        }
        if (token.getText().equals("put")) {
            return;
        }
        throw new IOException("Found " + token + " but expected NP");
    }
    
    private Token read(final Token.Kind kind) throws IOException {
        final Token token = this.lexer.nextToken();
        if (token == null || token.getKind() != kind) {
            throw new IOException("Found " + token + " but expected " + kind);
        }
        return token;
    }
    
    private void read(final Token.Kind kind, final String name) throws IOException {
        final Token token = this.read(kind);
        if (!token.getText().equals(name)) {
            throw new IOException("Found " + token + " but expected " + name);
        }
    }
    
    private Token readMaybe(final Token.Kind kind, final String name) throws IOException {
        final Token token = this.lexer.peekToken();
        if (token != null && token.getKind() == kind && token.getText().equals(name)) {
            return this.lexer.nextToken();
        }
        return null;
    }
    
    private byte[] decrypt(final byte[] cipherBytes, int r, final int n) {
        if (n == -1) {
            return cipherBytes;
        }
        if (cipherBytes.length == 0 || n > cipherBytes.length) {
            return new byte[0];
        }
        final int c1 = 52845;
        final int c2 = 22719;
        final byte[] plainBytes = new byte[cipherBytes.length - n];
        for (int i = 0; i < cipherBytes.length; ++i) {
            final int cipher = cipherBytes[i] & 0xFF;
            final int plain = cipher ^ r >> 8;
            if (i >= n) {
                plainBytes[i - n] = (byte)plain;
            }
            r = ((cipher + r) * c1 + c2 & 0xFFFF);
        }
        return plainBytes;
    }
    
    private boolean isBinary(final byte[] bytes) {
        if (bytes.length < 4) {
            return true;
        }
        for (int i = 0; i < 4; ++i) {
            final byte by = bytes[i];
            if (by != 10 && by != 13 && by != 32 && by != 9 && Character.digit((char)by, 16) == -1) {
                return true;
            }
        }
        return false;
    }
    
    private byte[] hexToBinary(final byte[] bytes) {
        int len = 0;
        for (final byte by : bytes) {
            if (Character.digit((char)by, 16) != -1) {
                ++len;
            }
        }
        final byte[] res = new byte[len / 2];
        int r = 0;
        int prev = -1;
        for (final byte by2 : bytes) {
            final int digit = Character.digit((char)by2, 16);
            if (digit != -1) {
                if (prev == -1) {
                    prev = digit;
                }
                else {
                    res[r++] = (byte)(prev * 16 + digit);
                    prev = -1;
                }
            }
        }
        return res;
    }
}
