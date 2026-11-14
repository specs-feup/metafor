package pt.up.fe.specs.fortran.ast.nodes.decl;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.FortranKeyword;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.stmt.SpecStmt;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class PointerStmt extends SpecStmt {
    public PointerStmt(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public List<PointerDecl> getPointerDecls() {
        return getChildren(PointerDecl.class);
    }

    @Override
    public String getStmtCode() {
        var declsCode = getPointerDecls().stream()
                .map(PointerDecl::getCode)
                .collect(Collectors.joining(", "));

        return keyword(FortranKeyword.POINTER) + " :: " + declsCode;
    }
}
