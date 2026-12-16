// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.PostInsertIdentityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.GetGeneratedKeysDelegate;

@Deprecated(forRemoval = true)
@Remove
public class Oracle12cGetGeneratedKeysDelegate extends GetGeneratedKeysDelegate
{
    @Deprecated(forRemoval = true, since = "6.5")
    public Oracle12cGetGeneratedKeysDelegate(final PostInsertIdentityPersister persister, final Dialect dialect) {
        this((EntityPersister)persister);
    }
    
    public Oracle12cGetGeneratedKeysDelegate(final EntityPersister persister) {
        super(persister, false, EventType.INSERT);
    }
}
