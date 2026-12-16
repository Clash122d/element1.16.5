// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class UserDefinedArrayType extends AbstractUserDefinedType
{
    private Integer arraySqlTypeCode;
    private String elementTypeName;
    private Integer elementSqlTypeCode;
    private Integer arrayLength;
    
    public UserDefinedArrayType(final String contributor, final Namespace namespace, final Identifier physicalTypeName) {
        super(contributor, namespace, physicalTypeName);
    }
    
    public Integer getArraySqlTypeCode() {
        return this.arraySqlTypeCode;
    }
    
    public void setArraySqlTypeCode(final Integer arraySqlTypeCode) {
        this.arraySqlTypeCode = arraySqlTypeCode;
    }
    
    public String getElementTypeName() {
        return this.elementTypeName;
    }
    
    public void setElementTypeName(final String elementTypeName) {
        this.elementTypeName = elementTypeName;
    }
    
    public Integer getElementSqlTypeCode() {
        return this.elementSqlTypeCode;
    }
    
    public void setElementSqlTypeCode(final Integer elementSqlTypeCode) {
        this.elementSqlTypeCode = elementSqlTypeCode;
    }
    
    public Integer getArrayLength() {
        return this.arrayLength;
    }
    
    public void setArrayLength(final Integer arrayLength) {
        this.arrayLength = arrayLength;
    }
}
