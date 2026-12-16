// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.math;

import java.util.Objects;
import org.by1337.blib.text.MessageFormatter;
import org.by1337.blib.lang.Lang;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.text.ParseException;
import org.by1337.blib.BLib;

public class MathParser extends AbstractMathParser<Long>
{
    private static final MathParser INSTANCE;
    public static final long TRUE = 1L;
    public static final long FALSE = 0L;
    
    public MathParser() {
        super(1L, 0L, Long::parseLong);
    }
    
    @Deprecated
    public static String mathSave(final String input) {
        return mathSafe(input, true);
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
    
    @Deprecated
    public static String mathSave(final String input, final boolean replaceStrings) {
        return mathSafe(input, replaceStrings);
    }
    
    public static String math(final String input) throws ParseException {
        return math(input, true);
    }
    
    public static String math(String input, final boolean replaceStrings) throws ParseException {
        final String pattern = "math\\[(.*?)]";
        final Pattern regexPattern = Pattern.compile(pattern);
        final Matcher matcher = regexPattern.matcher(input);
        while (matcher.find()) {
            String s = replaceStrings ? replaceStrings(matcher.group(1)) : matcher.group(1);
            s = s.replace(" ", "");
            final List<Lexeme> list = MathParser.INSTANCE.parseExp(s);
            final LexemeBuffer buffer = new LexemeBuffer(list);
            input = input.replace(matcher.group(0), String.valueOf(((AbstractMathParser<Object>)MathParser.INSTANCE).analyze(buffer)));
        }
        return input;
    }
    
    public static String replaceStrings(final String s) {
        final String step1 = s.replaceAll("\\btrue\\b", "1");
        final String step2 = step1.replaceAll("\\bfalse\\b", "0");
        final Pattern pattern = Pattern.compile("([^\\s=><!^%()&|+\\-*/\\d]+)");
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
    protected int defaultTextParser(char c, int pos, final String expText, final List<Lexeme> lexemes) throws ParseException {
        if (c <= '9' && c >= '0') {
            final StringBuilder sb = new StringBuilder();
            do {
                sb.append(c);
                if (++pos >= expText.length()) {
                    break;
                }
                c = expText.charAt(pos);
            } while (c <= '9' && c >= '0');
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
    
    @Override
    protected Long mul(final Long v, final Long v1) {
        return v * v1;
    }
    
    @Override
    protected Long div(final Long v, final Long v1) {
        return v / v1;
    }
    
    @Override
    protected Long modulus(final Long v, final Long v1) {
        return v % v1;
    }
    
    @Override
    protected Long add(final Long v, final Long v1) {
        return v + v1;
    }
    
    @Override
    protected Long sub(final Long v, final Long v1) {
        return v - v1;
    }
    
    @Override
    protected boolean equalTo(final Long v, final Long v1) {
        return Objects.equals(v, v1);
    }
    
    @Override
    protected boolean notEqualTo(final Long v, final Long v1) {
        return !this.equalTo(v, v1);
    }
    
    @Override
    protected boolean lessThan(final Long v, final Long v1) {
        return v < v1;
    }
    
    @Override
    protected boolean greaterThan(final Long v, final Long v1) {
        return v > v1;
    }
    
    @Override
    protected boolean greaterThanOrEqualTo(final Long v, final Long v1) {
        return v >= v1;
    }
    
    @Override
    protected boolean lessThanOrEqualTo(final Long v, final Long v1) {
        return v <= v1;
    }
    
    @Override
    protected Long opMinus(final Long val) {
        return -val;
    }
    
    static {
        INSTANCE = new MathParser();
    }
}
