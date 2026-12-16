// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.math;

import org.by1337.blib.text.MessageFormatter;
import org.by1337.blib.lang.Lang;
import java.util.Objects;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.text.ParseException;
import org.by1337.blib.BLib;

public class DoubleMathParser extends AbstractMathParser<Double>
{
    private static final DoubleMathParser INSTANCE;
    private static final double TRUE = 1.0;
    private static final double FALSE = 0.0;
    
    protected DoubleMathParser() {
        super(1.0, 0.0, Double::parseDouble);
    }
    
    public static String mathSafe(final String input) {
        return mathSafe(input, true);
    }
    
    public static String mathSafe(final String input, final boolean replaceStrings) {
        try {
            return math(input, replaceStrings);
        }
        catch (final ParseException e) {
            BLib.getApi().getMessage().error(e);
            return input;
        }
    }
    
    public static String mathSafeReplacePlaceholders(final String input) {
        return mathSafeReplacePlaceholders(input, true);
    }
    
    public static String mathSafeReplacePlaceholders(final String input, final boolean replaceStrings) {
        try {
            return mathReplacePlaceholders(input, replaceStrings);
        }
        catch (final ParseException e) {
            BLib.getApi().getMessage().error(e);
            return input;
        }
    }
    
    public static String mathReplacePlaceholders(String input, final boolean replaceStrings) throws ParseException {
        final String pattern = "math\\[(.*?)]";
        final Pattern regexPattern = Pattern.compile(pattern);
        final Matcher matcher = regexPattern.matcher(input);
        while (matcher.find()) {
            final String group = matcher.group(1);
            input = input.replace(matcher.group(0), math(group, replaceStrings));
        }
        return input;
    }
    
    public static String math(final String input) throws ParseException {
        return math(input, false);
    }
    
    public static String math(final String input, final boolean replaceStrings) throws ParseException {
        String s = replaceStrings ? replaceStrings(input) : input;
        s = s.replace(" ", "");
        final List<Lexeme> list = DoubleMathParser.INSTANCE.parseExp(s);
        final LexemeBuffer buffer = new LexemeBuffer(list);
        return input.replace(input, String.valueOf(((AbstractMathParser<Object>)DoubleMathParser.INSTANCE).analyze(buffer)));
    }
    
    public static String replaceStrings(final String s) {
        final String step1 = s.replaceAll("\\btrue\\b", "1");
        final String step2 = step1.replaceAll("\\bfalse\\b", "0");
        final Pattern pattern = Pattern.compile("([^\\s=><!^%()&|+\\-*/.E\\d]+)");
        final Matcher matcher = pattern.matcher(step2);
        final StringBuilder resultBuffer = new StringBuilder();
        while (matcher.find()) {
            final String replacement = String.valueOf(matcher.group().hashCode());
            matcher.appendReplacement(resultBuffer, replacement);
        }
        matcher.appendTail(resultBuffer);
        return resultBuffer.toString();
    }
    
    @Override
    protected Double mul(final Double v, final Double v1) {
        return v * v1;
    }
    
    @Override
    protected Double div(final Double v, final Double v1) {
        return v / v1;
    }
    
    @Override
    protected Double modulus(final Double v, final Double v1) {
        return v % v1;
    }
    
    @Override
    protected Double add(final Double v, final Double v1) {
        return v + v1;
    }
    
    @Override
    protected Double sub(final Double v, final Double v1) {
        return v - v1;
    }
    
    @Override
    protected boolean equalTo(final Double v, final Double v1) {
        return Objects.equals(v, v1);
    }
    
    @Override
    protected boolean notEqualTo(final Double v, final Double v1) {
        return !this.equalTo(v, v1);
    }
    
    @Override
    protected boolean lessThan(final Double v, final Double v1) {
        return v < v1;
    }
    
    @Override
    protected boolean greaterThan(final Double v, final Double v1) {
        return v > v1;
    }
    
    @Override
    protected boolean greaterThanOrEqualTo(final Double v, final Double v1) {
        return v >= v1;
    }
    
    @Override
    protected boolean lessThanOrEqualTo(final Double v, final Double v1) {
        return v <= v1;
    }
    
    @Override
    protected Double opMinus(final Double val) {
        return -val;
    }
    
    @Override
    protected int defaultTextParser(char c, int pos, final String expText, final List<Lexeme> lexemes) throws ParseException {
        if ((c <= '9' && c >= '0') || c == '.' || c == 'E') {
            final StringBuilder sb = new StringBuilder();
            do {
                sb.append(c);
                if (++pos >= expText.length()) {
                    break;
                }
                c = expText.charAt(pos);
            } while ((c <= '9' && c >= '0') || c == '.' || c == 'E');
            lexemes.add(new Lexeme(LexemeType.NUMBER, sb.toString()));
        }
        else {
            if (c != ' ') {
                throw new ParseException(MessageFormatter.apply(Lang.getMessage("unexpected-character"), c), pos);
            }
            ++pos;
        }
        return pos;
    }
    
    static {
        INSTANCE = new DoubleMathParser();
    }
}
