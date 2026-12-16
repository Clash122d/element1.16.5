// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic;

import com.sk89q.jchronic.numerizer.Numerizer;
import java.util.Iterator;
import com.sk89q.jchronic.handlers.Handler;
import com.sk89q.jchronic.utils.Token;
import com.sk89q.jchronic.tags.TimeZone;
import com.sk89q.jchronic.tags.Separator;
import com.sk89q.jchronic.tags.Ordinal;
import com.sk89q.jchronic.tags.Scalar;
import com.sk89q.jchronic.tags.Pointer;
import com.sk89q.jchronic.tags.Grabber;
import java.util.List;
import com.sk89q.jchronic.repeaters.Repeater;
import java.util.LinkedList;
import com.sk89q.jchronic.utils.Span;

public class Chronic
{
    public static final String VERSION = "0.2.3";
    
    private Chronic() {
    }
    
    public static Span parse(final String text) {
        return parse(text, new Options());
    }
    
    public static Span parse(final String text, final Options options) {
        final String normalizedText = preNormalize(text);
        List<Token> tokens = baseTokenize(normalizedText);
        final List<Class> optionScannerClasses = new LinkedList<Class>();
        optionScannerClasses.add(Repeater.class);
        for (final Class optionScannerClass : optionScannerClasses) {
            try {
                tokens = (List)optionScannerClass.getMethod("scan", List.class, Options.class).invoke(null, tokens, options);
            }
            catch (final Throwable e) {
                throw new RuntimeException("Failed to scan tokens.", e);
            }
        }
        final List<Class> scannerClasses = new LinkedList<Class>();
        scannerClasses.add(Grabber.class);
        scannerClasses.add(Pointer.class);
        scannerClasses.add(Scalar.class);
        scannerClasses.add(Ordinal.class);
        scannerClasses.add(Separator.class);
        scannerClasses.add(TimeZone.class);
        for (final Class scannerClass : scannerClasses) {
            try {
                tokens = (List)scannerClass.getMethod("scan", List.class, Options.class).invoke(null, tokens, options);
            }
            catch (final Throwable e2) {
                throw new RuntimeException("Failed to scan tokens.", e2);
            }
        }
        final List<Token> taggedTokens = new LinkedList<Token>();
        for (final Token token : tokens) {
            if (token.isTagged()) {
                taggedTokens.add(token);
            }
        }
        tokens = taggedTokens;
        if (options.isDebug()) {
            System.out.println("Chronic.parse: " + tokens);
        }
        Span span = Handler.tokensToSpan(tokens, options);
        if (options.isGuess()) {
            span = guess(span);
        }
        return span;
    }
    
    protected static String preNormalize(final String text) {
        String normalizedText = text.toLowerCase();
        normalizedText = numericizeNumbers(normalizedText);
        normalizedText = normalizedText.replaceAll("['\"\\.]", "");
        normalizedText = normalizedText.replaceAll("([/\\-,@])", " $1 ");
        normalizedText = normalizedText.replaceAll("\\btoday\\b", "this day");
        normalizedText = normalizedText.replaceAll("\\btomm?orr?ow\\b", "next day");
        normalizedText = normalizedText.replaceAll("\\byesterday\\b", "last day");
        normalizedText = normalizedText.replaceAll("\\bnoon\\b", "12:00");
        normalizedText = normalizedText.replaceAll("\\bmidnight\\b", "24:00");
        normalizedText = normalizedText.replaceAll("\\bbefore now\\b", "past");
        normalizedText = normalizedText.replaceAll("\\bnow\\b", "this second");
        normalizedText = normalizedText.replaceAll("\\b(ago|before)\\b", "past");
        normalizedText = normalizedText.replaceAll("\\bthis past\\b", "last");
        normalizedText = normalizedText.replaceAll("\\bthis last\\b", "last");
        normalizedText = normalizedText.replaceAll("\\b(?:in|during) the (morning)\\b", "$1");
        normalizedText = normalizedText.replaceAll("\\b(?:in the|during the|at) (afternoon|evening|night)\\b", "$1");
        normalizedText = normalizedText.replaceAll("\\btonight\\b", "this night");
        normalizedText = normalizedText.replaceAll("(?=\\w)([ap]m|oclock)\\b", " $1");
        normalizedText = normalizedText.replaceAll("\\b(hence|after|from)\\b", "future");
        normalizedText = numericizeOrdinals(normalizedText);
        return normalizedText;
    }
    
    protected static String numericizeNumbers(final String text) {
        return Numerizer.numerize(text);
    }
    
    protected static String numericizeOrdinals(final String text) {
        return text;
    }
    
    protected static List<Token> baseTokenize(final String text) {
        final String[] words = text.split(" ");
        final List<Token> tokens = new LinkedList<Token>();
        String[] array;
        for (int length = (array = words).length, i = 0; i < length; ++i) {
            final String word = array[i];
            tokens.add(new Token(word));
        }
        return tokens;
    }
    
    public static Span guess(final Span span) {
        if (span == null) {
            return null;
        }
        long guessValue;
        if (span.getWidth() > 1L) {
            guessValue = span.getBegin() + span.getWidth() / 2L;
        }
        else {
            guessValue = span.getBegin();
        }
        final Span guess = new Span(guessValue, guessValue);
        return guess;
    }
}
