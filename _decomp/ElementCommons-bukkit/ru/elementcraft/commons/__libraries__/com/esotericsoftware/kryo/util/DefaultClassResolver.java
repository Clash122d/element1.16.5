// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.minlog.Log;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Registration;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.ClassResolver;

public class DefaultClassResolver implements ClassResolver
{
    public static final byte NAME = -1;
    protected Kryo kryo;
    protected final IntMap<Registration> idToRegistration;
    protected final IdentityMap<Class, Registration> classToRegistration;
    protected IdentityObjectIntMap<Class> classToNameId;
    protected IntMap<Class> nameIdToClass;
    protected ObjectMap<String, Class> nameToClass;
    protected int nextNameId;
    private int memoizedClassId;
    private Registration memoizedClassIdValue;
    private Class memoizedClass;
    private Registration memoizedClassValue;
    
    public DefaultClassResolver() {
        this.idToRegistration = new IntMap<Registration>();
        this.classToRegistration = new IdentityMap<Class, Registration>();
        this.memoizedClassId = -1;
    }
    
    @Override
    public void setKryo(final Kryo kryo) {
        this.kryo = kryo;
    }
    
    @Override
    public Registration register(final Registration registration) {
        this.memoizedClassId = -1;
        this.memoizedClass = null;
        if (registration == null) {
            throw new IllegalArgumentException("registration cannot be null.");
        }
        if (registration.getId() != -1) {
            if (Log.TRACE) {
                Log.trace("kryo", "Register class ID " + registration.getId() + ": " + Util.className(registration.getType()) + " (" + registration.getSerializer().getClass().getName() + ")");
            }
            this.idToRegistration.put(registration.getId(), registration);
        }
        else if (Log.TRACE) {
            Log.trace("kryo", "Register class name: " + Util.className(registration.getType()) + " (" + registration.getSerializer().getClass().getName() + ")");
        }
        this.classToRegistration.put(registration.getType(), registration);
        final Class wrapperClass = Util.getWrapperClass(registration.getType());
        if (wrapperClass != registration.getType()) {
            this.classToRegistration.put(wrapperClass, registration);
        }
        return registration;
    }
    
    @Override
    public Registration unregister(final int classID) {
        final Registration registration = this.idToRegistration.remove(classID);
        if (registration != null) {
            this.classToRegistration.remove(registration.getType());
            this.memoizedClassId = -1;
            this.memoizedClass = null;
            final Class wrapperClass = Util.getWrapperClass(registration.getType());
            if (wrapperClass != registration.getType()) {
                this.classToRegistration.remove(wrapperClass);
            }
        }
        return registration;
    }
    
    @Override
    public Registration registerImplicit(final Class type) {
        return this.register(new Registration(type, this.kryo.getDefaultSerializer(type), -1));
    }
    
    @Override
    public Registration getRegistration(final Class type) {
        if (type == this.memoizedClass) {
            return this.memoizedClassValue;
        }
        final Registration registration = this.classToRegistration.get(type);
        if (registration != null) {
            this.memoizedClass = type;
            this.memoizedClassValue = registration;
        }
        return registration;
    }
    
    @Override
    public Registration getRegistration(final int classID) {
        return this.idToRegistration.get(classID);
    }
    
    @Override
    public Registration writeClass(final Output output, final Class type) {
        if (type == null) {
            if (Log.TRACE || (Log.DEBUG && this.kryo.getDepth() == 1)) {
                Util.log("Write", null, output.position());
            }
            output.writeByte((byte)0);
            return null;
        }
        final Registration registration = this.kryo.getRegistration(type);
        if (registration.getId() == -1) {
            this.writeName(output, type, registration);
        }
        else {
            if (Log.TRACE) {
                Log.trace("kryo", "Write class " + registration.getId() + ": " + Util.className(type) + Util.pos(output.position()));
            }
            output.writeVarInt(registration.getId() + 2, true);
        }
        return registration;
    }
    
