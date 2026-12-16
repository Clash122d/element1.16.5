// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.HashMap;
import ia.sh.io.protostuff.Output;
import ia.sh.io.protostuff.Input;
import java.util.Map;
import ia.sh.io.protostuff.Schema;

public final class pJ implements Schema<pI>
{
    private static final pJ Pi;
    private static final Map<String, Integer> Pj;
    
    public pI me() {
        return pI.lX();
    }
    
    @Override
    public Class<pI> typeClass() {
        return pI.class;
    }
    
    @Override
    public String messageName() {
        return pI.class.getSimpleName();
    }
    
    @Override
    public String messageFullName() {
        return pI.class.getName();
    }
    
    @Deprecated
    public boolean e(final pI pi) {
        return true;
    }
    
    public void a(final Input input, final pI pi) {
        while (true) {
            final int fieldNumber = input.readFieldNumber((Schema<Object>)this);
            if (fieldNumber == 0) {
                break;
            }
            switch (fieldNumber) {
                case 1: {
                    pi.Pf = input.readInt32();
                    pI.b(pi, 1);
                    continue;
                }
                case 2: {
                    pi.Pg = input.mergeObject(pi.Pg, pG.Pc);
                    pI.b(pi, 2);
                    continue;
                }
                default: {
                    input.handleUnknownField(fieldNumber, (Schema<Object>)this);
                    continue;
                }
            }
        }
        pi.lW();
    }
    
    public void a(final Output output, final pI pi) {
        if ((pi.Pb & 0x1) == 0x1) {
            output.writeInt32(1, pi.Pf, false);
        }
        if ((pi.Pb & 0x2) == 0x2) {
            output.writeObject(2, pi.Pg, pG.Pc, false);
        }
    }
    
    @Override
    public String getFieldName(final int n) {
        switch (n) {
            case 1: {
                return "blockId";
            }
            case 2: {
                return "additionalProperties";
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public int getFieldNumber(final String s) {
        final Integer n = pJ.Pj.get(s);
        return (n == null) ? 0 : n;
    }
    
    static {
        Pi = new pJ();
        (Pj = new HashMap<String, Integer>()).put("blockId", 1);
        pJ.Pj.put("additionalProperties", 2);
    }
}
