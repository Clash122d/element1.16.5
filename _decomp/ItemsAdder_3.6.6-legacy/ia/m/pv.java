// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.HashMap;
import java.util.Iterator;
import ia.sh.io.protostuff.Output;
import java.util.concurrent.ConcurrentHashMap;
import ia.sh.io.protostuff.Input;
import java.util.Map;
import ia.sh.io.protostuff.Schema;

public final class pV implements Schema<pS>
{
    private static final pV PL;
    private static final Map<String, Integer> PM;
    
    public pS nc() {
        return pS.mR();
    }
    
    @Override
    public Class<pS> typeClass() {
        return pS.class;
    }
    
    @Override
    public String messageName() {
        return pS.class.getSimpleName();
    }
    
    @Override
    public String messageFullName() {
        return pS.class.getName();
    }
    
    @Deprecated
    public boolean f(final pS ps) {
        return true;
    }
    
    public void a(final Input input, final pS ps) {
        while (true) {
            final int fieldNumber = input.readFieldNumber((Schema<Object>)this);
            if (fieldNumber == 0) {
                break;
            }
            switch (fieldNumber) {
                case 1: {
                    if (ps.PD == null) {
                        ps.PD = (Map<Integer, String>)new ConcurrentHashMap();
                    }
                    final pT pt = input.mergeObject(null, pT.PH);
                    ps.PD.put(pt.mW(), pt.mY());
                    continue;
                }
                default: {
                    input.handleUnknownField(fieldNumber, (Schema<Object>)this);
                    continue;
                }
            }
        }
        ps.mQ();
    }
    
    public void a(final Output output, final pS ps) {
        synchronized (ps.PD) {
            for (final Map.Entry<Integer, V> entry : ps.PD.entrySet()) {
                output.writeObject(1, pT.mV().aa(entry.getKey()).cf((String)entry.getValue()), pT.PH, true);
            }
        }
    }
    
    @Override
    public String getFieldName(final int n) {
        switch (n) {
            case 1: {
                return "data";
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public int getFieldNumber(final String s) {
        final Integer n = pV.PM.get(s);
        return (n == null) ? 0 : n;
    }
    
    static {
        PL = new pV();
        (PM = new HashMap<String, Integer>()).put("data", 1);
    }
}