    protected void writeName(final Output output, final Class type, final Registration registration) {
        output.writeByte(1);
        if (this.classToNameId != null) {
            final int nameId = this.classToNameId.get(type, -1);
            if (nameId != -1) {
                if (Log.TRACE) {
                    Log.trace("kryo", "Write class name reference " + nameId + ": " + Util.className(type) + Util.pos(output.position()));
                }
                output.writeVarInt(nameId, true);
                return;
            }
        }
        if (Log.TRACE) {
            Log.trace("kryo", "Write class name: " + Util.className(type) + Util.pos(output.position()));
        }
        final int nameId = this.nextNameId++;
        if (this.classToNameId == null) {
            this.classToNameId = new IdentityObjectIntMap<Class>();
        }
        this.classToNameId.put(type, nameId);
        output.writeVarInt(nameId, true);
        if (registration.isTypeNameAscii()) {
            output.writeAscii(type.getName());
        }
        else {
            output.writeString(type.getName());
        }
    }
    
    @Override
    public Registration readClass(final Input input) {
        final int classID = input.readVarInt(true);
        switch (classID) {
            case 0: {
                if (Log.TRACE || (Log.DEBUG && this.kryo.getDepth() == 1)) {
                    Util.log("Read", null, input.position());
                }
                return null;
            }
            case 1: {
                return this.readName(input);
            }
            default: {
                if (classID == this.memoizedClassId) {
                    if (Log.TRACE) {
                        Log.trace("kryo", "Read class " + (classID - 2) + ": " + Util.className(this.memoizedClassIdValue.getType()) + Util.pos(input.position()));
                    }
                    return this.memoizedClassIdValue;
                }
                final Registration registration = this.idToRegistration.get(classID - 2);
                if (registration == null) {
                    throw new KryoException("Encountered unregistered class ID: " + (classID - 2));
                }
                if (Log.TRACE) {
                    Log.trace("kryo", "Read class " + (classID - 2) + ": " + Util.className(registration.getType()) + Util.pos(input.position()));
                }
                this.memoizedClassId = classID;
                return this.memoizedClassIdValue = registration;
            }
        }
    }
    
    protected Registration readName(final Input input) {
        final int nameId = input.readVarInt(true);
        if (this.nameIdToClass == null) {
            this.nameIdToClass = new IntMap<Class>();
        }
        Class type = this.nameIdToClass.get(nameId);
        if (type == null) {
            final String className = input.readString();
            type = this.getTypeByName(className);
            if (type == null) {
                try {
                    type = Class.forName(className, false, this.kryo.getClassLoader());
                }
                catch (final ClassNotFoundException ex) {
                    try {
                        type = Class.forName(className, false, Kryo.class.getClassLoader());
                    }
                    catch (final ClassNotFoundException ex2) {
                        throw new KryoException("Unable to find class: " + className, ex);
                    }
                }
                if (this.nameToClass == null) {
                    this.nameToClass = new ObjectMap<String, Class>();
                }
                this.nameToClass.put(className, type);
            }
            this.nameIdToClass.put(nameId, type);
            if (Log.TRACE) {
                Log.trace("kryo", "Read class name: " + className + Util.pos(input.position()));
            }
        }
        else if (Log.TRACE) {
            Log.trace("kryo", "Read class name reference " + nameId + ": " + Util.className(type) + Util.pos(input.position()));
        }
        return this.kryo.getRegistration(type);
    }
    
    protected Class getTypeByName(final String className) {
        return (this.nameToClass != null) ? this.nameToClass.get(className) : null;
    }
    
    @Override
    public void reset() {
        if (!this.kryo.isRegistrationRequired()) {
            if (this.classToNameId != null) {
                this.classToNameId.clear(2048);
            }
            if (this.nameIdToClass != null) {
                this.nameIdToClass.clear();
            }
            this.nextNameId = 0;
        }
    }
}
