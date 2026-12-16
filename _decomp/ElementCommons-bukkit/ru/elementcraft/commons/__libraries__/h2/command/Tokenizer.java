// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command;

import java.util.ListIterator;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNumeric;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDecfloat;
import java.math.BigDecimal;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.ArrayList;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;

public final class Tokenizer
{
    private final CastDataProvider provider;
    private final boolean identifiersToUpper;
    private final boolean identifiersToLower;
    private final BitSet nonKeywords;
    
    Tokenizer(final CastDataProvider provider, final boolean identifiersToUpper, final boolean identifiersToLower, final BitSet nonKeywords) {
        this.provider = provider;
        this.identifiersToUpper = identifiersToUpper;
        this.identifiersToLower = identifiersToLower;
        this.nonKeywords = nonKeywords;
    }
    
    ArrayList<Token> tokenize(final String s, final boolean b, final BitSet set) {
        final ArrayList list = new ArrayList();
        int n = s.length() - 1;
        boolean b2 = false;
        int n2 = 0;
        int i = 0;
    Label_2481:
        while (i <= n) {
            final int n3 = i;
            final char char1 = s.charAt(i);
            Token token = null;
            final char char5;
            switch (char1) {
                case 33: {
                    if (i < n) {
                        final char char2 = s.charAt(++i);
                        if (char2 == '=') {
                            token = new Token.KeywordToken(n3, 100);
                            break;
                        }
                        if (char2 == '~') {
                            token = new Token.KeywordToken(n3, 122);
                            break;
                        }
                    }
                    throw DbException.getSyntaxError(s, n3);
                }
                case 34:
                case 96: {
                    i = this.readQuotedIdentifier(s, n, n3, i, char1, false, list);
                    continue;
                }
                case 35: {
                    if (this.provider.getMode().supportPoundSymbolForColumnNames) {
                        i = this.readIdentifier(s, n, n3, i, char1, list);
                        continue;
                    }
                    throw DbException.getSyntaxError(s, n3);
                }
                case 36: {
                    if (i >= n) {
                        token = new Token.ParameterToken(n3, 0);
                        break;
                    }
                    if (s.charAt(i + 1) != '$') {
                        i = parseParameterIndex(s, n, i, list);
                        n2 = assignParameterIndex(list, n2, set);
                        continue;
                    }
                    i += 2;
                    final int index = s.indexOf("$$", i);
                    if (index < 0) {
                        throw DbException.getSyntaxError(s, n3);
                    }
                    token = new Token.CharacterStringToken(n3, s.substring(i, index), false);
                    i = index + 1;
                    break;
                }
                case 37: {
                    token = new Token.KeywordToken(n3, 114);
                    break;
                }
                case 38: {
                    if (i < n && s.charAt(i + 1) == '&') {
                        ++i;
                        token = new Token.KeywordToken(n3, 107);
                        break;
                    }
                    throw DbException.getSyntaxError(s, n3);
                }
                case 39: {
                    i = readCharacterString(s, n3, n, i, false, list);
                    continue;
                }
                case 40: {
                    token = new Token.KeywordToken(n3, 105);
                    break;
                }
                case 41: {
                    token = new Token.KeywordToken(n3, 106);
                    if (b) {
                        list.add(token);
                        n = skipWhitespace(s, n, i + 1) - 1;
                        break Label_2481;
                    }
                    break;
                }
                case 42: {
                    token = new Token.KeywordToken(n3, 108);
                    break;
                }
                case 43: {
                    token = new Token.KeywordToken(n3, 103);
                    break;
                }
                case 44: {
                    token = new Token.KeywordToken(n3, 109);
                    break;
                }
                case 45: {
                    if (i < n && s.charAt(i + 1) == '-') {
                        i = skipSimpleComment(s, n, i);
                        continue;
                    }
                    token = new Token.KeywordToken(n3, 102);
                    break;
                }
                case 46: {
                    if (i < n) {
                        final char char3 = s.charAt(i + 1);
                        if (char3 >= '0' && char3 <= '9') {
                            i = readNumeric(s, n3, n, i + 1, char3, false, false, list);
                            continue;
                        }
                    }
                    token = new Token.KeywordToken(n3, 110);
                    break;
                }
                case 47: {
                    if (i < n) {
                        final char char4 = s.charAt(i + 1);
                        if (char4 == '*') {
                            i = skipBracketedComment(s, n3, n, i);
                            continue;
                        }
                        if (char4 == '/') {
                            i = skipSimpleComment(s, n, i);
                            continue;
                        }
                    }
                    token = new Token.KeywordToken(n3, 113);
                    break;
                }
                case 48:
                    Label_1125: {
                        if (i >= n) {
                            break Label_1125;
                        }
                        char5 = s.charAt(i + 1);
                        if (char5 == 'X' || char5 == 'x') {
                            i = readHexNumber(s, this.provider, n3, n, i + 2, list);
                            continue;
                        }
                        break Label_1125;
                    }
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57: {
                    i = readNumeric(s, n3, n, i + 1, char1, list);
                    continue;
                }
                case 58: {
                    if (i < n) {
                        final char char6 = s.charAt(i + 1);
                        if (char6 == ':') {
                            ++i;
                            token = new Token.KeywordToken(n3, 120);
                            break;
                        }
                        if (char6 == '=') {
                            ++i;
                            token = new Token.KeywordToken(n3, 121);
                            break;
                        }
                    }
                    token = new Token.KeywordToken(n3, 116);
                    break;
                }
                case 59: {
                    token = new Token.KeywordToken(n3, 115);
                    break;
                }
                case 60: {
                    if (i < n) {
                        final char char7 = s.charAt(i + 1);
                        if (char7 == '=') {
                            ++i;
                            token = new Token.KeywordToken(n3, 99);
                            break;
                        }
                        if (char7 == '>') {
                            ++i;
                            token = new Token.KeywordToken(n3, 100);
                            break;
                        }
                    }
                    token = new Token.KeywordToken(n3, 98);
                    break;
                }
                case 61: {
                    token = new Token.KeywordToken(n3, 95);
                    break;
                }
                case 62: {
                    if (i < n && s.charAt(i + 1) == '=') {
                        ++i;
                        token = new Token.KeywordToken(n3, 96);
                        break;
                    }
                    token = new Token.KeywordToken(n3, 97);
                    break;
                }
                case 63: {
                    if (i + 1 < n && s.charAt(i + 1) == '?') {
                        final char char8 = s.charAt(i + 2);
                        if (char8 == '(') {
                            i += 2;
                            token = new Token.KeywordToken(n3, 117);
                            break;
                        }
                        if (char8 == ')') {
                            i += 2;
                            token = new Token.KeywordToken(n3, 118);
                            break;
                        }
                    }
                    i = parseParameterIndex(s, n, i, list);
                    n2 = assignParameterIndex(list, n2, set);
                    continue;
                }
                case 64: {
                    token = new Token.KeywordToken(n3, 101);
                    break;
                }
                case 65:
                case 97: {
                    i = this.readA(s, n, n3, i, list);
                    continue;
                }
                case 66:
                case 98: {
                    i = this.readB(s, n, n3, i, list);
                    continue;
                }
                case 67:
                case 99: {
                    i = this.readC(s, n, n3, i, list);
                    continue;
                }
                case 68:
                case 100: {
                    i = this.readD(s, n, n3, i, list);
                    continue;
                }
                case 69:
                case 101: {
                    i = this.readE(s, n, n3, i, list);
                    continue;
                }
                case 70:
                case 102: {
                    i = this.readF(s, n, n3, i, list);
                    continue;
                }
                case 71:
                case 103: {
                    i = this.readG(s, n, n3, i, list);
                    continue;
                }
                case 72:
                case 104: {
                    i = this.readH(s, n, n3, i, list);
                    continue;
                }
                case 73:
                case 105: {
                    i = this.readI(s, n, n3, i, list);
                    continue;
                }
                case 74:
                case 106: {
                    i = this.readJ(s, n, n3, i, list);
                    continue;
                }
                case 75:
                case 107: {
                    i = this.readK(s, n, n3, i, list);
                    continue;
                }
                case 76:
                case 108: {
                    i = this.readL(s, n, n3, i, list);
                    continue;
                }
                case 77:
                case 109: {
                    i = this.readM(s, n, n3, i, list);
                    continue;
                }
                case 78:
                case 110: {
                    if (i < n && s.charAt(i + 1) == '\'') {
                        i = readCharacterString(s, n3, n, i + 1, false, list);
                        continue;
                    }
                    i = this.readN(s, n, n3, i, list);
                    continue;
                }
                case 79:
                case 111: {
                    i = this.readO(s, n, n3, i, list);
                    continue;
                }
                case 80:
                case 112: {
                    i = this.readP(s, n, n3, i, list);
                    continue;
                }
                case 81:
                case 113: {
                    i = this.readQ(s, n, n3, i, list);
                    continue;
                }
                case 82:
                case 114: {
                    i = this.readR(s, n, n3, i, list);
                    continue;
                }
                case 83:
                case 115: {
                    i = this.readS(s, n, n3, i, list);
                    continue;
                }
                case 84:
                case 116: {
                    i = this.readT(s, n, n3, i, list);
                    continue;
                }
                case 85:
                case 117: {
                    if (i + 1 < n && s.charAt(i + 1) == '&') {
                        final char char9 = s.charAt(i + 2);
                        if (char9 == '\"') {
                            i = this.readQuotedIdentifier(s, n, n3, i + 2, '\"', true, list);
                            b2 = true;
                            continue;
                        }
                        if (char9 == '\'') {
                            i = readCharacterString(s, n3, n, i + 2, true, list);
                            b2 = true;
                            continue;
                        }
                    }
                    i = this.readU(s, n, n3, i, list);
                    continue;
                }
                case 86:
                case 118: {
                    i = this.readV(s, n, n3, i, list);
                    continue;
                }
                case 87:
                case 119: {
                    i = this.readW(s, n, n3, i, list);
                    continue;
                }
                case 88:
                case 120: {
                    if (i < n && s.charAt(i + 1) == '\'') {
                        i = readBinaryString(s, n3, n, i + 1, list);
                        continue;
                    }
                    i = this.readIdentifier(s, n, n3, i, char1, list);
                    continue;
                }
                case 89:
                case 121: {
                    i = this.readY(s, n, n3, i, list);
                    continue;
                }
                case 90:
                case 122: {
                    i = this.readIdentifier(s, n, n3, i, char1, list);
                    continue;
                }
                case 91: {
                    if (!this.provider.getMode().squareBracketQuotedNames) {
                        token = new Token.KeywordToken(n3, 117);
                        break;
                    }
                    final int index2 = s.indexOf(93, ++i);
                    if (index2 < 0) {
                        throw DbException.getSyntaxError(s, n3);
                    }
                    token = new Token.IdentifierToken(n3, s.substring(i, index2), true, false);
                    i = index2;
                    break;
                }
                case 93: {
                    token = new Token.KeywordToken(n3, 118);
                    break;
                }
                case 95: {
                    i = this.read_(s, n, n3, i, list);
                    continue;
                }
                case 123: {
                    token = new Token.KeywordToken(n3, 111);
                    break;
                }
                case 124: {
                    if (i < n && s.charAt(++i) == '|') {
                        token = new Token.KeywordToken(n3, 104);
                        break;
                    }
                    throw DbException.getSyntaxError(s, n3);
                }
                case 125: {
                    token = new Token.KeywordToken(n3, 112);
                    break;
                }
                case 126: {
                    token = new Token.KeywordToken(n3, 119);
                    break;
                }
                default: {
                    if (char1 <= ' ') {
                        ++i;
                        continue;
                    }
                    final int n4 = Character.isHighSurrogate(char1) ? s.codePointAt(i++) : char1;
                    if (Character.isSpaceChar(n4)) {
                        continue;
                    }
                    if (Character.isJavaIdentifierStart(n4)) {
                        i = this.readIdentifier(s, n, n3, i, n4, list);
                        continue;
                    }
                    throw DbException.getSyntaxError(s, n3);
                }
            }
            list.add(token);
            ++i;
        }
        if (b2) {
            processUescape(s, list);
        }
        list.add(new Token.EndOfInputToken(n + 1));
        return list;
    }
    
