// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaTypedExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;

public interface CollectionPart extends ValuedModelPart, Fetchable, JavaTypedExpressible
{
    Nature getNature();
    
    PluralAttributeMapping getCollectionAttribute();
    
    default String getPartName() {
        return this.getNature().getName();
    }
    
    default ModelPart getInclusionCheckPart() {
        return this;
    }
    
    public enum Nature
    {
        ELEMENT("{element}"), 
        INDEX("{index}"), 
        ID("{collection-id}");
        
        private final String name;
        
        private Nature(final String name) {
            this.name = name;
        }
        
        public String getName() {
            return this.name;
        }
        
        public static Nature fromNameExact(final String name) {
            switch (name) {
                case "{element}": {
                    return Nature.ELEMENT;
                }
                case "{index}": {
                    return Nature.INDEX;
                }
                case "{collection-id}": {
                    return Nature.ID;
                }
                default: {
                    return null;
                }
            }
        }
        
        public static Nature fromName(final String name) {
            if ("key".equals(name) || "{key}".equals(name) || "keys".equals(name) || "{keys}".equals(name) || "index".equals(name) || "{index}".equals(name) || "indices".equals(name) || "{indices}".equals(name) || "$index$".equals(name)) {
                return Nature.INDEX;
            }
            if ("element".equals(name) || "{element}".equals(name) || "elements".equals(name) || "{elements}".equals(name) || "value".equals(name) || "{value}".equals(name) || "values".equals(name) || "{values}".equals(name) || "$element$".equals(name)) {
                return Nature.ELEMENT;
            }
            if (Nature.ID.name.equals(name)) {
                return Nature.ID;
            }
            return null;
        }
    }
}
