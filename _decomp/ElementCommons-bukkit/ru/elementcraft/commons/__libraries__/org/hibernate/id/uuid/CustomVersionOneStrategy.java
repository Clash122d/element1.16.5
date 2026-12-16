// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.uuid;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.build.AllowSysOut;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.BytesHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.UUIDGenerationStrategy;

public class CustomVersionOneStrategy implements UUIDGenerationStrategy, UuidValueGenerator
{
    private final long mostSignificantBits;
    
    @Override
    public int getGeneratedVersion() {
        return 1;
    }
    
    public CustomVersionOneStrategy() {
        final byte[] hiBits = new byte[8];
        System.arraycopy(Helper.getAddressBytes(), 0, hiBits, 0, 4);
        System.arraycopy(Helper.getJvmIdentifierBytes(), 0, hiBits, 4, 4);
        final byte[] array = hiBits;
        final int n = 6;
        array[n] &= 0xF;
        final byte[] array2 = hiBits;
        final int n2 = 6;
        array2[n2] |= 0x10;
        this.mostSignificantBits = BytesHelper.asLong(hiBits);
    }
    
    @Override
    public UUID generateUuid(final SharedSessionContractImplementor session) {
        final long leastSignificantBits = generateLeastSignificantBits(System.currentTimeMillis());
        return new UUID(this.mostSignificantBits, leastSignificantBits);
    }
    
    @Override
    public UUID generateUUID(final SharedSessionContractImplementor session) {
        return this.generateUuid(session);
    }
    
    public long getMostSignificantBits() {
        return this.mostSignificantBits;
    }
    
    public static long generateLeastSignificantBits(final long seed) {
        final byte[] loBits = new byte[8];
        final short hiTime = (short)(seed >>> 32);
        final int loTime = (int)seed;
        System.arraycopy(BytesHelper.fromShort(hiTime), 0, loBits, 0, 2);
        System.arraycopy(BytesHelper.fromInt(loTime), 0, loBits, 2, 4);
        System.arraycopy(Helper.getCountBytes(), 0, loBits, 6, 2);
        final byte[] array = loBits;
        final int n = 0;
        array[n] &= 0x3F;
        final byte[] array2 = loBits;
        final int n2 = 0;
        array2[n2] |= (byte)128;
        return BytesHelper.asLong(loBits);
    }
    
    @AllowSysOut
    public static void main(final String[] args) {
        final CustomVersionOneStrategy strategy = new CustomVersionOneStrategy();
        for (int i = 0; i < 1000; ++i) {
            System.out.println("Generation # " + i + " ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            final byte[] loBits = new byte[8];
            final long sysTime = System.currentTimeMillis();
            final short hiTime = (short)(System.currentTimeMillis() >>> 32);
            final int loTime = (int)sysTime;
            System.arraycopy(BytesHelper.fromShort(hiTime), 0, loBits, 0, 2);
            System.arraycopy(BytesHelper.fromInt(loTime), 0, loBits, 2, 4);
            System.arraycopy(Helper.getCountBytes(), 0, loBits, 6, 2);
            System.out.println("    before bit setting ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("       loBits[0] : " + BytesHelper.toBinaryString(loBits[0]));
            System.out.println("             lsb : " + BytesHelper.toBinaryString(BytesHelper.asLong(loBits)));
            System.out.println("    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            final byte[] array = loBits;
            final int n = 0;
            array[n] &= 0x3F;
            final byte[] array2 = loBits;
            final int n2 = 0;
            array2[n2] |= (byte)128;
            System.out.println("    after bit setting ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("       loBits[0] : " + BytesHelper.toBinaryString(loBits[0]));
            final long leastSignificantBits = BytesHelper.asLong(loBits);
            System.out.println("             lsb : " + BytesHelper.toBinaryString(leastSignificantBits));
            System.out.println("    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            final UUID uuid = new UUID(strategy.mostSignificantBits, leastSignificantBits);
            System.out.println("  uuid : " + uuid.toString());
            System.out.println("  variant : " + uuid.variant());
            System.out.println("  version : " + uuid.version());
            if (uuid.variant() != 2) {
                throw new RuntimeException("bad variant");
            }
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        }
    }
}
