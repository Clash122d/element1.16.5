// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math;

public class VarMap
{
    private boolean caseSensitive;
    private String[] name;
    private double[] value;
    private int numVars;
    
    public VarMap() {
        this(true);
    }
    
    public VarMap(final boolean caseSensitive) {
        this.caseSensitive = true;
        this.name = new String[2];
        this.value = new double[2];
        this.numVars = 0;
        this.caseSensitive = caseSensitive;
    }
    
    public double getValue(final String varName) {
        for (int i = 0; i < this.numVars; ++i) {
            if ((this.caseSensitive && this.name[i].equals(varName)) || (!this.caseSensitive && this.name[i].equalsIgnoreCase(varName))) {
                return this.value[i];
            }
        }
        throw new RuntimeException("variable value has not been set: " + varName);
    }
    
    public void setValue(final String varName, final double val) {
        if (varName == null) {
            throw new IllegalArgumentException("varName cannot be null");
        }
        for (int i = 0; i < this.numVars; ++i) {
            if ((this.caseSensitive && this.name[i].equals(varName)) || (!this.caseSensitive && this.name[i].equalsIgnoreCase(varName))) {
                this.value[i] = val;
                return;
            }
        }
        if (this.numVars == this.name.length) {
            final String[] tmp1 = new String[2 * this.numVars];
            final double[] tmp2 = new double[tmp1.length];
            for (int j = 0; j < this.numVars; ++j) {
                tmp1[j] = this.name[j];
                tmp2[j] = this.value[j];
            }
            this.name = tmp1;
            this.value = tmp2;
        }
        this.name[this.numVars] = varName;
        this.value[this.numVars] = val;
        ++this.numVars;
    }
    
    public boolean isCaseSensitive() {
        return this.caseSensitive;
    }
    
    public String[] getVariableNames() {
        final String[] arr = new String[this.numVars];
        for (int i = 0; i < arr.length; ++i) {
            arr[i] = this.name[i];
        }
        return arr;
    }
    
    public double[] getValues() {
        final double[] arr = new double[this.numVars];
        for (int i = 0; i < arr.length; ++i) {
            arr[i] = this.value[i];
        }
        return arr;
    }
    
    public void remove(final String varName) {
        for (int i = 0; i < this.numVars; ++i) {
            if ((this.caseSensitive && this.name[i].equals(varName)) || (!this.caseSensitive && this.name[i].equalsIgnoreCase(varName))) {
                for (int j = i + 1; j < this.numVars; ++j) {
                    this.name[j - 1] = this.name[j];
                    this.value[j - 1] = this.value[j];
                }
                --this.numVars;
                this.name[this.numVars] = null;
                this.value[this.numVars] = 0.0;
                break;
            }
        }
    }
}
