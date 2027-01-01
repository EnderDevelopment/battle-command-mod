package com.example.warfare;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

public final class WarfareCommands {
    private WarfareCommands() {
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> dispatcher.register(
                literal("warfare")
                        .requires(src -> true)
                        .then(argument("order", StringArgumentType.word())
                                .suggests((ctx, builder) -> {
                                    for (Orders.Order o : Orders.ALL) {
                                        builder.suggest(o.id);
                                    }
                                    return builder.buildFuture();
                                })
                                .executes(ctx -> execute(ctx.getSource(),
                                        StringArgumentType.getString(ctx, "order"),
                                        ctx.getSource().getPlayerOrException()))
                                .then(argument("target", EntityArgument.player())
                                        .executes(ctx -> execute(ctx.getSource(),
                                                StringArgumentType.getString(ctx, "order"),
                                                EntityArgument.getPlayer(ctx, "target")))))));
    }

    private static int execute(CommandSourceStack source, String orderId, Player commander) {
        Orders.Order order = Orders.byId(orderId);
        if (order == null) {
            source.sendFailure(Component.literal("Unknown order: " + orderId
                    + ". Available: assault, dig_trench, fortify, recon, retreat"));
            return 0;
        }
        if (!(commander instanceof LivingEntity le)) {
            source.sendFailure(Component.literal("Commander must be a living entity."));
            return 0;
        }
        CommandTabletItem.applyOrder(order, le, commander.level(), commander);
        source.sendSuccess(() -> Component.literal(
                "Order '" + order.name + "' issued to " + commander.getName().getString()), true);
        return 1;
    }
}
