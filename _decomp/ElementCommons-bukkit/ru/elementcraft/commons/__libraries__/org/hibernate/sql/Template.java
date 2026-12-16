// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionDescriptor;
import java.util.List;
import java.util.ArrayList;
import java.util.Locale;
import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Set;

public final class Template
{
    private static final Set<String> KEYWORDS;
    private static final Set<String> BEFORE_TABLE_KEYWORDS;
    private static final Set<String> FUNCTION_KEYWORDS;
    private static final Set<String> LITERAL_PREFIXES;
    public static final String PUNCTUATION = "=><!+-*/()',|&`";
    public static final String TEMPLATE = "$PlaceHolder$";
    
    private Template() {
    }
    
    public static String renderTransformerReadFragment(String fragment, final String... columnNames) {
        for (int length = columnNames.length, i = 0; i < length; ++i) {
            final String columnName = columnNames[i];
            fragment = fragment.replace((CharSequence)columnName, "$PlaceHolder$." + columnName);
        }
        return fragment;
    }
    
    public static String renderWhereStringTemplate(final String sqlWhereString, final Dialect dialect, final TypeConfiguration typeConfiguration, final SqmFunctionRegistry functionRegistry) {
        return renderWhereStringTemplate(sqlWhereString, "$PlaceHolder$", dialect, typeConfiguration, functionRegistry);
    }
    
    public static String renderWhereStringTemplate(final String sqlWhereString, final String placeholder, final Dialect dialect, final TypeConfiguration typeConfiguration, final SqmFunctionRegistry functionRegistry) {
        final String symbols = "=><!+-*/()',|&` \n\r\f\t" + dialect.openQuote() + dialect.closeQuote();
        final StringTokenizer tokens = new StringTokenizer(sqlWhereString, symbols, true);
        final StringBuilder result = new StringBuilder();
        boolean quoted = false;
        boolean quotedIdentifier = false;
        boolean beforeTable = false;
        boolean inFromClause = false;
        boolean afterFromTable = false;
        boolean hasMore = tokens.hasMoreTokens();
        String nextToken = hasMore ? tokens.nextToken() : null;
        while (hasMore) {
            String token = nextToken;
            String lcToken = token.toLowerCase(Locale.ROOT);
            hasMore = tokens.hasMoreTokens();
            nextToken = (hasMore ? tokens.nextToken() : null);
            boolean isQuoteCharacter = false;
            if (!quotedIdentifier && "'".equals(token)) {
                quoted = !quoted;
                isQuoteCharacter = true;
            }
            if (!quoted) {
                boolean isOpenQuote;
                if ("`".equals(token)) {
                    isOpenQuote = !quotedIdentifier;
                    lcToken = (token = (isOpenQuote ? Character.toString(dialect.openQuote()) : Character.toString(dialect.closeQuote())));
                    quotedIdentifier = isOpenQuote;
                    isQuoteCharacter = true;
                }
                else if (!quotedIdentifier && dialect.openQuote() == token.charAt(0)) {
                    isOpenQuote = true;
                    quotedIdentifier = true;
                    isQuoteCharacter = true;
                }
                else if (quotedIdentifier && dialect.closeQuote() == token.charAt(0)) {
                    quotedIdentifier = false;
                    isQuoteCharacter = true;
                    isOpenQuote = false;
                }
                else {
                    isOpenQuote = false;
                }
                if (isOpenQuote) {
                    result.append(placeholder).append('.');
                }
            }
            final boolean quotedOrWhitespace = quoted || quotedIdentifier || isQuoteCharacter || token.isBlank();
            if (quotedOrWhitespace) {
                result.append(token);
            }
            else if (beforeTable) {
                result.append(token);
                beforeTable = false;
                afterFromTable = true;
            }
            else if (afterFromTable) {
                if (!"as".equals(lcToken)) {
                    afterFromTable = false;
                }
                result.append(token);
            }
            else if (isNamedParameter(token)) {
                result.append(token);
            }
            else if (isExtractFunction(lcToken, nextToken)) {
                handleExtractFunction(placeholder, dialect, typeConfiguration, functionRegistry, tokens, result);
                hasMore = tokens.hasMoreTokens();
                nextToken = (hasMore ? tokens.nextToken() : null);
            }
            else if (isTrimFunction(lcToken, nextToken)) {
                handleTrimFunction(placeholder, dialect, typeConfiguration, functionRegistry, tokens, result);
                hasMore = tokens.hasMoreTokens();
                nextToken = (hasMore ? tokens.nextToken() : null);
            }
            else if (isIdentifier(token) && !isFunctionOrKeyword(lcToken, nextToken, dialect, typeConfiguration, functionRegistry) && !isLiteral(lcToken, nextToken, sqlWhereString, symbols, tokens)) {
                result.append(placeholder).append('.').append(dialect.quote(token));
            }
            else {
                if (Template.BEFORE_TABLE_KEYWORDS.contains(lcToken)) {
                    beforeTable = true;
                    inFromClause = true;
                }
                else if (inFromClause && ",".equals(lcToken)) {
                    beforeTable = true;
                }
                if (isBoolean(token)) {
                    token = dialect.toBooleanValueString(Boolean.parseBoolean(token));
                }
                result.append(token);
            }
            if (inFromClause && Template.KEYWORDS.contains(lcToken) && !Template.BEFORE_TABLE_KEYWORDS.contains(lcToken)) {
                inFromClause = false;
            }
        }
        return result.toString();
    }
    
