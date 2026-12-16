// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.draw.geom;

import java.util.Objects;
import java.util.regex.Pattern;

public class Guide implements Formula
{
    private static final Pattern WHITESPACE;
    private String name;
    private String fmla;
    private Op op;
    private String[] operands;
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public String getFmla() {
        return this.fmla;
    }
    
    public void setFmla(final String fmla) {
        this.fmla = fmla;
        this.operands = Guide.WHITESPACE.split(fmla);
        final String s = this.operands[0];
        switch (s) {
            case "*/": {
                this.op = Op.muldiv;
                break;
            }
            case "+-": {
                this.op = Op.addsub;
                break;
            }
            case "+/": {
                this.op = Op.adddiv;
                break;
            }
            case "?:": {
                this.op = Op.ifelse;
                break;
            }
            default: {
                this.op = Op.valueOf(this.operands[0]);
                break;
            }
        }
    }
    
    @Override
    public double evaluate(final Context ctx) {
        final double x = (this.operands.length > 1) ? ctx.getValue(this.operands[1]) : 0.0;
        final double y = (this.operands.length > 2) ? ctx.getValue(this.operands[2]) : 0.0;
        final double z = (this.operands.length > 3) ? ctx.getValue(this.operands[3]) : 0.0;
        switch (this.op) {
            case abs: {
                return Math.abs(x);
            }
            case adddiv: {
                return (z == 0.0) ? 0.0 : ((x + y) / z);
            }
            case addsub: {
                return x + y - z;
            }
            case at2: {
                return Math.toDegrees(Math.atan2(y, x)) * 60000.0;
            }
            case cos: {
                return x * Math.cos(Math.toRadians(y / 60000.0));
            }
            case cat2: {
                return x * Math.cos(Math.atan2(z, y));
            }
            case ifelse: {
                return (x > 0.0) ? y : z;
            }
            case val: {
                return x;
            }
            case max: {
                return Math.max(x, y);
            }
            case min: {
                return Math.min(x, y);
            }
            case mod: {
                return Math.sqrt(x * x + y * y + z * z);
            }
            case muldiv: {
                return (z == 0.0) ? 0.0 : (x * y / z);
            }
            case pin: {
                return Math.max(x, Math.min(y, z));
            }
            case sat2: {
                return x * Math.sin(Math.atan2(z, y));
            }
            case sin: {
                return x * Math.sin(Math.toRadians(y / 60000.0));
            }
            case sqrt: {
                return Math.sqrt(x);
            }
            case tan: {
                return x * Math.tan(Math.toRadians(y / 60000.0));
            }
            default: {
                return 0.0;
            }
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Guide guide = (Guide)o;
        return Objects.equals(this.name, guide.name) && Objects.equals(this.fmla, guide.fmla);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.fmla);
    }
    
    static {
        WHITESPACE = Pattern.compile("\\s+");
    }
    
    enum Op
    {
        muldiv, 
        addsub, 
        adddiv, 
        ifelse, 
        val, 
        abs, 
        sqrt, 
        max, 
        min, 
        at2, 
        sin, 
        cos, 
        tan, 
        cat2, 
        sat2, 
        pin, 
        mod;
    }
}
