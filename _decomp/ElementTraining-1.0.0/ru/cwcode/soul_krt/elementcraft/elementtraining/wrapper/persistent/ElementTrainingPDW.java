// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.wrapper.persistent;

import org.bukkit.persistence.PersistentDataType;
import ru.cwcode.soul_krt.elementcraft.elementtraining.wrapper.persistent.datatype.LocationPersistentDataType;
import org.bukkit.persistence.PersistentDataHolder;
import org.bukkit.Location;
import ru.cwcode.cwutils.persistent.PersistentWrapper;

public class ElementTrainingPDW extends PersistentWrapper
{
    public final PersistentWrapper.Field<Location> LOCATION_BEFORE_TRAINING;
    
    public ElementTrainingPDW(final PersistentDataHolder holder) {
        super(holder);
        this.LOCATION_BEFORE_TRAINING = (PersistentWrapper.Field<Location>)this.bind((PersistentDataType)new LocationPersistentDataType(), "ElementTraining:LOCATION_BEFORE_TRAINING".toLowerCase());
    }
}
