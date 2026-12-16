// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util;

import java.util.Locale;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;

public final class NativeSql
{
    public static String parse(final String sql, final Context context) throws SQLException {
        if (!sql.contains("{")) {
            return sql;
        }
        ClientParser.LexState state = ClientParser.LexState.Normal;
        char lastChar = '\0';
        boolean singleQuotes = false;
        int lastEscapePart = 0;
        final StringBuilder sb = new StringBuilder();
        final char[] query = sql.toCharArray();
        final int queryLength = query.length;
        int escapeIdx = 0;
        boolean inEscape = false;
        for (int idx = 0; idx < queryLength; ++idx) {
            final char car = query[idx];
            if (state == ClientParser.LexState.Escape && (car != '\'' || !singleQuotes) && (car != '\"' || singleQuotes)) {
                state = ClientParser.LexState.String;
                if (!inEscape) {
                    sb.append(car);
                }
                lastChar = car;
            }
            else {
                switch (car) {
                    case '*': {
                        if (state == ClientParser.LexState.Normal && lastChar == '/') {
                            state = ClientParser.LexState.SlashStarComment;
                            break;
                        }
                        break;
                    }
                    case '/': {
                        if (state == ClientParser.LexState.SlashStarComment && lastChar == '*') {
                            state = ClientParser.LexState.Normal;
                            break;
                        }
                        if (state == ClientParser.LexState.Normal && lastChar == '/') {
                            state = ClientParser.LexState.EOLComment;
                            break;
                        }
                        break;
                    }
                    case '#': {
                        if (state == ClientParser.LexState.Normal) {
                            state = ClientParser.LexState.EOLComment;
                            break;
                        }
                        break;
                    }
                    case '-': {
                        if (state == ClientParser.LexState.Normal && lastChar == '-') {
                            state = ClientParser.LexState.EOLComment;
                            break;
                        }
                        break;
                    }
                    case '\n': {
                        if (state == ClientParser.LexState.EOLComment) {
                            state = ClientParser.LexState.Normal;
                            break;
                        }
                        break;
                    }
                    case '\"': {
                        if (state == ClientParser.LexState.Normal) {
                            state = ClientParser.LexState.String;
                            singleQuotes = false;
                            break;
                        }
                        if (state == ClientParser.LexState.String && !singleQuotes) {
                            state = ClientParser.LexState.Normal;
                            break;
                        }
                        if (state == ClientParser.LexState.Escape) {
                            state = ClientParser.LexState.String;
                            break;
                        }
                        break;
                    }
                    case '\'': {
                        if (state == ClientParser.LexState.Normal) {
                            state = ClientParser.LexState.String;
                            singleQuotes = true;
                            break;
                        }
                        if (state == ClientParser.LexState.String && singleQuotes) {
                            state = ClientParser.LexState.Normal;
                            break;
                        }
                        if (state == ClientParser.LexState.Escape) {
                            state = ClientParser.LexState.String;
                            break;
                        }
                        break;
                    }
                    case '\\': {
                        if (state == ClientParser.LexState.String) {
                            state = ClientParser.LexState.Escape;
                            break;
                        }
                        break;
                    }
                    case '`': {
                        if (state == ClientParser.LexState.Backtick) {
                            state = ClientParser.LexState.Normal;
                            break;
                        }
                        if (state == ClientParser.LexState.Normal) {
                            state = ClientParser.LexState.Backtick;
                            break;
                        }
                        break;
                    }
                    case '{': {
                        if (state == ClientParser.LexState.Normal) {
                            if (!inEscape) {
                                inEscape = true;
                                lastEscapePart = idx;
                            }
                            ++escapeIdx;
                            break;
                        }
                        break;
                    }
                    case '}': {
                        if (state == ClientParser.LexState.Normal && inEscape && --escapeIdx == 0) {
                            final String str = sql.substring(lastEscapePart, idx + 1);
                            final String escapedSeq = resolveEscapes(str, context);
                            sb.append(escapedSeq);
                            inEscape = false;
                            continue;
                        }
                        break;
                    }
                }
                if (!inEscape) {
                    sb.append(car);
                }
                lastChar = car;
            }
        }
        if (inEscape) {
            throw new SQLException("Invalid escape sequence , missing closing '}' character in '" + sql + "'");
        }
        return sb.toString();
    }
    
