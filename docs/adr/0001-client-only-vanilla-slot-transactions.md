# Client-only vanilla slot transactions

Bundle Panel stays strictly client-side so players can use it on unmodified vanilla servers. Every transfer is executed as a predicted sequence of ordinary vanilla container clicks paired with vanilla's bundle selection packet (`ServerboundSelectBundleItemPacket`), using temporary **Main inventory** slots whenever fine-grained splitting or bundle nesting cannot be expressed in a single click.

## Considered Options

- **Dual-side custom networking**: A server-side companion could extract or insert exact counts in a single packet without temporary slots, and could also support Minecraft 1.21.1. Rejected because server installation breaks the core goal of working on vanilla servers out of the box.
- **1.21.1 client-only LIFO pop-and-repack**: Minecraft 1.21.1 lacks `ServerboundSelectBundleItemPacket` and only pops the top bundle entry. Emulating arbitrary extraction by popping preceding items into free inventory slots is fragile when few slots are free, so 1.21.1 is deliberately excluded from supported versions.

## Consequences

- Operations that split a stored stack or nest a bundle require an empty **Main inventory** slot as staging space and report a clear failure rather than dropping items when none is free.
- Supported Minecraft versions start at the `26.x` line (post-1.21.2 bundle selection protocol).
