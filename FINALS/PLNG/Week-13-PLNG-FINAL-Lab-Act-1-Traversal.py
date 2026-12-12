class Node:
    
    def __init__(self, value):
        self.value = value
        self.left = None
        self.right = None


# =====================================================================
# Shared Input Validation, Traversal & BST Helper Functions
# =====================================================================

def read_values(prompt, allow_empty=True, exact_count=None):
    """Reads and validates up to 100 space-separated integers from the user."""
    while True:
        raw_input = input(prompt).strip()
        if not raw_input:
            if allow_empty:
                return []
            print("Error: Input cannot be blank. Please enter integers.")
            continue

        tokens = raw_input.split()
        if len(tokens) > 100:
            print("Error: Maximum of 100 values allowed. Please try again.")
            continue

        if exact_count is not None and len(tokens) != exact_count:
            print(f"Error: Please enter exactly {exact_count} integers.")
            continue

        try:
            return [int(token) for token in tokens]
        except ValueError:
            print("Error: Invalid token detected. Enter integers only. Please try again.")


def read_int(prompt):
    """Reads and validates a single integer from the user."""
    while True:
        raw_input = input(prompt).strip()
        try:
            return int(raw_input)
        except ValueError:
            print("Error: Please enter a valid integer.")


def preorder(root):
    """Traverse the tree in Root -> Left -> Right order."""
    if root is None:
        return []
    return [root.value] + preorder(root.left) + preorder(root.right)


def inorder(root):
    """Traverse the tree in Left -> Root -> Right order."""
    if root is None:
        return []
    return inorder(root.left) + [root.value] + inorder(root.right)


def postorder(root):
    """Traverse the tree in Left -> Right -> Root order."""
    if root is None:
        return []
    return postorder(root.left) + postorder(root.right) + [root.value]


def insert(root, value):
    """Recursively inserts a value into a BST, ignoring duplicates."""
    if root is None:
        return Node(value)
    if value < root.value:
        root.left = insert(root.left, value)
    elif value > root.value:
        root.right = insert(root.right, value)
    return root


def build_bst(values):
    """Builds a BST from a list of values in their exact given order."""
    root = None
    for val in values:
        root = insert(root, val)
    return root


# =====================================================================
# Program 1: Traverse a Given Binary Tree (7-Node Fixed Structure)
# =====================================================================

def run_program_1():
    print("\n" + "=" * 60)
    print("Program 1: Traverse a Given Binary Tree")
    print("=" * 60)
    print("Enter 7 integers in level order: Root, L, R, LL, LR, RL, RR")
    vals = read_values(
        "Sample (10 5 15 2 7 12 20): ",
        allow_empty=False,
        exact_count=7
    )

    # Construct the 7-node binary tree structure from user input
    root = Node(vals[0])
    root.left = Node(vals[1])
    root.right = Node(vals[2])
    root.left.left = Node(vals[3])
    root.left.right = Node(vals[4])
    root.right.left = Node(vals[5])
    root.right.right = Node(vals[6])

    print("\nPreorder :", preorder(root))
    print("Inorder  :", inorder(root))
    print("Postorder:", postorder(root))


# =====================================================================
# Program 2: Build and Traverse a Binary Search Tree
# =====================================================================

def run_program_2():
    print("\n" + "=" * 60)
    print("Program 2: Build and Traverse a Binary Search Tree")
    print("=" * 60)
    values = read_values(
        "Enter space-separated integers (sample: 50 30 70 20 40 60 80 30): ",
        allow_empty=True
    )
    root = build_bst(values)

    print("\nOriginal List:", values)
    print("Preorder     :", preorder(root))
    print("Inorder      :", inorder(root))
    print("Postorder    :", postorder(root))


# =====================================================================
# Program 3: Analyze a User Entered Search Tree
# =====================================================================

def count_nodes(root):
    """Recursively counts total unique nodes in the tree."""
    if root is None:
        return 0
    return 1 + count_nodes(root.left) + count_nodes(root.right)


def count_leaves(root):
    """Recursively counts leaf nodes (nodes with no children)."""
    if root is None:
        return 0
    if root.left is None and root.right is None:
        return 1
    return count_leaves(root.left) + count_leaves(root.right)


def height(root):
    """Calculates tree height (0 for empty tree, 1 for single node)."""
    if root is None:
        return 0
    return 1 + max(height(root.left), height(root.right))


def run_program_3():
    print("\n" + "=" * 60)
    print("Program 3: Analyze a User Entered Search Tree")
    print("=" * 60)
    values = read_values(
        "Enter space-separated integers or blank for empty tree (sample: 40 20 60 10 30 50 70 20): ",
        allow_empty=True
    )
    root = build_bst(values)

    print("\nPreorder    :", preorder(root))
    print("Inorder     :", inorder(root))
    print("Postorder   :", postorder(root))
    print("Unique Nodes:", count_nodes(root))
    print("Leaf Nodes  :", count_leaves(root))
    print("Tree Height :", height(root))


