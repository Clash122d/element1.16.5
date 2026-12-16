// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.CurrencyType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.TimeStampStringType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.TimeStampType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.SqlDateType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.DateTimeType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.DateStringType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.DateIntegerType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.DateLongType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.DateType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.BigDecimalNumericType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.BigDecimalStringType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.BigIntegerType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.NativeUuidType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.UuidType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.EnumIntegerType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.EnumToStringType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.EnumStringType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.SerializableType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.DoubleObjectType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.DoubleType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.FloatObjectType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.FloatType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.LongObjectType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.LongType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.IntegerObjectType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.IntType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.ShortObjectType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.ShortType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.CharacterObjectType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.CharType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.ByteObjectType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.ByteArrayType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.ByteType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.BooleanIntegerType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.BooleanCharType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.BooleanObjectType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.BooleanType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.StringBytesType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.LongStringType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.StringType;

public enum DataType
{
    STRING((DataPersister)StringType.getSingleton()), 
    LONG_STRING((DataPersister)LongStringType.getSingleton()), 
    STRING_BYTES((DataPersister)StringBytesType.getSingleton()), 
    BOOLEAN((DataPersister)BooleanType.getSingleton()), 
    BOOLEAN_OBJ((DataPersister)BooleanObjectType.getSingleton()), 
    BOOLEAN_CHAR((DataPersister)BooleanCharType.getSingleton()), 
    BOOLEAN_INTEGER((DataPersister)BooleanIntegerType.getSingleton()), 
    BYTE((DataPersister)ByteType.getSingleton()), 
    BYTE_ARRAY((DataPersister)ByteArrayType.getSingleton()), 
    BYTE_OBJ((DataPersister)ByteObjectType.getSingleton()), 
    CHAR((DataPersister)CharType.getSingleton()), 
    CHAR_OBJ((DataPersister)CharacterObjectType.getSingleton()), 
    SHORT((DataPersister)ShortType.getSingleton()), 
    SHORT_OBJ((DataPersister)ShortObjectType.getSingleton()), 
    INTEGER((DataPersister)IntType.getSingleton()), 
    INTEGER_OBJ((DataPersister)IntegerObjectType.getSingleton()), 
    LONG((DataPersister)LongType.getSingleton()), 
    LONG_OBJ((DataPersister)LongObjectType.getSingleton()), 
    FLOAT((DataPersister)FloatType.getSingleton()), 
    FLOAT_OBJ((DataPersister)FloatObjectType.getSingleton()), 
    DOUBLE((DataPersister)DoubleType.getSingleton()), 
    DOUBLE_OBJ((DataPersister)DoubleObjectType.getSingleton()), 
    SERIALIZABLE((DataPersister)SerializableType.getSingleton()), 
    ENUM_STRING((DataPersister)EnumStringType.getSingleton()), 
    ENUM_NAME((DataPersister)EnumStringType.getSingleton()), 
    ENUM_TO_STRING((DataPersister)EnumToStringType.getSingleton()), 
    ENUM_INTEGER((DataPersister)EnumIntegerType.getSingleton()), 
    UUID((DataPersister)UuidType.getSingleton()), 
    UUID_NATIVE((DataPersister)NativeUuidType.getSingleton()), 
    BIG_INTEGER((DataPersister)BigIntegerType.getSingleton()), 
    BIG_DECIMAL((DataPersister)BigDecimalStringType.getSingleton()), 
    BIG_DECIMAL_NUMERIC((DataPersister)BigDecimalNumericType.getSingleton()), 
    DATE((DataPersister)DateType.getSingleton()), 
    DATE_LONG((DataPersister)DateLongType.getSingleton()), 
    DATE_INTEGER((DataPersister)DateIntegerType.getSingleton()), 
    DATE_STRING((DataPersister)DateStringType.getSingleton()), 
    DATE_TIME((DataPersister)DateTimeType.getSingleton()), 
    SQL_DATE((DataPersister)SqlDateType.getSingleton()), 
    TIME_STAMP((DataPersister)TimeStampType.getSingleton()), 
    TIME_STAMP_STRING((DataPersister)TimeStampStringType.getSingleton()), 
    CURRENCY((DataPersister)CurrencyType.getSingleton()), 
    UNKNOWN((DataPersister)null);
    
    private final DataPersister dataPersister;
    
    private DataType(final DataPersister dataPersister) {
        this.dataPersister = dataPersister;
    }
    
    public DataPersister getDataPersister() {
        return this.dataPersister;
    }
}
