// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.build;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public interface AndroidDescriptor
{
    TypeScope getTypeScope(final TypeDescription p0);
    
    public enum TypeScope
    {
        LOCAL, 
        EXTERNAL;
    }
    
    public enum Trivial implements AndroidDescriptor
    {
        LOCAL(TypeScope.LOCAL), 
        EXTERNAL(TypeScope.EXTERNAL);
        
        private final TypeScope typeScope;
        
        private Trivial(final TypeScope typeScope) {
            this.typeScope = typeScope;
        }
        
        public TypeScope getTypeScope(final TypeDescription typeDescription) {
            return this.typeScope;
        }
    }
}