    private static boolean isTrimFunction(final String lcToken, final String nextToken) {
        return "trim".equals(lcToken) && "(".equals(nextToken);
    }
    
    private static boolean isExtractFunction(final String lcToken, final String nextToken) {
        return "extract".equals(lcToken) && "(".equals(nextToken);
    }
    
    private static boolean isLiteral(final String lcToken, final String next, final String sqlWhereString, final String symbols, final StringTokenizer tokens) {
        if (!Template.LITERAL_PREFIXES.contains(lcToken) || next == null) {
            return false;
        }
        if ("'".equals(next)) {
            return true;
        }
        if (!next.isBlank()) {
            return false;
        }
        final StringTokenizer lookahead = new StringTokenizer(sqlWhereString, symbols, true);
        while (lookahead.countTokens() > tokens.countTokens() + 1) {
            lookahead.nextToken();
        }
        if (lookahead.hasMoreTokens()) {
            String nextToken;
            do {
                nextToken = lookahead.nextToken().toLowerCase(Locale.ROOT);
            } while (nextToken.isBlank() && lookahead.hasMoreTokens());
            return "'".equals(nextToken) || (lcToken.equals("time") && "with".equals(nextToken)) || (lcToken.equals("timestamp") && "with".equals(nextToken)) || (lcToken.equals("time") && "zone".equals(nextToken));
        }
        return false;
    }
    
    private static void handleTrimFunction(final String placeholder, final Dialect dialect, final TypeConfiguration typeConfiguration, final SqmFunctionRegistry functionRegistry, final StringTokenizer tokens, final StringBuilder result) {
        final List<String> operands = new ArrayList<String>();
        final StringBuilder builder = new StringBuilder();
        boolean hasMoreOperands = true;
        String operandToken = tokens.nextToken();
        final String lowerCase = operandToken.toLowerCase(Locale.ROOT);
        switch (lowerCase) {
            case "leading":
            case "trailing":
            case "both": {
                operands.add(operandToken);
                if (hasMoreOperands = tokens.hasMoreTokens()) {
                    operandToken = tokens.nextToken();
                    break;
                }
                break;
            }
        }
        boolean quotedOperand = false;
        for (int parenthesis = 0; hasMoreOperands; hasMoreOperands = (tokens.hasMoreTokens() && (parenthesis != 0 || !")".equals(operandToken)))) {
            final boolean isQuote = "'".equals(operandToken);
            if (isQuote) {
                quotedOperand = !quotedOperand;
                if (!quotedOperand) {
                    operands.add(builder.append('\'').toString());
                    builder.setLength();
                }
                else {
                    builder.append('\'');
                }
            }
            else if (quotedOperand) {
                builder.append(operandToken);
            }
            else if (parenthesis != 0) {
                builder.append(operandToken);
                final String s = operandToken;
                switch (s) {
                    case "(": {
                        ++parenthesis;
                        break;
                    }
                    case ")": {
                        --parenthesis;
                        break;
                    }
                }
            }
            else {
                builder.append(operandToken);
                final String lowerCase2 = operandToken.toLowerCase(Locale.ROOT);
                switch (lowerCase2) {
                    case "(": {
                        ++parenthesis;
                        break;
                    }
                    case ")": {
                        --parenthesis;
                        break;
                    }
                    case "from": {
                        if (builder.length() != 0) {
                            operands.add(builder.substring());
                            builder.setLength();
                            operands.add(operandToken);
                            break;
                        }
                        break;
                    }
                }
            }
            operandToken = tokens.nextToken();
        }
        if (builder.length() != 0) {
            operands.add(builder.toString());
        }
        final TrimOperands trimOperands = new TrimOperands(operands);
        result.append("trim(");
        if (trimOperands.trimSpec != null) {
            result.append(trimOperands.trimSpec).append(' ');
        }
        if (trimOperands.trimChar != null) {
            if (trimOperands.trimChar.startsWith("'") && trimOperands.trimChar.endsWith("'")) {
                result.append(trimOperands.trimChar);
            }
            else {
                result.append(renderWhereStringTemplate(trimOperands.trimSpec, placeholder, dialect, typeConfiguration, functionRegistry));
            }
            result.append(' ');
        }
        if (trimOperands.from != null) {
            result.append(trimOperands.from).append(' ');
        }
        else if (trimOperands.trimSpec != null || trimOperands.trimChar != null) {
            result.append("from ");
        }
        result.append(renderWhereStringTemplate(trimOperands.trimSource, placeholder, dialect, typeConfiguration, functionRegistry)).append(')');
    }
    
