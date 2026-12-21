# Bundle Panel

Standalone client-side Minecraft mod providing a companion panel for managing bundles in the survival inventory.

## Language

**Bundle panel**:
A companion to the survival inventory that displays the contents of bundles carried in the **Main inventory**, hotbar, or offhand. Nested bundles appear as ordinary items without expanding their own contents.
_Avoid_: Extra inventory, extra storage, backpack UI

**Merged view**:
A **Bundle panel** view that combines the contents of all included bundles into a single list, totaling items that can stack together under vanilla rules while keeping items with different names, enchantments, durability, or stored contents separate.
_Avoid_: Combined view, flat view

**Grouped view**:
A **Bundle panel** view that presents each carried bundle's contents under its own heading, allowing deposits and nesting to target a specific bundle.
_Avoid_: Per-bag view, split view

**Main inventory**:
The player's 27 storage slots, excluding the hotbar and the **Equipment slots**.
_Avoid_: Inventory, backpack

**Equipment slots**:
The player's armor slots and offhand slot.
_Avoid_: Armor slots
