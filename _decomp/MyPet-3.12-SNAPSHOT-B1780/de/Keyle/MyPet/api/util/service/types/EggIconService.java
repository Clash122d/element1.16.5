// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.service.types;

import de.Keyle.MyPet.api.gui.IconMenuItem;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.util.service.ServiceName;
import de.Keyle.MyPet.api.util.service.ServiceContainer;

@ServiceName("EggIconService")
public abstract class EggIconService implements ServiceContainer
{
    public abstract void updateIcon(final MyPetType p0, final IconMenuItem p1);
}
