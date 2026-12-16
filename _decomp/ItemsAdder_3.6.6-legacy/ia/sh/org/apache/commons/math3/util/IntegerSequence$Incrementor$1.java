// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import ia.sh.org.apache.commons.math3.exception.MaxCountExceededException;

final class IntegerSequence$Incrementor$1 implements IntegerSequence$Incrementor$MaxCountExceededCallback
{
    public void trigger(final int i) {
        throw new MaxCountExceededException(i);
    }
}
