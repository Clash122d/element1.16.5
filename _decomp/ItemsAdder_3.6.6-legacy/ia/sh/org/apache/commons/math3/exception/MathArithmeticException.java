// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.exception.util.ExceptionContext;
import ia.sh.org.apache.commons.math3.exception.util.ExceptionContextProvider;

public class MathArithmeticException extends ArithmeticException implements ExceptionContextProvider
{
    private static final long serialVersionUID = -6024911025449780478L;
    private final ExceptionContext context;
    
    public MathArithmeticException() {
        (this.context = new ExceptionContext(this)).addMessage(LocalizedFormats.ARITHMETIC_EXCEPTION, new Object[0]);
    }
    
    public MathArithmeticException(final Localizable localizable, final Object... array) {
        (this.context = new ExceptionContext(this)).addMessage(localizable, array);
    }
    
    public ExceptionContext getContext() {
        return this.context;
    }
    
    @Override
    public String getMessage() {
        return this.context.getMessage();
    }
    
    @Override
    public String getLocalizedMessage() {
        return this.context.getLocalizedMessage();
    }
}