    private static void handleExtractFunction(final String placeholder, final Dialect dialect, final TypeConfiguration typeConfiguration, final SqmFunctionRegistry functionRegistry, final StringTokenizer tokens, final StringBuilder result) {
        final String field = extractUntil(tokens, "from");
        final String source = renderWhereStringTemplate(extractUntil(tokens, ")"), placeholder, dialect, typeConfiguration, functionRegistry);
        result.append("extract(").append(field).append(" from ").append(source).append(')');
    }
    
    public static List<String> collectColumnNames(final String sql, final Dialect dialect, final TypeConfiguration typeConfiguration, final SqmFunctionRegistry functionRegistry) {
        return collectColumnNames(renderWhereStringTemplate(sql, dialect, typeConfiguration, functionRegistry));
    }
    
    public static List<String> collectColumnNames(final String template) {
        final List<String> names = new ArrayList<String>();
        int begin = 0;
        int match;
    Label_0010:
        while ((match = template.indexOf("$PlaceHolder$", begin)) >= 0) {
            while (true) {
                int loc;
                int start;
                for (start = (loc = match + "$PlaceHolder$".length() + 1); loc != template.length() - 1; ++loc) {
                    final char ch = template.charAt(loc);
                    if ("=><!+-*/()',|&`".indexOf(ch) >= 0 || " \n\r\f\t".indexOf(ch) >= 0) {
                        names.add(template.substring(start, loc));
                        begin = loc;
                        continue Label_0010;
                    }
                }
                names.add(template.substring(start));
                begin = template.length();
                continue;
            }
        }
        return names;
    }
    
    private static String extractUntil(final StringTokenizer tokens, final String delimiter) {
        final StringBuilder valueBuilder = new StringBuilder();
        for (String token = tokens.nextToken(); !delimiter.equalsIgnoreCase(token); token = tokens.nextToken()) {
            valueBuilder.append(token);
        }
        return valueBuilder.toString().trim();
    }
    
    private static boolean isNamedParameter(final String token) {
        return token.startsWith(":");
    }
    
    private static boolean isFunctionOrKeyword(final String lcToken, final String nextToken, final Dialect dialect, final TypeConfiguration typeConfiguration, final SqmFunctionRegistry functionRegistry) {
        return "(".equals(nextToken) || (!"date".equals(lcToken) && !"time".equals(lcToken) && (Template.KEYWORDS.contains(lcToken) || isType(lcToken, typeConfiguration) || isFunction(lcToken, nextToken, functionRegistry) || dialect.getKeywords().contains(lcToken) || Template.FUNCTION_KEYWORDS.contains(lcToken)));
    }
    
    private static boolean isType(final String lcToken, final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getDdlTypeRegistry().isTypeNameRegistered(lcToken);
    }
    
    private static boolean isFunction(final String lcToken, final String nextToken, final SqmFunctionRegistry functionRegistry) {
        if ("(".equals(nextToken)) {
            return true;
        }
        final SqmFunctionDescriptor function = functionRegistry.findFunctionDescriptor(lcToken);
        return function != null;
    }
    
    private static boolean isIdentifier(final String token) {
        return !isBoolean(token) && (token.charAt(0) == '`' || (Character.isLetter(token.charAt(0)) && token.indexOf(46) < 0));
    }
    
    private static boolean isBoolean(final String token) {
        return "true".equals(token) || "false".equals(token);
    }
    
