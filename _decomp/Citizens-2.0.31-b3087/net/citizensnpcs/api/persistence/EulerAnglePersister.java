// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.persistence;

import net.citizensnpcs.api.util.DataKey;
import org.bukkit.util.EulerAngle;

public class EulerAnglePersister implements Persister<EulerAngle>
{
    @Override
    public EulerAngle create(final DataKey root) {
        final double x = root.getDouble("x");
        final double y = root.getDouble("y");
        final double z = root.getDouble("z");
        return new EulerAngle(x, y, z);
    }
    
    @Override
    public void save(final EulerAngle angle, final DataKey root) {
        root.setDouble("x", angle.getX());
        root.setDouble("y", angle.getY());
        root.setDouble("z", angle.getZ());
    }
}