    private int readIdentifier(final String s, final int n, final int n2, int n3, final int codePoint, final ArrayList<Token> list) {
        if (codePoint >= 65536) {
            ++n3;
        }
        final int identifierEnd = this.findIdentifierEnd(s, n, n3 + Character.charCount(codePoint) - 1);
        list.add(new Token.IdentifierToken(n2, this.extractIdentifier(s, n2, identifierEnd), false, false));
        return identifierEnd;
    }
    
    private int readA(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5;
        if (n4 == 2) {
            n5 = (((s.charAt(n2 + 1) & '\uffdf') == 0x53) ? 7 : 2);
        }
        else if (eq("ALL", s, n2, n4)) {
            n5 = 3;
        }
        else if (eq("AND", s, n2, n4)) {
            n5 = 4;
        }
        else if (eq("ANY", s, n2, n4)) {
            n5 = 5;
        }
        else if (eq("ARRAY", s, n2, n4)) {
            n5 = 6;
        }
        else if (eq("ASYMMETRIC", s, n2, n4)) {
            n5 = 8;
        }
        else if (eq("AUTHORIZATION", s, n2, n4)) {
            n5 = 9;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readB(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, eq("BETWEEN", s, n2, identifierEnd - n2) ? 10 : 2);
    }
    
    private int readC(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int tokenTypeCurrent;
        if (eq("CASE", s, n2, n4)) {
            tokenTypeCurrent = 11;
        }
        else if (eq("CAST", s, n2, n4)) {
            tokenTypeCurrent = 12;
        }
        else if (eq("CHECK", s, n2, n4)) {
            tokenTypeCurrent = 13;
        }
        else if (eq("CONSTRAINT", s, n2, n4)) {
            tokenTypeCurrent = 14;
        }
        else if (eq("CROSS", s, n2, n4)) {
            tokenTypeCurrent = 15;
        }
        else if (n4 >= 12 && eq("CURRENT_", s, n2, 8)) {
            tokenTypeCurrent = getTokenTypeCurrent(s, n2, n4);
        }
        else {
            tokenTypeCurrent = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, tokenTypeCurrent);
    }
    
    private static int getTokenTypeCurrent(final String s, int n, final int n2) {
        n += 8;
        switch (n2) {
            case 12: {
                if (eqCurrent("CURRENT_DATE", s, n, n2)) {
                    return 17;
                }
                if (eqCurrent("CURRENT_PATH", s, n, n2)) {
                    return 18;
                }
                if (eqCurrent("CURRENT_ROLE", s, n, n2)) {
                    return 19;
                }
                if (eqCurrent("CURRENT_TIME", s, n, n2)) {
                    return 21;
                }
                if (eqCurrent("CURRENT_USER", s, n, n2)) {
                    return 23;
                }
                break;
            }
            case 14: {
                if (eqCurrent("CURRENT_SCHEMA", s, n, n2)) {
                    return 20;
                }
                break;
            }
            case 15: {
                if (eqCurrent("CURRENT_CATALOG", s, n, n2)) {
                    return 16;
                }
                break;
            }
            case 17: {
                if (eqCurrent("CURRENT_TIMESTAMP", s, n, n2)) {
                    return 22;
                }
                break;
            }
        }
        return 2;
    }
    
    private static boolean eqCurrent(final String s, final String s2, int n, final int n2) {
        for (int i = 8; i < n2; ++i) {
            if (s.charAt(i) != (s2.charAt(n++) & '\uffdf')) {
                return false;
            }
        }
        return true;
    }
    
    private int readD(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5;
        if (eq("DAY", s, n2, n4)) {
            n5 = 24;
        }
        else if (eq("DEFAULT", s, n2, n4)) {
            n5 = 25;
        }
        else if (eq("DISTINCT", s, n2, n4)) {
            n5 = 26;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readE(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5;
        if (eq("ELSE", s, n2, n4)) {
            n5 = 27;
        }
        else if (eq("END", s, n2, n4)) {
            n5 = 28;
        }
        else if (eq("EXCEPT", s, n2, n4)) {
            n5 = 29;
        }
        else if (eq("EXISTS", s, n2, n4)) {
            n5 = 30;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readF(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5;
        if (eq("FETCH", s, n2, n4)) {
            n5 = 32;
        }
        else if (eq("FROM", s, n2, n4)) {
            n5 = 35;
        }
        else if (eq("FOR", s, n2, n4)) {
            n5 = 33;
        }
        else if (eq("FOREIGN", s, n2, n4)) {
            n5 = 34;
        }
        else if (eq("FULL", s, n2, n4)) {
            n5 = 36;
        }
        else if (eq("FALSE", s, n2, n4)) {
            n5 = 31;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readG(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, eq("GROUP", s, n2, identifierEnd - n2) ? 37 : 2);
    }
    
    private int readH(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5;
        if (eq("HAVING", s, n2, n4)) {
            n5 = 38;
        }
        else if (eq("HOUR", s, n2, n4)) {
            n5 = 39;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readI(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5 = 0;
        if (n4 == 2) {
            switch (s.charAt(n2 + 1) & '\uffdf') {
                case 70: {
                    n5 = 40;
                    break;
                }
                case 78: {
                    n5 = 41;
                    break;
                }
                case 83: {
                    n5 = 45;
                    break;
                }
                default: {
                    n5 = 2;
                    break;
                }
            }
        }
        else if (eq("INNER", s, n2, n4)) {
            n5 = 42;
        }
        else if (eq("INTERSECT", s, n2, n4)) {
            n5 = 43;
        }
        else if (eq("INTERVAL", s, n2, n4)) {
            n5 = 44;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readJ(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, eq("JOIN", s, n2, identifierEnd - n2) ? 46 : 2);
    }
    
    private int readK(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, eq("KEY", s, n2, identifierEnd - n2) ? 47 : 2);
    }
    
    private int readL(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5;
        if (eq("LEFT", s, n2, n4)) {
            n5 = 48;
        }
        else if (eq("LIMIT", s, n2, n4)) {
            n5 = (this.provider.getMode().limit ? 50 : 2);
        }
        else if (eq("LIKE", s, n2, n4)) {
            n5 = 49;
        }
        else if (eq("LOCALTIME", s, n2, n4)) {
            n5 = 51;
        }
        else if (eq("LOCALTIMESTAMP", s, n2, n4)) {
            n5 = 52;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readM(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5;
        if (eq("MINUS", s, n2, n4)) {
            n5 = (this.provider.getMode().minusIsExcept ? 53 : 2);
        }
        else if (eq("MINUTE", s, n2, n4)) {
            n5 = 54;
        }
        else if (eq("MONTH", s, n2, n4)) {
            n5 = 55;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readN(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5;
        if (eq("NOT", s, n2, n4)) {
            n5 = 57;
        }
        else if (eq("NATURAL", s, n2, n4)) {
            n5 = 56;
        }
        else if (eq("NULL", s, n2, n4)) {
            n5 = 58;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readO(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5 = 0;
        if (n4 == 2) {
            switch (s.charAt(n2 + 1) & '\uffdf') {
                case 78: {
                    n5 = 60;
                    break;
                }
                case 82: {
                    n5 = 61;
                    break;
                }
                default: {
                    n5 = 2;
                    break;
                }
            }
        }
        else if (eq("OFFSET", s, n2, n4)) {
            n5 = 59;
        }
        else if (eq("ORDER", s, n2, n4)) {
            n5 = 62;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readP(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, eq("PRIMARY", s, n2, identifierEnd - n2) ? 63 : 2);
    }
    
    private int readQ(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, eq("QUALIFY", s, n2, identifierEnd - n2) ? 64 : 2);
    }
    
    private int readR(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5;
        if (eq("RIGHT", s, n2, n4)) {
            n5 = 65;
        }
        else if (eq("ROW", s, n2, n4)) {
            n5 = 66;
        }
        else if (eq("ROWNUM", s, n2, n4)) {
            n5 = 67;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readS(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5;
        if (eq("SECOND", s, n2, n4)) {
            n5 = 68;
        }
        else if (eq("SELECT", s, n2, n4)) {
            n5 = 69;
        }
        else if (eq("SESSION_USER", s, n2, n4)) {
            n5 = 70;
        }
        else if (eq("SET", s, n2, n4)) {
            n5 = 71;
        }
        else if (eq("SOME", s, n2, n4)) {
            n5 = 72;
        }
        else if (eq("SYMMETRIC", s, n2, n4)) {
            n5 = 73;
        }
        else if (eq("SYSTEM_USER", s, n2, n4)) {
            n5 = 74;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readT(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5;
        if (n4 == 2) {
            n5 = (((s.charAt(n2 + 1) & '\uffdf') == 0x4F) ? 76 : 2);
        }
        else if (eq("TABLE", s, n2, n4)) {
            n5 = 75;
        }
        else if (eq("TRUE", s, n2, n4)) {
            n5 = 77;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readU(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5;
        if (eq("UESCAPE", s, n2, n4)) {
            n5 = 78;
        }
        else if (eq("UNION", s, n2, n4)) {
            n5 = 79;
        }
        else if (eq("UNIQUE", s, n2, n4)) {
            n5 = 80;
        }
        else if (eq("UNKNOWN", s, n2, n4)) {
            n5 = 81;
        }
        else if (eq("USER", s, n2, n4)) {
            n5 = 82;
        }
        else if (eq("USING", s, n2, n4)) {
            n5 = 83;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readV(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5;
        if (eq("VALUE", s, n2, n4)) {
            n5 = 84;
        }
        else if (eq("VALUES", s, n2, n4)) {
            n5 = 85;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readW(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        final int n4 = identifierEnd - n2;
        int n5;
        if (eq("WHEN", s, n2, n4)) {
            n5 = 86;
        }
        else if (eq("WHERE", s, n2, n4)) {
            n5 = 87;
        }
        else if (eq("WINDOW", s, n2, n4)) {
            n5 = 88;
        }
        else if (eq("WITH", s, n2, n4)) {
            n5 = 89;
        }
        else {
            n5 = 2;
        }
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, n5);
    }
    
    private int readY(final String s, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(s, n, n3);
        return this.readIdentifierOrKeyword(s, n2, list, identifierEnd, eq("YEAR", s, n2, identifierEnd - n2) ? 90 : 2);
    }
    
    private int read_(final String other, final int n, final int n2, final int n3, final ArrayList<Token> list) {
        final int identifierEnd = this.findIdentifierEnd(other, n, n3);
        return this.readIdentifierOrKeyword(other, n2, list, identifierEnd, (identifierEnd - n2 == 7 && "_ROWID_".regionMatches(true, 1, other, n2 + 1, 6)) ? 91 : 2);
    }
    
    private int readIdentifierOrKeyword(final String s, final int n, final ArrayList<Token> list, final int n2, final int bitIndex) {
        Token e;
        if (bitIndex == 2) {
            e = new Token.IdentifierToken(n, this.extractIdentifier(s, n, n2), false, false);
        }
        else if (this.nonKeywords != null && this.nonKeywords.get(bitIndex)) {
            e = new Token.KeywordOrIdentifierToken(n, bitIndex, this.extractIdentifier(s, n, n2));
        }
        else {
            e = new Token.KeywordToken(n, bitIndex);
        }
        list.add(e);
        return n2;
    }
    
    private static boolean eq(final String s, final String s2, int n, final int n2) {
        if (n2 != s.length()) {
            return false;
        }
        for (int i = 1; i < n2; ++i) {
            if (s.charAt(i) != (s2.charAt(++n) & '\uffdf')) {
                return false;
            }
        }
        return true;
    }
    
    private int findIdentifierEnd(final String s, final int n, int i) {
        ++i;
        while (i <= n) {
            final int codePoint;
            if (!Character.isJavaIdentifierPart(codePoint = s.codePointAt(i))) {
                if (codePoint != 35) {
                    break;
                }
                if (!this.provider.getMode().supportPoundSymbolForColumnNames) {
                    break;
                }
            }
            i += Character.charCount(codePoint);
        }
        return i;
    }
    
    private String extractIdentifier(final String s, final int beginIndex, final int endIndex) {
        return this.convertCase(s.substring(beginIndex, endIndex));
    }
    
    private int readQuotedIdentifier(final String s, final int n, final int n2, int n3, final char c, final boolean b, final ArrayList<Token> list) {
        final int index = s.indexOf(c, ++n3);
        if (index < 0) {
            throw DbException.getSyntaxError(s, n2);
        }
        String str = s.substring(n3, index);
        n3 = index + 1;
        if (n3 <= n && s.charAt(n3) == c) {
            final StringBuilder sb = new StringBuilder(str);
            do {
                final int index2 = s.indexOf(c, n3 + 1);
                if (index2 < 0) {
                    throw DbException.getSyntaxError(s, n2);
                }
                sb.append(s, n3, index2);
                n3 = index2 + 1;
            } while (n3 <= n && s.charAt(n3) == c);
            str = sb.toString();
        }
        if (c == '`') {
            str = this.convertCase(str);
        }
        list.add(new Token.IdentifierToken(n2, str, true, b));
        return n3;
    }
    
    private String convertCase(String s) {
        if (this.identifiersToUpper) {
            s = StringUtils.toUpperEnglish(s);
        }
        else if (this.identifiersToLower) {
            s = StringUtils.toLowerEnglish(s);
        }
        return s;
    }
    
    private static int readBinaryString(final String s, final int n, final int n2, int skipWhitespace, final ArrayList<Token> list) {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        do {
            final int index = s.indexOf(39, ++skipWhitespace);
            if (index < 0 || (index < n2 && s.charAt(index + 1) == '\'')) {
                throw DbException.getSyntaxError(s, n);
            }
            StringUtils.convertHexWithSpacesToBytes(byteArrayOutputStream, s, skipWhitespace, index);
            skipWhitespace = skipWhitespace(s, n2, index + 1);
        } while (skipWhitespace <= n2 && s.charAt(skipWhitespace) == '\'');
        list.add(new Token.BinaryStringToken(n, byteArrayOutputStream.toByteArray()));
        return skipWhitespace;
    }
    
    private static int readCharacterString(final String s, final int n, final int n2, int skipWhitespace, final boolean b, final ArrayList<Token> list) {
        String s2 = null;
        StringBuilder sb = null;
        do {
            final int index = s.indexOf(39, ++skipWhitespace);
            if (index < 0) {
                throw DbException.getSyntaxError(s, n);
            }
            if (s2 == null) {
                s2 = s.substring(skipWhitespace, index);
            }
            else {
                if (sb == null) {
                    sb = new StringBuilder(s2);
                }
                sb.append(s, skipWhitespace, index);
            }
            skipWhitespace = index + 1;
            if (skipWhitespace <= n2 && s.charAt(skipWhitespace) == '\'') {
                if (sb == null) {
                    sb = new StringBuilder(s2);
                }
                do {
                    final int index2 = s.indexOf(39, skipWhitespace + 1);
                    if (index2 < 0) {
                        throw DbException.getSyntaxError(s, n);
                    }
                    sb.append(s, skipWhitespace, index2);
                    skipWhitespace = index2 + 1;
                } while (skipWhitespace <= n2 && s.charAt(skipWhitespace) == '\'');
            }
            skipWhitespace = skipWhitespace(s, n2, skipWhitespace);
        } while (skipWhitespace <= n2 && s.charAt(skipWhitespace) == '\'');
        if (sb != null) {
            s2 = sb.toString();
        }
        list.add(new Token.CharacterStringToken(n, s2, b));
        return skipWhitespace;
    }
    
    private static int skipWhitespace(final String s, final int n, int i) {
        while (i <= n) {
            final int codePoint = s.codePointAt(i);
            if (!Character.isWhitespace(codePoint)) {
                if (codePoint != 47 || i >= n) {
                    break;
                }
                final char char1 = s.charAt(i + 1);
                if (char1 == '*') {
                    i = skipBracketedComment(s, i, n, i);
                }
                else {
                    if (char1 != '/') {
                        break;
                    }
                    i = skipSimpleComment(s, n, i);
                }
            }
            else {
                i += Character.charCount(codePoint);
            }
        }
        return i;
    }
    
    private static int readHexNumber(final String s, final CastDataProvider castDataProvider, final int n, final int n2, int n3, final ArrayList<Token> list) {
        if (castDataProvider.getMode().zeroExLiteralsAreBinaryStrings) {
            final int n4 = n3;
            char char1;
            char c;
            while (n3 <= n2 && (((char1 = s.charAt(n3)) >= '0' && char1 <= '9') || ((c = (char)(char1 & '\uffdf')) >= 'A' && c <= 'F'))) {
                ++n3;
            }
            if (n3 <= n2 && Character.isJavaIdentifierPart(s.codePointAt(n3))) {
                throw DbException.get(90004, s.substring(n4, n3 + 1));
            }
            list.add(new Token.BinaryStringToken(n4, StringUtils.convertHexToBytes(s.substring(n4, n3))));
            return n3;
        }
        else {
            if (n3 > n2) {
                throw DbException.getSyntaxError(s, n, "Hex number");
            }
            final int n5 = n3;
            long n6 = 0L;
            char c2;
            do {
                c2 = s.charAt(n3);
                if (c2 >= '0' && c2 <= '9') {
                    n6 = (n6 << 4) + c2 - 48L;
                }
                else if ((c2 &= '\uffdf') >= 'A' && c2 <= 'F') {
                    n6 = (n6 << 4) + c2 - 55L;
                }
                else {
                    if (n3 == n5) {
                        throw DbException.getSyntaxError(s, n, "Hex number");
                    }
                    break;
                }
                if (n6 > 2147483647L) {
                    while (++n3 <= n2) {
                        if ((c2 = s.charAt(n3)) < '0' || c2 > '9') {
                            if ((c2 &= '\uffdf') >= 'A' && c2 <= 'F') {
                                continue;
                            }
                            break;
                        }
                    }
                    return finishBigInteger(s, n, n2, n3, n5, n3 <= n2 && c2 == 'L', 16, list);
                }
            } while (++n3 <= n2);
            final boolean b = n3 <= n2 && c2 == 'L';
            if (b) {
                ++n3;
            }
            if (n3 <= n2 && Character.isJavaIdentifierPart(s.codePointAt(n3))) {
                throw DbException.getSyntaxError(s, n, "Hex number");
            }
            list.add(b ? new Token.BigintToken(n5, n6) : new Token.IntegerToken(n5, (int)n6));
            return n3;
        }
    }
    
    private static int readNumeric(final String s, final int n, final int n2, int i, final char c, final ArrayList<Token> list) {
        long n3 = c - '0';
    Label_0177:
        while (i <= n2) {
            final char char1 = s.charAt(i);
            if (char1 < '0' || char1 > '9') {
                switch (char1) {
                    case 46: {
                        return readNumeric(s, n, n2, i, char1, false, false, list);
                    }
                    case 69:
                    case 101: {
                        return readNumeric(s, n, n2, i, char1, false, true, list);
                    }
                    case 76:
                    case 108: {
                        return finishBigInteger(s, n, n2, i, n, true, 10, list);
                    }
                    default: {
                        break Label_0177;
                    }
                }
            }
            else {
                n3 = n3 * 10L + (char1 - '0');
                if (n3 > 2147483647L) {
                    return readNumeric(s, n, n2, i, char1, true, false, list);
                }
                ++i;
            }
        }
        list.add(new Token.IntegerToken(n, (int)n3));
        return i;
    }
    
    private static int readNumeric(final String s, final int beginIndex, final int n, int endIndex, char c, boolean b, boolean b2, final ArrayList<Token> list) {
        if (!b2) {
            while (++endIndex <= n) {
                c = s.charAt(endIndex);
                if (c == '.') {
                    b = false;
                }
                else {
                    if (c < '0' || c > '9') {
                        break;
                    }
                    continue;
                }
            }
        }
        if (endIndex <= n && (c == 'E' || c == 'e')) {
            b = false;
            b2 = true;
            if (endIndex == n) {
                throw DbException.getSyntaxError(s, beginIndex);
            }
            c = s.charAt(++endIndex);
            if (c == '+' || c == '-') {
                if (endIndex == n) {
                    throw DbException.getSyntaxError(s, beginIndex);
                }
                c = s.charAt(++endIndex);
            }
            if (c < '0' || c > '9') {
                throw DbException.getSyntaxError(s, beginIndex);
            }
            while (++endIndex <= n && (c = s.charAt(endIndex)) >= '0' && c <= '9') {}
        }
        if (b) {
            return finishBigInteger(s, beginIndex, n, endIndex, beginIndex, (endIndex < n && c == 'L') || c == 'l', 10, list);
        }
        final String substring = s.substring(beginIndex, endIndex);
        BigDecimal bigDecimal;
        try {
            bigDecimal = new BigDecimal(substring);
        }
        catch (final NumberFormatException ex) {
            throw DbException.get(22018, ex, substring);
        }
        list.add(new Token.ValueToken(beginIndex, b2 ? ValueDecfloat.get(bigDecimal) : ValueNumeric.get(bigDecimal)));
        return endIndex;
    }
    
    private static int finishBigInteger(final String s, final int n, final int n2, int index, final int beginIndex, final boolean b, final int radix, final ArrayList<Token> list) {
        final int endIndex = index;
        if (b) {
            ++index;
        }
        if (radix == 16 && index <= n2 && Character.isJavaIdentifierPart(s.codePointAt(index))) {
            throw DbException.getSyntaxError(s, n, "Hex number");
        }
        final BigInteger bigInteger = new BigInteger(s.substring(beginIndex, endIndex), radix);
        Token.LiteralToken e;
        if (bigInteger.compareTo(ValueBigint.MAX_BI) > 0) {
            if (b) {
                throw DbException.getSyntaxError(s, n);
            }
            e = new Token.ValueToken(n, ValueNumeric.get(bigInteger));
        }
        else {
            e = new Token.BigintToken(beginIndex, bigInteger.longValue());
        }
        list.add(e);
        return index;
    }
    
    private static int skipBracketedComment(final String s, final int n, final int n2, int i) {
        i += 2;
        int j = 1;
    Label_0006:
        while (j > 0) {
            while (i < n2) {
                final char char1 = s.charAt(i++);
                if (char1 == '*') {
                    if (s.charAt(i) == '/') {
                        --j;
                        ++i;
                        continue Label_0006;
                    }
                    continue;
                }
                else {
                    if (char1 != '/' || s.charAt(i) != '*') {
                        continue;
                    }
                    ++j;
                    ++i;
                }
            }
            throw DbException.getSyntaxError(s, n);
        }
        return i;
    }
    
    private static int skipSimpleComment(final String s, final int n, int index) {
        char char1;
        for (index += 2; index <= n && (char1 = s.charAt(index)) != '\n' && char1 != '\r'; ++index) {}
        return index;
    }
    
    private static int parseParameterIndex(final String s, final int n, int index, final ArrayList<Token> list) {
        final int n2 = index;
        long n3 = 0L;
        char char1;
        while (++index <= n && (char1 = s.charAt(index)) >= '0' && char1 <= '9') {
            n3 = n3 * 10L + (char1 - '0');
            if (n3 > 2147483647L) {
                throw DbException.getInvalidValueException("parameter index", n3);
            }
        }
        if (index > n2 + 1 && n3 == 0L) {
            throw DbException.getInvalidValueException("parameter index", n3);
        }
        list.add(new Token.ParameterToken(n2, (int)n3));
        return index;
    }
    
    private static int assignParameterIndex(final ArrayList<Token> list, int n, final BitSet set) {
        final Token.ParameterToken parameterToken = list.get(list.size() - 1);
        int index = parameterToken.index;
        if (index == 0) {
            if (n < 0) {
                throw DbException.get(90123);
            }
            index = (parameterToken.index = ++n);
        }
        else {
            if (n > 0) {
                throw DbException.get(90123);
            }
            n = -1;
        }
        set.set(index - 1);
        return n;
    }
    
    private static void processUescape(final String s, final ArrayList<Token> list) {
        final ListIterator<Token> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            final Token token = listIterator.next();
            if (token.needsUnicodeConversion()) {
                int n = 92;
                Label_0247: {
                    if (listIterator.hasNext()) {
                        final Token token2 = listIterator.next();
                        if (token2.tokenType() == 78) {
                            listIterator.remove();
                            if (listIterator.hasNext()) {
                                final Token token3 = listIterator.next();
                                listIterator.remove();
                                if (token3 instanceof Token.CharacterStringToken) {
                                    final String string = ((Token.CharacterStringToken)token3).string;
                                    if (string.codePointCount(0, string.length()) == 1) {
                                        final int codePoint = string.codePointAt(0);
                                        if (!Character.isWhitespace(codePoint) && (codePoint < 48 || codePoint > 57) && (codePoint < 65 || codePoint > 70) && (codePoint < 97 || codePoint > 102)) {
                                            switch (codePoint) {
                                                default: {
                                                    n = codePoint;
                                                    break Label_0247;
                                                }
                                                case 34:
                                                case 39:
                                                case 43: {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            throw DbException.getSyntaxError(s, token2.start() + 7, "'<Unicode escape character>'");
                        }
                    }
                }
                token.convertUnicode(n);
            }
        }
    }
}
