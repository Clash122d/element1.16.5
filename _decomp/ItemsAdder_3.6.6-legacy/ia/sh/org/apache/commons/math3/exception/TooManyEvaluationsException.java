// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;

public class TooManyEvaluationsException extends MaxCountExceededException
{
    private static final long serialVersionUID = 4330003017885151975L;
    
    public TooManyEvaluationsException(final Number n) {
        super(n);
        this.getContext().addMessage(LocalizedFormats.EVALUATIONS, new Object[0]);
    }
}
