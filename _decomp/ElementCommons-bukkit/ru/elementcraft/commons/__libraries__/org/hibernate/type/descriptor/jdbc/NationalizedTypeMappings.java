// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public final class NationalizedTypeMappings
{
    private static final Logger log;
    
    private NationalizedTypeMappings() {
    }
    
    public static int toNationalizedTypeCode(final int jdbcCode) {
        switch (jdbcCode) {
            case 1: {
                return -15;
            }
            case 2005: {
                return 2011;
            }
            case -1: {
                return -16;
            }
            case 12: {
                return -9;
            }
            default: {
                if (NationalizedTypeMappings.log.isDebugEnabled()) {
                    NationalizedTypeMappings.log.debug("Unable to locate nationalized jdbc-code equivalent for given jdbc code : " + jdbcCode);
                }
                return jdbcCode;
            }
        }
    }
    
    static {
        log = Logger.getLogger(NationalizedTypeMappings.class);
    }
}
