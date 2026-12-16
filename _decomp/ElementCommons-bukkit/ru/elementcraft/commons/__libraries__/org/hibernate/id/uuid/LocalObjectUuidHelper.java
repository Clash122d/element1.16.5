// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.uuid;

import java.util.UUID;

public class LocalObjectUuidHelper
{
    private LocalObjectUuidHelper() {
    }
    
    public static String generateLocalObjectUuid() {
        return UUID.randomUUID().toString();
    }
}
