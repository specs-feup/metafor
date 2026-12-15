package pt.up.fe.specs.fortran.ast.nodes.stmt.forall;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.FortranKeyword;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.stmt.ActionStmt;
import pt.up.fe.specs.fortran.ast.nodes.stmt.loop.ConcurrentHeader;

import java.util.Collection;

public class ForallStmt extends ActionStmt {
    public ForallStmt(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public ConcurrentHeader getConcurrentHeader() {
        return getChild(ConcurrentHeader.class, 0);
    }

    public ForallAssignment getAssignment() {
        return getChild(ForallAssignment.class, 1);
    }

    @Override
    public String getStmtCode() {
        var headerCode = getConcurrentHeader().getCode();
        var assignmentCode = getAssignment().getCode();

        return keyword(FortranKeyword.FORALL) + headerCode + " " + assignmentCode;
    }
}
