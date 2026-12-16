// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.HashMap;
import java.util.Iterator;
import ia.sh.io.protostuff.Output;
import java.util.List;
import java.util.ArrayList;
import ia.sh.io.protostuff.Input;
import java.util.Map;
import ia.sh.io.protostuff.Schema;

public final class pR implements Schema<pQ>
{
    private static final pR PB;
    private static final Map<String, Integer> PC;
    
    public pQ mO() {
        return pQ.mL();
    }
    
    @Override
    public Class<pQ> typeClass() {
        return pQ.class;
    }
    
    @Override
    public String messageName() {
        return pQ.class.getSimpleName();
    }
    
    @Override
    public String messageFullName() {
        return pQ.class.getName();
    }
    
    @Deprecated
    public boolean d(final pQ pq) {
        return true;
    }
    
    public void a(final Input input, final pQ pq) {
        while (true) {
            final int fieldNumber = input.readFieldNumber((Schema<Object>)this);
            if (fieldNumber == 0) {
                break;
            }
            switch (fieldNumber) {
                case 1: {
                    if (pq.Pz == null) {
                        pq.Pz = (List<String>)new ArrayList();
                    }
                    pq.Pz.add(input.readString());
                    continue;
                }
                default: {
                    input.handleUnknownField(fieldNumber, (Schema<Object>)this);
                    continue;
                }
            }
        }
        pq.mK();
    }
    
    public void a(final Output output, final pQ pq) {
        synchronized (pq.Pz) {
            final Iterator iterator = pq.Pz.iterator();
            while (iterator.hasNext()) {
                output.writeString(1, (CharSequence)iterator.next(), true);
            }
        }
    }
    
    @Override
    public String getFieldName(final int n) {
        switch (n) {
            case 1: {
                return "item";
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public int getFieldNumber(final String s) {
        final Integer n = pR.PC.get(s);
        return (n == null) ? 0 : n;
    }
    
    static {
        PB = new pR();
        (PC = new HashMap<String, Integer>()).put("item", 1);
    }
}
