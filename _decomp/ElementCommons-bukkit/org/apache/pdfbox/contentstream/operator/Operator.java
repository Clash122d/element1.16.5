// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.apache.pdfbox.cos.COSDictionary;

public final class Operator
{
    private final String theOperator;
    private byte[] imageData;
    private COSDictionary imageParameters;
    private static final ConcurrentMap<String, Operator> operators;
    
    private Operator(final String aOperator) {
        this.theOperator = aOperator;
        if (aOperator.startsWith("/")) {
            throw new IllegalArgumentException("Operators are not allowed to start with / '" + aOperator + "'");
        }
    }
    
    public static Operator getOperator(final String operator) {
        Operator operation;
        if (operator.equals("ID") || "BI".equals(operator)) {
            operation = new Operator(operator);
        }
        else {
            operation = Operator.operators.get(operator);
            if (operation == null) {
                operation = Operator.operators.putIfAbsent(operator, new Operator(operator));
                if (operation == null) {
                    operation = Operator.operators.get(operator);
                }
            }
        }
        return operation;
    }
    
    public String getName() {
        return this.theOperator;
    }
    
    @Override
    public String toString() {
        return "PDFOperator{" + this.theOperator + "}";
    }
    
    public byte[] getImageData() {
        return this.imageData;
    }
    
    public void setImageData(final byte[] imageDataArray) {
        this.imageData = imageDataArray;
    }
    
    public COSDictionary getImageParameters() {
        return this.imageParameters;
    }
    
    public void setImageParameters(final COSDictionary params) {
        this.imageParameters = params;
    }
    
    static {
        operators = new ConcurrentHashMap<String, Operator>();
    }
}
