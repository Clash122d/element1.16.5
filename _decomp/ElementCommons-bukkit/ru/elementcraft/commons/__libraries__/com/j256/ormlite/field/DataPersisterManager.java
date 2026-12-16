// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types.EnumStringType;
import java.util.Iterator;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DataPersisterManager
{
    private static final DataPersister DEFAULT_ENUM_PERSISTER;
    private static final Map<String, DataPersister> builtInMap;
    private static List<DataPersister> registeredPersisters;
    
    private DataPersisterManager() {
    }
    
    public static void registerDataPersisters(final DataPersister... dataPersisters) {
        final List<DataPersister> newList = new ArrayList<DataPersister>();
        if (DataPersisterManager.registeredPersisters != null) {
            newList.addAll(DataPersisterManager.registeredPersisters);
        }
        for (final DataPersister persister : dataPersisters) {
            newList.add(persister);
        }
        DataPersisterManager.registeredPersisters = newList;
    }
    
    public static void clear() {
        DataPersisterManager.registeredPersisters = null;
    }
    
    public static DataPersister lookupForField(final Field field) {
        if (DataPersisterManager.registeredPersisters != null) {
            for (final DataPersister persister : DataPersisterManager.registeredPersisters) {
                if (persister.isValidForField(field)) {
                    return persister;
                }
                for (final Class<?> clazz : persister.getAssociatedClasses()) {
                    if (field.getType() == clazz) {
                        return persister;
                    }
                }
            }
        }
        final DataPersister dataPersister = DataPersisterManager.builtInMap.get(field.getType().getName());
        if (dataPersister != null) {
            return dataPersister;
        }
        if (field.getType().isEnum()) {
            return DataPersisterManager.DEFAULT_ENUM_PERSISTER;
        }
        return null;
    }
    
    static {
        DEFAULT_ENUM_PERSISTER = EnumStringType.getSingleton();
        DataPersisterManager.registeredPersisters = null;
        builtInMap = new HashMap<String, DataPersister>();
        for (final DataType dataType : DataType.values()) {
            final DataPersister persister = dataType.getDataPersister();
            if (persister != null) {
                for (final Class<?> clazz : persister.getAssociatedClasses()) {
                    DataPersisterManager.builtInMap.put(clazz.getName(), persister);
                }
                final String[] associatedClassNames = persister.getAssociatedClassNames();
                if (associatedClassNames != null) {
                    for (final String className : persister.getAssociatedClassNames()) {
                        DataPersisterManager.builtInMap.put(className, persister);
                    }
                }
            }
        }
    }
}
