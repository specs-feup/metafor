package pt.up.fe.specs.fortran.ast.nodes.stmt.where;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.FortranKeyword;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.expr.Expr;
import pt.up.fe.specs.fortran.ast.nodes.stmt.Stmt;

import java.util.Collection;

public class MaskedElsewhereStmt extends Stmt {
    public MaskedElsewhereStmt(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public Expr getMaskExpr() {
        return getChild(Expr.class, 0);
    }

    @Override
    public String getStmtCode() {
        var constructNameSuffix = getAncestor(WhereConstruct.class).getName()
                .map(name -> " " + name)
                .orElse("");
        var maskExprCode = getMaskExpr().getCode();

        return keyword(FortranKeyword.ELSEWHERE) + " (" + maskExprCode + ")" + constructNameSuffix;
    }
}
