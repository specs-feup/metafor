package pt.up.fe.specs.fortran.ast.nodes.decl;

import org.suikasoft.jOptions.Datakey.DataKey;
import org.suikasoft.jOptions.Datakey.KeyFactory;
import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.specification.shape.DeferredShapeSpec;

import java.util.Collection;
import java.util.Optional;

public class PointerDecl extends FortranNode {
    public static final DataKey<String> NAME = KeyFactory.string("name");

    public PointerDecl(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public String getName() {
        return get(NAME);
    }

    public Optional<DeferredShapeSpec> getDeferredShapeSpec() {
        return getChildTry(DeferredShapeSpec.class, 0);
    }

    @Override
    public String getCode() {
        var deferredShapeSpecCode = getDeferredShapeSpec()
                .map(DeferredShapeSpec::getCode)
                .orElse("");

        return getName() + deferredShapeSpecCode;
    }
}
