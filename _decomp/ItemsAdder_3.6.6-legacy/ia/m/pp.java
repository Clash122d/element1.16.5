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

public final class pP implements Schema<pO>
{
    private static final pP Px;
    private static final Map<String, Integer> Py;
    
    public pO mI() {
        return pO.mF();
    }
    
    @Override
    public Class<pO> typeClass() {
        return pO.class;
    }
    
    @Override
    public String messageName() {
        return pO.class.getSimpleName();
    }
    
    @Override
    public String messageFullName() {
        return pO.class.getName();
    }
    
    @Deprecated
    public boolean c(final pO po) {
        return true;
    }
    
    public void a(final Input input, final pO po) {
        while (true) {
            final int fieldNumber = input.readFieldNumber((Schema<Object>)this);
            if (fieldNumber == 0) {
                break;
            }
            switch (fieldNumber) {
                case 1: {
                    if (po.Pv == null) {
                        po.Pv = (List<String>)new ArrayList();
                    }
                    po.Pv.add(input.readString());
                    continue;
                }
                default: {
                    input.handleUnknownField(fieldNumber, (Schema<Object>)this);
                    continue;
                }
            }
        }
        po.mE();
    }
    
    public void a(final Output output, final pO po) {
        synchronized (po.Pv) {
            final Iterator iterator = po.Pv.iterator();
            while (iterator.hasNext()) {
                output.writeString(1, (CharSequence)iterator.next(), true);
            }
        }
    }
    
    @Override
    public String getFieldName(final int n) {
        switch (n) {
            case 1: {
                return "chunk";
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public int getFieldNumber(final String s) {
        final Integer n = pP.Py.get(s);
        return (n == null) ? 0 : n;
    }
    
    static {
        Px = new pP();
        (Py = new HashMap<String, Integer>()).put("chunk", 1);
    }
}
