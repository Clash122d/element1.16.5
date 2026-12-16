// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameter;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.Parameters;

public class ParameterList implements Parameters, Cloneable
{
    Parameter[] elementData;
    int length;
    
    public ParameterList(final int defaultSize) {
        this.elementData = new Parameter[defaultSize];
        this.length = 0;
    }
    
    public ParameterList() {
        this.elementData = new Parameter[10];
        this.length = 0;
    }
    
    @Override
    public Parameter get(final int index) {
        if (index >= this.length) {
            throw new ArrayIndexOutOfBoundsException("wrong index " + index + " length:" + this.length);
        }
        return this.elementData[index];
    }
    
    @Override
    public boolean containsKey(final int index) {
        return index >= 0 && this.length > index && this.elementData[index] != null;
    }
    
    @Override
    public void set(final int index, final Parameter element) {
        if (this.elementData.length <= index) {
            this.grow(index + 1);
        }
        this.elementData[index] = element;
        if (index >= this.length) {
            this.length = index + 1;
        }
    }
    
    @Override
    public int size() {
        return this.length;
    }
    
    private void grow(final int minLength) {
        final int currLength = this.elementData.length;
        final int newLength = Math.max(currLength + (currLength >> 1), minLength);
        this.elementData = Arrays.copyOf(this.elementData, newLength);
    }
    
    @Override
    public ParameterList clone() {
        final ParameterList param = new ParameterList(this.length);
        if (this.length > 0) {
            System.arraycopy(this.elementData, 0, param.elementData, 0, this.length);
        }
        param.length = this.length;
        return param;
    }
}
