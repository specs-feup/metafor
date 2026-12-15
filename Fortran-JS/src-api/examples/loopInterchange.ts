import Query from "@specs-feup/lara/api/weaver/Query.js";
import { DoConstruct, RangeLoopControl, Joinpoint } from "../Joinpoints.js";

function isInKernel3mm(loop: DoConstruct): boolean {
  const sub = loop.getAncestor("programUnit");
  if (!sub) return false;
  return (sub as Joinpoint).code.split("\n")[0].toLowerCase().includes("kernel_3mm");
}

// Collect top-level 2-level pairs: outer whose sole body stmt is a DoStatement
const pairs: { outer: DoConstruct; inner: DoConstruct }[] = [];
for (const loop of [...Query.search(DoConstruct)].filter(isInKernel3mm)) {
  const stmts = loop.body.constructs;
  if (stmts.length === 1 && stmts[0] instanceof DoConstruct) {
    pairs.push({ outer: loop, inner: stmts[0] as DoConstruct });
  }
}
// Keep only pairs where the outer is not itself the inner of another pair
const innerSet = new Set(pairs.map(p => p.inner));
const topPairs = pairs.filter(p => !innerSet.has(p.outer));

console.log(`Found ${topPairs.length} interchangeable loop pair(s)`);

for (const { outer, inner } of topPairs) {
  const oc = outer.control;
  const ic = inner.control;
  if (!(oc instanceof RangeLoopControl && ic instanceof RangeLoopControl)) continue;

  const innerBody = inner.body.constructs.map(s => (s as Joinpoint).code);

  const newCode = [
    `do ${ic.code}`,
    `do ${oc.code}`,
    ...innerBody,
    `end do`,
    `end do`,
  ].join("\n");

  outer.insert("replace", newCode);
  console.log(`  Interchanged: ${oc.var} <-> ${ic.var}`);
}

console.log("\n=== MODIFIED CODE ===");
console.log((Query.root() as Joinpoint).code);
