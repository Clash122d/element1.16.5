// 
// Decompiled by Procyon v0.6.0
// 

package javax.xml.validation;

public abstract class Schema
{
    protected Schema() {
    }
    
    public abstract Validator newValidator();
    
    public abstract ValidatorHandler newValidatorHandler();
}
