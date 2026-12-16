// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.service.types;

import java.lang.reflect.Method;
import de.Keyle.MyPet.util.nbt.TagCompound;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.util.nbt.TagShort;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagString;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.service.ServiceName;
import de.Keyle.MyPet.api.util.service.ServiceContainer;

@ServiceName("RepositoryMyPetConverterService")
public class RepositoryMyPetConverterService implements ServiceContainer
{
    Version toVersion;
    
    @Override
    public boolean onEnable() {
        try {
            this.toVersion = Version.valueOf(MyPetApi.getCompatUtil().getInternalVersion());
        }
        catch (final Throwable e) {
            return false;
        }
        return true;
    }
    
    public void convert(final StoredMyPet pet) {
        Version fromVersion = Version.v1_7_R4;
        final TagCompound info = pet.getInfo();
        if (info.containsKey("Version")) {
            if (info.containsKeyAs("Version", TagString.class)) {
                fromVersion = Version.valueOf(info.getAs("Version", TagString.class).getStringData());
            }
            else if (info.containsKeyAs("Version", TagInt.class)) {
                fromVersion = Version.values()[info.getAs("Version", TagInt.class).getIntData() + 1];
            }
            else {
                fromVersion = Version.values()[info.getAs("Version", TagShort.class).getShortData()];
            }
        }
        for (final Version v : Version.values()) {
            if (v.ordinal() > fromVersion.ordinal()) {
                if (v.ordinal() > this.toVersion.ordinal()) {
                    break;
                }
                try {
                    final Method m = this.getClass().getDeclaredMethod(v.name(), StoredMyPet.class);
                    m.invoke(this, pet);
                }
                catch (final NoSuchMethodException | IllegalAccessException | InvocationTargetException ex) {}
            }
        }
    }
    
    public enum Version
    {
        UNKNOWN, 
        v1_7_R4, 
        v1_8_R1, 
        v1_8_R2, 
        v1_8_R3, 
        v1_9_R1, 
        v1_9_R2, 
        v1_10_R1, 
        v1_11_R1, 
        v1_12_R1, 
        v1_13_R1, 
        v1_13_R2, 
        v1_14_R1, 
        v1_15_R1, 
        v1_16_R1, 
        v1_16_R2, 
        v1_16_R3, 
        v1_17_R1, 
        v1_18_R1, 
        v1_18_R2, 
        v1_19_R1, 
        v1_19_R2, 
        v1_19_R3, 
        v1_20_R1, 
        v1_20_R2, 
        v1_20_R3, 
        v1_20_R4, 
        v1_21_R1, 
        v1_21_R2, 
        v1_21_R3;
    }
}
