// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class NumberLiteral extends AstNode
{
    private String value;
    private double number;
    
    public NumberLiteral() {
        this.type = 40;
    }
    
    public NumberLiteral(final int pos) {
        super(pos);
        this.type = 40;
    }
    
    public NumberLiteral(final int pos, final int len) {
        super(pos, len);
        this.type = 40;
    }
    
    public NumberLiteral(final int pos, final String value) {
        super(pos);
        this.type = 40;
        this.setValue(value);
        this.setLength(value.length());
    }
    
    public NumberLiteral(final int pos, final String value, final double number) {
        this(pos, value);
        this.setDouble(number);
    }
    
    public NumberLiteral(final double number) {
        this.type = 40;
        this.setDouble(number);
        this.setValue(Double.toString(number));
    }
    
    public String getValue() {
        return this.value;
    }
    
    public void setValue(final String value) {
        this.assertNotNull(value);
        this.value = value;
    }
    
    public double getNumber() {
        return this.number;
    }
    
    public void setNumber(final double value) {
        this.number = value;
    }
    
    @Override
    public String toSource(final int depth) {
        return String.valueOf(this.makeIndent(depth)) + ((this.value == null) ? "<null>" : this.value);
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        v.visit(this);
    }
}
