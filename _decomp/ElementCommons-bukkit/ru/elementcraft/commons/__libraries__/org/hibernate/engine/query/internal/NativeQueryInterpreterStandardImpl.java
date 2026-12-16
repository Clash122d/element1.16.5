// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal.ParameterParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterRecognizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.spi.NativeQueryInterpreter;

public class NativeQueryInterpreterStandardImpl implements NativeQueryInterpreter
{
    public static final NativeQueryInterpreterStandardImpl NATIVE_QUERY_INTERPRETER;
    private final boolean nativeJdbcParametersIgnored;
    
    public NativeQueryInterpreterStandardImpl(final boolean nativeJdbcParametersIgnored) {
        this.nativeJdbcParametersIgnored = nativeJdbcParametersIgnored;
    }
    
    @Override
    public void recognizeParameters(final String nativeQuery, final ParameterRecognizer recognizer) {
        ParameterParser.parse(nativeQuery, recognizer, this.nativeJdbcParametersIgnored);
    }
    
    static {
        NATIVE_QUERY_INTERPRETER = new NativeQueryInterpreterStandardImpl(false);
    }
}
