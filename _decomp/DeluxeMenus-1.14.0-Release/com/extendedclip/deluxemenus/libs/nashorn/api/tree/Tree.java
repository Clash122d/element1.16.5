// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface Tree
{
    long getStartPosition();
    
    long getEndPosition();
    
    Kind getKind();
    
     <R, D> R accept(final TreeVisitor<R, D> visitor, final D data);
    
    public enum Kind
    {
        ARRAY_ACCESS((Class<? extends Tree>)ArrayAccessTree.class), 
        ARRAY_LITERAL((Class<? extends Tree>)ArrayLiteralTree.class), 
        ASSIGNMENT((Class<? extends Tree>)AssignmentTree.class), 
        BLOCK((Class<? extends Tree>)BlockTree.class), 
        BREAK((Class<? extends Tree>)BreakTree.class), 
        CLASS((Class<? extends Tree>)ClassDeclarationTree.class), 
        CLASS_EXPRESSION((Class<? extends Tree>)ClassExpressionTree.class), 
        CASE((Class<? extends Tree>)CaseTree.class), 
        CATCH((Class<? extends Tree>)CatchTree.class), 
        COMPILATION_UNIT((Class<? extends Tree>)CompilationUnitTree.class), 
        CONDITIONAL_EXPRESSION((Class<? extends Tree>)ConditionalExpressionTree.class), 
        CONTINUE((Class<? extends Tree>)ContinueTree.class), 
        DO_WHILE_LOOP((Class<? extends Tree>)DoWhileLoopTree.class), 
        DEBUGGER((Class<? extends Tree>)DebuggerTree.class), 
        FOR_IN_LOOP((Class<? extends Tree>)ForInLoopTree.class), 
        FUNCTION_EXPRESSION((Class<? extends Tree>)FunctionExpressionTree.class), 
        ERROR((Class<? extends Tree>)ErroneousTree.class), 
        EXPRESSION_STATEMENT((Class<? extends Tree>)ExpressionStatementTree.class), 
        MEMBER_SELECT((Class<? extends Tree>)MemberSelectTree.class), 
        FOR_LOOP((Class<? extends Tree>)ForLoopTree.class), 
        IDENTIFIER((Class<? extends Tree>)IdentifierTree.class), 
        IF((Class<? extends Tree>)IfTree.class), 
        INSTANCE_OF((Class<? extends Tree>)InstanceOfTree.class), 
        LABELED_STATEMENT((Class<? extends Tree>)LabeledStatementTree.class), 
        MODULE((Class<? extends Tree>)ModuleTree.class), 
        EXPORT_ENTRY((Class<? extends Tree>)ExportEntryTree.class), 
        IMPORT_ENTRY((Class<? extends Tree>)ImportEntryTree.class), 
        FUNCTION((Class<? extends Tree>)FunctionDeclarationTree.class), 
        FUNCTION_INVOCATION((Class<? extends Tree>)FunctionCallTree.class), 
        NEW((Class<? extends Tree>)NewTree.class), 
        OBJECT_LITERAL((Class<? extends Tree>)ObjectLiteralTree.class), 
        PARENTHESIZED((Class<? extends Tree>)ParenthesizedTree.class), 
        PROPERTY((Class<? extends Tree>)PropertyTree.class), 
        REGEXP_LITERAL((Class<? extends Tree>)RegExpLiteralTree.class), 
        TEMPLATE_LITERAL((Class<? extends Tree>)TemplateLiteralTree.class), 
        RETURN((Class<? extends Tree>)ReturnTree.class), 
        EMPTY_STATEMENT((Class<? extends Tree>)EmptyStatementTree.class), 
        SWITCH((Class<? extends Tree>)SwitchTree.class), 
        THROW((Class<? extends Tree>)ThrowTree.class), 
        TRY((Class<? extends Tree>)TryTree.class), 
        VARIABLE((Class<? extends Tree>)VariableTree.class), 
        WHILE_LOOP((Class<? extends Tree>)WhileLoopTree.class), 
        WITH((Class<? extends Tree>)WithTree.class), 
        POSTFIX_INCREMENT((Class<? extends Tree>)UnaryTree.class), 
        POSTFIX_DECREMENT((Class<? extends Tree>)UnaryTree.class), 
        PREFIX_INCREMENT((Class<? extends Tree>)UnaryTree.class), 
        PREFIX_DECREMENT((Class<? extends Tree>)UnaryTree.class), 
        UNARY_PLUS((Class<? extends Tree>)UnaryTree.class), 
        UNARY_MINUS((Class<? extends Tree>)UnaryTree.class), 
        BITWISE_COMPLEMENT((Class<? extends Tree>)UnaryTree.class), 
        LOGICAL_COMPLEMENT((Class<? extends Tree>)UnaryTree.class), 
        DELETE((Class<? extends Tree>)UnaryTree.class), 
        TYPEOF((Class<? extends Tree>)UnaryTree.class), 
        VOID((Class<? extends Tree>)UnaryTree.class), 
        COMMA((Class<? extends Tree>)BinaryTree.class), 
        MULTIPLY((Class<? extends Tree>)BinaryTree.class), 
        DIVIDE((Class<? extends Tree>)BinaryTree.class), 
        REMAINDER((Class<? extends Tree>)BinaryTree.class), 
        PLUS((Class<? extends Tree>)BinaryTree.class), 
        MINUS((Class<? extends Tree>)BinaryTree.class), 
        LEFT_SHIFT((Class<? extends Tree>)BinaryTree.class), 
        RIGHT_SHIFT((Class<? extends Tree>)BinaryTree.class), 
        UNSIGNED_RIGHT_SHIFT((Class<? extends Tree>)BinaryTree.class), 
        LESS_THAN((Class<? extends Tree>)BinaryTree.class), 
        GREATER_THAN((Class<? extends Tree>)BinaryTree.class), 
        LESS_THAN_EQUAL((Class<? extends Tree>)BinaryTree.class), 
        GREATER_THAN_EQUAL((Class<? extends Tree>)BinaryTree.class), 
        IN((Class<? extends Tree>)BinaryTree.class), 
        EQUAL_TO((Class<? extends Tree>)BinaryTree.class), 
        NOT_EQUAL_TO((Class<? extends Tree>)BinaryTree.class), 
        STRICT_EQUAL_TO((Class<? extends Tree>)BinaryTree.class), 
        STRICT_NOT_EQUAL_TO((Class<? extends Tree>)BinaryTree.class), 
        AND((Class<? extends Tree>)BinaryTree.class), 
        XOR((Class<? extends Tree>)BinaryTree.class), 
        OR((Class<? extends Tree>)BinaryTree.class), 
        CONDITIONAL_AND((Class<? extends Tree>)BinaryTree.class), 
        CONDITIONAL_OR((Class<? extends Tree>)BinaryTree.class), 
        MULTIPLY_ASSIGNMENT((Class<? extends Tree>)CompoundAssignmentTree.class), 
        DIVIDE_ASSIGNMENT((Class<? extends Tree>)CompoundAssignmentTree.class), 
        REMAINDER_ASSIGNMENT((Class<? extends Tree>)CompoundAssignmentTree.class), 
        PLUS_ASSIGNMENT((Class<? extends Tree>)CompoundAssignmentTree.class), 
        MINUS_ASSIGNMENT((Class<? extends Tree>)CompoundAssignmentTree.class), 
        LEFT_SHIFT_ASSIGNMENT((Class<? extends Tree>)CompoundAssignmentTree.class), 
        RIGHT_SHIFT_ASSIGNMENT((Class<? extends Tree>)CompoundAssignmentTree.class), 
        UNSIGNED_RIGHT_SHIFT_ASSIGNMENT((Class<? extends Tree>)CompoundAssignmentTree.class), 
        AND_ASSIGNMENT((Class<? extends Tree>)CompoundAssignmentTree.class), 
        XOR_ASSIGNMENT((Class<? extends Tree>)CompoundAssignmentTree.class), 
        OR_ASSIGNMENT((Class<? extends Tree>)CompoundAssignmentTree.class), 
        SPREAD((Class<? extends Tree>)SpreadTree.class), 
        YIELD((Class<? extends Tree>)YieldTree.class), 
        NUMBER_LITERAL((Class<? extends Tree>)LiteralTree.class), 
        BOOLEAN_LITERAL((Class<? extends Tree>)LiteralTree.class), 
        STRING_LITERAL((Class<? extends Tree>)LiteralTree.class), 
        NULL_LITERAL((Class<? extends Tree>)LiteralTree.class), 
        OTHER((Class<? extends Tree>)null);
        
        private final Class<? extends Tree> associatedInterface;
        
        private Kind(final Class<? extends Tree> intf) {
            this.associatedInterface = intf;
        }
        
        public Class<? extends Tree> asInterface() {
            return this.associatedInterface;
        }
        
        public boolean isLiteral() {
            return this.associatedInterface == LiteralTree.class;
        }
        
        public boolean isExpression() {
            return ExpressionTree.class.isAssignableFrom(this.associatedInterface);
        }
        
        public boolean isStatement() {
            return StatementTree.class.isAssignableFrom(this.associatedInterface);
        }
    }
}
