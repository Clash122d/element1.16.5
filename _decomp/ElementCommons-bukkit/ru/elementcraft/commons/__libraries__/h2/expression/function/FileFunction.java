// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.io.Reader;
import java.io.InputStreamReader;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class FileFunction extends Function1_2
{
    public static final int FILE_READ = 0;
    public static final int FILE_WRITE = 1;
    private static final String[] NAMES;
    private final int function;
    
    public FileFunction(final Expression expression, final Expression expression2, final int function) {
        super(expression, expression2);
        this.function = function;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        sessionLocal.getUser().checkAdmin();
        Value value = this.left.getValue(sessionLocal);
        if (value == ValueNull.INSTANCE) {
            return ValueNull.INSTANCE;
        }
        switch (this.function) {
            case 0: {
                final String string = value.getString();
                final Database database = sessionLocal.getDatabase();
                try {
                    final long size = FileUtils.size(string);
                    ValueLob valueLob;
                    try (final InputStream inputStream = FileUtils.newInputStream(string)) {
                        if (this.right == null) {
                            valueLob = database.getLobStorage().createBlob(inputStream, size);
                        }
                        else {
                            final Value value2 = this.right.getValue(sessionLocal);
                            valueLob = database.getLobStorage().createClob((value2 == ValueNull.INSTANCE) ? new InputStreamReader(inputStream) : new InputStreamReader(inputStream, value2.getString()), size);
                        }
                    }
                    value = sessionLocal.addTemporaryLob(valueLob);
                    break;
                }
                catch (final IOException ex) {
                    throw DbException.convertIOException(ex, string);
                }
            }
            case 1: {
                final Value value3 = this.right.getValue(sessionLocal);
                if (value3 == ValueNull.INSTANCE) {
                    value = ValueNull.INSTANCE;
                    break;
                }
                final String string2 = value3.getString();
                try (final OutputStream outputStream = Files.newOutputStream(Paths.get(string2, new String[0]), new OpenOption[0]);
                     final InputStream inputStream2 = value.getInputStream()) {
                    value = ValueBigint.get(IOUtils.copy(inputStream2, outputStream));
                }
                catch (final IOException ex2) {
                    throw DbException.convertIOException(ex2, string2);
                }
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return value;
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        if (this.right != null) {
            this.right = this.right.optimize(sessionLocal);
        }
        switch (this.function) {
            case 0: {
                this.type = ((this.right == null) ? TypeInfo.getTypeInfo(7, 2147483647L, 0, null) : TypeInfo.getTypeInfo(3, 2147483647L, 0, null));
                break;
            }
            case 1: {
                this.type = TypeInfo.TYPE_BIGINT;
                break;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
        return this;
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 2:
            case 8: {
                return false;
            }
            case 5: {
                if (this.function == 1) {
                    return false;
                }
                break;
            }
        }
        return super.isEverything(expressionVisitor);
    }
    
    @Override
    public String getName() {
        return FileFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "FILE_READ", "FILE_WRITE" };
    }
}
