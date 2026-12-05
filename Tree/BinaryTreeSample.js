import { TreeNode, postOrder, inOrder } from "./TreeNode.js";

const tree = new TreeNode(1, new TreeNode(2), new TreeNode(3));


postOrder(tree);
console.log("\n");
inOrder(tree);