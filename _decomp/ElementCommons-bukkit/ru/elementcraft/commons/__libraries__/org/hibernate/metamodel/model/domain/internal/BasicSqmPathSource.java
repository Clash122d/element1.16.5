// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmBasicValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TerminalPathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;

public class BasicSqmPathSource<J> extends AbstractSqmPathSource<J> implements ReturnableType<J>
{
    private final JavaType<?> relationalJavaType;
    private final boolean isGeneric;
    
    public BasicSqmPathSource(final String localPathName, final SqmPathSource<J> pathModel, final BasicDomainType<J> domainType, final JavaType<?> relationalJavaType, final Bindable.BindableType jpaBindableType, final boolean isGeneric) {
        super(localPathName, pathModel, domainType, jpaBindableType);
        this.relationalJavaType = relationalJavaType;
        this.isGeneric = isGeneric;
    }
    
    @Override
    public BasicDomainType<J> getSqmPathType() {
        return (BasicDomainType)super.getSqmPathType();
    }
    
    @Override
    public DomainType<J> getSqmType() {
        return this.getSqmPathType();
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        final String path = this.pathModel.getPathName();
        final String pathDesc = (path == null || path.startsWith("{")) ? " " : (" '" + this.pathModel.getPathName() + "' ");
        throw new TerminalPathException("Terminal path" + pathDesc + "has no attribute '" + name);
    }
    
    @Override
    public SqmPath<J> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        return new SqmBasicValuedSimplePath<J>(PathHelper.append(lhs, this, intermediatePathSource), this.pathModel, lhs, lhs.nodeBuilder());
    }
    
    @Override
    public Type.PersistenceType getPersistenceType() {
        return Type.PersistenceType.BASIC;
    }
    
    @Override
    public Class<J> getJavaType() {
        return this.getExpressibleJavaType().getJavaTypeClass();
    }
    
    @Override
    public JavaType<?> getRelationalJavaType() {
        return this.relationalJavaType;
    }
    
    @Override
    public boolean isGeneric() {
        return this.isGeneric;
    }
    
    @Override
    public String toString() {
        return "BasicSqmPathSource(" + this.getPathName() + " : " + this.getJavaType().getSimpleName();
    }
}
