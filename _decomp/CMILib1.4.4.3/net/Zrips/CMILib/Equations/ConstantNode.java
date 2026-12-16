// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Equations;

public class ConstantNode implements ExpressionNode
{
    public static final String[] CONSTANTS;
    public static final double[] VALUES;
    protected double constant;
    protected String name;
    protected ExpressionNode[] children;
    
    public ConstantNode(final double constant) {
        this.children = new ExpressionNode[0];
        this.constant = constant;
        this.name = null;
    }
    
    public ConstantNode(final String name) {
        this.children = new ExpressionNode[0];
        this.name = name;
        for (int i = 0; i < ConstantNode.CONSTANTS.length; ++i) {
            if (ConstantNode.CONSTANTS[i].equals(name)) {
                this.constant = ConstantNode.VALUES[i];
                return;
            }
        }
        throw new IllegalArgumentException("Unrecognized constant");
    }
    
    public ConstantNode(final int pos) {
        this.children = new ExpressionNode[0];
        this.name = ConstantNode.CONSTANTS[pos];
        this.constant = ConstantNode.VALUES[pos];
    }
    
    @Override
    public int count() {
        return 1;
    }
    
    @Override
    public int getDepth() {
        return 1;
    }
    
    @Override
    public String getSubtype() {
        if (Math.floor(this.constant) == this.constant) {
            return Long.toString(Math.round(this.constant));
        }
        return Double.toString(this.constant);
    }
    
    @Override
    public int getType() {
        return 0;
    }
    
    @Override
    public double getValue() {
        return this.constant;
    }
    
    @Override
    public void setVariable(final String name, final double value) {
    }
    
    @Override
    public ExpressionNode[] getChildrenNodes() {
        return this.children;
    }
    
    @Override
    public Object clone() {
        return new ConstantNode(this.constant);
    }
    
    @Override
    public String toString() {
        if (this.name == null) {
            return this.getSubtype();
        }
        return this.name;
    }
    
    static {
        CONSTANTS = new String[] { "pi", "e" };
        VALUES = new double[] { 3.141592653589793, 2.718281828459045 };
    }
}
