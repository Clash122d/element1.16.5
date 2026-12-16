// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import java.util.UUID;
import java.net.URL;
import java.net.URI;
import java.util.regex.Pattern;

public final class Scalars
{
    public static final ScalarSerializer<Boolean> BOOLEAN;
    public static final ScalarSerializer<String> STRING;
    public static final ScalarSerializer<Character> CHAR;
    public static final ScalarSerializer<Enum<?>> ENUM;
    public static final ScalarSerializer<Pattern> PATTERN;
    public static final ScalarSerializer<URI> URI;
    public static final ScalarSerializer<URL> URL;
    public static final ScalarSerializer<UUID> UUID;
    public static final ScalarSerializer<Byte> BYTE;
    public static final ScalarSerializer<Short> SHORT;
    public static final ScalarSerializer<Integer> INTEGER;
    public static final ScalarSerializer<Long> LONG;
    public static final ScalarSerializer<Float> FLOAT;
    public static final ScalarSerializer<Double> DOUBLE;
    
    private Scalars() {
    }
    
    static {
        BOOLEAN = new BooleanSerializer();
        STRING = new StringSerializer();
        CHAR = new CharSerializer();
        ENUM = new EnumValueSerializer();
        PATTERN = new PatternSerializer();
        URI = new UriSerializer();
        URL = new UrlSerializer();
        UUID = new UuidSerializer();
        BYTE = NumericSerializers.BYTE;
        SHORT = NumericSerializers.SHORT;
        INTEGER = NumericSerializers.INTEGER;
        LONG = NumericSerializers.LONG;
        FLOAT = NumericSerializers.FLOAT;
        DOUBLE = NumericSerializers.DOUBLE;
    }
}
