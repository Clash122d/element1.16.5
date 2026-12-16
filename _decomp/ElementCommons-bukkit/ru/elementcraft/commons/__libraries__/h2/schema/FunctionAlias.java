// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.schema;

import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.h2.Driver;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import java.lang.reflect.Array;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.expression.Alias;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter2;
import java.sql.ResultSet;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.Iterator;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import ru.elementcraft.commons.__libraries__.h2.util.SourceCompiler;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public final class FunctionAlias extends UserDefinedFunction
{
    private String methodName;
    private String source;
    private JavaMethod[] javaMethods;
    private boolean deterministic;
    
    private FunctionAlias(final Schema schema, final int n, final String s) {
        super(schema, n, s, 3);
    }
    
    public static FunctionAlias newInstance(final Schema schema, final int n, final String s, final String s2, final boolean b) {
        final FunctionAlias functionAlias = new FunctionAlias(schema, n, s);
        final int index = s2.indexOf(40);
        final int lastIndex = s2.lastIndexOf(46, (index < 0) ? s2.length() : index);
        if (lastIndex < 0) {
            throw DbException.get(42000, s2);
        }
        functionAlias.className = s2.substring(0, lastIndex);
        functionAlias.methodName = s2.substring(lastIndex + 1);
        functionAlias.init(b);
        return functionAlias;
    }
    
    public static FunctionAlias newInstanceFromSource(final Schema schema, final int n, final String s, final String source, final boolean b) {
        final FunctionAlias functionAlias = new FunctionAlias(schema, n, s);
        functionAlias.source = source;
        functionAlias.init(b);
        return functionAlias;
    }
    
    private void init(final boolean b) {
        try {
            this.load();
        }
        catch (final DbException ex) {
            if (!b) {
                throw ex;
            }
        }
    }
    
    private synchronized void load() {
        if (this.javaMethods != null) {
            return;
        }
        if (this.source != null) {
            this.loadFromSource();
        }
        else {
            this.loadClass();
        }
    }
    
    private void loadFromSource() {
        final SourceCompiler compiler = this.database.getCompiler();
        synchronized (compiler) {
            final String string = "ru.elementcraft.commons.__libraries__.h2.dynamic." + this.getName();
            compiler.setSource(string, this.source);
            try {
                this.javaMethods = new JavaMethod[] { new JavaMethod(compiler.getMethod(string), 0) };
            }
            catch (final DbException ex) {
                throw ex;
            }
            catch (final Exception ex2) {
                throw DbException.get(42000, ex2, this.source);
            }
        }
    }
    
    private void loadClass() {
        final Method[] methods = JdbcUtils.loadUserClass(this.className).getMethods();
        final ArrayList list = new ArrayList(1);
        for (int i = 0; i < methods.length; ++i) {
            final Method method = methods[i];
            if (Modifier.isStatic(method.getModifiers())) {
                if (method.getName().equals(this.methodName) || getMethodSignature(method).equals(this.methodName)) {
                    final JavaMethod e = new JavaMethod(method, i);
                    for (final JavaMethod javaMethod : list) {
                        if (javaMethod.getParameterCount() == e.getParameterCount()) {
                            throw DbException.get(90073, javaMethod.toString(), e.toString());
                        }
                    }
                    list.add(e);
                }
            }
        }
        if (list.isEmpty()) {
            throw DbException.get(90139, this.methodName + " (" + this.className + ")");
        }
        Arrays.sort(this.javaMethods = list.toArray(new JavaMethod[0]));
    }
    
    private static String getMethodSignature(final Method method) {
        final StringBuilder sb = new StringBuilder(method.getName());
        sb.append('(');
        final Class<?>[] parameterTypes = method.getParameterTypes();
        for (int i = 0; i < parameterTypes.length; ++i) {
            if (i > 0) {
                sb.append(',');
            }
            final Class<?> clazz = parameterTypes[i];
            if (clazz.isArray()) {
                sb.append(clazz.getComponentType().getName()).append("[]");
            }
            else {
                sb.append(clazz.getName());
            }
        }
        return sb.append(')').toString();
    }
    
    @Override
    public String getDropSQL() {
        return this.getSQL(new StringBuilder("DROP ALIAS IF EXISTS "), 0).toString();
    }
    
    @Override
    public String getCreateSQL() {
        final StringBuilder sb = new StringBuilder("CREATE FORCE ALIAS ");
        this.getSQL(sb, 0);
        if (this.deterministic) {
            sb.append(" DETERMINISTIC");
        }
        if (this.source != null) {
            StringUtils.quoteStringSQL(sb.append(" AS "), this.source);
        }
        else {
            StringUtils.quoteStringSQL(sb.append(" FOR "), this.className + '.' + this.methodName);
        }
        return sb.toString();
    }
    
    @Override
    public int getType() {
        return 9;
    }
    
    @Override
    public synchronized void removeChildrenAndResources(final SessionLocal sessionLocal) {
        this.database.removeMeta(sessionLocal, this.getId());
        this.className = null;
        this.methodName = null;
        this.javaMethods = null;
        this.invalidate();
    }
    
    public JavaMethod findJavaMethod(final Expression[] array) {
        this.load();
        final int length = array.length;
        for (final JavaMethod javaMethod : this.javaMethods) {
            final int parameterCount = javaMethod.getParameterCount();
            if (parameterCount == length || (javaMethod.isVarArgs() && parameterCount <= length + 1)) {
                return javaMethod;
            }
        }
        throw DbException.get(90087, this.getName() + " (" + this.className + ", parameter count: " + length + ")");
    }
    
    public String getJavaMethodName() {
        return this.methodName;
    }
    
    public JavaMethod[] getJavaMethods() {
        this.load();
        return this.javaMethods;
    }
    
    public void setDeterministic(final boolean deterministic) {
        this.deterministic = deterministic;
    }
    
    public boolean isDeterministic() {
        return this.deterministic;
    }
    
    public String getSource() {
        return this.source;
    }
    
    public static class JavaMethod implements Comparable<JavaMethod>
    {
        private final int id;
        private final Method method;
        private final TypeInfo dataType;
        private boolean hasConnectionParam;
        private boolean varArgs;
        private Class<?> varArgClass;
        private int paramCount;
        
        JavaMethod(final Method method, final int id) {
            this.method = method;
            this.id = id;
            final Class<?>[] parameterTypes = method.getParameterTypes();
            this.paramCount = parameterTypes.length;
            if (this.paramCount > 0 && Connection.class.isAssignableFrom(parameterTypes[0])) {
                this.hasConnectionParam = true;
                --this.paramCount;
            }
            if (this.paramCount > 0) {
                final Class<?> clazz = parameterTypes[parameterTypes.length - 1];
                if (clazz.isArray() && method.isVarArgs()) {
                    this.varArgs = true;
                    this.varArgClass = clazz.getComponentType();
                }
            }
            final Class<?> returnType = method.getReturnType();
            this.dataType = (ResultSet.class.isAssignableFrom(returnType) ? null : ValueToObjectConverter2.classToType(returnType));
        }
        
        @Override
        public String toString() {
            return this.method.toString();
        }
        
        public boolean hasConnectionParam() {
            return this.hasConnectionParam;
        }
        
        public Value getValue(final SessionLocal sessionLocal, final Expression[] array, final boolean b) {
            final Object execute = this.execute(sessionLocal, array, b);
            if (Value.class.isAssignableFrom(this.method.getReturnType())) {
                return (Value)execute;
            }
            return ValueToObjectConverter.objectToValue(sessionLocal, execute, this.dataType.getValueType()).convertTo(this.dataType, sessionLocal);
        }
        
        public ResultInterface getTableValue(final SessionLocal sessionLocal, final Expression[] array, final boolean b) {
            final Object execute = this.execute(sessionLocal, array, b);
            if (execute == null) {
                throw DbException.get(90000, this.method.getName());
            }
            if (ResultInterface.class.isAssignableFrom(this.method.getReturnType())) {
                return (ResultInterface)execute;
            }
            return resultSetToResult(sessionLocal, (ResultSet)execute, b ? 0 : Integer.MAX_VALUE);
        }
        
        public static ResultInterface resultSetToResult(final SessionLocal sessionLocal, final ResultSet set, final int n) {
            try {
                Throwable t = null;
                try {
                    final ResultSetMetaData metaData = set.getMetaData();
                    final int columnCount = metaData.getColumnCount();
                    final Expression[] array = new Expression[columnCount];
                    for (int i = 0; i < columnCount; ++i) {
                        final String columnLabel = metaData.getColumnLabel(i + 1);
                        final String columnName = metaData.getColumnName(i + 1);
                        final String columnTypeName = metaData.getColumnTypeName(i + 1);
                        final int convertSQLTypeToValueType = DataType.convertSQLTypeToValueType(metaData.getColumnType(i + 1), columnTypeName);
                        final int precision = metaData.getPrecision(i + 1);
                        final int scale = metaData.getScale(i + 1);
                        TypeInfo typeInfo;
                        if (convertSQLTypeToValueType == 40 && columnTypeName.endsWith(" ARRAY")) {
                            typeInfo = TypeInfo.getTypeInfo(40, -1L, 0, TypeInfo.getTypeInfo(DataType.getTypeByName(columnTypeName.substring(0, columnTypeName.length() - 6), sessionLocal.getMode()).type));
                        }
                        else {
                            typeInfo = TypeInfo.getTypeInfo(convertSQLTypeToValueType, precision, scale, null);
                        }
                        Expression expression = new ExpressionColumn(sessionLocal.getDatabase(), new Column(columnName, typeInfo));
                        if (!columnLabel.equals(columnName)) {
                            expression = new Alias(expression, columnLabel, false);
                        }
                        array[i] = expression;
                    }
                    final LocalResult localResult = new LocalResult(sessionLocal, array, columnCount, columnCount);
                    for (int n2 = 0; n2 < n && set.next(); ++n2) {
                        final Value[] array2 = new Value[columnCount];
                        for (int j = 0; j < columnCount; ++j) {
                            array2[j] = ValueToObjectConverter.objectToValue(sessionLocal, set.getObject(j + 1), array[j].getType().getValueType());
                        }
                        localResult.addRow(array2);
                    }
                    localResult.done();
                    return localResult;
                }
                catch (final Throwable t2) {
                    t = t2;
                    throw t2;
                }
                finally {
                    if (set != null) {
                        if (t != null) {
                            try {
                                set.close();
                            }
                            catch (final Throwable exception) {
                                t.addSuppressed(exception);
                            }
                        }
                        else {
                            set.close();
                        }
                    }
                }
            }
            catch (final SQLException ex) {
                throw DbException.convert(ex);
            }
        }
        
        private Object execute(final SessionLocal sessionLocal, final Expression[] array, final boolean b) {
            final Class<?>[] parameterTypes = this.method.getParameterTypes();
            final Object[] args = new Object[parameterTypes.length];
            int n = 0;
            final JdbcConnection connection = sessionLocal.createConnection(b);
            if (this.hasConnectionParam && args.length > 0) {
                args[n++] = connection;
            }
            Object instance = null;
            if (this.varArgs) {
                instance = Array.newInstance(this.varArgClass, array.length - args.length + 1 + (this.hasConnectionParam ? 1 : 0));
                args[args.length - 1] = instance;
            }
            for (int i = 0; i < array.length; ++i, ++n) {
                final boolean b2 = this.varArgs && n >= parameterTypes.length - 1;
                Class<?> varArgClass;
                if (b2) {
                    varArgClass = this.varArgClass;
                }
                else {
                    varArgClass = parameterTypes[n];
                }
                final Value value = array[i].getValue(sessionLocal);
                Object o;
                if (Value.class.isAssignableFrom(varArgClass)) {
                    o = value;
                }
                else {
                    final boolean primitive = varArgClass.isPrimitive();
                    if (value == ValueNull.INSTANCE) {
                        if (primitive) {
                            if (!b) {
                                return null;
                            }
                            o = DataType.getDefaultForPrimitiveType(varArgClass);
                        }
                        else {
                            o = null;
                        }
                    }
                    else {
                        o = ValueToObjectConverter.valueToObject(primitive ? Utils.getNonPrimitiveClass(varArgClass) : varArgClass, value, connection);
                    }
                }
                if (b2) {
                    Array.set(instance, n - args.length + 1, o);
                }
                else {
                    args[n] = o;
                }
            }
            final boolean autoCommit = sessionLocal.getAutoCommit();
            final Value lastIdentity = sessionLocal.getLastIdentity();
            final boolean defaultConnection = sessionLocal.getDatabase().getSettings().defaultConnection;
            try {
                sessionLocal.setAutoCommit(false);
                Object invoke;
                try {
                    if (defaultConnection) {
                        Driver.setDefaultConnection(sessionLocal.createConnection(b));
                    }
                    invoke = this.method.invoke(null, args);
                    if (invoke == null) {
                        return null;
                    }
                }
                catch (final InvocationTargetException ex) {
                    final StringBuilder append = new StringBuilder(this.method.getName()).append('(');
                    for (int j = 0; j < args.length; ++j) {
                        if (j > 0) {
                            append.append(", ");
                        }
                        append.append(args[j]);
                    }
                    append.append(')');
                    throw DbException.convertInvocation(ex, append.toString());
                }
                catch (final Exception ex2) {
                    throw DbException.convert(ex2);
                }
                return invoke;
            }
            finally {
                sessionLocal.setLastIdentity(lastIdentity);
                sessionLocal.setAutoCommit(autoCommit);
                if (defaultConnection) {
                    Driver.setDefaultConnection(null);
                }
            }
        }
        
        public Class<?>[] getColumnClasses() {
            return this.method.getParameterTypes();
        }
        
        public TypeInfo getDataType() {
            return this.dataType;
        }
        
        public int getParameterCount() {
            return this.paramCount;
        }
        
        public boolean isVarArgs() {
            return this.varArgs;
        }
        
        @Override
        public int compareTo(final JavaMethod javaMethod) {
            if (this.varArgs != javaMethod.varArgs) {
                return this.varArgs ? 1 : -1;
            }
            if (this.paramCount != javaMethod.paramCount) {
                return this.paramCount - javaMethod.paramCount;
            }
            if (this.hasConnectionParam != javaMethod.hasConnectionParam) {
                return this.hasConnectionParam ? 1 : -1;
            }
            return this.id - javaMethod.id;
        }
    }
}
