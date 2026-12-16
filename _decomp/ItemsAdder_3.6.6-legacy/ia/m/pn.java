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

public final class pN implements Schema<pK>
{
    private static final pN Pt;
    private static final Map<String, Integer> Pu;
    
    public pK mC() {
        return pK.mh();
    }
    
    @Override
    public Class<pK> typeClass() {
        return pK.class;
    }
    
    @Override
    public String messageName() {
        return pK.class.getSimpleName();
    }
    
    @Override
    public String messageFullName() {
        return pK.class.getName();
    }
    
    @Deprecated
    public boolean i(final pK pk) {
        return true;
    }
    
    public void a(final Input input, final pK pk) {
        while (true) {
            final int fieldNumber = input.readFieldNumber((Schema<Object>)this);
            if (fieldNumber == 0) {
                break;
            }
            switch (fieldNumber) {
                case 1: {
                    if (pk.Pk == null) {
                        pk.Pk = (Map<String, pI>)new ConcurrentHashMap();
                    }
                    final pL pl = input.mergeObject(null, pL.Pq);
                    pk.Pk.put(pl.go(), pl.mx());
                    continue;
                }
                case 2: {
                    pk.Pl = input.mergeObject(pk.Pl, pS.PE);
                    pK.b(pk, 2);
                    continue;
                }
                case 3: {
                    pk.Pm = input.mergeObject(pk.Pm, pS.PE);
                    pK.b(pk, 4);
                    continue;
                }
                case 4: {
                    pk.Pn = input.mergeObject(pk.Pn, pS.PE);
                    pK.b(pk, 8);
                    continue;
                }
                default: {
                    input.handleUnknownField(fieldNumber, (Schema<Object>)this);
                    continue;
                }
            }
        }
        pk.mg();
    }
    
    public void a(final Output output, final pK pk) {
        synchronized (pk.Pk) {
            for (final Map.Entry<String, V> entry : pk.Pk.entrySet()) {
                output.writeObject(1, pL.mu().cb(entry.getKey()).g((pI)entry.getValue()), pL.Pq, true);
            }
        }
        if ((pk.Pb & 0x2) == 0x2) {
            output.writeObject(2, pk.Pl, pS.PE, false);
        }
        if ((pk.Pb & 0x4) == 0x4) {
            output.writeObject(3, pk.Pm, pS.PE, false);
        }
        if ((pk.Pb & 0x8) == 0x8) {
            output.writeObject(4, pk.Pn, pS.PE, false);
        }
    }
    
    @Override
    public String getFieldName(final int n) {
        switch (n) {
            case 1: {
                return "block";
            }
            case 2: {
                return "blocksPalette";
            }
            case 3: {
                return "biomesPalette";
            }
            case 4: {
                return "cropsSeedsPalette";
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public int getFieldNumber(final String s) {
        final Integer n = pN.Pu.get(s);
        return (n == null) ? 0 : n;
    }
    
    static {
        Pt = new pN();
        (Pu = new HashMap<String, Integer>()).put("block", 1);
        pN.Pu.put("blocksPalette", 2);
        pN.Pu.put("biomesPalette", 3);
        pN.Pu.put("cropsSeedsPalette", 4);
    }
}
