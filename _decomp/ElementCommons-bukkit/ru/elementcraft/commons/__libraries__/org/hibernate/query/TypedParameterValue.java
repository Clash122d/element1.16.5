// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeReference;

public final class TypedParameterValue<J>
{
    private final BindableType<J> type;
    private final J value;
    
    public TypedParameterValue(final BindableType<J> type, final J value) {
        this.type = type;
        this.value = value;
    }
    
    public TypedParameterValue(final BasicTypeReference<J> type, final J value) {
        this.type = type;
        this.value = value;
    }
    
    public J getValue() {
        return this.value;
    }
    
    public BindableType<J> getType() {
        return this.type;
    }
    
    public BasicTypeReference<J> getTypeReference() {
        return (this.type instanceof BasicTypeReference) ? ((BasicTypeReference)this.type) : null;
    }
}
