// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

final class MethodParamList
{
    private final MethodInfo method;
    private final List<ParamData> proper;
    private final List<ParamData> debug;
    private ParamData[] possiblyNamed;
    private boolean firstIsEnclosingInstance;
    
    MethodParamList(final MethodInfo method) {
        this.proper = new ArrayList<ParamData>();
        this.debug = new ArrayList<ParamData>();
        this.method = method;
    }
    
    void appendProper(final byte[] parameterName, final boolean synthetic) {
        this.proper.add(new ParamData(parameterName, synthetic));
    }
    
    void appendDebug(final byte[] parameterName, final boolean synthetic) {
        this.debug.add(new ParamData(parameterName, synthetic));
    }
    
    void finish() {
        List<ParamData> proper = this.proper;
        final List<ParamData> debug = this.debug;
        if (proper.isEmpty() && debug.isEmpty()) {
            this.possiblyNamed = ParamData.EMPTY_ARRAY;
            return;
        }
        if (proper.isEmpty()) {
            List<ParamData> list = debug;
            if (debug.get(0).syntheticOrMandated) {
                list = debug.subList(1, debug.size());
                this.firstIsEnclosingInstance = true;
            }
            this.possiblyNamed = list.toArray(ParamData.EMPTY_ARRAY);
            return;
        }
        if (this.method.isConstructor()) {
            if (!this.method.declaringClass().isRecord()) {
                if (this.method.declaringClass().isEnum()) {
                    proper = proper.subList(2, this.method.parametersCount());
                }
                else {
                    if (proper.get(0).syntheticOrMandated && !debug.isEmpty() && debug.get(0).syntheticOrMandated) {
                        debug.remove(0);
                        this.firstIsEnclosingInstance = true;
                    }
                    final Iterator<ParamData> it = proper.iterator();
                    while (it.hasNext()) {
                        final ParamData param = it.next();
                        if (param.syntheticOrMandated) {
                            it.remove();
                        }
                    }
                }
            }
        }
        if (debug.isEmpty()) {
            this.possiblyNamed = proper.toArray(ParamData.EMPTY_ARRAY);
            return;
        }
        final int size = Math.min(proper.size(), debug.size());
        final ParamData[] result = new ParamData[size];
        for (int i = 0; i < size; ++i) {
            final ParamData properParameter = proper.get(i);
            final ParamData debugParameter = debug.get(i);
            final ParamData resultParameter = new ParamData((properParameter.name != null) ? properParameter.name : debugParameter.name, properParameter.syntheticOrMandated || debugParameter.syntheticOrMandated);
            result[i] = resultParameter;
        }
        this.possiblyNamed = result;
    }
    
    boolean firstIsEnclosingInstance() {
        return this.firstIsEnclosingInstance;
    }
    
    byte[][] getNames() {
        final ParamData[] params = this.possiblyNamed;
        int count = 0;
        boolean seenNamed = false;
        for (int i = params.length - 1; i >= 0; --i) {
            if (seenNamed || params[i].name != null) {
                seenNamed = true;
                ++count;
            }
        }
        if (count == 0) {
            return null;
        }
        final byte[][] result = new byte[count][];
        int pos = 0;
        for (int j = 0; j < params.length; ++j) {
            result[pos] = params[j].name;
            if (++pos >= result.length) {
                break;
            }
        }
        for (final byte[] name : result) {
            if (name == null) {
                return null;
            }
        }
        return result;
    }
    
    static final class ParamData
    {
        static final ParamData[] EMPTY_ARRAY;
        final byte[] name;
        final boolean syntheticOrMandated;
        
        ParamData(final byte[] name, final boolean syntheticOrMandated) {
            this.name = name;
            this.syntheticOrMandated = syntheticOrMandated;
        }
        
        @Override
        public String toString() {
            return ((this.name == null) ? "<null>" : Utils.fromUTF8(this.name)) + (this.syntheticOrMandated ? "<synth>" : "");
        }
        
        static {
            EMPTY_ARRAY = new ParamData[0];
        }
    }
}
