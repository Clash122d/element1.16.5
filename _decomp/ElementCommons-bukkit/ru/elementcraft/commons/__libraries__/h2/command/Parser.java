// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command;

import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateSynonym;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateTable;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateLinkedTable;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterTableAddConstraint;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CommandWithColumns;
import ru.elementcraft.commons.__libraries__.h2.command.dml.AlterTableSet;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterTableRenameConstraint;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterTableDropConstraint;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterTableAlterColumn;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterTableRenameColumn;
import java.util.TreeSet;
import ru.elementcraft.commons.__libraries__.h2.command.dml.ScriptCommand;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.h2.command.dml.RunScriptCommand;
import java.text.Collator;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import ru.elementcraft.commons.__libraries__.h2.command.dml.SetSessionCharacteristics;
import ru.elementcraft.commons.__libraries__.h2.engine.IsolationLevel;
import ru.elementcraft.commons.__libraries__.h2.engine.ConnectionInfo;
import ru.elementcraft.commons.__libraries__.h2.command.dml.SetTypes;
import ru.elementcraft.commons.__libraries__.h2.command.dml.Set;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterUser;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterSequence;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterSchemaRename;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterView;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterTableRename;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterDomainRename;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterDomainRenameConstraint;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterDomainExpressions;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterDomainDropConstraint;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterIndexRename;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateFunctionAlias;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateUser;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateTrigger;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.AlterDomainAddConstraint;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateDomain;
import ru.elementcraft.commons.__libraries__.h2.expression.function.BuiltinFunctions;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateAggregate;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateConstant;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateSchema;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateRole;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.GrantRevoke;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateIndex;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoRow;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoGeometry;
import ru.elementcraft.commons.__libraries__.h2.util.geometry.EWKTUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoEnum;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoNumeric;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateSequence;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.SequenceOptions;
import java.util.StringJoiner;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInterval;
import ru.elementcraft.commons.__libraries__.h2.util.IntervalUtils;
import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;
import ru.elementcraft.commons.__libraries__.h2.value.ValueUuid;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestamp;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTime;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimeTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.ValueJson;
import ru.elementcraft.commons.__libraries__.h2.value.ValueGeometry;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDate;
import ru.elementcraft.commons.__libraries__.h2.mode.OnDuplicateKeyValues;
import ru.elementcraft.commons.__libraries__.h2.mode.Regclass;
import ru.elementcraft.commons.__libraries__.h2.expression.DomainValueExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.Rownum;
import ru.elementcraft.commons.__libraries__.h2.expression.TypedValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import ru.elementcraft.commons.__libraries__.h2.expression.ArrayConstructorByQuery;
import ru.elementcraft.commons.__libraries__.h2.expression.FieldReference;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionList;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import ru.elementcraft.commons.__libraries__.h2.expression.UnaryOperation;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.expression.function.SetFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.Variable;
import ru.elementcraft.commons.__libraries__.h2.expression.Format;
import ru.elementcraft.commons.__libraries__.h2.expression.TimeZoneOperation;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.expression.SequenceValue;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CurrentDateTimeValueFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.WindowFunctionType;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.expression.function.SubstringFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.ConcatFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.table.ArrayTableFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.DateTimeFormatFunction;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.expression.function.TruncateValueFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.SignalFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CSVWriteFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.DBObjectFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.DataTypeSQLFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.FileFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.TableInfoFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.SysInfoFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.SessionControlFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.RandFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.HashFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.NullIfFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CryptFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.JsonConstructorFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.SoundexFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CompressFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.ArrayFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.XMLFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.RegexpFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.LengthFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.StringFunction2;
import ru.elementcraft.commons.__libraries__.h2.expression.function.ToCharFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.DayMonthNameFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.BitFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.MathFunction2;
import ru.elementcraft.commons.__libraries__.h2.expression.function.MathFunction1;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CompatibilitySequenceValueFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.SearchedCase;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionWithVariableParameters;
import ru.elementcraft.commons.__libraries__.h2.expression.function.TrimFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.StringFunction1;
import ru.elementcraft.commons.__libraries__.h2.expression.function.StringFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.DateTimeFunction;
import ru.elementcraft.commons.__libraries__.h2.mode.ModeFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CurrentGeneralValueSpecification;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CoalesceFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.SimpleCase;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CardinalityExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.ArrayElementReference;
import ru.elementcraft.commons.__libraries__.h2.mode.FunctionsPostgreSQL;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.WindowFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.WindowFrameBoundType;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.WindowFrameBound;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.WindowFrameExclusion;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.WindowFrameUnits;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.WindowFrame;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.Window;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.DataAnalysisOperation;
import ru.elementcraft.commons.__libraries__.h2.expression.aggregate.JavaAggregate;
import ru.elementcraft.commons.__libraries__.h2.schema.UserAggregate;
import ru.elementcraft.commons.__libraries__.h2.expression.aggregate.AbstractAggregate;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionWithFlags;
import ru.elementcraft.commons.__libraries__.h2.expression.aggregate.ListaggArguments;
import ru.elementcraft.commons.__libraries__.h2.expression.aggregate.Aggregate;
import ru.elementcraft.commons.__libraries__.h2.expression.aggregate.AggregateType;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CastSpecification;
import ru.elementcraft.commons.__libraries__.h2.expression.function.MathFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.BinaryOperation;
import ru.elementcraft.commons.__libraries__.h2.expression.ConcatenationOperation;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.ConditionInParameter;
import ru.elementcraft.commons.__libraries__.h2.util.json.JSONItemType;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.IsJsonPredicate;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.ConditionIn;
import ru.elementcraft.commons.__libraries__.h2.expression.Subquery;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.ConditionInQuery;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.TypePredicate;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.BooleanTest;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.NullPredicate;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.CompareLike;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.BetweenPredicate;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.UniquePredicate;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.ExistsPredicate;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.ConditionNot;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.ConditionAndOrN;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.ConditionLocalAndGlobal;
import ru.elementcraft.commons.__libraries__.h2.expression.Wildcard;
import ru.elementcraft.commons.__libraries__.h2.expression.Alias;
import ru.elementcraft.commons.__libraries__.h2.command.query.QueryOrderBy;
import ru.elementcraft.commons.__libraries__.h2.command.query.SelectUnion;
import ru.elementcraft.commons.__libraries__.h2.command.dml.Explain;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DeallocateProcedure;
import ru.elementcraft.commons.__libraries__.h2.schema.UserDefinedFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.JavaFunction;
import ru.elementcraft.commons.__libraries__.h2.command.dml.Call;
import ru.elementcraft.commons.__libraries__.h2.engine.Procedure;
import ru.elementcraft.commons.__libraries__.h2.command.dml.ExecuteProcedure;
import ru.elementcraft.commons.__libraries__.h2.command.dml.ExecuteImmediate;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.ConditionAndOr;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.Comparison;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DropAggregate;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DropDomain;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DropSynonym;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DropDatabase;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DropSchema;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DropFunctionAlias;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DropRole;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DropView;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DropTrigger;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DropConstant;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DropSequence;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DropUser;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DropIndex;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintActionType;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DropTable;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.SetComment;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.TruncateTable;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.h2.schema.FunctionAlias;
import ru.elementcraft.commons.__libraries__.h2.expression.function.table.JavaTableFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.table.LinkSchemaFunction;
import ru.elementcraft.commons.__libraries__.h2.expression.function.table.CSVReadFunction;
import ru.elementcraft.commons.__libraries__.h2.command.dml.DataChangeStatement;
import ru.elementcraft.commons.__libraries__.h2.table.DataChangeDeltaTable;
import ru.elementcraft.commons.__libraries__.h2.table.QueryExpressionTable;
import ru.elementcraft.commons.__libraries__.h2.command.query.TableValueConstructor;
import ru.elementcraft.commons.__libraries__.h2.table.RangeTable;
import ru.elementcraft.commons.__libraries__.h2.table.DualTable;
import ru.elementcraft.commons.__libraries__.h2.expression.function.table.TableFunction;
import ru.elementcraft.commons.__libraries__.h2.table.FunctionTable;
import ru.elementcraft.commons.__libraries__.h2.command.dml.Insert;
import ru.elementcraft.commons.__libraries__.h2.command.dml.MergeUsing;
import ru.elementcraft.commons.__libraries__.h2.command.dml.CommandWithValues;
import ru.elementcraft.commons.__libraries__.h2.command.dml.Merge;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.command.dml.Help;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.command.dml.Delete;
import ru.elementcraft.commons.__libraries__.h2.table.IndexHints;
import ru.elementcraft.commons.__libraries__.h2.command.dml.SetClauseList;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.command.dml.Update;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.PrepareProcedure;
import ru.elementcraft.commons.__libraries__.h2.command.dml.TransactionCommand;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.Analyze;
import ru.elementcraft.commons.__libraries__.h2.command.dml.BackupCommand;
import ru.elementcraft.commons.__libraries__.h2.engine.Mode;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.command.dml.NoOperation;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.DefineCommand;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;
import ru.elementcraft.commons.__libraries__.h2.engine.DbSettings;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.table.TableView;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.command.query.Select;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateView;
import java.util.ArrayList;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;

public class Parser
{
    private static final String WITH_STATEMENT_SUPPORTS_LIMITED_SUB_STATEMENTS = "WITH statement supports only SELECT, TABLE, VALUES, CREATE TABLE, INSERT, UPDATE, MERGE or DELETE statements";
    private final Database database;
    private final SessionLocal session;
    private final boolean identifiersToLower;
    private final boolean identifiersToUpper;
    private final boolean variableBinary;
    private final BitSet nonKeywords;
    ArrayList<Token> tokens;
    int tokenIndex;
    Token token;
    private int currentTokenType;
    private String currentToken;
    private String sqlCommand;
    private CreateView createView;
    private Prepared currentPrepared;
    private Select currentSelect;
    private List<TableView> cteCleanups;
    private ArrayList<Parameter> parameters;
    private BitSet usedParameters;
    private String schemaName;
    private ArrayList<String> expectedList;
    private boolean rightsChecked;
    private boolean recompileAlways;
    private boolean literalsChecked;
    private int orderInFrom;
    private boolean parseDomainConstraint;
    
    public static BitSet parseNonKeywords(final String[] array) {
        if (array.length == 0) {
            return null;
        }
        final BitSet set = new BitSet();
        for (int length = array.length, i = 0; i < length; ++i) {
            final int binarySearch = Arrays.binarySearch(Token.TOKENS, 3, 92, array[i]);
            if (binarySearch >= 0) {
                set.set(binarySearch);
            }
        }
        return set.isEmpty() ? null : set;
    }
    
    public static String formatNonKeywords(final BitSet set) {
        if (set == null || set.isEmpty()) {
            return "";
        }
        final StringBuilder sb = new StringBuilder();
        int nextSetBit = -1;
        while ((nextSetBit = set.nextSetBit(nextSetBit + 1)) >= 0) {
            if (nextSetBit >= 3 && nextSetBit <= 91) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(Token.TOKENS[nextSetBit]);
            }
        }
        return sb.toString();
    }
    
    public Parser(final SessionLocal session) {
        this.usedParameters = new BitSet();
        this.database = session.getDatabase();
        final DbSettings settings = this.database.getSettings();
        this.identifiersToLower = settings.databaseToLower;
        this.identifiersToUpper = settings.databaseToUpper;
        this.variableBinary = session.isVariableBinary();
        this.nonKeywords = session.getNonKeywords();
        this.session = session;
    }
    
    public Parser() {
        this.usedParameters = new BitSet();
        this.database = null;
        this.identifiersToLower = false;
        this.identifiersToUpper = false;
        this.variableBinary = false;
        this.nonKeywords = null;
        this.session = null;
    }
    
    public Prepared prepare(final String s) {
        final Prepared parse = this.parse(s, null);
        parse.prepare();
        if (this.currentTokenType != 93) {
            throw this.getSyntaxError();
        }
        return parse;
    }
    
    public Query prepareQueryExpression(final String s) {
        final Query query = (Query)this.parse(s, null);
        query.prepareExpressions();
        if (this.currentTokenType != 93) {
            throw this.getSyntaxError();
        }
        return query;
    }
    
    public Command prepareCommand(String substring) {
        try {
            final Prepared parse = this.parse(substring, null);
            if (this.currentTokenType != 115 && this.currentTokenType != 93) {
                this.addExpected(115);
                throw this.getSyntaxError();
            }
            try {
                parse.prepare();
            }
            catch (final Throwable t) {
                CommandContainer.clearCTE(this.session, parse);
                throw t;
            }
            final int start = this.token.start();
            if (start < substring.length()) {
                substring = substring.substring(0, start);
            }
            final CommandContainer commandContainer = new CommandContainer(this.session, substring, parse);
            while (this.currentTokenType == 115) {
                this.read();
            }
            if (this.currentTokenType != 93) {
                final int start2 = this.token.start();
                return this.prepareCommandList(commandContainer, parse, substring, this.sqlCommand.substring(start2), this.getRemainingTokens(start2));
            }
            return commandContainer;
        }
        catch (final DbException ex) {
            throw ex.addSQL(this.sqlCommand);
        }
    }
    
    private CommandList prepareCommandList(final CommandContainer commandContainer, Prepared parse, final String s, String substring, ArrayList<Token> remainingTokens) {
        try {
            final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
            while (!(parse instanceof DefineCommand)) {
                try {
                    parse = this.parse(substring, remainingTokens);
                }
                catch (final DbException ex) {
                    if (ex.getErrorCode() == 90123) {
                        throw ex;
                    }
                    return new CommandList(this.session, s, commandContainer, (ArrayList<Prepared>)smallArrayList, this.parameters, substring);
                }
                smallArrayList.add(parse);
                if (this.currentTokenType != 115 && this.currentTokenType != 93) {
                    this.addExpected(115);
                    throw this.getSyntaxError();
                }
                while (this.currentTokenType == 115) {
                    this.read();
                }
                if (this.currentTokenType == 93) {
                    return new CommandList(this.session, s, commandContainer, (ArrayList<Prepared>)smallArrayList, this.parameters, null);
                }
                final int start = this.token.start();
                substring = this.sqlCommand.substring(start);
                remainingTokens = this.getRemainingTokens(start);
            }
            return new CommandList(this.session, s, commandContainer, (ArrayList<Prepared>)smallArrayList, this.parameters, substring);
        }
        catch (final Throwable t) {
            commandContainer.clearCTE();
            throw t;
        }
    }
    
    private ArrayList<Token> getRemainingTokens(final int n) {
        final List<Token> subList = this.tokens.subList(this.tokenIndex, this.tokens.size());
        final ArrayList list = new ArrayList(subList);
        subList.clear();
        this.tokens.add(new Token.EndOfInputToken(n));
        final Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            ((Token)iterator.next()).subtractFromStart(n);
        }
        return (ArrayList<Token>)list;
    }
    
    Prepared parse(final String s, final ArrayList<Token> list) {
        this.initialize(s, list, false);
        Prepared prepared;
        try {
            prepared = this.parse(false);
        }
        catch (final DbException ex) {
            if (ex.getErrorCode() != 42000) {
                throw ex.addSQL(s);
            }
            this.resetTokenIndex();
            prepared = this.parse(true);
        }
        return prepared;
    }
    
    private Prepared parse(final boolean b) {
        if (b) {
            this.expectedList = new ArrayList<String>();
        }
        else {
            this.expectedList = null;
        }
        this.currentSelect = null;
        this.currentPrepared = null;
        this.createView = null;
        this.cteCleanups = null;
        this.recompileAlways = false;
        this.usedParameters.clear();
        this.read();
        Prepared prepared;
        try {
            prepared = this.parsePrepared();
            prepared.setCteCleanups(this.cteCleanups);
        }
        catch (final Throwable t) {
            if (this.cteCleanups != null) {
                CommandContainer.clearCTE(this.session, this.cteCleanups);
            }
            throw t;
        }
        prepared.setPrepareAlways(this.recompileAlways);
        prepared.setParameterList(this.parameters);
        return prepared;
    }
    
    private Prepared parsePrepared() {
        int n = this.tokenIndex;
        Prepared prepared = null;
        Label_0967: {
            switch (this.currentTokenType) {
                case 93:
                case 115: {
                    final NoOperation noOperation = new NoOperation(this.session);
                    this.setSQL(noOperation, n);
                    return noOperation;
                }
                case 92: {
                    this.readParameter().setValue(ValueNull.INSTANCE);
                    this.read(95);
                    n = this.tokenIndex;
                    this.read("CALL");
                    prepared = this.parseCall();
                    break;
                }
                case 69:
                case 75:
                case 85:
                case 105: {
                    prepared = this.parseQuery();
                    break;
                }
                case 89: {
                    this.read();
                    prepared = this.parseWithStatementOrQuery(n);
                    break;
                }
                case 71: {
                    this.read();
                    prepared = this.parseSet();
                    break;
                }
                case 2: {
                    if (this.token.isQuoted()) {
                        break;
                    }
                    switch (this.currentToken.charAt(0) & '\uffdf') {
                        case 65: {
                            if (this.readIf("ALTER")) {
                                prepared = this.parseAlter();
                                break Label_0967;
                            }
                            if (this.readIf("ANALYZE")) {
                                prepared = this.parseAnalyze();
                                break Label_0967;
                            }
                            break Label_0967;
                        }
                        case 66: {
                            if (this.readIf("BACKUP")) {
                                prepared = this.parseBackup();
                                break Label_0967;
                            }
                            if (this.readIf("BEGIN")) {
                                prepared = this.parseBegin();
                                break Label_0967;
                            }
                            break Label_0967;
                        }
                        case 67: {
                            if (this.readIf("COMMIT")) {
                                prepared = this.parseCommit();
                                break Label_0967;
                            }
                            if (this.readIf("CREATE")) {
                                prepared = this.parseCreate();
                                break Label_0967;
                            }
                            if (this.readIf("CALL")) {
                                prepared = this.parseCall();
                                break Label_0967;
                            }
                            if (this.readIf("CHECKPOINT")) {
                                prepared = this.parseCheckpoint();
                                break Label_0967;
                            }
                            if (this.readIf("COMMENT")) {
                                prepared = this.parseComment();
                                break Label_0967;
                            }
                            break Label_0967;
                        }
                        case 68: {
                            if (this.readIf("DELETE")) {
                                prepared = this.parseDelete(n);
                                break Label_0967;
                            }
                            if (this.readIf("DROP")) {
                                prepared = this.parseDrop();
                                break Label_0967;
                            }
                            if (this.readIf("DECLARE")) {
                                prepared = this.parseCreate();
                                break Label_0967;
                            }
                            if (this.database.getMode().getEnum() != Mode.ModeEnum.MSSQLServer && this.readIf("DEALLOCATE")) {
                                prepared = this.parseDeallocate();
                                break Label_0967;
                            }
                            break Label_0967;
                        }
                        case 69: {
                            if (this.readIf("EXPLAIN")) {
                                prepared = this.parseExplain();
                                break Label_0967;
                            }
                            if (this.database.getMode().getEnum() != Mode.ModeEnum.MSSQLServer) {
                                if (this.readIf("EXECUTE")) {
                                    prepared = this.parseExecutePostgre();
                                    break Label_0967;
                                }
                                break Label_0967;
                            }
                            else {
                                if (this.readIf("EXEC") || this.readIf("EXECUTE")) {
                                    prepared = this.parseExecuteSQLServer();
                                    break Label_0967;
                                }
                                break Label_0967;
                            }
                            break;
                        }
                        case 71: {
                            if (this.readIf("GRANT")) {
                                prepared = this.parseGrantRevoke(49);
                                break Label_0967;
                            }
                            break Label_0967;
                        }
                        case 72: {
                            if (this.readIf("HELP")) {
                                prepared = this.parseHelp();
                                break Label_0967;
                            }
                            break Label_0967;
                        }
                        case 73: {
                            if (this.readIf("INSERT")) {
                                prepared = this.parseInsert(n);
                                break Label_0967;
                            }
                            break Label_0967;
                        }
                        case 77: {
                            if (this.readIf("MERGE")) {
                                prepared = this.parseMerge(n);
                                break Label_0967;
                            }
                            break Label_0967;
                        }
                        case 80: {
                            if (this.readIf("PREPARE")) {
                                prepared = this.parsePrepare();
                                break Label_0967;
                            }
                            break Label_0967;
                        }
                        case 82: {
                            if (this.readIf("ROLLBACK")) {
                                prepared = this.parseRollback();
                                break Label_0967;
                            }
                            if (this.readIf("REVOKE")) {
                                prepared = this.parseGrantRevoke(50);
                                break Label_0967;
                            }
                            if (this.readIf("RUNSCRIPT")) {
                                prepared = this.parseRunScript();
                                break Label_0967;
                            }
                            if (this.readIf("RELEASE")) {
                                prepared = this.parseReleaseSavepoint();
                                break Label_0967;
                            }
                            if (this.database.getMode().replaceInto && this.readIf("REPLACE")) {
                                prepared = this.parseReplace(n);
                                break Label_0967;
                            }
                            break Label_0967;
                        }
                        case 83: {
                            if (this.readIf("SAVEPOINT")) {
                                prepared = this.parseSavepoint();
                                break Label_0967;
                            }
                            if (this.readIf("SCRIPT")) {
                                prepared = this.parseScript();
                                break Label_0967;
                            }
                            if (this.readIf("SHUTDOWN")) {
                                prepared = this.parseShutdown();
                                break Label_0967;
                            }
                            if (this.readIf("SHOW")) {
                                prepared = this.parseShow();
                                break Label_0967;
                            }
                            break Label_0967;
                        }
                        case 84: {
                            if (this.readIf("TRUNCATE")) {
                                prepared = this.parseTruncate();
                                break Label_0967;
                            }
                            break Label_0967;
                        }
                        case 85: {
                            if (this.readIf("UPDATE")) {
                                prepared = this.parseUpdate(n);
                                break Label_0967;
                            }
                            if (this.readIf("USE")) {
                                prepared = this.parseUse();
                                break Label_0967;
                            }
                            break Label_0967;
                        }
                    }
                    break;
                }
            }
        }
        if (prepared == null) {
            throw this.getSyntaxError();
        }
        final boolean if1 = this.readIf(111);
        if (if1) {
            do {
                final int index = (int)this.readLong() - 1;
                if (index < 0 || index >= this.parameters.size()) {
                    throw this.getSyntaxError();
                }
                final Parameter parameter = this.parameters.get(index);
                if (parameter == null) {
                    throw this.getSyntaxError();
                }
                this.read(116);
                parameter.setValue(this.readExpression().optimize(this.session).getValue(this.session));
            } while (this.readIf(109));
            this.read(112);
            final Iterator<Parameter> iterator = this.parameters.iterator();
            while (iterator.hasNext()) {
                iterator.next().checkSet();
            }
            prepared.setWithParamValues(true);
        }
        if (if1 || prepared.getSQL() == null) {
            this.setSQL(prepared, n);
        }
        return prepared;
    }
    
    private DbException getSyntaxError() {
        if (this.expectedList == null || this.expectedList.isEmpty()) {
            return DbException.getSyntaxError(this.sqlCommand, this.token.start());
        }
        return DbException.getSyntaxError(this.sqlCommand, this.token.start(), String.join(", ", this.expectedList));
    }
    
    private Prepared parseBackup() {
        final BackupCommand backupCommand = new BackupCommand(this.session);
        this.read(76);
        backupCommand.setFileName(this.readExpression());
        return backupCommand;
    }
    
    private Prepared parseAnalyze() {
        final Analyze analyze = new Analyze(this.session);
        if (this.readIf(75)) {
            analyze.setTable(this.readTableOrView());
        }
        if (this.readIf("SAMPLE_SIZE")) {
            analyze.setTop(this.readNonNegativeInt());
        }
        return analyze;
    }
    
    private TransactionCommand parseBegin() {
        if (!this.readIf("WORK")) {
            this.readIf("TRANSACTION");
        }
        return new TransactionCommand(this.session, 83);
    }
    
    private TransactionCommand parseCommit() {
        if (this.readIf("TRANSACTION")) {
            final TransactionCommand transactionCommand = new TransactionCommand(this.session, 78);
            transactionCommand.setTransactionName(this.readIdentifier());
            return transactionCommand;
        }
        final TransactionCommand transactionCommand2 = new TransactionCommand(this.session, 71);
        this.readIf("WORK");
        return transactionCommand2;
    }
    
    private TransactionCommand parseShutdown() {
        int n = 80;
        if (this.readIf("IMMEDIATELY")) {
            n = 81;
        }
        else if (this.readIf("COMPACT")) {
            n = 82;
        }
        else if (this.readIf("DEFRAG")) {
            n = 84;
        }
        else {
            this.readIf("SCRIPT");
        }
        return new TransactionCommand(this.session, n);
    }
    
    private TransactionCommand parseRollback() {
        if (this.readIf("TRANSACTION")) {
            final TransactionCommand transactionCommand = new TransactionCommand(this.session, 79);
            transactionCommand.setTransactionName(this.readIdentifier());
            return transactionCommand;
        }
        this.readIf("WORK");
        TransactionCommand transactionCommand2;
        if (this.readIf(76, "SAVEPOINT")) {
            transactionCommand2 = new TransactionCommand(this.session, 75);
            transactionCommand2.setSavepointName(this.readIdentifier());
        }
        else {
            transactionCommand2 = new TransactionCommand(this.session, 72);
        }
        return transactionCommand2;
    }
    
    private Prepared parsePrepare() {
        if (this.readIf("COMMIT")) {
            final TransactionCommand transactionCommand = new TransactionCommand(this.session, 77);
            transactionCommand.setTransactionName(this.readIdentifier());
            return transactionCommand;
        }
        return this.parsePrepareProcedure();
    }
    
    private Prepared parsePrepareProcedure() {
        if (this.database.getMode().getEnum() == Mode.ModeEnum.MSSQLServer) {
            throw this.getSyntaxError();
        }
        final String identifier = this.readIdentifier();
        if (this.readIf(105)) {
            final ArrayList<Object> smallArrayList = (ArrayList<Object>)Utils.newSmallArrayList();
            int i = 0;
            while (true) {
                smallArrayList.add(this.parseColumnForTable("C" + i, true));
                if (!this.readIfMore()) {
                    break;
                }
                ++i;
            }
        }
        this.read(7);
        final Prepared prepared = this.parsePrepared();
        final PrepareProcedure prepareProcedure = new PrepareProcedure(this.session);
        prepareProcedure.setProcedureName(identifier);
        prepareProcedure.setPrepared(prepared);
        return prepareProcedure;
    }
    
    private TransactionCommand parseSavepoint() {
        final TransactionCommand transactionCommand = new TransactionCommand(this.session, 74);
        transactionCommand.setSavepointName(this.readIdentifier());
        return transactionCommand;
    }
    
    private Prepared parseReleaseSavepoint() {
        final NoOperation noOperation = new NoOperation(this.session);
        this.readIf("SAVEPOINT");
        this.readIdentifier();
        return noOperation;
    }
    
    private Schema findSchema(final String s) {
        if (s == null) {
            return null;
        }
        Schema schema = this.database.findSchema(s);
        if (schema == null && this.equalsToken("SESSION", s)) {
            schema = this.database.getSchema(this.session.getCurrentSchemaName());
        }
        return schema;
    }
    
    private Schema getSchema(final String s) {
        if (s == null) {
            return null;
        }
        final Schema schema = this.findSchema(s);
        if (schema == null) {
            throw DbException.get(90079, s);
        }
        return schema;
    }
    
    private Schema getSchema() {
        return this.getSchema(this.schemaName);
    }
    
    private Schema getSchemaWithDefault() {
        if (this.schemaName == null) {
            this.schemaName = this.session.getCurrentSchemaName();
        }
        return this.getSchema(this.schemaName);
    }
    
    private Column readTableColumn(final TableFilter tableFilter) {
        String s = this.readIdentifier();
        if (this.readIf(110)) {
            s = this.readTableColumn(tableFilter, s);
        }
        return tableFilter.getTable().getColumn(s);
    }
    
    private String readTableColumn(final TableFilter tableFilter, String s) {
        String s2 = this.readIdentifier();
        if (this.readIf(110)) {
            String s3 = s;
            s = s2;
            s2 = this.readIdentifier();
            if (this.readIf(110)) {
                this.checkDatabaseName(s3);
                s3 = s;
                s = s2;
                s2 = this.readIdentifier();
            }
            if (!this.equalsToken(s3, tableFilter.getTable().getSchema().getName())) {
                throw DbException.get(90079, s3);
            }
        }
        if (!this.equalsToken(s, tableFilter.getTableAlias())) {
            throw DbException.get(42102, s);
        }
        return s2;
    }
    
    private Update parseUpdate(final int n) {
        final Update currentPrepared = new Update(this.session);
        this.currentPrepared = currentPrepared;
        Expression fetch = null;
        if (this.database.getMode().topInDML && this.readIf("TOP")) {
            this.read(105);
            fetch = this.readTerm().optimize(this.session);
            this.read(106);
        }
        final TableFilter simpleTableFilter = this.readSimpleTableFilter();
        currentPrepared.setTableFilter(simpleTableFilter);
        currentPrepared.setSetClauseList(this.readUpdateSetClause(simpleTableFilter));
        if (this.database.getMode().allowUsingFromClauseInUpdateStatement && this.readIf(35)) {
            currentPrepared.setFromTableFilter(this.readTablePrimary());
        }
        if (this.readIf(87)) {
            currentPrepared.setCondition(this.readExpression());
        }
        if (fetch == null) {
            this.readIfOrderBy();
            fetch = this.readFetchOrLimit();
        }
        currentPrepared.setFetch(fetch);
        this.setSQL(currentPrepared, n);
        return currentPrepared;
    }
    
    private SetClauseList readUpdateSetClause(final TableFilter tableFilter) {
        this.read(71);
        final SetClauseList list = new SetClauseList(tableFilter.getTable());
        do {
            if (this.readIf(105)) {
                final ArrayList<Column> smallArrayList = Utils.newSmallArrayList();
                do {
                    smallArrayList.add(this.readTableColumn(tableFilter));
                } while (this.readIfMore());
                this.read(95);
                list.addMultiple(smallArrayList, this.readExpression());
            }
            else {
                final Column tableColumn = this.readTableColumn(tableFilter);
                this.read(95);
                list.addSingle(tableColumn, this.readExpressionOrDefault());
            }
        } while (this.readIf(109));
        return list;
    }
    
    private TableFilter readSimpleTableFilter() {
        return new TableFilter(this.session, this.readTableOrView(), this.readFromAlias(null), this.rightsChecked, this.currentSelect, 0, null);
    }
    
    private Delete parseDelete(final int n) {
        final Delete currentPrepared = new Delete(this.session);
        Expression fetch = null;
        if (this.database.getMode().topInDML && this.readIf("TOP")) {
            fetch = this.readTerm().optimize(this.session);
        }
        this.currentPrepared = currentPrepared;
        if (!this.readIf(35) && this.database.getMode().getEnum() == Mode.ModeEnum.MySQL) {
            this.readIdentifierWithSchema();
            this.read(35);
        }
        currentPrepared.setTableFilter(this.readSimpleTableFilter());
        if (this.readIf(87)) {
            currentPrepared.setCondition(this.readExpression());
        }
        if (fetch == null) {
            fetch = this.readFetchOrLimit();
        }
        currentPrepared.setFetch(fetch);
        this.setSQL(currentPrepared, n);
        return currentPrepared;
    }
    
    private Expression readFetchOrLimit() {
        Expression expression = null;
        if (this.readIf(32)) {
            if (!this.readIf("FIRST")) {
                this.read("NEXT");
            }
            if (this.readIf(66) || this.readIf("ROWS")) {
                expression = ValueExpression.get(ValueInteger.get(1));
            }
            else {
                expression = this.readExpression().optimize(this.session);
                if (!this.readIf(66)) {
                    this.read("ROWS");
                }
            }
            this.read("ONLY");
        }
        else if (this.database.getMode().limit && this.readIf(50)) {
            expression = this.readTerm().optimize(this.session);
        }
        return expression;
    }
    
    private IndexColumn[] parseIndexColumnList() {
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        do {
            smallArrayList.add(new IndexColumn(this.readIdentifier(), this.parseSortType()));
        } while (this.readIfMore());
        return smallArrayList.toArray(new IndexColumn[0]);
    }
    
    private int parseSortType() {
        int n = (!this.readIf("ASC") && this.readIf("DESC")) ? 1 : 0;
        if (this.readIf("NULLS")) {
            if (this.readIf("FIRST")) {
                n |= 0x2;
            }
            else {
                this.read("LAST");
                n |= 0x4;
            }
        }
        return n;
    }
    
    private String[] parseColumnList() {
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        do {
            smallArrayList.add(this.readIdentifier());
        } while (this.readIfMore());
        return smallArrayList.toArray(new String[0]);
    }
    
    private Column[] parseColumnList(final Table table) {
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        final HashSet set = new HashSet();
        if (!this.readIf(106)) {
            do {
                final Column column = this.parseColumn(table);
                if (!set.add(column)) {
                    throw DbException.get(42121, column.getTraceSQL());
                }
                smallArrayList.add(column);
            } while (this.readIfMore());
        }
        return smallArrayList.toArray(new Column[0]);
    }
    
    private Column parseColumn(final Table table) {
        if (this.currentTokenType == 91) {
            this.read();
            return table.getRowIdColumn();
        }
        return table.getColumn(this.readIdentifier());
    }
    
    private boolean readIfMore() {
        if (this.readIf(109)) {
            return true;
        }
        this.read(106);
        return false;
    }
    
    private Prepared parseHelp() {
        final HashSet set = new HashSet();
        while (this.currentTokenType != 93) {
            set.add(StringUtils.toUpperEnglish(this.currentToken));
            this.read();
        }
        return new Help(this.session, set.toArray(new String[0]));
    }
    
    private Prepared parseShow() {
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        final StringBuilder sb = new StringBuilder("SELECT ");
        if (this.readIf("CLIENT_ENCODING")) {
            sb.append("'UNICODE' CLIENT_ENCODING");
        }
        else if (this.readIf("DEFAULT_TRANSACTION_ISOLATION")) {
            sb.append("'read committed' DEFAULT_TRANSACTION_ISOLATION");
        }
        else if (this.readIf("TRANSACTION")) {
            this.read("ISOLATION");
            this.read("LEVEL");
            sb.append("LOWER(ISOLATION_LEVEL) TRANSACTION_ISOLATION FROM INFORMATION_SCHEMA.SESSIONS WHERE SESSION_ID = SESSION_ID()");
        }
        else if (this.readIf("DATESTYLE")) {
            sb.append("'ISO' DATESTYLE");
        }
        else if (this.readIf("SEARCH_PATH")) {
            final String[] schemaSearchPath = this.session.getSchemaSearchPath();
            final StringBuilder sb2 = new StringBuilder();
            if (schemaSearchPath != null) {
                for (int i = 0; i < schemaSearchPath.length; ++i) {
                    if (i > 0) {
                        sb2.append(", ");
                    }
                    ParserUtil.quoteIdentifier(sb2, schemaSearchPath[i], 1);
                }
            }
            StringUtils.quoteStringSQL(sb, sb2.toString());
            sb.append(" SEARCH_PATH");
        }
        else if (this.readIf("SERVER_VERSION")) {
            sb.append("'8.2.23' SERVER_VERSION");
        }
        else if (this.readIf("SERVER_ENCODING")) {
            sb.append("'UTF8' SERVER_ENCODING");
        }
        else if (this.readIf("SSL")) {
            sb.append("'off' SSL");
        }
        else if (this.readIf("TABLES")) {
            String s = this.database.getMainSchema().getName();
            if (this.readIf(35)) {
                s = this.readIdentifier();
            }
            sb.append("TABLE_NAME, TABLE_SCHEMA FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_SCHEMA=? ORDER BY TABLE_NAME");
            smallArrayList.add(ValueVarchar.get(s));
        }
        else if (this.readIf("COLUMNS")) {
            this.read(35);
            final String identifierWithSchema = this.readIdentifierWithSchema();
            String s2 = this.getSchema().getName();
            smallArrayList.add(ValueVarchar.get(identifierWithSchema));
            if (this.readIf(35)) {
                s2 = this.readIdentifier();
            }
            sb.append("C.COLUMN_NAME FIELD, ");
            final boolean oldInformationSchema = this.session.isOldInformationSchema();
            sb.append(oldInformationSchema ? "C.COLUMN_TYPE" : "DATA_TYPE_SQL(?2, ?1, 'TABLE', C.DTD_IDENTIFIER)");
            sb.append(" TYPE, C.IS_NULLABLE \"NULL\", CASE (SELECT MAX(I.INDEX_TYPE_NAME) FROM INFORMATION_SCHEMA.INDEXES I ");
            if (!oldInformationSchema) {
                sb.append("JOIN INFORMATION_SCHEMA.INDEX_COLUMNS IC ");
            }
            sb.append("WHERE I.TABLE_SCHEMA=C.TABLE_SCHEMA AND I.TABLE_NAME=C.TABLE_NAME ");
            if (oldInformationSchema) {
                sb.append("AND I.COLUMN_NAME=C.COLUMN_NAME");
            }
            else {
                sb.append("AND IC.TABLE_SCHEMA=C.TABLE_SCHEMA AND IC.TABLE_NAME=C.TABLE_NAME AND IC.INDEX_SCHEMA=I.INDEX_SCHEMA AND IC.INDEX_NAME=I.INDEX_NAME AND IC.COLUMN_NAME=C.COLUMN_NAME");
            }
            sb.append(")WHEN 'PRIMARY KEY' THEN 'PRI' WHEN 'UNIQUE INDEX' THEN 'UNI' ELSE '' END `KEY`, COALESCE(COLUMN_DEFAULT, 'NULL') `DEFAULT` FROM INFORMATION_SCHEMA.COLUMNS C WHERE C.TABLE_NAME=?1 AND C.TABLE_SCHEMA=?2 ORDER BY C.ORDINAL_POSITION");
            smallArrayList.add(ValueVarchar.get(s2));
        }
        else if (this.readIf("DATABASES") || this.readIf("SCHEMAS")) {
            sb.append("SCHEMA_NAME FROM INFORMATION_SCHEMA.SCHEMATA");
        }
        else if (this.database.getMode().getEnum() == Mode.ModeEnum.PostgreSQL && this.readIf(3)) {
            sb.append("NAME, SETTING FROM PG_CATALOG.PG_SETTINGS");
        }
        final boolean allowLiterals = this.session.getAllowLiterals();
        try {
            this.session.setAllowLiterals(true);
            return prepare(this.session, sb.toString(), (ArrayList<Value>)smallArrayList);
        }
        finally {
            this.session.setAllowLiterals(allowLiterals);
        }
    }
    
    private static Prepared prepare(final SessionLocal sessionLocal, final String s, final ArrayList<Value> list) {
        final Prepared prepare = sessionLocal.prepare(s);
        final ArrayList<Parameter> parameters = prepare.getParameters();
        if (parameters != null) {
            for (int i = 0; i < parameters.size(); ++i) {
                ((Parameter)parameters.get(i)).setValue(list.get(i));
            }
        }
        return prepare;
    }
    
    private boolean isDerivedTable() {
        int tokenIndex = this.tokenIndex;
        int n = 0;
        while (this.tokens.get(tokenIndex).tokenType() == 105) {
            ++n;
            ++tokenIndex;
        }
        boolean directQuery = this.isDirectQuery(tokenIndex);
        Label_0181: {
            if (directQuery && n > 0) {
                int index = this.scanToCloseParen(tokenIndex + 1);
                if (index < 0) {
                    directQuery = false;
                }
                else {
                    while (true) {
                        switch (this.tokens.get(index).tokenType()) {
                            case 93:
                            case 115: {
                                directQuery = false;
                                break Label_0181;
                            }
                            case 105: {
                                index = this.scanToCloseParen(index + 1);
                                if (index < 0) {
                                    directQuery = false;
                                    break Label_0181;
                                }
                                continue;
                            }
                            case 106: {
                                if (--n == 0) {
                                    break Label_0181;
                                }
                                ++index;
                                continue;
                            }
                            case 46: {
                                directQuery = false;
                                break Label_0181;
                            }
                            default: {
                                ++index;
                                continue;
                            }
                        }
                    }
                }
            }
        }
        return directQuery;
    }
    
    private boolean isQuery() {
        int n = this.tokenIndex;
        int n2 = 0;
        while (this.tokens.get(n).tokenType() == 105) {
            ++n2;
            ++n;
        }
        boolean directQuery = this.isDirectQuery(n);
        Label_0192: {
            if (directQuery && n2 > 0) {
                ++n;
                do {
                    n = this.scanToCloseParen(n);
                    if (n < 0) {
                        directQuery = false;
                        break;
                    }
                    switch (this.tokens.get(n).tokenType()) {
                        default: {
                            directQuery = false;
                            break Label_0192;
                        }
                        case 29:
                        case 32:
                        case 43:
                        case 50:
                        case 53:
                        case 59:
                        case 62:
                        case 79:
                        case 93:
                        case 106:
                        case 115: {
                            continue;
                        }
                    }
                } while (--n2 > 0);
            }
        }
        return directQuery;
    }
    
    private int scanToCloseParen(int index) {
        int n = 0;
        while (true) {
            switch (this.tokens.get(index).tokenType()) {
                case 93:
                case 115: {
                    return -1;
                }
                case 105: {
                    ++n;
                    break;
                }
                case 106: {
                    if (--n < 0) {
                        return index + 1;
                    }
                    break;
                }
            }
            ++index;
        }
    }
    
    private boolean isQueryQuick() {
        int tokenIndex;
        for (tokenIndex = this.tokenIndex; this.tokens.get(tokenIndex).tokenType() == 105; ++tokenIndex) {}
        return this.isDirectQuery(tokenIndex);
    }
    
    private boolean isDirectQuery(final int index) {
        boolean b = false;
        switch (this.tokens.get(index).tokenType()) {
            case 69:
            case 85:
            case 89: {
                b = true;
                break;
            }
            case 75: {
                b = (this.tokens.get(index + 1).tokenType() != 105);
                break;
            }
            default: {
                b = false;
                break;
            }
        }
        return b;
    }
    
    private Prepared parseMerge(final int n) {
        this.read("INTO");
        final TableFilter simpleTableFilter = this.readSimpleTableFilter();
        if (this.readIf(83)) {
            return this.parseMergeUsing(simpleTableFilter, n);
        }
        return this.parseMergeInto(simpleTableFilter, n);
    }
    
    private Prepared parseMergeInto(final TableFilter tableFilter, final int n) {
        final Merge currentPrepared = new Merge(this.session, false);
        ((Merge)(this.currentPrepared = currentPrepared)).setTable(tableFilter.getTable());
        final Table table = currentPrepared.getTable();
        if (this.readIf(105)) {
            if (this.isQueryQuick()) {
                currentPrepared.setQuery(this.parseQuery());
                this.read(106);
                return currentPrepared;
            }
            currentPrepared.setColumns(this.parseColumnList(table));
        }
        if (this.readIf(47, 105)) {
            currentPrepared.setKeys(this.parseColumnList(table));
        }
        if (this.readIf(85)) {
            this.parseValuesForCommand(currentPrepared);
        }
        else {
            currentPrepared.setQuery(this.parseQuery());
        }
        this.setSQL(currentPrepared, n);
        return currentPrepared;
    }
    
    private MergeUsing parseMergeUsing(final TableFilter tableFilter, final int n) {
        final MergeUsing currentPrepared = new MergeUsing(this.session, tableFilter);
        ((MergeUsing)(this.currentPrepared = currentPrepared)).setSourceTableFilter(this.readTableReference());
        this.read(60);
        currentPrepared.setOnCondition(this.readExpression());
        this.read(86);
        do {
            if (this.readIf("MATCHED")) {
                this.parseWhenMatched(currentPrepared);
            }
            else {
                this.parseWhenNotMatched(currentPrepared);
            }
        } while (this.readIf(86));
        this.setSQL(currentPrepared, n);
        return currentPrepared;
    }
    
    private void parseWhenMatched(final MergeUsing mergeUsing) {
        Expression expression = this.readIf(4) ? this.readExpression() : null;
        this.read("THEN");
        MergeUsing.When when;
        if (this.readIf("UPDATE")) {
            final MergeUsing.WhenMatchedThenUpdate whenMatchedThenUpdate = mergeUsing.new WhenMatchedThenUpdate();
            whenMatchedThenUpdate.setSetClauseList(this.readUpdateSetClause(mergeUsing.getTargetTableFilter()));
            when = whenMatchedThenUpdate;
        }
        else {
            this.read("DELETE");
            when = mergeUsing.new WhenMatchedThenDelete();
        }
        if (expression == null && this.database.getMode().mergeWhere && this.readIf(87)) {
            expression = this.readExpression();
        }
        when.setAndCondition(expression);
        mergeUsing.addWhen(when);
    }
    
    private void parseWhenNotMatched(final MergeUsing mergeUsing) {
        this.read(57);
        this.read("MATCHED");
        final Expression andCondition = this.readIf(4) ? this.readExpression() : null;
        this.read("THEN");
        this.read("INSERT");
        final Column[] array = (Column[])(this.readIf(105) ? this.parseColumnList(mergeUsing.getTargetTableFilter().getTable()) : null);
        final Boolean ifOverriding = this.readIfOverriding();
        this.read(85);
        this.read(105);
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        if (!this.readIf(106)) {
            do {
                smallArrayList.add(this.readExpressionOrDefault());
            } while (this.readIfMore());
        }
        final MergeUsing.WhenNotMatched whenNotMatched = mergeUsing.new WhenNotMatched(array, ifOverriding, smallArrayList.toArray(new Expression[0]));
        whenNotMatched.setAndCondition(andCondition);
        mergeUsing.addWhen(whenNotMatched);
    }
    
    private Insert parseInsert(final int n) {
        final Insert currentPrepared = new Insert(this.session);
        this.currentPrepared = currentPrepared;
        final Mode mode = this.database.getMode();
        if (mode.onDuplicateKeyUpdate && this.readIf("IGNORE")) {
            currentPrepared.setIgnore(true);
        }
        this.read("INTO");
        final Table tableOrView = this.readTableOrView();
        currentPrepared.setTable(tableOrView);
        Column[] columnList = null;
        if (this.readIf(105)) {
            if (this.isQueryQuick()) {
                currentPrepared.setQuery(this.parseQuery());
                this.read(106);
                return currentPrepared;
            }
            columnList = this.parseColumnList(tableOrView);
            currentPrepared.setColumns(columnList);
        }
        final Boolean ifOverriding = this.readIfOverriding();
        currentPrepared.setOverridingSystem(ifOverriding);
        boolean b = false;
        if (this.readIf("DIRECT")) {
            b = true;
            currentPrepared.setInsertFromSelect(true);
        }
        if (this.readIf("SORTED")) {
            b = true;
        }
        Label_0239: {
            if (!b) {
                if (ifOverriding == null && this.readIf(25, 85)) {
                    currentPrepared.addRow(new Expression[0]);
                    break Label_0239;
                }
                if (this.readIf(85)) {
                    this.parseValuesForCommand(currentPrepared);
                    break Label_0239;
                }
                if (this.readIf(71)) {
                    this.parseInsertSet(currentPrepared, tableOrView, columnList);
                    break Label_0239;
                }
            }
            currentPrepared.setQuery(this.parseQuery());
        }
        if (mode.onDuplicateKeyUpdate || mode.insertOnConflict || mode.isolationLevelInSelectOrInsertStatement) {
            this.parseInsertCompatibility(currentPrepared, tableOrView, mode);
        }
        this.setSQL(currentPrepared, n);
        return currentPrepared;
    }
    
    private Boolean readIfOverriding() {
        Boolean b = null;
        if (this.readIf("OVERRIDING", 82, 84)) {
            b = Boolean.FALSE;
        }
        else if (this.readIf("OVERRIDING", "SYSTEM", 84)) {
            b = Boolean.TRUE;
        }
        return b;
    }
    
    private void parseInsertSet(final Insert insert, final Table table, final Column[] array) {
        if (array != null) {
            throw this.getSyntaxError();
        }
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        final ArrayList<Object> smallArrayList2 = Utils.newSmallArrayList();
        do {
            smallArrayList.add(this.parseColumn(table));
            this.read(95);
            smallArrayList2.add(this.readExpressionOrDefault());
        } while (this.readIf(109));
        insert.setColumns(smallArrayList.toArray(new Column[0]));
        insert.addRow(smallArrayList2.toArray(new Expression[0]));
    }
    
    private void parseInsertCompatibility(final Insert insert, final Table table, final Mode mode) {
        if (mode.onDuplicateKeyUpdate && this.readIf(60, "DUPLICATE", 47, "UPDATE")) {
            do {
                String s = this.readIdentifier();
                if (this.readIf(110)) {
                    final String anObject = s;
                    String identifier = this.readIdentifier();
                    if (this.readIf(110)) {
                        if (!table.getSchema().getName().equals(anObject)) {
                            throw DbException.get(90080);
                        }
                        s = this.readIdentifier();
                    }
                    else {
                        s = identifier;
                        identifier = anObject;
                    }
                    if (!table.getName().equals(identifier)) {
                        throw DbException.get(42102, identifier);
                    }
                }
                final Column column = table.getColumn(s);
                this.read(95);
                insert.addAssignmentForDuplicate(column, this.readExpressionOrDefault());
            } while (this.readIf(109));
        }
        if (mode.insertOnConflict && this.readIf(60, "CONFLICT", "DO", "NOTHING")) {
            insert.setIgnore(true);
        }
        if (mode.isolationLevelInSelectOrInsertStatement) {
            this.parseIsolationClause();
        }
    }
    
    private Merge parseReplace(final int n) {
        final Merge currentPrepared = new Merge(this.session, true);
        this.currentPrepared = currentPrepared;
        this.read("INTO");
        final Table tableOrView = this.readTableOrView();
        currentPrepared.setTable(tableOrView);
        if (this.readIf(105)) {
            if (this.isQueryQuick()) {
                currentPrepared.setQuery(this.parseQuery());
                this.read(106);
                return currentPrepared;
            }
            currentPrepared.setColumns(this.parseColumnList(tableOrView));
        }
        if (this.readIf(85)) {
            this.parseValuesForCommand(currentPrepared);
        }
        else {
            currentPrepared.setQuery(this.parseQuery());
        }
        this.setSQL(currentPrepared, n);
        return currentPrepared;
    }
    
    private void parseValuesForCommand(final CommandWithValues commandWithValues) {
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        do {
            smallArrayList.clear();
            if (this.readIf(66, 105) || this.readIf(105)) {
                if (!this.readIf(106)) {
                    do {
                        smallArrayList.add(this.readExpressionOrDefault());
                    } while (this.readIfMore());
                }
            }
            else {
                smallArrayList.add(this.readExpressionOrDefault());
            }
            commandWithValues.addRow(smallArrayList.toArray(new Expression[0]));
        } while (this.readIf(109));
    }
    
    private TableFilter readTablePrimary() {
        String s = null;
        if (!this.readIf(105)) {
            Table table = null;
            Label_0472: {
                if (this.readIf(85)) {
                    final BitSet initParametersScope = this.initParametersScope();
                    final TableValueConstructor values = this.parseValues();
                    s = this.session.getNextSystemIdentifier(this.sqlCommand);
                    table = values.toTable(s, null, this.getUsedParameters(initParametersScope), this.createView != null, this.currentSelect);
                }
                else if (this.readIf(75, 105)) {
                    table = new FunctionTable(this.database.getMainSchema(), this.session, this.readTableFunction(1));
                }
                else {
                    final boolean quoted = this.token.isQuoted();
                    String s2 = this.readIdentifier();
                    final int tokenIndex = this.tokenIndex;
                    this.schemaName = null;
                    if (this.readIf(110)) {
                        s2 = this.readIdentifierWithSchema2(s2);
                    }
                    else if (!quoted && this.readIf(75, 105)) {
                        table = this.readDataChangeDeltaTable(this.upperName(s2), tokenIndex);
                        break Label_0472;
                    }
                    Schema schema;
                    if (this.schemaName == null) {
                        schema = null;
                    }
                    else {
                        schema = this.findSchema(this.schemaName);
                        if (schema == null) {
                            if (this.isDualTable(s2)) {
                                table = new DualTable(this.database);
                                break Label_0472;
                            }
                            throw DbException.get(90079, this.schemaName);
                        }
                    }
                    int if1 = this.readIf(105) ? 1 : 0;
                    if (if1 != 0 && this.readIf("INDEX")) {
                        this.readIdentifierWithSchema(null);
                        this.read(106);
                        if1 = 0;
                    }
                    if (if1 != 0) {
                        final Schema mainSchema = this.database.getMainSchema();
                        if (this.equalsToken(s2, "SYSTEM_RANGE") || this.equalsToken(s2, "GENERATE_SERIES")) {
                            final Expression expression = this.readExpression();
                            this.read(109);
                            final Expression expression2 = this.readExpression();
                            if (this.readIf(109)) {
                                final Expression expression3 = this.readExpression();
                                this.read(106);
                                table = new RangeTable(mainSchema, expression, expression2, expression3);
                            }
                            else {
                                this.read(106);
                                table = new RangeTable(mainSchema, expression, expression2);
                            }
                        }
                        else {
                            table = new FunctionTable(mainSchema, this.session, this.readTableFunction(s2, schema));
                        }
                    }
                    else {
                        table = this.readTableOrView(s2);
                    }
                }
            }
            ArrayList<String> derivedColumnNames = null;
            IndexHints indexHints = null;
            if (this.readIfUseIndex()) {
                indexHints = this.parseIndexHints(table);
            }
            else {
                s = this.readFromAlias(s);
                if (s != null) {
                    derivedColumnNames = this.readDerivedColumnNames();
                    if (this.readIfUseIndex()) {
                        indexHints = this.parseIndexHints(table);
                    }
                }
            }
            return this.buildTableFilter(table, s, derivedColumnNames, indexHints);
        }
        if (this.isDerivedTable()) {
            return this.readDerivedTableWithCorrelation();
        }
        final TableFilter tableReference = this.readTableReference();
        this.read(106);
        return this.readCorrelation(tableReference);
    }
    
    private TableFilter readCorrelation(final TableFilter tableFilter) {
        final String fromAlias = this.readFromAlias(null);
        if (fromAlias != null) {
            tableFilter.setAlias(fromAlias);
            final ArrayList<String> derivedColumnNames = this.readDerivedColumnNames();
            if (derivedColumnNames != null) {
                tableFilter.setDerivedColumns(derivedColumnNames);
            }
        }
        return tableFilter;
    }
    
    private TableFilter readDerivedTableWithCorrelation() {
        final BitSet initParametersScope = this.initParametersScope();
        final Query queryExpression = this.parseQueryExpression();
        final ArrayList<Parameter> usedParameters = this.getUsedParameters(initParametersScope);
        this.read(106);
        ArrayList<String> derivedColumnNames = null;
        IndexHints indexHints = null;
        String s;
        Table table;
        if (this.readIfUseIndex()) {
            s = this.session.getNextSystemIdentifier(this.sqlCommand);
            table = queryExpression.toTable(s, null, usedParameters, this.createView != null, this.currentSelect);
            indexHints = this.parseIndexHints(table);
        }
        else {
            s = this.readFromAlias(null);
            if (s != null) {
                derivedColumnNames = this.readDerivedColumnNames();
                Column[] array = null;
                if (derivedColumnNames != null) {
                    queryExpression.init();
                    array = QueryExpressionTable.createQueryColumnTemplateList(derivedColumnNames.toArray(new String[0]), queryExpression, new String[1]).toArray(new Column[0]);
                }
                table = queryExpression.toTable(s, array, usedParameters, this.createView != null, this.currentSelect);
                if (this.readIfUseIndex()) {
                    indexHints = this.parseIndexHints(table);
                }
            }
            else {
                s = this.session.getNextSystemIdentifier(this.sqlCommand);
                table = queryExpression.toTable(s, null, usedParameters, this.createView != null, this.currentSelect);
            }
        }
        return this.buildTableFilter(table, s, derivedColumnNames, indexHints);
    }
    
    private TableFilter buildTableFilter(final Table table, String name, final ArrayList<String> derivedColumns, final IndexHints indexHints) {
        if (this.database.getMode().discardWithTableHints) {
            this.discardWithTableHints();
        }
        if (name == null && table.isView() && table.isTableExpression()) {
            name = table.getName();
        }
        final TableFilter tableFilter = new TableFilter(this.session, table, name, this.rightsChecked, this.currentSelect, this.orderInFrom++, indexHints);
        if (derivedColumns != null) {
            tableFilter.setDerivedColumns(derivedColumns);
        }
        return tableFilter;
    }
    
    private Table readDataChangeDeltaTable(final String s, final int tokenIndex) {
        final int tokenIndex2 = this.tokenIndex;
        DataChangeDeltaTable.ResultOption resultOption = DataChangeDeltaTable.ResultOption.FINAL;
        DataChangeStatement dataChangeStatement = null;
        switch (s) {
            case "OLD": {
                resultOption = DataChangeDeltaTable.ResultOption.OLD;
                if (this.readIf("UPDATE")) {
                    dataChangeStatement = this.parseUpdate(tokenIndex2);
                    break;
                }
                if (this.readIf("DELETE")) {
                    dataChangeStatement = this.parseDelete(tokenIndex2);
                    break;
                }
                if (this.readIf("MERGE")) {
                    dataChangeStatement = (DataChangeStatement)this.parseMerge(tokenIndex2);
                    break;
                }
                if (this.database.getMode().replaceInto && this.readIf("REPLACE")) {
                    dataChangeStatement = this.parseReplace(tokenIndex2);
                    break;
                }
                throw this.getSyntaxError();
            }
            case "NEW": {
                resultOption = DataChangeDeltaTable.ResultOption.NEW;
            }
            case "FINAL": {
                if (this.readIf("INSERT")) {
                    dataChangeStatement = this.parseInsert(tokenIndex2);
                    break;
                }
                if (this.readIf("UPDATE")) {
                    dataChangeStatement = this.parseUpdate(tokenIndex2);
                    break;
                }
                if (this.readIf("MERGE")) {
                    dataChangeStatement = (DataChangeStatement)this.parseMerge(tokenIndex2);
                    break;
                }
                if (this.database.getMode().replaceInto && this.readIf("REPLACE")) {
                    dataChangeStatement = this.parseReplace(tokenIndex2);
                    break;
                }
                throw this.getSyntaxError();
            }
            default: {
                this.setTokenIndex(tokenIndex);
                this.addExpected("OLD TABLE");
                this.addExpected("NEW TABLE");
                this.addExpected("FINAL TABLE");
                throw this.getSyntaxError();
            }
        }
        this.read(106);
        if (this.currentSelect != null) {
            this.currentSelect.setNeverLazy(true);
        }
        return new DataChangeDeltaTable(this.getSchemaWithDefault(), this.session, dataChangeStatement, resultOption);
    }
    
    private TableFunction readTableFunction(final String s, final Schema schema) {
        if (schema == null) {
            final String upperName = this.upperName(s);
            switch (upperName) {
                case "UNNEST": {
                    return this.readUnnestFunction();
                }
                case "TABLE_DISTINCT": {
                    return this.readTableFunction(2);
                }
                case "CSVREAD": {
                    this.recompileAlways = true;
                    return this.readParameters(new CSVReadFunction());
                }
                case "LINK_SCHEMA": {
                    this.recompileAlways = true;
                    return this.readParameters(new LinkSchemaFunction());
                }
            }
        }
        final FunctionAlias functionAliasWithinPath = this.getFunctionAliasWithinPath(s, schema);
        if (!functionAliasWithinPath.isDeterministic()) {
            this.recompileAlways = true;
        }
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        if (!this.readIf(106)) {
            do {
                smallArrayList.add(this.readExpression());
            } while (this.readIfMore());
        }
        return new JavaTableFunction(functionAliasWithinPath, smallArrayList.toArray(new Expression[0]));
    }
    
    private boolean readIfUseIndex() {
        final int tokenIndex = this.tokenIndex;
        if (!this.readIf("USE")) {
            return false;
        }
        if (!this.readIf("INDEX")) {
            this.setTokenIndex(tokenIndex);
            return false;
        }
        return true;
    }
    
    private IndexHints parseIndexHints(final Table table) {
        this.read(105);
        final LinkedHashSet set = new LinkedHashSet();
        if (!this.readIf(106)) {
            do {
                set.add(table.getIndex(this.readIdentifierWithSchema()).getName());
            } while (this.readIfMore());
        }
        return IndexHints.createUseIndexHints(set);
    }
    
    private String readFromAlias(String identifier) {
        if (this.readIf(7) || this.isIdentifier()) {
            identifier = this.readIdentifier();
        }
        return identifier;
    }
    
    private ArrayList<String> readDerivedColumnNames() {
        if (this.readIf(105)) {
            final ArrayList list = new ArrayList();
            do {
                list.add(this.readIdentifier());
            } while (this.readIfMore());
            return list;
        }
        return null;
    }
    
    private void discardWithTableHints() {
        if (this.readIf(89, 105)) {
            do {
                this.discardTableHint();
            } while (this.readIfMore());
        }
    }
    
    private void discardTableHint() {
        if (this.readIf("INDEX")) {
            if (this.readIf(105)) {
                do {
                    this.readExpression();
                } while (this.readIfMore());
            }
            else {
                this.read(95);
                this.readExpression();
            }
        }
        else {
            this.readExpression();
        }
    }
    
    private Prepared parseTruncate() {
        this.read(75);
        final Table tableOrView = this.readTableOrView();
        boolean truncateTableRestartIdentity = this.database.getMode().truncateTableRestartIdentity;
        if (this.readIf("CONTINUE", "IDENTITY")) {
            truncateTableRestartIdentity = false;
        }
        else if (this.readIf("RESTART", "IDENTITY")) {
            truncateTableRestartIdentity = true;
        }
        final TruncateTable truncateTable = new TruncateTable(this.session);
        truncateTable.setTable(tableOrView);
        truncateTable.setRestart(truncateTableRestartIdentity);
        return truncateTable;
    }
    
    private boolean readIfExists(boolean b) {
        if (this.readIf(40, 30)) {
            b = true;
        }
        return b;
    }
    
    private Prepared parseComment() {
        this.read(60);
        boolean b = false;
        int objectType;
        if (this.readIf(75) || this.readIf("VIEW")) {
            objectType = 0;
        }
        else if (this.readIf("COLUMN")) {
            b = true;
            objectType = 0;
        }
        else if (this.readIf("CONSTANT")) {
            objectType = 11;
        }
        else if (this.readIf(14)) {
            objectType = 5;
        }
        else if (this.readIf("ALIAS")) {
            objectType = 9;
        }
        else if (this.readIf("INDEX")) {
            objectType = 1;
        }
        else if (this.readIf("ROLE")) {
            objectType = 7;
        }
        else if (this.readIf("SCHEMA")) {
            objectType = 10;
        }
        else if (this.readIf("SEQUENCE")) {
            objectType = 3;
        }
        else if (this.readIf("TRIGGER")) {
            objectType = 4;
        }
        else if (this.readIf(82)) {
            objectType = 2;
        }
        else {
            if (!this.readIf("DOMAIN")) {
                throw this.getSyntaxError();
            }
            objectType = 12;
        }
        final SetComment setComment = new SetComment(this.session);
        String objectName;
        if (b) {
            objectName = this.readIdentifier();
            String s = null;
            this.read(110);
            final boolean allowEmptySchemaValuesAsDefaultSchema = this.database.getMode().allowEmptySchemaValuesAsDefaultSchema;
            String identifier = (allowEmptySchemaValuesAsDefaultSchema && this.currentTokenType == 110) ? null : this.readIdentifier();
            if (this.readIf(110)) {
                s = objectName;
                objectName = identifier;
                identifier = ((allowEmptySchemaValuesAsDefaultSchema && this.currentTokenType == 110) ? null : this.readIdentifier());
                if (this.readIf(110)) {
                    this.checkDatabaseName(s);
                    s = objectName;
                    objectName = identifier;
                    identifier = this.readIdentifier();
                }
            }
            if (identifier == null || objectName == null) {
                throw DbException.getSyntaxError(this.sqlCommand, this.token.start(), "table.column");
            }
            this.schemaName = ((s != null) ? s : this.session.getCurrentSchemaName());
            setComment.setColumn(true);
            setComment.setColumnName(identifier);
        }
        else {
            objectName = this.readIdentifierWithSchema();
        }
        setComment.setSchemaName(this.schemaName);
        setComment.setObjectName(objectName);
        setComment.setObjectType(objectType);
        this.read(45);
        setComment.setCommentExpression(this.readExpression());
        return setComment;
    }
    
    private Prepared parseDrop() {
        if (this.readIf(75)) {
            final boolean ifExists = this.readIfExists(false);
            final DropTable dropTable = new DropTable(this.session);
            do {
                dropTable.addTable(this.getSchema(), this.readIdentifierWithSchema());
            } while (this.readIf(109));
            dropTable.setIfExists(this.readIfExists(ifExists));
            if (this.readIf("CASCADE")) {
                dropTable.setDropAction(ConstraintActionType.CASCADE);
                this.readIf("CONSTRAINTS");
            }
            else if (this.readIf("RESTRICT")) {
                dropTable.setDropAction(ConstraintActionType.RESTRICT);
            }
            else if (this.readIf("IGNORE")) {
                dropTable.setDropAction(ConstraintActionType.SET_DEFAULT);
            }
            return dropTable;
        }
        if (this.readIf("INDEX")) {
            final boolean ifExists2 = this.readIfExists(false);
            final String identifierWithSchema = this.readIdentifierWithSchema();
            final DropIndex dropIndex = new DropIndex(this.session, this.getSchema());
            dropIndex.setIndexName(identifierWithSchema);
            dropIndex.setIfExists(this.readIfExists(ifExists2));
            if (this.readIf(60)) {
                this.readIdentifierWithSchema();
            }
            return dropIndex;
        }
        if (this.readIf(82)) {
            final boolean ifExists3 = this.readIfExists(false);
            final DropUser dropUser = new DropUser(this.session);
            dropUser.setUserName(this.readIdentifier());
            final boolean ifExists4 = this.readIfExists(ifExists3);
            this.readIf("CASCADE");
            dropUser.setIfExists(ifExists4);
            return dropUser;
        }
        if (this.readIf("SEQUENCE")) {
            final boolean ifExists5 = this.readIfExists(false);
            final String identifierWithSchema2 = this.readIdentifierWithSchema();
            final DropSequence dropSequence = new DropSequence(this.session, this.getSchema());
            dropSequence.setSequenceName(identifierWithSchema2);
            dropSequence.setIfExists(this.readIfExists(ifExists5));
            return dropSequence;
        }
        if (this.readIf("CONSTANT")) {
            final boolean ifExists6 = this.readIfExists(false);
            final String identifierWithSchema3 = this.readIdentifierWithSchema();
            final DropConstant dropConstant = new DropConstant(this.session, this.getSchema());
            dropConstant.setConstantName(identifierWithSchema3);
            dropConstant.setIfExists(this.readIfExists(ifExists6));
            return dropConstant;
        }
        if (this.readIf("TRIGGER")) {
            final boolean ifExists7 = this.readIfExists(false);
            final String identifierWithSchema4 = this.readIdentifierWithSchema();
            final DropTrigger dropTrigger = new DropTrigger(this.session, this.getSchema());
            dropTrigger.setTriggerName(identifierWithSchema4);
            dropTrigger.setIfExists(this.readIfExists(ifExists7));
            return dropTrigger;
        }
        if (this.readIf("VIEW")) {
            final boolean ifExists8 = this.readIfExists(false);
            final String identifierWithSchema5 = this.readIdentifierWithSchema();
            final DropView dropView = new DropView(this.session, this.getSchema());
            dropView.setViewName(identifierWithSchema5);
            dropView.setIfExists(this.readIfExists(ifExists8));
            final ConstraintActionType cascadeOrRestrict = this.parseCascadeOrRestrict();
            if (cascadeOrRestrict != null) {
                dropView.setDropAction(cascadeOrRestrict);
            }
            return dropView;
        }
        if (this.readIf("ROLE")) {
            final boolean ifExists9 = this.readIfExists(false);
            final DropRole dropRole = new DropRole(this.session);
            dropRole.setRoleName(this.readIdentifier());
            dropRole.setIfExists(this.readIfExists(ifExists9));
            return dropRole;
        }
        if (this.readIf("ALIAS")) {
            final boolean ifExists10 = this.readIfExists(false);
            final String identifierWithSchema6 = this.readIdentifierWithSchema();
            final DropFunctionAlias dropFunctionAlias = new DropFunctionAlias(this.session, this.getSchema());
            dropFunctionAlias.setAliasName(identifierWithSchema6);
            dropFunctionAlias.setIfExists(this.readIfExists(ifExists10));
            return dropFunctionAlias;
        }
        if (this.readIf("SCHEMA")) {
            final boolean ifExists11 = this.readIfExists(false);
            final DropSchema dropSchema = new DropSchema(this.session);
            dropSchema.setSchemaName(this.readIdentifier());
            dropSchema.setIfExists(this.readIfExists(ifExists11));
            final ConstraintActionType cascadeOrRestrict2 = this.parseCascadeOrRestrict();
            if (cascadeOrRestrict2 != null) {
                dropSchema.setDropAction(cascadeOrRestrict2);
            }
            return dropSchema;
        }
        if (this.readIf(3, "OBJECTS")) {
            final DropDatabase dropDatabase = new DropDatabase(this.session);
            dropDatabase.setDropAllObjects(true);
            if (this.readIf("DELETE", "FILES")) {
                dropDatabase.setDeleteFiles(true);
            }
            return dropDatabase;
        }
        if (this.readIf("DOMAIN") || this.readIf("TYPE") || this.readIf("DATATYPE")) {
            return this.parseDropDomain();
        }
        if (this.readIf("AGGREGATE")) {
            return this.parseDropAggregate();
        }
        if (this.readIf("SYNONYM")) {
            final boolean ifExists12 = this.readIfExists(false);
            final String identifierWithSchema7 = this.readIdentifierWithSchema();
            final DropSynonym dropSynonym = new DropSynonym(this.session, this.getSchema());
            dropSynonym.setSynonymName(identifierWithSchema7);
            dropSynonym.setIfExists(this.readIfExists(ifExists12));
            return dropSynonym;
        }
        throw this.getSyntaxError();
    }
    
    private DropDomain parseDropDomain() {
        final boolean ifExists = this.readIfExists(false);
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final DropDomain dropDomain = new DropDomain(this.session, this.getSchema());
        dropDomain.setDomainName(identifierWithSchema);
        dropDomain.setIfDomainExists(this.readIfExists(ifExists));
        final ConstraintActionType cascadeOrRestrict = this.parseCascadeOrRestrict();
        if (cascadeOrRestrict != null) {
            dropDomain.setDropAction(cascadeOrRestrict);
        }
        return dropDomain;
    }
    
    private DropAggregate parseDropAggregate() {
        final boolean ifExists = this.readIfExists(false);
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final DropAggregate dropAggregate = new DropAggregate(this.session, this.getSchema());
        dropAggregate.setName(identifierWithSchema);
        dropAggregate.setIfExists(this.readIfExists(ifExists));
        return dropAggregate;
    }
    
    private TableFilter readTableReference() {
        TableFilter tablePrimary;
        TableFilter tableFilter = tablePrimary = this.readTablePrimary();
        while (true) {
            TableFilter tableFilter2 = null;
            switch (this.currentTokenType) {
                case 65: {
                    this.read();
                    this.readIf("OUTER");
                    this.read(46);
                    tableFilter2 = this.readTableReference();
                    this.addJoin(tableFilter2, tableFilter, true, this.readJoinSpecification(tableFilter, tableFilter2, true));
                    tableFilter = tableFilter2;
                    break;
                }
                case 48: {
                    this.read();
                    this.readIf("OUTER");
                    this.read(46);
                    tableFilter2 = this.readTableReference();
                    this.addJoin(tableFilter, tableFilter2, true, this.readJoinSpecification(tableFilter, tableFilter2, false));
                    break;
                }
                case 36: {
                    this.read();
                    throw this.getSyntaxError();
                }
                case 42: {
                    this.read();
                    this.read(46);
                    tableFilter2 = this.readTableReference();
                    this.addJoin(tableFilter, tableFilter2, false, this.readJoinSpecification(tableFilter, tableFilter2, false));
                    break;
                }
                case 46: {
                    this.read();
                    tableFilter2 = this.readTableReference();
                    this.addJoin(tableFilter, tableFilter2, false, this.readJoinSpecification(tableFilter, tableFilter2, false));
                    break;
                }
                case 15: {
                    this.read();
                    this.read(46);
                    tableFilter2 = this.readTablePrimary();
                    this.addJoin(tableFilter, tableFilter2, false, null);
                    break;
                }
                case 56: {
                    this.read();
                    this.read(46);
                    tableFilter2 = this.readTablePrimary();
                    Expression addJoinColumn = null;
                    for (final Column column : tablePrimary.getTable().getColumns()) {
                        final Column column2 = tableFilter2.getColumn(tablePrimary.getColumnName(column), true);
                        if (column2 != null) {
                            addJoinColumn = this.addJoinColumn(addJoinColumn, tablePrimary, tableFilter2, column, column2, false);
                        }
                    }
                    this.addJoin(tableFilter, tableFilter2, false, addJoinColumn);
                    break;
                }
                default: {
                    if (this.expectedList != null) {
                        this.addMultipleExpected(65, 48, 42, 46, 15, 56);
                    }
                    return tableFilter;
                }
            }
            tablePrimary = tableFilter2;
        }
    }
    
    private Expression readJoinSpecification(final TableFilter tableFilter, final TableFilter tableFilter2, final boolean b) {
        Expression expression = null;
        if (this.readIf(60)) {
            expression = this.readExpression();
        }
        else if (this.readIf(83, 105)) {
            do {
                final String identifier = this.readIdentifier();
                expression = this.addJoinColumn(expression, tableFilter, tableFilter2, tableFilter.getColumn(identifier, false), tableFilter2.getColumn(identifier, false), b);
            } while (this.readIfMore());
        }
        return expression;
    }
    
    private Expression addJoinColumn(final Expression expression, final TableFilter tableFilter, final TableFilter tableFilter2, final Column column, final Column column2, final boolean b) {
        if (b) {
            tableFilter.addCommonJoinColumns(column, column2, tableFilter2);
            tableFilter2.addCommonJoinColumnToExclude(column2);
        }
        else {
            tableFilter.addCommonJoinColumns(column, column, tableFilter);
            tableFilter2.addCommonJoinColumnToExclude(column2);
        }
        final Comparison comparison = new Comparison(0, new ExpressionColumn(this.database, tableFilter.getSchemaName(), tableFilter.getTableAlias(), tableFilter.getColumnName(column)), new ExpressionColumn(this.database, tableFilter2.getSchemaName(), tableFilter2.getTableAlias(), tableFilter2.getColumnName(column2)), false);
        Condition condition;
        if (expression == null) {
            condition = comparison;
        }
        else {
            condition = new ConditionAndOr(0, expression, comparison);
        }
        return condition;
    }
    
    private void addJoin(final TableFilter tableFilter, TableFilter nestedJoin, final boolean b, final Expression expression) {
        if (nestedJoin.getJoin() != null) {
            final TableFilter tableFilter2 = new TableFilter(this.session, new DualTable(this.database), "SYSTEM_JOIN_" + this.token.start(), this.rightsChecked, this.currentSelect, nestedJoin.getOrderInFrom(), null);
            tableFilter2.setNestedJoin(nestedJoin);
            nestedJoin = tableFilter2;
        }
        tableFilter.addJoin(nestedJoin, b, expression);
    }
    
    private Prepared parseExecutePostgre() {
        if (this.readIf("IMMEDIATE")) {
            return new ExecuteImmediate(this.session, this.readExpression());
        }
        final ExecuteProcedure executeProcedure = new ExecuteProcedure(this.session);
        final String identifier = this.readIdentifier();
        final Procedure procedure = this.session.getProcedure(identifier);
        if (procedure == null) {
            throw DbException.get(90077, identifier);
        }
        executeProcedure.setProcedure(procedure);
        if (this.readIf(105)) {
            int n = 0;
            while (true) {
                executeProcedure.setExpression(n, this.readExpression());
                if (!this.readIfMore()) {
                    break;
                }
                ++n;
            }
        }
        return executeProcedure;
    }
    
    private Prepared parseExecuteSQLServer() {
        final Call currentPrepared = new Call(this.session);
        this.currentPrepared = currentPrepared;
        String s = null;
        String s2 = this.readIdentifier();
        if (this.readIf(110)) {
            s = s2;
            s2 = this.readIdentifier();
            if (this.readIf(110)) {
                this.checkDatabaseName(s);
                s = s2;
                s2 = this.readIdentifier();
            }
        }
        final FunctionAlias functionAliasWithinPath = this.getFunctionAliasWithinPath(s2, (s != null) ? this.database.getSchema(s) : null);
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        if (this.currentTokenType != 115 && this.currentTokenType != 93) {
            do {
                smallArrayList.add(this.readExpression());
            } while (this.readIf(109));
        }
        currentPrepared.setExpression(new JavaFunction(functionAliasWithinPath, smallArrayList.toArray(new Expression[0])));
        return currentPrepared;
    }
    
    private FunctionAlias getFunctionAliasWithinPath(final String s, final Schema schema) {
        final UserDefinedFunction userDefinedFunctionWithinPath = this.findUserDefinedFunctionWithinPath(schema, s);
        if (userDefinedFunctionWithinPath instanceof FunctionAlias) {
            return (FunctionAlias)userDefinedFunctionWithinPath;
        }
        throw DbException.get(90022, s);
    }
    
    private DeallocateProcedure parseDeallocate() {
        this.readIf("PLAN");
        final DeallocateProcedure deallocateProcedure = new DeallocateProcedure(this.session);
        deallocateProcedure.setProcedureName(this.readIdentifier());
        return deallocateProcedure;
    }
    
    private Explain parseExplain() {
        final Explain explain = new Explain(this.session);
        if (this.readIf("ANALYZE")) {
            explain.setExecuteCommand(true);
        }
        else if (this.readIf("PLAN")) {
            this.readIf(33);
        }
        switch (this.currentTokenType) {
            case 69:
            case 75:
            case 85:
            case 89:
            case 105: {
                final Query query = this.parseQuery();
                query.setNeverLazy(true);
                explain.setCommand(query);
                break;
            }
            default: {
                final int tokenIndex = this.tokenIndex;
                if (this.readIf("DELETE")) {
                    explain.setCommand(this.parseDelete(tokenIndex));
                    break;
                }
                if (this.readIf("UPDATE")) {
                    explain.setCommand(this.parseUpdate(tokenIndex));
                    break;
                }
                if (this.readIf("INSERT")) {
                    explain.setCommand(this.parseInsert(tokenIndex));
                    break;
                }
                if (this.readIf("MERGE")) {
                    explain.setCommand(this.parseMerge(tokenIndex));
                    break;
                }
                throw this.getSyntaxError();
            }
        }
        return explain;
    }
    
    private Query parseQuery() {
        final BitSet initParametersScope = this.initParametersScope();
        final Query queryExpression = this.parseQueryExpression();
        queryExpression.setParameterList(this.getUsedParameters(initParametersScope));
        queryExpression.init();
        return queryExpression;
    }
    
    private Prepared parseWithStatementOrQuery(final int n) {
        final BitSet initParametersScope = this.initParametersScope();
        final Prepared with = this.parseWith();
        with.setParameterList(this.getUsedParameters(initParametersScope));
        if (with instanceof Query) {
            ((Query)with).init();
        }
        this.setSQL(with, n);
        return with;
    }
    
    private Query parseQueryExpression() {
        Query queryExpressionBodyAndEndOfQuery;
        if (this.readIf(89)) {
            try {
                queryExpressionBodyAndEndOfQuery = (Query)this.parseWith();
            }
            catch (final ClassCastException ex) {
                throw DbException.get(42000, "WITH statement supports only query in this context");
            }
            queryExpressionBodyAndEndOfQuery.setNeverLazy(true);
        }
        else {
            queryExpressionBodyAndEndOfQuery = this.parseQueryExpressionBodyAndEndOfQuery();
        }
        return queryExpressionBodyAndEndOfQuery;
    }
    
    private Query parseQueryExpressionBodyAndEndOfQuery() {
        final int tokenIndex = this.tokenIndex;
        final Query queryExpressionBody = this.parseQueryExpressionBody();
        this.parseEndOfQuery(queryExpressionBody);
        this.setSQL(queryExpressionBody, tokenIndex);
        return queryExpressionBody;
    }
    
    private Query parseQueryExpressionBody() {
        Query queryTerm = this.parseQueryTerm();
        while (true) {
            SelectUnion.UnionType unionType;
            if (this.readIf(79)) {
                if (this.readIf(3)) {
                    unionType = SelectUnion.UnionType.UNION_ALL;
                }
                else {
                    this.readIf(26);
                    unionType = SelectUnion.UnionType.UNION;
                }
            }
            else {
                if (!this.readIf(29) && !this.readIf(53)) {
                    break;
                }
                unionType = SelectUnion.UnionType.EXCEPT;
            }
            queryTerm = new SelectUnion(this.session, unionType, queryTerm, this.parseQueryTerm());
        }
        return queryTerm;
    }
    
    private Query parseQueryTerm() {
        Query queryPrimary = this.parseQueryPrimary();
        while (this.readIf(43)) {
            queryPrimary = new SelectUnion(this.session, SelectUnion.UnionType.INTERSECT, queryPrimary, this.parseQueryPrimary());
        }
        return queryPrimary;
    }
    
    private void parseEndOfQuery(final Query query) {
        if (this.readIf(62, "BY")) {
            final Select currentSelect = this.currentSelect;
            if (query instanceof Select) {
                this.currentSelect = (Select)query;
            }
            final ArrayList<QueryOrderBy> smallArrayList = Utils.newSmallArrayList();
            do {
                final boolean b = this.currentTokenType == 94;
                final QueryOrderBy e = new QueryOrderBy();
                final Expression expression = this.readExpression();
                if (b && expression instanceof ValueExpression && expression.getType().getValueType() == 11) {
                    e.columnIndexExpr = expression;
                }
                else if (expression instanceof Parameter) {
                    this.recompileAlways = true;
                    e.columnIndexExpr = expression;
                }
                else {
                    e.expression = expression;
                }
                e.sortType = this.parseSortType();
                smallArrayList.add(e);
            } while (this.readIf(109));
            query.setOrder(smallArrayList);
            this.currentSelect = currentSelect;
        }
        if (query.getFetch() == null) {
            final Select currentSelect2 = this.currentSelect;
            this.currentSelect = null;
            boolean b2 = false;
            if (this.readIf(59)) {
                b2 = true;
                query.setOffset(this.readExpression().optimize(this.session));
                if (!this.readIf(66)) {
                    this.readIf("ROWS");
                }
            }
            if (this.readIf(32)) {
                b2 = true;
                if (!this.readIf("FIRST")) {
                    this.read("NEXT");
                }
                if (this.readIf(66) || this.readIf("ROWS")) {
                    query.setFetch(ValueExpression.get(ValueInteger.get(1)));
                }
                else {
                    query.setFetch(this.readExpression().optimize(this.session));
                    if (this.readIf("PERCENT")) {
                        query.setFetchPercent(true);
                    }
                    if (!this.readIf(66)) {
                        this.read("ROWS");
                    }
                }
                if (this.readIf(89, "TIES")) {
                    query.setWithTies(true);
                }
                else {
                    this.read("ONLY");
                }
            }
            if (!b2 && this.database.getMode().limit && this.readIf(50)) {
                Expression fetch = this.readExpression().optimize(this.session);
                if (this.readIf(59)) {
                    query.setOffset(this.readExpression().optimize(this.session));
                }
                else if (this.readIf(109)) {
                    final Expression offset = fetch;
                    fetch = this.readExpression().optimize(this.session);
                    query.setOffset(offset);
                }
                query.setFetch(fetch);
            }
            this.currentSelect = currentSelect2;
        }
        if (this.readIf(33)) {
            if (this.readIf("UPDATE")) {
                if (this.readIf("OF")) {
                    do {
                        this.readIdentifierWithSchema();
                    } while (this.readIf(109));
                }
                else if (this.readIf("NOWAIT")) {}
                query.setForUpdate(true);
            }
            else if (this.readIf("READ") || this.readIf(32)) {
                this.read("ONLY");
            }
        }
        if (this.database.getMode().isolationLevelInSelectOrInsertStatement) {
            this.parseIsolationClause();
        }
    }
    
    private void parseIsolationClause() {
        if (this.readIf(89)) {
            if (this.readIf("RR") || this.readIf("RS")) {
                if (this.readIf("USE", 4, "KEEP")) {
                    if (this.readIf("SHARE") || this.readIf("UPDATE") || this.readIf("EXCLUSIVE")) {}
                    this.read("LOCKS");
                }
            }
            else if (this.readIf("CS") || this.readIf("UR")) {}
        }
    }
    
    private Query parseQueryPrimary() {
        if (this.readIf(105)) {
            final Query queryExpressionBodyAndEndOfQuery = this.parseQueryExpressionBodyAndEndOfQuery();
            this.read(106);
            return queryExpressionBodyAndEndOfQuery;
        }
        final int tokenIndex = this.tokenIndex;
        if (this.readIf(69)) {
            return this.parseSelect(tokenIndex);
        }
        if (this.readIf(75)) {
            return this.parseExplicitTable(tokenIndex);
        }
        this.read(85);
        return this.parseValues();
    }
    
    private void parseSelectFromPart(final Select select) {
        do {
            TableFilter tableReference = this.readTableReference();
            select.addTableFilter(tableReference, true);
            boolean b = false;
            while (true) {
                final TableFilter nestedJoin = tableReference.getNestedJoin();
                if (nestedJoin != null) {
                    nestedJoin.visit(tableFilter2 -> select2.addTableFilter(tableFilter2, (boolean)(0 != 0)));
                }
                final TableFilter join = tableReference.getJoin();
                if (join == null) {
                    break;
                }
                b |= join.isJoinOuter();
                if (b) {
                    select.addTableFilter(join, false);
                }
                else {
                    final Expression joinCondition = join.getJoinCondition();
                    if (joinCondition != null) {
                        select.addCondition(joinCondition);
                    }
                    join.removeJoinCondition();
                    tableReference.removeJoin();
                    select.addTableFilter(join, true);
                }
                tableReference = join;
            }
        } while (this.readIf(109));
    }
    
    private void parseSelectExpressions(final Select select) {
        if (this.database.getMode().topInSelect && this.readIf("TOP")) {
            final Select currentSelect = this.currentSelect;
            this.currentSelect = null;
            select.setFetch(this.readTerm().optimize(this.session));
            if (this.readIf("PERCENT")) {
                select.setFetchPercent(true);
            }
            if (this.readIf(89, "TIES")) {
                select.setWithTies(true);
            }
            this.currentSelect = currentSelect;
        }
        if (this.readIf(26)) {
            if (this.readIf(60, 105)) {
                final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
                do {
                    smallArrayList.add(this.readExpression());
                } while (this.readIfMore());
                select.setDistinct(smallArrayList.toArray(new Expression[0]));
            }
            else {
                select.setDistinct();
            }
        }
        else {
            this.readIf(3);
        }
        final ArrayList<Object> smallArrayList2 = Utils.newSmallArrayList();
        do {
            if (this.readIf(108)) {
                smallArrayList2.add(this.parseWildcard(null, null));
            }
            else {
                switch (this.currentTokenType) {
                    case 32:
                    case 35:
                    case 37:
                    case 38:
                    case 59:
                    case 62:
                    case 64:
                    case 87:
                    case 88:
                    case 93:
                    case 106:
                    case 115: {
                        continue;
                    }
                    default: {
                        Expression expression = this.readExpression();
                        if (this.readIf(7) || this.isIdentifier()) {
                            expression = new Alias(expression, this.readIdentifier(), this.database.getMode().aliasColumnName);
                        }
                        smallArrayList2.add(expression);
                        continue;
                    }
                }
            }
        } while (this.readIf(109));
        select.setExpressions((ArrayList<Expression>)smallArrayList2);
    }
    
    private Select parseSelect(final int n) {
        final Select currentSelect = new Select(this.session, this.currentSelect);
        final Select currentSelect2 = this.currentSelect;
        final Prepared currentPrepared = this.currentPrepared;
        final BitSet initParametersScope = this.initParametersScope();
        this.currentSelect = currentSelect;
        this.parseSelectExpressions((Select)(this.currentPrepared = currentSelect));
        if (!this.readIf(35)) {
            currentSelect.addTableFilter(new TableFilter(this.session, new DualTable(this.database), null, this.rightsChecked, this.currentSelect, 0, null), true);
        }
        else {
            this.parseSelectFromPart(currentSelect);
        }
        if (this.readIf(87)) {
            currentSelect.addCondition(this.readExpressionWithGlobalConditions());
        }
        this.currentSelect = currentSelect2;
        if (this.readIf(37, "BY")) {
            currentSelect.setGroupQuery();
            final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
            do {
                if (this.isToken(105) && this.isOrdinaryGroupingSet()) {
                    if (this.readIf(106)) {
                        continue;
                    }
                    do {
                        smallArrayList.add(this.readExpression());
                    } while (this.readIfMore());
                }
                else {
                    final Expression expression = this.readExpression();
                    if (this.database.getMode().groupByColumnIndex && expression instanceof ValueExpression && expression.getType().getValueType() == 11) {
                        final ArrayList<Expression> expressions = currentSelect.getExpressions();
                        final Iterator<Expression> iterator = expressions.iterator();
                        while (iterator.hasNext()) {
                            if (iterator.next() instanceof Wildcard) {
                                throw this.getSyntaxError();
                            }
                        }
                        final int int1 = expression.getValue(this.session).getInt();
                        if (int1 < 1 || int1 > expressions.size()) {
                            throw DbException.get(90157, Integer.toString(int1), Integer.toString(expressions.size()));
                        }
                        smallArrayList.add(expressions.get(int1 - 1));
                    }
                    else {
                        smallArrayList.add(expression);
                    }
                }
            } while (this.readIf(109));
            if (!smallArrayList.isEmpty()) {
                currentSelect.setGroupBy((ArrayList<Expression>)smallArrayList);
            }
        }
        this.currentSelect = currentSelect;
        if (this.readIf(38)) {
            currentSelect.setGroupQuery();
            currentSelect.setHaving(this.readExpressionWithGlobalConditions());
        }
        if (this.readIf(88)) {
            do {
                final int start = this.token.start();
                final String identifier = this.readIdentifier();
                this.read(7);
                if (!this.currentSelect.addWindow(identifier, this.readWindowSpecification())) {
                    throw DbException.getSyntaxError(this.sqlCommand, start, "unique identifier");
                }
            } while (this.readIf(109));
        }
        if (this.readIf(64)) {
            currentSelect.setWindowQuery();
            currentSelect.setQualify(this.readExpressionWithGlobalConditions());
        }
        currentSelect.setParameterList(this.getUsedParameters(initParametersScope));
        this.currentSelect = currentSelect2;
        this.currentPrepared = currentPrepared;
        this.setSQL(currentSelect, n);
        return currentSelect;
    }
    
    private boolean isOrdinaryGroupingSet() {
        final int scanToCloseParen = this.scanToCloseParen(this.tokenIndex + 1);
        if (scanToCloseParen < 0) {
            return false;
        }
        switch (this.tokens.get(scanToCloseParen).tokenType()) {
            case 29:
            case 32:
            case 33:
            case 38:
            case 43:
            case 50:
            case 53:
            case 59:
            case 62:
            case 64:
            case 79:
            case 88:
            case 93:
            case 106:
            case 109:
            case 115: {
                this.setTokenIndex(this.tokenIndex + 1);
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    private Query parseExplicitTable(final int n) {
        final Table tableOrView = this.readTableOrView();
        final Select select = new Select(this.session, this.currentSelect);
        select.addTableFilter(new TableFilter(this.session, tableOrView, null, this.rightsChecked, select, this.orderInFrom++, null), true);
        select.setExplicitTable();
        this.setSQL(select, n);
        return select;
    }
    
    private void setSQL(final Prepared prepared, final int n) {
        String sqlCommand;
        int start;
        int start2;
        for (sqlCommand = this.sqlCommand, start = this.tokens.get(n).start(), start2 = this.token.start(); start < start2 && sqlCommand.charAt(start) <= ' '; ++start) {}
        while (start < start2 && sqlCommand.charAt(start2 - 1) <= ' ') {
            --start2;
        }
        final String substring = sqlCommand.substring(start, start2);
        ArrayList<Token> tokens;
        if (n == 0 && this.currentTokenType == 93) {
            tokens = this.tokens;
            if (start != 0) {
                for (int i = 0; i < tokens.size() - 1; ++i) {
                    ((Token)tokens.get(i)).subtractFromStart(start);
                }
            }
            this.token.setStart(substring.length());
            this.sqlCommand = substring;
        }
        else {
            tokens = (ArrayList<Token>)new ArrayList(this.tokens.subList(n, this.tokenIndex).size() + 1);
            for (int j = n; j < this.tokenIndex; ++j) {
                final Token clone = this.tokens.get(j).clone();
                clone.subtractFromStart(start);
                tokens.add(clone);
            }
            tokens.add(new Token.EndOfInputToken(substring.length()));
        }
        prepared.setSQL(substring, tokens);
    }
    
    private Expression readExpressionOrDefault() {
        if (this.readIf(25)) {
            return ValueExpression.DEFAULT;
        }
        return this.readExpression();
    }
    
    private Expression readExpressionWithGlobalConditions() {
        Expression expression = this.readCondition();
        if (this.readIf(4)) {
            expression = this.readAnd(new ConditionAndOr(0, expression, this.readCondition()));
        }
        else if (this.readIf("_LOCAL_AND_GLOBAL_")) {
            expression = this.readAnd(new ConditionLocalAndGlobal(expression, this.readCondition()));
        }
        return this.readExpressionPart2(expression);
    }
    
    private Expression readExpression() {
        return this.readExpressionPart2(this.readAnd(this.readCondition()));
    }
    
    private Expression readExpressionPart2(final Expression e) {
        if (!this.readIf(61)) {
            return e;
        }
        final Expression and = this.readAnd(this.readCondition());
        if (!this.readIf(61)) {
            return new ConditionAndOr(1, e, and);
        }
        final ArrayList list = new ArrayList();
        list.add(e);
        list.add(and);
        do {
            list.add(this.readAnd(this.readCondition()));
        } while (this.readIf(61));
        return new ConditionAndOrN(1, list);
    }
    
    private Expression readAnd(final Expression e) {
        if (!this.readIf(4)) {
            return e;
        }
        final Expression condition = this.readCondition();
        if (!this.readIf(4)) {
            return new ConditionAndOr(0, e, condition);
        }
        final ArrayList list = new ArrayList();
        list.add(e);
        list.add(condition);
        do {
            list.add(this.readCondition());
        } while (this.readIf(4));
        return new ConditionAndOrN(0, list);
    }
    
    private Expression readCondition() {
        switch (this.currentTokenType) {
            case 57: {
                this.read();
                return new ConditionNot(this.readCondition());
            }
            case 30: {
                this.read();
                this.read(105);
                final Query query = this.parseQuery();
                this.read(106);
                return new ExistsPredicate(query);
            }
            case 80: {
                this.read();
                this.read(105);
                final Query query2 = this.parseQuery();
                this.read(106);
                return new UniquePredicate(query2);
            }
            default: {
                if (this.readIf("INTERSECTS", 105)) {
                    final Expression concat = this.readConcat();
                    this.read(109);
                    final Expression concat2 = this.readConcat();
                    this.read(106);
                    return new Comparison(8, concat, concat2, false);
                }
                if (this.expectedList != null) {
                    this.addMultipleExpected(57, 30, 80);
                    this.addExpected("INTERSECTS");
                }
                Expression expression = this.readConcat();
                Expression expression2;
                do {
                    expression2 = expression;
                    final int tokenIndex = this.tokenIndex;
                    final boolean if1 = this.readIf(57);
                    if (if1 && this.isToken(58)) {
                        this.setTokenIndex(tokenIndex);
                        break;
                    }
                    expression = this.readConditionRightHandSide(expression2, if1, false);
                } while (expression != null);
                return expression2;
            }
        }
    }
    
    private Expression readConditionRightHandSide(Expression expression, final boolean b, final boolean b2) {
        if (!b && this.readIf(45)) {
            expression = this.readConditionIs(expression, b2);
        }
        else {
            switch (this.currentTokenType) {
                case 10: {
                    this.read();
                    final boolean if1 = this.readIf(73);
                    if (!if1) {
                        this.readIf(8);
                    }
                    final Expression concat = this.readConcat();
                    this.read(4);
                    expression = new BetweenPredicate(expression, b, b2, if1, concat, this.readConcat());
                    break;
                }
                case 41: {
                    this.read();
                    expression = this.readInPredicate(expression, b, b2);
                    break;
                }
                case 49: {
                    this.read();
                    expression = this.readLikePredicate(expression, CompareLike.LikeType.LIKE, b, b2);
                    break;
                }
                default: {
                    if (this.readIf("ILIKE")) {
                        expression = this.readLikePredicate(expression, CompareLike.LikeType.ILIKE, b, b2);
                        break;
                    }
                    if (this.readIf("REGEXP")) {
                        final Expression concat2 = this.readConcat();
                        this.recompileAlways = true;
                        expression = new CompareLike(this.database, expression, b, b2, concat2, null, CompareLike.LikeType.REGEXP);
                        break;
                    }
                    if (b) {
                        if (b2) {
                            return null;
                        }
                        if (this.expectedList != null) {
                            this.addMultipleExpected(10, 41, 49);
                        }
                        throw this.getSyntaxError();
                    }
                    else {
                        final int compareType = getCompareType(this.currentTokenType);
                        if (compareType < 0) {
                            return null;
                        }
                        this.read();
                        expression = this.readComparison(expression, compareType, b2);
                        break;
                    }
                    break;
                }
            }
        }
        return expression;
    }
    
    private Expression readConditionIs(Expression expression, final boolean b) {
        final boolean if1 = this.readIf(57);
        switch (this.currentTokenType) {
            case 58: {
                this.read();
                expression = new NullPredicate(expression, if1, b);
                break;
            }
            case 26: {
                this.read();
                this.read(35);
                expression = this.readComparison(expression, if1 ? 6 : 7, b);
                break;
            }
            case 77: {
                this.read();
                expression = new BooleanTest(expression, if1, b, true);
                break;
            }
            case 31: {
                this.read();
                expression = new BooleanTest(expression, if1, b, false);
                break;
            }
            case 81: {
                this.read();
                expression = new BooleanTest(expression, if1, b, null);
                break;
            }
            default: {
                if (this.readIf("OF")) {
                    expression = this.readTypePredicate(expression, if1, b);
                    break;
                }
                if (this.readIf("JSON")) {
                    expression = this.readJsonPredicate(expression, if1, b);
                    break;
                }
                if (this.expectedList != null) {
                    this.addMultipleExpected(58, 26, 77, 31, 81);
                }
                if (b || !this.session.isQuirksMode()) {
                    throw this.getSyntaxError();
                }
                expression = new Comparison(if1 ? 7 : 6, expression, this.readConcat(), false);
                break;
            }
        }
        return expression;
    }
    
    private TypePredicate readTypePredicate(final Expression expression, final boolean b, final boolean b2) {
        this.read(105);
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        do {
            smallArrayList.add(this.parseDataType());
        } while (this.readIfMore());
        return new TypePredicate(expression, b, b2, smallArrayList.toArray(new TypeInfo[0]));
    }
    
    private Expression readInPredicate(final Expression expression, final boolean b, final boolean b2) {
        this.read(105);
        if (!b2 && this.database.getMode().allowEmptyInPredicate && this.readIf(106)) {
            return ValueExpression.getBoolean(b);
        }
        ArrayList<Object> list;
        if (this.isQuery()) {
            final Query query = this.parseQuery();
            if (!this.readIfMore()) {
                return new ConditionInQuery(expression, b, b2, query, false, 0);
            }
            list = Utils.newSmallArrayList();
            list.add(new Subquery(query));
        }
        else {
            list = (ArrayList<Object>)Utils.newSmallArrayList();
        }
        do {
            list.add(this.readExpression());
        } while (this.readIfMore());
        return new ConditionIn(expression, b, b2, (ArrayList<Expression>)list);
    }
    
    private IsJsonPredicate readJsonPredicate(final Expression expression, final boolean b, final boolean b2) {
        JSONItemType jsonItemType;
        if (this.readIf(84)) {
            jsonItemType = JSONItemType.VALUE;
        }
        else if (this.readIf(6)) {
            jsonItemType = JSONItemType.ARRAY;
        }
        else if (this.readIf("OBJECT")) {
            jsonItemType = JSONItemType.OBJECT;
        }
        else if (this.readIf("SCALAR")) {
            jsonItemType = JSONItemType.SCALAR;
        }
        else {
            jsonItemType = JSONItemType.VALUE;
        }
        boolean b3 = false;
        if (this.readIf(89, 80)) {
            this.readIf("KEYS");
            b3 = true;
        }
        else if (this.readIf("WITHOUT", 80)) {
            this.readIf("KEYS");
        }
        return new IsJsonPredicate(expression, b, b2, b3, jsonItemType);
    }
    
    private Expression readLikePredicate(final Expression expression, final CompareLike.LikeType likeType, final boolean b, final boolean b2) {
        final Expression concat = this.readConcat();
        final Expression expression2 = this.readIf("ESCAPE") ? this.readConcat() : null;
        this.recompileAlways = true;
        return new CompareLike(this.database, expression, b, b2, concat, expression2, likeType);
    }
    
    private Expression readComparison(Expression expression, final int n, final boolean b) {
        final int tokenIndex = this.tokenIndex;
        if (this.readIf(3, 105)) {
            if (this.isQuery()) {
                expression = new ConditionInQuery(expression, false, b, this.parseQuery(), true, n);
                this.read(106);
            }
            else {
                this.setTokenIndex(tokenIndex);
                expression = new Comparison(n, expression, this.readConcat(), b);
            }
        }
        else if (this.readIf(5, 105)) {
            expression = this.readAnyComparison(expression, n, b, tokenIndex);
        }
        else if (this.readIf(72, 105)) {
            expression = this.readAnyComparison(expression, n, b, tokenIndex);
        }
        else {
            expression = new Comparison(n, expression, this.readConcat(), b);
        }
        return expression;
    }
    
    private Expression readAnyComparison(final Expression expression, final int n, final boolean b, final int tokenIndex) {
        Condition condition;
        if (this.currentTokenType == 92 && n == 0) {
            condition = new ConditionInParameter(expression, false, b, this.readParameter());
            this.read(106);
        }
        else if (this.isQuery()) {
            condition = new ConditionInQuery(expression, false, b, this.parseQuery(), false, n);
            this.read(106);
        }
        else {
            this.setTokenIndex(tokenIndex);
            condition = new Comparison(n, expression, this.readConcat(), b);
        }
        return condition;
    }
    
    private Expression readConcat() {
        Expression expression = this.readSum();
        while (true) {
            switch (this.currentTokenType) {
                case 104: {
                    this.read();
                    final Expression sum = this.readSum();
                    if (this.readIf(104)) {
                        final ConcatenationOperation concatenationOperation = new ConcatenationOperation();
                        concatenationOperation.addParameter(expression);
                        concatenationOperation.addParameter(sum);
                        do {
                            concatenationOperation.addParameter(this.readSum());
                        } while (this.readIf(104));
                        concatenationOperation.doneWithParameters();
                        expression = concatenationOperation;
                        continue;
                    }
                    expression = new ConcatenationOperation(expression, sum);
                    continue;
                }
                case 119: {
                    expression = this.readTildeCondition(expression, false);
                    continue;
                }
                case 122: {
                    expression = this.readTildeCondition(expression, true);
                    continue;
                }
                default: {
                    this.addExpected(104);
                    return expression;
                }
            }
        }
    }
    
    private Expression readSum() {
        Expression factor = this.readFactor();
        while (true) {
            if (this.readIf(103)) {
                factor = new BinaryOperation(BinaryOperation.OpType.PLUS, factor, this.readFactor());
            }
            else {
                if (!this.readIf(102)) {
                    break;
                }
                factor = new BinaryOperation(BinaryOperation.OpType.MINUS, factor, this.readFactor());
            }
        }
        return factor;
    }
    
    private Expression readFactor() {
        Expression term = this.readTerm();
        while (true) {
            if (this.readIf(108)) {
                term = new BinaryOperation(BinaryOperation.OpType.MULTIPLY, term, this.readTerm());
            }
            else if (this.readIf(113)) {
                term = new BinaryOperation(BinaryOperation.OpType.DIVIDE, term, this.readTerm());
            }
            else {
                if (!this.readIf(114)) {
                    break;
                }
                term = new MathFunction(term, this.readTerm(), 1);
            }
        }
        return term;
    }
    
    private Expression readTildeCondition(Expression expression, final boolean b) {
        this.read();
        if (this.readIf(108)) {
            expression = new CastSpecification(expression, TypeInfo.TYPE_VARCHAR_IGNORECASE);
        }
        return new CompareLike(this.database, expression, b, false, this.readSum(), null, CompareLike.LikeType.REGEXP);
    }
    
    private Expression readAggregate(final AggregateType aggregateType, final String s) {
        if (this.currentSelect == null) {
            this.expectedList = null;
            throw this.getSyntaxError();
        }
        Aggregate aggregate = null;
        switch (aggregateType) {
            case COUNT: {
                if (this.readIf(108)) {
                    aggregate = new Aggregate(AggregateType.COUNT_ALL, new Expression[0], this.currentSelect, false);
                    break;
                }
                final boolean distinctAgg = this.readDistinctAgg();
                final Expression expression = this.readExpression();
                if (expression instanceof Wildcard && !distinctAgg) {
                    aggregate = new Aggregate(AggregateType.COUNT_ALL, new Expression[0], this.currentSelect, false);
                }
                else {
                    aggregate = new Aggregate(AggregateType.COUNT, new Expression[] { expression }, this.currentSelect, distinctAgg);
                }
                break;
            }
            case COVAR_POP:
            case COVAR_SAMP:
            case CORR:
            case REGR_SLOPE:
            case REGR_INTERCEPT:
            case REGR_COUNT:
            case REGR_R2:
            case REGR_AVGX:
            case REGR_AVGY:
            case REGR_SXX:
            case REGR_SYY:
            case REGR_SXY: {
                aggregate = new Aggregate(aggregateType, new Expression[] { this.readExpression(), this.readNextArgument() }, this.currentSelect, false);
                break;
            }
            case HISTOGRAM: {
                aggregate = new Aggregate(aggregateType, new Expression[] { this.readExpression() }, this.currentSelect, false);
                break;
            }
            case LISTAGG: {
                final boolean distinctAgg2 = this.readDistinctAgg();
                final Expression expression2 = this.readExpression();
                final ListaggArguments extraArguments = new ListaggArguments();
                ArrayList<QueryOrderBy> orderByList;
                if ("STRING_AGG".equals(s)) {
                    this.read(109);
                    extraArguments.setSeparator(this.readString());
                    orderByList = this.readIfOrderBy();
                }
                else if ("GROUP_CONCAT".equals(s)) {
                    orderByList = this.readIfOrderBy();
                    if (this.readIf("SEPARATOR")) {
                        extraArguments.setSeparator(this.readString());
                    }
                }
                else {
                    if (this.readIf(109)) {
                        extraArguments.setSeparator(this.readString());
                    }
                    if (this.readIf(60)) {
                        this.read("OVERFLOW");
                        if (this.readIf("TRUNCATE")) {
                            extraArguments.setOnOverflowTruncate(true);
                            if (this.currentTokenType == 94) {
                                extraArguments.setFilter(this.readString());
                            }
                            if (!this.readIf(89)) {
                                this.read("WITHOUT");
                                extraArguments.setWithoutCount(true);
                            }
                            this.read("COUNT");
                        }
                        else {
                            this.read("ERROR");
                        }
                    }
                    orderByList = null;
                }
                final Expression[] array = { expression2 };
                final int tokenIndex = this.tokenIndex;
                this.read(106);
                if (orderByList == null && this.isToken("WITHIN")) {
                    aggregate = this.readWithinGroup(aggregateType, array, distinctAgg2, extraArguments, false, false);
                    break;
                }
                this.setTokenIndex(tokenIndex);
                aggregate = new Aggregate(AggregateType.LISTAGG, array, this.currentSelect, distinctAgg2);
                aggregate.setExtraArguments(extraArguments);
                if (orderByList != null) {
                    aggregate.setOrderByList(orderByList);
                    break;
                }
                break;
            }
            case ARRAY_AGG: {
                aggregate = new Aggregate(AggregateType.ARRAY_AGG, new Expression[] { this.readExpression() }, this.currentSelect, this.readDistinctAgg());
                aggregate.setOrderByList(this.readIfOrderBy());
                break;
            }
            case RANK:
            case DENSE_RANK:
            case PERCENT_RANK:
            case CUME_DIST: {
                if (this.isToken(106)) {
                    return this.readWindowFunction(s);
                }
                final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
                do {
                    smallArrayList.add(this.readExpression());
                } while (this.readIfMore());
                aggregate = this.readWithinGroup(aggregateType, smallArrayList.toArray(new Expression[0]), false, null, true, false);
                break;
            }
            case PERCENTILE_CONT:
            case PERCENTILE_DISC: {
                final Expression expression3 = this.readExpression();
                this.read(106);
                aggregate = this.readWithinGroup(aggregateType, new Expression[] { expression3 }, false, null, false, true);
                break;
            }
            case MODE: {
                if (this.readIf(106)) {
                    aggregate = this.readWithinGroup(AggregateType.MODE, new Expression[0], false, null, false, true);
                    break;
                }
                final Expression expression4 = this.readExpression();
                aggregate = new Aggregate(AggregateType.MODE, new Expression[0], this.currentSelect, false);
                if (this.readIf(62)) {
                    this.read("BY");
                    final Expression expression5 = this.readExpression();
                    final String sql = expression4.getSQL(0);
                    final String sql2 = expression5.getSQL(0);
                    if (!sql.equals(sql2)) {
                        throw DbException.getSyntaxError(42131, this.sqlCommand, this.token.start(), sql, sql2);
                    }
                    this.readAggregateOrder(aggregate, expression4, true);
                }
                else {
                    this.readAggregateOrder(aggregate, expression4, false);
                }
                break;
            }
            case JSON_OBJECTAGG: {
                final boolean if1 = this.readIf(47);
                final Expression expression6 = this.readExpression();
                if (if1) {
                    this.read(84);
                }
                else if (!this.readIf(84)) {
                    this.read(116);
                }
                aggregate = new Aggregate(AggregateType.JSON_OBJECTAGG, new Expression[] { expression6, this.readExpression() }, this.currentSelect, false);
                this.readJsonObjectFunctionFlags(aggregate, false);
                break;
            }
            case JSON_ARRAYAGG: {
                aggregate = new Aggregate(AggregateType.JSON_ARRAYAGG, new Expression[] { this.readExpression() }, this.currentSelect, this.readDistinctAgg());
                aggregate.setOrderByList(this.readIfOrderBy());
                aggregate.setFlags(1);
                this.readJsonObjectFunctionFlags(aggregate, true);
                break;
            }
            default: {
                aggregate = new Aggregate(aggregateType, new Expression[] { this.readExpression() }, this.currentSelect, this.readDistinctAgg());
                break;
            }
        }
        this.read(106);
        this.readFilterAndOver(aggregate);
        return aggregate;
    }
    
    private Aggregate readWithinGroup(final AggregateType aggregateType, final Expression[] array, final boolean b, final Object extraArguments, final boolean b2, final boolean b3) {
        this.read("WITHIN");
        this.read(37);
        this.read(105);
        this.read(62);
        this.read("BY");
        final Aggregate aggregate = new Aggregate(aggregateType, array, this.currentSelect, b);
        aggregate.setExtraArguments(extraArguments);
        if (b2) {
            final int length = array.length;
            final ArrayList orderByList = new ArrayList<QueryOrderBy>(length);
            for (int i = 0; i < length; ++i) {
                if (i > 0) {
                    this.read(109);
                }
                orderByList.add(this.parseSortSpecification());
            }
            aggregate.setOrderByList((ArrayList<QueryOrderBy>)orderByList);
        }
        else if (b3) {
            this.readAggregateOrder(aggregate, this.readExpression(), true);
        }
        else {
            aggregate.setOrderByList(this.parseSortSpecificationList());
        }
        return aggregate;
    }
    
    private void readAggregateOrder(final Aggregate aggregate, final Expression expression, final boolean b) {
        final ArrayList orderByList = new ArrayList(1);
        final QueryOrderBy e = new QueryOrderBy();
        e.expression = expression;
        if (b) {
            e.sortType = this.parseSortType();
        }
        orderByList.add(e);
        aggregate.setOrderByList(orderByList);
    }
    
    private ArrayList<QueryOrderBy> readIfOrderBy() {
        if (this.readIf(62, "BY")) {
            return this.parseSortSpecificationList();
        }
        return null;
    }
    
    private ArrayList<QueryOrderBy> parseSortSpecificationList() {
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        do {
            smallArrayList.add(this.parseSortSpecification());
        } while (this.readIf(109));
        return (ArrayList<QueryOrderBy>)smallArrayList;
    }
    
    private QueryOrderBy parseSortSpecification() {
        final QueryOrderBy queryOrderBy = new QueryOrderBy();
        queryOrderBy.expression = this.readExpression();
        queryOrderBy.sortType = this.parseSortType();
        return queryOrderBy;
    }
    
    private Expression readUserDefinedFunctionIf(final Schema schema, final String s) {
        final UserDefinedFunction userDefinedFunctionWithinPath = this.findUserDefinedFunctionWithinPath(schema, s);
        if (userDefinedFunctionWithinPath == null) {
            return null;
        }
        if (userDefinedFunctionWithinPath instanceof FunctionAlias) {
            final FunctionAlias functionAlias = (FunctionAlias)userDefinedFunctionWithinPath;
            final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
            if (!this.readIf(106)) {
                do {
                    smallArrayList.add(this.readExpression());
                } while (this.readIfMore());
            }
            return new JavaFunction(functionAlias, smallArrayList.toArray(new Expression[0]));
        }
        final UserAggregate userAggregate = (UserAggregate)userDefinedFunctionWithinPath;
        final boolean distinctAgg = this.readDistinctAgg();
        final ArrayList<Object> smallArrayList2 = Utils.newSmallArrayList();
        do {
            smallArrayList2.add(this.readExpression());
        } while (this.readIfMore());
        final JavaAggregate javaAggregate = new JavaAggregate(userAggregate, smallArrayList2.toArray(new Expression[0]), this.currentSelect, distinctAgg);
        this.readFilterAndOver(javaAggregate);
        return javaAggregate;
    }
    
    private boolean readDistinctAgg() {
        if (this.readIf(26)) {
            return true;
        }
        this.readIf(3);
        return false;
    }
    
    private void readFilterAndOver(final AbstractAggregate abstractAggregate) {
        if (this.readIf("FILTER", 105, 87)) {
            final Expression expression = this.readExpression();
            this.read(106);
            abstractAggregate.setFilterCondition(expression);
        }
        this.readOver(abstractAggregate);
    }
    
    private void readOver(final DataAnalysisOperation dataAnalysisOperation) {
        if (this.readIf("OVER")) {
            dataAnalysisOperation.setOverCondition(this.readWindowNameOrSpecification());
            this.currentSelect.setWindowQuery();
        }
        else {
            if (!dataAnalysisOperation.isAggregate()) {
                throw this.getSyntaxError();
            }
            this.currentSelect.setGroupQuery();
        }
    }
    
    private Window readWindowNameOrSpecification() {
        return this.isToken(105) ? this.readWindowSpecification() : new Window(this.readIdentifier(), null, null, null);
    }
    
    private Window readWindowSpecification() {
        this.read(105);
        String s = null;
        if (this.currentTokenType == 2) {
            final String currentToken = this.currentToken;
            if (this.token.isQuoted() || (!this.equalsToken(currentToken, "PARTITION") && !this.equalsToken(currentToken, "ROWS") && !this.equalsToken(currentToken, "RANGE") && !this.equalsToken(currentToken, "GROUPS"))) {
                s = currentToken;
                this.read();
            }
        }
        ArrayList<Expression> smallArrayList = null;
        if (this.readIf("PARTITION", "BY")) {
            smallArrayList = Utils.newSmallArrayList();
            do {
                smallArrayList.add(this.readExpression());
            } while (this.readIf(109));
        }
        final ArrayList<QueryOrderBy> ifOrderBy = this.readIfOrderBy();
        final WindowFrame windowFrame = this.readWindowFrame();
        this.read(106);
        return new Window(s, smallArrayList, ifOrderBy, windowFrame);
    }
    
    private WindowFrame readWindowFrame() {
        WindowFrameUnits windowFrameUnits;
        if (this.readIf("ROWS")) {
            windowFrameUnits = WindowFrameUnits.ROWS;
        }
        else if (this.readIf("RANGE")) {
            windowFrameUnits = WindowFrameUnits.RANGE;
        }
        else {
            if (!this.readIf("GROUPS")) {
                return null;
            }
            windowFrameUnits = WindowFrameUnits.GROUPS;
        }
        WindowFrameBound windowFrameBound;
        WindowFrameBound windowFrameRange;
        if (this.readIf(10)) {
            windowFrameBound = this.readWindowFrameRange();
            this.read(4);
            windowFrameRange = this.readWindowFrameRange();
        }
        else {
            windowFrameBound = this.readWindowFrameStarting();
            windowFrameRange = null;
        }
        final int start = this.token.start();
        WindowFrameExclusion windowFrameExclusion = WindowFrameExclusion.EXCLUDE_NO_OTHERS;
        if (this.readIf("EXCLUDE")) {
            if (this.readIf("CURRENT", 66)) {
                windowFrameExclusion = WindowFrameExclusion.EXCLUDE_CURRENT_ROW;
            }
            else if (this.readIf(37)) {
                windowFrameExclusion = WindowFrameExclusion.EXCLUDE_GROUP;
            }
            else if (this.readIf("TIES")) {
                windowFrameExclusion = WindowFrameExclusion.EXCLUDE_TIES;
            }
            else {
                this.read("NO");
                this.read("OTHERS");
            }
        }
        final WindowFrame windowFrame = new WindowFrame(windowFrameUnits, windowFrameBound, windowFrameRange, windowFrameExclusion);
        if (!windowFrame.isValid()) {
            throw DbException.getSyntaxError(this.sqlCommand, start);
        }
        return windowFrame;
    }
    
    private WindowFrameBound readWindowFrameStarting() {
        if (this.readIf("UNBOUNDED")) {
            this.read("PRECEDING");
            return new WindowFrameBound(WindowFrameBoundType.UNBOUNDED_PRECEDING, null);
        }
        if (this.readIf("CURRENT")) {
            this.read(66);
            return new WindowFrameBound(WindowFrameBoundType.CURRENT_ROW, null);
        }
        final Expression expression = this.readExpression();
        this.read("PRECEDING");
        return new WindowFrameBound(WindowFrameBoundType.PRECEDING, expression);
    }
    
    private WindowFrameBound readWindowFrameRange() {
        if (this.readIf("UNBOUNDED")) {
            if (this.readIf("PRECEDING")) {
                return new WindowFrameBound(WindowFrameBoundType.UNBOUNDED_PRECEDING, null);
            }
            this.read("FOLLOWING");
            return new WindowFrameBound(WindowFrameBoundType.UNBOUNDED_FOLLOWING, null);
        }
        else {
            if (this.readIf("CURRENT")) {
                this.read(66);
                return new WindowFrameBound(WindowFrameBoundType.CURRENT_ROW, null);
            }
            final Expression expression = this.readExpression();
            if (this.readIf("PRECEDING")) {
                return new WindowFrameBound(WindowFrameBoundType.PRECEDING, expression);
            }
            this.read("FOLLOWING");
            return new WindowFrameBound(WindowFrameBoundType.FOLLOWING, expression);
        }
    }
    
    private Expression readFunction(final Schema schema, final String s) {
        final String upperName = this.upperName(s);
        if (schema != null) {
            return this.readFunctionWithSchema(schema, s, upperName);
        }
        final boolean allowBuiltinAliasOverride = this.database.isAllowBuiltinAliasOverride();
        if (allowBuiltinAliasOverride) {
            final Expression userDefinedFunctionIf = this.readUserDefinedFunctionIf(null, s);
            if (userDefinedFunctionIf != null) {
                return userDefinedFunctionIf;
            }
        }
        final AggregateType aggregateType = Aggregate.getAggregateType(upperName);
        if (aggregateType != null) {
            return this.readAggregate(aggregateType, upperName);
        }
        final Expression builtinFunctionIf = this.readBuiltinFunctionIf(upperName);
        if (builtinFunctionIf != null) {
            return builtinFunctionIf;
        }
        final WindowFunction windowFunction = this.readWindowFunction(upperName);
        if (windowFunction != null) {
            return windowFunction;
        }
        final Expression compatibilityFunction = this.readCompatibilityFunction(upperName);
        if (compatibilityFunction != null) {
            return compatibilityFunction;
        }
        if (!allowBuiltinAliasOverride) {
            final Expression userDefinedFunctionIf2 = this.readUserDefinedFunctionIf(null, s);
            if (userDefinedFunctionIf2 != null) {
                return userDefinedFunctionIf2;
            }
        }
        throw DbException.get(90022, s);
    }
    
    private Expression readFunctionWithSchema(final Schema schema, final String s, final String s2) {
        if (this.database.getMode().getEnum() == Mode.ModeEnum.PostgreSQL && schema.getName().equals(this.database.sysIdentifier("PG_CATALOG"))) {
            final FunctionsPostgreSQL function = FunctionsPostgreSQL.getFunction(s2);
            if (function != null) {
                return this.readParameters(function);
            }
        }
        final Expression userDefinedFunctionIf = this.readUserDefinedFunctionIf(schema, s);
        if (userDefinedFunctionIf != null) {
            return userDefinedFunctionIf;
        }
        throw DbException.get(90022, s);
    }
    
    private Expression readCompatibilityFunction(final String s) {
        switch (s) {
            case "ARRAY_APPEND":
            case "ARRAY_CAT": {
                return new ConcatenationOperation(this.readExpression(), this.readLastArgument());
            }
            case "ARRAY_GET": {
                return new ArrayElementReference(this.readExpression(), this.readLastArgument());
            }
            case "ARRAY_LENGTH": {
                return new CardinalityExpression(this.readSingleArgument(), false);
            }
            case "DECODE": {
                final Expression expression = this.readExpression();
                final boolean b = expression.isConstant() && !expression.getValue(this.session).containsNull();
                SimpleCase.SimpleWhen decodeToWhen = this.decodeToWhen(expression, b, this.readNextArgument(), this.readNextArgument());
                Expression expression2 = null;
                while (this.readIf(109)) {
                    final Expression expression3 = this.readExpression();
                    if (!this.readIf(109)) {
                        expression2 = expression3;
                        break;
                    }
                    final SimpleCase.SimpleWhen decodeToWhen2 = this.decodeToWhen(expression, b, expression3, this.readExpression());
                    decodeToWhen.setWhen(decodeToWhen2);
                    decodeToWhen = decodeToWhen2;
                }
                this.read(106);
                return new SimpleCase(expression, decodeToWhen, expression2);
            }
            case "CASEWHEN": {
                return this.readCompatibilityCase(this.readExpression());
            }
            case "NVL2": {
                return this.readCompatibilityCase(new NullPredicate(this.readExpression(), true, false));
            }
            case "CONVERT": {
                Column column;
                Expression expression4;
                if (this.database.getMode().swapConvertFunctionParameters) {
                    column = this.parseColumnWithType(null);
                    expression4 = this.readNextArgument();
                }
                else {
                    expression4 = this.readExpression();
                    this.read(109);
                    column = this.parseColumnWithType(null);
                }
                this.read(106);
                return new CastSpecification(expression4, column);
            }
            case "IFNULL": {
                return new CoalesceFunction(0, new Expression[] { this.readExpression(), this.readLastArgument() });
            }
            case "NVL": {
                return this.readCoalesceFunction(0);
            }
            case "DATABASE": {
                this.read(106);
                return new CurrentGeneralValueSpecification(0);
            }
            case "CURDATE": {
                return this.readCurrentDateTimeValueFunction(0, true, s);
            }
            case "TODAY": {
                this.read(106);
                return ModeFunction.getCompatibilityDateTimeValueFunction(this.database, "TODAY", -1);
            }
            case "SCHEMA": {
                this.read(106);
                return new CurrentGeneralValueSpecification(3);
            }
            case "SYSTIMESTAMP": {
                int int1 = -1;
                if (!this.readIf(106)) {
                    int1 = this.readInt();
                    if (int1 < 0 || int1 > 9) {
                        throw DbException.get(90151, Integer.toString(int1), "0", "9");
                    }
                    this.read(106);
                }
                return ModeFunction.getCompatibilityDateTimeValueFunction(this.database, "SYSTIMESTAMP", int1);
            }
            case "DAY":
            case "DAY_OF_MONTH":
            case "DAYOFMONTH": {
                return new DateTimeFunction(0, 2, this.readSingleArgument(), null);
            }
            case "DAY_OF_WEEK":
            case "DAYOFWEEK": {
                return new DateTimeFunction(0, 20, this.readSingleArgument(), null);
            }
            case "DAY_OF_YEAR":
            case "DAYOFYEAR": {
                return new DateTimeFunction(0, 16, this.readSingleArgument(), null);
            }
            case "HOUR": {
                return new DateTimeFunction(0, 3, this.readSingleArgument(), null);
            }
            case "ISO_DAY_OF_WEEK": {
                return new DateTimeFunction(0, 17, this.readSingleArgument(), null);
            }
            case "ISO_WEEK": {
                return new DateTimeFunction(0, 18, this.readSingleArgument(), null);
            }
            case "ISO_YEAR": {
                return new DateTimeFunction(0, 19, this.readSingleArgument(), null);
            }
            case "MINUTE": {
                return new DateTimeFunction(0, 4, this.readSingleArgument(), null);
            }
            case "MONTH": {
                return new DateTimeFunction(0, 1, this.readSingleArgument(), null);
            }
            case "QUARTER": {
                return new DateTimeFunction(0, 12, this.readSingleArgument(), null);
            }
            case "SECOND": {
                return new DateTimeFunction(0, 5, this.readSingleArgument(), null);
            }
            case "WEEK": {
                return new DateTimeFunction(0, 21, this.readSingleArgument(), null);
            }
            case "YEAR": {
                return new DateTimeFunction(0, 0, this.readSingleArgument(), null);
            }
            case "CURTIME": {
                return this.readCurrentDateTimeValueFunction(2, true, "CURTIME");
            }
            case "NOW": {
                return this.readCurrentDateTimeValueFunction(4, true, "NOW");
            }
            case "SYSDATE": {
                this.read(106);
                return ModeFunction.getCompatibilityDateTimeValueFunction(this.database, "SYSDATE", -1);
            }
            case "INSTR": {
                return new StringFunction(this.readNextArgument(), this.readExpression(), this.readIfArgument(), 0);
            }
            case "POSITION": {
                final Expression concat = this.readConcat();
                if (!this.readIf(109)) {
                    this.read(41);
                }
                return new StringFunction(concat, this.readSingleArgument(), null, 0);
            }
            case "LCASE": {
                return new StringFunction1(this.readSingleArgument(), 1);
            }
            case "SUBSTR": {
                return this.readSubstringFunction();
            }
            case "LTRIM": {
                return new TrimFunction(this.readExpression(), this.readIfArgument(), 1);
            }
            case "RTRIM": {
                return new TrimFunction(this.readExpression(), this.readIfArgument(), 2);
            }
            case "UCASE": {
                return new StringFunction1(this.readSingleArgument(), 0);
            }
            case "CURRVAL": {
                return this.readCompatibilitySequenceValueFunction(true);
            }
            case "NEXTVAL": {
                return this.readCompatibilitySequenceValueFunction(false);
            }
            default: {
                return null;
            }
        }
    }
    
    private <T extends ExpressionWithVariableParameters> T readParameters(final T t) {
        if (!this.readIf(106)) {
            do {
                t.addParameter(this.readExpression());
            } while (this.readIfMore());
        }
        t.doneWithParameters();
        return t;
    }
    
    private SimpleCase.SimpleWhen decodeToWhen(final Expression expression, final boolean b, Expression expression2, final Expression expression3) {
        if (!b && (!expression2.isConstant() || expression2.getValue(this.session).containsNull())) {
            expression2 = new Comparison(6, expression, expression2, true);
        }
        return new SimpleCase.SimpleWhen(expression2, expression3);
    }
    
    private Expression readCompatibilityCase(final Expression expression) {
        return new SearchedCase(new Expression[] { expression, this.readNextArgument(), this.readLastArgument() });
    }
    
    private Expression readCompatibilitySequenceValueFunction(final boolean b) {
        final Expression expression = this.readExpression();
        final Expression expression2 = this.readIf(109) ? this.readExpression() : null;
        this.read(106);
        return new CompatibilitySequenceValueFunction(expression, expression2, b);
    }
    
    private Expression readBuiltinFunctionIf(final String s) {
        switch (s) {
            case "ABS": {
                return new MathFunction(this.readSingleArgument(), null, 0);
            }
            case "MOD": {
                return new MathFunction(this.readExpression(), this.readLastArgument(), 1);
            }
            case "SIN": {
                return new MathFunction1(this.readSingleArgument(), 0);
            }
            case "COS": {
                return new MathFunction1(this.readSingleArgument(), 1);
            }
            case "TAN": {
                return new MathFunction1(this.readSingleArgument(), 2);
            }
            case "COT": {
                return new MathFunction1(this.readSingleArgument(), 3);
            }
            case "SINH": {
                return new MathFunction1(this.readSingleArgument(), 4);
            }
            case "COSH": {
                return new MathFunction1(this.readSingleArgument(), 5);
            }
            case "TANH": {
                return new MathFunction1(this.readSingleArgument(), 6);
            }
            case "ASIN": {
                return new MathFunction1(this.readSingleArgument(), 7);
            }
            case "ACOS": {
                return new MathFunction1(this.readSingleArgument(), 8);
            }
            case "ATAN": {
                return new MathFunction1(this.readSingleArgument(), 9);
            }
            case "ATAN2": {
                return new MathFunction2(this.readExpression(), this.readLastArgument(), 0);
            }
            case "LOG": {
                final Expression expression = this.readExpression();
                if (this.readIf(109)) {
                    return new MathFunction2(expression, this.readSingleArgument(), 1);
                }
                this.read(106);
                return new MathFunction1(expression, this.database.getMode().logIsLogBase10 ? 10 : 11);
            }
            case "LOG10": {
                return new MathFunction1(this.readSingleArgument(), 10);
            }
            case "LN": {
                return new MathFunction1(this.readSingleArgument(), 11);
            }
            case "EXP": {
                return new MathFunction1(this.readSingleArgument(), 12);
            }
            case "POWER": {
                return new MathFunction2(this.readExpression(), this.readLastArgument(), 2);
            }
            case "SQRT": {
                return new MathFunction1(this.readSingleArgument(), 13);
            }
            case "FLOOR": {
                return new MathFunction(this.readSingleArgument(), null, 2);
            }
            case "CEIL":
            case "CEILING": {
                return new MathFunction(this.readSingleArgument(), null, 3);
            }
            case "ROUND": {
                return new MathFunction(this.readExpression(), this.readIfArgument(), 4);
            }
            case "ROUNDMAGIC": {
                return new MathFunction(this.readSingleArgument(), null, 5);
            }
            case "SIGN": {
                return new MathFunction(this.readSingleArgument(), null, 6);
            }
            case "TRUNC":
            case "TRUNCATE": {
                return new MathFunction(this.readExpression(), this.readIfArgument(), 7);
            }
            case "DEGREES": {
                return new MathFunction1(this.readSingleArgument(), 14);
            }
            case "RADIANS": {
                return new MathFunction1(this.readSingleArgument(), 15);
            }
            case "BITAND": {
                return new BitFunction(this.readExpression(), this.readLastArgument(), 0);
            }
            case "BITOR": {
                return new BitFunction(this.readExpression(), this.readLastArgument(), 1);
            }
            case "BITXOR": {
                return new BitFunction(this.readExpression(), this.readLastArgument(), 2);
            }
            case "BITNOT": {
                return new BitFunction(this.readSingleArgument(), null, 3);
            }
            case "BITNAND": {
                return new BitFunction(this.readExpression(), this.readLastArgument(), 4);
            }
            case "BITNOR": {
                return new BitFunction(this.readExpression(), this.readLastArgument(), 5);
            }
            case "BITXNOR": {
                return new BitFunction(this.readExpression(), this.readLastArgument(), 6);
            }
            case "BITGET": {
                return new BitFunction(this.readExpression(), this.readLastArgument(), 7);
            }
            case "BITCOUNT": {
                return new BitFunction(this.readSingleArgument(), null, 8);
            }
            case "LSHIFT": {
                return new BitFunction(this.readExpression(), this.readLastArgument(), 9);
            }
            case "RSHIFT": {
                return new BitFunction(this.readExpression(), this.readLastArgument(), 10);
            }
            case "ULSHIFT": {
                return new BitFunction(this.readExpression(), this.readLastArgument(), 11);
            }
            case "URSHIFT": {
                return new BitFunction(this.readExpression(), this.readLastArgument(), 12);
            }
            case "ROTATELEFT": {
                return new BitFunction(this.readExpression(), this.readLastArgument(), 13);
            }
            case "ROTATERIGHT": {
                return new BitFunction(this.readExpression(), this.readLastArgument(), 14);
            }
            case "EXTRACT": {
                final int dateTimeField = this.readDateTimeField();
                this.read(35);
                return new DateTimeFunction(0, dateTimeField, this.readSingleArgument(), null);
            }
            case "DATE_TRUNC": {
                return new DateTimeFunction(1, this.readDateTimeField(), this.readLastArgument(), null);
            }
            case "DATEADD":
            case "TIMESTAMPADD": {
                return new DateTimeFunction(2, this.readDateTimeField(), this.readNextArgument(), this.readLastArgument());
            }
            case "DATEDIFF":
            case "TIMESTAMPDIFF": {
                return new DateTimeFunction(3, this.readDateTimeField(), this.readNextArgument(), this.readLastArgument());
            }
            case "FORMATDATETIME": {
                return this.readDateTimeFormatFunction(0);
            }
            case "PARSEDATETIME": {
                return this.readDateTimeFormatFunction(1);
            }
            case "DAYNAME": {
                return new DayMonthNameFunction(this.readSingleArgument(), 0);
            }
            case "MONTHNAME": {
                return new DayMonthNameFunction(this.readSingleArgument(), 1);
            }
            case "CARDINALITY": {
                return new CardinalityExpression(this.readSingleArgument(), false);
            }
            case "ARRAY_MAX_CARDINALITY": {
                return new CardinalityExpression(this.readSingleArgument(), true);
            }
            case "LOCATE": {
                return new StringFunction(this.readExpression(), this.readNextArgument(), this.readIfArgument(), 0);
            }
            case "INSERT": {
                return new StringFunction(this.readExpression(), this.readNextArgument(), this.readNextArgument(), this.readLastArgument(), 1);
            }
            case "REPLACE": {
                return new StringFunction(this.readExpression(), this.readNextArgument(), this.readIfArgument(), 2);
            }
            case "LPAD": {
                return new StringFunction(this.readExpression(), this.readNextArgument(), this.readIfArgument(), 3);
            }
            case "RPAD": {
                return new StringFunction(this.readExpression(), this.readNextArgument(), this.readIfArgument(), 4);
            }
            case "TRANSLATE": {
                return new StringFunction(this.readExpression(), this.readNextArgument(), this.readLastArgument(), 5);
            }
            case "UPPER": {
                return new StringFunction1(this.readSingleArgument(), 0);
            }
            case "LOWER": {
                return new StringFunction1(this.readSingleArgument(), 1);
            }
            case "ASCII": {
                return new StringFunction1(this.readSingleArgument(), 2);
            }
            case "CHAR":
            case "CHR": {
                return new StringFunction1(this.readSingleArgument(), 3);
            }
            case "STRINGENCODE": {
                return new StringFunction1(this.readSingleArgument(), 4);
            }
            case "STRINGDECODE": {
                return new StringFunction1(this.readSingleArgument(), 5);
            }
            case "STRINGTOUTF8": {
                return new StringFunction1(this.readSingleArgument(), 6);
            }
            case "UTF8TOSTRING": {
                return new StringFunction1(this.readSingleArgument(), 7);
            }
            case "HEXTORAW": {
                return new StringFunction1(this.readSingleArgument(), 8);
            }
            case "RAWTOHEX": {
                return new StringFunction1(this.readSingleArgument(), 9);
            }
            case "SPACE": {
                return new StringFunction1(this.readSingleArgument(), 10);
            }
            case "QUOTE_IDENT": {
                return new StringFunction1(this.readSingleArgument(), 11);
            }
            case "SUBSTRING": {
                return this.readSubstringFunction();
            }
            case "TO_CHAR": {
                final Expression expression2 = this.readExpression();
                Expression expression3;
                Expression expression4;
                if (this.readIf(109)) {
                    expression3 = this.readExpression();
                    expression4 = (this.readIf(109) ? this.readExpression() : null);
                }
                else {
                    expression3 = (expression4 = null);
                }
                this.read(106);
                return new ToCharFunction(expression2, expression3, expression4);
            }
            case "REPEAT": {
                return new StringFunction2(this.readExpression(), this.readLastArgument(), 2);
            }
            case "CHAR_LENGTH":
            case "CHARACTER_LENGTH":
            case "LENGTH": {
                return new LengthFunction(this.readIfSingleArgument(), 0);
            }
            case "OCTET_LENGTH": {
                return new LengthFunction(this.readIfSingleArgument(), 1);
            }
            case "BIT_LENGTH": {
                return new LengthFunction(this.readIfSingleArgument(), 2);
            }
            case "TRIM": {
                return this.readTrimFunction();
            }
            case "REGEXP_LIKE": {
                return this.readParameters(new RegexpFunction(0));
            }
            case "REGEXP_REPLACE": {
                return this.readParameters(new RegexpFunction(1));
            }
            case "REGEXP_SUBSTR": {
                return this.readParameters(new RegexpFunction(2));
            }
            case "XMLATTR": {
                return this.readParameters(new XMLFunction(0));
            }
            case "XMLCDATA": {
                return this.readParameters(new XMLFunction(1));
            }
            case "XMLCOMMENT": {
                return this.readParameters(new XMLFunction(2));
            }
            case "XMLNODE": {
                return this.readParameters(new XMLFunction(3));
            }
            case "XMLSTARTDOC": {
                return this.readParameters(new XMLFunction(4));
            }
            case "XMLTEXT": {
                return this.readParameters(new XMLFunction(5));
            }
            case "TRIM_ARRAY": {
                return new ArrayFunction(this.readExpression(), this.readLastArgument(), null, 0);
            }
            case "ARRAY_CONTAINS": {
                return new ArrayFunction(this.readExpression(), this.readLastArgument(), null, 1);
            }
            case "ARRAY_SLICE": {
                return new ArrayFunction(this.readExpression(), this.readNextArgument(), this.readLastArgument(), 2);
            }
            case "COMPRESS": {
                return new CompressFunction(this.readExpression(), this.readIfArgument(), 0);
            }
            case "EXPAND": {
                return new CompressFunction(this.readSingleArgument(), null, 1);
            }
            case "SOUNDEX": {
                return new SoundexFunction(this.readSingleArgument(), null, 0);
            }
            case "DIFFERENCE": {
                return new SoundexFunction(this.readExpression(), this.readLastArgument(), 1);
            }
            case "JSON_OBJECT": {
                final JsonConstructorFunction jsonConstructorFunction = new JsonConstructorFunction(false);
                if (this.currentTokenType != 106 && !this.readJsonObjectFunctionFlags(jsonConstructorFunction, false)) {
                    do {
                        final boolean if1 = this.readIf(47);
                        jsonConstructorFunction.addParameter(this.readExpression());
                        if (if1) {
                            this.read(84);
                        }
                        else if (!this.readIf(84)) {
                            this.read(116);
                        }
                        jsonConstructorFunction.addParameter(this.readExpression());
                    } while (this.readIf(109));
                    this.readJsonObjectFunctionFlags(jsonConstructorFunction, false);
                }
                this.read(106);
                jsonConstructorFunction.doneWithParameters();
                return jsonConstructorFunction;
            }
            case "JSON_ARRAY": {
                final JsonConstructorFunction jsonConstructorFunction2 = new JsonConstructorFunction(true);
                jsonConstructorFunction2.setFlags(1);
                if (this.currentTokenType != 106 && !this.readJsonObjectFunctionFlags(jsonConstructorFunction2, true)) {
                    do {
                        jsonConstructorFunction2.addParameter(this.readExpression());
                    } while (this.readIf(109));
                    this.readJsonObjectFunctionFlags(jsonConstructorFunction2, true);
                }
                this.read(106);
                jsonConstructorFunction2.doneWithParameters();
                return jsonConstructorFunction2;
            }
            case "ENCRYPT": {
                return new CryptFunction(this.readExpression(), this.readNextArgument(), this.readLastArgument(), 0);
            }
            case "DECRYPT": {
                return new CryptFunction(this.readExpression(), this.readNextArgument(), this.readLastArgument(), 1);
            }
            case "COALESCE": {
                return this.readCoalesceFunction(0);
            }
            case "GREATEST": {
                return this.readCoalesceFunction(1);
            }
            case "LEAST": {
                return this.readCoalesceFunction(2);
            }
            case "NULLIF": {
                return new NullIfFunction(this.readExpression(), this.readLastArgument());
            }
            case "CONCAT": {
                return this.readConcatFunction(0);
            }
            case "CONCAT_WS": {
                return this.readConcatFunction(1);
            }
            case "HASH": {
                return new HashFunction(this.readExpression(), this.readNextArgument(), this.readIfArgument(), 0);
            }
            case "ORA_HASH": {
                final Expression expression5 = this.readExpression();
                if (this.readIfMore()) {
                    return new HashFunction(expression5, this.readExpression(), this.readIfArgument(), 1);
                }
                return new HashFunction(expression5, 1);
            }
            case "RAND":
            case "RANDOM": {
                return new RandFunction(this.readIfSingleArgument(), 0);
            }
            case "SECURE_RAND": {
                return new RandFunction(this.readSingleArgument(), 1);
            }
            case "RANDOM_UUID":
            case "UUID": {
                this.read(106);
                return new RandFunction(null, 2);
            }
            case "ABORT_SESSION": {
                return new SessionControlFunction(this.readIfSingleArgument(), 0);
            }
            case "CANCEL_SESSION": {
                return new SessionControlFunction(this.readIfSingleArgument(), 1);
            }
            case "AUTOCOMMIT": {
                this.read(106);
                return new SysInfoFunction(0);
            }
            case "DATABASE_PATH": {
                this.read(106);
                return new SysInfoFunction(1);
            }
            case "H2VERSION": {
                this.read(106);
                return new SysInfoFunction(2);
            }
            case "LOCK_MODE": {
                this.read(106);
                return new SysInfoFunction(3);
            }
            case "LOCK_TIMEOUT": {
                this.read(106);
                return new SysInfoFunction(4);
            }
            case "MEMORY_FREE": {
                this.read(106);
                return new SysInfoFunction(5);
            }
            case "MEMORY_USED": {
                this.read(106);
                return new SysInfoFunction(6);
            }
            case "READONLY": {
                this.read(106);
                return new SysInfoFunction(7);
            }
            case "SESSION_ID": {
                this.read(106);
                return new SysInfoFunction(8);
            }
            case "TRANSACTION_ID": {
                this.read(106);
                return new SysInfoFunction(9);
            }
            case "DISK_SPACE_USED": {
                return new TableInfoFunction(this.readIfSingleArgument(), null, 0);
            }
            case "ESTIMATED_ENVELOPE": {
                return new TableInfoFunction(this.readExpression(), this.readLastArgument(), 1);
            }
            case "FILE_READ": {
                return new FileFunction(this.readExpression(), this.readIfArgument(), 0);
            }
            case "FILE_WRITE": {
                return new FileFunction(this.readExpression(), this.readLastArgument(), 1);
            }
            case "DATA_TYPE_SQL": {
                return new DataTypeSQLFunction(this.readExpression(), this.readNextArgument(), this.readNextArgument(), this.readLastArgument());
            }
            case "DB_OBJECT_ID": {
                return new DBObjectFunction(this.readExpression(), this.readNextArgument(), this.readIfArgument(), 0);
            }
            case "DB_OBJECT_SQL": {
                return new DBObjectFunction(this.readExpression(), this.readNextArgument(), this.readIfArgument(), 1);
            }
            case "CSVWRITE": {
                return this.readParameters(new CSVWriteFunction());
            }
            case "SIGNAL": {
                return new SignalFunction(this.readExpression(), this.readLastArgument());
            }
            case "TRUNCATE_VALUE": {
                return new TruncateValueFunction(this.readExpression(), this.readNextArgument(), this.readLastArgument());
            }
            case "ZERO": {
                this.read(106);
                return ValueExpression.get(ValueInteger.get(0));
            }
            case "PI": {
                this.read(106);
                return ValueExpression.get(ValueDouble.get(3.141592653589793));
            }
            default: {
                final ModeFunction function = ModeFunction.getFunction(this.database, s);
                return (function != null) ? ((Expression)this.readParameters(function)) : null;
            }
        }
    }
    
    private Expression readDateTimeFormatFunction(final int n) {
        final DateTimeFormatFunction dateTimeFormatFunction = new DateTimeFormatFunction(n);
        dateTimeFormatFunction.addParameter(this.readExpression());
        this.read(109);
        dateTimeFormatFunction.addParameter(this.readExpression());
        if (this.readIf(109)) {
            dateTimeFormatFunction.addParameter(this.readExpression());
            if (this.readIf(109)) {
                dateTimeFormatFunction.addParameter(this.readExpression());
            }
        }
        this.read(106);
        dateTimeFormatFunction.doneWithParameters();
        return dateTimeFormatFunction;
    }
    
    private Expression readTrimFunction() {
        int n;
        boolean if1;
        if (this.readIf("LEADING")) {
            n = 1;
            if1 = true;
        }
        else if (this.readIf("TRAILING")) {
            n = 2;
            if1 = true;
        }
        else {
            if1 = this.readIf("BOTH");
            n = 3;
        }
        Expression expression = null;
        Expression expression2;
        if (if1) {
            if (!this.readIf(35)) {
                expression = this.readExpression();
                this.read(35);
            }
            expression2 = this.readExpression();
        }
        else if (this.readIf(35)) {
            expression2 = this.readExpression();
        }
        else {
            expression2 = this.readExpression();
            if (this.readIf(35)) {
                expression = expression2;
                expression2 = this.readExpression();
            }
            else if (this.readIf(109)) {
                expression = this.readExpression();
            }
        }
        this.read(106);
        return new TrimFunction(expression2, expression, n);
    }
    
    private ArrayTableFunction readUnnestFunction() {
        final ArrayTableFunction arrayTableFunction = new ArrayTableFunction(0);
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        if (!this.readIf(106)) {
            int n = 0;
            do {
                Expression expression = this.readExpression();
                TypeInfo type_NULL = TypeInfo.TYPE_NULL;
                if (expression.isConstant()) {
                    expression = expression.optimize(this.session);
                    final TypeInfo type = expression.getType();
                    if (type.getValueType() == 40) {
                        type_NULL = (TypeInfo)type.getExtTypeInfo();
                    }
                }
                arrayTableFunction.addParameter(expression);
                smallArrayList.add(new Column("C" + ++n, type_NULL));
            } while (this.readIfMore());
        }
        if (this.readIf(89, "ORDINALITY")) {
            smallArrayList.add(new Column("NORD", TypeInfo.TYPE_INTEGER));
        }
        arrayTableFunction.setColumns((ArrayList<Column>)smallArrayList);
        arrayTableFunction.doneWithParameters();
        return arrayTableFunction;
    }
    
    private ArrayTableFunction readTableFunction(final int n) {
        final ArrayTableFunction arrayTableFunction = new ArrayTableFunction(n);
        final ArrayList<Object> smallArrayList = (ArrayList<Object>)Utils.newSmallArrayList();
        do {
            smallArrayList.add(this.parseColumnWithType(this.readIdentifier()));
            this.read(95);
            arrayTableFunction.addParameter(this.readExpression());
        } while (this.readIfMore());
        arrayTableFunction.setColumns((ArrayList<Column>)smallArrayList);
        arrayTableFunction.doneWithParameters();
        return arrayTableFunction;
    }
    
    private Expression readSingleArgument() {
        final Expression expression = this.readExpression();
        this.read(106);
        return expression;
    }
    
    private Expression readNextArgument() {
        this.read(109);
        return this.readExpression();
    }
    
    private Expression readLastArgument() {
        this.read(109);
        final Expression expression = this.readExpression();
        this.read(106);
        return expression;
    }
    
    private Expression readIfSingleArgument() {
        Expression expression;
        if (this.readIf(106)) {
            expression = null;
        }
        else {
            expression = this.readExpression();
            this.read(106);
        }
        return expression;
    }
    
    private Expression readIfArgument() {
        final Expression expression = this.readIf(109) ? this.readExpression() : null;
        this.read(106);
        return expression;
    }
    
    private Expression readCoalesceFunction(final int n) {
        final CoalesceFunction coalesceFunction = new CoalesceFunction(n);
        coalesceFunction.addParameter(this.readExpression());
        while (this.readIfMore()) {
            coalesceFunction.addParameter(this.readExpression());
        }
        coalesceFunction.doneWithParameters();
        return coalesceFunction;
    }
    
    private Expression readConcatFunction(final int n) {
        final ConcatFunction concatFunction = new ConcatFunction(n);
        concatFunction.addParameter(this.readExpression());
        concatFunction.addParameter(this.readNextArgument());
        if (n == 1) {
            concatFunction.addParameter(this.readNextArgument());
        }
        while (this.readIfMore()) {
            concatFunction.addParameter(this.readExpression());
        }
        concatFunction.doneWithParameters();
        return concatFunction;
    }
    
    private Expression readSubstringFunction() {
        final SubstringFunction substringFunction = new SubstringFunction();
        substringFunction.addParameter(this.readExpression());
        if (this.readIf(35)) {
            substringFunction.addParameter(this.readExpression());
            if (this.readIf(33)) {
                substringFunction.addParameter(this.readExpression());
            }
        }
        else if (this.readIf(33)) {
            substringFunction.addParameter(ValueExpression.get(ValueInteger.get(1)));
            substringFunction.addParameter(this.readExpression());
        }
        else {
            this.read(109);
            substringFunction.addParameter(this.readExpression());
            if (this.readIf(109)) {
                substringFunction.addParameter(this.readExpression());
            }
        }
        this.read(106);
        substringFunction.doneWithParameters();
        return substringFunction;
    }
    
    private int readDateTimeField() {
        int n = -1;
        switch (this.currentTokenType) {
            case 2: {
                if (!this.token.isQuoted()) {
                    n = DateTimeFunction.getField(this.currentToken);
                    break;
                }
                break;
            }
            case 94: {
                if (this.token.value(this.session).getValueType() == 2) {
                    n = DateTimeFunction.getField(this.token.value(this.session).getString());
                    break;
                }
                break;
            }
            case 90: {
                n = 0;
                break;
            }
            case 55: {
                n = 1;
                break;
            }
            case 24: {
                n = 2;
                break;
            }
            case 39: {
                n = 3;
                break;
            }
            case 54: {
                n = 4;
                break;
            }
            case 68: {
                n = 5;
                break;
            }
        }
        if (n < 0) {
            this.addExpected("date-time field");
            throw this.getSyntaxError();
        }
        this.read();
        return n;
    }
    
    private WindowFunction readWindowFunction(final String s) {
        final WindowFunctionType value = WindowFunctionType.get(s);
        if (value == null) {
            return null;
        }
        if (this.currentSelect == null) {
            throw this.getSyntaxError();
        }
        final int minArgumentCount = WindowFunction.getMinArgumentCount(value);
        Expression[] original = null;
        if (minArgumentCount > 0) {
            final int maxArgumentCount = WindowFunction.getMaxArgumentCount(value);
            original = new Expression[maxArgumentCount];
            if (minArgumentCount == maxArgumentCount) {
                for (int i = 0; i < minArgumentCount; ++i) {
                    if (i > 0) {
                        this.read(109);
                    }
                    original[i] = this.readExpression();
                }
            }
            else {
                int newLength;
                for (newLength = 0; newLength < maxArgumentCount && (newLength <= 0 || this.readIf(109)); ++newLength) {
                    original[newLength] = this.readExpression();
                }
                if (newLength < minArgumentCount) {
                    throw this.getSyntaxError();
                }
                if (newLength != maxArgumentCount) {
                    original = Arrays.copyOf(original, newLength);
                }
            }
        }
        this.read(106);
        final WindowFunction windowFunction = new WindowFunction(value, this.currentSelect, original);
        switch (value) {
            case NTH_VALUE: {
                this.readFromFirstOrLast(windowFunction);
            }
            case LEAD:
            case LAG:
            case FIRST_VALUE:
            case LAST_VALUE: {
                this.readRespectOrIgnoreNulls(windowFunction);
                break;
            }
        }
        this.readOver(windowFunction);
        return windowFunction;
    }
    
    private void readFromFirstOrLast(final WindowFunction windowFunction) {
        if (this.readIf(35, "LAST")) {
            windowFunction.setFromLast(true);
        }
        else {
            this.readIf(35, "FIRST");
        }
    }
    
    private void readRespectOrIgnoreNulls(final WindowFunction windowFunction) {
        if (this.readIf("IGNORE", "NULLS")) {
            windowFunction.setIgnoreNulls(true);
        }
        else {
            this.readIf("RESPECT", "NULLS");
        }
    }
    
    private boolean readJsonObjectFunctionFlags(final ExpressionWithFlags expressionWithFlags, final boolean b) {
        boolean b2 = false;
        int flags = expressionWithFlags.getFlags();
        if (this.readIf(58, 60, 58)) {
            flags &= 0xFFFFFFFE;
            b2 = true;
        }
        else if (this.readIf("ABSENT", 60, 58)) {
            flags |= 0x1;
            b2 = true;
        }
        if (!b) {
            if (this.readIf(89, 80, "KEYS")) {
                flags |= 0x2;
                b2 = true;
            }
            else if (this.readIf("WITHOUT", 80, "KEYS")) {
                flags &= 0xFFFFFFFD;
                b2 = true;
            }
        }
        if (b2) {
            expressionWithFlags.setFlags(flags);
        }
        return b2;
    }
    
    private Expression readKeywordCompatibilityFunctionOrColumn() {
        final boolean b = this.nonKeywords != null && this.nonKeywords.get(this.currentTokenType);
        final String currentToken = this.currentToken;
        this.read();
        if (this.readIf(105)) {
            return this.readCompatibilityFunction(this.upperName(currentToken));
        }
        if (b) {
            return this.readIf(110) ? this.readTermObjectDot(currentToken) : new ExpressionColumn(this.database, null, null, currentToken);
        }
        throw this.getSyntaxError();
    }
    
    private Expression readCurrentDateTimeValueFunction(final int n, final boolean b, final String s) {
        int int1 = -1;
        if (b) {
            if (n != 0 && this.currentTokenType != 106) {
                int1 = this.readInt();
                if (int1 < 0 || int1 > 9) {
                    throw DbException.get(90151, Integer.toString(int1), "0", "9");
                }
            }
            this.read(106);
        }
        if (this.database.isAllowBuiltinAliasOverride()) {
            final FunctionAlias function = this.database.getSchema(this.session.getCurrentSchemaName()).findFunction((s != null) ? s : CurrentDateTimeValueFunction.getName(n));
            if (function != null) {
                return new JavaFunction(function, (int1 >= 0) ? new Expression[] { ValueExpression.get(ValueInteger.get(int1)) } : new Expression[0]);
            }
        }
        return new CurrentDateTimeValueFunction(n, int1);
    }
    
    private Expression readIfWildcardRowidOrSequencePseudoColumn(final String s, final String s2) {
        if (this.readIf(108)) {
            return this.parseWildcard(s, s2);
        }
        if (this.readIf(91)) {
            return new ExpressionColumn(this.database, s, s2);
        }
        if (this.database.getMode().nextvalAndCurrvalPseudoColumns) {
            return this.readIfSequencePseudoColumn(s, s2);
        }
        return null;
    }
    
    private Wildcard parseWildcard(final String s, final String s2) {
        final Wildcard wildcard = new Wildcard(s, s2);
        if (this.readIf(29, 105)) {
            final ArrayList<Object> smallArrayList = (ArrayList<Object>)Utils.newSmallArrayList();
            do {
                String s3 = null;
                String s4 = null;
                String s5 = this.readIdentifier();
                if (this.readIf(110)) {
                    s4 = s5;
                    s5 = this.readIdentifier();
                    if (this.readIf(110)) {
                        s3 = s4;
                        s4 = s5;
                        s5 = this.readIdentifier();
                        if (this.readIf(110)) {
                            this.checkDatabaseName(s3);
                            s3 = s4;
                            s4 = s5;
                            s5 = this.readIdentifier();
                        }
                    }
                }
                smallArrayList.add(new ExpressionColumn(this.database, s3, s4, s5));
            } while (this.readIfMore());
            wildcard.setExceptColumns((ArrayList<ExpressionColumn>)smallArrayList);
        }
        return wildcard;
    }
    
    private SequenceValue readIfSequencePseudoColumn(String currentSchemaName, final String s) {
        if (currentSchemaName == null) {
            currentSchemaName = this.session.getCurrentSchemaName();
        }
        if (this.isToken("NEXTVAL")) {
            final Sequence sequence = this.findSequence(currentSchemaName, s);
            if (sequence != null) {
                this.read();
                return new SequenceValue(sequence, this.getCurrentPreparedOrSelect());
            }
        }
        else if (this.isToken("CURRVAL")) {
            final Sequence sequence2 = this.findSequence(currentSchemaName, s);
            if (sequence2 != null) {
                this.read();
                return new SequenceValue(sequence2);
            }
        }
        return null;
    }
    
    private Expression readTermObjectDot(String s) {
        final Expression ifWildcardRowidOrSequencePseudoColumn = this.readIfWildcardRowidOrSequencePseudoColumn(null, s);
        if (ifWildcardRowidOrSequencePseudoColumn != null) {
            return ifWildcardRowidOrSequencePseudoColumn;
        }
        final String identifier = this.readIdentifier();
        if (this.readIf(105)) {
            return this.readFunction(this.database.getSchema(s), identifier);
        }
        if (!this.readIf(110)) {
            return new ExpressionColumn(this.database, null, s, identifier);
        }
        String s2 = s;
        s = identifier;
        final Expression ifWildcardRowidOrSequencePseudoColumn2 = this.readIfWildcardRowidOrSequencePseudoColumn(s2, s);
        if (ifWildcardRowidOrSequencePseudoColumn2 != null) {
            return ifWildcardRowidOrSequencePseudoColumn2;
        }
        String s3 = this.readIdentifier();
        if (this.readIf(105)) {
            this.checkDatabaseName(s2);
            return this.readFunction(this.database.getSchema(s), s3);
        }
        if (this.readIf(110)) {
            this.checkDatabaseName(s2);
            s2 = s;
            s = s3;
            final Expression ifWildcardRowidOrSequencePseudoColumn3 = this.readIfWildcardRowidOrSequencePseudoColumn(s2, s);
            if (ifWildcardRowidOrSequencePseudoColumn3 != null) {
                return ifWildcardRowidOrSequencePseudoColumn3;
            }
            s3 = this.readIdentifier();
        }
        return new ExpressionColumn(this.database, s2, s, s3);
    }
    
    private void checkDatabaseName(final String s) {
        if (!this.database.getIgnoreCatalogs() && !this.equalsToken(this.database.getShortName(), s)) {
            throw DbException.get(90013, s);
        }
    }
    
    private Parameter readParameter() {
        final int n = ((Token.ParameterToken)this.token).index() - 1;
        this.read();
        this.usedParameters.set(n);
        return this.parameters.get(n);
    }
    
    private BitSet initParametersScope() {
        final BitSet usedParameters = this.usedParameters;
        this.usedParameters = new BitSet();
        return usedParameters;
    }
    
    private ArrayList<Parameter> getUsedParameters(final BitSet usedParameters) {
        final BitSet usedParameters2 = this.usedParameters;
        final int cardinality = usedParameters2.cardinality();
        final ArrayList list = new ArrayList<Parameter>(cardinality);
        if (cardinality > 0) {
            int nextSetBit = -1;
            while ((nextSetBit = usedParameters2.nextSetBit(nextSetBit + 1)) >= 0) {
                list.add(this.parameters.get(nextSetBit));
            }
        }
        usedParameters.or(usedParameters2);
        this.usedParameters = usedParameters;
        return (ArrayList<Parameter>)list;
    }
    
    private Expression readTerm() {
        Expression colonColonAfterTerm = (this.currentTokenType == 2) ? this.readTermWithIdentifier() : this.readTermWithoutIdentifier();
        if (this.readIf(117)) {
            colonColonAfterTerm = new ArrayElementReference(colonColonAfterTerm, this.readExpression());
            this.read(118);
        }
        if (this.readIf(120)) {
            colonColonAfterTerm = this.readColonColonAfterTerm(colonColonAfterTerm);
        }
        while (true) {
            final TypeInfo intervalQualifier = this.readIntervalQualifier();
            if (intervalQualifier != null) {
                colonColonAfterTerm = new CastSpecification(colonColonAfterTerm, intervalQualifier);
            }
            final int tokenIndex = this.tokenIndex;
            if (this.readIf("AT")) {
                if (this.readIf("TIME")) {
                    this.read("ZONE");
                    colonColonAfterTerm = new TimeZoneOperation(colonColonAfterTerm, this.readExpression());
                }
                else {
                    if (!this.readIf("LOCAL")) {
                        this.setTokenIndex(tokenIndex);
                        break;
                    }
                    colonColonAfterTerm = new TimeZoneOperation(colonColonAfterTerm, null);
                }
            }
            else {
                if (!this.readIf("FORMAT")) {
                    break;
                }
                if (!this.readIf("JSON")) {
                    this.setTokenIndex(tokenIndex);
                    break;
                }
                colonColonAfterTerm = new Format(colonColonAfterTerm, Format.FormatEnum.JSON);
            }
        }
        return colonColonAfterTerm;
    }
    
    private Expression readTermWithoutIdentifier() {
        switch (this.currentTokenType) {
            case 101: {
                this.read();
                Expression e = new Variable(this.session, this.readIdentifier());
                if (this.readIf(121)) {
                    e = new SetFunction(e, this.readExpression());
                    return e;
                }
                return e;
            }
            case 92: {
                return this.readParameter();
            }
            case 69:
            case 75:
            case 89: {
                return new Subquery(this.parseQuery());
            }
            case 102: {
                this.read();
                if (this.currentTokenType == 94) {
                    Expression e = ValueExpression.get(this.token.value(this.session).negate());
                    final int valueType = e.getType().getValueType();
                    if (valueType == 12 && e.getValue(this.session).getLong() == -2147483648L) {
                        e = ValueExpression.get(ValueInteger.get(Integer.MIN_VALUE));
                    }
                    else if (valueType == 13 && e.getValue(this.session).getBigDecimal().compareTo(Value.MIN_LONG_DECIMAL) == 0) {
                        e = ValueExpression.get(ValueBigint.MIN);
                    }
                    this.read();
                    return e;
                }
                return new UnaryOperation(this.readTerm());
            }
            case 103: {
                this.read();
                return this.readTerm();
            }
            case 105: {
                this.read();
                Expression e;
                if (this.readIf(106)) {
                    e = ValueExpression.get(ValueRow.EMPTY);
                }
                else if (this.isQuery()) {
                    e = new Subquery(this.parseQuery());
                    this.read(106);
                }
                else {
                    e = this.readExpression();
                    if (this.readIfMore()) {
                        final ArrayList<Object> smallArrayList = (ArrayList<Object>)Utils.newSmallArrayList();
                        smallArrayList.add(e);
                        do {
                            smallArrayList.add(this.readExpression());
                        } while (this.readIfMore());
                        e = new ExpressionList(smallArrayList.toArray(new Expression[0]), false);
                    }
                    else if (e instanceof BinaryOperation) {
                        final BinaryOperation binaryOperation = (BinaryOperation)e;
                        if (binaryOperation.getOperationType() == BinaryOperation.OpType.MINUS) {
                            final TypeInfo intervalQualifier = this.readIntervalQualifier();
                            if (intervalQualifier != null) {
                                binaryOperation.setForcedType(intervalQualifier);
                            }
                        }
                    }
                }
                if (this.readIf(110)) {
                    e = new FieldReference(e, this.readIdentifier());
                    return e;
                }
                return e;
            }
            case 6: {
                this.read();
                if (!this.readIf(117)) {
                    this.read(105);
                    final Query query = this.parseQuery();
                    this.read(106);
                    return new ArrayConstructorByQuery(query);
                }
                if (this.readIf(118)) {
                    return ValueExpression.get(ValueArray.EMPTY);
                }
                final ArrayList<Object> smallArrayList2 = Utils.newSmallArrayList();
                do {
                    smallArrayList2.add(this.readExpression());
                } while (this.readIf(109));
                this.read(118);
                return new ExpressionList(smallArrayList2.toArray(new Expression[0]), true);
            }
            case 44: {
                this.read();
                return this.readInterval();
            }
            case 66: {
                if (!this.readIf(66, 105)) {
                    return this.readTermWithIdentifier();
                }
                if (this.readIf(106)) {
                    return ValueExpression.get(ValueRow.EMPTY);
                }
                final ArrayList<Object> smallArrayList3 = Utils.newSmallArrayList();
                do {
                    smallArrayList3.add(this.readExpression());
                } while (this.readIfMore());
                return new ExpressionList(smallArrayList3.toArray(new Expression[0]), false);
            }
            case 77: {
                this.read();
                return ValueExpression.TRUE;
            }
            case 31: {
                this.read();
                return ValueExpression.FALSE;
            }
            case 81: {
                this.read();
                return TypedValueExpression.UNKNOWN;
            }
            case 67: {
                this.read();
                if (this.readIf(105)) {
                    this.read(106);
                }
                if (this.currentSelect == null && this.currentPrepared == null) {
                    throw this.getSyntaxError();
                }
                return new Rownum(this.getCurrentPreparedOrSelect());
            }
            case 58: {
                this.read();
                return ValueExpression.NULL;
            }
            case 91: {
                this.read();
                return new ExpressionColumn(this.database, null, null);
            }
            case 94: {
                final Expression e = ValueExpression.get(this.token.value(this.session));
                this.read();
                return e;
            }
            case 85: {
                if (this.database.getMode().onDuplicateKeyUpdate) {
                    if (this.currentPrepared instanceof Insert) {
                        return this.readOnDuplicateKeyValues(((Insert)this.currentPrepared).getTable(), null);
                    }
                    if (this.currentPrepared instanceof Update) {
                        final Update update = (Update)this.currentPrepared;
                        return this.readOnDuplicateKeyValues(update.getTable(), update);
                    }
                }
                return new Subquery(this.parseQuery());
            }
            case 11: {
                this.read();
                return this.readCase();
            }
            case 12: {
                this.read();
                this.read(105);
                final Expression expression = this.readExpression();
                this.read(7);
                final Column columnWithType = this.parseColumnWithType(null);
                this.read(106);
                return new CastSpecification(expression, columnWithType);
            }
            case 16: {
                return this.readCurrentGeneralValueSpecification(0);
            }
            case 17: {
                this.read();
                return this.readCurrentDateTimeValueFunction(0, this.readIf(105), null);
            }
            case 18: {
                return this.readCurrentGeneralValueSpecification(1);
            }
            case 19: {
                return this.readCurrentGeneralValueSpecification(2);
            }
            case 20: {
                return this.readCurrentGeneralValueSpecification(3);
            }
            case 21: {
                this.read();
                return this.readCurrentDateTimeValueFunction(1, this.readIf(105), null);
            }
            case 22: {
                this.read();
                return this.readCurrentDateTimeValueFunction(3, this.readIf(105), null);
            }
            case 23:
            case 82: {
                return this.readCurrentGeneralValueSpecification(4);
            }
            case 70: {
                return this.readCurrentGeneralValueSpecification(5);
            }
            case 74: {
                return this.readCurrentGeneralValueSpecification(6);
            }
            case 5:
            case 72: {
                this.read();
                this.read(105);
                return this.readAggregate(AggregateType.ANY, "ANY");
            }
            case 24:
            case 39:
            case 54:
            case 55:
            case 68:
            case 90: {
                return this.readKeywordCompatibilityFunctionOrColumn();
            }
            case 48: {
                Expression e = this.readColumnIfNotFunction();
                if (e == null) {
                    e = new StringFunction2(this.readExpression(), this.readLastArgument(), 0);
                    return e;
                }
                return e;
            }
            case 51: {
                this.read();
                return this.readCurrentDateTimeValueFunction(2, this.readIf(105), null);
            }
            case 52: {
                this.read();
                return this.readCurrentDateTimeValueFunction(4, this.readIf(105), null);
            }
            case 65: {
                Expression e = this.readColumnIfNotFunction();
                if (e == null) {
                    e = new StringFunction2(this.readExpression(), this.readLastArgument(), 1);
                    return e;
                }
                return e;
            }
            case 71: {
                Expression e = this.readColumnIfNotFunction();
                if (e == null) {
                    e = this.readSetFunction();
                    return e;
                }
                return e;
            }
            case 84: {
                if (this.parseDomainConstraint) {
                    this.read();
                    return new DomainValueExpression();
                }
                break;
            }
        }
        if (!this.isIdentifier()) {
            throw this.getSyntaxError();
        }
        return this.readTermWithIdentifier();
    }
    
    private Expression readTermWithIdentifier() {
        final String currentToken = this.currentToken;
        final boolean quoted = this.token.isQuoted();
        this.read();
        Expression expression;
        if (this.readIf(105)) {
            expression = this.readFunction(null, currentToken);
        }
        else if (this.readIf(110)) {
            expression = this.readTermObjectDot(currentToken);
        }
        else if (quoted) {
            expression = new ExpressionColumn(this.database, null, null, currentToken);
        }
        else {
            expression = this.readTermWithIdentifier(currentToken, quoted);
        }
        return expression;
    }
    
    private Expression readColonColonAfterTerm(final Expression expression) {
        if (this.database.getMode().getEnum() == Mode.ModeEnum.PostgreSQL) {
            if (this.readIf("PG_CATALOG")) {
                this.read(110);
            }
            if (this.readIf("REGCLASS")) {
                return new Regclass(expression);
            }
        }
        return new CastSpecification(expression, this.parseColumnWithType(null));
    }
    
    private Expression readCurrentGeneralValueSpecification(final int n) {
        this.read();
        if (this.readIf(105)) {
            this.read(106);
        }
        return new CurrentGeneralValueSpecification(n);
    }
    
    private Expression readColumnIfNotFunction() {
        final boolean b = this.nonKeywords != null && this.nonKeywords.get(this.currentTokenType);
        final String currentToken = this.currentToken;
        this.read();
        if (this.readIf(105)) {
            return null;
        }
        if (b) {
            return this.readIf(110) ? this.readTermObjectDot(currentToken) : new ExpressionColumn(this.database, null, null, currentToken);
        }
        throw this.getSyntaxError();
    }
    
    private Expression readSetFunction() {
        final SetFunction setFunction = new SetFunction(this.readExpression(), this.readLastArgument());
        if (this.database.isAllowBuiltinAliasOverride()) {
            final FunctionAlias function = this.database.getSchema(this.session.getCurrentSchemaName()).findFunction(setFunction.getName());
            if (function != null) {
                return new JavaFunction(function, new Expression[] { setFunction.getSubexpression(0), setFunction.getSubexpression(1) });
            }
        }
        return setFunction;
    }
    
    private Expression readOnDuplicateKeyValues(final Table table, final Update update) {
        this.read();
        this.read(105);
        final Column tableColumn = this.readTableColumn(new TableFilter(this.session, table, null, this.rightsChecked, null, 0, null));
        this.read(106);
        return new OnDuplicateKeyValues(tableColumn, update);
    }
    
    private Expression readTermWithIdentifier(final String s, final boolean b) {
        switch (s.charAt(0) & '\uffdf') {
            case 67: {
                if (!this.equalsToken("CURRENT", s)) {
                    break;
                }
                if (this.readIf(84, 33)) {
                    return new SequenceValue(this.readSequence());
                }
                if (this.database.getMode().getEnum() == Mode.ModeEnum.DB2) {
                    return this.parseDB2SpecialRegisters(s);
                }
                break;
            }
            case 68: {
                if (this.currentTokenType == 94 && this.token.value(this.session).getValueType() == 2 && (this.equalsToken("DATE", s) || this.equalsToken("D", s))) {
                    final String string = this.token.value(this.session).getString();
                    this.read();
                    return ValueExpression.get(ValueDate.parse(string));
                }
                break;
            }
            case 69: {
                if (this.currentTokenType == 94 && this.token.value(this.session).getValueType() == 2 && this.equalsToken("E", s)) {
                    final String replaceAll = StringUtils.replaceAll(this.token.value(this.session).getString(), "\\\\", "\\");
                    this.read();
                    return ValueExpression.get(ValueVarchar.get(replaceAll));
                }
                break;
            }
            case 71: {
                if (this.currentTokenType != 94) {
                    break;
                }
                final int valueType = this.token.value(this.session).getValueType();
                if (valueType == 2 && this.equalsToken("GEOMETRY", s)) {
                    final ValueExpression value = ValueExpression.get(ValueGeometry.get(this.token.value(this.session).getString()));
                    this.read();
                    return value;
                }
                if (valueType == 6 && this.equalsToken("GEOMETRY", s)) {
                    final ValueExpression value2 = ValueExpression.get(ValueGeometry.getFromEWKB(this.token.value(this.session).getBytesNoCopy()));
                    this.read();
                    return value2;
                }
                break;
            }
            case 74: {
                if (this.currentTokenType != 94) {
                    break;
                }
                final int valueType2 = this.token.value(this.session).getValueType();
                if (valueType2 == 2 && this.equalsToken("JSON", s)) {
                    final ValueExpression value3 = ValueExpression.get(ValueJson.fromJson(this.token.value(this.session).getString()));
                    this.read();
                    return value3;
                }
                if (valueType2 == 6 && this.equalsToken("JSON", s)) {
                    final ValueExpression value4 = ValueExpression.get(ValueJson.fromJson(this.token.value(this.session).getBytesNoCopy()));
                    this.read();
                    return value4;
                }
                break;
            }
            case 78: {
                if (this.equalsToken("NEXT", s) && this.readIf(84, 33)) {
                    return new SequenceValue(this.readSequence(), this.getCurrentPreparedOrSelect());
                }
                break;
            }
            case 84: {
                if (this.equalsToken("TIME", s)) {
                    if (this.readIf(89, "TIME", "ZONE")) {
                        if (this.currentTokenType != 94 || this.token.value(this.session).getValueType() != 2) {
                            throw this.getSyntaxError();
                        }
                        final String string2 = this.token.value(this.session).getString();
                        this.read();
                        return ValueExpression.get(ValueTimeTimeZone.parse(string2));
                    }
                    else {
                        final boolean if1 = this.readIf("WITHOUT", "TIME", "ZONE");
                        if (this.currentTokenType == 94 && this.token.value(this.session).getValueType() == 2) {
                            final String string3 = this.token.value(this.session).getString();
                            this.read();
                            return ValueExpression.get(ValueTime.parse(string3));
                        }
                        if (if1) {
                            throw this.getSyntaxError();
                        }
                        break;
                    }
                }
                else if (this.equalsToken("TIMESTAMP", s)) {
                    if (this.readIf(89, "TIME", "ZONE")) {
                        if (this.currentTokenType != 94 || this.token.value(this.session).getValueType() != 2) {
                            throw this.getSyntaxError();
                        }
                        final String string4 = this.token.value(this.session).getString();
                        this.read();
                        return ValueExpression.get(ValueTimestampTimeZone.parse(string4, this.session));
                    }
                    else {
                        final boolean if2 = this.readIf("WITHOUT", "TIME", "ZONE");
                        if (this.currentTokenType == 94 && this.token.value(this.session).getValueType() == 2) {
                            final String string5 = this.token.value(this.session).getString();
                            this.read();
                            return ValueExpression.get(ValueTimestamp.parse(string5, this.session));
                        }
                        if (if2) {
                            throw this.getSyntaxError();
                        }
                        break;
                    }
                }
                else {
                    if (this.currentTokenType != 94 || this.token.value(this.session).getValueType() != 2) {
                        break;
                    }
                    if (this.equalsToken("T", s)) {
                        final String string6 = this.token.value(this.session).getString();
                        this.read();
                        return ValueExpression.get(ValueTime.parse(string6));
                    }
                    if (this.equalsToken("TS", s)) {
                        final String string7 = this.token.value(this.session).getString();
                        this.read();
                        return ValueExpression.get(ValueTimestamp.parse(string7, this.session));
                    }
                    break;
                }
                break;
            }
            case 85: {
                if (this.currentTokenType == 94 && this.token.value(this.session).getValueType() == 2 && this.equalsToken("UUID", s)) {
                    final String string8 = this.token.value(this.session).getString();
                    this.read();
                    return ValueExpression.get(ValueUuid.get(string8));
                }
                break;
            }
        }
        return new ExpressionColumn(this.database, null, null, s, b);
    }
    
    private Prepared getCurrentPreparedOrSelect() {
        final Prepared currentPrepared = this.currentPrepared;
        return (currentPrepared != null) ? currentPrepared : this.currentSelect;
    }
    
    private Expression readInterval() {
        final boolean if1 = this.readIf(102);
        if (!if1) {
            this.readIf(103);
        }
        if (this.currentTokenType != 94 || this.token.value(this.session).getValueType() != 2) {
            this.addExpected("string");
            throw this.getSyntaxError();
        }
        final String string = this.token.value(this.session).getString();
        this.read();
        final TypeInfo intervalQualifier = this.readIntervalQualifier();
        try {
            final ValueInterval interval = IntervalUtils.parseInterval(IntervalQualifier.valueOf(intervalQualifier.getValueType() - 22), if1, string);
            if (intervalQualifier.getDeclaredPrecision() != -1L || intervalQualifier.getDeclaredScale() != -1) {
                return TypedValueExpression.get(interval.castTo(intervalQualifier, this.session), intervalQualifier);
            }
            return ValueExpression.get(interval);
        }
        catch (final Exception ex) {
            throw DbException.get(22007, ex, "INTERVAL", string);
        }
    }
    
    private Expression parseDB2SpecialRegisters(final String s) {
        if (this.readIf("TIMESTAMP")) {
            if (this.readIf(89, "TIME", "ZONE")) {
                return this.readCurrentDateTimeValueFunction(3, this.readIf(105), null);
            }
            return this.readCurrentDateTimeValueFunction(4, this.readIf(105), null);
        }
        else {
            if (this.readIf("TIME")) {
                return this.readCurrentDateTimeValueFunction(2, false, null);
            }
            if (this.readIf("DATE")) {
                return this.readCurrentDateTimeValueFunction(0, false, null);
            }
            return new ExpressionColumn(this.database, null, null, s);
        }
    }
    
    private Expression readCase() {
        Expression expression2;
        if (this.readIf(86)) {
            final SearchedCase searchedCase = new SearchedCase();
            do {
                final Expression expression = this.readExpression();
                this.read("THEN");
                searchedCase.addParameter(expression);
                searchedCase.addParameter(this.readExpression());
            } while (this.readIf(86));
            if (this.readIf(27)) {
                searchedCase.addParameter(this.readExpression());
            }
            searchedCase.doneWithParameters();
            expression2 = searchedCase;
        }
        else {
            final Expression expression3 = this.readExpression();
            this.read(86);
            SimpleCase.SimpleWhen simpleWhenClause = this.readSimpleWhenClause(expression3);
            while (this.readIf(86)) {
                final SimpleCase.SimpleWhen simpleWhenClause2 = this.readSimpleWhenClause(expression3);
                simpleWhenClause.setWhen(simpleWhenClause2);
                simpleWhenClause = simpleWhenClause2;
            }
            expression2 = new SimpleCase(expression3, simpleWhenClause, this.readIf(27) ? this.readExpression() : null);
        }
        this.read(28);
        return expression2;
    }
    
    private SimpleCase.SimpleWhen readSimpleWhenClause(final Expression expression) {
        final Expression whenOperand = this.readWhenOperand(expression);
        if (this.readIf(109)) {
            final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
            smallArrayList.add(whenOperand);
            do {
                smallArrayList.add(this.readWhenOperand(expression));
            } while (this.readIf(109));
            this.read("THEN");
            return new SimpleCase.SimpleWhen(smallArrayList.toArray(new Expression[0]), this.readExpression());
        }
        this.read("THEN");
        return new SimpleCase.SimpleWhen(whenOperand, this.readExpression());
    }
    
    private Expression readWhenOperand(final Expression expression) {
        final int tokenIndex = this.tokenIndex;
        final boolean if1 = this.readIf(57);
        Expression expression2 = this.readConditionRightHandSide(expression, if1, true);
        if (expression2 == null) {
            if (if1) {
                this.setTokenIndex(tokenIndex);
            }
            expression2 = this.readExpression();
        }
        return expression2;
    }
    
    private int readNonNegativeInt() {
        final int int1 = this.readInt();
        if (int1 < 0) {
            throw DbException.getInvalidValueException("non-negative integer", int1);
        }
        return int1;
    }
    
    private int readInt() {
        boolean b = false;
        if (this.currentTokenType == 102) {
            b = true;
            this.read();
        }
        else if (this.currentTokenType == 103) {
            this.read();
        }
        if (this.currentTokenType != 94) {
            throw DbException.getSyntaxError(this.sqlCommand, this.token.start(), "integer");
        }
        Value value = this.token.value(this.session);
        if (b) {
            value = value.negate();
        }
        final int int1 = value.getInt();
        this.read();
        return int1;
    }
    
    private long readPositiveLong() {
        final long long1 = this.readLong();
        if (long1 <= 0L) {
            throw DbException.getInvalidValueException("positive long", long1);
        }
        return long1;
    }
    
    private long readLong() {
        boolean b = false;
        if (this.currentTokenType == 102) {
            b = true;
            this.read();
        }
        else if (this.currentTokenType == 103) {
            this.read();
        }
        if (this.currentTokenType != 94) {
            throw DbException.getSyntaxError(this.sqlCommand, this.token.start(), "long");
        }
        Value value = this.token.value(this.session);
        if (b) {
            value = value.negate();
        }
        final long long1 = value.getLong();
        this.read();
        return long1;
    }
    
    private boolean readBooleanSetting() {
        switch (this.currentTokenType) {
            case 60:
            case 77: {
                this.read();
                return true;
            }
            case 31: {
                this.read();
                return false;
            }
            case 94: {
                final boolean boolean1 = this.token.value(this.session).getBoolean();
                this.read();
                return boolean1;
            }
            default: {
                if (this.readIf("OFF")) {
                    return false;
                }
                if (this.expectedList != null) {
                    this.addMultipleExpected(60, 77, 31);
                }
                throw this.getSyntaxError();
            }
        }
    }
    
    private String readString() {
        final int start = this.token.start();
        final Expression expression = this.readExpression();
        try {
            final String string = expression.optimize(this.session).getValue(this.session).getString();
            if (string == null || string.length() <= 1000000000) {
                return string;
            }
        }
        catch (final DbException ex) {}
        throw DbException.getSyntaxError(this.sqlCommand, start, "character string");
    }
    
    private String readIdentifierWithSchema(final String schemaName) {
        String s = this.readIdentifier();
        this.schemaName = schemaName;
        if (this.readIf(110)) {
            s = this.readIdentifierWithSchema2(s);
        }
        return s;
    }
    
    private String readIdentifierWithSchema2(String s) {
        this.schemaName = s;
        if (this.database.getMode().allowEmptySchemaValuesAsDefaultSchema && this.readIf(110)) {
            if (this.equalsToken(this.schemaName, this.database.getShortName()) || this.database.getIgnoreCatalogs()) {
                this.schemaName = this.session.getCurrentSchemaName();
                s = this.readIdentifier();
            }
        }
        else {
            s = this.readIdentifier();
            if (this.currentTokenType == 110 && (this.equalsToken(this.schemaName, this.database.getShortName()) || this.database.getIgnoreCatalogs())) {
                this.read();
                this.schemaName = s;
                s = this.readIdentifier();
            }
        }
        return s;
    }
    
    private String readIdentifierWithSchema() {
        return this.readIdentifierWithSchema(this.session.getCurrentSchemaName());
    }
    
    private String readIdentifier() {
        if (!this.isIdentifier() && (!this.session.isQuirksMode() || !isKeyword(this.currentTokenType))) {
            throw DbException.getSyntaxError(this.sqlCommand, this.token.start(), "identifier");
        }
        final String currentToken = this.currentToken;
        this.read();
        return currentToken;
    }
    
    private void read(final String s) {
        if (!this.testToken(s, this.token)) {
            this.addExpected(s);
            throw this.getSyntaxError();
        }
        this.read();
    }
    
    private void read(final int n) {
        if (n != this.currentTokenType) {
            this.addExpected(n);
            throw this.getSyntaxError();
        }
        this.read();
    }
    
    private boolean readIf(final String s) {
        if (this.testToken(s, this.token)) {
            this.read();
            return true;
        }
        this.addExpected(s);
        return false;
    }
    
    private boolean readIf(final String s, final String s2) {
        final int index = this.tokenIndex + 1;
        if (index + 1 < this.tokens.size() && this.testToken(s, this.token) && this.testToken(s2, this.tokens.get(index))) {
            this.setTokenIndex(index + 1);
            return true;
        }
        this.addExpected(s, s2);
        return false;
    }
    
    private boolean readIf(final String s, final int n) {
        final int index = this.tokenIndex + 1;
        if (index + 1 < this.tokens.size() && this.tokens.get(index).tokenType() == n && this.testToken(s, this.token)) {
            this.setTokenIndex(index + 1);
            return true;
        }
        this.addExpected(s, Token.TOKENS[n]);
        return false;
    }
    
    private boolean readIf(final int n) {
        if (n == this.currentTokenType) {
            this.read();
            return true;
        }
        this.addExpected(n);
        return false;
    }
    
    private boolean readIf(final int n, final int n2) {
        if (n == this.currentTokenType) {
            final int index = this.tokenIndex + 1;
            if (this.tokens.get(index).tokenType() == n2) {
                this.setTokenIndex(index + 1);
                return true;
            }
        }
        this.addExpected(n, n2);
        return false;
    }
    
    private boolean readIf(final int n, final String s) {
        if (n == this.currentTokenType) {
            final int index = this.tokenIndex + 1;
            if (this.testToken(s, this.tokens.get(index))) {
                this.setTokenIndex(index + 1);
                return true;
            }
        }
        this.addExpected(Token.TOKENS[n], s);
        return false;
    }
    
    private boolean readIf(final Object... array) {
        final int length = array.length;
        final int size = this.tokens.size();
        int tokenIndex = this.tokenIndex;
        Label_0091: {
            if (tokenIndex + length < size) {
                for (int length2 = array.length, i = 0; i < length2; ++i) {
                    if (!this.testToken(array[i], this.tokens.get(tokenIndex++))) {
                        break Label_0091;
                    }
                }
                this.setTokenIndex(tokenIndex);
                return true;
            }
        }
        this.addExpected(array);
        return false;
    }
    
    private boolean isToken(final String s) {
        if (this.testToken(s, this.token)) {
            return true;
        }
        this.addExpected(s);
        return false;
    }
    
    private boolean testToken(final Object o, final Token token) {
        return (o instanceof Integer) ? ((int)o == token.tokenType()) : this.testToken((String)o, token);
    }
    
    private boolean testToken(final String s, final Token token) {
        if (!token.isQuoted()) {
            final String identifier = token.asIdentifier();
            return this.identifiersToUpper ? s.equals(identifier) : s.equalsIgnoreCase(identifier);
        }
        return false;
    }
    
    private boolean isToken(final int n) {
        if (n == this.currentTokenType) {
            return true;
        }
        this.addExpected(n);
        return false;
    }
    
    private boolean equalsToken(final String s, final String s2) {
        if (s == null) {
            return s2 == null;
        }
        return s.equals(s2) || (!this.identifiersToUpper && s.equalsIgnoreCase(s2));
    }
    
    private boolean isIdentifier() {
        return this.currentTokenType == 2 || (this.nonKeywords != null && this.nonKeywords.get(this.currentTokenType));
    }
    
    private void addExpected(final String e) {
        if (this.expectedList != null) {
            this.expectedList.add(e);
        }
    }
    
    private void addExpected(final int n) {
        if (this.expectedList != null) {
            this.expectedList.add(Token.TOKENS[n]);
        }
    }
    
    private void addExpected(final int n, final int n2) {
        if (this.expectedList != null) {
            this.expectedList.add(Token.TOKENS[n] + ' ' + Token.TOKENS[n2]);
        }
    }
    
    private void addExpected(final String str, final String str2) {
        if (this.expectedList != null) {
            this.expectedList.add(str + ' ' + str2);
        }
    }
    
    private void addExpected(final Object... array) {
        if (this.expectedList != null) {
            final StringJoiner stringJoiner = new StringJoiner(" ");
            for (final Object o : array) {
                stringJoiner.add((o instanceof Integer) ? Token.TOKENS[(int)o] : o);
            }
            this.expectedList.add(stringJoiner.toString());
        }
    }
    
    private void addMultipleExpected(final int... array) {
        for (int length = array.length, i = 0; i < length; ++i) {
            this.expectedList.add(Token.TOKENS[array[i]]);
        }
    }
    
    private void read() {
        if (this.expectedList != null) {
            this.expectedList.clear();
        }
        if (this.tokenIndex + 1 >= this.tokens.size()) {
            throw this.getSyntaxError();
        }
        this.token = this.tokens.get(++this.tokenIndex);
        this.currentTokenType = this.token.tokenType();
        this.currentToken = this.token.asIdentifier();
        if (this.currentToken != null && this.currentToken.length() > 256) {
            throw DbException.get(42622, this.currentToken.substring(0, 32), "256");
        }
        if (this.currentTokenType == 94) {
            this.checkLiterals();
        }
    }
    
    private void checkLiterals() {
        if (!this.literalsChecked && this.session != null && !this.session.getAllowLiterals()) {
            final int allowLiterals = this.database.getAllowLiterals();
            if (allowLiterals == 0 || ((this.token instanceof Token.CharacterStringToken || this.token instanceof Token.BinaryStringToken) && allowLiterals != 2)) {
                throw DbException.get(90116);
            }
        }
    }
    
    private void initialize(String sqlCommand, final ArrayList<Token> tokens, final boolean b) {
        if (sqlCommand == null) {
            sqlCommand = "";
        }
        this.sqlCommand = sqlCommand;
        if (tokens == null) {
            final BitSet set = new BitSet();
            this.tokens = new Tokenizer(this.database, this.identifiersToUpper, this.identifiersToLower, this.nonKeywords).tokenize(sqlCommand, b, set);
            if (this.parameters == null) {
                final int length = set.length();
                if (length > 100000) {
                    throw DbException.getInvalidValueException("parameter index", length);
                }
                if (length > 0) {
                    this.parameters = new ArrayList<Parameter>(length);
                    for (int i = 0; i < length; ++i) {
                        this.parameters.add(new Parameter(i));
                    }
                }
                else {
                    this.parameters = new ArrayList<Parameter>();
                }
            }
        }
        else {
            this.tokens = tokens;
        }
        this.resetTokenIndex();
    }
    
    private void resetTokenIndex() {
        this.tokenIndex = -1;
        this.token = null;
        this.currentTokenType = -1;
        this.currentToken = null;
    }
    
    void setTokenIndex(final int n) {
        if (n != this.tokenIndex) {
            if (this.expectedList != null) {
                this.expectedList.clear();
            }
            this.token = this.tokens.get(n);
            this.tokenIndex = n;
            this.currentTokenType = this.token.tokenType();
            this.currentToken = this.token.asIdentifier();
        }
    }
    
    private static boolean isKeyword(final int n) {
        return n >= 3 && n <= 91;
    }
    
    private boolean isKeyword(final String s) {
        return ParserUtil.isKeyword(s, !this.identifiersToUpper);
    }
    
    private String upperName(final String s) {
        return this.identifiersToUpper ? s : StringUtils.toUpperEnglish(s);
    }
    
    private Column parseColumnForTable(final String s, final boolean nullable) {
        final Mode mode = this.database.getMode();
        Column columnWithType;
        if (mode.identityDataType && this.readIf("IDENTITY")) {
            columnWithType = new Column(s, TypeInfo.TYPE_BIGINT);
            this.parseCompatibilityIdentityOptions(columnWithType);
            columnWithType.setPrimaryKey(true);
        }
        else if (mode.serialDataTypes && this.readIf("BIGSERIAL")) {
            columnWithType = new Column(s, TypeInfo.TYPE_BIGINT);
            columnWithType.setIdentityOptions(new SequenceOptions(), false);
        }
        else if (mode.serialDataTypes && this.readIf("SERIAL")) {
            columnWithType = new Column(s, TypeInfo.TYPE_INTEGER);
            columnWithType.setIdentityOptions(new SequenceOptions(), false);
        }
        else {
            columnWithType = this.parseColumnWithType(s);
        }
        if (this.readIf("INVISIBLE")) {
            columnWithType.setVisible(false);
        }
        else if (this.readIf("VISIBLE")) {
            columnWithType.setVisible(true);
        }
        int n = 0;
        NullConstraintType nullConstraintType = this.parseNotNullConstraint();
        Label_0431: {
            if (!columnWithType.isIdentity()) {
                if (this.readIf(7)) {
                    columnWithType.setGeneratedExpression(this.readExpression());
                }
                else if (this.readIf(25)) {
                    if (this.readIf(60, 58)) {
                        n = 1;
                        break Label_0431;
                    }
                    columnWithType.setDefaultExpression(this.session, this.readExpression());
                }
                else if (this.readIf("GENERATED")) {
                    final boolean if1 = this.readIf("ALWAYS");
                    if (!if1) {
                        this.read("BY");
                        this.read(25);
                    }
                    this.read(7);
                    if (this.readIf("IDENTITY")) {
                        final SequenceOptions sequenceOptions = new SequenceOptions();
                        if (this.readIf(105)) {
                            this.parseSequenceOptions(sequenceOptions, null, false, false);
                            this.read(106);
                        }
                        columnWithType.setIdentityOptions(sequenceOptions, if1);
                        break Label_0431;
                    }
                    if (!if1) {
                        throw this.getSyntaxError();
                    }
                    columnWithType.setGeneratedExpression(this.readExpression());
                }
                if (!columnWithType.isGenerated() && this.readIf(60, "UPDATE")) {
                    columnWithType.setOnUpdateExpression(this.session, this.readExpression());
                }
                nullConstraintType = this.parseNotNullConstraint(nullConstraintType);
                if (this.parseCompatibilityIdentity(columnWithType, mode)) {
                    nullConstraintType = this.parseNotNullConstraint(nullConstraintType);
                }
            }
        }
        switch (nullConstraintType) {
            case NULL_IS_ALLOWED: {
                if (columnWithType.isIdentity()) {
                    throw DbException.get(90023, columnWithType.getName());
                }
                columnWithType.setNullable(true);
                break;
            }
            case NULL_IS_NOT_ALLOWED: {
                columnWithType.setNullable(false);
                break;
            }
            case NO_NULL_CONSTRAINT_FOUND: {
                if (!columnWithType.isIdentity()) {
                    columnWithType.setNullable(nullable);
                    break;
                }
                break;
            }
            default: {
                throw DbException.get(90088, "Internal Error - unhandled case: " + nullConstraintType.name());
            }
        }
        if (n == 0) {
            if (this.readIf(25, 60, 58)) {
                n = 1;
            }
            else if (this.readIf("NULL_TO_DEFAULT")) {
                n = 1;
            }
        }
        if (n != 0) {
            columnWithType.setDefaultOnNull(true);
        }
        if (!columnWithType.isGenerated() && this.readIf("SEQUENCE")) {
            columnWithType.setSequence(this.readSequence(), columnWithType.isGeneratedAlways());
        }
        if (this.readIf("SELECTIVITY")) {
            columnWithType.setSelectivity(this.readNonNegativeInt());
        }
        if (mode.getEnum() == Mode.ModeEnum.MySQL) {
            if (this.readIf("CHARACTER")) {
                this.readIf(71);
                this.readMySQLCharset();
            }
            if (this.readIf("COLLATE")) {
                this.readMySQLCharset();
            }
        }
        final String commentIf = this.readCommentIf();
        if (commentIf != null) {
            columnWithType.setComment(commentIf);
        }
        return columnWithType;
    }
    
    private void parseCompatibilityIdentityOptions(final Column column) {
        final SequenceOptions sequenceOptions = new SequenceOptions();
        if (this.readIf(105)) {
            sequenceOptions.setStartValue(ValueExpression.get(ValueBigint.get(this.readLong())));
            if (this.readIf(109)) {
                sequenceOptions.setIncrement(ValueExpression.get(ValueBigint.get(this.readLong())));
            }
            this.read(106);
        }
        column.setIdentityOptions(sequenceOptions, false);
    }
    
    private String readCommentIf() {
        if (this.readIf("COMMENT")) {
            this.readIf(45);
            return this.readString();
        }
        return null;
    }
    
    private Column parseColumnWithType(final String s) {
        final TypeInfo ifDataType = this.readIfDataType();
        if (ifDataType == null) {
            return getColumnWithDomain(s, this.getSchema().getDomain(this.readIdentifierWithSchema()));
        }
        return new Column(s, ifDataType);
    }
    
    private TypeInfo parseDataType() {
        final TypeInfo ifDataType = this.readIfDataType();
        if (ifDataType == null) {
            this.addExpected("data type");
            throw this.getSyntaxError();
        }
        return ifDataType;
    }
    
    private TypeInfo readIfDataType() {
        TypeInfo typeInfo = this.readIfDataType1();
        if (typeInfo != null) {
            while (this.readIf(6)) {
                typeInfo = this.parseArrayType(typeInfo);
            }
        }
        return typeInfo;
    }
    
    private TypeInfo readIfDataType1() {
        switch (this.currentTokenType) {
            case 2: {
                if (this.token.isQuoted()) {
                    return null;
                }
                break;
            }
            case 44: {
                this.read();
                final TypeInfo intervalQualifier = this.readIntervalQualifier();
                if (intervalQualifier == null) {
                    throw this.intervalQualifierError();
                }
                return intervalQualifier;
            }
            case 58: {
                this.read();
                return TypeInfo.TYPE_NULL;
            }
            case 66: {
                this.read();
                return this.parseRowType();
            }
            case 6: {
                if (this.session.isQuirksMode()) {
                    this.read();
                    return this.parseArrayType(TypeInfo.TYPE_VARCHAR);
                }
                this.addExpected("data type");
                throw this.getSyntaxError();
            }
            default: {
                if (this.isKeyword(this.currentToken)) {
                    break;
                }
                this.addExpected("data type");
                throw this.getSyntaxError();
            }
        }
        final int tokenIndex = this.tokenIndex;
        final String currentToken = this.currentToken;
        this.read();
        if (this.currentTokenType == 110) {
            this.setTokenIndex(tokenIndex);
            return null;
        }
        final String upperName;
        String s = upperName = this.upperName(currentToken);
        switch (upperName) {
            case "BINARY": {
                if (this.readIf("VARYING")) {
                    s = "BINARY VARYING";
                    break;
                }
                if (this.readIf("LARGE")) {
                    this.read("OBJECT");
                    s = "BINARY LARGE OBJECT";
                    break;
                }
                if (this.variableBinary) {
                    s = "VARBINARY";
                    break;
                }
                break;
            }
            case "CHAR": {
                if (this.readIf("VARYING")) {
                    s = "CHAR VARYING";
                    break;
                }
                if (this.readIf("LARGE")) {
                    this.read("OBJECT");
                    s = "CHAR LARGE OBJECT";
                    break;
                }
                break;
            }
            case "CHARACTER": {
                if (this.readIf("VARYING")) {
                    s = "CHARACTER VARYING";
                    break;
                }
                if (this.readIf("LARGE")) {
                    this.read("OBJECT");
                    s = "CHARACTER LARGE OBJECT";
                    break;
                }
                break;
            }
            case "DATE": {
                return this.database.getMode().dateIsTimestamp0 ? TypeInfo.getTypeInfo(20, -1L, 0, null) : TypeInfo.TYPE_DATE;
            }
            case "DATETIME":
            case "DATETIME2": {
                return this.parseDateTimeType(false);
            }
            case "DEC":
            case "DECIMAL": {
                return this.parseNumericType(true);
            }
            case "DECFLOAT": {
                return this.parseDecfloatType();
            }
            case "DOUBLE": {
                if (this.readIf("PRECISION")) {
                    s = "DOUBLE PRECISION";
                    break;
                }
                break;
            }
            case "ENUM": {
                return this.parseEnumType();
            }
            case "FLOAT": {
                return this.parseFloatType();
            }
            case "GEOMETRY": {
                return this.parseGeometryType();
            }
            case "LONG": {
                if (this.readIf("RAW")) {
                    s = "LONG RAW";
                    break;
                }
                break;
            }
            case "NATIONAL": {
                if (this.readIf("CHARACTER")) {
                    if (this.readIf("VARYING")) {
                        s = "NATIONAL CHARACTER VARYING";
                        break;
                    }
                    if (this.readIf("LARGE")) {
                        this.read("OBJECT");
                        s = "NATIONAL CHARACTER LARGE OBJECT";
                        break;
                    }
                    s = "NATIONAL CHARACTER";
                    break;
                }
                else {
                    this.read("CHAR");
                    if (this.readIf("VARYING")) {
                        s = "NATIONAL CHAR VARYING";
                        break;
                    }
                    s = "NATIONAL CHAR";
                    break;
                }
                break;
            }
            case "NCHAR": {
                if (this.readIf("VARYING")) {
                    s = "NCHAR VARYING";
                    break;
                }
                if (this.readIf("LARGE")) {
                    this.read("OBJECT");
                    s = "NCHAR LARGE OBJECT";
                    break;
                }
                break;
            }
            case "NUMBER": {
                if (this.database.getMode().disallowedTypes.contains("NUMBER")) {
                    throw DbException.get(50004, "NUMBER");
                }
                if (!this.isToken(105)) {
                    return TypeInfo.getTypeInfo(16, 40L, -1, null);
                }
                return this.parseNumericType(false);
            }
            case "NUMERIC": {
                return this.parseNumericType(false);
            }
            case "SMALLDATETIME": {
                return this.parseDateTimeType(true);
            }
            case "TIME": {
                return this.parseTimeType();
            }
            case "TIMESTAMP": {
                return this.parseTimestampType();
            }
        }
        if (currentToken.length() == s.length() && this.database.getSchema(this.session.getCurrentSchemaName()).findDomain(currentToken) != null) {
            this.setTokenIndex(tokenIndex);
            return null;
        }
        final Mode mode = this.database.getMode();
        DataType dataType = DataType.getTypeByName(s, mode);
        if (dataType == null || mode.disallowedTypes.contains(s)) {
            throw DbException.get(50004, s);
        }
        long n2;
        int n3;
        if (dataType.specialPrecisionScale) {
            n2 = dataType.defaultPrecision;
            n3 = dataType.defaultScale;
        }
        else {
            n2 = -1L;
            n3 = -1;
        }
        int type = dataType.type;
        if (this.database.getIgnoreCase() && type == 2 && !this.equalsToken("VARCHAR_CASESENSITIVE", s)) {
            dataType = DataType.getDataType(type = 4);
        }
        if ((dataType.supportsPrecision || dataType.supportsScale) && this.readIf(105)) {
            if (!this.readIf("MAX")) {
                if (dataType.supportsPrecision) {
                    n2 = this.readPrecision(type);
                    if (n2 < dataType.minPrecision) {
                        throw getInvalidPrecisionException(dataType, n2);
                    }
                    Label_1650: {
                        if (n2 > dataType.maxPrecision) {
                            if (this.session.isQuirksMode() || this.session.isTruncateLargeLength()) {
                                switch (dataType.type) {
                                    case 1:
                                    case 2:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 35:
                                    case 38: {
                                        n2 = dataType.maxPrecision;
                                        break Label_1650;
                                    }
                                }
                            }
                            throw getInvalidPrecisionException(dataType, n2);
                        }
                    }
                    if (dataType.supportsScale && this.readIf(109)) {
                        n3 = this.readInt();
                        if (n3 < dataType.minScale || n3 > dataType.maxScale) {
                            throw DbException.get(90151, Integer.toString(n3), Integer.toString(dataType.minScale), Integer.toString(dataType.maxScale));
                        }
                    }
                }
                else {
                    n3 = this.readInt();
                    if (n3 < dataType.minScale || n3 > dataType.maxScale) {
                        throw DbException.get(90151, Integer.toString(n3), Integer.toString(dataType.minScale), Integer.toString(dataType.maxScale));
                    }
                }
            }
            this.read(106);
        }
        if (mode.allNumericTypesHavePrecision && (DataType.isNumericType(dataType.type) || dataType.type == 8)) {
            if (this.readIf(105)) {
                this.readNonNegativeInt();
                this.read(106);
            }
            this.readIf("UNSIGNED");
        }
        if (mode.forBitData && DataType.isStringType(type) && this.readIf(33, "BIT", "DATA")) {
            DataType.getDataType(type = 6);
        }
        return TypeInfo.getTypeInfo(type, n2, n3, null);
    }
    
    private static DbException getInvalidPrecisionException(final DataType dataType, final long i) {
        return DbException.get(90150, Long.toString(i), Long.toString(dataType.minPrecision), Long.toString(dataType.maxPrecision));
    }
    
    private static Column getColumnWithDomain(final String s, final Domain domain) {
        final Column column = new Column(s, domain.getDataType());
        column.setComment(domain.getComment());
        column.setDomain(domain);
        return column;
    }
    
    private TypeInfo parseFloatType() {
        int n = 15;
        int nonNegativeInt;
        if (this.readIf(105)) {
            nonNegativeInt = this.readNonNegativeInt();
            this.read(106);
            if (nonNegativeInt < 1 || nonNegativeInt > 53) {
                throw DbException.get(90150, Integer.toString(nonNegativeInt), "1", "53");
            }
            if (nonNegativeInt <= 24) {
                n = 14;
            }
        }
        else {
            nonNegativeInt = 0;
        }
        return TypeInfo.getTypeInfo(n, nonNegativeInt, -1, null);
    }
    
    private TypeInfo parseNumericType(final boolean b) {
        long precision = -1L;
        int int1 = -1;
        if (this.readIf(105)) {
            precision = this.readPrecision(13);
            if (precision < 1L) {
                throw getInvalidNumericPrecisionException(precision);
            }
            if (precision > 100000L) {
                if (!this.session.isQuirksMode() && !this.session.isTruncateLargeLength()) {
                    throw getInvalidNumericPrecisionException(precision);
                }
                precision = 100000L;
            }
            if (this.readIf(109)) {
                int1 = this.readInt();
                if (int1 < 0 || int1 > 100000) {
                    throw DbException.get(90151, Integer.toString(int1), "0", "100000");
                }
            }
            this.read(106);
        }
        else if (this.database.getMode().numericIsDecfloat) {
            return TypeInfo.TYPE_DECFLOAT;
        }
        return TypeInfo.getTypeInfo(13, precision, int1, b ? ExtTypeInfoNumeric.DECIMAL : null);
    }
    
    private TypeInfo parseDecfloatType() {
        long precision = -1L;
        if (this.readIf(105)) {
            precision = this.readPrecision(16);
            if (precision < 1L || precision > 100000L) {
                throw getInvalidNumericPrecisionException(precision);
            }
            this.read(106);
        }
        return TypeInfo.getTypeInfo(16, precision, -1, null);
    }
    
    private static DbException getInvalidNumericPrecisionException(final long i) {
        return DbException.get(90150, Long.toString(i), "1", "100000");
    }
    
    private TypeInfo parseTimeType() {
        int nonNegativeInt = -1;
        if (this.readIf(105)) {
            nonNegativeInt = this.readNonNegativeInt();
            if (nonNegativeInt > 9) {
                throw DbException.get(90151, Integer.toString(nonNegativeInt), "0", "9");
            }
            this.read(106);
        }
        int n = 18;
        if (this.readIf(89, "TIME", "ZONE")) {
            n = 19;
        }
        else {
            this.readIf("WITHOUT", "TIME", "ZONE");
        }
        return TypeInfo.getTypeInfo(n, -1L, nonNegativeInt, null);
    }
    
    private TypeInfo parseTimestampType() {
        int i = -1;
        if (this.readIf(105)) {
            i = this.readNonNegativeInt();
            if (this.readIf(109)) {
                i = this.readNonNegativeInt();
            }
            if (i > 9) {
                throw DbException.get(90151, Integer.toString(i), "0", "9");
            }
            this.read(106);
        }
        int n = 20;
        if (this.readIf(89, "TIME", "ZONE")) {
            n = 21;
        }
        else {
            this.readIf("WITHOUT", "TIME", "ZONE");
        }
        return TypeInfo.getTypeInfo(n, -1L, i, null);
    }
    
    private TypeInfo parseDateTimeType(final boolean b) {
        int nonNegativeInt;
        if (b) {
            nonNegativeInt = 0;
        }
        else {
            nonNegativeInt = -1;
            if (this.readIf(105)) {
                nonNegativeInt = this.readNonNegativeInt();
                if (nonNegativeInt > 9) {
                    throw DbException.get(90151, Integer.toString(nonNegativeInt), "0", "9");
                }
                this.read(106);
            }
        }
        return TypeInfo.getTypeInfo(20, -1L, nonNegativeInt, null);
    }
    
    private TypeInfo readIntervalQualifier() {
        int i = -1;
        int j = -1;
        IntervalQualifier intervalQualifier = null;
        Label_0518: {
            switch (this.currentTokenType) {
                case 90: {
                    this.read();
                    if (this.readIf(105)) {
                        i = this.readNonNegativeInt();
                        this.read(106);
                    }
                    if (this.readIf(76, 55)) {
                        intervalQualifier = IntervalQualifier.YEAR_TO_MONTH;
                        break;
                    }
                    intervalQualifier = IntervalQualifier.YEAR;
                    break;
                }
                case 55: {
                    this.read();
                    if (this.readIf(105)) {
                        i = this.readNonNegativeInt();
                        this.read(106);
                    }
                    intervalQualifier = IntervalQualifier.MONTH;
                    break;
                }
                case 24: {
                    this.read();
                    if (this.readIf(105)) {
                        i = this.readNonNegativeInt();
                        this.read(106);
                    }
                    if (!this.readIf(76)) {
                        intervalQualifier = IntervalQualifier.DAY;
                        break;
                    }
                    switch (this.currentTokenType) {
                        case 39: {
                            this.read();
                            intervalQualifier = IntervalQualifier.DAY_TO_HOUR;
                            break Label_0518;
                        }
                        case 54: {
                            this.read();
                            intervalQualifier = IntervalQualifier.DAY_TO_MINUTE;
                            break Label_0518;
                        }
                        case 68: {
                            this.read();
                            if (this.readIf(105)) {
                                j = this.readNonNegativeInt();
                                this.read(106);
                            }
                            intervalQualifier = IntervalQualifier.DAY_TO_SECOND;
                            break Label_0518;
                        }
                        default: {
                            throw this.intervalDayError();
                        }
                    }
                    break;
                }
                case 39: {
                    this.read();
                    if (this.readIf(105)) {
                        i = this.readNonNegativeInt();
                        this.read(106);
                    }
                    if (!this.readIf(76)) {
                        intervalQualifier = IntervalQualifier.HOUR;
                        break;
                    }
                    switch (this.currentTokenType) {
                        case 54: {
                            this.read();
                            intervalQualifier = IntervalQualifier.HOUR_TO_MINUTE;
                            break Label_0518;
                        }
                        case 68: {
                            this.read();
                            if (this.readIf(105)) {
                                j = this.readNonNegativeInt();
                                this.read(106);
                            }
                            intervalQualifier = IntervalQualifier.HOUR_TO_SECOND;
                            break Label_0518;
                        }
                        default: {
                            throw this.intervalHourError();
                        }
                    }
                    break;
                }
                case 54: {
                    this.read();
                    if (this.readIf(105)) {
                        i = this.readNonNegativeInt();
                        this.read(106);
                    }
                    if (this.readIf(76, 68)) {
                        if (this.readIf(105)) {
                            j = this.readNonNegativeInt();
                            this.read(106);
                        }
                        intervalQualifier = IntervalQualifier.MINUTE_TO_SECOND;
                        break;
                    }
                    intervalQualifier = IntervalQualifier.MINUTE;
                    break;
                }
                case 68: {
                    this.read();
                    if (this.readIf(105)) {
                        i = this.readNonNegativeInt();
                        if (this.readIf(109)) {
                            j = this.readNonNegativeInt();
                        }
                        this.read(106);
                    }
                    intervalQualifier = IntervalQualifier.SECOND;
                    break;
                }
                default: {
                    return null;
                }
            }
        }
        if (i >= 0 && (i == 0 || i > 18)) {
            throw DbException.get(90150, Integer.toString(i), "1", "18");
        }
        if (j >= 0 && j > 9) {
            throw DbException.get(90151, Integer.toString(j), "0", "9");
        }
        return TypeInfo.getTypeInfo(intervalQualifier.ordinal() + 22, i, j, null);
    }
    
    private DbException intervalQualifierError() {
        if (this.expectedList != null) {
            this.addMultipleExpected(90, 55, 24, 39, 54, 68);
        }
        return this.getSyntaxError();
    }
    
    private DbException intervalDayError() {
        if (this.expectedList != null) {
            this.addMultipleExpected(39, 54, 68);
        }
        return this.getSyntaxError();
    }
    
    private DbException intervalHourError() {
        if (this.expectedList != null) {
            this.addMultipleExpected(54, 68);
        }
        return this.getSyntaxError();
    }
    
    private TypeInfo parseArrayType(final TypeInfo typeInfo) {
        int nonNegativeInt = -1;
        if (this.readIf(117)) {
            nonNegativeInt = this.readNonNegativeInt();
            if (nonNegativeInt > 65536) {
                throw DbException.get(90150, Integer.toString(nonNegativeInt), "0", "65536");
            }
            this.read(118);
        }
        return TypeInfo.getTypeInfo(40, nonNegativeInt, -1, typeInfo);
    }
    
    private TypeInfo parseEnumType() {
        this.read(105);
        final ArrayList list = new ArrayList();
        do {
            list.add(this.readString());
        } while (this.readIfMore());
        return TypeInfo.getTypeInfo(36, -1L, -1, new ExtTypeInfoEnum(list.toArray(new String[0])));
    }
    
    private TypeInfo parseGeometryType() {
        ExtTypeInfo extTypeInfo;
        if (this.readIf(105)) {
            int geometryType = 0;
            if (this.currentTokenType != 2 || this.token.isQuoted()) {
                throw this.getSyntaxError();
            }
            if (!this.readIf("GEOMETRY")) {
                try {
                    geometryType = EWKTUtils.parseGeometryType(this.currentToken);
                    this.read();
                    if (geometryType / 1000 == 0 && this.currentTokenType == 2 && !this.token.isQuoted()) {
                        geometryType += EWKTUtils.parseDimensionSystem(this.currentToken) * 1000;
                        this.read();
                    }
                }
                catch (final IllegalArgumentException ex) {
                    throw this.getSyntaxError();
                }
            }
            Integer value = null;
            if (this.readIf(109)) {
                value = this.readInt();
            }
            this.read(106);
            extTypeInfo = new ExtTypeInfoGeometry(geometryType, value);
        }
        else {
            extTypeInfo = null;
        }
        return TypeInfo.getTypeInfo(37, -1L, -1, extTypeInfo);
    }
    
    private TypeInfo parseRowType() {
        this.read(105);
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        do {
            final String identifier = this.readIdentifier();
            if (linkedHashMap.putIfAbsent(identifier, this.parseDataType()) != null) {
                throw DbException.get(42121, identifier);
            }
        } while (this.readIfMore());
        return TypeInfo.getTypeInfo(41, -1L, -1, new ExtTypeInfoRow(linkedHashMap));
    }
    
    private long readPrecision(final int n) {
        long positiveLong = this.readPositiveLong();
        if (this.currentTokenType != 2 || this.token.isQuoted()) {
            return positiveLong;
        }
        if ((n == 7 || n == 3) && this.currentToken.length() == 1) {
            long n2 = 0L;
            switch (this.currentToken.charAt(0) & '\uffdf') {
                case 75: {
                    n2 = 1024L;
                    break;
                }
                case 77: {
                    n2 = 1048576L;
                    break;
                }
                case 71: {
                    n2 = 1073741824L;
                    break;
                }
                case 84: {
                    n2 = 1099511627776L;
                    break;
                }
                case 80: {
                    n2 = 1125899906842624L;
                    break;
                }
                default: {
                    throw this.getSyntaxError();
                }
            }
            if (positiveLong > Long.MAX_VALUE / n2) {
                throw DbException.getInvalidValueException("precision", positiveLong + this.currentToken);
            }
            positiveLong *= n2;
            this.read();
            if (this.currentTokenType != 2 || this.token.isQuoted()) {
                return positiveLong;
            }
        }
        switch (n) {
            case 1:
            case 2:
            case 3:
            case 4: {
                if (!this.readIf("CHARACTERS") && !this.readIf("OCTETS") && this.database.getMode().charAndByteLengthUnits && !this.readIf("CHAR")) {
                    this.readIf("BYTE");
                    break;
                }
                break;
            }
        }
        return positiveLong;
    }
    
    private Prepared parseCreate() {
        boolean b = false;
        if (this.readIf(61, "REPLACE")) {
            b = true;
        }
        final boolean if1 = this.readIf("FORCE");
        if (this.readIf("VIEW")) {
            return this.parseCreateView(if1, b);
        }
        if (this.readIf("ALIAS")) {
            return this.parseCreateFunctionAlias(if1);
        }
        if (this.readIf("SEQUENCE")) {
            return this.parseCreateSequence();
        }
        if (this.readIf(82)) {
            return this.parseCreateUser();
        }
        if (this.readIf("TRIGGER")) {
            return this.parseCreateTrigger(if1);
        }
        if (this.readIf("ROLE")) {
            return this.parseCreateRole();
        }
        if (this.readIf("SCHEMA")) {
            return this.parseCreateSchema();
        }
        if (this.readIf("CONSTANT")) {
            return this.parseCreateConstant();
        }
        if (this.readIf("DOMAIN") || this.readIf("TYPE") || this.readIf("DATATYPE")) {
            return this.parseCreateDomain();
        }
        if (this.readIf("AGGREGATE")) {
            return this.parseCreateAggregate(if1);
        }
        if (this.readIf("LINKED")) {
            return this.parseCreateLinkedTable(false, false, if1);
        }
        boolean b2 = false;
        boolean b3 = false;
        if (this.readIf("MEMORY")) {
            b2 = true;
        }
        else if (this.readIf("CACHED")) {
            b3 = true;
        }
        if (this.readIf("LOCAL", "TEMPORARY")) {
            if (this.readIf("LINKED")) {
                return this.parseCreateLinkedTable(true, false, if1);
            }
            this.read(75);
            return this.parseCreateTable(true, false, b3);
        }
        else if (this.readIf("GLOBAL", "TEMPORARY")) {
            if (this.readIf("LINKED")) {
                return this.parseCreateLinkedTable(true, true, if1);
            }
            this.read(75);
            return this.parseCreateTable(true, true, b3);
        }
        else if (this.readIf("TEMP") || this.readIf("TEMPORARY")) {
            if (this.readIf("LINKED")) {
                return this.parseCreateLinkedTable(true, true, if1);
            }
            this.read(75);
            return this.parseCreateTable(true, true, b3);
        }
        else {
            if (this.readIf(75)) {
                if (!b3 && !b2) {
                    b3 = (this.database.getDefaultTableType() == 0);
                }
                return this.parseCreateTable(false, false, b3);
            }
            if (this.readIf("SYNONYM")) {
                return this.parseCreateSynonym(b);
            }
            boolean hash = false;
            boolean primaryKey = false;
            boolean b4 = false;
            boolean spatial = false;
            String indexName = null;
            Schema schema = null;
            boolean ifNotExists = false;
            if (this.session.isQuirksMode() && this.readIf(63, 47)) {
                if (this.readIf("HASH")) {
                    hash = true;
                }
                primaryKey = true;
                if (!this.isToken(60)) {
                    ifNotExists = this.readIfNotExists();
                    indexName = this.readIdentifierWithSchema(null);
                    schema = this.getSchema();
                }
            }
            else {
                if (this.readIf(80)) {
                    b4 = true;
                }
                if (this.readIf("HASH")) {
                    hash = true;
                }
                else if (!b4 && this.readIf("SPATIAL")) {
                    spatial = true;
                }
                this.read("INDEX");
                if (!this.isToken(60)) {
                    ifNotExists = this.readIfNotExists();
                    indexName = this.readIdentifierWithSchema(null);
                    schema = this.getSchema();
                }
            }
            this.read(60);
            final String identifierWithSchema = this.readIdentifierWithSchema();
            this.checkSchema(schema);
            final String commentIf = this.readCommentIf();
            if (!this.readIf(105)) {
                if (hash || spatial) {
                    throw this.getSyntaxError();
                }
                this.read(83);
                if (!this.readIf("BTREE")) {
                    if (this.readIf("HASH")) {
                        hash = true;
                    }
                    else {
                        this.read("RTREE");
                        spatial = true;
                    }
                }
                this.read(105);
            }
            final CreateIndex createIndex = new CreateIndex(this.session, this.getSchema());
            createIndex.setIfNotExists(ifNotExists);
            createIndex.setPrimaryKey(primaryKey);
            createIndex.setTableName(identifierWithSchema);
            createIndex.setHash(hash);
            createIndex.setSpatial(spatial);
            createIndex.setIndexName(indexName);
            createIndex.setComment(commentIf);
            int uniqueColumnCount = 0;
            IndexColumn[] indexColumnList;
            if (spatial) {
                indexColumnList = new IndexColumn[] { new IndexColumn(this.readIdentifier()) };
                if (b4) {
                    uniqueColumnCount = 1;
                }
                this.read(106);
            }
            else {
                indexColumnList = this.parseIndexColumnList();
                if (b4) {
                    uniqueColumnCount = indexColumnList.length;
                    if (this.readIf("INCLUDE")) {
                        this.read(105);
                        final IndexColumn[] indexColumnList2 = this.parseIndexColumnList();
                        final int length = indexColumnList2.length;
                        indexColumnList = Arrays.copyOf(indexColumnList, uniqueColumnCount + length);
                        System.arraycopy(indexColumnList2, 0, indexColumnList, uniqueColumnCount, length);
                    }
                }
                else if (primaryKey) {
                    uniqueColumnCount = indexColumnList.length;
                }
            }
            createIndex.setIndexColumns(indexColumnList);
            createIndex.setUniqueColumnCount(uniqueColumnCount);
            return createIndex;
        }
    }
    
    private boolean addRoleOrRight(final GrantRevoke grantRevoke) {
        if (this.readIf(69)) {
            grantRevoke.addRight(1);
            return true;
        }
        if (this.readIf("DELETE")) {
            grantRevoke.addRight(2);
            return true;
        }
        if (this.readIf("INSERT")) {
            grantRevoke.addRight(4);
            return true;
        }
        if (this.readIf("UPDATE")) {
            grantRevoke.addRight(8);
            return true;
        }
        if (this.readIf("CONNECT")) {
            return true;
        }
        if (this.readIf("RESOURCE")) {
            return true;
        }
        grantRevoke.addRoleName(this.readIdentifier());
        return false;
    }
    
    private GrantRevoke parseGrantRevoke(final int operationType) {
        final GrantRevoke grantRevoke = new GrantRevoke(this.session);
        grantRevoke.setOperationType(operationType);
        boolean addRoleOrRight;
        if (this.readIf(3)) {
            this.readIf("PRIVILEGES");
            grantRevoke.addRight(15);
            addRoleOrRight = true;
        }
        else if (this.readIf("ALTER")) {
            this.read(5);
            this.read("SCHEMA");
            grantRevoke.addRight(16);
            grantRevoke.addTable(null);
            addRoleOrRight = false;
        }
        else {
            addRoleOrRight = this.addRoleOrRight(grantRevoke);
            while (this.readIf(109)) {
                if (this.addRoleOrRight(grantRevoke) != addRoleOrRight) {
                    throw DbException.get(90072);
                }
            }
        }
        if (addRoleOrRight && this.readIf(60)) {
            if (this.readIf("SCHEMA")) {
                grantRevoke.setSchema(this.database.getSchema(this.readIdentifier()));
            }
            else {
                this.readIf(75);
                do {
                    grantRevoke.addTable(this.readTableOrView());
                } while (this.readIf(109));
            }
        }
        this.read((operationType == 49) ? 76 : 35);
        grantRevoke.setGranteeName(this.readIdentifier());
        return grantRevoke;
    }
    
    private TableValueConstructor parseValues() {
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        final ArrayList<Expression> valuesRow = this.parseValuesRow(Utils.newSmallArrayList());
        smallArrayList.add(valuesRow);
        final int size = valuesRow.size();
        while (this.readIf(109)) {
            final ArrayList<Expression> valuesRow2 = this.parseValuesRow(new ArrayList<Expression>(size));
            if (valuesRow2.size() != size) {
                throw DbException.get(21002);
            }
            smallArrayList.add(valuesRow2);
        }
        return new TableValueConstructor(this.session, (ArrayList<ArrayList<Expression>>)smallArrayList);
    }
    
    private ArrayList<Expression> parseValuesRow(final ArrayList<Expression> list) {
        if (!this.readIf(66, 105) && !this.readIf(105)) {
            list.add(this.readExpression());
            return list;
        }
        do {
            list.add(this.readExpression());
        } while (this.readIfMore());
        return list;
    }
    
    private Call parseCall() {
        final Call currentPrepared = new Call(this.session);
        this.currentPrepared = currentPrepared;
        if (this.readIf(75, 105)) {
            currentPrepared.setTableFunction(this.readTableFunction(1));
            return currentPrepared;
        }
        final int tokenIndex = this.tokenIndex;
        final boolean identifier = this.isIdentifier();
        try {
            currentPrepared.setExpression(this.readExpression());
        }
        catch (final DbException ex) {
            if (identifier && ex.getErrorCode() == 90022) {
                this.setTokenIndex(tokenIndex);
                String s = null;
                String s2 = this.readIdentifier();
                if (this.readIf(110)) {
                    s = s2;
                    s2 = this.readIdentifier();
                    if (this.readIf(110)) {
                        this.checkDatabaseName(s);
                        s = s2;
                        s2 = this.readIdentifier();
                    }
                }
                this.read(105);
                currentPrepared.setTableFunction(this.readTableFunction(s2, (s != null) ? this.database.getSchema(s) : null));
                return currentPrepared;
            }
            throw ex;
        }
        return currentPrepared;
    }
    
    private CreateRole parseCreateRole() {
        final CreateRole createRole = new CreateRole(this.session);
        createRole.setIfNotExists(this.readIfNotExists());
        createRole.setRoleName(this.readIdentifier());
        return createRole;
    }
    
    private CreateSchema parseCreateSchema() {
        final CreateSchema createSchema = new CreateSchema(this.session);
        createSchema.setIfNotExists(this.readIfNotExists());
        String authorization;
        if (this.readIf(9)) {
            authorization = this.readIdentifier();
            createSchema.setSchemaName(authorization);
            createSchema.setAuthorization(authorization);
        }
        else {
            createSchema.setSchemaName(this.readIdentifier());
            if (this.readIf(9)) {
                authorization = this.readIdentifier();
            }
            else {
                authorization = this.session.getUser().getName();
            }
        }
        createSchema.setAuthorization(authorization);
        if (this.readIf(89)) {
            createSchema.setTableEngineParams(this.readTableEngineParams());
        }
        return createSchema;
    }
    
    private ArrayList<String> readTableEngineParams() {
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        do {
            smallArrayList.add(this.readIdentifier());
        } while (this.readIf(109));
        return (ArrayList<String>)smallArrayList;
    }
    
    private CreateSequence parseCreateSequence() {
        final boolean ifNotExists = this.readIfNotExists();
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final CreateSequence createSequence = new CreateSequence(this.session, this.getSchema());
        createSequence.setIfNotExists(ifNotExists);
        createSequence.setSequenceName(identifierWithSchema);
        final SequenceOptions options = new SequenceOptions();
        this.parseSequenceOptions(options, createSequence, true, false);
        createSequence.setOptions(options);
        return createSequence;
    }
    
    private boolean readIfNotExists() {
        return this.readIf(40, 57, 30);
    }
    
    private CreateConstant parseCreateConstant() {
        final boolean ifNotExists = this.readIfNotExists();
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final Schema schema = this.getSchema();
        if (this.isKeyword(identifierWithSchema)) {
            throw DbException.get(90114, identifierWithSchema);
        }
        this.read(84);
        final Expression expression = this.readExpression();
        final CreateConstant createConstant = new CreateConstant(this.session, schema);
        createConstant.setConstantName(identifierWithSchema);
        createConstant.setExpression(expression);
        createConstant.setIfNotExists(ifNotExists);
        return createConstant;
    }
    
    private CreateAggregate parseCreateAggregate(final boolean force) {
        final boolean ifNotExists = this.readIfNotExists();
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final String upperName;
        if (this.isKeyword(identifierWithSchema) || BuiltinFunctions.isBuiltinFunction(this.database, upperName = this.upperName(identifierWithSchema)) || Aggregate.getAggregateType(upperName) != null) {
            throw DbException.get(90076, identifierWithSchema);
        }
        final CreateAggregate createAggregate = new CreateAggregate(this.session, this.getSchema());
        createAggregate.setForce(force);
        createAggregate.setName(identifierWithSchema);
        createAggregate.setIfNotExists(ifNotExists);
        this.read(33);
        createAggregate.setJavaClassMethod(this.readStringOrIdentifier());
        return createAggregate;
    }
    
    private CreateDomain parseCreateDomain() {
        final boolean ifNotExists = this.readIfNotExists();
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final Schema schema = this.getSchema();
        final CreateDomain createDomain = new CreateDomain(this.session, schema);
        createDomain.setIfNotExists(ifNotExists);
        createDomain.setTypeName(identifierWithSchema);
        this.readIf(7);
        final TypeInfo ifDataType = this.readIfDataType();
        if (ifDataType != null) {
            createDomain.setDataType(ifDataType);
        }
        else {
            createDomain.setParentDomain(this.getSchema().getDomain(this.readIdentifierWithSchema()));
        }
        if (this.readIf(25)) {
            createDomain.setDefaultExpression(this.readExpression());
        }
        if (this.readIf(60, "UPDATE")) {
            createDomain.setOnUpdateExpression(this.readExpression());
        }
        if (this.readIf("SELECTIVITY")) {
            this.readNonNegativeInt();
        }
        final String commentIf = this.readCommentIf();
        if (commentIf != null) {
            createDomain.setComment(commentIf);
        }
        while (true) {
            String identifier;
            if (this.readIf(14)) {
                identifier = this.readIdentifier();
                this.read(13);
            }
            else {
                if (!this.readIf(13)) {
                    break;
                }
                identifier = null;
            }
            final AlterDomainAddConstraint alterDomainAddConstraint = new AlterDomainAddConstraint(this.session, schema, ifNotExists);
            alterDomainAddConstraint.setConstraintName(identifier);
            alterDomainAddConstraint.setDomainName(identifierWithSchema);
            this.parseDomainConstraint = true;
            try {
                alterDomainAddConstraint.setCheckExpression(this.readExpression());
            }
            finally {
                this.parseDomainConstraint = false;
            }
            createDomain.addConstraintCommand(alterDomainAddConstraint);
        }
        return createDomain;
    }
    
    private CreateTrigger parseCreateTrigger(final boolean force) {
        final boolean ifNotExists = this.readIfNotExists();
        final String identifierWithSchema = this.readIdentifierWithSchema(null);
        final Schema schema = this.getSchema();
        boolean before;
        boolean insteadOf;
        if (this.readIf("INSTEAD", "OF")) {
            before = true;
            insteadOf = true;
        }
        else if (this.readIf("BEFORE")) {
            insteadOf = false;
            before = true;
        }
        else {
            this.read("AFTER");
            insteadOf = false;
            before = false;
        }
        int typeMask = 0;
        boolean onRollback = false;
        final boolean b = this.database.getMode().getEnum() == Mode.ModeEnum.PostgreSQL;
        do {
            if (this.readIf("INSERT")) {
                typeMask |= 0x1;
            }
            else if (this.readIf("UPDATE")) {
                typeMask |= 0x2;
            }
            else if (this.readIf("DELETE")) {
                typeMask |= 0x4;
            }
            else if (this.readIf(69)) {
                typeMask |= 0x8;
            }
            else {
                if (!this.readIf("ROLLBACK")) {
                    throw this.getSyntaxError();
                }
                onRollback = true;
            }
        } while (this.readIf(109) || (b && this.readIf(61)));
        this.read(60);
        final String identifierWithSchema2 = this.readIdentifierWithSchema();
        this.checkSchema(schema);
        final CreateTrigger createTrigger = new CreateTrigger(this.session, this.getSchema());
        createTrigger.setForce(force);
        createTrigger.setTriggerName(identifierWithSchema);
        createTrigger.setIfNotExists(ifNotExists);
        createTrigger.setInsteadOf(insteadOf);
        createTrigger.setBefore(before);
        createTrigger.setOnRollback(onRollback);
        createTrigger.setTypeMask(typeMask);
        createTrigger.setTableName(identifierWithSchema2);
        if (this.readIf(33, "EACH")) {
            if (this.readIf(66)) {
                createTrigger.setRowBased(true);
            }
            else {
                this.read("STATEMENT");
            }
        }
        if (this.readIf("QUEUE")) {
            createTrigger.setQueueSize(this.readNonNegativeInt());
        }
        createTrigger.setNoWait(this.readIf("NOWAIT"));
        if (this.readIf(7)) {
            createTrigger.setTriggerSource(this.readString());
        }
        else {
            this.read("CALL");
            createTrigger.setTriggerClassName(this.readStringOrIdentifier());
        }
        return createTrigger;
    }
    
    private CreateUser parseCreateUser() {
        final CreateUser createUser = new CreateUser(this.session);
        createUser.setIfNotExists(this.readIfNotExists());
        createUser.setUserName(this.readIdentifier());
        createUser.setComment(this.readCommentIf());
        if (this.readIf("PASSWORD")) {
            createUser.setPassword(this.readExpression());
        }
        else if (this.readIf("SALT")) {
            createUser.setSalt(this.readExpression());
            this.read("HASH");
            createUser.setHash(this.readExpression());
        }
        else {
            if (!this.readIf("IDENTIFIED")) {
                throw this.getSyntaxError();
            }
            this.read("BY");
            createUser.setPassword(ValueExpression.get(ValueVarchar.get(this.readIdentifier())));
        }
        if (this.readIf("ADMIN")) {
            createUser.setAdmin(true);
        }
        return createUser;
    }
    
    private CreateFunctionAlias parseCreateFunctionAlias(final boolean force) {
        final boolean ifNotExists = this.readIfNotExists();
        String aliasName;
        if (this.currentTokenType != 2) {
            aliasName = this.currentToken;
            this.read();
            this.schemaName = this.session.getCurrentSchemaName();
        }
        else {
            aliasName = this.readIdentifierWithSchema();
        }
        if (this.isReservedFunctionName(this.upperName(aliasName))) {
            throw DbException.get(90076, aliasName);
        }
        final CreateFunctionAlias createFunctionAlias = new CreateFunctionAlias(this.session, this.getSchema());
        createFunctionAlias.setForce(force);
        createFunctionAlias.setAliasName(aliasName);
        createFunctionAlias.setIfNotExists(ifNotExists);
        createFunctionAlias.setDeterministic(this.readIf("DETERMINISTIC"));
        this.readIf("NOBUFFER");
        if (this.readIf(7)) {
            createFunctionAlias.setSource(this.readString());
        }
        else {
            this.read(33);
            createFunctionAlias.setJavaClassMethod(this.readStringOrIdentifier());
        }
        return createFunctionAlias;
    }
    
    private String readStringOrIdentifier() {
        return (this.currentTokenType != 2) ? this.readString() : this.readIdentifier();
    }
    
    private boolean isReservedFunctionName(final String s) {
        final int tokenType = ParserUtil.getTokenType(s, false, false);
        if (tokenType != 2) {
            if (this.database.isAllowBuiltinAliasOverride()) {
                switch (tokenType) {
                    case 17:
                    case 21:
                    case 22:
                    case 24:
                    case 39:
                    case 51:
                    case 52:
                    case 54:
                    case 55:
                    case 68:
                    case 90: {
                        return false;
                    }
                }
            }
            return true;
        }
        return Aggregate.getAggregateType(s) != null || (BuiltinFunctions.isBuiltinFunction(this.database, s) && !this.database.isAllowBuiltinAliasOverride());
    }
    
    private Prepared parseWith() {
        final ArrayList list = new ArrayList();
        try {
            return this.parseWith1(list);
        }
        catch (final Throwable t) {
            CommandContainer.clearCTE(this.session, list);
            throw t;
        }
    }
    
    private Prepared parseWith1(final List<TableView> list) {
        this.readIf("RECURSIVE");
        final boolean b = !this.session.isParsingCreateView();
        do {
            list.add(this.parseSingleCommonTableExpression(b));
        } while (this.readIf(109));
        Collections.reverse(list);
        final int tokenIndex = this.tokenIndex;
        Prepared prepared;
        if (this.isQueryQuick()) {
            prepared = this.parseWithQuery();
        }
        else if (this.readIf("INSERT")) {
            prepared = this.parseInsert(tokenIndex);
            prepared.setPrepareAlways(true);
        }
        else if (this.readIf("UPDATE")) {
            prepared = this.parseUpdate(tokenIndex);
            prepared.setPrepareAlways(true);
        }
        else if (this.readIf("MERGE")) {
            prepared = this.parseMerge(tokenIndex);
            prepared.setPrepareAlways(true);
        }
        else if (this.readIf("DELETE")) {
            prepared = this.parseDelete(tokenIndex);
            prepared.setPrepareAlways(true);
        }
        else {
            if (!this.readIf("CREATE")) {
                throw DbException.get(42000, "WITH statement supports only SELECT, TABLE, VALUES, CREATE TABLE, INSERT, UPDATE, MERGE or DELETE statements");
            }
            if (!this.isToken(75)) {
                throw DbException.get(42000, "WITH statement supports only SELECT, TABLE, VALUES, CREATE TABLE, INSERT, UPDATE, MERGE or DELETE statements");
            }
            prepared = this.parseCreate();
            prepared.setPrepareAlways(true);
        }
        if (b) {
            if (this.cteCleanups == null) {
                this.cteCleanups = new ArrayList<TableView>(list.size());
            }
            this.cteCleanups.addAll(list);
        }
        return prepared;
    }
    
    private Prepared parseWithQuery() {
        final Query queryExpressionBodyAndEndOfQuery = this.parseQueryExpressionBodyAndEndOfQuery();
        queryExpressionBodyAndEndOfQuery.setPrepareAlways(true);
        queryExpressionBodyAndEndOfQuery.setNeverLazy(true);
        return queryExpressionBodyAndEndOfQuery;
    }
    
    private TableView parseSingleCommonTableExpression(final boolean b) {
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final Schema schema = this.getSchema();
        final ArrayList<Column> smallArrayList = Utils.newSmallArrayList();
        String[] array = null;
        if (this.readIf(105)) {
            final String[] columnList;
            array = (columnList = this.parseColumnList());
            for (int length = columnList.length, i = 0; i < length; ++i) {
                smallArrayList.add(new Column(columnList[i], TypeInfo.TYPE_VARCHAR));
            }
        }
        Table table;
        if (!b) {
            table = this.getSchema().findTableOrView(this.session, identifierWithSchema);
        }
        else {
            table = this.session.findLocalTempTable(identifierWithSchema);
        }
        if (table != null) {
            if (!(table instanceof TableView)) {
                throw DbException.get(42101, identifierWithSchema);
            }
            if (!((TableView)table).isTableExpression()) {
                throw DbException.get(42101, identifierWithSchema);
            }
            if (!b) {
                table.lock(this.session, 2);
                this.database.removeSchemaObject(this.session, table);
            }
            else {
                this.session.removeLocalTempTable(table);
            }
        }
        final Table shadowTableForRecursiveTableExpression = TableView.createShadowTableForRecursiveTableExpression(b, this.session, identifierWithSchema, schema, smallArrayList, this.database);
        final String[] array2 = { null };
        final BitSet initParametersScope = this.initParametersScope();
        List<Column> queryColumnTemplateList;
        ArrayList<Parameter> usedParameters = null;
        try {
            this.read(7);
            this.read(105);
            final Query query = this.parseQuery();
            if (!b) {
                query.session = this.session;
            }
            this.read(106);
            queryColumnTemplateList = QueryExpressionTable.createQueryColumnTemplateList(array, query, array2);
        }
        finally {
            usedParameters = this.getUsedParameters(initParametersScope);
            TableView.destroyShadowTableForRecursiveExpression(b, this.session, shadowTableForRecursiveTableExpression);
        }
        return this.createCTEView(identifierWithSchema, array2[0], usedParameters, queryColumnTemplateList, true, true, b);
    }
    
    private TableView createCTEView(final String s, final String s2, final ArrayList<Parameter> list, final List<Column> list2, final boolean b, final boolean b2, final boolean temporary) {
        final Schema schemaWithDefault = this.getSchemaWithDefault();
        final int allocateObjectId = this.database.allocateObjectId();
        final Column[] array = list2.toArray(new Column[0]);
        TableView tableView;
        synchronized (this.session) {
            tableView = new TableView(schemaWithDefault, allocateObjectId, s, s2, list, array, this.session, b, false, true, temporary);
            if (!tableView.isRecursiveQueryDetected() && b) {
                if (!temporary) {
                    this.database.addSchemaObject(this.session, tableView);
                    tableView.lock(this.session, 2);
                    this.database.removeSchemaObject(this.session, tableView);
                }
                else {
                    this.session.removeLocalTempTable(tableView);
                }
                tableView = new TableView(schemaWithDefault, allocateObjectId, s, s2, list, array, this.session, false, false, true, temporary);
            }
            this.database.unlockMeta(this.session);
        }
        tableView.setTableExpression(true);
        tableView.setTemporary(temporary);
        tableView.setHidden(true);
        tableView.setOnCommitDrop(false);
        if (b2) {
            if (!temporary) {
                this.database.addSchemaObject(this.session, tableView);
                tableView.unlock(this.session);
                this.database.unlockMeta(this.session);
            }
            else {
                this.session.addLocalTempTable(tableView);
            }
        }
        return tableView;
    }
    
    private CreateView parseCreateView(final boolean force, final boolean orReplace) {
        final boolean ifNotExists = this.readIfNotExists();
        final boolean if1 = this.readIf("TABLE_EXPRESSION");
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final CreateView createView = new CreateView(this.session, this.getSchema());
        (this.createView = createView).setViewName(identifierWithSchema);
        createView.setIfNotExists(ifNotExists);
        createView.setComment(this.readCommentIf());
        createView.setOrReplace(orReplace);
        createView.setForce(force);
        createView.setTableExpression(if1);
        if (this.readIf(105)) {
            createView.setColumnNames(this.parseColumnList());
        }
        this.read(7);
        final String cache = StringUtils.cache(this.sqlCommand.substring(this.token.start()));
        try {
            this.session.setParsingCreateView(true);
            Query query;
            try {
                query = this.parseQuery();
                query.prepare();
            }
            finally {
                this.session.setParsingCreateView(false);
            }
            createView.setSelect(query);
        }
        catch (final DbException ex) {
            if (!force) {
                throw ex;
            }
            createView.setSelectSQL(cache);
            while (this.currentTokenType != 93) {
                this.read();
            }
        }
        return createView;
    }
    
    private TransactionCommand parseCheckpoint() {
        TransactionCommand transactionCommand;
        if (this.readIf("SYNC")) {
            transactionCommand = new TransactionCommand(this.session, 76);
        }
        else {
            transactionCommand = new TransactionCommand(this.session, 73);
        }
        return transactionCommand;
    }
    
    private Prepared parseAlter() {
        if (this.readIf(75)) {
            return this.parseAlterTable();
        }
        if (this.readIf(82)) {
            return this.parseAlterUser();
        }
        if (this.readIf("INDEX")) {
            return this.parseAlterIndex();
        }
        if (this.readIf("SCHEMA")) {
            return this.parseAlterSchema();
        }
        if (this.readIf("SEQUENCE")) {
            return this.parseAlterSequence();
        }
        if (this.readIf("VIEW")) {
            return this.parseAlterView();
        }
        if (this.readIf("DOMAIN")) {
            return this.parseAlterDomain();
        }
        throw this.getSyntaxError();
    }
    
    private void checkSchema(final Schema schema) {
        if (schema != null && this.getSchema() != schema) {
            throw DbException.get(90080);
        }
    }
    
    private AlterIndexRename parseAlterIndex() {
        final boolean ifExists = this.readIfExists(false);
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final Schema schema = this.getSchema();
        final AlterIndexRename alterIndexRename = new AlterIndexRename(this.session);
        alterIndexRename.setOldSchema(schema);
        alterIndexRename.setOldName(identifierWithSchema);
        alterIndexRename.setIfExists(ifExists);
        this.read("RENAME");
        this.read(76);
        final String identifierWithSchema2 = this.readIdentifierWithSchema(schema.getName());
        this.checkSchema(schema);
        alterIndexRename.setNewName(identifierWithSchema2);
        return alterIndexRename;
    }
    
    private DefineCommand parseAlterDomain() {
        final boolean ifExists = this.readIfExists(false);
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final Schema schema = this.getSchema();
        if (this.readIf("ADD")) {
            boolean ifNotExists = false;
            String identifierWithSchema2 = null;
            String commentIf = null;
            if (this.readIf(14)) {
                ifNotExists = this.readIfNotExists();
                identifierWithSchema2 = this.readIdentifierWithSchema(schema.getName());
                this.checkSchema(schema);
                commentIf = this.readCommentIf();
            }
            this.read(13);
            final AlterDomainAddConstraint alterDomainAddConstraint = new AlterDomainAddConstraint(this.session, schema, ifNotExists);
            alterDomainAddConstraint.setDomainName(identifierWithSchema);
            alterDomainAddConstraint.setConstraintName(identifierWithSchema2);
            this.parseDomainConstraint = true;
            try {
                alterDomainAddConstraint.setCheckExpression(this.readExpression());
            }
            finally {
                this.parseDomainConstraint = false;
            }
            alterDomainAddConstraint.setIfDomainExists(ifExists);
            alterDomainAddConstraint.setComment(commentIf);
            if (this.readIf("NOCHECK")) {
                alterDomainAddConstraint.setCheckExisting(false);
            }
            else {
                this.readIf(13);
                alterDomainAddConstraint.setCheckExisting(true);
            }
            return alterDomainAddConstraint;
        }
        if (this.readIf("DROP")) {
            if (this.readIf(14)) {
                final boolean ifExists2 = this.readIfExists(false);
                final String identifierWithSchema3 = this.readIdentifierWithSchema(schema.getName());
                this.checkSchema(schema);
                final AlterDomainDropConstraint alterDomainDropConstraint = new AlterDomainDropConstraint(this.session, this.getSchema(), ifExists2);
                alterDomainDropConstraint.setConstraintName(identifierWithSchema3);
                alterDomainDropConstraint.setDomainName(identifierWithSchema);
                alterDomainDropConstraint.setIfDomainExists(ifExists);
                return alterDomainDropConstraint;
            }
            if (this.readIf(25)) {
                final AlterDomainExpressions alterDomainExpressions = new AlterDomainExpressions(this.session, schema, 94);
                alterDomainExpressions.setDomainName(identifierWithSchema);
                alterDomainExpressions.setIfDomainExists(ifExists);
                alterDomainExpressions.setExpression(null);
                return alterDomainExpressions;
            }
            if (this.readIf(60, "UPDATE")) {
                final AlterDomainExpressions alterDomainExpressions2 = new AlterDomainExpressions(this.session, schema, 95);
                alterDomainExpressions2.setDomainName(identifierWithSchema);
                alterDomainExpressions2.setIfDomainExists(ifExists);
                alterDomainExpressions2.setExpression(null);
                return alterDomainExpressions2;
            }
        }
        else if (this.readIf("RENAME")) {
            if (this.readIf(14)) {
                final String identifierWithSchema4 = this.readIdentifierWithSchema(schema.getName());
                this.checkSchema(schema);
                this.read(76);
                final AlterDomainRenameConstraint alterDomainRenameConstraint = new AlterDomainRenameConstraint(this.session, schema);
                alterDomainRenameConstraint.setDomainName(identifierWithSchema);
                alterDomainRenameConstraint.setIfDomainExists(ifExists);
                alterDomainRenameConstraint.setConstraintName(identifierWithSchema4);
                alterDomainRenameConstraint.setNewConstraintName(this.readIdentifier());
                return alterDomainRenameConstraint;
            }
            this.read(76);
            final String identifierWithSchema5 = this.readIdentifierWithSchema(schema.getName());
            this.checkSchema(schema);
            final AlterDomainRename alterDomainRename = new AlterDomainRename(this.session, this.getSchema());
            alterDomainRename.setDomainName(identifierWithSchema);
            alterDomainRename.setIfDomainExists(ifExists);
            alterDomainRename.setNewDomainName(identifierWithSchema5);
            return alterDomainRename;
        }
        else {
            this.read(71);
            if (this.readIf(25)) {
                final AlterDomainExpressions alterDomainExpressions3 = new AlterDomainExpressions(this.session, schema, 94);
                alterDomainExpressions3.setDomainName(identifierWithSchema);
                alterDomainExpressions3.setIfDomainExists(ifExists);
                alterDomainExpressions3.setExpression(this.readExpression());
                return alterDomainExpressions3;
            }
            if (this.readIf(60, "UPDATE")) {
                final AlterDomainExpressions alterDomainExpressions4 = new AlterDomainExpressions(this.session, schema, 95);
                alterDomainExpressions4.setDomainName(identifierWithSchema);
                alterDomainExpressions4.setIfDomainExists(ifExists);
                alterDomainExpressions4.setExpression(this.readExpression());
                return alterDomainExpressions4;
            }
        }
        throw this.getSyntaxError();
    }
    
    private DefineCommand parseAlterView() {
        final boolean ifExists = this.readIfExists(false);
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final Schema schema = this.getSchema();
        final Table tableOrView = schema.findTableOrView(this.session, identifierWithSchema);
        if (!(tableOrView instanceof TableView) && !ifExists) {
            throw DbException.get(90037, identifierWithSchema);
        }
        if (this.readIf("RENAME", 76)) {
            final String identifierWithSchema2 = this.readIdentifierWithSchema(schema.getName());
            this.checkSchema(schema);
            final AlterTableRename alterTableRename = new AlterTableRename(this.session, this.getSchema());
            alterTableRename.setTableName(identifierWithSchema);
            alterTableRename.setNewTableName(identifierWithSchema2);
            alterTableRename.setIfTableExists(ifExists);
            return alterTableRename;
        }
        this.read("RECOMPILE");
        final TableView view = (TableView)tableOrView;
        final AlterView alterView = new AlterView(this.session);
        alterView.setIfExists(ifExists);
        alterView.setView(view);
        return alterView;
    }
    
    private Prepared parseAlterSchema() {
        final boolean ifExists = this.readIfExists(false);
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final Schema schema = this.getSchema();
        this.read("RENAME");
        this.read(76);
        final String identifierWithSchema2 = this.readIdentifierWithSchema(schema.getName());
        final Schema schema2 = this.findSchema(identifierWithSchema);
        if (schema2 != null) {
            final AlterSchemaRename alterSchemaRename = new AlterSchemaRename(this.session);
            alterSchemaRename.setOldSchema(schema2);
            this.checkSchema(schema);
            alterSchemaRename.setNewName(identifierWithSchema2);
            return alterSchemaRename;
        }
        if (ifExists) {
            return new NoOperation(this.session);
        }
        throw DbException.get(90079, identifierWithSchema);
    }
    
    private AlterSequence parseAlterSequence() {
        final boolean ifExists = this.readIfExists(false);
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final AlterSequence alterSequence = new AlterSequence(this.session, this.getSchema());
        alterSequence.setSequenceName(identifierWithSchema);
        alterSequence.setIfExists(ifExists);
        final SequenceOptions options = new SequenceOptions();
        this.parseSequenceOptions(options, null, false, false);
        alterSequence.setOptions(options);
        return alterSequence;
    }
    
    private boolean parseSequenceOptions(final SequenceOptions sequenceOptions, final CreateSequence createSequence, final boolean b, final boolean b2) {
        boolean b3 = false;
        while (true) {
            if (b && this.readIf(7)) {
                final TypeInfo dataType = this.parseDataType();
                if (!DataType.isNumericType(dataType.getValueType())) {
                    throw DbException.getUnsupportedException(dataType.getSQL(new StringBuilder("CREATE SEQUENCE AS "), 3).toString());
                }
                sequenceOptions.setDataType(dataType);
            }
            else if (this.readIf("START", 89)) {
                sequenceOptions.setStartValue(this.readExpression());
            }
            else if (this.readIf("RESTART")) {
                sequenceOptions.setRestartValue(this.readIf(89) ? this.readExpression() : ValueExpression.DEFAULT);
            }
            else if (createSequence == null || !this.parseCreateSequenceOption(createSequence)) {
                if (b2) {
                    final int tokenIndex = this.tokenIndex;
                    if (!this.readIf(71)) {
                        break;
                    }
                    if (!this.parseBasicSequenceOption(sequenceOptions)) {
                        this.setTokenIndex(tokenIndex);
                        break;
                    }
                }
                else if (!this.parseBasicSequenceOption(sequenceOptions)) {
                    break;
                }
            }
            b3 = true;
        }
        return b3;
    }
    
    private boolean parseCreateSequenceOption(final CreateSequence createSequence) {
        if (this.readIf("BELONGS_TO_TABLE")) {
            createSequence.setBelongsToTable(true);
        }
        else if (!this.readIf(62)) {
            return false;
        }
        return true;
    }
    
    private boolean parseBasicSequenceOption(final SequenceOptions sequenceOptions) {
        if (this.readIf("INCREMENT")) {
            this.readIf("BY");
            sequenceOptions.setIncrement(this.readExpression());
        }
        else if (this.readIf("MINVALUE")) {
            sequenceOptions.setMinValue(this.readExpression());
        }
        else if (this.readIf("MAXVALUE")) {
            sequenceOptions.setMaxValue(this.readExpression());
        }
        else if (this.readIf("CYCLE")) {
            sequenceOptions.setCycle(Sequence.Cycle.CYCLE);
        }
        else if (this.readIf("NO")) {
            if (this.readIf("MINVALUE")) {
                sequenceOptions.setMinValue(ValueExpression.NULL);
            }
            else if (this.readIf("MAXVALUE")) {
                sequenceOptions.setMaxValue(ValueExpression.NULL);
            }
            else if (this.readIf("CYCLE")) {
                sequenceOptions.setCycle(Sequence.Cycle.NO_CYCLE);
            }
            else {
                if (!this.readIf("CACHE")) {
                    throw this.getSyntaxError();
                }
                sequenceOptions.setCacheSize(ValueExpression.get(ValueBigint.get(1L)));
            }
        }
        else if (this.readIf("EXHAUSTED")) {
            sequenceOptions.setCycle(Sequence.Cycle.EXHAUSTED);
        }
        else if (this.readIf("CACHE")) {
            sequenceOptions.setCacheSize(this.readExpression());
        }
        else if (this.readIf("NOMINVALUE")) {
            sequenceOptions.setMinValue(ValueExpression.NULL);
        }
        else if (this.readIf("NOMAXVALUE")) {
            sequenceOptions.setMaxValue(ValueExpression.NULL);
        }
        else if (this.readIf("NOCYCLE")) {
            sequenceOptions.setCycle(Sequence.Cycle.NO_CYCLE);
        }
        else {
            if (!this.readIf("NOCACHE")) {
                return false;
            }
            sequenceOptions.setCacheSize(ValueExpression.get(ValueBigint.get(1L)));
        }
        return true;
    }
    
    private AlterUser parseAlterUser() {
        final String identifier = this.readIdentifier();
        if (this.readIf(71)) {
            final AlterUser alterUser = new AlterUser(this.session);
            alterUser.setType(19);
            alterUser.setUser(this.database.getUser(identifier));
            if (this.readIf("PASSWORD")) {
                alterUser.setPassword(this.readExpression());
            }
            else {
                if (!this.readIf("SALT")) {
                    throw this.getSyntaxError();
                }
                alterUser.setSalt(this.readExpression());
                this.read("HASH");
                alterUser.setHash(this.readExpression());
            }
            return alterUser;
        }
        if (this.readIf("RENAME", 76)) {
            final AlterUser alterUser2 = new AlterUser(this.session);
            alterUser2.setType(18);
            alterUser2.setUser(this.database.getUser(identifier));
            alterUser2.setNewName(this.readIdentifier());
            return alterUser2;
        }
        if (this.readIf("ADMIN")) {
            final AlterUser alterUser3 = new AlterUser(this.session);
            alterUser3.setType(17);
            alterUser3.setUser(this.database.getUser(identifier));
            if (this.readIf(77)) {
                alterUser3.setAdmin(true);
            }
            else {
                if (!this.readIf(31)) {
                    throw this.getSyntaxError();
                }
                alterUser3.setAdmin(false);
            }
            return alterUser3;
        }
        throw this.getSyntaxError();
    }
    
    private void readIfEqualOrTo() {
        if (!this.readIf(95)) {
            this.readIf(76);
        }
    }
    
    private Prepared parseSet() {
        if (this.readIf(101)) {
            final Set set = new Set(this.session, 29);
            set.setString(this.readIdentifier());
            this.readIfEqualOrTo();
            set.setExpression(this.readExpression());
            return set;
        }
        if (this.readIf("AUTOCOMMIT")) {
            this.readIfEqualOrTo();
            return new TransactionCommand(this.session, this.readBooleanSetting() ? 69 : 70);
        }
        if (this.readIf("EXCLUSIVE")) {
            this.readIfEqualOrTo();
            final Set set2 = new Set(this.session, 27);
            set2.setExpression(this.readExpression());
            return set2;
        }
        if (this.readIf("IGNORECASE")) {
            this.readIfEqualOrTo();
            final Set set3 = new Set(this.session, 0);
            set3.setInt(this.readBooleanSetting() ? 1 : 0);
            return set3;
        }
        if (this.readIf("PASSWORD")) {
            this.readIfEqualOrTo();
            final AlterUser alterUser = new AlterUser(this.session);
            alterUser.setType(19);
            alterUser.setUser(this.session.getUser());
            alterUser.setPassword(this.readExpression());
            return alterUser;
        }
        if (this.readIf("SALT")) {
            this.readIfEqualOrTo();
            final AlterUser alterUser2 = new AlterUser(this.session);
            alterUser2.setType(19);
            alterUser2.setUser(this.session.getUser());
            alterUser2.setSalt(this.readExpression());
            this.read("HASH");
            alterUser2.setHash(this.readExpression());
            return alterUser2;
        }
        if (this.readIf("MODE")) {
            this.readIfEqualOrTo();
            final Set set4 = new Set(this.session, 2);
            set4.setString(this.readIdentifier());
            return set4;
        }
        if (this.readIf("DATABASE")) {
            this.readIfEqualOrTo();
            this.read("COLLATION");
            return this.parseSetCollation();
        }
        if (this.readIf("COLLATION")) {
            this.readIfEqualOrTo();
            return this.parseSetCollation();
        }
        if (this.readIf("CLUSTER")) {
            this.readIfEqualOrTo();
            final Set set5 = new Set(this.session, 12);
            set5.setString(this.readString());
            return set5;
        }
        if (this.readIf("DATABASE_EVENT_LISTENER")) {
            this.readIfEqualOrTo();
            final Set set6 = new Set(this.session, 14);
            set6.setString(this.readString());
            return set6;
        }
        if (this.readIf("ALLOW_LITERALS")) {
            this.readIfEqualOrTo();
            final Set set7 = new Set(this.session, 21);
            int nonNegativeInt;
            if (this.readIf(3)) {
                nonNegativeInt = 2;
            }
            else if (this.readIf("NONE")) {
                nonNegativeInt = 0;
            }
            else if (this.readIf("NUMBERS")) {
                nonNegativeInt = 1;
            }
            else {
                nonNegativeInt = this.readNonNegativeInt();
            }
            set7.setInt(nonNegativeInt);
            return set7;
        }
        if (this.readIf("DEFAULT_TABLE_TYPE")) {
            this.readIfEqualOrTo();
            final Set set8 = new Set(this.session, 6);
            int nonNegativeInt2;
            if (this.readIf("MEMORY")) {
                nonNegativeInt2 = 1;
            }
            else if (this.readIf("CACHED")) {
                nonNegativeInt2 = 0;
            }
            else {
                nonNegativeInt2 = this.readNonNegativeInt();
            }
            set8.setInt(nonNegativeInt2);
            return set8;
        }
        if (this.readIf("SCHEMA")) {
            this.readIfEqualOrTo();
            final Set set9 = new Set(this.session, 22);
            set9.setExpression(this.readExpressionOrIdentifier());
            return set9;
        }
        if (this.readIf("CATALOG")) {
            this.readIfEqualOrTo();
            final Set set10 = new Set(this.session, 40);
            set10.setExpression(this.readExpressionOrIdentifier());
            return set10;
        }
        if (this.readIf(SetTypes.getTypeName(24))) {
            this.readIfEqualOrTo();
            final Set set11 = new Set(this.session, 24);
            final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
            do {
                smallArrayList.add(this.readIdentifier());
            } while (this.readIf(109));
            set11.setStringArray(smallArrayList.toArray(new String[0]));
            return set11;
        }
        if (this.readIf("JAVA_OBJECT_SERIALIZER")) {
            this.readIfEqualOrTo();
            final Set set12 = new Set(this.session, 32);
            set12.setString(this.readString());
            return set12;
        }
        if (this.readIf("IGNORE_CATALOGS")) {
            this.readIfEqualOrTo();
            final Set set13 = new Set(this.session, 39);
            set13.setInt(this.readBooleanSetting() ? 1 : 0);
            return set13;
        }
        if (this.readIf("SESSION")) {
            this.read("CHARACTERISTICS");
            this.read(7);
            this.read("TRANSACTION");
            return this.parseSetTransactionMode();
        }
        if (this.readIf("TRANSACTION")) {
            return this.parseSetTransactionMode();
        }
        if (this.readIf("TIME")) {
            this.read("ZONE");
            final Set set14 = new Set(this.session, 42);
            if (!this.readIf("LOCAL")) {
                set14.setExpression(this.readExpression());
            }
            return set14;
        }
        if (this.readIf("NON_KEYWORDS")) {
            this.readIfEqualOrTo();
            final Set set15 = new Set(this.session, 41);
            final ArrayList<Object> smallArrayList2 = Utils.newSmallArrayList();
            Label_1027: {
                if (this.currentTokenType != 93 && this.currentTokenType != 115) {
                    while (this.currentTokenType >= 2 && this.currentTokenType <= 91) {
                        smallArrayList2.add(StringUtils.toUpperEnglish(this.currentToken));
                        this.read();
                        if (!this.readIf(109)) {
                            break Label_1027;
                        }
                    }
                    throw this.getSyntaxError();
                }
            }
            set15.setStringArray(smallArrayList2.toArray(new String[0]));
            return set15;
        }
        if (this.readIf("DEFAULT_NULL_ORDERING")) {
            this.readIfEqualOrTo();
            final Set set16 = new Set(this.session, 44);
            set16.setString(this.readIdentifier());
            return set16;
        }
        if (this.readIf("LOG")) {
            throw DbException.getUnsupportedException("LOG");
        }
        final String upperName = this.upperName(this.currentToken);
        if (ConnectionInfo.isIgnoredByParser(upperName)) {
            this.read();
            this.readIfEqualOrTo();
            this.read();
            return new NoOperation(this.session);
        }
        final int type = SetTypes.getType(upperName);
        if (type >= 0) {
            this.read();
            this.readIfEqualOrTo();
            final Set set17 = new Set(this.session, type);
            set17.setExpression(this.readExpression());
            return set17;
        }
        final Mode.ModeEnum enum1 = this.database.getMode().getEnum();
        if (enum1 != Mode.ModeEnum.REGULAR) {
            final Prepared setCompatibility = this.readSetCompatibility(enum1);
            if (setCompatibility != null) {
                return setCompatibility;
            }
        }
        if (this.session.isQuirksMode()) {
            final String s = upperName;
            switch (s) {
                case "BINARY_COLLATION":
                case "UUID_COLLATION": {
                    this.read();
                    this.readIfEqualOrTo();
                    this.readIdentifier();
                    return new NoOperation(this.session);
                }
            }
        }
        throw this.getSyntaxError();
    }
    
    private Prepared parseSetTransactionMode() {
        this.read("ISOLATION");
        this.read("LEVEL");
        IsolationLevel isolationLevel;
        if (this.readIf("READ")) {
            if (this.readIf("UNCOMMITTED")) {
                isolationLevel = IsolationLevel.READ_UNCOMMITTED;
            }
            else {
                this.read("COMMITTED");
                isolationLevel = IsolationLevel.READ_COMMITTED;
            }
        }
        else if (this.readIf("REPEATABLE")) {
            this.read("READ");
            isolationLevel = IsolationLevel.REPEATABLE_READ;
        }
        else if (this.readIf("SNAPSHOT")) {
            isolationLevel = IsolationLevel.SNAPSHOT;
        }
        else {
            this.read("SERIALIZABLE");
            isolationLevel = IsolationLevel.SERIALIZABLE;
        }
        return new SetSessionCharacteristics(this.session, isolationLevel);
    }
    
    private Expression readExpressionOrIdentifier() {
        if (this.isIdentifier()) {
            return ValueExpression.get(ValueVarchar.get(this.readIdentifier()));
        }
        return this.readExpression();
    }
    
    private Prepared parseUse() {
        this.readIfEqualOrTo();
        final Set set = new Set(this.session, 22);
        set.setExpression(ValueExpression.get(ValueVarchar.get(this.readIdentifier())));
        return set;
    }
    
    private Set parseSetCollation() {
        final Set set = new Set(this.session, 11);
        final String identifier = this.readIdentifier();
        set.setString(identifier);
        if (this.equalsToken(identifier, "OFF")) {
            return set;
        }
        final Collator collator = CompareMode.getCollator(identifier);
        if (collator == null) {
            throw DbException.getInvalidValueException("collation", identifier);
        }
        if (this.readIf("STRENGTH")) {
            if (this.readIf(63)) {
                set.setInt(0);
            }
            else if (this.readIf("SECONDARY")) {
                set.setInt(1);
            }
            else if (this.readIf("TERTIARY")) {
                set.setInt(2);
            }
            else if (this.readIf("IDENTICAL")) {
                set.setInt(3);
            }
        }
        else {
            set.setInt(collator.getStrength());
        }
        return set;
    }
    
    private Prepared readSetCompatibility(final Mode.ModeEnum modeEnum) {
        switch (modeEnum) {
            case Derby: {
                if (this.readIf("CREATE")) {
                    this.readIfEqualOrTo();
                    this.read();
                    return new NoOperation(this.session);
                }
                break;
            }
            case HSQLDB: {
                if (this.readIf("LOGSIZE")) {
                    this.readIfEqualOrTo();
                    final Set set = new Set(this.session, 1);
                    set.setExpression(this.readExpression());
                    return set;
                }
                break;
            }
            case MySQL: {
                if (this.readIf("FOREIGN_KEY_CHECKS")) {
                    this.readIfEqualOrTo();
                    final Set set2 = new Set(this.session, 25);
                    set2.setExpression(this.readExpression());
                    return set2;
                }
                if (this.readIf("NAMES")) {
                    this.readIfEqualOrTo();
                    this.read();
                    return new NoOperation(this.session);
                }
                break;
            }
            case PostgreSQL: {
                if (this.readIf("STATEMENT_TIMEOUT")) {
                    this.readIfEqualOrTo();
                    final Set set3 = new Set(this.session, 30);
                    set3.setInt(this.readNonNegativeInt());
                    return set3;
                }
                if (this.readIf("CLIENT_ENCODING") || this.readIf("CLIENT_MIN_MESSAGES") || this.readIf("JOIN_COLLAPSE_LIMIT")) {
                    this.readIfEqualOrTo();
                    this.read();
                    return new NoOperation(this.session);
                }
                if (this.readIf("DATESTYLE")) {
                    this.readIfEqualOrTo();
                    if (!this.readIf("ISO") && !this.equalsToken(this.readString(), "ISO")) {
                        throw this.getSyntaxError();
                    }
                    return new NoOperation(this.session);
                }
                else {
                    if (this.readIf("SEARCH_PATH")) {
                        this.readIfEqualOrTo();
                        final Set set4 = new Set(this.session, 24);
                        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
                        final String sysIdentifier = this.database.sysIdentifier("PG_CATALOG");
                        boolean b = false;
                        do {
                            final String e = (this.currentTokenType == 94) ? this.readString() : this.readIdentifier();
                            if ("$user".equals(e)) {
                                continue;
                            }
                            if (sysIdentifier.equals(e)) {
                                b = true;
                            }
                            smallArrayList.add(e);
                        } while (this.readIf(109));
                        if (!b && this.database.findSchema(sysIdentifier) != null) {
                            smallArrayList.add(0, sysIdentifier);
                        }
                        set4.setStringArray(smallArrayList.toArray(new String[0]));
                        return set4;
                    }
                    break;
                }
                break;
            }
        }
        return null;
    }
    
    private RunScriptCommand parseRunScript() {
        final RunScriptCommand runScriptCommand = new RunScriptCommand(this.session);
        this.read(35);
        runScriptCommand.setFileNameExpr(this.readExpression());
        if (this.readIf("COMPRESSION")) {
            runScriptCommand.setCompressionAlgorithm(this.readIdentifier());
        }
        if (this.readIf("CIPHER")) {
            runScriptCommand.setCipher(this.readIdentifier());
            if (this.readIf("PASSWORD")) {
                runScriptCommand.setPassword(this.readExpression());
            }
        }
        if (this.readIf("CHARSET")) {
            runScriptCommand.setCharset(Charset.forName(this.readString()));
        }
        if (this.readIf("FROM_1X")) {
            runScriptCommand.setFrom1X();
        }
        else {
            if (this.readIf("QUIRKS_MODE")) {
                runScriptCommand.setQuirksMode(true);
            }
            if (this.readIf("VARIABLE_BINARY")) {
                runScriptCommand.setVariableBinary(true);
            }
        }
        return runScriptCommand;
    }
    
    private ScriptCommand parseScript() {
        final ScriptCommand scriptCommand = new ScriptCommand(this.session);
        boolean data = true;
        boolean passwords = true;
        boolean settings = true;
        boolean version = true;
        boolean drop = false;
        boolean simple = false;
        boolean withColumns = false;
        if (this.readIf("NODATA")) {
            data = false;
        }
        else {
            if (this.readIf("SIMPLE")) {
                simple = true;
            }
            if (this.readIf("COLUMNS")) {
                withColumns = true;
            }
        }
        if (this.readIf("NOPASSWORDS")) {
            passwords = false;
        }
        if (this.readIf("NOSETTINGS")) {
            settings = false;
        }
        if (this.readIf("NOVERSION")) {
            version = false;
        }
        if (this.readIf("DROP")) {
            drop = true;
        }
        if (this.readIf("BLOCKSIZE")) {
            scriptCommand.setLobBlockSize(this.readLong());
        }
        scriptCommand.setData(data);
        scriptCommand.setPasswords(passwords);
        scriptCommand.setSettings(settings);
        scriptCommand.setVersion(version);
        scriptCommand.setDrop(drop);
        scriptCommand.setSimple(simple);
        scriptCommand.setWithColumns(withColumns);
        if (this.readIf(76)) {
            scriptCommand.setFileNameExpr(this.readExpression());
            if (this.readIf("COMPRESSION")) {
                scriptCommand.setCompressionAlgorithm(this.readIdentifier());
            }
            if (this.readIf("CIPHER")) {
                scriptCommand.setCipher(this.readIdentifier());
                if (this.readIf("PASSWORD")) {
                    scriptCommand.setPassword(this.readExpression());
                }
            }
            if (this.readIf("CHARSET")) {
                scriptCommand.setCharset(Charset.forName(this.readString()));
            }
        }
        if (this.readIf("SCHEMA")) {
            final HashSet<String> schemaNames = new HashSet<String>();
            do {
                schemaNames.add(this.readIdentifier());
            } while (this.readIf(109));
            scriptCommand.setSchemaNames(schemaNames);
        }
        else if (this.readIf(75)) {
            final ArrayList<Table> smallArrayList = Utils.newSmallArrayList();
            do {
                smallArrayList.add(this.readTableOrView());
            } while (this.readIf(109));
            scriptCommand.setTables(smallArrayList);
        }
        return scriptCommand;
    }
    
    private boolean isDualTable(final String s) {
        return ((this.schemaName == null || this.equalsToken(this.schemaName, "SYS")) && this.equalsToken("DUAL", s)) || (this.database.getMode().sysDummy1 && (this.schemaName == null || this.equalsToken(this.schemaName, "SYSIBM")) && this.equalsToken("SYSDUMMY1", s));
    }
    
    private Table readTableOrView() {
        return this.readTableOrView(this.readIdentifierWithSchema(null));
    }
    
    private Table readTableOrView(final String s) {
        if (this.schemaName != null) {
            final Table resolveTableOrView = this.getSchema().resolveTableOrView(this.session, s);
            if (resolveTableOrView != null) {
                return resolveTableOrView;
            }
        }
        else {
            final Table resolveTableOrView2 = this.database.getSchema(this.session.getCurrentSchemaName()).resolveTableOrView(this.session, s);
            if (resolveTableOrView2 != null) {
                return resolveTableOrView2;
            }
            final String[] schemaSearchPath = this.session.getSchemaSearchPath();
            if (schemaSearchPath != null) {
                final String[] array = schemaSearchPath;
                for (int length = array.length, i = 0; i < length; ++i) {
                    final Table resolveTableOrView3 = this.database.getSchema(array[i]).resolveTableOrView(this.session, s);
                    if (resolveTableOrView3 != null) {
                        return resolveTableOrView3;
                    }
                }
            }
        }
        if (this.isDualTable(s)) {
            return new DualTable(this.database);
        }
        throw this.getTableOrViewNotFoundDbException(s);
    }
    
    private DbException getTableOrViewNotFoundDbException(final String s) {
        if (this.schemaName != null) {
            return this.getTableOrViewNotFoundDbException(this.schemaName, s);
        }
        final String currentSchemaName = this.session.getCurrentSchemaName();
        final String[] schemaSearchPath = this.session.getSchemaSearchPath();
        if (schemaSearchPath == null) {
            return this.getTableOrViewNotFoundDbException(Collections.singleton(currentSchemaName), s);
        }
        final LinkedHashSet set = new LinkedHashSet();
        set.add(currentSchemaName);
        set.addAll(Arrays.asList(schemaSearchPath));
        return this.getTableOrViewNotFoundDbException(set, s);
    }
    
    private DbException getTableOrViewNotFoundDbException(final String o, final String s) {
        return this.getTableOrViewNotFoundDbException(Collections.singleton(o), s);
    }
    
    private DbException getTableOrViewNotFoundDbException(final java.util.Set<String> set, final String s) {
        if (this.database == null || this.database.getFirstUserTable() == null) {
            return DbException.get(42104, s);
        }
        if (this.database.getSettings().caseInsensitiveIdentifiers) {
            return DbException.get(42102, s);
        }
        final TreeSet elements = new TreeSet();
        final Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()) {
            this.findTableNameCandidates(iterator.next(), s, elements);
        }
        if (elements.isEmpty()) {
            return DbException.get(42102, s);
        }
        return DbException.get(42103, s, String.join(", ", elements));
    }
    
    private void findTableNameCandidates(final String s, final String s2, final java.util.Set<String> set) {
        final Schema schema = this.database.getSchema(s);
        final String upperEnglish = StringUtils.toUpperEnglish(s2);
        final Iterator<Table> iterator = schema.getAllTablesAndViews(this.session).iterator();
        while (iterator.hasNext()) {
            final String name = iterator.next().getName();
            if (upperEnglish.equals(StringUtils.toUpperEnglish(name))) {
                set.add(name);
            }
        }
    }
    
    private UserDefinedFunction findUserDefinedFunctionWithinPath(Schema schema, final String s) {
        if (schema != null) {
            return schema.findFunctionOrAggregate(s);
        }
        schema = this.database.getSchema(this.session.getCurrentSchemaName());
        final UserDefinedFunction functionOrAggregate = schema.findFunctionOrAggregate(s);
        if (functionOrAggregate != null) {
            return functionOrAggregate;
        }
        final String[] schemaSearchPath = this.session.getSchemaSearchPath();
        if (schemaSearchPath != null) {
            final String[] array = schemaSearchPath;
            for (int length = array.length, i = 0; i < length; ++i) {
                final Schema schema2 = this.database.getSchema(array[i]);
                if (schema2 != schema) {
                    final UserDefinedFunction functionOrAggregate2 = schema2.findFunctionOrAggregate(s);
                    if (functionOrAggregate2 != null) {
                        return functionOrAggregate2;
                    }
                }
            }
        }
        return null;
    }
    
    private Sequence findSequence(final String s, final String s2) {
        final Sequence sequence = this.database.getSchema(s).findSequence(s2);
        if (sequence != null) {
            return sequence;
        }
        final String[] schemaSearchPath = this.session.getSchemaSearchPath();
        if (schemaSearchPath != null) {
            final String[] array = schemaSearchPath;
            for (int length = array.length, i = 0; i < length; ++i) {
                final Sequence sequence2 = this.database.getSchema(array[i]).findSequence(s2);
                if (sequence2 != null) {
                    return sequence2;
                }
            }
        }
        return null;
    }
    
    private Sequence readSequence() {
        final String identifierWithSchema = this.readIdentifierWithSchema(null);
        if (this.schemaName != null) {
            return this.getSchema().getSequence(identifierWithSchema);
        }
        final Sequence sequence = this.findSequence(this.session.getCurrentSchemaName(), identifierWithSchema);
        if (sequence != null) {
            return sequence;
        }
        throw DbException.get(90036, identifierWithSchema);
    }
    
    private Prepared parseAlterTable() {
        final boolean ifExists = this.readIfExists(false);
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final Schema schema = this.getSchema();
        if (this.readIf("ADD")) {
            final DefineCommand tableConstraintIf = this.parseTableConstraintIf(identifierWithSchema, schema, ifExists);
            if (tableConstraintIf != null) {
                return tableConstraintIf;
            }
            return this.parseAlterTableAddColumn(identifierWithSchema, schema, ifExists);
        }
        else {
            if (this.readIf(71)) {
                return this.parseAlterTableSet(schema, identifierWithSchema, ifExists);
            }
            if (this.readIf("RENAME")) {
                return this.parseAlterTableRename(schema, identifierWithSchema, ifExists);
            }
            if (this.readIf("DROP")) {
                return this.parseAlterTableDrop(schema, identifierWithSchema, ifExists);
            }
            if (this.readIf("ALTER")) {
                return this.parseAlterTableAlter(schema, identifierWithSchema, ifExists);
            }
            final Mode mode = this.database.getMode();
            if (mode.alterTableExtensionsMySQL || mode.alterTableModifyColumn) {
                return this.parseAlterTableCompatibility(schema, identifierWithSchema, ifExists, mode);
            }
            throw this.getSyntaxError();
        }
    }
    
    private Prepared parseAlterTableAlter(final Schema schema, final String tableName, final boolean ifTableExists) {
        this.readIf("COLUMN");
        final boolean ifExists = this.readIfExists(false);
        final String identifier = this.readIdentifier();
        final Column columnIfTableExists = this.columnIfTableExists(schema, tableName, identifier, ifTableExists, ifExists);
        if (this.readIf("RENAME")) {
            this.read(76);
            final AlterTableRenameColumn alterTableRenameColumn = new AlterTableRenameColumn(this.session, schema);
            alterTableRenameColumn.setTableName(tableName);
            alterTableRenameColumn.setIfTableExists(ifTableExists);
            alterTableRenameColumn.setIfExists(ifExists);
            alterTableRenameColumn.setOldColumnName(identifier);
            alterTableRenameColumn.setNewColumnName(this.readIdentifier());
            return alterTableRenameColumn;
        }
        if (this.readIf("DROP")) {
            if (this.readIf(25)) {
                if (this.readIf(60, 58)) {
                    final AlterTableAlterColumn alterTableAlterColumn = new AlterTableAlterColumn(this.session, schema);
                    alterTableAlterColumn.setTableName(tableName);
                    alterTableAlterColumn.setIfTableExists(ifTableExists);
                    alterTableAlterColumn.setOldColumn(columnIfTableExists);
                    alterTableAlterColumn.setType(100);
                    alterTableAlterColumn.setBooleanFlag(false);
                    return alterTableAlterColumn;
                }
                return this.getAlterTableAlterColumnDropDefaultExpression(schema, tableName, ifTableExists, columnIfTableExists, 10);
            }
            else {
                if (this.readIf("EXPRESSION")) {
                    return this.getAlterTableAlterColumnDropDefaultExpression(schema, tableName, ifTableExists, columnIfTableExists, 98);
                }
                if (this.readIf("IDENTITY")) {
                    return this.getAlterTableAlterColumnDropDefaultExpression(schema, tableName, ifTableExists, columnIfTableExists, 99);
                }
                if (this.readIf(60, "UPDATE")) {
                    final AlterTableAlterColumn alterTableAlterColumn2 = new AlterTableAlterColumn(this.session, schema);
                    alterTableAlterColumn2.setTableName(tableName);
                    alterTableAlterColumn2.setIfTableExists(ifTableExists);
                    alterTableAlterColumn2.setOldColumn(columnIfTableExists);
                    alterTableAlterColumn2.setType(90);
                    alterTableAlterColumn2.setDefaultExpression(null);
                    return alterTableAlterColumn2;
                }
                this.read(57);
                this.read(58);
                final AlterTableAlterColumn alterTableAlterColumn3 = new AlterTableAlterColumn(this.session, schema);
                alterTableAlterColumn3.setTableName(tableName);
                alterTableAlterColumn3.setIfTableExists(ifTableExists);
                alterTableAlterColumn3.setOldColumn(columnIfTableExists);
                alterTableAlterColumn3.setType(9);
                return alterTableAlterColumn3;
            }
        }
        else {
            if (this.readIf("TYPE")) {
                return this.parseAlterTableAlterColumnDataType(schema, tableName, identifier, ifTableExists, ifExists);
            }
            if (this.readIf("SELECTIVITY")) {
                final AlterTableAlterColumn alterTableAlterColumn4 = new AlterTableAlterColumn(this.session, schema);
                alterTableAlterColumn4.setTableName(tableName);
                alterTableAlterColumn4.setIfTableExists(ifTableExists);
                alterTableAlterColumn4.setType(13);
                alterTableAlterColumn4.setOldColumn(columnIfTableExists);
                alterTableAlterColumn4.setSelectivity(this.readExpression());
                return alterTableAlterColumn4;
            }
            final Prepared alterTableAlterColumnIdentity = this.parseAlterTableAlterColumnIdentity(schema, tableName, ifTableExists, columnIfTableExists);
            if (alterTableAlterColumnIdentity != null) {
                return alterTableAlterColumnIdentity;
            }
            if (this.readIf(71)) {
                return this.parseAlterTableAlterColumnSet(schema, tableName, ifTableExists, ifExists, identifier, columnIfTableExists);
            }
            return this.parseAlterTableAlterColumnType(schema, tableName, identifier, ifTableExists, ifExists, true);
        }
    }
    
    private Prepared getAlterTableAlterColumnDropDefaultExpression(final Schema schema, final String tableName, final boolean ifTableExists, final Column oldColumn, final int type) {
        final AlterTableAlterColumn alterTableAlterColumn = new AlterTableAlterColumn(this.session, schema);
        alterTableAlterColumn.setTableName(tableName);
        alterTableAlterColumn.setIfTableExists(ifTableExists);
        alterTableAlterColumn.setOldColumn(oldColumn);
        alterTableAlterColumn.setType(type);
        alterTableAlterColumn.setDefaultExpression(null);
        return alterTableAlterColumn;
    }
    
    private Prepared parseAlterTableAlterColumnIdentity(final Schema schema, final String tableName, final boolean ifTableExists, final Column oldColumn) {
        Boolean b = null;
        if (this.readIf(71, "GENERATED")) {
            if (this.readIf("ALWAYS")) {
                b = true;
            }
            else {
                this.read("BY");
                this.read(25);
                b = false;
            }
        }
        final SequenceOptions options = new SequenceOptions();
        if (!this.parseSequenceOptions(options, null, false, true) && b == null) {
            return null;
        }
        if (oldColumn == null) {
            return new NoOperation(this.session);
        }
        if (!oldColumn.isIdentity()) {
            final AlterTableAlterColumn alterTableAlterColumn = new AlterTableAlterColumn(this.session, schema);
            this.parseAlterColumnUsingIf(alterTableAlterColumn);
            alterTableAlterColumn.setTableName(tableName);
            alterTableAlterColumn.setIfTableExists(ifTableExists);
            alterTableAlterColumn.setType(11);
            alterTableAlterColumn.setOldColumn(oldColumn);
            final Column clone = oldColumn.getClone();
            clone.setIdentityOptions(options, b != null && b);
            alterTableAlterColumn.setNewColumn(clone);
            return alterTableAlterColumn;
        }
        final AlterSequence alterSequence = new AlterSequence(this.session, schema);
        alterSequence.setColumn(oldColumn, b);
        alterSequence.setOptions(options);
        return this.commandIfTableExists(schema, tableName, ifTableExists, alterSequence);
    }
    
    private Prepared parseAlterTableAlterColumnSet(final Schema schema, final String tableName, final boolean ifTableExists, final boolean b, final String s, final Column oldColumn) {
        if (this.readIf("DATA", "TYPE")) {
            return this.parseAlterTableAlterColumnDataType(schema, tableName, s, ifTableExists, b);
        }
        final AlterTableAlterColumn alterTableAlterColumn = new AlterTableAlterColumn(this.session, schema);
        alterTableAlterColumn.setTableName(tableName);
        alterTableAlterColumn.setIfTableExists(ifTableExists);
        alterTableAlterColumn.setOldColumn(oldColumn);
        final NullConstraintType notNullConstraint = this.parseNotNullConstraint();
        switch (notNullConstraint) {
            case NULL_IS_ALLOWED: {
                alterTableAlterColumn.setType(9);
                break;
            }
            case NULL_IS_NOT_ALLOWED: {
                alterTableAlterColumn.setType(8);
                break;
            }
            case NO_NULL_CONSTRAINT_FOUND: {
                if (this.readIf(25)) {
                    if (this.readIf(60, 58)) {
                        alterTableAlterColumn.setType(100);
                        alterTableAlterColumn.setBooleanFlag(true);
                        break;
                    }
                    final Expression expression = this.readExpression();
                    alterTableAlterColumn.setType(10);
                    alterTableAlterColumn.setDefaultExpression(expression);
                    break;
                }
                else {
                    if (this.readIf(60, "UPDATE")) {
                        final Expression expression2 = this.readExpression();
                        alterTableAlterColumn.setType(90);
                        alterTableAlterColumn.setDefaultExpression(expression2);
                        break;
                    }
                    if (this.readIf("INVISIBLE")) {
                        alterTableAlterColumn.setType(87);
                        alterTableAlterColumn.setBooleanFlag(false);
                        break;
                    }
                    if (this.readIf("VISIBLE")) {
                        alterTableAlterColumn.setType(87);
                        alterTableAlterColumn.setBooleanFlag(true);
                        break;
                    }
                    break;
                }
                break;
            }
            default: {
                throw DbException.get(90088, "Internal Error - unhandled case: " + notNullConstraint.name());
            }
        }
        return alterTableAlterColumn;
    }
    
    private Prepared parseAlterTableDrop(final Schema schema, final String s, final boolean b) {
        if (this.readIf(14)) {
            final boolean ifExists = this.readIfExists(false);
            final String identifierWithSchema = this.readIdentifierWithSchema(schema.getName());
            final boolean ifExists2 = this.readIfExists(ifExists);
            this.checkSchema(schema);
            final AlterTableDropConstraint alterTableDropConstraint = new AlterTableDropConstraint(this.session, this.getSchema(), ifExists2);
            alterTableDropConstraint.setTableName(s);
            alterTableDropConstraint.setIfTableExists(b);
            alterTableDropConstraint.setConstraintName(identifierWithSchema);
            final ConstraintActionType cascadeOrRestrict = this.parseCascadeOrRestrict();
            if (cascadeOrRestrict != null) {
                alterTableDropConstraint.setDropAction(cascadeOrRestrict);
            }
            return alterTableDropConstraint;
        }
        if (this.readIf(63, 47)) {
            final Table tableIfTableExists = this.tableIfTableExists(schema, s, b);
            if (tableIfTableExists == null) {
                return new NoOperation(this.session);
            }
            final Index primaryKey = tableIfTableExists.getPrimaryKey();
            final DropIndex dropIndex = new DropIndex(this.session, schema);
            dropIndex.setIndexName(primaryKey.getName());
            return dropIndex;
        }
        else {
            if (this.database.getMode().alterTableExtensionsMySQL) {
                final Prepared alterTableDropCompatibility = this.parseAlterTableDropCompatibility(schema, s, b);
                if (alterTableDropCompatibility != null) {
                    return alterTableDropCompatibility;
                }
            }
            this.readIf("COLUMN");
            final boolean ifExists3 = this.readIfExists(false);
            final ArrayList columnsToRemove = new ArrayList();
            final Table tableIfTableExists2 = this.tableIfTableExists(schema, s, b);
            final boolean if1 = this.readIf(105);
            do {
                final String identifier = this.readIdentifier();
                if (tableIfTableExists2 != null) {
                    final Column column = tableIfTableExists2.getColumn(identifier, ifExists3);
                    if (column == null) {
                        continue;
                    }
                    columnsToRemove.add(column);
                }
            } while (this.readIf(109));
            if (if1) {
                this.read(106);
            }
            if (tableIfTableExists2 == null || columnsToRemove.isEmpty()) {
                return new NoOperation(this.session);
            }
            final AlterTableAlterColumn alterTableAlterColumn = new AlterTableAlterColumn(this.session, schema);
            alterTableAlterColumn.setType(12);
            alterTableAlterColumn.setTableName(s);
            alterTableAlterColumn.setIfTableExists(b);
            alterTableAlterColumn.setColumnsToRemove(columnsToRemove);
            return alterTableAlterColumn;
        }
    }
    
    private Prepared parseAlterTableDropCompatibility(final Schema schema, final String s, final boolean b) {
        if (this.readIf(34, 47)) {
            final boolean ifExists = this.readIfExists(false);
            final String identifierWithSchema = this.readIdentifierWithSchema(schema.getName());
            this.checkSchema(schema);
            final AlterTableDropConstraint alterTableDropConstraint = new AlterTableDropConstraint(this.session, this.getSchema(), ifExists);
            alterTableDropConstraint.setTableName(s);
            alterTableDropConstraint.setIfTableExists(b);
            alterTableDropConstraint.setConstraintName(identifierWithSchema);
            return alterTableDropConstraint;
        }
        if (!this.readIf("INDEX")) {
            return null;
        }
        final boolean ifExists2 = this.readIfExists(false);
        final String identifierWithSchema2 = this.readIdentifierWithSchema(schema.getName());
        if (schema.findIndex(this.session, identifierWithSchema2) != null) {
            final DropIndex dropIndex = new DropIndex(this.session, this.getSchema());
            dropIndex.setIndexName(identifierWithSchema2);
            return this.commandIfTableExists(schema, s, b, dropIndex);
        }
        final AlterTableDropConstraint alterTableDropConstraint2 = new AlterTableDropConstraint(this.session, this.getSchema(), ifExists2);
        alterTableDropConstraint2.setTableName(s);
        alterTableDropConstraint2.setIfTableExists(b);
        alterTableDropConstraint2.setConstraintName(identifierWithSchema2);
        return alterTableDropConstraint2;
    }
    
    private Prepared parseAlterTableRename(final Schema schema, final String tableName, final boolean ifTableExists) {
        if (this.readIf("COLUMN")) {
            final String identifier = this.readIdentifier();
            this.read(76);
            final AlterTableRenameColumn alterTableRenameColumn = new AlterTableRenameColumn(this.session, schema);
            alterTableRenameColumn.setTableName(tableName);
            alterTableRenameColumn.setIfTableExists(ifTableExists);
            alterTableRenameColumn.setOldColumnName(identifier);
            alterTableRenameColumn.setNewColumnName(this.readIdentifier());
            return alterTableRenameColumn;
        }
        if (this.readIf(14)) {
            final String identifierWithSchema = this.readIdentifierWithSchema(schema.getName());
            this.checkSchema(schema);
            this.read(76);
            final AlterTableRenameConstraint alterTableRenameConstraint = new AlterTableRenameConstraint(this.session, schema);
            alterTableRenameConstraint.setTableName(tableName);
            alterTableRenameConstraint.setIfTableExists(ifTableExists);
            alterTableRenameConstraint.setConstraintName(identifierWithSchema);
            alterTableRenameConstraint.setNewConstraintName(this.readIdentifier());
            return alterTableRenameConstraint;
        }
        this.read(76);
        final String identifierWithSchema2 = this.readIdentifierWithSchema(schema.getName());
        this.checkSchema(schema);
        final AlterTableRename alterTableRename = new AlterTableRename(this.session, this.getSchema());
        alterTableRename.setTableName(tableName);
        alterTableRename.setNewTableName(identifierWithSchema2);
        alterTableRename.setIfTableExists(ifTableExists);
        alterTableRename.setHidden(this.readIf("HIDDEN"));
        return alterTableRename;
    }
    
    private Prepared parseAlterTableSet(final Schema schema, final String tableName, final boolean ifTableExists) {
        this.read("REFERENTIAL_INTEGRITY");
        final AlterTableSet set = new AlterTableSet(this.session, schema, 55, this.readBooleanSetting());
        set.setTableName(tableName);
        set.setIfTableExists(ifTableExists);
        if (this.readIf(13)) {
            set.setCheckExisting(true);
        }
        else if (this.readIf("NOCHECK")) {
            set.setCheckExisting(false);
        }
        return set;
    }
    
    private Prepared parseAlterTableCompatibility(final Schema schema, final String s, final boolean b, final Mode mode) {
        if (mode.alterTableExtensionsMySQL) {
            if (this.readIf("AUTO_INCREMENT")) {
                this.readIf(95);
                final Expression expression = this.readExpression();
                final Table tableIfTableExists = this.tableIfTableExists(schema, s, b);
                if (tableIfTableExists == null) {
                    return new NoOperation(this.session);
                }
                final Index primaryKey = tableIfTableExists.findPrimaryKey();
                if (primaryKey != null) {
                    final IndexColumn[] indexColumns = primaryKey.getIndexColumns();
                    for (int length = indexColumns.length, i = 0; i < length; ++i) {
                        final Column column = indexColumns[i].column;
                        if (column.isIdentity()) {
                            final AlterSequence alterSequence = new AlterSequence(this.session, schema);
                            alterSequence.setColumn(column, null);
                            final SequenceOptions options = new SequenceOptions();
                            options.setRestartValue(expression);
                            alterSequence.setOptions(options);
                            return alterSequence;
                        }
                    }
                }
                throw DbException.get(42122, "AUTO_INCREMENT PRIMARY KEY");
            }
            else {
                if (this.readIf("CHANGE")) {
                    this.readIf("COLUMN");
                    final String identifier = this.readIdentifier();
                    final String identifier2 = this.readIdentifier();
                    final Column columnIfTableExists = this.columnIfTableExists(schema, s, identifier, b, false);
                    this.parseColumnForTable(identifier2, columnIfTableExists == null || columnIfTableExists.isNullable());
                    final AlterTableRenameColumn alterTableRenameColumn = new AlterTableRenameColumn(this.session, schema);
                    alterTableRenameColumn.setTableName(s);
                    alterTableRenameColumn.setIfTableExists(b);
                    alterTableRenameColumn.setOldColumnName(identifier);
                    alterTableRenameColumn.setNewColumnName(identifier2);
                    return alterTableRenameColumn;
                }
                if (this.readIf("CONVERT")) {
                    this.readIf(76);
                    this.readIf("CHARACTER");
                    this.readIf(71);
                    this.readMySQLCharset();
                    if (this.readIf("COLLATE")) {
                        this.readMySQLCharset();
                    }
                    return new NoOperation(this.session);
                }
            }
        }
        if (mode.alterTableModifyColumn && this.readIf("MODIFY")) {
            this.readIf("COLUMN");
            final boolean if1 = this.readIf(105);
            final String identifier3 = this.readIdentifier();
            final NullConstraintType notNullConstraint = this.parseNotNullConstraint();
            AlterTableAlterColumn alterTableAlterColumnType = null;
            switch (notNullConstraint) {
                case NULL_IS_ALLOWED:
                case NULL_IS_NOT_ALLOWED: {
                    alterTableAlterColumnType = new AlterTableAlterColumn(this.session, schema);
                    alterTableAlterColumnType.setTableName(s);
                    alterTableAlterColumnType.setIfTableExists(b);
                    alterTableAlterColumnType.setOldColumn(this.columnIfTableExists(schema, s, identifier3, b, false));
                    if (notNullConstraint == NullConstraintType.NULL_IS_ALLOWED) {
                        alterTableAlterColumnType.setType(9);
                        break;
                    }
                    alterTableAlterColumnType.setType(8);
                    break;
                }
                case NO_NULL_CONSTRAINT_FOUND: {
                    alterTableAlterColumnType = this.parseAlterTableAlterColumnType(schema, s, identifier3, b, false, mode.getEnum() != Mode.ModeEnum.MySQL);
                    break;
                }
                default: {
                    throw DbException.get(90088, "Internal Error - unhandled case: " + notNullConstraint.name());
                }
            }
            if (if1) {
                this.read(106);
            }
            return alterTableAlterColumnType;
        }
        throw this.getSyntaxError();
    }
    
    private Table tableIfTableExists(final Schema schema, final String s, final boolean b) {
        final Table resolveTableOrView = schema.resolveTableOrView(this.session, s);
        if (resolveTableOrView == null && !b) {
            throw this.getTableOrViewNotFoundDbException(schema.getName(), s);
        }
        return resolveTableOrView;
    }
    
    private Column columnIfTableExists(final Schema schema, final String s, final String s2, final boolean b, final boolean b2) {
        final Table tableIfTableExists = this.tableIfTableExists(schema, s, b);
        if (tableIfTableExists == null) {
            return null;
        }
        return tableIfTableExists.getColumn(s2, b2);
    }
    
    private Prepared commandIfTableExists(final Schema schema, final String s, final boolean b, final Prepared prepared) {
        return (this.tableIfTableExists(schema, s, b) == null) ? new NoOperation(this.session) : prepared;
    }
    
    private AlterTableAlterColumn parseAlterTableAlterColumnType(final Schema schema, final String tableName, final String s, final boolean ifTableExists, final boolean b, final boolean b2) {
        final Column columnIfTableExists = this.columnIfTableExists(schema, tableName, s, ifTableExists, b);
        final Column columnForTable = this.parseColumnForTable(s, !b2 || columnIfTableExists == null || columnIfTableExists.isNullable());
        final AlterTableAlterColumn alterTableAlterColumn = new AlterTableAlterColumn(this.session, schema);
        this.parseAlterColumnUsingIf(alterTableAlterColumn);
        alterTableAlterColumn.setTableName(tableName);
        alterTableAlterColumn.setIfTableExists(ifTableExists);
        alterTableAlterColumn.setType(11);
        alterTableAlterColumn.setOldColumn(columnIfTableExists);
        alterTableAlterColumn.setNewColumn(columnForTable);
        return alterTableAlterColumn;
    }
    
    private AlterTableAlterColumn parseAlterTableAlterColumnDataType(final Schema schema, final String tableName, final String s, final boolean ifTableExists, final boolean b) {
        final Column columnIfTableExists = this.columnIfTableExists(schema, tableName, s, ifTableExists, b);
        final Column columnWithType = this.parseColumnWithType(s);
        if (columnIfTableExists != null) {
            if (!columnIfTableExists.isNullable()) {
                columnWithType.setNullable(false);
            }
            if (!columnIfTableExists.getVisible()) {
                columnWithType.setVisible(false);
            }
            final Expression defaultExpression = columnIfTableExists.getDefaultExpression();
            if (defaultExpression != null) {
                if (columnIfTableExists.isGenerated()) {
                    columnWithType.setGeneratedExpression(defaultExpression);
                }
                else {
                    columnWithType.setDefaultExpression(this.session, defaultExpression);
                }
            }
            final Expression onUpdateExpression = columnIfTableExists.getOnUpdateExpression();
            if (onUpdateExpression != null) {
                columnWithType.setOnUpdateExpression(this.session, onUpdateExpression);
            }
            final Sequence sequence = columnIfTableExists.getSequence();
            if (sequence != null) {
                columnWithType.setIdentityOptions(new SequenceOptions(sequence, columnWithType.getType()), columnIfTableExists.isGeneratedAlways());
            }
            final String comment = columnIfTableExists.getComment();
            if (comment != null) {
                columnWithType.setComment(comment);
            }
        }
        final AlterTableAlterColumn alterTableAlterColumn = new AlterTableAlterColumn(this.session, schema);
        this.parseAlterColumnUsingIf(alterTableAlterColumn);
        alterTableAlterColumn.setTableName(tableName);
        alterTableAlterColumn.setIfTableExists(ifTableExists);
        alterTableAlterColumn.setType(11);
        alterTableAlterColumn.setOldColumn(columnIfTableExists);
        alterTableAlterColumn.setNewColumn(columnWithType);
        return alterTableAlterColumn;
    }
    
    private AlterTableAlterColumn parseAlterTableAddColumn(final String tableName, final Schema schema, final boolean ifTableExists) {
        this.readIf("COLUMN");
        final AlterTableAlterColumn alterTableAlterColumn = new AlterTableAlterColumn(this.session, schema);
        alterTableAlterColumn.setType(7);
        alterTableAlterColumn.setTableName(tableName);
        alterTableAlterColumn.setIfTableExists(ifTableExists);
        if (this.readIf(105)) {
            alterTableAlterColumn.setIfNotExists(false);
            do {
                this.parseTableColumnDefinition(alterTableAlterColumn, schema, tableName, false);
            } while (this.readIfMore());
        }
        else {
            alterTableAlterColumn.setIfNotExists(this.readIfNotExists());
            this.parseTableColumnDefinition(alterTableAlterColumn, schema, tableName, false);
            this.parseAlterColumnUsingIf(alterTableAlterColumn);
        }
        if (this.readIf("BEFORE")) {
            alterTableAlterColumn.setAddBefore(this.readIdentifier());
        }
        else if (this.readIf("AFTER")) {
            alterTableAlterColumn.setAddAfter(this.readIdentifier());
        }
        else if (this.readIf("FIRST")) {
            alterTableAlterColumn.setAddFirst();
        }
        return alterTableAlterColumn;
    }
    
    private void parseAlterColumnUsingIf(final AlterTableAlterColumn alterTableAlterColumn) {
        if (this.readIf(83)) {
            alterTableAlterColumn.setUsingExpression(this.readExpression());
        }
    }
    
    private ConstraintActionType parseAction() {
        final ConstraintActionType cascadeOrRestrict = this.parseCascadeOrRestrict();
        if (cascadeOrRestrict != null) {
            return cascadeOrRestrict;
        }
        if (this.readIf("NO", "ACTION")) {
            return ConstraintActionType.RESTRICT;
        }
        this.read(71);
        if (this.readIf(58)) {
            return ConstraintActionType.SET_NULL;
        }
        this.read(25);
        return ConstraintActionType.SET_DEFAULT;
    }
    
    private ConstraintActionType parseCascadeOrRestrict() {
        if (this.readIf("CASCADE")) {
            return ConstraintActionType.CASCADE;
        }
        if (this.readIf("RESTRICT")) {
            return ConstraintActionType.RESTRICT;
        }
        return null;
    }
    
    private DefineCommand parseTableConstraintIf(final String s, final Schema schema, final boolean b) {
        String constraintName = null;
        String commentIf = null;
        boolean ifNotExists = false;
        if (this.readIf(14)) {
            ifNotExists = this.readIfNotExists();
            constraintName = this.readIdentifierWithSchema(schema.getName());
            this.checkSchema(schema);
            commentIf = this.readCommentIf();
        }
        AlterTableAddConstraint alterTableAddConstraint = null;
        switch (this.currentTokenType) {
            case 63: {
                this.read();
                this.read(47);
                alterTableAddConstraint = new AlterTableAddConstraint(this.session, schema, 6, ifNotExists);
                if (this.readIf("HASH")) {
                    alterTableAddConstraint.setPrimaryKeyHash(true);
                }
                this.read(105);
                alterTableAddConstraint.setIndexColumns(this.parseIndexColumnList());
                if (this.readIf("INDEX")) {
                    alterTableAddConstraint.setIndex(this.getSchema().findIndex(this.session, this.readIdentifierWithSchema()));
                    break;
                }
                break;
            }
            case 80: {
                this.read();
                final boolean indexDefinitionInCreateTable = this.database.getMode().indexDefinitionInCreateTable;
                if (indexDefinitionInCreateTable) {
                    if (!this.readIf(47)) {
                        this.readIf("INDEX");
                    }
                    if (!this.isToken(105)) {
                        constraintName = this.readIdentifier();
                    }
                }
                this.read(105);
                alterTableAddConstraint = new AlterTableAddConstraint(this.session, schema, 4, ifNotExists);
                if (this.readIf(84, 106)) {
                    alterTableAddConstraint.setIndexColumns(null);
                }
                else {
                    alterTableAddConstraint.setIndexColumns(this.parseIndexColumnList());
                }
                if (this.readIf("INDEX")) {
                    alterTableAddConstraint.setIndex(this.getSchema().findIndex(this.session, this.readIdentifierWithSchema()));
                }
                if (indexDefinitionInCreateTable) {
                    this.readIf(83, "BTREE");
                    break;
                }
                break;
            }
            case 34: {
                this.read();
                this.read(47);
                this.read(105);
                alterTableAddConstraint = new AlterTableAddConstraint(this.session, schema, 5, ifNotExists);
                alterTableAddConstraint.setIndexColumns(this.parseIndexColumnList());
                if (this.readIf("INDEX")) {
                    alterTableAddConstraint.setIndex(schema.findIndex(this.session, this.readIdentifierWithSchema()));
                }
                this.read("REFERENCES");
                this.parseReferences(alterTableAddConstraint, schema, s);
                break;
            }
            case 13: {
                this.read();
                alterTableAddConstraint = new AlterTableAddConstraint(this.session, schema, 3, ifNotExists);
                alterTableAddConstraint.setCheckExpression(this.readExpression());
                break;
            }
            default: {
                if (constraintName == null) {
                    final Mode mode = this.database.getMode();
                    if (mode.indexDefinitionInCreateTable) {
                        final int tokenIndex = this.tokenIndex;
                        if (this.readIf(47) || this.readIf("INDEX")) {
                            if (DataType.getTypeByName(this.currentToken, mode) == null) {
                                final CreateIndex createIndex = new CreateIndex(this.session, schema);
                                createIndex.setComment(commentIf);
                                createIndex.setTableName(s);
                                createIndex.setIfTableExists(b);
                                if (!this.readIf(105)) {
                                    createIndex.setIndexName(this.readIdentifier());
                                    this.read(105);
                                }
                                createIndex.setIndexColumns(this.parseIndexColumnList());
                                if (this.readIf(83)) {
                                    this.read("BTREE");
                                }
                                return createIndex;
                            }
                            this.setTokenIndex(tokenIndex);
                        }
                    }
                    return null;
                }
                if (this.expectedList != null) {
                    this.addMultipleExpected(63, 80, 34, 13);
                }
                throw this.getSyntaxError();
            }
        }
        if (alterTableAddConstraint.getType() != 6) {
            if (this.readIf("NOCHECK")) {
                alterTableAddConstraint.setCheckExisting(false);
            }
            else {
                this.readIf(13);
                alterTableAddConstraint.setCheckExisting(true);
            }
        }
        alterTableAddConstraint.setTableName(s);
        alterTableAddConstraint.setIfTableExists(b);
        alterTableAddConstraint.setConstraintName(constraintName);
        alterTableAddConstraint.setComment(commentIf);
        return alterTableAddConstraint;
    }
    
    private void parseReferences(final AlterTableAddConstraint alterTableAddConstraint, final Schema schema, final String s) {
        if (this.readIf(105)) {
            alterTableAddConstraint.setRefTableName(schema, s);
            alterTableAddConstraint.setRefIndexColumns(this.parseIndexColumnList());
        }
        else {
            alterTableAddConstraint.setRefTableName(this.getSchema(), this.readIdentifierWithSchema(schema.getName()));
            if (this.readIf(105)) {
                alterTableAddConstraint.setRefIndexColumns(this.parseIndexColumnList());
            }
        }
        if (this.readIf("INDEX")) {
            alterTableAddConstraint.setRefIndex(this.getSchema().findIndex(this.session, this.readIdentifierWithSchema()));
        }
        while (this.readIf(60)) {
            if (this.readIf("DELETE")) {
                alterTableAddConstraint.setDeleteAction(this.parseAction());
            }
            else {
                this.read("UPDATE");
                alterTableAddConstraint.setUpdateAction(this.parseAction());
            }
        }
        if (!this.readIf(57, "DEFERRABLE")) {
            this.readIf("DEFERRABLE");
        }
    }
    
    private CreateLinkedTable parseCreateLinkedTable(final boolean temporary, final boolean globalTemporary, final boolean force) {
        this.read(75);
        final boolean ifNotExists = this.readIfNotExists();
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final CreateLinkedTable createLinkedTable = new CreateLinkedTable(this.session, this.getSchema());
        createLinkedTable.setTemporary(temporary);
        createLinkedTable.setGlobalTemporary(globalTemporary);
        createLinkedTable.setForce(force);
        createLinkedTable.setIfNotExists(ifNotExists);
        createLinkedTable.setTableName(identifierWithSchema);
        createLinkedTable.setComment(this.readCommentIf());
        this.read(105);
        createLinkedTable.setDriver(this.readString());
        this.read(109);
        createLinkedTable.setUrl(this.readString());
        this.read(109);
        createLinkedTable.setUser(this.readString());
        this.read(109);
        createLinkedTable.setPassword(this.readString());
        this.read(109);
        String s = this.readString();
        if (this.readIf(109)) {
            createLinkedTable.setOriginalSchema(s);
            s = this.readString();
        }
        createLinkedTable.setOriginalTable(s);
        this.read(106);
        if (this.readIf("EMIT", "UPDATES")) {
            createLinkedTable.setEmitUpdates(true);
        }
        else if (this.readIf("READONLY")) {
            createLinkedTable.setReadOnly(true);
        }
        if (this.readIf("FETCH_SIZE")) {
            createLinkedTable.setFetchSize(this.readNonNegativeInt());
        }
        if (this.readIf("AUTOCOMMIT")) {
            if (this.readIf("ON")) {
                createLinkedTable.setAutoCommit(true);
            }
            else if (this.readIf("OFF")) {
                createLinkedTable.setAutoCommit(false);
            }
        }
        return createLinkedTable;
    }
    
    private CreateTable parseCreateTable(final boolean temporary, boolean globalTemporary, final boolean persistIndexes) {
        final boolean ifNotExists = this.readIfNotExists();
        final String identifierWithSchema = this.readIdentifierWithSchema();
        if (temporary && globalTemporary && this.equalsToken("SESSION", this.schemaName)) {
            this.schemaName = this.session.getCurrentSchemaName();
            globalTemporary = false;
        }
        final Schema schema = this.getSchema();
        final CreateTable createTable = new CreateTable(this.session, schema);
        createTable.setPersistIndexes(persistIndexes);
        createTable.setTemporary(temporary);
        createTable.setGlobalTemporary(globalTemporary);
        createTable.setIfNotExists(ifNotExists);
        createTable.setTableName(identifierWithSchema);
        createTable.setComment(this.readCommentIf());
        if (this.readIf(105) && !this.readIf(106)) {
            do {
                this.parseTableColumnDefinition(createTable, schema, identifierWithSchema, true);
            } while (this.readIfMore());
        }
        if (this.database.getMode().getEnum() == Mode.ModeEnum.MySQL) {
            this.parseCreateTableMySQLTableOptions(createTable);
        }
        if (this.readIf("ENGINE")) {
            createTable.setTableEngine(this.readIdentifier());
        }
        if (this.readIf(89)) {
            createTable.setTableEngineParams(this.readTableEngineParams());
        }
        if (temporary) {
            if (this.readIf(60, "COMMIT")) {
                if (this.readIf("DROP")) {
                    createTable.setOnCommitDrop();
                }
                else if (this.readIf("DELETE")) {
                    this.read("ROWS");
                    createTable.setOnCommitTruncate();
                }
            }
            else if (this.readIf(57)) {
                if (this.readIf("PERSISTENT")) {
                    createTable.setPersistData(false);
                }
                else {
                    this.read("LOGGED");
                }
            }
            if (this.readIf("TRANSACTIONAL")) {
                createTable.setTransactional(true);
            }
        }
        else if (!persistIndexes && this.readIf(57, "PERSISTENT")) {
            createTable.setPersistData(false);
        }
        if (this.readIf("HIDDEN")) {
            createTable.setHidden(true);
        }
        if (this.readIf(7)) {
            this.readIf("SORTED");
            createTable.setQuery(this.parseQuery());
            if (this.readIf(89)) {
                createTable.setWithNoData(this.readIf("NO"));
                this.read("DATA");
            }
        }
        return createTable;
    }
    
    private void parseTableColumnDefinition(final CommandWithColumns commandWithColumns, final Schema schema, final String s, final boolean b) {
        final DefineCommand tableConstraintIf = this.parseTableConstraintIf(s, schema, false);
        if (tableConstraintIf != null) {
            commandWithColumns.addConstraintCommand(tableConstraintIf);
            return;
        }
        final String identifier = this.readIdentifier();
        if (b && (this.currentTokenType == 109 || this.currentTokenType == 106)) {
            commandWithColumns.addColumn(new Column(identifier, TypeInfo.TYPE_UNKNOWN));
            return;
        }
        final Column columnForTable = this.parseColumnForTable(identifier, true);
        if (columnForTable.hasIdentityOptions() && columnForTable.isPrimaryKey()) {
            commandWithColumns.addConstraintCommand(newPrimaryKeyConstraintCommand(this.session, schema, s, columnForTable));
        }
        commandWithColumns.addColumn(columnForTable);
        this.readColumnConstraints(commandWithColumns, schema, s, columnForTable);
    }
    
    public static AlterTableAddConstraint newPrimaryKeyConstraintCommand(final SessionLocal sessionLocal, final Schema schema, final String tableName, final Column column) {
        column.setPrimaryKey(false);
        final AlterTableAddConstraint alterTableAddConstraint = new AlterTableAddConstraint(sessionLocal, schema, 6, false);
        alterTableAddConstraint.setTableName(tableName);
        alterTableAddConstraint.setIndexColumns(new IndexColumn[] { new IndexColumn(column.getName()) });
        return alterTableAddConstraint;
    }
    
    private void readColumnConstraints(final CommandWithColumns commandWithColumns, final Schema schema, final String s, final Column column) {
        String comment = column.getComment();
        int n = 0;
        int n2 = 0;
        final Mode mode = this.database.getMode();
        while (true) {
            String identifier;
            if (this.readIf(14)) {
                identifier = this.readIdentifier();
            }
            else {
                if (comment == null && (comment = this.readCommentIf()) != null) {
                    column.setComment(comment);
                    continue;
                }
                identifier = null;
            }
            if (n == 0 && this.readIf(63, 47)) {
                n = 1;
                final boolean if1 = this.readIf("HASH");
                final AlterTableAddConstraint alterTableAddConstraint = new AlterTableAddConstraint(this.session, schema, 6, false);
                alterTableAddConstraint.setConstraintName(identifier);
                alterTableAddConstraint.setPrimaryKeyHash(if1);
                alterTableAddConstraint.setTableName(s);
                alterTableAddConstraint.setIndexColumns(new IndexColumn[] { new IndexColumn(column.getName()) });
                commandWithColumns.addConstraintCommand(alterTableAddConstraint);
            }
            else if (this.readIf(80)) {
                final AlterTableAddConstraint alterTableAddConstraint2 = new AlterTableAddConstraint(this.session, schema, 4, false);
                alterTableAddConstraint2.setConstraintName(identifier);
                alterTableAddConstraint2.setIndexColumns(new IndexColumn[] { new IndexColumn(column.getName()) });
                alterTableAddConstraint2.setTableName(s);
                commandWithColumns.addConstraintCommand(alterTableAddConstraint2);
            }
            else {
                final NullConstraintType notNullConstraint;
                if (n2 == 0 && (notNullConstraint = this.parseNotNullConstraint()) != NullConstraintType.NO_NULL_CONSTRAINT_FOUND) {
                    n2 = 1;
                    if (notNullConstraint == NullConstraintType.NULL_IS_NOT_ALLOWED) {
                        column.setNullable(false);
                    }
                    else {
                        if (notNullConstraint != NullConstraintType.NULL_IS_ALLOWED) {
                            continue;
                        }
                        if (column.isIdentity()) {
                            throw DbException.get(90023, column.getName());
                        }
                        column.setNullable(true);
                    }
                }
                else if (this.readIf(13)) {
                    final AlterTableAddConstraint alterTableAddConstraint3 = new AlterTableAddConstraint(this.session, schema, 3, false);
                    alterTableAddConstraint3.setConstraintName(identifier);
                    alterTableAddConstraint3.setTableName(s);
                    alterTableAddConstraint3.setCheckExpression(this.readExpression());
                    commandWithColumns.addConstraintCommand(alterTableAddConstraint3);
                }
                else if (this.readIf("REFERENCES")) {
                    final AlterTableAddConstraint alterTableAddConstraint4 = new AlterTableAddConstraint(this.session, schema, 5, false);
                    alterTableAddConstraint4.setConstraintName(identifier);
                    alterTableAddConstraint4.setIndexColumns(new IndexColumn[] { new IndexColumn(column.getName()) });
                    alterTableAddConstraint4.setTableName(s);
                    this.parseReferences(alterTableAddConstraint4, schema, s);
                    commandWithColumns.addConstraintCommand(alterTableAddConstraint4);
                }
                else {
                    if (identifier != null) {
                        throw this.getSyntaxError();
                    }
                    if (column.getIdentityOptions() != null || !this.parseCompatibilityIdentity(column, mode)) {
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    private boolean parseCompatibilityIdentity(final Column column, final Mode mode) {
        if (mode.autoIncrementClause && this.readIf("AUTO_INCREMENT")) {
            this.parseCompatibilityIdentityOptions(column);
            return true;
        }
        if (mode.identityClause && this.readIf("IDENTITY")) {
            this.parseCompatibilityIdentityOptions(column);
            return true;
        }
        return false;
    }
    
    private void parseCreateTableMySQLTableOptions(final CreateTable createTable) {
        boolean if1 = false;
        Label_0341: {
            while (true) {
                Label_0350: {
                    if (this.readIf("AUTO_INCREMENT")) {
                        this.readIf(95);
                        final Expression expression = this.readExpression();
                        final AlterTableAddConstraint primaryKey = createTable.getPrimaryKey();
                        if (primaryKey != null) {
                            final IndexColumn[] indexColumns = primaryKey.getIndexColumns();
                            for (int length = indexColumns.length, i = 0; i < length; ++i) {
                                final String columnName = indexColumns[i].columnName;
                                for (final Column column : createTable.getColumns()) {
                                    if (this.database.equalsIdentifiers(column.getName(), columnName)) {
                                        final SequenceOptions identityOptions = column.getIdentityOptions();
                                        if (identityOptions != null) {
                                            identityOptions.setStartValue(expression);
                                            break Label_0350;
                                        }
                                        continue;
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    }
                    else if (this.readIf(25)) {
                        if (!this.readIf("CHARACTER", 71)) {
                            this.readIf("CHARSET");
                            this.readIf("COLLATE");
                        }
                        this.readMySQLCharset();
                    }
                    else if (this.readIf("CHARACTER")) {
                        this.read(71);
                        this.readMySQLCharset();
                    }
                    else if (this.readIf("COLLATE")) {
                        this.readMySQLCharset();
                    }
                    else if (this.readIf("CHARSET")) {
                        this.readMySQLCharset();
                    }
                    else if (this.readIf("COMMENT")) {
                        this.readIf(95);
                        createTable.setComment(this.readString());
                    }
                    else if (this.readIf("ENGINE")) {
                        this.readIf(95);
                        this.readIdentifier();
                    }
                    else {
                        if (!this.readIf("ROW_FORMAT")) {
                            break Label_0341;
                        }
                        this.readIf(95);
                        this.readIdentifier();
                    }
                }
                if1 = this.readIf(109);
            }
            throw DbException.get(42122, "AUTO_INCREMENT PRIMARY KEY");
        }
        if (if1) {
            throw this.getSyntaxError();
        }
    }
    
    private void readMySQLCharset() {
        this.readIf(95);
        this.readIdentifier();
    }
    
    private NullConstraintType parseNotNullConstraint(NullConstraintType notNullConstraint) {
        if (notNullConstraint == NullConstraintType.NO_NULL_CONSTRAINT_FOUND) {
            notNullConstraint = this.parseNotNullConstraint();
        }
        return notNullConstraint;
    }
    
    private NullConstraintType parseNotNullConstraint() {
        NullConstraintType nullConstraintType;
        if (this.readIf(57, 58)) {
            nullConstraintType = NullConstraintType.NULL_IS_NOT_ALLOWED;
        }
        else {
            if (!this.readIf(58)) {
                return NullConstraintType.NO_NULL_CONSTRAINT_FOUND;
            }
            nullConstraintType = NullConstraintType.NULL_IS_ALLOWED;
        }
        if (this.database.getMode().getEnum() == Mode.ModeEnum.Oracle) {
            nullConstraintType = this.parseNotNullCompatibility(nullConstraintType);
        }
        return nullConstraintType;
    }
    
    private NullConstraintType parseNotNullCompatibility(NullConstraintType nullConstraintType) {
        if (this.readIf("ENABLE")) {
            if (!this.readIf("VALIDATE") && this.readIf("NOVALIDATE")) {
                nullConstraintType = NullConstraintType.NULL_IS_ALLOWED;
            }
        }
        else if (this.readIf("DISABLE")) {
            nullConstraintType = NullConstraintType.NULL_IS_ALLOWED;
            if (!this.readIf("VALIDATE")) {
                this.readIf("NOVALIDATE");
            }
        }
        return nullConstraintType;
    }
    
    private CreateSynonym parseCreateSynonym(final boolean orReplace) {
        final boolean ifNotExists = this.readIfNotExists();
        final String identifierWithSchema = this.readIdentifierWithSchema();
        final Schema schema = this.getSchema();
        this.read(33);
        final String identifierWithSchema2 = this.readIdentifierWithSchema();
        final Schema schema2 = this.getSchema();
        final CreateSynonym createSynonym = new CreateSynonym(this.session, schema);
        createSynonym.setName(identifierWithSchema);
        createSynonym.setSynonymFor(identifierWithSchema2);
        createSynonym.setSynonymForSchema(schema2);
        createSynonym.setComment(this.readCommentIf());
        createSynonym.setIfNotExists(ifNotExists);
        createSynonym.setOrReplace(orReplace);
        return createSynonym;
    }
    
    private static int getCompareType(final int n) {
        switch (n) {
            case 95: {
                return 0;
            }
            case 96: {
                return 5;
            }
            case 97: {
                return 3;
            }
            case 98: {
                return 2;
            }
            case 99: {
                return 4;
            }
            case 100: {
                return 1;
            }
            case 107: {
                return 8;
            }
            default: {
                return -1;
            }
        }
    }
    
    public static String quoteIdentifier(final String s, final int n) {
        if (s == null) {
            return "\"\"";
        }
        if ((n & 0x1) != 0x0 && ParserUtil.isSimpleIdentifier(s, false, false)) {
            return s;
        }
        return StringUtils.quoteIdentifier(s);
    }
    
    public void setLiteralsChecked(final boolean literalsChecked) {
        this.literalsChecked = literalsChecked;
    }
    
    public void setRightsChecked(final boolean rightsChecked) {
        this.rightsChecked = rightsChecked;
    }
    
    public void setSuppliedParameters(final ArrayList<Parameter> parameters) {
        this.parameters = parameters;
    }
    
    public Expression parseExpression(final String s) {
        this.initialize(s, null, false);
        this.read();
        return this.readExpression();
    }
    
    public Expression parseDomainConstraintExpression(final String s) {
        this.initialize(s, null, false);
        this.read();
        try {
            this.parseDomainConstraint = true;
            return this.readExpression();
        }
        finally {
            this.parseDomainConstraint = false;
        }
    }
    
    public Table parseTableName(final String s) {
        this.initialize(s, null, false);
        this.read();
        return this.readTableOrView();
    }
    
    public Object parseColumnList(final String s, final int n) {
        this.initialize(s, null, true);
        for (int i = 0; i < this.tokens.size(); ++i) {
            if (this.tokens.get(i).start() >= n) {
                this.setTokenIndex(i);
                break;
            }
        }
        this.read(105);
        if (this.readIf(106)) {
            return Utils.EMPTY_INT_ARRAY;
        }
        if (this.isIdentifier()) {
            final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
            while (this.isIdentifier()) {
                smallArrayList.add(this.currentToken);
                this.read();
                if (!this.readIfMore()) {
                    return smallArrayList.toArray(new String[0]);
                }
            }
            throw this.getSyntaxError();
        }
        if (this.currentTokenType == 94) {
            final ArrayList<Object> smallArrayList2 = Utils.newSmallArrayList();
            do {
                smallArrayList2.add(this.readInt());
            } while (this.readIfMore());
            final int size = smallArrayList2.size();
            final int[] array = new int[size];
            for (int j = 0; j < size; ++j) {
                array[j] = (int)smallArrayList2.get(j);
            }
            return array;
        }
        throw this.getSyntaxError();
    }
    
    public int getLastParseIndex() {
        return this.token.start();
    }
    
    @Override
    public String toString() {
        return StringUtils.addAsterisk(this.sqlCommand, this.token.start());
    }
    
    private enum NullConstraintType
    {
        NULL_IS_ALLOWED, 
        NULL_IS_NOT_ALLOWED, 
        NO_NULL_CONSTRAINT_FOUND;
    }
}
