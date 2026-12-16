// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.HashMap;
import ia.sh.io.protostuff.Output;
import ia.sh.io.protostuff.Input;
import java.util.Map;
import ia.sh.io.protostuff.Schema;

public final class pU implements Schema<pT>
{
    private static final pU PJ;
    private static final Map<String, Integer> PK;
    
    public pT na() {
        return pT.mV();
    }
    
    @Override
    public Class<pT> typeClass() {
        return pT.class;
    }
    
    @Override
    public String messageName() {
        return pT.class.getSimpleName();
    }
    
    @Override
    public String messageFullName() {
        return pT.class.getName();
    }
    
    @Deprecated
    public boolean e(final pT pt) {
        return true;
    }
    
    public void a(final Input input, final pT pt) {
        while (true) {
            final int fieldNumber = input.readFieldNumber((Schema<Object>)this);
            if (fieldNumber == 0) {
                break;
            }
            switch (fieldNumber) {
                case 1: {
                    pt.PF = input.readInt32();
                    pT.b(pt, 1);
                    continue;
                }
                case 2: {
                    pt.PG = input.readString();
                    pT.b(pt, 2);
                    continue;
                }
                default: {
                    input.handleUnknownField(fieldNumber, (Schema<Object>)this);
                    continue;
                }
            }
        }
        pt.mU();
    }
    
    public void a(final Output output, final pT pt) {
        if ((pt.Pb & 0x1) == 0x1) {
            output.writeInt32(1, pt.PF, false);
        }
        if ((pt.Pb & 0x2) == 0x2) {
            output.writeString(2, pt.PG, false);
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
        final Integer n = pU.PK.get(s);
        return (n == null) ? 0 : n;
    }
    
    static {
        PJ = new pU();
        (PK = new HashMap<String, Integer>()).put("key", 1);
        pU.PK.put("value", 2);
    }
}
