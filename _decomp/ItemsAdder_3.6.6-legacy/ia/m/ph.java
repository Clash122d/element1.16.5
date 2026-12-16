// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.HashMap;
import ia.sh.io.protostuff.Output;
import ia.sh.io.protostuff.Input;
import java.util.Map;
import ia.sh.io.protostuff.Schema;

public final class pH implements Schema<pG>
{
    private static final pH Pd;
    private static final Map<String, Integer> Pe;
    
    public pG lU() {
        return pG.lv();
    }
    
    @Override
    public Class<pG> typeClass() {
        return pG.class;
    }
    
    @Override
    public String messageName() {
        return pG.class.getSimpleName();
    }
    
    @Override
    public String messageFullName() {
        return pG.class.getName();
    }
    
    @Deprecated
    public boolean k(final pG pg) {
        return true;
    }
    
    public void a(final Input input, final pG pg) {
        while (true) {
            final int fieldNumber = input.readFieldNumber((Schema<Object>)this);
            if (fieldNumber == 0) {
                break;
            }
            switch (fieldNumber) {
                case 1: {
                    pg.OT = input.mergeObject(pg.OT, pQ.PA);
                    pG.a(pg, 1);
                    continue;
                }
                case 2: {
                    pg.OU = input.readInt32();
                    pG.a(pg, 2);
                    continue;
                }
                case 3: {
                    pg.OV = input.readBool();
                    pG.a(pg, 4);
                    continue;
                }
                case 4: {
                    pg.OW = input.readInt32();
                    pG.a(pg, 8);
                    continue;
                }
                case 5: {
                    pg.OX = input.readString();
                    pG.a(pg, 16);
                    continue;
                }
                case 6: {
                    pg.OY = input.readInt32();
                    pG.a(pg, 32);
                    continue;
                }
                case 7: {
                    pg.OZ = input.readInt32();
                    pG.a(pg, 64);
                    continue;
                }
                case 8: {
                    pg.Pa = input.readBool();
                    pG.a(pg, 128);
                    continue;
                }
                default: {
                    input.handleUnknownField(fieldNumber, (Schema<Object>)this);
                    continue;
                }
            }
        }
        pg.lu();
    }
    
    public void a(final Output output, final pG pg) {
        if ((pg.Pb & 0x1) == 0x1) {
            output.writeObject(1, pg.OT, pQ.PA, false);
        }
        if ((pg.Pb & 0x2) == 0x2) {
            output.writeInt32(2, pg.OU, false);
        }
        if ((pg.Pb & 0x4) == 0x4) {
            output.writeBool(3, pg.OV, false);
        }
        if ((pg.Pb & 0x8) == 0x8) {
            output.writeInt32(4, pg.OW, false);
        }
        if ((pg.Pb & 0x10) == 0x10) {
            output.writeString(5, pg.OX, false);
        }
        if ((pg.Pb & 0x20) == 0x20) {
            output.writeInt32(6, pg.OY, false);
        }
        if ((pg.Pb & 0x40) == 0x40) {
            output.writeInt32(7, pg.OZ, false);
        }
        if ((pg.Pb & 0x80) == 0x80) {
            output.writeBool(8, pg.Pa, false);
        }
    }
    
    @Override
    public String getFieldName(final int n) {
        switch (n) {
            case 1: {
                return "inventory";
            }
            case 2: {
                return "cropSeedId";
            }
            case 3: {
                return "isLiquid";
            }
            case 4: {
                return "realBiomeId";
            }
            case 5: {
                return "song";
            }
            case 6: {
                return "instrument";
            }
            case 7: {
                return "fireAge";
            }
            case 8: {
                return "isOtherPluginCustomBlock";
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public int getFieldNumber(final String s) {
        final Integer n = pH.Pe.get(s);
        return (n == null) ? 0 : n;
    }
    
    static {
        Pd = new pH();
        (Pe = new HashMap<String, Integer>()).put("inventory", 1);
        pH.Pe.put("cropSeedId", 2);
        pH.Pe.put("isLiquid", 3);
        pH.Pe.put("realBiomeId", 4);
        pH.Pe.put("song", 5);
        pH.Pe.put("instrument", 6);
        pH.Pe.put("fireAge", 7);
        pH.Pe.put("isOtherPluginCustomBlock", 8);
    }
}
