// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.HashMap;
import ia.sh.io.protostuff.Output;
import ia.sh.io.protostuff.Input;
import java.util.Map;
import ia.sh.io.protostuff.Schema;

public final class pM implements Schema<pL>
{
    private static final pM Pr;
    private static final Map<String, Integer> Ps;
    
    public pL mA() {
        return pL.mu();
    }
    
    @Override
    public Class<pL> typeClass() {
        return pL.class;
    }
    
    @Override
    public String messageName() {
        return pL.class.getSimpleName();
    }
    
    @Override
    public String messageFullName() {
        return pL.class.getName();
    }
    
    @Deprecated
    public boolean e(final pL pl) {
        return true;
    }
    
    public void a(final Input input, final pL pl) {
        while (true) {
            final int fieldNumber = input.readFieldNumber((Schema<Object>)this);
            if (fieldNumber == 0) {
                break;
            }
            switch (fieldNumber) {
                case 1: {
                    pl.key = input.readString();
                    pL.a(pl, 1);
                    continue;
                }
                case 2: {
                    pl.Pp = input.mergeObject(pl.Pp, pI.Ph);
                    pL.a(pl, 2);
                    continue;
                }
                default: {
                    input.handleUnknownField(fieldNumber, (Schema<Object>)this);
                    continue;
                }
            }
        }
        pl.mt();
    }
    
    public void a(final Output output, final pL pl) {
        if ((pl.Pb & 0x1) == 0x1) {
            output.writeString(1, pl.key, false);
        }
        if ((pl.Pb & 0x2) == 0x2) {
            output.writeObject(2, pl.Pp, pI.Ph, false);
        }
    }
    
    @Override
    public String getFieldName(final int n) {
        switch (n) {
            case 1: {
                return "key";
            }
            case 2: {
                return "value";
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public int getFieldNumber(final String s) {
        final Integer n = pM.Ps.get(s);
        return (n == null) ? 0 : n;
    }
    
    static {
        Pr = new pM();
        (Ps = new HashMap<String, Integer>()).put("key", 1);
        pM.Ps.put("value", 2);
    }
}
