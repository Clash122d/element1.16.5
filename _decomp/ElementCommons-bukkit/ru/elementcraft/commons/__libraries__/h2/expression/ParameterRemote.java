// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.value.Transfer;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public class ParameterRemote implements ParameterInterface
{
    private Value value;
    private final int index;
    private TypeInfo type;
    private int nullable;
    
    public ParameterRemote(final int index) {
        this.type = TypeInfo.TYPE_UNKNOWN;
        this.nullable = 2;
        this.index = index;
    }
    
    @Override
    public void setValue(final Value value, final boolean b) {
        if (b && this.value instanceof ValueLob) {
            ((ValueLob)this.value).remove();
        }
        this.value = value;
    }
    
    @Override
    public Value getParamValue() {
        return this.value;
    }
    
    @Override
    public void checkSet() {
        if (this.value == null) {
            throw DbException.get(90012, "#" + (this.index + 1));
        }
    }
    
    @Override
    public boolean isValueSet() {
        return this.value != null;
    }
    
    @Override
    public TypeInfo getType() {
        return (this.value == null) ? this.type : this.value.getType();
    }
    
    @Override
    public int getNullable() {
        return this.nullable;
    }
    
    public void readMetaData(final Transfer transfer) throws IOException {
        this.type = transfer.readTypeInfo();
        this.nullable = transfer.readInt();
    }
    
    public static void writeMetaData(final Transfer transfer, final ParameterInterface parameterInterface) throws IOException {
        transfer.writeTypeInfo(parameterInterface.getType()).writeInt(parameterInterface.getNullable());
    }
}
