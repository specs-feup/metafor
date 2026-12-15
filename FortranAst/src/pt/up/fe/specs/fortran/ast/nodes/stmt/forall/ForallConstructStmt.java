package pt.up.fe.specs.fortran.ast.nodes.stmt.forall;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.FortranKeyword;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.stmt.Stmt;
import pt.up.fe.specs.fortran.ast.nodes.stmt.loop.ConcurrentHeader;

import java.util.Collection;

public class ForallConstructStmt extends Stmt {
    public ForallConstructStmt(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public ConcurrentHeader getConcurrentHeader() {
        return getChild(ConcurrentHeader.class, 0);
    }

    @Override
    public String getStmtCode() {
        var constructNamePrefix = getAncestor(ForallConstruct.class).getName()
                .map(name -> name + " : ")
                .orElse("");
        var headerCode = getConcurrentHeader().getCode();

        return constructNamePrefix + keyword(FortranKeyword.FORALL) + " " + headerCode;
    }
}
