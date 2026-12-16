// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.BasicCollectionJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import java.util.Collection;

public class BasicCollectionType<C extends Collection<E>, E> extends AbstractSingleColumnStandardBasicType<C> implements AdjustableBasicType<C>, BasicPluralType<C, E>
{
    private final BasicType<E> baseDescriptor;
    private final String name;
    
    public BasicCollectionType(final BasicType<E> baseDescriptor, final JdbcType arrayJdbcType, final BasicCollectionJavaType<C, E> collectionTypeDescriptor) {
        super(arrayJdbcType, collectionTypeDescriptor);
        this.baseDescriptor = baseDescriptor;
        this.name = determineName(collectionTypeDescriptor, baseDescriptor);
    }
    
    private static String determineName(final BasicCollectionJavaType<?, ?> collectionTypeDescriptor, final BasicType<?> baseDescriptor) {
        switch (collectionTypeDescriptor.getSemantics().getCollectionClassification()) {
            case BAG:
            case ID_BAG: {
                return "Collection<" + baseDescriptor.getName();
            }
            case LIST: {
                return "List<" + baseDescriptor.getName();
            }
            case SET: {
                return "Set<" + baseDescriptor.getName();
            }
            case SORTED_SET: {
                return "SortedSet<" + baseDescriptor.getName();
            }
            case ORDERED_SET: {
                return "OrderedSet<" + baseDescriptor.getName();
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public BasicType<E> getElementType() {
        return this.baseDescriptor;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    protected boolean registerUnderJavaType() {
        return true;
    }
    
    @Override
    public <X> BasicType<X> resolveIndicatedType(final JdbcTypeIndicators indicators, final JavaType<X> domainJtd) {
        return (BasicType<X>)this;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o.getClass() == BasicCollectionType.class && Objects.equals(this.baseDescriptor, ((BasicCollectionType)o).baseDescriptor));
    }
    
    @Override
    public int hashCode() {
        return this.baseDescriptor.hashCode();
    }
}