# =====================================================================
# Program 4: Search and Traverse a Subtree
# =====================================================================

def search(root, key):
    """Searches for a key in a BST using BST ordering rules."""
    if root is None or root.value == key:
        return root
    if key < root.value:
        return search(root.left, key)
    return search(root.right, key)


def sum_nodes(root):
    """Recursively calculates the sum of all node values in a subtree."""
    if root is None:
        return 0
    return root.value + sum_nodes(root.left) + sum_nodes(root.right)


def run_program_4():
    print("\n" + "=" * 60)
    print("Program 4: Search and Traverse a Subtree")
    print("=" * 60)
    values = read_values(
        "Enter space-separated integers to build BST (sample: 50 30 70 20 40 60 80 35 45): ",
        allow_empty=True
    )
    root = build_bst(values)

    print("\nFull Tree Preorder :", preorder(root))
    print("Full Tree Inorder  :", inorder(root))
    print("Full Tree Postorder:", postorder(root))

    key = read_int("\nEnter an integer search key (sample: 30): ")
    found_node = search(root, key)

    if found_node is None:
        print("Value not found")
    else:
        print(f"\nSubtree rooted at {key}:")
        print("Subtree Preorder :", preorder(found_node))
        print("Subtree Inorder  :", inorder(found_node))
        print("Subtree Postorder:", postorder(found_node))
        print("Subtree Count    :", count_nodes(found_node))
        print("Subtree Sum      :", sum_nodes(found_node))


# =====================================================================
# Program 5: Mirror a Tree and Compare Traversals
# =====================================================================

def mirror_copy(root):
    """Creates a new mirrored copy of the tree without altering the original."""
    if root is None:
        return None
    new_node = Node(root.value)
    new_node.left = mirror_copy(root.right)
    new_node.right = mirror_copy(root.left)
    return new_node


def run_program_5():
    print("\n" + "=" * 60)
    print("Program 5: Mirror a Tree and Compare Traversals")
    print("=" * 60)
    values = read_values(
        "Enter space-separated integers to build BST (sample: 40 20 60 10 30 50 70 20): ",
        allow_empty=True
    )
    original_root = build_bst(values)

    orig_pre = preorder(original_root)
    orig_in = inorder(original_root)
    orig_post = postorder(original_root)

    print("\nOriginal Tree Traversals:")
    print("  Preorder :", orig_pre)
    print("  Inorder  :", orig_in)
    print("  Postorder:", orig_post)

    # Create mirrored copy
    mirrored_root = mirror_copy(original_root)

    mir_pre = preorder(mirrored_root)
    mir_in = inorder(mirrored_root)
    mir_post = postorder(mirrored_root)

    print("\nMirrored Tree Traversals:")
    print("  Preorder :", mir_pre)
    print("  Inorder  :", mir_in)
    print("  Postorder:", mir_post)

    # Verification checks
    print("\nVerification:")
    print("  Mirrored inorder equals reversed original inorder:", mir_in == list(reversed(orig_in)))
    print("  Original tree traversals remain unchanged        :", inorder(original_root) == orig_in)
    print("  Mirrored root is a distinct object from original :", mirrored_root is not original_root or original_root is None)
    print("\nExplanation: A mirrored BST swaps left and right children at every node,")
    print("placing larger values on the left and smaller values on the right. This")
    print("violates the standard BST property (left < root < right) for trees with >1 node.")


# =====================================================================

# =====================================================================

def main():
    while True:
        print("\n" + "*" * 60)
        print("Python Tree Traversal Lab Activities (User Input Mode)")
        print("*" * 60)
        print("1. Program 1: Traverse a Given Binary Tree")
        print("2. Program 2: Build and Traverse a Binary Search Tree")
        print("3. Program 3: Analyze a User Entered Search Tree")
        print("4. Program 4: Search and Traverse a Subtree")
        print("5. Program 5: Mirror a Tree and Compare Traversals")
        print("6. Run All Programs (1 to 5)")
        print("0. Exit")
        choice = input("\nSelect an option (0-6): ").strip()

        if choice == "1":
            run_program_1()
        elif choice == "2":
            run_program_2()
        elif choice == "3":
            run_program_3()
        elif choice == "4":
            run_program_4()
        elif choice == "5":
            run_program_5()
        elif choice == "6":
            run_program_1()
            run_program_2()
            run_program_3()
            run_program_4()
            run_program_5()
        elif choice == "0":
            print("Exiting program.")
            break
        else:
            print("Invalid choice. Please enter a number from 0 to 6.")


if __name__ == "__main__":
    main()
