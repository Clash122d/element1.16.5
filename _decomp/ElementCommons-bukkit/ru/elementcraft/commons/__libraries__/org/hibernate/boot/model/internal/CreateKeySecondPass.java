// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.JoinedSubclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;

public class CreateKeySecondPass implements SecondPass
{
    private RootClass rootClass;
    private JoinedSubclass joinedSubClass;
    
    public CreateKeySecondPass(final RootClass rootClass) {
        this.rootClass = rootClass;
    }
    
    public CreateKeySecondPass(final JoinedSubclass joinedSubClass) {
        this.joinedSubClass = joinedSubClass;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) {
        if (this.rootClass != null) {
            this.rootClass.createPrimaryKey();
        }
        else {
            if (this.joinedSubClass == null) {
                throw new AssertionError((Object)"rootClass and joinedSubClass are null");
            }
            this.joinedSubClass.createPrimaryKey();
            this.joinedSubClass.createForeignKey();
        }
    }
}
