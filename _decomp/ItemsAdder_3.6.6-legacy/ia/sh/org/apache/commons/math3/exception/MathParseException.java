// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.exception.util.ExceptionContextProvider;

public class MathParseException extends MathIllegalStateException implements ExceptionContextProvider
{
    private static final long serialVersionUID = -6024911025449780478L;
    
    public MathParseException(final String s, final int i, final Class<?> clazz) {
        this.getContext().addMessage(LocalizedFormats.CANNOT_PARSE_AS_TYPE, s, i, clazz.getName());
    }
    
    public MathParseException(final String s, final int i) {
        this.getContext().addMessage(LocalizedFormats.CANNOT_PARSE, s, i);
    }
}
