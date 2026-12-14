package pt.up.fe.specs.fortran.ast.nodes.stmt.where;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.FortranKeyword;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.expr.Expr;
import pt.up.fe.specs.fortran.ast.nodes.stmt.ActionStmt;
import pt.up.fe.specs.fortran.ast.nodes.stmt.AssignmentStmt;

import java.util.Collection;

public class WhereStmt extends ActionStmt {
    public WhereStmt(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public Expr getMaskExpr() {
        return getChild(Expr.class, 0);
    }

    public AssignmentStmt getAssignStmt() {
        return getChild(AssignmentStmt.class, 1);
    }

    @Override
    public String getStmtCode() {
        var maskExprCode = getMaskExpr().getCode();
        var assignStmtCode = getAssignStmt().getStmtCode();

        return keyword(FortranKeyword.WHERE) + " (" + maskExprCode + ") " + assignStmtCode;
    }
}
