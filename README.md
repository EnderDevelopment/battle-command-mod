# Warfare Command Tablet (Minecraft Fabric Mod)

A military-themed Minecraft mod built on Fabric that adds battlefield command gameplay: a **Command Tablet** item and a `/warfare` command let players issue timed combat orders — assault, trench digging, defense, recon and retreat — that grant fitting effect buffs. Orders issued with the tablet in hand apply to all nearby players within a 16-block squad radius, while the command applies an order to yourself or a named player.

## Install
1. Install the Fabric Loader for Minecraft ~26.3 (requires Fabric Loader 0.20.1+ and Java 25+) and Fabric API.
2. Drop `warfare-1.0.0.jar` into your `mods` folder.
3. Launch the game. The Command Tablet appears in the Tools & Utilities creative tab.

## Use
### Command Tablet (in-game item, `warfare:command_tablet`)
1. Hold the tablet and right-click in the air to issue a **Recon** order (Night Vision + Glowing, 90s) to your squad.
2. Right-click on a block to issue an **Assault** order (Speed II + Strength I, 60s) to your squad.
3. Wait for the 5-second cooldown before issuing the next tablet order.

The tablet affects every other player within 16 blocks of you and prints a confirmation listing the soldiers that received the order.

### Orders and buffs
- `assault` — Speed + Strength, 60s
- `trench` — Haste II, 120s (dig trenches fast)
- `defense` — Resistance + Slowness, 90s (hold the line)
- `recon` — Night Vision + Glowing, 90s
- `retreat` — Speed + Regeneration, 45s

### `/warfare` command
1. Run `/warfare <order>` to apply an order to yourself, e.g. `/warfare trench`.
2. Run `/warfare <order> <player>` to apply it to another player, e.g. `/warfare assault Steve`.
3. Use tab completion on the `<order>` argument to cycle through available orders.

Every order plays a sound and sends a `[ORDER]` chat message to the recipient naming the order and the commander.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/ef2671b8-3a0e-4877-8d31-01a144a21f59?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=ef2671b8-3a0e-4877-8d31-01a144a21f59
