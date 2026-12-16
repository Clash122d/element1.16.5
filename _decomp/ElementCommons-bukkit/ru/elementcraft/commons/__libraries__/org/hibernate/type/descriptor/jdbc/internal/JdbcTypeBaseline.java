// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.RowIdJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ClobJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BlobJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.LongVarcharJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.VarcharJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.CharJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.LongVarbinaryJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.VarbinaryJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BinaryJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.DurationJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.TimeWithTimeZoneJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.TimeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.TimestampWithTimeZoneJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.TimestampJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.DateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ZonedDateTimeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.OffsetTimeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.OffsetDateTimeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.LocalTimeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.LocalDateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.LocalDateTimeJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.InstantJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.TinyIntJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.SmallIntJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.RealJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.NumericJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.IntegerJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.FloatJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.DoubleJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.DecimalJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BigIntJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BooleanJdbcType;

public class JdbcTypeBaseline
{
    public static void prime(final BaselineTarget target) {
        target.addDescriptor(BooleanJdbcType.INSTANCE);
        target.addDescriptor(-7, BooleanJdbcType.INSTANCE);
        target.addDescriptor(BigIntJdbcType.INSTANCE);
        target.addDescriptor(DecimalJdbcType.INSTANCE);
        target.addDescriptor(DoubleJdbcType.INSTANCE);
        target.addDescriptor(8, DoubleJdbcType.INSTANCE);
        target.addDescriptor(FloatJdbcType.INSTANCE);
        target.addDescriptor(IntegerJdbcType.INSTANCE);
        target.addDescriptor(NumericJdbcType.INSTANCE);
        target.addDescriptor(RealJdbcType.INSTANCE);
        target.addDescriptor(SmallIntJdbcType.INSTANCE);
        target.addDescriptor(TinyIntJdbcType.INSTANCE);
        target.addDescriptor(InstantJdbcType.INSTANCE);
        target.addDescriptor(LocalDateTimeJdbcType.INSTANCE);
        target.addDescriptor(LocalDateJdbcType.INSTANCE);
        target.addDescriptor(LocalTimeJdbcType.INSTANCE);
        target.addDescriptor(OffsetDateTimeJdbcType.INSTANCE);
        target.addDescriptor(OffsetTimeJdbcType.INSTANCE);
        target.addDescriptor(ZonedDateTimeJdbcType.INSTANCE);
        target.addDescriptor(DateJdbcType.INSTANCE);
        target.addDescriptor(TimestampJdbcType.INSTANCE);
        target.addDescriptor(TimestampWithTimeZoneJdbcType.INSTANCE);
        target.addDescriptor(TimeJdbcType.INSTANCE);
        target.addDescriptor(TimeWithTimeZoneJdbcType.INSTANCE);
        target.addDescriptor(DurationJdbcType.INSTANCE);
        target.addDescriptor(BinaryJdbcType.INSTANCE);
        target.addDescriptor(VarbinaryJdbcType.INSTANCE);
        target.addDescriptor(LongVarbinaryJdbcType.INSTANCE);
        target.addDescriptor(new LongVarbinaryJdbcType(4003));
        target.addDescriptor(CharJdbcType.INSTANCE);
        target.addDescriptor(VarcharJdbcType.INSTANCE);
        target.addDescriptor(LongVarcharJdbcType.INSTANCE);
        target.addDescriptor(new LongVarcharJdbcType(4001));
        target.addDescriptor(BlobJdbcType.DEFAULT);
        target.addDescriptor(ClobJdbcType.DEFAULT);
        target.addDescriptor(-15, CharJdbcType.INSTANCE);
        target.addDescriptor(-9, VarcharJdbcType.INSTANCE);
        target.addDescriptor(-16, LongVarcharJdbcType.INSTANCE);
        target.addDescriptor(2011, ClobJdbcType.DEFAULT);
        target.addDescriptor(new LongVarcharJdbcType(4002));
        target.addDescriptor(RowIdJdbcType.INSTANCE);
    }
    
    public interface BaselineTarget
    {
        void addDescriptor(final JdbcType p0);
        
        void addDescriptor(final int p0, final JdbcType p1);
    }
}
