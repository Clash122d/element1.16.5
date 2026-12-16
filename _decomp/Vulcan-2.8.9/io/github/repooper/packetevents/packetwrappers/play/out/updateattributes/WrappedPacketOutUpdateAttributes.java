// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.updateattributes;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import io.github.repooper.packetevents.utils.attributesnapshot.AttributeSnapshotWrapper;
import java.util.ArrayList;
import java.util.Collection;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.entity.Entity;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.util.List;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutUpdateAttributes extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static Constructor packetConstructor;
    private List properties;
    private static String Vulcan_q;
    private static final long c;
    
    public WrappedPacketOutUpdateAttributes(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutUpdateAttributes(final int entityID, final List properties) {
        this.entityID = entityID;
        this.properties = properties;
    }
    
    public WrappedPacketOutUpdateAttributes(final Entity entity, final List properties) {
        final long n = WrappedPacketOutUpdateAttributes.c ^ 0x20109CF71363L;
        Vulcan_d();
        this.entityID = entity.getEntityId();
        try {
            this.properties = properties;
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_Z("CMp7Fc");
            }
        }
        catch (final RuntimeException ex) {
            throw a((Exception)ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            WrappedPacketOutUpdateAttributes.packetConstructor = PacketTypeClasses$Play$Server.UPDATE_ATTRIBUTES.getConstructor(Integer.TYPE, Collection.class);
        }
        catch (final NoSuchMethodException ex) {
            ex.printStackTrace();
        }
    }
    
    public List Vulcan_t(final Object[] array) {
        final long n = WrappedPacketOutUpdateAttributes.c ^ (long)array[0];
        final long l = n ^ 0x3064BD258679L;
        final String vulcan_d = Vulcan_d();
        Label_0181: {
            try {
                final WrappedPacketOutUpdateAttributes wrappedPacketOutUpdateAttributes = this;
                if (vulcan_d == null) {
                    return wrappedPacketOutUpdateAttributes.properties;
                }
                if (this.packet == null) {
                    break Label_0181;
                }
            }
            catch (final RuntimeException ex) {
                throw a((Exception)ex);
            }
            final List vulcan_P = this.Vulcan_P(new Object[] { 0, l });
            final ArrayList list = new ArrayList(vulcan_P.size());
            ArrayList list2 = null;
        Label_0106:
            for (final Object next : vulcan_P) {
                try {
                    do {
                        if (n > 0L) {
                            list2 = list;
                            if (vulcan_d == null) {
                                return list2;
                            }
                            list2.add(new AttributeSnapshotWrapper(new NMSPacket(next)));
                        }
                        if (vulcan_d == null) {
                            continue;
                        }
                        continue Label_0106;
                    } while (n <= 0L);
                }
                catch (final RuntimeException ex2) {
                    throw a((Exception)ex2);
                }
                break;
            }
            return list2;
        }
        final WrappedPacketOutUpdateAttributes wrappedPacketOutUpdateAttributes = this;
        return wrappedPacketOutUpdateAttributes.properties;
    }
    
    public void Vulcan_i(final Object[] array) {
        final List properties = (List)array[0];
        final long n = WrappedPacketOutUpdateAttributes.c ^ (long)array[1];
        final long l = n ^ 0x4F89E59DDB0CL;
        final String vulcan_d = Vulcan_d();
        WrappedPacketOutUpdateAttributes wrappedPacketOutUpdateAttributes = null;
        Label_0196: {
            try {
                wrappedPacketOutUpdateAttributes = this;
                if (vulcan_d == null) {
                    break Label_0196;
                }
                if (this.packet == null) {
                    break Label_0196;
                }
            }
            catch (final RuntimeException ex) {
                throw a((Exception)ex);
            }
            final ArrayList list = new ArrayList(properties.size());
            Label_0191: {
                String s = null;
                for (final AttributeSnapshotWrapper attributeSnapshotWrapper : properties) {
                    try {
                        list.add(attributeSnapshotWrapper.Vulcan_Z(new Object[0]).Vulcan_y(new Object[0]));
                        do {
                            s = vulcan_d;
                            if (n <= 0L) {
                                break Label_0191;
                            }
                            if (s == null) {
                                break Label_0191;
                            }
                            if (vulcan_d == null) {
                                continue;
                            }
                            continue Label_0191;
                        } while (n <= 0L);
                    }
                    catch (final RuntimeException ex2) {
                        throw a((Exception)ex2);
                    }
                    break;
                }
                this.Vulcan_J(new Object[] { 0, list, l });
                try {
                    if (s != null) {
                        return;
                    }
                    wrappedPacketOutUpdateAttributes = this;
                }
                catch (final RuntimeException ex3) {
                    throw a((Exception)ex3);
                }
            }
        }
        wrappedPacketOutUpdateAttributes.properties = properties;
    }
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutUpdateAttributes.c ^ 0x40BB2B572518L;
        final long l = n ^ 0x21A93FB165A9L;
        final long i = n ^ 0x42E6DDD11BD0L;
        final String vulcan_d = Vulcan_d();
        final List vulcan_t = this.Vulcan_t(new Object[] { l });
        final String s = vulcan_d;
        final ArrayList list = new ArrayList(vulcan_t.size());
        for (final AttributeSnapshotWrapper attributeSnapshotWrapper : vulcan_t) {
            try {
                final Object instance;
                final ArrayList list2 = (ArrayList)(instance = list);
                if (s == null) {
                    return instance;
                }
                list2.add(attributeSnapshotWrapper.Vulcan_Z(new Object[0]).Vulcan_y(new Object[0]));
                if (s != null) {
                    continue;
                }
            }
            catch (final Exception ex) {
                throw a(ex);
            }
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
            break;
        }
        return WrappedPacketOutUpdateAttributes.packetConstructor.newInstance(this.Vulcan_M(new Object[] { i }), list);
    }
    
    public static void Vulcan_Z(final String vulcan_q) {
        WrappedPacketOutUpdateAttributes.Vulcan_q = vulcan_q;
    }
    
    public static String Vulcan_d() {
        return WrappedPacketOutUpdateAttributes.Vulcan_q;
    }
    
    static {
        c = Vulcan_a.a(8116512015243561893L, 8034154557237662807L, MethodHandles.lookup().lookupClass()).a(235723527247400L);
        if (Vulcan_d() == null) {
            Vulcan_Z("QhzJyc");
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
