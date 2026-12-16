// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;

@Deprecated(forRemoval = true)
public class IdentifierProperty extends AbstractAttribute implements IdentifierAttribute
{
    private final boolean virtual;
    private final boolean embedded;
    private final Generator identifierGenerator;
    private final boolean identifierAssignedByInsert;
    private final boolean hasIdentifierMapper;
    
    public IdentifierProperty(final String name, final Type type, final boolean embedded, final Generator identifierGenerator) {
        super(name, type);
        this.virtual = false;
        this.embedded = embedded;
        this.hasIdentifierMapper = false;
        this.identifierGenerator = identifierGenerator;
        this.identifierAssignedByInsert = identifierGenerator.generatedOnExecution();
    }
    
    public IdentifierProperty(final Type type, final boolean embedded, final boolean hasIdentifierMapper, final Generator identifierGenerator) {
        super(null, type);
        this.virtual = true;
        this.embedded = embedded;
        this.hasIdentifierMapper = hasIdentifierMapper;
        this.identifierGenerator = identifierGenerator;
        this.identifierAssignedByInsert = identifierGenerator.generatedOnExecution();
    }
    
    @Override
    public boolean isVirtual() {
        return this.virtual;
    }
    
    @Override
    public boolean isEmbedded() {
        return this.embedded;
    }
    
    @Override
    public IdentifierGenerator getIdentifierGenerator() {
        return (IdentifierGenerator)this.identifierGenerator;
    }
    
    @Override
    public Generator getGenerator() {
        return this.identifierGenerator;
    }
    
    @Override
    public boolean isIdentifierAssignedByInsert() {
        return this.identifierAssignedByInsert;
    }
    
    @Override
    public boolean hasIdentifierMapper() {
        return this.hasIdentifierMapper;
    }
    
    @Override
    public String toString() {
        return "IdentifierAttribute(" + this.getName();
    }
}
