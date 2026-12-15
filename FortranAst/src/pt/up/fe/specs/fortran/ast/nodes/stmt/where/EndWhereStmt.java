package pt.up.fe.specs.fortran.ast.nodes.stmt.where;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.FortranKeyword;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.stmt.Stmt;

import java.util.Collection;

public class EndWhereStmt extends Stmt {
    public EndWhereStmt(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    @Override
    public String getStmtCode() {
        var constructNameSuffix = getAncestor(WhereConstruct.class).getName()
                .map(name -> " " + name)
                .orElse("");

        return keyword(FortranKeyword.END) + " " + keyword(FortranKeyword.WHERE) + constructNameSuffix;
    }
}