    static {
        KEYWORDS = new HashSet<String>();
        BEFORE_TABLE_KEYWORDS = new HashSet<String>();
        FUNCTION_KEYWORDS = new HashSet<String>();
        LITERAL_PREFIXES = new HashSet<String>();
        Template.KEYWORDS.add("and");
        Template.KEYWORDS.add("or");
        Template.KEYWORDS.add("not");
        Template.KEYWORDS.add("like");
        Template.KEYWORDS.add("escape");
        Template.KEYWORDS.add("is");
        Template.KEYWORDS.add("in");
        Template.KEYWORDS.add("between");
        Template.KEYWORDS.add("null");
        Template.KEYWORDS.add("select");
        Template.KEYWORDS.add("distinct");
        Template.KEYWORDS.add("from");
        Template.KEYWORDS.add("join");
        Template.KEYWORDS.add("inner");
        Template.KEYWORDS.add("outer");
        Template.KEYWORDS.add("left");
        Template.KEYWORDS.add("right");
        Template.KEYWORDS.add("on");
        Template.KEYWORDS.add("where");
        Template.KEYWORDS.add("having");
        Template.KEYWORDS.add("group");
        Template.KEYWORDS.add("order");
        Template.KEYWORDS.add("by");
        Template.KEYWORDS.add("desc");
        Template.KEYWORDS.add("asc");
        Template.KEYWORDS.add("limit");
        Template.KEYWORDS.add("any");
        Template.KEYWORDS.add("some");
        Template.KEYWORDS.add("exists");
        Template.KEYWORDS.add("all");
        Template.KEYWORDS.add("union");
        Template.KEYWORDS.add("minus");
        Template.KEYWORDS.add("except");
        Template.KEYWORDS.add("intersect");
        Template.KEYWORDS.add("partition");
        Template.BEFORE_TABLE_KEYWORDS.add("from");
        Template.BEFORE_TABLE_KEYWORDS.add("join");
        Template.FUNCTION_KEYWORDS.add("as");
        Template.FUNCTION_KEYWORDS.add("leading");
        Template.FUNCTION_KEYWORDS.add("trailing");
        Template.FUNCTION_KEYWORDS.add("from");
        Template.FUNCTION_KEYWORDS.add("case");
        Template.FUNCTION_KEYWORDS.add("when");
        Template.FUNCTION_KEYWORDS.add("then");
        Template.FUNCTION_KEYWORDS.add("else");
        Template.FUNCTION_KEYWORDS.add("end");
        Template.LITERAL_PREFIXES.add("n");
        Template.LITERAL_PREFIXES.add("x");
        Template.LITERAL_PREFIXES.add("varbyte");
        Template.LITERAL_PREFIXES.add("bx");
        Template.LITERAL_PREFIXES.add("bytea");
        Template.LITERAL_PREFIXES.add("date");
        Template.LITERAL_PREFIXES.add("time");
        Template.LITERAL_PREFIXES.add("timestamp");
        Template.LITERAL_PREFIXES.add("zone");
    }
    
    private static class TrimOperands
    {
        private final String trimSpec;
        private final String trimChar;
        private final String from;
        private final String trimSource;
        
        private TrimOperands(final List<String> operands) {
            final int size = operands.size();
            if (size == 1) {
                this.trimSpec = null;
                this.trimChar = null;
                this.from = null;
                this.trimSource = operands.get(0);
            }
            else if (size == 4) {
                this.trimSpec = operands.get(0);
                this.trimChar = operands.get(1);
                this.from = operands.get(2);
                this.trimSource = operands.get(3);
            }
            else {
                if (size < 1 || size > 4) {
                    throw new HibernateException("Unexpected number of trim function operands : " + size);
                }
                this.trimSource = operands.get(size - 1);
                if (!"from".equals(operands.get(size - 2))) {
                    throw new HibernateException("Expecting FROM, found : " + (String)operands.get(size - 2));
                }
                this.from = operands.get(size - 2);
                if ("leading".equalsIgnoreCase(operands.get(0)) || "trailing".equalsIgnoreCase(operands.get(0)) || "both".equalsIgnoreCase(operands.get(0))) {
                    this.trimSpec = operands.get(0);
                    this.trimChar = null;
                }
                else {
                    this.trimSpec = null;
                    if (size - 2 == 0) {
                        this.trimChar = null;
                    }
                    else {
                        this.trimChar = operands.get(0);
                    }
                }
            }
        }
    }
}
