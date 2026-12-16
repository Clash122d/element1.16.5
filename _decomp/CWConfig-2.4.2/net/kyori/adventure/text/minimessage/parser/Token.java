// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.parser;

import net.kyori.examination.Examiner;
import net.kyori.examination.string.StringExaminer;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import net.kyori.examination.Examinable;

public final class Token implements Examinable
{
    private final String value;
    private final TokenType type;
    
    public Token(final TokenType type) {
        this(type, type.value());
    }
    
    public Token(final String value) {
        this(TokenType.STRING, value);
    }
    
    public Token(final TokenType type, final String value) {
        this.type = type;
        this.value = value;
    }
    
    public TokenType type() {
        return this.type;
    }
    
    public String value() {
        return this.value;
    }
    
    public static boolean oneString(final List<Token> tokens) {
        return tokens.size() == 1 && tokens.get(0).type() == TokenType.STRING;
    }
    
    public static String asValueString(final List<Token> args) {
        return args.stream().map((Function<? super Object, ?>)Token::value).collect((Collector<? super Object, ?, String>)Collectors.joining());
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("type", this.type), ExaminableProperty.of("value", this.value) });
    }
    
    @Override
    public String toString() {
        return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
    }
}