    private static String resolveEscapes(final String escaped, final Context context) throws SQLException {
        final int endIndex = escaped.length() - 1;
        if (escaped.startsWith("{fn ")) {
            final String resolvedParams = replaceFunctionParameter(escaped.substring(4, endIndex), context);
            return parse(resolvedParams, context);
        }
        if (escaped.startsWith("{oj ")) {
            return parse(escaped.substring(4, endIndex), context);
        }
        if (escaped.startsWith("{d ")) {
            return escaped.substring(3, endIndex);
        }
        if (escaped.startsWith("{t ")) {
            return escaped.substring(3, endIndex);
        }
        if (escaped.startsWith("{ts ")) {
            return escaped.substring(4, endIndex);
        }
        if (escaped.startsWith("{d'")) {
            return escaped.substring(2, endIndex);
        }
        if (escaped.startsWith("{t'")) {
            return escaped.substring(2, endIndex);
        }
        if (escaped.startsWith("{ts'")) {
            return escaped.substring(3, endIndex);
        }
        if (escaped.startsWith("{call ") || escaped.startsWith("{CALL ")) {
            return parse(escaped.substring(1, endIndex), context);
        }
        if (escaped.startsWith("{?")) {
            return parse(escaped.substring(1, endIndex), context);
        }
        if (escaped.startsWith("{ ") || escaped.startsWith("{\n")) {
            for (int i = 2; i < escaped.length(); ++i) {
                if (!Character.isWhitespace(escaped.charAt(i))) {
                    return resolveEscapes("{" + escaped.substring(i), context);
                }
            }
        }
        else if (escaped.startsWith("{\r\n")) {
            for (int i = 3; i < escaped.length(); ++i) {
                if (!Character.isWhitespace(escaped.charAt(i))) {
                    return resolveEscapes("{" + escaped.substring(i), context);
                }
            }
        }
        throw new SQLException("unknown escape sequence " + escaped);
    }
    
    private static String replaceFunctionParameter(final String functionString, final Context context) {
        final char[] input = functionString.toCharArray();
        final StringBuilder sb = new StringBuilder();
        int index;
        for (index = 0; index < input.length; ++index) {
            if (input[index] != ' ') {
                break;
            }
        }
        while (index < input.length && ((input[index] >= 'a' && input[index] <= 'z') || (input[index] >= 'A' && input[index] <= 'Z'))) {
            sb.append(input[index]);
            ++index;
        }
        final String lowerCase;
        final String func = lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        switch (lowerCase) {
            case "convert": {
                final int lastCommaIndex = functionString.lastIndexOf(44);
                final int firstParentheses = functionString.indexOf(40);
                final String value = functionString.substring(firstParentheses + 1, lastCommaIndex);
                for (index = lastCommaIndex + 1; index < input.length && Character.isWhitespace(input[index]); ++index) {}
                int endParam;
                for (endParam = index + 1; endParam < input.length && ((input[endParam] >= 'a' && input[endParam] <= 'z') || (input[endParam] >= 'A' && input[endParam] <= 'Z') || input[endParam] == '_'); ++endParam) {}
                String typeParam = new String(input, index, endParam - index).toUpperCase(Locale.ROOT);
                if (typeParam.startsWith("SQL_")) {
                    typeParam = typeParam.substring(4);
                }
                final String s = typeParam;
                switch (s) {
                    case "BOOLEAN": {
                        return "1=" + value;
                    }
                    case "BIGINT":
                    case "SMALLINT":
                    case "TINYINT": {
                        typeParam = "SIGNED INTEGER";
                        break;
                    }
                    case "BIT": {
                        typeParam = "UNSIGNED INTEGER";
                        break;
                    }
                    case "BLOB":
                    case "VARBINARY":
                    case "LONGVARBINARY":
                    case "ROWID": {
                        typeParam = "BINARY";
                        break;
                    }
                    case "NCHAR":
                    case "CLOB":
                    case "NCLOB":
                    case "DATALINK":
                    case "VARCHAR":
                    case "NVARCHAR":
                    case "LONGVARCHAR":
                    case "LONGNVARCHAR":
                    case "SQLXML":
                    case "LONGNCHAR": {
                        typeParam = "CHAR";
                        break;
                    }
                    case "DOUBLE":
                    case "FLOAT": {
                        if (context.getVersion().isMariaDBServer() || context.getVersion().versionGreaterOrEqual(8, 0, 17)) {
                            typeParam = "DOUBLE";
                            break;
                        }
                        return "0.0+" + value;
                    }
                    case "REAL":
                    case "NUMERIC": {
                        typeParam = "DECIMAL";
                        break;
                    }
                    case "TIMESTAMP": {
                        typeParam = "DATETIME";
                        break;
                    }
                }
                return new String(input, 0, index) + typeParam + new String(input, endParam, input.length - endParam);
            }
            case "timestampdiff":
            case "timestampadd": {
                while (index < input.length && (Character.isWhitespace(input[index]) || input[index] == '(')) {
                    ++index;
                }
                if (index < input.length - 8) {
                    final String paramPrefix = new String(input, index, 8);
                    if ("SQL_TSI_".equals(paramPrefix)) {
                        return new String(input, 0, index) + new String(input, index + 8, input.length - (index + 8));
                    }
                }
                return functionString;
            }
            default: {
                return functionString;
            }
        }
    }
}
