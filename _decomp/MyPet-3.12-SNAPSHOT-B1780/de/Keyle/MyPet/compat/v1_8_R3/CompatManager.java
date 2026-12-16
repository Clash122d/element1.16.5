// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3;

import de.Keyle.MyPet.compat.v1_8_R3.services.EntityConverterService;
import de.Keyle.MyPet.api.util.service.ServiceContainer;
import de.Keyle.MyPet.compat.v1_8_R3.services.EggIconService;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_8_R3")
public class CompatManager extends de.Keyle.MyPet.api.util.CompatManager
{
    @Override
    public void init() {
        MyPetApi.getServiceManager().registerService(EggIconService.class);
        MyPetApi.getServiceManager().registerService(EntityConverterService.class);
    }
}
