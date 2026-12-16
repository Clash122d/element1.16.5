// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;

public interface MethodAccessorFactory
{
    MethodDescription.InDefinedShape registerAccessorFor(final Implementation.SpecialMethodInvocation p0, final AccessType p1);
    
    MethodDescription.InDefinedShape registerGetterFor(final FieldDescription p0, final AccessType p1);
    
    MethodDescription.InDefinedShape registerSetterFor(final FieldDescription p0, final AccessType p1);
    
    public enum AccessType
    {
        PUBLIC(Visibility.PUBLIC), 
        DEFAULT(Visibility.PACKAGE_PRIVATE);
        
        private final Visibility visibility;
        
        private AccessType(final Visibility visibility) {
            this.visibility = visibility;
        }
        
        public Visibility getVisibility() {
            return this.visibility;
        }
    }
    
    public enum Illegal implements MethodAccessorFactory
    {
        INSTANCE;
        
        public MethodDescription.InDefinedShape registerAccessorFor(final Implementation.SpecialMethodInvocation specialMethodInvocation, final AccessType accessType) {
            throw new IllegalStateException("It is illegal to register an accessor for this type");
        }
        
        public MethodDescription.InDefinedShape registerGetterFor(final FieldDescription fieldDescription, final AccessType accessType) {
            throw new IllegalStateException("It is illegal to register a field getter for this type");
        }
        
        public MethodDescription.InDefinedShape registerSetterFor(final FieldDescription fieldDescription, final AccessType accessType) {
            throw new IllegalStateException("It is illegal to register a field setter for this type");
        }
    }
}
