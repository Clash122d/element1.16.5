// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

import com.graphbuilder.math.ExpressionParseException;
import com.graphbuilder.math.ExpressionTree;
import com.graphbuilder.math.Expression;
import com.graphbuilder.math.FuncMap;
import com.graphbuilder.math.VarMap;

public class GroupIterator
{
    protected String controlString;
    protected int[] group;
    protected int index_i;
    protected int count_j;
    
    public GroupIterator(final String controlString, final int n) {
        this.controlString = null;
        this.group = null;
        this.index_i = 0;
        this.count_j = 0;
        if (controlString == null) {
            throw new IllegalArgumentException("control string cannot be null");
        }
        this.group = parseControlString(controlString, n);
        this.controlString = controlString;
    }
    
    public GroupIterator(final int[] group) {
        this.controlString = null;
        this.group = null;
        this.index_i = 0;
        this.count_j = 0;
        if (group == null) {
            throw new IllegalArgumentException("group array cannot be null");
        }
        if (group.length == 0) {
            throw new IllegalArgumentException("group array length cannot be 0");
        }
        if (group.length % 2 != 0) {
            throw new IllegalArgumentException("group array must have even length");
        }
        final double log10 = Math.log(10.0);
        int numDigits = 0;
        final int[] arr = new int[group.length];
        for (int i = 0; i < arr.length; ++i) {
            arr[i] = group[i];
            int x = arr[i];
            if (x < 0) {
                ++numDigits;
                x = -x;
            }
            numDigits += (int)(Math.log(x) / log10) + 1;
        }
        this.group = arr;
        final StringBuffer sb = new StringBuffer(numDigits + arr.length / 2 + (arr.length - 1));
        sb.append(arr[0]);
        sb.append(":");
        sb.append(arr[1]);
        for (int j = 2; j < group.length; j += 2) {
            sb.append(",");
            sb.append(group[j]);
            sb.append(":");
            sb.append(group[j + 1]);
        }
        this.controlString = sb.toString();
    }
    
    public static int[] parseControlString(final String controlString, final int n) {
        final String s = controlString;
        final int sLength = s.length();
        int numGroups = 1;
        int b = 0;
        for (int i = 0; i < sLength; ++i) {
            final char c = s.charAt(i);
            if (c == ',' && b == 0) {
                ++numGroups;
            }
            else if (c == '(') {
                ++b;
            }
            else if (c == ')') {
                --b;
            }
        }
        if (b != 0) {
            throw new ControlStringParseException("round brackets do not balance");
        }
        final int[] group = new int[2 * numGroups];
        int j = 0;
        int k = 0;
        int colon = -1;
        final VarMap vm = new VarMap();
        final FuncMap fm = new FuncMap();
        fm.loadDefaultFunctions();
        for (int l = 0; l <= sLength; ++l) {
            char c2 = ' ';
            if (l < sLength) {
                c2 = s.charAt(l);
            }
            if (l == sLength || (c2 == ',' && b == 0)) {
                if (colon == -1) {
                    final Expression x = setVariables(s, vm, n, j, l);
                    group[k + 1] = (group[k] = (int)Math.round(x.eval(vm, fm)));
                    k += 2;
                }
                else {
                    final Expression x2 = setVariables(s, vm, n, j, colon);
                    group[k++] = (int)Math.round(x2.eval(vm, fm));
                    final Expression x3 = setVariables(s, vm, n, colon + 1, l);
                    group[k++] = (int)Math.round(x3.eval(vm, fm));
                }
                j = l + 1;
                colon = -1;
            }
            else if (c2 == '(') {
                ++b;
            }
            else if (c2 == ')') {
                --b;
            }
            else if (c2 == ':') {
                colon = l;
            }
        }
        return group;
    }
    
    private static Expression setVariables(final String s, final VarMap vm, final int n, final int j, final int i) {
        Expression x = null;
        try {
            x = ExpressionTree.parse(s.substring(j, i));
        }
        catch (final ExpressionParseException epe) {
            throw new ControlStringParseException("error parsing expression", j, i, epe);
        }
        if (x == null) {
            throw new ControlStringParseException("control substring is empty", j, i);
        }
        final String[] v = x.getVariableNames();
        if (v.length > 1) {
            throw new ControlStringParseException("too many variables", j, i);
        }
        if (v.length == 1) {
            vm.setValue(v[0], n);
        }
        return x;
    }
    
    public String getControlString() {
        return this.controlString;
    }
    
    public int getGroupLength() {
        return this.group.length;
    }
    
    public int getGroupValue(final int index) {
        if (index < 0 || index >= this.group.length) {
            throw new IllegalArgumentException("required: (index >= 0 && index < group.length) but: (index = " + index + ", group.length = " + this.group.length + ")");
        }
        return this.group[index];
    }
    
    public int getGroupSize() {
        int size = 0;
        for (int i = 0; i < this.group.length; i += 2) {
            int dif = this.group[i] - this.group[i + 1];
            if (dif < 0) {
                dif = -dif;
            }
            size += dif + 1;
        }
        return size;
    }
    
    public void copyGroupArray(final int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("specified array cannot be null");
        }
        if (arr.length < this.group.length) {
            throw new IllegalArgumentException("specified array is too small");
        }
        for (int i = 0; i < this.group.length; ++i) {
            arr[i] = this.group[i];
        }
    }
    
    public boolean hasNext() {
        return this.index_i < this.group.length;
    }
    
    public int next() {
        int x = this.group[this.index_i];
        final int y = this.group[this.index_i + 1];
        if (x <= y) {
            x += this.count_j;
            if (x >= y) {
                this.count_j = 0;
                this.index_i += 2;
            }
            else {
                ++this.count_j;
            }
        }
        else {
            x -= this.count_j;
            if (x <= y) {
                this.count_j = 0;
                this.index_i += 2;
            }
            else {
                ++this.count_j;
            }
        }
        return x;
    }
    
    public void set(final int index_i, final int count_j) {
        if (index_i < 0) {
            throw new IllegalArgumentException("index_i >= 0 required");
        }
        if (index_i % 2 == 1) {
            throw new IllegalArgumentException("index_i must be an even number");
        }
        if (count_j < 0) {
            throw new IllegalArgumentException("count_j >= 0 required");
        }
        this.index_i = index_i;
        this.count_j = count_j;
    }
    
    public int index_i() {
        return this.index_i;
    }
    
    public int count_j() {
        return this.count_j;
    }
    
    public void reset() {
        this.index_i = 0;
        this.count_j = 0;
    }
    
    public boolean isInRange(final int min, final int max) {
        for (int i = 0; i < this.group.length; ++i) {
            if (this.group[i] < min || this.group[i] >= max) {
                return false;
            }
        }
        return true;
    }
}
