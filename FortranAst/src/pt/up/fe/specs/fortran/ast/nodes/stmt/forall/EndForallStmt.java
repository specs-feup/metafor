package pt.up.fe.specs.fortran.ast.nodes.stmt.forall;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.FortranKeyword;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.stmt.Stmt;

import java.util.Collection;

public class EndForallStmt extends Stmt {
    public EndForallStmt(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    @Override
    public String getStmtCode() {
        var constructNameSuffix = getAncestor(ForallConstruct.class).getName()
                .map(name -> " " + name)
                .orElse("");

        return keyword(FortranKeyword.END) + " " + keyword(FortranKeyword.FORALL) + constructNameSuffix;
    }
}
