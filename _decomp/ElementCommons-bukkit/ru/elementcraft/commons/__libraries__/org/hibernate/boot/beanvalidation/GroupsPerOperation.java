// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.beanvalidation;

import jakarta.validation.groups.Default;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoadingException;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.ClassLoaderAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.Map;

public class GroupsPerOperation
{
    private static final String JPA_GROUP_PREFIX = "javax.persistence.validation.group.";
    private static final String JAKARTA_JPA_GROUP_PREFIX = "ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.group.";
    private static final String HIBERNATE_GROUP_PREFIX = "ru.elementcraft.commons.__libraries__.org.hibernate.validator.group.";
    private static final Class<?>[] DEFAULT_GROUPS;
    private static final Class<?>[] EMPTY_GROUPS;
    private final Map<Operation, Class<?>[]> groupsPerOperation;
    
    private GroupsPerOperation() {
        this.groupsPerOperation = (Map<Operation, Class<?>[]>)CollectionHelper.mapOfSize(4);
    }
    
    public static GroupsPerOperation from(final Map settings, final ClassLoaderAccess classLoaderAccess) {
        final GroupsPerOperation groupsPerOperation = new GroupsPerOperation();
        applyOperationGrouping(groupsPerOperation, Operation.INSERT, settings, classLoaderAccess);
        applyOperationGrouping(groupsPerOperation, Operation.UPDATE, settings, classLoaderAccess);
        applyOperationGrouping(groupsPerOperation, Operation.DELETE, settings, classLoaderAccess);
        applyOperationGrouping(groupsPerOperation, Operation.UPSERT, settings, classLoaderAccess);
        applyOperationGrouping(groupsPerOperation, Operation.DDL, settings, classLoaderAccess);
        return groupsPerOperation;
    }
    
    private static void applyOperationGrouping(final GroupsPerOperation groupsPerOperation, final Operation operation, final Map settings, final ClassLoaderAccess classLoaderAccess) {
        groupsPerOperation.groupsPerOperation.put(operation, buildGroupsForOperation(operation, settings, classLoaderAccess));
    }
    
    public static Class<?>[] buildGroupsForOperation(final Operation operation, final Map settings, final ClassLoaderAccess classLoaderAccess) {
        Object property = settings.get(operation.getJakartaGroupPropertyName());
        if (property == null) {
            property = settings.get(operation.getGroupPropertyName());
        }
        if (property == null) {
            return (operation == Operation.DELETE) ? GroupsPerOperation.EMPTY_GROUPS : GroupsPerOperation.DEFAULT_GROUPS;
        }
        if (property instanceof Class[]) {
            return (Class[])property;
        }
        if (!(property instanceof String)) {
            throw new HibernateException("ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.group." + operation.getJakartaGroupPropertyName() + " is of unknown type: String or Class<?>[] only");
        }
        final String stringProperty = (String)property;
        final String[] groupNames = stringProperty.split(",");
        if (groupNames.length == 1 && groupNames[0].isEmpty()) {
            return GroupsPerOperation.EMPTY_GROUPS;
        }
        final List<Class<?>> groupsList = new ArrayList<Class<?>>(groupNames.length);
        for (final String groupName : groupNames) {
            final String cleanedGroupName = groupName.trim();
            if (cleanedGroupName.length() > 0) {
                try {
                    groupsList.add(classLoaderAccess.classForName(cleanedGroupName));
                }
                catch (final ClassLoadingException e) {
                    throw new HibernateException("Unable to load class " + cleanedGroupName, (Throwable)e);
                }
            }
        }
        return groupsList.toArray(new Class[groupsList.size()]);
    }
    
    public Class<?>[] get(final Operation operation) {
        return this.groupsPerOperation.get(operation);
    }
    
    static {
        DEFAULT_GROUPS = new Class[] { Default.class };
        EMPTY_GROUPS = new Class[0];
    }
    
    public enum Operation
    {
        INSERT("persist", "javax.persistence.validation.group.pre-persist", "ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.group.pre-persist"), 
        UPDATE("update", "javax.persistence.validation.group.pre-update", "ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.group.pre-update"), 
        DELETE("remove", "javax.persistence.validation.group.pre-remove", "ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.group.pre-remove"), 
        UPSERT("upsert", "javax.persistence.validation.group.pre-upsert", "ru.elementcraft.commons.__libraries__.jakarta.persistence.validation.group.pre-upsert"), 
        DDL("ddl", "ru.elementcraft.commons.__libraries__.org.hibernate.validator.group.ddl", "ru.elementcraft.commons.__libraries__.org.hibernate.validator.group.ddl");
        
        private final String exposedName;
        private final String groupPropertyName;
        private final String jakartaGroupPropertyName;
        
        private Operation(final String exposedName, final String groupProperty, final String jakartaGroupPropertyName) {
            this.exposedName = exposedName;
            this.groupPropertyName = groupProperty;
            this.jakartaGroupPropertyName = jakartaGroupPropertyName;
        }
        
        public String getName() {
            return this.exposedName;
        }
        
        public String getGroupPropertyName() {
            return this.groupPropertyName;
        }
        
        public String getJakartaGroupPropertyName() {
            return this.jakartaGroupPropertyName;
        }
    }
}
