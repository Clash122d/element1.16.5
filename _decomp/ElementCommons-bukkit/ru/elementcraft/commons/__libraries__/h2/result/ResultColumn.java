// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.value.Transfer;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

public class ResultColumn
{
    final String alias;
    final String schemaName;
    final String tableName;
    final String columnName;
    final TypeInfo columnType;
    final boolean identity;
    final int nullable;
    
    ResultColumn(final Transfer transfer) throws IOException {
        this.alias = transfer.readString();
        this.schemaName = transfer.readString();
        this.tableName = transfer.readString();
        this.columnName = transfer.readString();
        this.columnType = transfer.readTypeInfo();
        if (transfer.getVersion() < 20) {
            transfer.readInt();
        }
        this.identity = transfer.readBoolean();
        this.nullable = transfer.readInt();
    }
    
    public static void writeColumn(final Transfer transfer, final ResultInterface resultInterface, final int n) throws IOException {
        transfer.writeString(resultInterface.getAlias(n));
        transfer.writeString(resultInterface.getSchemaName(n));
        transfer.writeString(resultInterface.getTableName(n));
        transfer.writeString(resultInterface.getColumnName(n));
        final TypeInfo columnType = resultInterface.getColumnType(n);
        transfer.writeTypeInfo(columnType);
        if (transfer.getVersion() < 20) {
            transfer.writeInt(columnType.getDisplaySize());
        }
        transfer.writeBoolean(resultInterface.isIdentity(n));
        transfer.writeInt(resultInterface.getNullable(n));
    }
}
