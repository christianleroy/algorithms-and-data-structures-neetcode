# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution:
    def invertTree(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        if not root:
            return root;

        self.invert(root)
        return root
        
    def invert(self, node: TreeNode):
        if node.left:
            self.invert(node.left)
        if node.right:
            self.invert(node.right)
        
        temp = node.right
        node.right = node.left
        node.left = temp
        