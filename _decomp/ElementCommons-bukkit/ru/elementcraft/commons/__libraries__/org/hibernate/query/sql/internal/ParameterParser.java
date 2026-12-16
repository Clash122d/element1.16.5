// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ParameterLabelException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryParameterException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterRecognizer;
import java.util.BitSet;

public class ParameterParser
{
    private static final String HQL_SEPARATORS = " \n\r\f\t,;()=<>&|+-=/*'^![]#~\\";
    private static final BitSet HQL_SEPARATORS_BITSET;
    
    private ParameterParser() {
    }
    
    public static void parse(final String sqlString, final ParameterRecognizer recognizer, final boolean nativeJdbcParametersIgnored) throws QueryException {
        checkIsNotAFunctionCall(sqlString);
        final int stringLength = sqlString.length();
        boolean inSingleQuotes = false;
        boolean inDoubleQuotes = false;
        boolean inLineComment = false;
        boolean inDelimitedComment = false;
        for (int indx = 0; indx < stringLength; ++indx) {
            final char c = sqlString.charAt(indx);
            final boolean lastCharacter = indx == stringLength - 1;
            if (inSingleQuotes) {
                recognizer.other(c);
                if ('\'' == c) {
                    inSingleQuotes = false;
                }
            }
            else if (inDoubleQuotes) {
                recognizer.other(c);
                if ('\"' == c) {
                    inDoubleQuotes = false;
                }
            }
            else if (inDelimitedComment) {
                recognizer.other(c);
                if (!lastCharacter && '*' == c && '/' == sqlString.charAt(indx + 1)) {
                    inDelimitedComment = false;
                    recognizer.other(sqlString.charAt(indx + 1));
                    ++indx;
                }
            }
            else if (inLineComment) {
                recognizer.other(c);
                if ('\n' == c) {
                    inLineComment = false;
                }
                else if ('\r' == c) {
                    inLineComment = false;
                    if (!lastCharacter && '\n' == sqlString.charAt(indx + 1)) {
                        recognizer.other(sqlString.charAt(indx + 1));
                        ++indx;
                    }
                }
            }
            else if (!lastCharacter && '/' == c && '*' == sqlString.charAt(indx + 1)) {
                inDelimitedComment = true;
                recognizer.other(c);
                recognizer.other(sqlString.charAt(indx + 1));
                ++indx;
            }
            else if ('-' == c) {
                recognizer.other(c);
                if (!lastCharacter && '-' == sqlString.charAt(indx + 1)) {
                    inLineComment = true;
                    recognizer.other(sqlString.charAt(indx + 1));
                    ++indx;
                }
            }
            else if ('\"' == c) {
                inDoubleQuotes = true;
                recognizer.other(c);
            }
            else if ('\'' == c) {
                inSingleQuotes = true;
                recognizer.other(c);
            }
            else if ('\\' == c) {
                recognizer.other(sqlString.charAt(++indx));
            }
            else if (c == ':') {
                if (indx < stringLength - 1 && Character.isJavaIdentifierStart(sqlString.charAt(indx + 1))) {
                    final int right = StringHelper.firstIndexOfChar(sqlString, ParameterParser.HQL_SEPARATORS_BITSET, indx + 1);
                    final int chopLocation = (right < 0) ? sqlString.length() : right;
                    final String param = sqlString.substring(indx + 1, chopLocation);
                    if (param.isEmpty()) {
                        throw new QueryParameterException("Space is not allowed after parameter prefix ':'", sqlString);
                    }
                    recognizer.namedParameter(param, indx);
                    indx = chopLocation - 1;
                }
                else if (indx < stringLength - 3 && sqlString.charAt(indx + 1) == ':' && sqlString.charAt(indx + 2) == ':' && sqlString.charAt(indx + 3) == ':') {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedNativeQueryColonEscaping("::::", "::");
                    recognizer.other(':');
                    recognizer.other(':');
                    indx += 3;
                }
                else if (indx < stringLength - 2 && sqlString.charAt(indx + 1) == ':' && sqlString.charAt(indx + 2) == '=') {
                    DeprecationLogger.DEPRECATION_LOGGER.deprecatedNativeQueryColonEscaping("::=", ":=");
                    recognizer.other(':');
                    recognizer.other('=');
                    indx += 2;
                }
                else {
                    recognizer.other(':');
                    while (indx < stringLength - 1 && sqlString.charAt(indx + 1) == ':') {
                        ++indx;
                        recognizer.other(':');
                    }
                }
            }
            else if (c == '?') {
                if (indx < stringLength - 1 && Character.isDigit(sqlString.charAt(indx + 1))) {
                    final int right = StringHelper.firstIndexOfChar(sqlString, " \n\r\f\t,;()=<>&|+-=/*'^![]#~\\", indx + 1);
                    final int chopLocation = (right < 0) ? sqlString.length() : right;
                    final String param = sqlString.substring(indx + 1, chopLocation);
                    try {
                        recognizer.jpaPositionalParameter(Integer.parseInt(param), indx);
                        indx = chopLocation - 1;
                    }
                    catch (final NumberFormatException e) {
                        throw new ParameterLabelException("Ordinal parameter label was not an integer");
                    }
                }
                else if (!nativeJdbcParametersIgnored) {
                    recognizer.ordinalParameter(indx);
                }
            }
            else {
                recognizer.other(c);
            }
        }
        recognizer.complete();
    }
    
    public static void parse(final String sqlString, final ParameterRecognizer recognizer) throws QueryException {
        parse(sqlString, recognizer, false);
    }
    
    private static void checkIsNotAFunctionCall(final String sqlString) {
        final String trimmed = sqlString.trim();
        if (!trimmed.startsWith("{") || !trimmed.endsWith("}")) {
            return;
        }
        final int chopLocation = trimmed.indexOf("call");
        if (chopLocation <= 0) {
            return;
        }
        final String checkString = trimmed.substring(1, chopLocation + 4);
        final String fixture = "?=call";
        int fixturePosition = 0;
        boolean matches = true;
        for (int max = checkString.length(), i = 0; i < max; ++i) {
            final char c = Character.toLowerCase(checkString.charAt(i));
            if (!Character.isWhitespace(c)) {
                if (c != "?=call".charAt(fixturePosition)) {
                    matches = false;
                    break;
                }
                ++fixturePosition;
            }
        }
        if (matches) {
            throw new UnsupportedOperationException("Recognizing native query as a function call is no longer supported");
        }
    }
    
    static {
        HQL_SEPARATORS_BITSET = new BitSet();
        for (int i = 0; i < " \n\r\f\t,;()=<>&|+-=/*'^![]#~\\".length(); ++i) {
            ParameterParser.HQL_SEPARATORS_BITSET.set(" \n\r\f\t,;()=<>&|+-=/*'^![]#~\\".charAt(i));
        }
    }
}
